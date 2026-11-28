package com.apple.android.music.mli;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p609e.AbstractC18209t;
import p609e.ActivityC18198i;
import p886u.C23380a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/mli/MLIChromeTabActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MLIChromeTabActivity extends ActivityC18198i {

    /* JADX INFO: renamed from: W */
    public boolean f46670W;

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIChromeTabActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13336a extends AbstractC18209t {
        public C13336a() {
            super(true);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            MLIChromeTabActivity mLIChromeTabActivity = MLIChromeTabActivity.this;
            mLIChromeTabActivity.setResult(0);
            mLIChromeTabActivity.finish();
        }
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f46670W = false;
        String stringExtra = getIntent().getStringExtra("chrometab_url");
        if (stringExtra == null && bundle != null) {
            stringExtra = bundle.getString("chrometab_url");
        }
        if (stringExtra == null) {
            setResult(0);
            finish();
        } else {
            new C23380a.d().m29684a().m29680a(this, Uri.parse(stringExtra));
        }
        mo12349m0().m24231a(this, new C13336a());
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public final void onNewIntent(Intent intent) {
        C19981l.m26525g(intent, "intent");
        super.onNewIntent(intent);
        this.f46670W = false;
        Objects.toString(intent.getData());
        Uri data = intent.getData();
        if (data == null) {
            setResult(0);
            finish();
            return;
        }
        String encodedQuery = data.getEncodedQuery();
        Intent intent2 = new Intent();
        intent2.putExtra("auth_params", encodedQuery);
        setResult(-1, intent2);
        finish();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f46670W = true;
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f46670W) {
            setResult(0);
            finish();
        }
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
    }
}
