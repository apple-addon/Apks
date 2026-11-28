package com.apple.android.music.collection.mediaapi.fragment;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p453w7.C6572i;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3287h1 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f39150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f39152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.Y0 f39154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f39155g;

    public C3287h1(PlaylistEditFragment playlistEditFragment, boolean z10, int i10, InterfaceC6996r0 interfaceC6996r0, InterfaceC7000t0<Boolean> interfaceC7000t0, com.apple.android.music.ui.modal.Y0 y10, InterfaceC6996r0 interfaceC6996r1) {
        this.f39149a = playlistEditFragment;
        this.f39150b = z10;
        this.f39151c = i10;
        this.f39152d = interfaceC6996r0;
        this.f39153e = interfaceC7000t0;
        this.f39154f = y10;
        this.f39155g = interfaceC6996r1;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A CustomBottomSheet = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(CustomBottomSheet, "$this$CustomBottomSheet");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            PlaylistEditFragment playlistEditFragment = this.f39149a;
            if (playlistEditFragment.A1().isAnthemEnabled() && this.f39150b && !this.f39153e.getValue().booleanValue()) {
                O0.i.a aVar = O0.i.a.f14365a;
                O0.i iVarH = C2062f1.h(aVar, 0.0f, ExtensionsKt.v(interfaceC6988n2, this.f39151c) - ExtensionsKt.v(interfaceC6988n2, this.f39152d.p()), 1);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarH, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                O0.i iVarE = C2062f1.e(aVar, 1.0f);
                p337q7.j jVarX1 = PlaylistEditFragment.x1(playlistEditFragment, playlistEditFragment.y1(), interfaceC6988n2);
                com.apple.android.music.ui.modal.Y0 y10 = this.f39154f;
                interfaceC6988n2.P(612934038);
                boolean zC = interfaceC6988n2.C(playlistEditFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    objA = new Gj.l(playlistEditFragment, 2);
                    interfaceC6988n2.t(objA);
                }
                p308oi.l lVar = (p308oi.l) objA;
                Object objC = A.b.c(interfaceC6988n2, 612964887);
                InterfaceC6996r0 interfaceC6996r0 = this.f39155g;
                if (objC == c0912a) {
                    objC = new U5.V(interfaceC6996r0, 3);
                    interfaceC6988n2.t(objC);
                }
                interfaceC6988n2.J();
                C6572i.a(iVarE, lVar, y10.f50829a, jVarX1, (p308oi.l) objC, interfaceC6988n2, 24582, 0);
                interfaceC6988n2.u();
                Unit unit = Unit.f62964a;
                interfaceC6988n2.P(2105713021);
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    objA2 = new Ba.a0(interfaceC6996r0, 5);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                p506z0.V.c(unit, (p308oi.l) objA2, interfaceC6988n2);
            }
        }
        return Unit.f62964a;
    }
}
