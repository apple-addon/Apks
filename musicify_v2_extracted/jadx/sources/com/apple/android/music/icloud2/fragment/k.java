package com.apple.android.music.icloud2.fragment;

import S.A;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import kotlin.Unit;
import p011a9.s;
import p033b9.W;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f43459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f43460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ICloudCVVVerificationFragment f43461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ITunesAccountPaymentInfoResponse f43462d;

    public k(InterfaceC7000t0<String> interfaceC7000t0, boolean z10, ICloudCVVVerificationFragment iCloudCVVVerificationFragment, ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse) {
        this.f43459a = interfaceC7000t0;
        this.f43460b = z10;
        this.f43461c = iCloudCVVVerificationFragment;
        this.f43462d = iTunesAccountPaymentInfoResponse;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A PreferenceCard = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = ICloudCVVVerificationFragment.f43411f;
            final InterfaceC7000t0<String> interfaceC7000t0 = this.f43459a;
            String value = interfaceC7000t0.getValue();
            interfaceC6988n2.P(-1091487297);
            boolean zO = interfaceC6988n2.O(interfaceC7000t0);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new W(interfaceC7000t0, 0);
                interfaceC6988n2.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            interfaceC6988n2.J();
            String strS = O1.q.s(interfaceC6988n2, this.f43460b ? R.string.family_invite_enter_cvv_edit_hint : R.string.family_invite_enter_verification_code_edit_hint);
            interfaceC6988n2.P(-1091472181);
            final ICloudCVVVerificationFragment iCloudCVVVerificationFragment = this.f43461c;
            boolean zO2 = interfaceC6988n2.O(iCloudCVVVerificationFragment);
            final ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = this.f43462d;
            boolean zC = zO2 | interfaceC6988n2.C(iTunesAccountPaymentInfoResponse) | interfaceC6988n2.O(interfaceC7000t0);
            Object objA2 = interfaceC6988n2.A();
            if (zC || objA2 == c0912a) {
                objA2 = new p308oi.a() { // from class: b9.X
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.a
                    public final Object invoke() {
                        int i11 = ICloudCVVVerificationFragment.f43411f;
                        iCloudCVVVerificationFragment.y1(iTunesAccountPaymentInfoResponse, (String) interfaceC7000t0.getValue());
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            s.c(value, lVar, null, null, null, strS, false, 3, 7, (p308oi.a) objA2, null, interfaceC6988n2, 113246208, 0, 1116);
        }
        return Unit.f62964a;
    }
}
