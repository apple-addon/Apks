package p822q0;

import com.apple.android.music.playback.C13449BR;
import p034Bc.C0349b;
import p064Ck.C0697j0;
import p170I.C2075R0;
import p170I.InterfaceC2043B;
import p234L0.C3411d;
import p234L0.C3428u;
import p377S.C5581d;
import p581cb.C10182H0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21751L {

    /* JADX INFO: renamed from: a */
    public static final float f70673a = 56;

    /* JADX INFO: renamed from: b */
    public static final float f70674b = C13449BR.sidePadding;

    /* JADX INFO: renamed from: c */
    public static final C2075R0<Float> f70675c = new C2075R0<>(256, (InterfaceC2043B) null, 6);

    /* JADX INFO: renamed from: a */
    public static final C21753M m28471a(EnumC21755N enumC21755N, InterfaceC25604n interfaceC25604n) {
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == c26305a) {
            objMo31795A = new C0349b(9);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
        Object[] objArr = new Object[0];
        C3428u c3428u = new C3428u(new C5581d(2, (byte) 0), new C0697j0(interfaceC21233l, 5));
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC21233l);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == c26305a) {
            objMo31795A2 = new C10182H0(enumC21755N, 3, interfaceC21233l);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        return (C21753M) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A2, interfaceC25604n, 0);
    }
}
