package V0;

import com.google.android.gms.internal.measurement.C4609h0;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface X {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Clockwise;
        public static final a CounterClockwise;

        static {
            a aVar = new a("CounterClockwise", 0);
            CounterClockwise = aVar;
            a aVar2 = new a("Clockwise", 1);
            Clockwise = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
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

    static void B(C2545k c2545k, X x10) {
        c2545k.getClass();
        if (!(x10 instanceof C2545k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        int i10 = (int) 0;
        c2545k.f23283a.addPath(((C2545k) x10).f23283a, Float.intBitsToFloat(i10), Float.intBitsToFloat(i10));
    }

    void A(U0.e eVar, a aVar);

    void C(long j10);

    default void D(float f10, float f11, float f12, float f13) {
        x(f10, f11, f12, f13);
    }

    void E(U0.d dVar, a aVar);

    void G(U0.d dVar, a aVar);

    int I();

    void J(float f10, float f11);

    void K(float f10, float f11, float f12, float f13, float f14, float f15);

    void L(float f10, float f11);

    void M(float f10, float f11);

    void close();

    void reset();

    default void t() {
        reset();
    }

    void u(float f10, float f11);

    void v(float f10, float f11, float f12, float f13, float f14, float f15);

    @InterfaceC2824d
    void w(float f10, float f11, float f12, float f13);

    @InterfaceC2824d
    void x(float f10, float f11, float f12, float f13);

    void y(int i10);

    default void z(float f10, float f11, float f12, float f13) {
        w(f10, f11, f12, f13);
    }
}
