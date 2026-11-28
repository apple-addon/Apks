package com.apple.android.music.common.activity;

import I6.P;
import Nj.C1699g;
import android.content.Intent;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC3264a;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Error;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;", "Lcom/apple/android/music/common/activity/y;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConsumptionOnlyActivity extends y {

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final String f41203Y0 = "ConsumptionOnlyActivity";

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public boolean f41204Z0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$onSignInSuccessful$1", f = "ConsumptionOnlyActivity.kt", l = {BR.drawableResId}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41205a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConsumptionOnlyActivity.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41205a;
            ConsumptionOnlyActivity consumptionOnlyActivity = ConsumptionOnlyActivity.this;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    Qb.a aVar2 = Qb.a.f15781a;
                    this.f41205a = 1;
                    aVar2.getClass();
                    if (Qb.a.d(aVar2, true, this, 2) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                Qb.a.f15781a.getClass();
                ConsumptionOnlyActivity.Z0(consumptionOnlyActivity, Qb.a.j());
            } catch (Exception unused) {
                String str = consumptionOnlyActivity.f41203Y0;
                consumptionOnlyActivity.o0(false);
            }
            return Unit.f62964a;
        }
    }

    public static final void Z0(ConsumptionOnlyActivity consumptionOnlyActivity, boolean z10) {
        if (consumptionOnlyActivity.isFinishing()) {
            return;
        }
        consumptionOnlyActivity.o0(false);
        if (z10) {
            Intent intent = new Intent(consumptionOnlyActivity, (Class<?>) MainActivity.class);
            intent.addFlags(268435456);
            consumptionOnlyActivity.startActivity(intent);
            consumptionOnlyActivity.finish();
            return;
        }
        if (consumptionOnlyActivity.f41204Z0 && consumptionOnlyActivity.M().E("b") == null) {
            consumptionOnlyActivity.f41204Z0 = false;
            ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
            C3368b.c cVarD = P.d(arrayList, new C3368b.d(consumptionOnlyActivity.getString(R.string.ok), null));
            cVarD.f40223a = consumptionOnlyActivity.getString(R.string.consumption_only_title);
            cVarD.f40224b = consumptionOnlyActivity.getString(R.string.consumption_only_message_dialog);
            cVarD.f40225c = arrayList;
            consumptionOnlyActivity.l0(cVarD);
        }
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: c0 */
    public final Loader getF49113T0() {
        return (Loader) findViewById(R.id.activity_loader);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void g0(Error error) {
        super.g0(error);
        this.f41204Z0 = true;
        o0(true);
        C1699g.c(E.a.g(this), null, null, new a(null), 3);
    }

    @Override // com.apple.android.music.common.activity.y, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.welcome_offer);
        findViewById(R.id.signin).setVisibility(8);
        findViewById(R.id.close_button).setOnClickListener(new B(this, 0));
        CustomTextButton customTextButton = (CustomTextButton) findViewById(R.id.offer_btn);
        ((CustomTextButton) findViewById(R.id.offer_btn)).setText(A.b.g() ? R.string.account_sign_out : R.string.sign_in);
        customTextButton.setOnClickListener(new ViewOnClickListenerC3264a(this, 1));
        CustomTextView customTextView = (CustomTextView) findViewById(R.id.title);
        if (customTextView != null) {
            customTextView.setText(R.string.consumption_only_title);
        }
        CustomTextView customTextView2 = (CustomTextView) findViewById(R.id.message);
        if (customTextView2 != null) {
            customTextView2.setText(R.string.consumption_only_message);
        }
        C1699g.c(E.a.g(this), null, null, new C(this, null), 3);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
        super.onStart();
        X();
        S();
    }

    @Override // com.apple.android.music.common.activity.y, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
        Y();
        super.onStop();
    }
}
