package I;

import com.apple.android.music.playback.BR;
import kotlin.Unit;

/* JADX INFO: renamed from: I.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1251m {
    public static M a(A a10, EnumC1242h0 enumC1242h0, int i10) {
        if ((i10 & 2) != 0) {
            enumC1242h0 = EnumC1242h0.Restart;
        }
        return new M(a10, enumC1242h0, 0);
    }

    public static final <T> X<T> b(p308oi.l<? super X.b<T>, Unit> lVar) {
        X.b bVar = new X.b();
        lVar.invoke(bVar);
        return new X<>(bVar);
    }

    public static final <T> Z<T> c(p308oi.l<? super Z.a<T>, Unit> lVar) {
        Z.a aVar = new Z.a();
        lVar.invoke(aVar);
        return new Z<>(aVar);
    }

    public static C1246j0 d() {
        return new C1246j0(0);
    }

    public static C1250l0 e(float f10, float f11, Object obj, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1500.0f;
        }
        if ((i10 & 4) != 0) {
            obj = null;
        }
        return new C1250l0(f10, f11, obj);
    }

    public static R0 f(int i10, int i11, B b10, int i12) {
        if ((i12 & 1) != 0) {
            i10 = BR.negativeOptionDrawable;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            b10 = D.f6594a;
        }
        return new R0(i10, i11, b10);
    }
}
