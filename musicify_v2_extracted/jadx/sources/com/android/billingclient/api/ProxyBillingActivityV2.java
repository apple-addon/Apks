package com.android.billingclient.api;

import K2.K;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.C;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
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
    public ResultReceiver f37616c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ResultReceiver f37617d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ResultReceiver f37618e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ResultReceiver f37619f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ResultReceiver f37620g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ResultReceiver f37621h0;

    public static final k2.d.a M() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 36) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            k2.d.a aVar = new k2.d.a(activityOptionsMakeBasic);
            if (i10 >= 34) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
                return aVar;
            }
            if (i10 >= 33) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityLaunchAllowed(true);
            }
            return aVar;
        }
        if (i10 < 34) {
            return null;
        }
        ActivityOptions activityOptionsMakeBasic2 = ActivityOptions.makeBasic();
        k2.d.a aVar2 = new k2.d.a(activityOptionsMakeBasic2);
        if (i10 >= 34) {
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityStartMode(1);
            return aVar2;
        }
        if (i10 >= 33) {
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityLaunchAllowed(true);
        }
        return aVar2;
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f37610W = (p152h.g) L(new p171i.g(), new K(this));
        this.f37611X = (p152h.g) L(new p171i.g(), new M0.k(this));
        this.f37612Y = (p152h.g) L(new p171i.g(), new O6.a(this));
        this.f37613Z = (p152h.g) L(new p171i.g(), new E5.b(this));
        this.f37614a0 = (p152h.g) L(new p171i.g(), new Df.d(this));
        p171i.g gVar = new p171i.g();
        E6.a aVar = new E6.a();
        aVar.f3198a = this;
        this.f37615b0 = (p152h.g) L(gVar, aVar);
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f37616c0 = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f37617d0 = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f37618e0 = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.f37619f0 = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
            }
            if (bundle.containsKey("billing_program_information_dialog_result_receiver")) {
                this.f37620g0 = (ResultReceiver) bundle.getParcelable("billing_program_information_dialog_result_receiver");
            }
            if (bundle.containsKey("subscription_management_action_result_receiver")) {
                this.f37621h0 = (ResultReceiver) bundle.getParcelable("subscription_management_action_result_receiver");
                return;
            }
            return;
        }
        C.g("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f37616c0 = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            p152h.g gVar2 = this.f37610W;
            l.g(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            l.f(intentSender, "pendingIntent.intentSender");
            gVar2.a(new p152h.j(intentSender, null, 0, 0), M());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f37617d0 = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            p152h.g gVar3 = this.f37611X;
            l.g(pendingIntent2, "pendingIntent");
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            l.f(intentSender2, "pendingIntent.intentSender");
            gVar3.a(new p152h.j(intentSender2, null, 0, 0), M());
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f37618e0 = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            p152h.g gVar4 = this.f37612Y;
            l.g(pendingIntent3, "pendingIntent");
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            l.f(intentSender3, "pendingIntent.intentSender");
            gVar4.a(new p152h.j(intentSender3, null, 0, 0), M());
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.f37619f0 = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            p152h.g gVar5 = this.f37613Z;
            l.g(pendingIntent4, "pendingIntent");
            IntentSender intentSender4 = pendingIntent4.getIntentSender();
            l.f(intentSender4, "pendingIntent.intentSender");
            gVar5.a(new p152h.j(intentSender4, null, 0, 0), M());
            return;
        }
        if (getIntent().hasExtra("billing_program_information_dialog_pending_intent")) {
            PendingIntent pendingIntent5 = (PendingIntent) getIntent().getParcelableExtra("billing_program_information_dialog_pending_intent");
            this.f37620g0 = (ResultReceiver) getIntent().getParcelableExtra("billing_program_information_dialog_result_receiver");
            p152h.g gVar6 = this.f37614a0;
            l.g(pendingIntent5, "pendingIntent");
            IntentSender intentSender5 = pendingIntent5.getIntentSender();
            l.f(intentSender5, "pendingIntent.intentSender");
            gVar6.a(new p152h.j(intentSender5, null, 0, 0), M());
            return;
        }
        if (getIntent().hasExtra("SUBSCRIPTION_MANAGEMENT_INTENT")) {
            PendingIntent pendingIntent6 = (PendingIntent) getIntent().getParcelableExtra("SUBSCRIPTION_MANAGEMENT_INTENT");
            this.f37621h0 = (ResultReceiver) getIntent().getParcelableExtra("subscription_management_action_result_receiver");
            p152h.g gVar7 = this.f37615b0;
            l.g(pendingIntent6, "pendingIntent");
            IntentSender intentSender6 = pendingIntent6.getIntentSender();
            l.f(intentSender6, "pendingIntent.intentSender");
            gVar7.a(new p152h.j(intentSender6, null, 0, 0), M());
        }
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f37616c0;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f37617d0;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f37618e0;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.f37619f0;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
        ResultReceiver resultReceiver5 = this.f37620g0;
        if (resultReceiver5 != null) {
            bundle.putParcelable("billing_program_information_dialog_result_receiver", resultReceiver5);
        }
        ResultReceiver resultReceiver6 = this.f37621h0;
        if (resultReceiver6 != null) {
            bundle.putParcelable("subscription_management_action_result_receiver", resultReceiver6);
        }
    }
}
