package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58451c;

    public /* synthetic */ y(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f58449a = r2
            r0.f58450b = r1
            r0.f58451c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f58449a
            switch(r0) {
                case 0: goto L1a;
                default: goto L5;
            }
        L5:
            y7.H$e r0 = new y7.H$e
            java.lang.Object r1 = r3.f58451c
            D7.h r1 = (D7.h) r1
            D7.s r1 = r1.f2691a
            r0.<init>(r1)
            java.lang.Object r3 = r3.f58450b
            oi.l r3 = (p308oi.l) r3
            r3.invoke(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1a:
            java.lang.Object r0 = r3.f58451c
            android.view.textclassifier.TextClassification r0 = (android.view.textclassifier.TextClassification) r0
            java.lang.String r1 = r0.getText()
            if (r1 == 0) goto L29
            int r1 = r1.hashCode()
            goto L2a
        L29:
            r1 = 0
        L2a:
            android.content.Intent r0 = r0.getIntent()
            r2 = 201326592(0xc000000, float:9.8607613E-32)
            java.lang.Object r3 = r3.f58450b
            android.content.Context r3 = (android.content.Context) r3
            android.app.PendingIntent r3 = android.app.PendingIntent.getActivity(r3, r1, r0, r2)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L56
            android.app.ActivityOptions r0 = android.app.ActivityOptions.makeBasic()     // Catch: android.app.PendingIntent.CanceledException -> L4e
            android.app.ActivityOptions r0 = p132g0.w.a(r0)     // Catch: android.app.PendingIntent.CanceledException -> L4e
            android.os.Bundle r0 = r0.toBundle()     // Catch: android.app.PendingIntent.CanceledException -> L4e
            p132g0.x.b(r3, r0)     // Catch: android.app.PendingIntent.CanceledException -> L4e
            goto L59
        L4e:
            r0 = move-exception
            java.util.Objects.toString(r3)
            r0.toString()
            goto L59
        L56:
            r3.send()
        L59:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
