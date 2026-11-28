package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8289c;

    public /* synthetic */ U2(androidx.lifecycle.AbstractC2922u r1, androidx.car.app.utils.RemoteUtils.a r2, java.lang.String r3) {
            r0 = this;
            r3 = 2
            r0.f8287a = r3
            r0.<init>()
            r0.f8288b = r1
            r0.f8289c = r2
            return
    }

    public /* synthetic */ U2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8287a = r2
            r0.f8288b = r1
            r0.f8289c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8287a
            switch(r0) {
                case 0: goto L4a;
                case 1: goto L40;
                case 2: goto L21;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f8289c
            q8.Me r0 = (p338q8.Me) r0
            com.apple.android.music.common.views.CustomTextView r1 = r0.f70587d0
            int r1 = r1.getLineCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r2 = r2.f8288b
            com.apple.android.music.radio2.RadioEpoxyController$M r2 = (com.apple.android.music.radio2.RadioEpoxyController.M) r2
            r2.f48037a = r1
            java.lang.Integer r1 = r2.f48038b
            if (r1 == 0) goto L20
            r2.a(r0)
        L20:
            return
        L21:
            java.lang.Object r0 = r2.f8289c
            androidx.car.app.utils.RemoteUtils$a r0 = (androidx.car.app.utils.RemoteUtils.a) r0
            java.lang.Object r2 = r2.f8288b
            androidx.lifecycle.u r2 = (androidx.lifecycle.AbstractC2922u) r2
            if (r2 == 0) goto L3c
            androidx.lifecycle.u$b r2 = r2.b()     // Catch: A.f -> L3f
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED     // Catch: A.f -> L3f
            boolean r2 = r2.a(r1)     // Catch: A.f -> L3f
            if (r2 != 0) goto L38
            goto L3c
        L38:
            r0.a()     // Catch: A.f -> L3f
            goto L3f
        L3c:
            java.util.Objects.toString(r0)     // Catch: A.f -> L3f
        L3f:
            return
        L40:
            java.lang.Object r0 = r2.f8288b
            C3.o r0 = (C3.InterfaceC0997o) r0
            java.lang.Object r2 = r2.f8289c
            r0.accept(r2)
            return
        L4a:
            java.lang.Object r0 = r2.f8288b
            Zf.q r0 = (Zf.q) r0
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L5a java.util.concurrent.CancellationException -> L5c
            J4.v4 r0 = (J4.v4) r0     // Catch: java.lang.Throwable -> L5a java.util.concurrent.CancellationException -> L5c
            java.lang.String r1 = "SessionResult must not be null"
            F3.m.u(r0, r1)     // Catch: java.lang.Throwable -> L5a java.util.concurrent.CancellationException -> L5c
            goto L75
        L5a:
            r0 = move-exception
            goto L5e
        L5c:
            r0 = move-exception
            goto L6a
        L5e:
            java.lang.String r1 = "Custom command failed"
            C3.C1005x.h(r1, r0)
            J4.v4 r0 = new J4.v4
            r1 = -1
            r0.<init>(r1)
            goto L75
        L6a:
            java.lang.String r1 = "Custom command cancelled"
            C3.C1005x.h(r1, r0)
            J4.v4 r0 = new J4.v4
            r1 = 1
            r0.<init>(r1)
        L75:
            android.os.Bundle r1 = r0.f9079b
            java.lang.Object r2 = r2.f8289c
            android.os.ResultReceiver r2 = (android.os.ResultReceiver) r2
            int r0 = r0.f9078a
            r2.send(r0, r1)
            return
    }
}
