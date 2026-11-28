package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p548a9.C8462s;
import p567b9.C9870W;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12527k implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<String> f44677a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f44678b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ICloudCVVVerificationFragment f44679c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ITunesAccountPaymentInfoResponse f44680d;

    public C12527k(InterfaceC25623t0<String> interfaceC25623t0, boolean z10, ICloudCVVVerificationFragment iCloudCVVVerificationFragment, ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse) {
        this.f44677a = interfaceC25623t0;
        this.f44678b = z10;
        this.f44679c = iCloudCVVVerificationFragment;
        this.f44680d = iTunesAccountPaymentInfoResponse;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A PreferenceCard = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = ICloudCVVVerificationFragment.f44629f;
            final InterfaceC25623t0<String> interfaceC25623t0 = this.f44677a;
            String value = interfaceC25623t0.getValue();
            interfaceC25604n2.mo31810P(-1091487297);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C9870W(interfaceC25623t0, 0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            interfaceC25604n2.mo31804J();
            String strM6520s = C4303q.m6520s(interfaceC25604n2, this.f44678b ? R.string.family_invite_enter_cvv_edit_hint : R.string.family_invite_enter_verification_code_edit_hint);
            interfaceC25604n2.mo31810P(-1091472181);
            final ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f44679c;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(iCloudCVVVerificationFragment);
            final ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = this.f44680d;
            boolean zMo31797C = zMo31809O2 | interfaceC25604n2.mo31797C(iTunesAccountPaymentInfoResponse) | interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: b9.X
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        int i11 = ICloudCVVVerificationFragment.f44629f;
                        iCloudCVVVerificationFragment.m16385y1(iTunesAccountPaymentInfoResponse, (String) interfaceC25623t0.getValue());
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C8462s.m10971c(value, interfaceC21233l, null, null, null, strM6520s, false, 3, 7, (InterfaceC21222a) objMo31795A2, null, interfaceC25604n2, 113246208, 0, 1116);
        }
        return Unit.f64582a;
    }
}
