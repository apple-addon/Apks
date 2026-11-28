package com.apple.android.music.collection.mediaapi.fragment;

import K.C1565w;
import Nj.C1699g;
import S.C2062f1;
import V0.C2558y;
import X.C2677d;
import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3307o0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditCoverFragment f39231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f39233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2677d f39234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p277n7.a.C0776a f39235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f39236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f39237g;

    public C3307o0(PlaylistEditCoverFragment playlistEditCoverFragment, int i10, Nj.G g10, C2677d c2677d, p277n7.a.C0776a c0776a, boolean z10, p308oi.l lVar) {
        this.f39231a = playlistEditCoverFragment;
        this.f39232b = i10;
        this.f39233c = g10;
        this.f39234d = c2677d;
        this.f39235e = c0776a;
        this.f39236f = z10;
        this.f39237g = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            interfaceC6988n2.P(-1511178320);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new I.c1(4);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarA = p447w1.v.a(aVar, (p308oi.l) objA);
            PlaylistEditCoverFragment playlistEditCoverFragment = this.f39231a;
            O0.i iVarB = C1565w.b(C2062f1.s(C2062f1.f(iVarA, playlistEditCoverFragment.f38844c), playlistEditCoverFragment.f38844c), C2558y.f23310h, V0.a0.f23213a);
            interfaceC6988n2.P(-1511173481);
            final int i10 = this.f39232b;
            boolean zE = interfaceC6988n2.e(i10);
            final Nj.G g10 = this.f39233c;
            boolean zC = zE | interfaceC6988n2.C(g10);
            final C2677d c2677d = this.f39234d;
            boolean zO = zC | interfaceC6988n2.O(c2677d);
            Object objA2 = interfaceC6988n2.A();
            if (zO || objA2 == c0912a) {
                objA2 = new p308oi.a() { // from class: com.apple.android.music.collection.mediaapi.fragment.l0
                    @Override // p308oi.a
                    public final Object invoke() {
                        HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                        C1699g.c(g10, null, null, new C3304n0(c2677d, i10, null), 3);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            O0.i iVarC = K.U.c(iVarB, false, null, null, (p308oi.a) objA2, 15);
            p277n7.a.C0776a c0776a = this.f39235e;
            if (c0776a.f65772i != null) {
                interfaceC6988n2.P(398541254);
                boolean zIsPlaylistCollaborator = playlistEditCoverFragment.x1().isPlaylistCollaborator();
                interfaceC6988n2.P(-1511155991);
                boolean zC2 = interfaceC6988n2.C(playlistEditCoverFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new Ba.K(playlistEditCoverFragment, 2);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                p453w7.i0.a(iVarC, c0776a, zIsPlaylistCollaborator, (p308oi.a) objA3, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(398880766);
                String str = (String) C4.f.c(playlistEditCoverFragment.x1().getTitleToShow(), interfaceC6988n2).getValue();
                interfaceC6988n2.P(-1511142994);
                p308oi.l<String, Unit> lVar = this.f39237g;
                boolean zO2 = interfaceC6988n2.O(lVar);
                Object objA4 = interfaceC6988n2.A();
                if (zO2 || objA4 == c0912a) {
                    objA4 = new C3301m0(lVar, 0);
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                p453w7.c0.a(iVarC, c0776a, str, this.f39236f, (p308oi.l) objA4, null, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
