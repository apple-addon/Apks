package com.apple.android.music.utils;

import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import java.util.Objects;
import p202ja.C5107c;

/* JADX INFO: renamed from: com.apple.android.music.utils.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4186z<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f51489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f51490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C f51491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewModel.b.C0474b f51492d;

    public C4186z(boolean z10, boolean z11, C c10, WebViewModel.b.C0474b c0474b) {
        this.f51489a = z10;
        this.f51490b = z11;
        this.f51491c = c10;
        this.f51492d = c0474b;
    }

    @Override // Dh.e
    public final void accept(Object obj) {
        CarrierCheckResponse carrierCheck = (CarrierCheckResponse) obj;
        kotlin.jvm.internal.l.g(carrierCheck, "carrierCheck");
        C4184y.f51462s = carrierCheck.isBundlePartner();
        carrierCheck.isSuccess();
        Objects.toString(carrierCheck.getCarrierStatus());
        if (!carrierCheck.isSuccess() || !C4184y.f51462s || carrierCheck.getCarrierStatus() == null || carrierCheck.getCarrierStatus() == CarrierStatus.UNKNOWN) {
            this.f51491c.a();
            return;
        }
        carrierCheck.getCarrierDisplayName();
        carrierCheck.getCarrierCodeName();
        String carrierCodeName = carrierCheck.getCarrierCodeName();
        if (carrierCodeName == null) {
            carrierCodeName = "";
        }
        p202ja.a1.f60659a.getClass();
        p202ja.a1.j().h(p202ja.a1.f60660b, carrierCodeName);
        String carrierDisplayName = carrierCheck.getCarrierDisplayName();
        p202ja.a1.j().h(p202ja.a1.f60661c, carrierDisplayName != null ? carrierDisplayName : "");
        CarrierStatus carrierStatus = carrierCheck.getCarrierStatus();
        if (carrierStatus != null) {
            p202ja.a1.j().h(p202ja.a1.f60663e, carrierStatus.name());
        }
        carrierCheck.getFuseCarrierOfferMonths();
        CarrierStatus carrierStatus2 = carrierCheck.getCarrierStatus();
        CarrierStatus carrierStatus3 = CarrierStatus.IN_PILOT;
        if (carrierStatus2 == carrierStatus3 && (!this.f51489a || this.f51490b)) {
            this.f51491c.a();
            return;
        }
        if (carrierCheck.getCarrierStatus() == carrierStatus3 && this.f51489a) {
            Boolean bool = Boolean.TRUE;
            C5107c.f60734b0 = bool;
            C5107c.f60731a.getClass();
            C5107c.f().h(C5107c.f60719O, bool);
        }
        WebViewModel.b.C0474b c0474b = this.f51492d;
        if (c0474b != null) {
            c0474b.f39910a.postJs("javascript:Android.carrierCheckRequestFinished();");
        }
        C c10 = this.f51491c;
        carrierCheck.getCarrierCodeName();
        C4184y c4184y = c10.f51064a;
        c4184y.f51467e = carrierCheck.getCarrierStatus();
        c4184y.b();
    }
}
