package p170I;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2128m {
    /* JADX INFO: renamed from: a */
    public static C2065M m3504a(InterfaceC2041A interfaceC2041A, EnumC2114h0 enumC2114h0, int i10) {
        if ((i10 & 2) != 0) {
            enumC2114h0 = EnumC2114h0.Restart;
        }
        return new C2065M(interfaceC2041A, enumC2114h0, 0);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> C2086X<T> m3505b(InterfaceC21233l<? super C2086X.b<T>, Unit> interfaceC21233l) {
        C2086X.b bVar = new C2086X.b();
        interfaceC21233l.invoke(bVar);
        return new C2086X<>(bVar);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> C2090Z<T> m3506c(InterfaceC21233l<? super C2090Z.a<T>, Unit> interfaceC21233l) {
        C2090Z.a aVar = new C2090Z.a();
        interfaceC21233l.invoke(aVar);
        return new C2090Z<>(aVar);
    }

    /* JADX INFO: renamed from: d */
    public static C2120j0 m3507d() {
        return new C2120j0(0);
    }

    /* JADX INFO: renamed from: e */
    public static C2126l0 m3508e(float f10, float f11, Object obj, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1500.0f;
        }
        if ((i10 & 4) != 0) {
            obj = null;
        }
        return new C2126l0(f10, f11, obj);
    }

    /* JADX INFO: renamed from: f */
    public static C2075R0 m3509f(int i10, int i11, InterfaceC2043B interfaceC2043B, int i12) {
        if ((i12 & 1) != 0) {
            i10 = C13449BR.negativeOptionDrawable;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            interfaceC2043B = C2047D.f6659a;
        }
        return new C2075R0(i10, i11, interfaceC2043B);
    }
}
