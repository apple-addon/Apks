package com.apple.android.music.utils;

import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p712ja.C19418a1;
import p712ja.C19422c;

/* JADX INFO: renamed from: com.apple.android.music.utils.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15599z<T> implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f52873a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f52874b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C15484C f52875c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ WebViewModel.C11241b.b f52876d;

    public C15599z(boolean z10, boolean z11, C15484C c15484c, WebViewModel.C11241b.b bVar) {
        this.f52873a = z10;
        this.f52874b = z11;
        this.f52875c = c15484c;
        this.f52876d = bVar;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) {
        CarrierCheckResponse carrierCheck = (CarrierCheckResponse) obj;
        C19981l.m26525g(carrierCheck, "carrierCheck");
        C15597y.f52845s = carrierCheck.isBundlePartner();
        carrierCheck.isSuccess();
        Objects.toString(carrierCheck.getCarrierStatus());
        if (!carrierCheck.isSuccess() || !C15597y.f52845s || carrierCheck.getCarrierStatus() == null || carrierCheck.getCarrierStatus() == CarrierStatus.UNKNOWN) {
            this.f52875c.m19292a();
            return;
        }
        carrierCheck.getCarrierDisplayName();
        carrierCheck.getCarrierCodeName();
        String carrierCodeName = carrierCheck.getCarrierCodeName();
        if (carrierCodeName == null) {
            carrierCodeName = "";
        }
        C19418a1.f62237a.getClass();
        C19418a1.m25769j().m25683h(C19418a1.f62238b, carrierCodeName);
        String carrierDisplayName = carrierCheck.getCarrierDisplayName();
        C19418a1.m25769j().m25683h(C19418a1.f62239c, carrierDisplayName != null ? carrierDisplayName : "");
        CarrierStatus carrierStatus = carrierCheck.getCarrierStatus();
        if (carrierStatus != null) {
            C19418a1.m25769j().m25683h(C19418a1.f62241e, carrierStatus.name());
        }
        carrierCheck.getFuseCarrierOfferMonths();
        CarrierStatus carrierStatus2 = carrierCheck.getCarrierStatus();
        CarrierStatus carrierStatus3 = CarrierStatus.IN_PILOT;
        if (carrierStatus2 == carrierStatus3 && (!this.f52873a || this.f52874b)) {
            this.f52875c.m19292a();
            return;
        }
        if (carrierCheck.getCarrierStatus() == carrierStatus3 && this.f52873a) {
            Boolean bool = Boolean.TRUE;
            C19422c.f62314b0 = bool;
            C19422c.f62311a.getClass();
            C19422c.m25780f().m25683h(C19422c.f62299O, bool);
        }
        WebViewModel.C11241b.b bVar = this.f52876d;
        if (bVar != null) {
            bVar.f41090a.postJs("javascript:Android.carrierCheckRequestFinished();");
        }
        C15484C c15484c = this.f52875c;
        carrierCheck.getCarrierCodeName();
        C15597y c15597y = c15484c.f52442a;
        c15597y.f52850e = carrierCheck.getCarrierStatus();
        c15597y.m19488b();
    }
}
