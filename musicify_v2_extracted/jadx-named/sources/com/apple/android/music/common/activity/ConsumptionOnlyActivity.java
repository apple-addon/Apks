package com.apple.android.music.common.activity;

import ai.C8541r;
import android.content.Intent;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10955a;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Error;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000A.C0001b;
import p087E.C0911a;
import p177I6.C2282P;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;", "Lcom/apple/android/music/common/activity/y;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConsumptionOnlyActivity extends ActivityC11817y {

    /* JADX INFO: renamed from: Y0 */
    public final String f42395Y0 = "ConsumptionOnlyActivity";

    /* JADX INFO: renamed from: Z0 */
    public boolean f42396Z0;

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.ConsumptionOnlyActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$onSignInSuccessful$1", m24904f = "ConsumptionOnlyActivity.kt", m24905l = {C13449BR.drawableResId}, m24906m = "invokeSuspend")
    public static final class C11757a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42397a;

        public C11757a(Continuation<? super C11757a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConsumptionOnlyActivity.this.new C11757a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11757a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42397a;
            ConsumptionOnlyActivity consumptionOnlyActivity = ConsumptionOnlyActivity.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C4777a c4777a = C4777a.f15977a;
                    this.f42397a = 1;
                    c4777a.getClass();
                    if (C4777a.m7050d(c4777a, true, this, 2) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C4777a.f15977a.getClass();
                ConsumptionOnlyActivity.m15984Z0(consumptionOnlyActivity, C4777a.m7056j());
            } catch (Exception unused) {
                String str = consumptionOnlyActivity.f42395Y0;
                consumptionOnlyActivity.m15649o0(false);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public static final void m15984Z0(ConsumptionOnlyActivity consumptionOnlyActivity, boolean z10) {
        if (consumptionOnlyActivity.isFinishing()) {
            return;
        }
        consumptionOnlyActivity.m15649o0(false);
        if (z10) {
            Intent intent = new Intent(consumptionOnlyActivity, (Class<?>) MainActivity.class);
            intent.addFlags(268435456);
            consumptionOnlyActivity.startActivity(intent);
            consumptionOnlyActivity.finish();
            return;
        }
        if (consumptionOnlyActivity.f42396Z0 && consumptionOnlyActivity.m12337M().m12158E("b") == null) {
            consumptionOnlyActivity.f42396Z0 = false;
            ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(consumptionOnlyActivity.getString(R.string.ok), null));
            cVarM3638d.f41406a = consumptionOnlyActivity.getString(R.string.consumption_only_title);
            cVarM3638d.f41407b = consumptionOnlyActivity.getString(R.string.consumption_only_message_dialog);
            cVarM3638d.f41408c = arrayList;
            consumptionOnlyActivity.mo15647l0(cVarM3638d);
        }
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: c0 */
    public final Loader getF50480T0() {
        return (Loader) findViewById(R.id.activity_loader);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: g0 */
    public final void mo15642g0(Error error) {
        super.mo15642g0(error);
        this.f42396Z0 = true;
        m15649o0(true);
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C11757a(null), 3);
    }

    @Override // com.apple.android.music.common.activity.ActivityC11817y, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.welcome_offer);
        findViewById(R.id.signin).setVisibility(8);
        findViewById(R.id.close_button).setOnClickListener(new ViewOnClickListenerC11730B(this, 0));
        CustomTextButton customTextButton = (CustomTextButton) findViewById(R.id.offer_btn);
        ((CustomTextButton) findViewById(R.id.offer_btn)).setText(C0001b.m7g() ? R.string.account_sign_out : R.string.sign_in);
        customTextButton.setOnClickListener(new ViewOnClickListenerC10955a(this, 1));
        CustomTextView customTextView = (CustomTextView) findViewById(R.id.title);
        if (customTextView != null) {
            customTextView.setText(R.string.consumption_only_title);
        }
        CustomTextView customTextView2 = (CustomTextView) findViewById(R.id.message);
        if (customTextView2 != null) {
            customTextView2.setText(R.string.consumption_only_message);
        }
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C11754C(this, null), 3);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStart() {
        super.onStart();
        m15659X();
        m15655S();
    }

    @Override // com.apple.android.music.common.activity.ActivityC11817y, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStop() {
        m15660Y();
        super.onStop();
    }
}
