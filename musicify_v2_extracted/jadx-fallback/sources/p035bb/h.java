package p035bb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35612b;

    public /* synthetic */ h(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35611a = r2
            r0.f35612b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f35611a
            switch(r0) {
                case 0: goto L2b;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f35612b
            e.i r2 = (p089e.i) r2
            p089e.i.I(r2)     // Catch: java.lang.NullPointerException -> Ld java.lang.IllegalStateException -> L1c
            goto L29
        Ld:
            r2 = move-exception
            java.lang.String r0 = r2.getMessage()
            java.lang.String r1 = "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1b
            goto L29
        L1b:
            throw r2
        L1c:
            r2 = move-exception
            java.lang.String r0 = r2.getMessage()
            java.lang.String r1 = "Can not perform this action after onSaveInstanceState"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L2a
        L29:
            return
        L2a:
            throw r2
        L2b:
            java.lang.Object r2 = r2.f35612b
            com.apple.android.music.social.lightidentity.a r2 = (com.apple.android.music.social.lightidentity.a) r2
            com.apple.android.music.utils.ExtensionsKt.w(r2)
            return
    }
}
