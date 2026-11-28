package com.android.billingclient.api;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.C17307C;
import kotlin.jvm.internal.C19981l;
import p081Df.C0853d;
import p093E5.C1000b;
import p094E6.C1002a;
import p215K2.C3094K;
import p253M0.C3578k;
import p300O6.C4398a;
import p609e.ActivityC18198i;
import p661h.C18838g;
import p661h.C18841j;
import p681i.C19027g;
import p725k2.C19644d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivityV2 extends ActivityC18198i {

    /* JADX INFO: renamed from: W */
    public C18838g f38199W;

    /* JADX INFO: renamed from: X */
    public C18838g f38200X;

    /* JADX INFO: renamed from: Y */
    public C18838g f38201Y;

    /* JADX INFO: renamed from: Z */
    public C18838g f38202Z;

    /* JADX INFO: renamed from: a0 */
    public C18838g f38203a0;

    /* JADX INFO: renamed from: b0 */
    public C18838g f38204b0;

    /* JADX INFO: renamed from: c0 */
    public ResultReceiver f38205c0;

    /* JADX INFO: renamed from: d0 */
    public ResultReceiver f38206d0;

    /* JADX INFO: renamed from: e0 */
    public ResultReceiver f38207e0;

    /* JADX INFO: renamed from: f0 */
    public ResultReceiver f38208f0;

    /* JADX INFO: renamed from: g0 */
    public ResultReceiver f38209g0;

    /* JADX INFO: renamed from: h0 */
    public ResultReceiver f38210h0;

    /* JADX INFO: renamed from: M */
    public static final C19644d.a m14996M() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 36) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            C19644d.a aVar = new C19644d.a(activityOptionsMakeBasic);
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
        C19644d.a aVar2 = new C19644d.a(activityOptionsMakeBasic2);
        if (i10 >= 34) {
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityStartMode(1);
            return aVar2;
        }
        if (i10 >= 33) {
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityLaunchAllowed(true);
        }
        return aVar2;
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f38199W = (C18838g) m24215L(new C19027g(), new C3094K(this));
        this.f38200X = (C18838g) m24215L(new C19027g(), new C3578k(this));
        this.f38201Y = (C18838g) m24215L(new C19027g(), new C4398a(this));
        this.f38202Z = (C18838g) m24215L(new C19027g(), new C1000b(this));
        this.f38203a0 = (C18838g) m24215L(new C19027g(), new C0853d(this));
        C19027g c19027g = new C19027g();
        C1002a c1002a = new C1002a();
        c1002a.f3203a = this;
        this.f38204b0 = (C18838g) m24215L(c19027g, c1002a);
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f38205c0 = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f38206d0 = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f38207e0 = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.f38208f0 = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
            }
            if (bundle.containsKey("billing_program_information_dialog_result_receiver")) {
                this.f38209g0 = (ResultReceiver) bundle.getParcelable("billing_program_information_dialog_result_receiver");
            }
            if (bundle.containsKey("subscription_management_action_result_receiver")) {
                this.f38210h0 = (ResultReceiver) bundle.getParcelable("subscription_management_action_result_receiver");
                return;
            }
            return;
        }
        C17307C.m21794g("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f38205c0 = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            C18838g c18838g = this.f38199W;
            C19981l.m26525g(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            C19981l.m26524f(intentSender, "pendingIntent.intentSender");
            c18838g.mo12333a(new C18841j(intentSender, null, 0, 0), m14996M());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f38206d0 = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            C18838g c18838g2 = this.f38200X;
            C19981l.m26525g(pendingIntent2, "pendingIntent");
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            C19981l.m26524f(intentSender2, "pendingIntent.intentSender");
            c18838g2.mo12333a(new C18841j(intentSender2, null, 0, 0), m14996M());
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f38207e0 = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            C18838g c18838g3 = this.f38201Y;
            C19981l.m26525g(pendingIntent3, "pendingIntent");
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            C19981l.m26524f(intentSender3, "pendingIntent.intentSender");
            c18838g3.mo12333a(new C18841j(intentSender3, null, 0, 0), m14996M());
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.f38208f0 = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            C18838g c18838g4 = this.f38202Z;
            C19981l.m26525g(pendingIntent4, "pendingIntent");
            IntentSender intentSender4 = pendingIntent4.getIntentSender();
            C19981l.m26524f(intentSender4, "pendingIntent.intentSender");
            c18838g4.mo12333a(new C18841j(intentSender4, null, 0, 0), m14996M());
            return;
        }
        if (getIntent().hasExtra("billing_program_information_dialog_pending_intent")) {
            PendingIntent pendingIntent5 = (PendingIntent) getIntent().getParcelableExtra("billing_program_information_dialog_pending_intent");
            this.f38209g0 = (ResultReceiver) getIntent().getParcelableExtra("billing_program_information_dialog_result_receiver");
            C18838g c18838g5 = this.f38203a0;
            C19981l.m26525g(pendingIntent5, "pendingIntent");
            IntentSender intentSender5 = pendingIntent5.getIntentSender();
            C19981l.m26524f(intentSender5, "pendingIntent.intentSender");
            c18838g5.mo12333a(new C18841j(intentSender5, null, 0, 0), m14996M());
            return;
        }
        if (getIntent().hasExtra("SUBSCRIPTION_MANAGEMENT_INTENT")) {
            PendingIntent pendingIntent6 = (PendingIntent) getIntent().getParcelableExtra("SUBSCRIPTION_MANAGEMENT_INTENT");
            this.f38210h0 = (ResultReceiver) getIntent().getParcelableExtra("subscription_management_action_result_receiver");
            C18838g c18838g6 = this.f38204b0;
            C19981l.m26525g(pendingIntent6, "pendingIntent");
            IntentSender intentSender6 = pendingIntent6.getIntentSender();
            C19981l.m26524f(intentSender6, "pendingIntent.intentSender");
            c18838g6.mo12333a(new C18841j(intentSender6, null, 0, 0), m14996M());
        }
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f38205c0;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f38206d0;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f38207e0;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.f38208f0;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
        ResultReceiver resultReceiver5 = this.f38209g0;
        if (resultReceiver5 != null) {
            bundle.putParcelable("billing_program_information_dialog_result_receiver", resultReceiver5);
        }
        ResultReceiver resultReceiver6 = this.f38210h0;
        if (resultReceiver6 != null) {
            bundle.putParcelable("subscription_management_action_result_receiver", resultReceiver6);
        }
    }
}
