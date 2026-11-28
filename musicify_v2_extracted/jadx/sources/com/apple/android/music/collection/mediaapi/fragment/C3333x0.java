package com.apple.android.music.collection.mediaapi.fragment;

import K.C1565w;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import V0.C2558y;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3333x0 implements p308oi.q<S.R0, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditCoverFragment f39323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f39324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39326d;

    public C3333x0(PlaylistEditCoverFragment playlistEditCoverFragment, InterfaceC7000t0<String> interfaceC7000t0, InterfaceC7000t0<Boolean> interfaceC7000t1, InterfaceC7000t0<Boolean> interfaceC7000t2) {
        this.f39323a = playlistEditCoverFragment;
        this.f39324b = interfaceC7000t0;
        this.f39325c = interfaceC7000t1;
        this.f39326d = interfaceC7000t2;
    }

    @Override // p308oi.q
    public final Unit invoke(S.R0 r10, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10 = 1;
        S.R0 values = r10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(values, "values");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(values) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i iVarB = C1565w.b(S.O0.e(K.i1.c(S.O0.j(O0.i.a.f14365a, 0.0f, values.d(), 0.0f, 0.0f, 13), K.i1.b(interfaceC6988n2), true, true), ExtensionsKt.e(values, 0.0f, 38, 0.0f, 0.0f, interfaceC6988n2, 13)), C2558y.f23310h, V0.a0.f23213a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarB, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
            InterfaceC7000t0<String> interfaceC7000t0 = this.f39324b;
            String value = interfaceC7000t0.getValue();
            boolean zBooleanValue = this.f39325c.getValue().booleanValue();
            interfaceC6988n2.P(-1541357678);
            PlaylistEditCoverFragment playlistEditCoverFragment = this.f39323a;
            boolean zC = interfaceC6988n2.C(playlistEditCoverFragment);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new Ba.a0(playlistEditCoverFragment, 4);
                interfaceC6988n2.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1541374067);
            boolean zC2 = interfaceC6988n2.C(playlistEditCoverFragment);
            Object objA2 = interfaceC6988n2.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new p005a3.b(playlistEditCoverFragment, this.f39326d, interfaceC7000t0, i10);
                interfaceC6988n2.t(objA2);
            }
            p308oi.l lVar2 = (p308oi.l) objA2;
            Object objC = A.b.c(interfaceC6988n2, -1541359864);
            if (objC == c0912a) {
                objC = new Ba.c0(interfaceC7000t0, 4);
                interfaceC6988n2.t(objC);
            }
            interfaceC6988n2.J();
            playlistEditCoverFragment.t1(value, lVar, lVar2, (p308oi.l) objC, zBooleanValue, interfaceC6988n2, 24582);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
