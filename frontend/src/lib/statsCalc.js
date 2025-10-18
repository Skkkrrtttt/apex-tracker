export function calculateRpChanges(matches) {
  if (!Array.isArray(matches)) return [];

  const sorted = [...matches].sort(
    (a, b) => b.id - a.id
  );

  return sorted.map((match, i) => {
    const currentRp = Number(match.rankedPoints) || 0;
    const previousRp = i < sorted.length - 1 ? Number(sorted[i + 1].rankedPoints) || 0 : currentRp;
    const diff = currentRp - previousRp;

    return {
      ...match,
      rpChange: diff
    };
  });
}

export function calculateTimeAgo(matches) {
  if (!Array.isArray(matches)) return [];

  return matches.map((match) => {
    const matchDate = new Date(match.lastUpdateTime);

    const diffMs = Date.now() - matchDate.getTime();

    const diffSec = Math.floor(diffMs / 1000);
    const diffMin = Math.floor(diffSec / 60);
    const diffHrs = Math.floor(diffMin / 60);
    const diffDays = Math.floor(diffHrs / 24);

    const remainingHrs = diffHrs % 24;
    const remainingMin = diffMin % 60;

    let timeAgo = '';

    if (diffDays > 0) {
      timeAgo = `${diffDays}d ${remainingHrs}h ago`;
    } else if (diffHrs > 0) {
      timeAgo = `${diffHrs}h ${remainingMin}m ago`;
    } else if (diffMin > 0) {
      timeAgo = `${diffMin}m ${diffSec % 60}s ago`;
    } else {
      timeAgo = `${diffSec}s ago`;
    }

    return {
      ...match,
      timeAgo
    };
  }
  );
  
}

export function formatMatches(matches) {

}

