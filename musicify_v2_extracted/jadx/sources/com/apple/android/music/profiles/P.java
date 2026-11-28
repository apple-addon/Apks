package com.apple.android.music.profiles;

import U.InterfaceC2404d;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W.d f47662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zb.g f47663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Zb.g f47664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D f47665d;

    public P(W.d dVar, Zb.g gVar, Zb.g gVar2, D d10) {
        this.f47662a = dVar;
        this.f47663b = gVar;
        this.f47664c = gVar2;
        this.f47665d = d10;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        InterfaceC2404d items = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            W.d dVar = this.f47662a;
            o0 o0Var = dVar.f47683d.get(iIntValue);
            interfaceC6988n2.P(257671858);
            String strS = kotlin.jvm.internal.l.c(o0Var.f47810a, "playlists") ? O1.q.s(interfaceC6988n2, R.string.playlists) : o0Var.f47811b;
            interfaceC6988n2.J();
            interfaceC6988n2.P(257677680);
            boolean z10 = o0Var.f47822n;
            boolean zC = interfaceC6988n2.c(z10);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = Boolean.valueOf(z10);
                interfaceC6988n2.t(objA);
            }
            boolean zBooleanValue = ((Boolean) objA).booleanValue();
            interfaceC6988n2.J();
            p506z0.F.a(Rb.n.f17013h.b(zBooleanValue ? this.f47663b : this.f47664c), H0.i.c(1927287377, true, new O(o0Var, strS, this.f47665d, dVar), interfaceC6988n2), interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
