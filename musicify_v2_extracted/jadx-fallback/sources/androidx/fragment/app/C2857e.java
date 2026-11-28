package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2857e implements r2.d.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31069b;

    public /* synthetic */ C2857e(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f31068a = r1
            r0.f31069b = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            android.content.Intent r4 = (android.content.Intent) r4
            java.lang.Object r0 = r3.f31068a
            com.apple.android.music.common.r r0 = (com.apple.android.music.common.r) r0
            r0.getClass()
            java.lang.Object r3 = r3.f31069b
            android.content.Context r3 = (android.content.Context) r3
            r1 = 2132019627(0x7f1409ab, float:1.9677594E38)
            java.lang.String r1 = r3.getString(r1)
            android.content.Intent r1 = android.content.Intent.createChooser(r4, r1)
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r1.addFlags(r2)
            android.content.pm.PackageManager r2 = r3.getPackageManager()
            android.content.ComponentName r4 = r4.resolveActivity(r2)
            if (r4 == 0) goto L31
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            com.apple.android.music.metrics.b.M(r4)
            r3.startActivity(r1)
        L31:
            return
    }

    @Override // r2.d.a
    public void onCancel() {
            r2 = this;
            java.lang.String r0 = "$operation"
            java.lang.Object r1 = r2.f31069b
            androidx.fragment.app.d0$b r1 = (androidx.fragment.app.d0.b) r1
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r2 = r2.f31068a
            android.animation.Animator r2 = (android.animation.Animator) r2
            r2.end()
            r2 = 2
            boolean r2 = androidx.fragment.app.G.M(r2)
            if (r2 == 0) goto L1a
            r1.toString()
        L1a:
            return
    }
}
