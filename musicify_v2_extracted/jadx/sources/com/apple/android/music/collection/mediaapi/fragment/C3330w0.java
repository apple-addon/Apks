package com.apple.android.music.collection.mediaapi.fragment;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3330w0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditCoverFragment f39313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f39314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f39315c;

    public C3330w0(PlaylistEditCoverFragment playlistEditCoverFragment, ArrayList arrayList, InterfaceC7000t0 interfaceC7000t0) {
        this.f39313a = playlistEditCoverFragment;
        this.f39314b = arrayList;
        this.f39315c = interfaceC7000t0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-852492242);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = this.f39314b;
                interfaceC6988n2.t(objA);
            }
            List list = (List) objA;
            interfaceC6988n2.J();
            PlaylistEditCoverFragment playlistEditCoverFragment = this.f39313a;
            H0.h hVarC = H0.i.c(-185543646, true, new C3327v0(playlistEditCoverFragment), interfaceC6988n2);
            interfaceC6988n2.P(-852488232);
            boolean zC = interfaceC6988n2.C(playlistEditCoverFragment);
            Object objA2 = interfaceC6988n2.A();
            if (zC || objA2 == c0912a) {
                objA2 = new p033b9.N(playlistEditCoverFragment, 2, this.f39315c);
                interfaceC6988n2.t(objA2);
            }
            p308oi.a aVar = (p308oi.a) objA2;
            Object objC = A.b.c(interfaceC6988n2, -852489959);
            if (objC == c0912a) {
                objC = new p024b0.A(1);
                interfaceC6988n2.t(objC);
            }
            interfaceC6988n2.J();
            Sb.E.a(hVarC, list, false, aVar, (p308oi.l) objC, interfaceC6988n2, 24582, 4);
        }
        return Unit.f62964a;
    }
}
