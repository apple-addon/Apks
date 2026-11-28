package p551ah;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: ah.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC8517c {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ah.c$a */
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

    /* JADX INFO: renamed from: ah.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f29502a;

        public b(String str) {
            this.f29502a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f29502a, ((b) obj).f29502a);
        }

        public final int hashCode() {
            return this.f29502a.hashCode();
        }

        public final String toString() {
            return C1787a.m3020f(new StringBuilder("SessionDetails(sessionId="), this.f29502a, ')');
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo11026a();

    /* JADX INFO: renamed from: b */
    a mo11027b();

    /* JADX INFO: renamed from: c */
    void mo11028c(b bVar);
}
