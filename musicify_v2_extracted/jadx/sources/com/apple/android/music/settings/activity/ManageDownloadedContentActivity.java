package com.apple.android.music.settings.activity;

import F9.o;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.g;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.H;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.settings.fragment.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ManageDownloadedContentActivity extends BaseActivity {

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f49114S0 = 0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public long f49115T0 = 0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public String f49116U0;

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final boolean e0() {
        toString();
        if (((e) M().E(e.class.getCanonicalName())).onBackPressed()) {
            return true;
        }
        super.e0();
        return false;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        ((e) M().E(e.class.getCanonicalName())).onActivityResult(i10, i11, intent);
        super.onActivityResult(i10, i11, intent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g.e(this, R.layout.downloaded_content_page);
        if (!o.t()) {
            finish();
        }
        v0();
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            Intent intent = getIntent();
            this.f49115T0 = intent.getLongExtra("medialibrary_pid", 0L);
            this.f49114S0 = intent.getIntExtra("intent_key_content_type", 0);
            this.f49116U0 = intent.getStringExtra("titleOfPage");
            bundle2.putLong("medialibrary_pid", this.f49115T0);
            bundle2.putInt("intent_key_content_type", this.f49114S0);
            bundle2.putString("titleOfPage", this.f49116U0);
        }
        e eVar = new e();
        H hM = M();
        hM.getClass();
        C2853a c2853a = new C2853a(hM);
        ComponentCallbacksC2867o componentCallbacksC2867oE = M().E(e.class.getCanonicalName());
        if (componentCallbacksC2867oE == null) {
            c2853a.e(R.id.fragment, eVar, e.class.getCanonicalName());
            eVar.setArguments(bundle2);
            c2853a.p(eVar);
        } else {
            c2853a.e(R.id.fragment, componentCallbacksC2867oE, null);
            c2853a.p(componentCallbacksC2867oE);
        }
        c2853a.h(true);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final int w0() {
        return 0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final View y0() {
        return findViewById(R.id.main_content);
    }
}
