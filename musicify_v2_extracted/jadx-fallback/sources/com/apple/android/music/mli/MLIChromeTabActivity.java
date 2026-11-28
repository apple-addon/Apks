package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/mli/MLIChromeTabActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MLIChromeTabActivity extends p089e.i {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f45427W;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIChromeTabActivity f45428d;

        public a(com.apple.android.music.mli.MLIChromeTabActivity r1) {
                r0 = this;
                r0.f45428d = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p089e.t
        public final void b() {
                r1 = this;
                r0 = 0
                com.apple.android.music.mli.MLIChromeTabActivity r1 = r1.f45428d
                r1.setResult(r0)
                r1.finish()
                return
        }
    }

    public MLIChromeTabActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            r0 = 0
            r3.f45427W = r0
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r2 = "chrometab_url"
            java.lang.String r1 = r1.getStringExtra(r2)
            if (r1 != 0) goto L18
            if (r4 == 0) goto L18
            java.lang.String r1 = r4.getString(r2)
        L18:
            if (r1 != 0) goto L21
            r3.setResult(r0)
            r3.finish()
            goto L31
        L21:
            u.a$d r4 = new u.a$d
            r4.<init>()
            u.a r4 = r4.a()
            android.net.Uri r0 = android.net.Uri.parse(r1)
            r4.a(r3, r0)
        L31:
            e.y r4 = r3.m0()
            com.apple.android.music.mli.MLIChromeTabActivity$a r0 = new com.apple.android.music.mli.MLIChromeTabActivity$a
            r0.<init>(r3)
            r4.a(r3, r0)
            return
    }

    @Override // p089e.i, android.app.Activity
    public final void onNewIntent(android.content.Intent r3) {
            r2 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onNewIntent(r3)
            r0 = 0
            r2.f45427W = r0
            android.net.Uri r1 = r3.getData()
            java.util.Objects.toString(r1)
            android.net.Uri r3 = r3.getData()
            if (r3 == 0) goto L2e
            java.lang.String r3 = r3.getEncodedQuery()
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "auth_params"
            r0.putExtra(r1, r3)
            r3 = -1
            r2.setResult(r3, r0)
            r2.finish()
            return
        L2e:
            r2.setResult(r0)
            r2.finish()
            return
    }

    @Override // android.app.Activity
    public final void onPause() {
            r1 = this;
            super.onPause()
            r0 = 1
            r1.f45427W = r0
            return
    }

    @Override // android.app.Activity
    public final void onResume() {
            r1 = this;
            super.onResume()
            boolean r0 = r1.f45427W
            if (r0 == 0) goto Le
            r0 = 0
            r1.setResult(r0)
            r1.finish()
        Le:
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            return
    }
}
