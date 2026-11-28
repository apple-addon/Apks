package com.apple.android.music.common.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15548c1;
import com.apple.android.music.utils.C15597y;
import com.google.android.exoplayer2.C16311C;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import p137G7.C1573a;
import p262M9.C3674s;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p347Qb.C4777a;
import p363R6.C5033b;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p507Y9.C7958i;
import p625ei.InterfaceC18310e;
import p712ja.C19418a1;
import p712ja.C19422c;
import p712ja.C19440i;
import p879t6.C23289a;
import p879t6.InterfaceC23290b;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ActivityC11817y extends BaseActivity implements InterfaceC23290b {

    /* JADX INFO: renamed from: X0 */
    public static final /* synthetic */ int f42528X0 = 0;

    /* JADX INFO: renamed from: S0 */
    public Uri f42529S0;

    /* JADX INFO: renamed from: T0 */
    public boolean f42530T0;

    /* JADX INFO: renamed from: U0 */
    public boolean f42531U0;

    /* JADX INFO: renamed from: V0 */
    public boolean f42532V0;

    /* JADX INFO: renamed from: W0 */
    public C23289a f42533W0;

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Continuation<SubscriptionOffers> {
        @Override // kotlin.coroutines.Continuation
        public final InterfaceC18310e getContext() {
            C7858c c7858c = C4087Y.f13770a;
            return C6890q.f23247a;
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            int i10 = ActivityC11817y.f42528X0;
            Objects.toString(obj);
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m16004Y0() {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 5122);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: e0 */
    public final boolean mo15640e0() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c();
        if (AppleMusicApplication.m15183f()) {
            finish();
            return false;
        }
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        EnumC13331b.m16921t(this, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, null, null, null, ClickEvent.ClickActionDetail.BACK.getActionDetail());
        m15645j0(null);
        return false;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return Event.PageContext.Entry.name();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    public final String getRefApp() {
        boolean zBooleanValue;
        if (C19422c.f62306V) {
            zBooleanValue = true;
        } else {
            C19422c.f62311a.getClass();
            zBooleanValue = ((Boolean) C19422c.m25780f().m25679d(C19422c.f62319e, Boolean.FALSE)).booleanValue();
        }
        if (!zBooleanValue) {
            C19422c.f62306V = true;
            C19422c.f62311a.getClass();
            C19422c.m25780f().m25683h(C19422c.f62319e, Boolean.TRUE);
            C7858c c7858c = C4087Y.f13770a;
            C19422c.b bVar = (C19422c.b) C4101g.m6222d(ExecutorC7857b.f26834b, new C19440i(2, null));
            if (bVar.f62347a) {
                if (bVar.f62348b) {
                    return "music_shell_manual_update";
                }
            } else if (!bVar.f62349c) {
                return "music_shell_auto_update";
            }
        }
        return null;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50278l0() {
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0128  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        Intent intentM19361e;
        C19418a1.m25772m();
        int i12 = 1001;
        if (i10 != 1001) {
            if (i10 == 21) {
                m15636a0(this, new C7958i(this, 5));
                return;
            } else {
                super.onActivityResult(i10, i11, intent);
                return;
            }
        }
        C3674s.a aVarM19391a = null;
        if (i11 != -1) {
            if (i11 == 0) {
                intentM19361e = new Intent(this, (Class<?>) MainContentActivity.class);
                intentM19361e.putExtra("intent_destination_id", R.id.top_level_home_page);
            } else if (!isTaskRoot()) {
                finish();
                return;
            } else {
                intentM19361e = new Intent(this, (Class<?>) MainContentActivity.class);
                intentM19361e.putExtra("intent_destination_id", R.id.top_level_home_page);
            }
            i12 = 0;
        } else if (intent != null) {
            if (intent.hasExtra("key_needs_family_setup")) {
                intentM19361e = new Intent(this, (Class<?>) MainContentActivity.class);
                intentM19361e.putExtra("intent_start_navigation_tab", R.id.family_info_fragment);
                intentM19361e.putExtra("username", intent.getStringExtra("username"));
                intentM19361e.putExtra("password", intent.getStringExtra("password"));
            } else if (intent.hasExtra("key_needs_subscription_management")) {
                intentM19361e = new Intent(this, (Class<?>) AccountSettingsSubscriptionActivity.class);
            } else {
                if (intent.hasExtra("key_cancel_url")) {
                    m15644i0(new C1573a(intent.getStringExtra("key_cancel_url"), true));
                    return;
                }
                if (intent.hasExtra("key_close_goto_url")) {
                    String stringExtra = intent.getStringExtra("key_close_goto_url");
                    Uri uri = Uri.parse(stringExtra);
                    if (intent.getBooleanExtra("key_close_goto_url_internal", true)) {
                        aVarM19391a = C15548c1.m19391a(this, uri, true);
                        intentM19361e = null;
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
                        intentM19361e = intent3;
                    }
                } else {
                    if (intent.hasExtra("page_context")) {
                        String stringExtra2 = intent.getStringExtra("page_context");
                        String stringExtra3 = intent.getStringExtra("key_carrier_status");
                        if (stringExtra2 != null && stringExtra2.equals("carrier") && stringExtra3 != null && C15597y.c.STATUS_CANCEL.name().equals(stringExtra3)) {
                            String str = C15502J0.f52519a;
                            HashMap map = new HashMap();
                            if ("splash" == "splash") {
                                map.put("reason", "welcomeAppLaunch");
                            }
                            intentM19361e = C15502J0.m19361e(this, "subscribe", "splash", null, "welcome", map);
                        }
                    } else if (intent.hasExtra("key_terms_result")) {
                        intent.getStringExtra("key_terms_result_details");
                        super.onActivityResult(i10, i11, intent);
                        intentM19361e = null;
                    }
                    if (!isTaskRoot()) {
                        finish();
                        return;
                    } else {
                        intentM19361e = new Intent(this, (Class<?>) MainContentActivity.class);
                        intentM19361e.putExtra("intent_destination_id", R.id.top_level_home_page);
                    }
                }
            }
            i12 = 0;
        } else if (!isTaskRoot()) {
            finish();
            return;
        } else {
            intentM19361e = new Intent(this, (Class<?>) MainContentActivity.class);
            intentM19361e.putExtra("intent_destination_id", R.id.top_level_home_page);
            i12 = 0;
        }
        if (C3674s.m5701a(this, aVarM19391a)) {
            if (i12 > 0) {
                this.f42532V0 = true;
                return;
            } else {
                this.f42531U0 = true;
                return;
            }
        }
        if (aVarM19391a != null) {
            intentM19361e = aVarM19391a.f12520b;
        }
        if (intentM19361e != null) {
            intentM19361e.putExtra("startEnterTransition", -1);
            intentM19361e.putExtra("startExitTransition", -1);
            intentM19361e.putExtra("finishEnterTransition", -1);
            intentM19361e.putExtra("finishExitTransition", -1);
            intentM19361e.toString();
            m15653s0(intentM19361e, i12);
            if (i12 > 0) {
                this.f42532V0 = true;
            } else {
                this.f42531U0 = true;
            }
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Objects.toString(bundle);
        if (bundle != null) {
            boolean z10 = bundle.getBoolean("childActivityStarted", false);
            this.f42531U0 = z10;
            if (z10) {
                finish();
                return;
            }
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c();
        if (AppleMusicApplication.m15183f()) {
            AppleMusicApplication.C10541a.m15195c();
            AppleMusicApplication.m15184h();
            ViewDataBinding viewDataBindingM11716e = C8878g.m11716e(this, R.layout.error_page);
            viewDataBindingM11716e.f31017d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            m16004Y0();
            AppleMusicApplication.C10541a.m15195c();
            C11818z c11818z = new C11818z(this, AppleMusicApplication.m15184h());
            viewDataBindingM11716e.mo11688j0(388, Boolean.TRUE);
            viewDataBindingM11716e.mo11688j0(92, c11818z);
            viewDataBindingM11716e.mo11688j0(C13449BR.showButton, Boolean.FALSE);
            return;
        }
        setContentView(R.layout.activity_entry_base);
        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null && intent.getExtras().containsKey("key_logout")) {
            this.f42530T0 = true;
        }
        C19422c.f62311a.getClass();
        if (((Boolean) C19422c.m25780f().m25679d(C19422c.f62317d, Boolean.FALSE)).booleanValue()) {
            toString();
        } else {
            C23289a c23289a = new C23289a(this);
            this.f42533W0 = c23289a;
            c23289a.m29602i1(this);
        }
        C4777a.f15977a.getClass();
        if (C4777a.m7056j()) {
            return;
        }
        C4777a.m7053g(true, new a());
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        m16004Y0();
        return super.onCreateView(str, context, attributeSet);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final void onRestart() {
        super.onRestart();
        C5033b.m7330f("y", "On Restart " + this.f42532V0 + " / " + this.f42531U0 + "this = " + this, false);
        if (this.f42532V0) {
            this.f42532V0 = false;
        } else if (this.f42531U0) {
            finish();
        }
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("childActivityStarted", this.f42531U0);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStop() {
        super.onStop();
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        m16004Y0();
    }

    @Override // p879t6.InterfaceC23290b
    /* JADX INFO: renamed from: u */
    public final void mo1842u(int i10) {
        if (i10 == 0) {
            try {
                Bundle bundle = (Bundle) this.f42533W0.m29601h1().f12639a;
                String string = bundle.getString("install_referrer");
                bundle.getLong("referrer_click_timestamp_seconds");
                bundle.getLong("install_begin_timestamp_seconds");
                bundle.getBoolean("google_play_instant");
                if (!this.f42530T0 && string != null && !string.isEmpty()) {
                    C19422c.f62311a.getClass();
                    C19422c.m25780f().m25683h(C19422c.f62331m, Boolean.TRUE);
                    try {
                        string = URLDecoder.decode(string, C16311C.UTF8_NAME);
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
                            this.f42529S0 = Uri.parse(string2);
                        }
                    } else {
                        this.f42529S0 = Uri.parse(string);
                    }
                    if (string.contains("apple_link_success")) {
                        for (String str2 : strArrSplit) {
                            if (str2.contains("apple_link_success")) {
                                if (!"true".equals(str2.replace("apple_link_success=", ""))) {
                                    break;
                                }
                                C19418a1.f62237a.getClass();
                                C19418a1.m25769j().m25683h(C19418a1.f62246j, Boolean.TRUE);
                                break;
                            }
                        }
                    }
                    Objects.toString(this.f42529S0);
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
        C23289a c23289a = this.f42533W0;
        if (c23289a != null) {
            c23289a.f77848b = 3;
            if (c23289a.f77851e != null) {
                Log.isLoggable("InstallReferrerClient", 2);
                c23289a.f77849c.unbindService(c23289a.f77851e);
                c23289a.f77851e = null;
            }
            c23289a.f77850d = null;
        }
    }

    @Override // p879t6.InterfaceC23290b
    /* JADX INFO: renamed from: A */
    public final void mo1841A() {
    }
}
