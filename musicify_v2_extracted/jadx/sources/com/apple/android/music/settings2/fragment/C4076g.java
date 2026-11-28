package com.apple.android.music.settings2.fragment;

import Sa.d0;
import Sb.C2305w;
import U.InterfaceC2404d;
import Vb.t0;
import java.util.Collection;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4076g implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f49544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2305w f49545b;

    public C4076g(d0 d0Var, C2305w c2305w) {
        this.f49544a = d0Var;
        this.f49545b = c2305w;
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
            AccountSettingsSubscriptionFragmentKt.g(interfaceC6988n2, 0);
            d0 d0Var = this.f49544a;
            String str = d0Var.f19278f;
            interfaceC6988n2.P(-545734937);
            if (str != null) {
                AccountSettingsSubscriptionFragmentKt.f(str, interfaceC6988n2, 0);
                Unit unit = Unit.f62964a;
            }
            interfaceC6988n2.J();
            if (!((Collection) d0Var.f19279g).isEmpty()) {
                AccountSettingsSubscriptionFragmentKt.b(H0.i.c(458026494, true, new t0(d0Var, 1, this.f49545b), interfaceC6988n2), interfaceC6988n2, 6);
            }
        }
        return Unit.f62964a;
    }
}
