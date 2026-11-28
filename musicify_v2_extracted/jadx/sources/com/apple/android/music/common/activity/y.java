package com.apple.android.music.common.activity;

import Nj.C1699g;
import Nj.Y;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.utils.C4184y;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.c1;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import p202ja.C5107c;
import p202ja.C5119i;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class y extends BaseActivity implements p396t6.b {

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public static final /* synthetic */ int f41336X0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public Uri f41337S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public boolean f41338T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f41339U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public boolean f41340V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public p396t6.a f41341W0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Continuation<SubscriptionOffers> {
        @Override // kotlin.coroutines.Continuation
        public final p108ei.e getContext() {
            Xj.c cVar = Y.f13596a;
            return Uj.q.f22955a;
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            int i10 = y.f41336X0;
            Objects.toString(obj);
        }
    }

    public final void Y0() {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 5122);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final boolean e0() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c();
        if (AppleMusicApplication.f()) {
            finish();
            return false;
        }
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.b.t(this, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, null, null, null, ClickEvent.ClickActionDetail.BACK.getActionDetail());
        j0(null);
        return false;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final String getMetricPageContext() {
        return Event.PageContext.Entry.name();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final String getRefApp() {
        boolean zBooleanValue;
        if (C5107c.f60726V) {
            zBooleanValue = true;
        } else {
            C5107c.f60731a.getClass();
            zBooleanValue = ((Boolean) C5107c.f().d(C5107c.f60739e, Boolean.FALSE)).booleanValue();
        }
        if (!zBooleanValue) {
            C5107c.f60726V = true;
            C5107c.f60731a.getClass();
            C5107c.f().h(C5107c.f60739e, Boolean.TRUE);
            Xj.c cVar = Y.f13596a;
            C5107c.b bVar = (C5107c.b) C1699g.d(Xj.b.f26480b, new C5119i(2, null));
            if (bVar.f60765a) {
                if (bVar.f60766b) {
                    return "music_shell_manual_update";
                }
            } else if (!bVar.f60767c) {
                return "music_shell_auto_update";
            }
        }
        return null;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48913l0() {
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0128  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        Intent intentE;
        a1.m();
        int i12 = 1001;
        if (i10 != 1001) {
            if (i10 == 21) {
                a0(this, new Y9.i(this, 5));
                return;
            } else {
                super.onActivityResult(i10, i11, intent);
                return;
            }
        }
        M9.s.a aVarA = null;
        if (i11 != -1) {
            if (i11 == 0) {
                intentE = new Intent(this, (Class<?>) MainContentActivity.class);
                intentE.putExtra("intent_destination_id", R.id.top_level_home_page);
            } else if (!isTaskRoot()) {
                finish();
                return;
            } else {
                intentE = new Intent(this, (Class<?>) MainContentActivity.class);
                intentE.putExtra("intent_destination_id", R.id.top_level_home_page);
            }
            i12 = 0;
        } else if (intent != null) {
            if (intent.hasExtra("key_needs_family_setup")) {
                intentE = new Intent(this, (Class<?>) MainContentActivity.class);
                intentE.putExtra("intent_start_navigation_tab", R.id.family_info_fragment);
                intentE.putExtra("username", intent.getStringExtra("username"));
                intentE.putExtra("password", intent.getStringExtra("password"));
            } else if (intent.hasExtra("key_needs_subscription_management")) {
                intentE = new Intent(this, (Class<?>) AccountSettingsSubscriptionActivity.class);
            } else {
                if (intent.hasExtra("key_cancel_url")) {
                    i0(new G7.a(intent.getStringExtra("key_cancel_url"), true));
                    return;
                }
                if (intent.hasExtra("key_close_goto_url")) {
                    String stringExtra = intent.getStringExtra("key_close_goto_url");
                    Uri uri = Uri.parse(stringExtra);
                    if (intent.getBooleanExtra("key_close_goto_url_internal", true)) {
                        aVarA = c1.a(this, uri, true);
                        intentE = null;
                    } else {
                        if (!isTaskRoot()) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", uri);
                            if (intent2.resolveActivity(getPackageManager()) != null) {
                                startActivity(intent2);
                            }
                            finish();
                            return;
                        }
                        Intent intent3 = new Intent(this, (Class<?>) MainContentActivity.class);
                        intent3.putExtra("intent_destination_id", R.id.top_level_new_page);
                        intent3.putExtra("key_close_goto_url", stringExtra);
                        intentE = intent3;
                    }
                } else {
                    if (intent.hasExtra("page_context")) {
                        String stringExtra2 = intent.getStringExtra("page_context");
                        String stringExtra3 = intent.getStringExtra("key_carrier_status");
                        if (stringExtra2 != null && stringExtra2.equals("carrier") && stringExtra3 != null && C4184y.c.STATUS_CANCEL.name().equals(stringExtra3)) {
                            String str = J0.f51139a;
                            HashMap map = new HashMap();
                            if ("splash" == "splash") {
                                map.put("reason", "welcomeAppLaunch");
                            }
                            intentE = J0.e(this, "subscribe", "splash", null, "welcome", map);
                        }
                    } else if (intent.hasExtra("key_terms_result")) {
                        intent.getStringExtra("key_terms_result_details");
                        super.onActivityResult(i10, i11, intent);
                        intentE = null;
                    }
                    if (!isTaskRoot()) {
                        finish();
                        return;
                    } else {
                        intentE = new Intent(this, (Class<?>) MainContentActivity.class);
                        intentE.putExtra("intent_destination_id", R.id.top_level_home_page);
                    }
                }
            }
            i12 = 0;
        } else if (!isTaskRoot()) {
            finish();
            return;
        } else {
            intentE = new Intent(this, (Class<?>) MainContentActivity.class);
            intentE.putExtra("intent_destination_id", R.id.top_level_home_page);
            i12 = 0;
        }
        if (M9.s.a(this, aVarA)) {
            if (i12 > 0) {
                this.f41340V0 = true;
                return;
            } else {
                this.f41339U0 = true;
                return;
            }
        }
        if (aVarA != null) {
            intentE = aVarA.f12368b;
        }
        if (intentE != null) {
            intentE.putExtra("startEnterTransition", -1);
            intentE.putExtra("startExitTransition", -1);
            intentE.putExtra("finishEnterTransition", -1);
            intentE.putExtra("finishExitTransition", -1);
            intentE.toString();
            s0(intentE, i12);
            if (i12 > 0) {
                this.f41340V0 = true;
            } else {
                this.f41339U0 = true;
            }
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Objects.toString(bundle);
        if (bundle != null) {
            boolean z10 = bundle.getBoolean("childActivityStarted", false);
            this.f41339U0 = z10;
            if (z10) {
                finish();
                return;
            }
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c();
        if (AppleMusicApplication.f()) {
            AppleMusicApplication.a.c();
            AppleMusicApplication.h();
            ViewDataBinding viewDataBindingE = androidx.databinding.g.e(this, R.layout.error_page);
            viewDataBindingE.f30564d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Y0();
            AppleMusicApplication.a.c();
            z zVar = new z(this, AppleMusicApplication.h());
            viewDataBindingE.j0(388, Boolean.TRUE);
            viewDataBindingE.j0(92, zVar);
            viewDataBindingE.j0(BR.showButton, Boolean.FALSE);
            return;
        }
        setContentView(R.layout.activity_entry_base);
        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null && intent.getExtras().containsKey("key_logout")) {
            this.f41338T0 = true;
        }
        C5107c.f60731a.getClass();
        if (((Boolean) C5107c.f().d(C5107c.f60737d, Boolean.FALSE)).booleanValue()) {
            toString();
        } else {
            p396t6.a aVar = new p396t6.a(this);
            this.f41341W0 = aVar;
            aVar.i1(this);
        }
        Qb.a.f15781a.getClass();
        if (Qb.a.j()) {
            return;
        }
        Qb.a.g(true, new a());
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        Y0();
        return super.onCreateView(str, context, attributeSet);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final void onRestart() {
        super.onRestart();
        R6.b.f("y", "On Restart " + this.f41340V0 + " / " + this.f41339U0 + "this = " + this, false);
        if (this.f41340V0) {
            this.f41340V0 = false;
        } else if (this.f41339U0) {
            finish();
        }
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("childActivityStarted", this.f41339U0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStop() {
        super.onStop();
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        Y0();
    }

    @Override // p396t6.b
    public final void u(int i10) {
        if (i10 == 0) {
            try {
                Bundle bundle = (Bundle) this.f41341W0.h1().f12486a;
                String string = bundle.getString("install_referrer");
                bundle.getLong("referrer_click_timestamp_seconds");
                bundle.getLong("install_begin_timestamp_seconds");
                bundle.getBoolean("google_play_instant");
                if (!this.f41338T0 && string != null && !string.isEmpty()) {
                    C5107c.f60731a.getClass();
                    C5107c.f().h(C5107c.f60750m, Boolean.TRUE);
                    try {
                        string = URLDecoder.decode(string, com.google.android.exoplayer2.C.UTF8_NAME);
                    } catch (UnsupportedEncodingException unused) {
                    }
                    String[] strArrSplit = string.split("&");
                    if (string.contains("utm_source")) {
                        String string2 = "";
                        for (String str : strArrSplit) {
                            if (str.contains("utm_source")) {
                                string2 = string2 + str.replace("utm_source=", "");
                            } else if (!str.contains("utm")) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(string2);
                                if (str.contains("=")) {
                                    str = "&" + str;
                                }
                                sb2.append(str);
                                string2 = sb2.toString();
                            }
                        }
                        if (!string2.isEmpty()) {
                            this.f41337S0 = Uri.parse(string2);
                        }
                    } else {
                        this.f41337S0 = Uri.parse(string);
                    }
                    if (string.contains("apple_link_success")) {
                        for (String str2 : strArrSplit) {
                            if (str2.contains("apple_link_success")) {
                                if (!"true".equals(str2.replace("apple_link_success=", ""))) {
                                    break;
                                }
                                a1.f60659a.getClass();
                                a1.j().h(a1.f60668j, Boolean.TRUE);
                                break;
                            }
                        }
                    }
                    Objects.toString(this.f41337S0);
                }
            } catch (RemoteException unused2) {
            } finally {
                toString();
            }
        } else if (i10 == 1 || i10 != 2) {
            toString();
        } else {
            toString();
        }
        p396t6.a aVar = this.f41341W0;
        if (aVar != null) {
            aVar.f76103b = 3;
            if (aVar.f76106e != null) {
                Log.isLoggable("InstallReferrerClient", 2);
                aVar.f76104c.unbindService(aVar.f76106e);
                aVar.f76106e = null;
            }
            aVar.f76105d = null;
        }
    }

    @Override // p396t6.b
    public final void A() {
    }
}
