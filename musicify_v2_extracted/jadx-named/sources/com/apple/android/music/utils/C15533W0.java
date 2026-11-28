package com.apple.android.music.utils;

import androidx.lifecycle.InterfaceC9131C;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.utils.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15533W0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F f52580a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC9131C f52581b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f52582c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a f52583d;

    public /* synthetic */ C15533W0(C19964F c19964f, InterfaceC9131C interfaceC9131C, long j10, InterfaceC21222a interfaceC21222a) {
        this.f52580a = c19964f;
        this.f52581b = interfaceC9131C;
        this.f52582c = j10;
        this.f52583d = interfaceC21222a;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [Nj.J0, T] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C19964F c19964f = this.f52580a;
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) c19964f.f64587a;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        c19964f.f64587a = C4101g.m6221c(C0911a.m1575g(this.f52581b), null, null, new C15542a1(this.f52582c, this.f52583d, null), 3);
        return Unit.f64582a;
    }
}
