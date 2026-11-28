package p374Rh;

import java.io.Serializable;
import java.util.Objects;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Rh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC5435g {
    private static final /* synthetic */ EnumC5435g[] $VALUES;
    public static final EnumC5435g COMPLETE;

    /* JADX INFO: renamed from: Rh.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
    }

    /* JADX INFO: renamed from: Rh.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* JADX INFO: renamed from: a */
        public final Throwable f18539a;

        public b(Throwable th2) {
            this.f18539a = th2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f18539a, ((b) obj).f18539a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f18539a.hashCode();
        }

        public final String toString() {
            return "NotificationLite.Error[" + this.f18539a + "]";
        }
    }

    /* JADX INFO: renamed from: Rh.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
    }

    static {
        EnumC5435g enumC5435g = new EnumC5435g("COMPLETE", 0);
        COMPLETE = enumC5435g;
        $VALUES = new EnumC5435g[]{enumC5435g};
    }

    public EnumC5435g() {
        throw null;
    }

    public static EnumC5435g valueOf(String str) {
        return (EnumC5435g) Enum.valueOf(EnumC5435g.class, str);
    }

    public static EnumC5435g[] values() {
        return (EnumC5435g[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
