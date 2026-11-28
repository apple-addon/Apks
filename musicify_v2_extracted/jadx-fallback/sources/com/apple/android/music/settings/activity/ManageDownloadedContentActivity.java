package com.apple.android.music.settings.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public class ManageDownloadedContentActivity extends com.apple.android.music.common.activity.BaseActivity {

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f49114S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public long f49115T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public java.lang.String f49116U0;

    public ManageDownloadedContentActivity() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f49114S0 = r0
            r0 = 0
            r2.f49115T0 = r0
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final boolean e0() {
            r2 = this;
            r2.toString()
            androidx.fragment.app.H r0 = r2.M()
            java.lang.Class<com.apple.android.music.settings.fragment.e> r1 = com.apple.android.music.settings.fragment.e.class
            java.lang.String r1 = r1.getCanonicalName()
            androidx.fragment.app.o r0 = r0.E(r1)
            com.apple.android.music.settings.fragment.e r0 = (com.apple.android.music.settings.fragment.e) r0
            boolean r0 = r0.onBackPressed()
            if (r0 != 0) goto L1e
            super.e0()
            r2 = 0
            return r2
        L1e:
            r2 = 1
            return r2
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int r3, int r4, android.content.Intent r5) {
            r2 = this;
            androidx.fragment.app.H r0 = r2.M()
            java.lang.Class<com.apple.android.music.settings.fragment.e> r1 = com.apple.android.music.settings.fragment.e.class
            java.lang.String r1 = r1.getCanonicalName()
            androidx.fragment.app.o r0 = r0.E(r1)
            com.apple.android.music.settings.fragment.e r0 = (com.apple.android.music.settings.fragment.e) r0
            r0.onActivityResult(r3, r4, r5)
            super.onActivityResult(r3, r4, r5)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r7) {
            r6 = this;
            super.onCreate(r7)
            r0 = 2131558915(0x7f0d0203, float:1.874316E38)
            androidx.databinding.g.e(r6, r0)
            boolean r0 = F9.o.t()
            if (r0 != 0) goto L12
            r6.finish()
        L12:
            r6.v0()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r7 != 0) goto L4a
            android.content.Intent r7 = r6.getIntent()
            java.lang.String r1 = "medialibrary_pid"
            r2 = 0
            long r2 = r7.getLongExtra(r1, r2)
            r6.f49115T0 = r2
            java.lang.String r2 = "intent_key_content_type"
            r3 = 0
            int r3 = r7.getIntExtra(r2, r3)
            r6.f49114S0 = r3
            java.lang.String r3 = "titleOfPage"
            java.lang.String r7 = r7.getStringExtra(r3)
            r6.f49116U0 = r7
            long r4 = r6.f49115T0
            r0.putLong(r1, r4)
            int r7 = r6.f49114S0
            r0.putInt(r2, r7)
            java.lang.String r7 = r6.f49116U0
            r0.putString(r3, r7)
        L4a:
            com.apple.android.music.settings.fragment.e r7 = new com.apple.android.music.settings.fragment.e
            r7.<init>()
            androidx.fragment.app.H r1 = r6.M()
            r1.getClass()
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r2.<init>(r1)
            androidx.fragment.app.H r6 = r6.M()
            java.lang.Class<com.apple.android.music.settings.fragment.e> r1 = com.apple.android.music.settings.fragment.e.class
            java.lang.String r3 = r1.getCanonicalName()
            androidx.fragment.app.o r6 = r6.E(r3)
            r3 = 2131362813(0x7f0a03fd, float:1.8345417E38)
            if (r6 != 0) goto L7c
            java.lang.String r6 = r1.getCanonicalName()
            r2.e(r3, r7, r6)
            r7.setArguments(r0)
            r2.p(r7)
            goto L83
        L7c:
            r7 = 0
            r2.e(r3, r6, r7)
            r2.p(r6)
        L83:
            r6 = 1
            r2.h(r6)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final int w0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final android.view.View y0() {
            r1 = this;
            r0 = 2131363655(0x7f0a0747, float:1.8347125E38)
            android.view.View r1 = r1.findViewById(r0)
            return r1
    }
}
