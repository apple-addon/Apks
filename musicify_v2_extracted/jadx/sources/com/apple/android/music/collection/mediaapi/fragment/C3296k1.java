package com.apple.android.music.collection.mediaapi.fragment;

import H.C1155c;
import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3296k1 implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<Boolean> f39209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39210c;

    public C3296k1(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, p506z0.D1 d10) {
        this.f39208a = interfaceC7000t0;
        this.f39209b = d10;
        this.f39210c = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
        H.U AnimatedVisibility = u9;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
        HashMap<String, String> map = PlaylistEditFragment.f38861e;
        InterfaceC7000t0 interfaceC7000t0 = this.f39208a;
        String str = (String) interfaceC7000t0.getValue();
        interfaceC6988n2.P(-1713177753);
        Object objA = interfaceC6988n2.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new Sa.T(5);
            interfaceC6988n2.t(objA);
        }
        interfaceC6988n2.J();
        C1155c.b(str, null, (p308oi.l) objA, null, null, null, H0.i.c(-1364444612, true, new C3293j1(this.f39210c, interfaceC7000t0, this.f39209b), interfaceC6988n2), interfaceC6988n2, 1573248, 58);
        return Unit.f62964a;
    }
}
