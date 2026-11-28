package androidx.car.app.model;

import android.annotation.SuppressLint;
import java.time.Duration;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DurationSpan extends CarSpan {
    private final long mDurationSeconds;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static DurationSpan a(Duration duration) {
            Objects.requireNonNull(duration);
            return new DurationSpan(duration.getSeconds());
        }
    }

    public DurationSpan(long j10) {
        this.mDurationSeconds = j10;
    }

    public static DurationSpan create(long j10) {
        return new DurationSpan(j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DurationSpan) && this.mDurationSeconds == ((DurationSpan) obj).mDurationSeconds;
    }

    @SuppressLint({"MethodNameUnits"})
    public long getDurationSeconds() {
        return this.mDurationSeconds;
    }

    public int hashCode() {
        long j10 = this.mDurationSeconds;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public String toString() {
        return F9.k.b(this.mDurationSeconds, "]", new StringBuilder("[seconds: "));
    }

    public static DurationSpan create(Duration duration) {
        return a.a(duration);
    }

    private DurationSpan() {
        this.mDurationSeconds = 0L;
    }
}
