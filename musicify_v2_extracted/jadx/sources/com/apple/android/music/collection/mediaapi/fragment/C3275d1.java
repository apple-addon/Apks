package com.apple.android.music.collection.mediaapi.fragment;

import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2100x0;
import T0.InterfaceC2347o;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import p033b9.C3110y;
import p291o1.InterfaceC5563g;
import p453w7.C6572i;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3275d1 implements p308oi.q<S.R0, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f39108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p337q7.k f39112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2347o f39113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f39114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f39115h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.Y0 f39116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39117k;
    public final /* synthetic */ InterfaceC7000t0<Boolean> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Pair<Integer, Integer>> f39118x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f39119y;

    public C3275d1(InterfaceC6996r0 interfaceC6996r0, PlaylistEditFragment playlistEditFragment, int i10, int i11, p337q7.k kVar, InterfaceC2347o interfaceC2347o, float f10, boolean z10, com.apple.android.music.ui.modal.Y0 y10, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC6996r0 interfaceC6996r1) {
        this.f39108a = interfaceC6996r0;
        this.f39109b = playlistEditFragment;
        this.f39110c = i10;
        this.f39111d = i11;
        this.f39112e = kVar;
        this.f39113f = interfaceC2347o;
        this.f39114g = f10;
        this.f39115h = z10;
        this.f39116j = y10;
        this.f39117k = interfaceC7000t0;
        this.l = interfaceC7000t1;
        this.f39118x = interfaceC7000t2;
        this.f39119y = interfaceC6996r1;
    }

    @Override // p308oi.q
    public final Unit invoke(S.R0 r10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.R0 it = r10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarJ = S.O0.j(aVar, 0.0f, ExtensionsKt.v(interfaceC6988n2, this.f39108a.p()), 0.0f, 0.0f, 13);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarJ, interfaceC6988n2);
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
            p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            PlaylistEditFragment playlistEditFragment = this.f39109b;
            p337q7.j jVarX1 = PlaylistEditFragment.x1(playlistEditFragment, playlistEditFragment.y1(), interfaceC6988n2);
            Pair pair = new Pair(new O1.f(this.f39110c), new O1.f(this.f39111d));
            InterfaceC7000t0 interfaceC7000t0 = this.f39117k;
            H0.h hVarC = H0.i.c(398022984, true, new C3269b1(playlistEditFragment, interfaceC7000t0), interfaceC6988n2);
            InterfaceC2347o interfaceC2347o = this.f39113f;
            H0.h hVarC2 = H0.i.c(-990435959, true, new C3272c1(playlistEditFragment, interfaceC2347o, interfaceC7000t0, this.l), interfaceC6988n2);
            interfaceC6988n2.P(613155250);
            boolean zC = interfaceC6988n2.C(interfaceC2347o) | interfaceC6988n2.C(playlistEditFragment);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new C3110y(interfaceC2347o, 1, playlistEditFragment);
                interfaceC6988n2.t(objA);
            }
            p308oi.a aVar3 = (p308oi.a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(613165857);
            boolean zC2 = interfaceC6988n2.C(playlistEditFragment);
            Object objA2 = interfaceC6988n2.A();
            InterfaceC7000t0<Pair<Integer, Integer>> interfaceC7000t1 = this.f39118x;
            if (zC2 || objA2 == c0912a) {
                objA2 = new Ta.Y(playlistEditFragment, 2, interfaceC7000t1);
                interfaceC6988n2.t(objA2);
            }
            p308oi.a aVar4 = (p308oi.a) objA2;
            Object objC = A.b.c(interfaceC6988n2, 613139798);
            if (objC == c0912a) {
                objC = new Z0(interfaceC7000t1);
                interfaceC6988n2.t(objC);
            }
            p308oi.p pVar = (p308oi.p) objC;
            interfaceC6988n2.J();
            interfaceC6988n2.P(613187565);
            boolean zC3 = interfaceC6988n2.C(interfaceC2347o);
            Object objA3 = interfaceC6988n2.A();
            if (zC3 || objA3 == c0912a) {
                objA3 = new C3266a1(interfaceC2347o, 0, this.f39119y);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            p453w7.C.a(c2100x0, this.f39112e, jVarX1, hVarC, hVarC2, pair, aVar3, aVar4, pVar, (p308oi.l) objA3, interfaceC6988n2, 100690944);
            E1.M.c(C2062f1.s(aVar, this.f39114g), interfaceC6988n2);
            interfaceC6988n2.P(613202618);
            if (playlistEditFragment.A1().isAnthemEnabled() && !this.f39115h) {
                O0.i iVarS = C2062f1.s(aVar, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35832r);
                p337q7.j jVarX2 = PlaylistEditFragment.x1(playlistEditFragment, playlistEditFragment.y1(), interfaceC6988n2);
                com.apple.android.music.ui.modal.Y0 y10 = this.f39116j;
                interfaceC6988n2.P(613221998);
                boolean zC4 = interfaceC6988n2.C(playlistEditFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC4 || objA4 == c0912a) {
                    objA4 = new R4.n(playlistEditFragment, 3);
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                C6572i.a(iVarS, (p308oi.l) objA4, y10.f50829a, jVarX2, null, interfaceC6988n2, 0, 16);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
