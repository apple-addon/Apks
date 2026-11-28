package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements C3.C1004w.a, W0.i, androidx.fragment.app.M, Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8159a;

    public /* synthetic */ K0(java.lang.Object r1) {
            r0 = this;
            r0.f8159a = r1
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.M
    public void b(java.lang.String r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.Object r3 = r3.f8159a
            com.apple.android.music.commerce.fragments.C r3 = (com.apple.android.music.commerce.fragments.C) r3
            java.lang.String r4 = "sdk_auth_result_code"
            int r4 = r5.getInt(r4)
            java.lang.String r0 = "sdk_auth_result_data"
            android.os.Parcelable r5 = r5.getParcelable(r0)
            android.content.Intent r5 = (android.content.Intent) r5
            r3.toString()
            java.lang.String r0 = "');"
            java.lang.String r1 = "javascript:"
            if (r4 != 0) goto L78
            java.util.Objects.toString(r5)
            r2 = 0
            r3.O1(r2, r5)
            java.lang.String r2 = r3.f40059Q
            if (r2 == 0) goto L44
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = r3.f40059Q
            r2.append(r1)
            java.lang.String r1 = "('canceled', '"
            r2.append(r1)
            java.lang.String r1 = r3.f40058M
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r3.M1(r0)
        L44:
            if (r5 == 0) goto Lb3
            java.lang.String r0 = "music_user_token_error"
            boolean r1 = r5.hasExtra(r0)
            if (r1 == 0) goto Lb3
            Ca.d r1 = Ca.d.USER_CANCELLED
            int r1 = r1.a()
            int r0 = r5.getIntExtra(r0, r1)
            Ca.d r1 = Ca.d.NO_SUBSCRIPTION
            int r1 = r1.a()
            if (r0 == r1) goto L70
            Ca.d r1 = Ca.d.SUBSCRIPTION_EXPIRED
            int r1 = r1.a()
            if (r0 != r1) goto L69
            goto L70
        L69:
            r3.O1(r4, r5)
            com.apple.android.music.utils.ExtensionsKt.w(r3)
            return
        L70:
            java.lang.String r4 = r3.f40060T
            if (r4 == 0) goto Lb3
            r3.Q1()
            return
        L78:
            java.util.Objects.toString(r5)
            if (r5 == 0) goto Lb3
            java.lang.String r4 = "music_user_token"
            r5.getStringExtra(r4)
            r4 = -1
            r3.O1(r4, r5)
            java.lang.String r4 = r3.f40059Q
            if (r4 == 0) goto La9
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            java.lang.String r5 = r3.f40059Q
            r4.append(r5)
            java.lang.String r5 = "('success', '"
            r4.append(r5)
            java.lang.String r5 = r3.f40058M
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.M1(r4)
            goto Lb0
        La9:
            java.lang.String r4 = r3.f40060T
            if (r4 == 0) goto Lb0
            r3.Q1()
        Lb0:
            com.apple.android.music.utils.ExtensionsKt.w(r3)
        Lb3:
            return
    }

    @Override // W0.i
    public double h(double r8) {
            r7 = this;
            java.lang.Object r7 = r7.f8159a
            W0.o r7 = (W0.o) r7
            W0.i r0 = r7.f24712k
            double r1 = r0.h(r8)
            float r8 = r7.f24706e
            double r3 = (double) r8
            float r7 = r7.f24707f
            double r5 = (double) r7
            double r7 = p425ui.j.f(r1, r3, r5)
            return r7
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8159a
            J4.m4 r0 = (J4.m4) r0
            z3.f r0 = r0.f8812q
            r1.onAudioAttributesChanged(r0)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8159a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.pushnotifications.PushNotificationsHandler.c(r0, r1)
            return
    }
}
