package com.apple.android.music.ui.modal;

import S.C2057e;
import S.C2099x;
import S.C2103z;
import Sb.C2298v;
import V0.AbstractC2555v;
import V0.C2558y;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import kotlin.Pair;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p453w7.C6574k;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4110m implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditViewModel f50959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.p1 f50960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D1<Float> f50961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p337q7.j f50962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M0.q<p453w7.p0> f50963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50964f;

    public C4110m(PlaylistEditViewModel playlistEditViewModel, K.p1 p1Var, D1 d10, p337q7.j jVar, M0.q qVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f50959a = playlistEditViewModel;
        this.f50960b = p1Var;
        this.f50961c = d10;
        this.f50962d = jVar;
        this.f50963e = qVar;
        this.f50964f = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
        H.U AnimatedVisibility = u9;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
        O0.i.a aVar = O0.i.a.f14365a;
        C2057e.l lVar = C2057e.f18733c;
        O0.e.a aVar2 = O0.c.a.f14350m;
        C2103z c2103zA = C2099x.a(lVar, aVar2, interfaceC6988n2, 0);
        int iHashCode = Long.hashCode(interfaceC6988n2.m());
        p506z0.J0 j0Q = interfaceC6988n2.q();
        O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
        InterfaceC5563g.f66765I.getClass();
        o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n2.k() == null) {
            Nj.K.g();
            throw null;
        }
        interfaceC6988n2.G();
        if (interfaceC6988n2.g()) {
            interfaceC6988n2.H(aVar3);
        } else {
            interfaceC6988n2.r();
        }
        InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
        H1.c(c2103zA, cVar, interfaceC6988n2);
        InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
        H1.c(j0Q, eVar, interfaceC6988n2);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
        H1.a(interfaceC6988n2, numValueOf, bVar);
        InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
        H1.b(interfaceC6988n2, c0784a);
        InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
        H1.c(iVarC, dVar, interfaceC6988n2);
        PlaylistEditViewModel playlistEditViewModel = this.f50959a;
        C6574k.a(playlistEditViewModel.isFeatureInBeta(), interfaceC6988n2, 0);
        O0.i iVarC2 = K.i1.c(aVar, this.f50960b, true, true);
        final float fFloatValue = this.f50961c.getValue().floatValue();
        kotlin.jvm.internal.l.g(iVarC2, "<this>");
        O0.i iVarC3 = S0.l.c(V0.L.a(iVarC2, new I.c1(3)), new p308oi.l() { // from class: Ta.X
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                drawWithContent.Z1();
                float f10 = fFloatValue;
                if (f10 > 0.0f) {
                    X0.e.J1(drawWithContent, AbstractC2555v.a.h(new Pair[]{new Pair(Float.valueOf(0.2f), new C2558y(C2558y.f23310h)), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.f23304b))}, 0.0f, f10, 10), 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.c() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10))), 0.0f, null, null, 6, 58);
                }
                return Unit.f62964a;
            }
        });
        C2103z c2103zA2 = C2099x.a(lVar, aVar2, interfaceC6988n2, 0);
        int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
        p506z0.J0 j0Q2 = interfaceC6988n2.q();
        O0.i iVarC4 = O0.h.c(iVarC3, interfaceC6988n2);
        if (interfaceC6988n2.k() == null) {
            Nj.K.g();
            throw null;
        }
        interfaceC6988n2.G();
        if (interfaceC6988n2.g()) {
            interfaceC6988n2.H(aVar3);
        } else {
            interfaceC6988n2.r();
        }
        H1.c(c2103zA2, cVar, interfaceC6988n2);
        H1.c(j0Q2, eVar, interfaceC6988n2);
        F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
        H1.c(iVarC4, dVar, interfaceC6988n2);
        interfaceC6988n2.P(-709297408);
        J9.a playlistEditSession = playlistEditViewModel.getPlaylistEditSession();
        int iNumOfItems = playlistEditSession != null ? playlistEditSession.numOfItems() : 0;
        InterfaceC7000t0 interfaceC7000t0 = this.f50964f;
        if (iNumOfItems == 0) {
            p453w7.g0.a(playlistEditViewModel.getIdeasList(), !Ta.a0.d((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue()), 0, interfaceC6988n2, 0);
        }
        interfaceC6988n2.J();
        interfaceC6988n2.P(-709281225);
        J9.a playlistEditSession2 = playlistEditViewModel.getPlaylistEditSession();
        if ((playlistEditSession2 != null ? playlistEditSession2.numOfItems() : 0) > 0) {
            p378s7.D.a(playlistEditViewModel.getQuickActionData(((String) C4.f.c(playlistEditViewModel.getTitleToShow(), interfaceC6988n2).getValue()).length() == 0), !Ta.a0.d((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue()), interfaceC6988n2, 0);
        }
        interfaceC6988n2.J();
        p453w7.o0.a(this.f50962d, this.f50963e, 0, !Ta.a0.d((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue()), interfaceC6988n2, 0);
        C2298v.f20504a.a(interfaceC6988n2, 6);
        interfaceC6988n2.u();
        interfaceC6988n2.u();
        return Unit.f62964a;
    }
}
