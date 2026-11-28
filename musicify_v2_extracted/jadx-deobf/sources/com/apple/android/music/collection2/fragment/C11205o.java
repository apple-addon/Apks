package com.apple.android.music.collection2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p149Gj.C1727r;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p803oi.InterfaceC21238q;
import p880t7.EnumC23294d;
import p912v7.C23701p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11205o implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20704w f40969a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f40970b;

    public C11205o(C20704w c20704w, long j10) {
        this.f40969a = c20704w;
        this.f40970b = j10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i modifier = interfaceC4280i;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(modifier, "modifier");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(modifier) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23701p.m30063h(C1727r.m2953c(C5589f1.m8193d(modifier, 1.0f), this.f40969a, EnumC23294d.ExtendGradient), this.f40970b, 0.0f, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
