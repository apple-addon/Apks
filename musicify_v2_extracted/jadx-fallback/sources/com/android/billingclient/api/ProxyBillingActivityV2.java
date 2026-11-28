package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@com.google.android.apps.common.proguard.UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivityV2 extends p089e.i {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p152h.g f37610W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public p152h.g f37611X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p152h.g f37612Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p152h.g f37613Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p152h.g f37614a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p152h.g f37615b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public android.os.ResultReceiver f37616c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public android.os.ResultReceiver f37617d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public android.os.ResultReceiver f37618e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public android.os.ResultReceiver f37619f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public android.os.ResultReceiver f37620g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public android.os.ResultReceiver f37621h0;

    public ProxyBillingActivityV2() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final k2.d.a M() {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 36
            r2 = 33
            r3 = 1
            r4 = 34
            if (r0 < r1) goto L21
            k2.d$a r1 = new k2.d$a
            android.app.ActivityOptions r5 = android.app.ActivityOptions.makeBasic()
            r1.<init>(r5)
            if (r0 < r4) goto L1b
            r0 = 3
            p215k2.b.b(r5, r0)
            return r1
        L1b:
            if (r0 < r2) goto L20
            p215k2.c.a(r5, r3)
        L20:
            return r1
        L21:
            if (r0 < r4) goto L38
            k2.d$a r1 = new k2.d$a
            android.app.ActivityOptions r5 = android.app.ActivityOptions.makeBasic()
            r1.<init>(r5)
            if (r0 < r4) goto L32
            p215k2.b.b(r5, r3)
            return r1
        L32:
            if (r0 < r2) goto L37
            p215k2.c.a(r5, r3)
        L37:
            return r1
        L38:
            r0 = 0
            return r0
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r12) {
            r11 = this;
            super.onCreate(r12)
            i.g r0 = new i.g
            r0.<init>()
            K2.K r1 = new K2.K
            r1.<init>(r11)
            h.c r0 = r11.L(r0, r1)
            h.g r0 = (p152h.g) r0
            r11.f37610W = r0
            i.g r0 = new i.g
            r0.<init>()
            M0.k r1 = new M0.k
            r1.<init>(r11)
            h.c r0 = r11.L(r0, r1)
            h.g r0 = (p152h.g) r0
            r11.f37611X = r0
            i.g r0 = new i.g
            r0.<init>()
            O6.a r1 = new O6.a
            r1.<init>(r11)
            h.c r0 = r11.L(r0, r1)
            h.g r0 = (p152h.g) r0
            r11.f37612Y = r0
            i.g r0 = new i.g
            r0.<init>()
            E5.b r1 = new E5.b
            r1.<init>(r11)
            h.c r0 = r11.L(r0, r1)
            h.g r0 = (p152h.g) r0
            r11.f37613Z = r0
            i.g r0 = new i.g
            r0.<init>()
            Df.d r1 = new Df.d
            r1.<init>(r11)
            h.c r0 = r11.L(r0, r1)
            h.g r0 = (p152h.g) r0
            r11.f37614a0 = r0
            i.g r0 = new i.g
            r0.<init>()
            E6.a r1 = new E6.a
            r1.<init>()
            r1.f3198a = r11
            h.c r0 = r11.L(r0, r1)
            h.g r0 = (p152h.g) r0
            r11.f37615b0 = r0
            java.lang.String r0 = "subscription_management_action_result_receiver"
            java.lang.String r1 = "billing_program_information_dialog_result_receiver"
            java.lang.String r2 = "launch_external_link_result_receiver"
            java.lang.String r3 = "external_offer_flow_result_receiver"
            java.lang.String r4 = "external_payment_dialog_result_receiver"
            java.lang.String r5 = "alternative_billing_only_dialog_result_receiver"
            if (r12 != 0) goto L1ee
            java.lang.String r12 = "ProxyBillingActivityV2"
            java.lang.String r6 = "Launching Play Store billing dialog"
            com.google.android.gms.internal.play_billing.C.g(r12, r6)
            android.content.Intent r12 = r11.getIntent()
            java.lang.String r6 = "ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT"
            boolean r12 = r12.hasExtra(r6)
            java.lang.String r7 = "pendingIntent.intentSender"
            java.lang.String r8 = "pendingIntent"
            r9 = 0
            r10 = 0
            if (r12 == 0) goto Lc7
            android.content.Intent r12 = r11.getIntent()
            android.os.Parcelable r12 = r12.getParcelableExtra(r6)
            android.app.PendingIntent r12 = (android.app.PendingIntent) r12
            android.content.Intent r0 = r11.getIntent()
            android.os.Parcelable r0 = r0.getParcelableExtra(r5)
            android.os.ResultReceiver r0 = (android.os.ResultReceiver) r0
            r11.f37616c0 = r0
            h.g r11 = r11.f37610W
            kotlin.jvm.internal.l.g(r12, r8)
            android.content.IntentSender r12 = r12.getIntentSender()
            kotlin.jvm.internal.l.f(r12, r7)
            h.j r0 = new h.j
            r0.<init>(r12, r9, r10, r10)
            k2.d$a r12 = M()
            r11.a(r0, r12)
            return
        Lc7:
            android.content.Intent r12 = r11.getIntent()
            java.lang.String r5 = "external_payment_dialog_pending_intent"
            boolean r12 = r12.hasExtra(r5)
            if (r12 == 0) goto L102
            android.content.Intent r12 = r11.getIntent()
            android.os.Parcelable r12 = r12.getParcelableExtra(r5)
            android.app.PendingIntent r12 = (android.app.PendingIntent) r12
            android.content.Intent r0 = r11.getIntent()
            android.os.Parcelable r0 = r0.getParcelableExtra(r4)
            android.os.ResultReceiver r0 = (android.os.ResultReceiver) r0
            r11.f37617d0 = r0
            h.g r11 = r11.f37611X
            kotlin.jvm.internal.l.g(r12, r8)
            android.content.IntentSender r12 = r12.getIntentSender()
            kotlin.jvm.internal.l.f(r12, r7)
            h.j r0 = new h.j
            r0.<init>(r12, r9, r10, r10)
            k2.d$a r12 = M()
            r11.a(r0, r12)
            return
        L102:
            android.content.Intent r12 = r11.getIntent()
            java.lang.String r4 = "external_offer_flow_pending_intent"
            boolean r12 = r12.hasExtra(r4)
            if (r12 == 0) goto L13d
            android.content.Intent r12 = r11.getIntent()
            android.os.Parcelable r12 = r12.getParcelableExtra(r4)
            android.app.PendingIntent r12 = (android.app.PendingIntent) r12
            android.content.Intent r0 = r11.getIntent()
            android.os.Parcelable r0 = r0.getParcelableExtra(r3)
            android.os.ResultReceiver r0 = (android.os.ResultReceiver) r0
            r11.f37618e0 = r0
            h.g r11 = r11.f37612Y
            kotlin.jvm.internal.l.g(r12, r8)
            android.content.IntentSender r12 = r12.getIntentSender()
            kotlin.jvm.internal.l.f(r12, r7)
            h.j r0 = new h.j
            r0.<init>(r12, r9, r10, r10)
            k2.d$a r12 = M()
            r11.a(r0, r12)
            return
        L13d:
            android.content.Intent r12 = r11.getIntent()
            java.lang.String r3 = "launch_external_link_flow_pending_intent"
            boolean r12 = r12.hasExtra(r3)
            if (r12 == 0) goto L178
            android.content.Intent r12 = r11.getIntent()
            android.os.Parcelable r12 = r12.getParcelableExtra(r3)
            android.app.PendingIntent r12 = (android.app.PendingIntent) r12
            android.content.Intent r0 = r11.getIntent()
            android.os.Parcelable r0 = r0.getParcelableExtra(r2)
            android.os.ResultReceiver r0 = (android.os.ResultReceiver) r0
            r11.f37619f0 = r0
            h.g r11 = r11.f37613Z
            kotlin.jvm.internal.l.g(r12, r8)
            android.content.IntentSender r12 = r12.getIntentSender()
            kotlin.jvm.internal.l.f(r12, r7)
            h.j r0 = new h.j
            r0.<init>(r12, r9, r10, r10)
            k2.d$a r12 = M()
            r11.a(r0, r12)
            return
        L178:
            android.content.Intent r12 = r11.getIntent()
            java.lang.String r2 = "billing_program_information_dialog_pending_intent"
            boolean r12 = r12.hasExtra(r2)
            if (r12 == 0) goto L1b3
            android.content.Intent r12 = r11.getIntent()
            android.os.Parcelable r12 = r12.getParcelableExtra(r2)
            android.app.PendingIntent r12 = (android.app.PendingIntent) r12
            android.content.Intent r0 = r11.getIntent()
            android.os.Parcelable r0 = r0.getParcelableExtra(r1)
            android.os.ResultReceiver r0 = (android.os.ResultReceiver) r0
            r11.f37620g0 = r0
            h.g r11 = r11.f37614a0
            kotlin.jvm.internal.l.g(r12, r8)
            android.content.IntentSender r12 = r12.getIntentSender()
            kotlin.jvm.internal.l.f(r12, r7)
            h.j r0 = new h.j
            r0.<init>(r12, r9, r10, r10)
            k2.d$a r12 = M()
            r11.a(r0, r12)
            return
        L1b3:
            android.content.Intent r12 = r11.getIntent()
            java.lang.String r1 = "SUBSCRIPTION_MANAGEMENT_INTENT"
            boolean r12 = r12.hasExtra(r1)
            if (r12 == 0) goto L242
            android.content.Intent r12 = r11.getIntent()
            android.os.Parcelable r12 = r12.getParcelableExtra(r1)
            android.app.PendingIntent r12 = (android.app.PendingIntent) r12
            android.content.Intent r1 = r11.getIntent()
            android.os.Parcelable r0 = r1.getParcelableExtra(r0)
            android.os.ResultReceiver r0 = (android.os.ResultReceiver) r0
            r11.f37621h0 = r0
            h.g r11 = r11.f37615b0
            kotlin.jvm.internal.l.g(r12, r8)
            android.content.IntentSender r12 = r12.getIntentSender()
            kotlin.jvm.internal.l.f(r12, r7)
            h.j r0 = new h.j
            r0.<init>(r12, r9, r10, r10)
            k2.d$a r12 = M()
            r11.a(r0, r12)
            return
        L1ee:
            boolean r6 = r12.containsKey(r5)
            if (r6 == 0) goto L1fc
            android.os.Parcelable r5 = r12.getParcelable(r5)
            android.os.ResultReceiver r5 = (android.os.ResultReceiver) r5
            r11.f37616c0 = r5
        L1fc:
            boolean r5 = r12.containsKey(r4)
            if (r5 == 0) goto L20a
            android.os.Parcelable r4 = r12.getParcelable(r4)
            android.os.ResultReceiver r4 = (android.os.ResultReceiver) r4
            r11.f37617d0 = r4
        L20a:
            boolean r4 = r12.containsKey(r3)
            if (r4 == 0) goto L218
            android.os.Parcelable r3 = r12.getParcelable(r3)
            android.os.ResultReceiver r3 = (android.os.ResultReceiver) r3
            r11.f37618e0 = r3
        L218:
            boolean r3 = r12.containsKey(r2)
            if (r3 == 0) goto L226
            android.os.Parcelable r2 = r12.getParcelable(r2)
            android.os.ResultReceiver r2 = (android.os.ResultReceiver) r2
            r11.f37619f0 = r2
        L226:
            boolean r2 = r12.containsKey(r1)
            if (r2 == 0) goto L234
            android.os.Parcelable r1 = r12.getParcelable(r1)
            android.os.ResultReceiver r1 = (android.os.ResultReceiver) r1
            r11.f37620g0 = r1
        L234:
            boolean r1 = r12.containsKey(r0)
            if (r1 == 0) goto L242
            android.os.Parcelable r12 = r12.getParcelable(r0)
            android.os.ResultReceiver r12 = (android.os.ResultReceiver) r12
            r11.f37621h0 = r12
        L242:
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            android.os.ResultReceiver r0 = r2.f37616c0
            if (r0 == 0) goto Lc
            java.lang.String r1 = "alternative_billing_only_dialog_result_receiver"
            r3.putParcelable(r1, r0)
        Lc:
            android.os.ResultReceiver r0 = r2.f37617d0
            if (r0 == 0) goto L15
            java.lang.String r1 = "external_payment_dialog_result_receiver"
            r3.putParcelable(r1, r0)
        L15:
            android.os.ResultReceiver r0 = r2.f37618e0
            if (r0 == 0) goto L1e
            java.lang.String r1 = "external_offer_flow_result_receiver"
            r3.putParcelable(r1, r0)
        L1e:
            android.os.ResultReceiver r0 = r2.f37619f0
            if (r0 == 0) goto L27
            java.lang.String r1 = "launch_external_link_result_receiver"
            r3.putParcelable(r1, r0)
        L27:
            android.os.ResultReceiver r0 = r2.f37620g0
            if (r0 == 0) goto L30
            java.lang.String r1 = "billing_program_information_dialog_result_receiver"
            r3.putParcelable(r1, r0)
        L30:
            android.os.ResultReceiver r2 = r2.f37621h0
            if (r2 == 0) goto L39
            java.lang.String r0 = "subscription_management_action_result_receiver"
            r3.putParcelable(r0, r2)
        L39:
            return
    }
}
