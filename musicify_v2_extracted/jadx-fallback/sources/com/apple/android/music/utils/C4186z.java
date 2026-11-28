package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4186z<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f51489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f51490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C f51491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.WebViewModel.b.C0474b f51492d;

    public C4186z(boolean r1, boolean r2, com.apple.android.music.utils.C r3, com.apple.android.music.commerce.WebViewModel.b.C0474b r4) {
            r0 = this;
            r0.<init>()
            r0.f51489a = r1
            r0.f51490b = r2
            r0.f51491c = r3
            r0.f51492d = r4
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Object r5) {
            r4 = this;
            com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse r5 = (com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse) r5
            java.lang.String r0 = "carrierCheck"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r5.isBundlePartner()
            com.apple.android.music.utils.C4184y.f51462s = r0
            r5.isSuccess()
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = r5.getCarrierStatus()
            java.util.Objects.toString(r0)
            boolean r0 = r5.isSuccess()
            if (r0 == 0) goto Lc1
            boolean r0 = com.apple.android.music.utils.C4184y.f51462s
            if (r0 == 0) goto Lc1
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = r5.getCarrierStatus()
            if (r0 == 0) goto Lc1
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = r5.getCarrierStatus()
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.UNKNOWN
            if (r0 == r1) goto Lc1
            r5.getCarrierDisplayName()
            r5.getCarrierCodeName()
            java.lang.String r0 = r5.getCarrierCodeName()
            java.lang.String r1 = ""
            if (r0 != 0) goto L3e
            r0 = r1
        L3e:
            ja.a1 r2 = p202ja.a1.f60659a
            r2.getClass()
            ja.E0 r2 = p202ja.a1.j()
            O2.e$a<java.lang.String> r3 = p202ja.a1.f60660b
            r2.h(r3, r0)
            java.lang.String r0 = r5.getCarrierDisplayName()
            if (r0 != 0) goto L53
            goto L54
        L53:
            r1 = r0
        L54:
            ja.E0 r0 = p202ja.a1.j()
            O2.e$a<java.lang.String> r2 = p202ja.a1.f60661c
            r0.h(r2, r1)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = r5.getCarrierStatus()
            if (r0 == 0) goto L70
            ja.E0 r1 = p202ja.a1.j()
            O2.e$a<java.lang.String> r2 = p202ja.a1.f60663e
            java.lang.String r0 = r0.name()
            r1.h(r2, r0)
        L70:
            r5.getFuseCarrierOfferMonths()
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = r5.getCarrierStatus()
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.IN_PILOT
            if (r0 != r1) goto L89
            boolean r0 = r4.f51489a
            if (r0 == 0) goto L83
            boolean r0 = r4.f51490b
            if (r0 == 0) goto L89
        L83:
            com.apple.android.music.utils.C r4 = r4.f51491c
            r4.a()
            return
        L89:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = r5.getCarrierStatus()
            if (r0 != r1) goto La5
            boolean r0 = r4.f51489a
            if (r0 == 0) goto La5
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            p202ja.C5107c.f60734b0 = r0
            ja.c r1 = p202ja.C5107c.f60731a
            r1.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60719O
            r1.h(r2, r0)
        La5:
            com.apple.android.music.commerce.WebViewModel$b$b r0 = r4.f51492d
            if (r0 == 0) goto Lb0
            com.apple.android.music.commerce.WebViewModel r0 = r0.f39910a
            java.lang.String r1 = "javascript:Android.carrierCheckRequestFinished();"
            r0.postJs(r1)
        Lb0:
            com.apple.android.music.utils.C r4 = r4.f51491c
            r5.getCarrierCodeName()
            com.apple.android.music.utils.y r4 = r4.f51064a
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r5 = r5.getCarrierStatus()
            r4.f51467e = r5
            r4.b()
            return
        Lc1:
            com.apple.android.music.utils.C r4 = r4.f51491c
            r4.a()
            return
    }
}
