package com.apple.android.music.settings.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.C8878g;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.settings.fragment.C14798e;
import p118F9.C1369o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ManageDownloadedContentActivity extends BaseActivity {

    /* JADX INFO: renamed from: S0 */
    public int f50481S0 = 0;

    /* JADX INFO: renamed from: T0 */
    public long f50482T0 = 0;

    /* JADX INFO: renamed from: U0 */
    public String f50483U0;

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: e0 */
    public final boolean mo15640e0() {
        toString();
        if (((C14798e) m12337M().m12158E(C14798e.class.getCanonicalName())).onBackPressed()) {
            return true;
        }
        super.mo15640e0();
        return false;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        ((C14798e) m12337M().m12158E(C14798e.class.getCanonicalName())).onActivityResult(i10, i11, intent);
        super.onActivityResult(i10, i11, intent);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8878g.m11716e(this, R.layout.downloaded_content_page);
        if (!C1369o.m2323t()) {
            finish();
        }
        m15978v0();
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            Intent intent = getIntent();
            this.f50482T0 = intent.getLongExtra("medialibrary_pid", 0L);
            this.f50481S0 = intent.getIntExtra("intent_key_content_type", 0);
            this.f50483U0 = intent.getStringExtra("titleOfPage");
            bundle2.putLong("medialibrary_pid", this.f50482T0);
            bundle2.putInt("intent_key_content_type", this.f50481S0);
            bundle2.putString("titleOfPage", this.f50483U0);
        }
        C14798e c14798e = new C14798e();
        C8990H c8990hM12337M = m12337M();
        c8990hM12337M.getClass();
        C9008a c9008a = new C9008a(c8990hM12337M);
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E = m12337M().m12158E(C14798e.class.getCanonicalName());
        if (componentCallbacksC9028oM12158E == null) {
            c9008a.m12269e(R.id.fragment, c14798e, C14798e.class.getCanonicalName());
            c14798e.setArguments(bundle2);
            c9008a.m12305p(c14798e);
        } else {
            c9008a.m12269e(R.id.fragment, componentCallbacksC9028oM12158E, null);
            c9008a.m12305p(componentCallbacksC9028oM12158E);
        }
        c9008a.m12297h(true);
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: w0 */
    public final int mo15979w0() {
        return 0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: y0 */
    public final View mo15807y0() {
        return findViewById(R.id.main_content);
    }
}
