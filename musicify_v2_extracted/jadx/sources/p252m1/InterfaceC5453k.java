package p252m1;

import Ei.k0;

/* JADX INFO: renamed from: m1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5453k {

    /* JADX INFO: renamed from: m1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0769a f64979a = new C0769a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f64980b = new e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f64981c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f64982d = new d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final f f64983e = new f();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final C5457m f64984f = new C5457m();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f64985g = new b();

        /* JADX INFO: renamed from: m1.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0769a implements InterfaceC5453k {
            @Override // p252m1.InterfaceC5453k
            public final long a(long j10, long j11) {
                float fMax = Math.max(Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L)));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
                int i10 = I0.f64836a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC5453k {
            @Override // p252m1.InterfaceC5453k
            public final long a(long j10, long j11) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                int i10 = I0.f64836a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c implements InterfaceC5453k {
            @Override // p252m1.InterfaceC5453k
            public final long a(long j10, long j11) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                int i10 = I0.f64836a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d implements InterfaceC5453k {
            @Override // p252m1.InterfaceC5453k
            public final long a(long j10, long j11) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                int i10 = I0.f64836a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e implements InterfaceC5453k {
            @Override // p252m1.InterfaceC5453k
            public final long a(long j10, long j11) {
                float fD = k0.d(j10, j11);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fD)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L);
                int i10 = I0.f64836a;
                return jFloatToRawIntBits;
            }
        }

        /* JADX INFO: renamed from: m1.k$a$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f implements InterfaceC5453k {
            @Override // p252m1.InterfaceC5453k
            public final long a(long j10, long j11) {
                if (Float.intBitsToFloat((int) (j10 >> 32)) <= Float.intBitsToFloat((int) (j11 >> 32)) && Float.intBitsToFloat((int) (j10 & 4294967295L)) <= Float.intBitsToFloat((int) (j11 & 4294967295L))) {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
                    int i10 = I0.f64836a;
                    return jFloatToRawIntBits;
                }
                float fD = k0.d(j10, j11);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fD)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L);
                int i11 = I0.f64836a;
                return jFloatToRawIntBits2;
            }
        }
    }

    long a(long j10, long j11);
}
