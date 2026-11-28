package com.apple.android.music.settings2.fragment;

import Sa.d0;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4075f implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f49543a;

    public C4075f(d0 d0Var) {
        this.f49543a = d0Var;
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
            AccountSettingsSubscriptionFragmentKt.f(O1.q.s(interfaceC6988n2, R.string.account_your_subscription), interfaceC6988n2, 0);
            d0 d0Var = this.f49543a;
            AccountSettingsSubscriptionFragmentKt.b(H0.i.c(-1620281740, true, new C4074e(d0Var), interfaceC6988n2), interfaceC6988n2, 6);
            String str = d0Var.f19277e;
            if (str != null) {
                AccountSettingsSubscriptionFragmentKt.e(new C7015c(str), interfaceC6988n2, 0);
            }
        }
        return Unit.f62964a;
    }
}
