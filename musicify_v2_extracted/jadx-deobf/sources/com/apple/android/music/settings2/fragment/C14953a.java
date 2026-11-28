package com.apple.android.music.settings2.fragment;

import android.view.textclassifier.TextClassification;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p388Sa.C5796d0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14953a implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50907a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f50908b;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f50907a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                AccountSettingsSubscriptionFragmentKt.m18995h((C5796d0) this.f50908b, interfaceC25604n, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                interfaceC25604n.mo31810P(950061013);
                String strValueOf = String.valueOf(((TextClassification) this.f50908b).getLabel());
                interfaceC25604n.mo31804J();
                return strValueOf;
        }
    }
}
