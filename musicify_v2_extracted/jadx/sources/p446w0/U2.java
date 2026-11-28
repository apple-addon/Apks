package p446w0;

import I.E;
import p020ai.n;
import p486y0.A;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U2 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78639a;

        static {
            int[] iArr = new int[A.values().length];
            try {
                iArr[A.DefaultSpatial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A.FastSpatial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[A.SlowSpatial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[A.DefaultEffects.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[A.FastEffects.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[A.SlowEffects.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f78639a = iArr;
        }
    }

    public static final <T> E<T> a(T2 t9, A a10) {
        switch (a.f78639a[a10.ordinal()]) {
            case 1:
                return t9.f();
            case 2:
                return t9.a();
            case 3:
                return t9.c();
            case 4:
                return t9.b();
            case 5:
                return t9.e();
            case 6:
                return t9.d();
            default:
                throw new n();
        }
    }

    public static final E b(A a10, InterfaceC6988n interfaceC6988n) {
        return a((T2) interfaceC6988n.y(Z1.f78833a), a10);
    }
}
