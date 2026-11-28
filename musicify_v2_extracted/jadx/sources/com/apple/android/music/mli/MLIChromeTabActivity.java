package com.apple.android.music.mli;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Objects;
import kotlin.Metadata;
import p089e.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/mli/MLIChromeTabActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MLIChromeTabActivity extends p089e.i {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f45427W;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends t {
        public a() {
            super(true);
        }

        @Override // p089e.t
        public final void b() {
            MLIChromeTabActivity mLIChromeTabActivity = MLIChromeTabActivity.this;
            mLIChromeTabActivity.setResult(0);
            mLIChromeTabActivity.finish();
        }
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f45427W = false;
        String stringExtra = getIntent().getStringExtra("chrometab_url");
        if (stringExtra == null && bundle != null) {
            stringExtra = bundle.getString("chrometab_url");
        }
        if (stringExtra == null) {
            setResult(0);
            finish();
        } else {
            new u.a.d().a().a(this, Uri.parse(stringExtra));
        }
        m0().a(this, new a());
    }

    @Override // p089e.i, android.app.Activity
    public final void onNewIntent(Intent intent) {
        kotlin.jvm.internal.l.g(intent, "intent");
        super.onNewIntent(intent);
        this.f45427W = false;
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
        this.f45427W = true;
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f45427W) {
            setResult(0);
            finish();
        }
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
    }
}
