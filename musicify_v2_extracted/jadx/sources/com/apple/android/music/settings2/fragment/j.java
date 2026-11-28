package com.apple.android.music.settings2.fragment;

import F7.C1126e;
import Sa.e0;
import U.InterfaceC2404d;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<e0> f49550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1126e f49551b;

    public j(List list, C1126e c1126e) {
        this.f49550a = list;
        this.f49551b = c1126e;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            AccountSettingsSubscriptionFragmentKt.b(H0.i.c(1406377834, true, new i(this.f49550a, this.f49551b), interfaceC6988n2), interfaceC6988n2, 6);
        }
        return Unit.f62964a;
    }
}
