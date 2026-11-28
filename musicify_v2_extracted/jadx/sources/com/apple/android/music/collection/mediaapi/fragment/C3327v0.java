package com.apple.android.music.collection.mediaapi.fragment;

import K.C1550o;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3327v0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditCoverFragment f39307a;

    public C3327v0(PlaylistEditCoverFragment playlistEditCoverFragment) {
        this.f39307a = playlistEditCoverFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            interfaceC6988n2.P(-1541425023);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C1550o(5);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarB = p447w1.v.b(aVar, false, (p308oi.l) objA);
            String string = this.f39307a.getString(R.string.select_cover);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            S5.b(string, iVarB, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131064);
        }
        return Unit.f62964a;
    }
}
