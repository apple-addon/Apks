package p438V0;

import ai.InterfaceC8527d;
import com.google.android.gms.internal.measurement.C17167h0;
import p419U0.C6544d;
import p419U0.C6545e;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: V0.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6977X {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: V0.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: B */
    static void m9383B(C7000k c7000k, InterfaceC6977X interfaceC6977X) {
        c7000k.getClass();
        if (!(interfaceC6977X instanceof C7000k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        int i10 = (int) 0;
        c7000k.f23584a.addPath(((C7000k) interfaceC6977X).f23584a, Float.intBitsToFloat(i10), Float.intBitsToFloat(i10));
    }

    /* JADX INFO: renamed from: A */
    void mo9386A(C6545e c6545e, a aVar);

    /* JADX INFO: renamed from: C */
    void mo9387C(long j10);

    /* JADX INFO: renamed from: D */
    default void mo9388D(float f10, float f11, float f12, float f13) {
        mo9400x(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: E */
    void mo9389E(C6544d c6544d, a aVar);

    /* JADX INFO: renamed from: G */
    void mo9390G(C6544d c6544d, a aVar);

    /* JADX INFO: renamed from: I */
    int mo9391I();

    /* JADX INFO: renamed from: J */
    void mo9392J(float f10, float f11);

    /* JADX INFO: renamed from: K */
    void mo9393K(float f10, float f11, float f12, float f13, float f14, float f15);

    /* JADX INFO: renamed from: L */
    void mo9394L(float f10, float f11);

    /* JADX INFO: renamed from: M */
    void mo9395M(float f10, float f11);

    void close();

    void reset();

    /* JADX INFO: renamed from: t */
    default void mo9396t() {
        reset();
    }

    /* JADX INFO: renamed from: u */
    void mo9397u(float f10, float f11);

    /* JADX INFO: renamed from: v */
    void mo9398v(float f10, float f11, float f12, float f13, float f14, float f15);

    @InterfaceC8527d
    /* JADX INFO: renamed from: w */
    void mo9399w(float f10, float f11, float f12, float f13);

    @InterfaceC8527d
    /* JADX INFO: renamed from: x */
    void mo9400x(float f10, float f11, float f12, float f13);

    /* JADX INFO: renamed from: y */
    void mo9401y(int i10);

    /* JADX INFO: renamed from: z */
    default void mo9402z(float f10, float f11, float f12, float f13) {
        mo9399w(f10, f11, f12, f13);
    }
}
