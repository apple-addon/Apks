package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class U1 implements android.content.SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.I1 f17649a;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(android.content.SharedPreferences r3, java.lang.String r4) {
            r2 = this;
            Re.I1 r2 = r2.f17649a
            Re.R0 r3 = r2.f18141a
            Re.j r3 = r3.f17595g
            Re.S<java.lang.Boolean> r0 = Re.I.f17380k1
            r1 = 0
            boolean r3 = r3.r(r1, r0)
            java.lang.String r0 = "IABTCF_TCString"
            if (r3 != 0) goto L18
            boolean r3 = java.util.Objects.equals(r4, r0)
            if (r3 == 0) goto L2f
            goto L30
        L18:
            boolean r3 = java.util.Objects.equals(r4, r0)
            if (r3 != 0) goto L30
            java.lang.String r3 = "IABTCF_gdprApplies"
            boolean r3 = java.util.Objects.equals(r4, r3)
            if (r3 != 0) goto L30
            java.lang.String r3 = "IABTCF_EnableAdvertiserConsentMode"
            boolean r3 = java.util.Objects.equals(r4, r3)
            if (r3 == 0) goto L2f
            goto L30
        L2f:
            return
        L30:
            Re.m0 r3 = r2.j()
            java.lang.String r4 = "IABTCF_TCString change picked up in listener."
            Re.o0 r3 = r3.f17987H
            r3.b(r4)
            Re.d2 r2 = r2.f17423X
            p283ne.C5538m.h(r2)
            r3 = 500(0x1f4, double:2.47E-321)
            r2.b(r3)
            return
    }
}
