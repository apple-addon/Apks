package Rh;

import java.io.Serializable;
import java.util.Objects;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private static final /* synthetic */ g[] $VALUES;
    public static final g COMPLETE;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f18302a;

        public b(Throwable th2) {
            this.f18302a = th2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f18302a, ((b) obj).f18302a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f18302a.hashCode();
        }

        public final String toString() {
            return "NotificationLite.Error[" + this.f18302a + "]";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
    }

    static {
        g gVar = new g("COMPLETE", 0);
        COMPLETE = gVar;
        $VALUES = new g[]{gVar};
    }

    public g() {
        throw null;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
