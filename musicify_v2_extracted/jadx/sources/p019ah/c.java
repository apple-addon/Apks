package p019ah;

import H.C1151a;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface c {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a CRASHLYTICS;
        public static final a MATT_SAYS_HI;
        public static final a PERFORMANCE;

        static {
            a aVar = new a("CRASHLYTICS", 0);
            CRASHLYTICS = aVar;
            a aVar2 = new a("PERFORMANCE", 1);
            PERFORMANCE = aVar2;
            a aVar3 = new a("MATT_SAYS_HI", 2);
            MATT_SAYS_HI = aVar3;
            $VALUES = new a[]{aVar, aVar2, aVar3};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f29088a;

        public b(String str) {
            this.f29088a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && l.c(this.f29088a, ((b) obj).f29088a);
        }

        public final int hashCode() {
            return this.f29088a.hashCode();
        }

        public final String toString() {
            return C1151a.f(new StringBuilder("SessionDetails(sessionId="), this.f29088a, ')');
        }
    }

    boolean a();

    a b();

    void c(b bVar);
}
