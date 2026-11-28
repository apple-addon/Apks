package p757m1;

import p106Ei.C1151k0;

/* JADX INFO: renamed from: m1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20527k {

    /* JADX INFO: renamed from: m1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C26251a f66630a = new C26251a();

        /* JADX INFO: renamed from: b */
        public static final e f66631b = new e();

        /* JADX INFO: renamed from: c */
        public static final c f66632c = new c();

        /* JADX INFO: renamed from: d */
        public static final d f66633d = new d();

        /* JADX INFO: renamed from: e */
        public static final f f66634e = new f();

        /* JADX INFO: renamed from: f */
        public static final C20531m f66635f = new C20531m();

        /* JADX INFO: renamed from: g */
        public static final b f66636g = new b();

        /* JADX INFO: renamed from: m1.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26251a implements InterfaceC20527k {
            @Override // p757m1.InterfaceC20527k
            /* JADX INFO: renamed from: a */
            public final long mo27071a(long j10, long j11) {
                float fMax = Math.max(Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L)));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
                int i10 = C20475I0.f66486a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC20527k {
            @Override // p757m1.InterfaceC20527k
            /* JADX INFO: renamed from: a */
            public final long mo27071a(long j10, long j11) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                int i10 = C20475I0.f66486a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c implements InterfaceC20527k {
            @Override // p757m1.InterfaceC20527k
            /* JADX INFO: renamed from: a */
            public final long mo27071a(long j10, long j11) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                int i10 = C20475I0.f66486a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d implements InterfaceC20527k {
            @Override // p757m1.InterfaceC20527k
            /* JADX INFO: renamed from: a */
            public final long mo27071a(long j10, long j11) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                int i10 = C20475I0.f66486a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e implements InterfaceC20527k {
            @Override // p757m1.InterfaceC20527k
            /* JADX INFO: renamed from: a */
            public final long mo27071a(long j10, long j11) {
                float fM1881d = C1151k0.m1881d(j10, j11);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM1881d)) << 32) | (((long) Float.floatToRawIntBits(fM1881d)) & 4294967295L);
                int i10 = C20475I0.f66486a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f implements InterfaceC20527k {
            @Override // p757m1.InterfaceC20527k
            /* JADX INFO: renamed from: a */
            public final long mo27071a(long j10, long j11) {
                if (Float.intBitsToFloat((int) (j10 >> 32)) <= Float.intBitsToFloat((int) (j11 >> 32)) && Float.intBitsToFloat((int) (j10 & 4294967295L)) <= Float.intBitsToFloat((int) (j11 & 4294967295L))) {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
                    int i10 = C20475I0.f66486a;
                    return jFloatToRawIntBits;
                }
                float fM1881d = C1151k0.m1881d(j10, j11);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fM1881d)) << 32) | (((long) Float.floatToRawIntBits(fM1881d)) & 4294967295L);
                int i11 = C20475I0.f66486a;
                return jFloatToRawIntBits2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    long mo27071a(long j10, long j11);
}
