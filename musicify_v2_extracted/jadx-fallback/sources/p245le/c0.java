package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c0 extends p245le.C5401f implements android.content.DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f64395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f64396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ge.f f64397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p206je.C5158e f64398e;

    public c0(p245le.InterfaceC5402g r2, p206je.C5158e r3) {
            r1 = this;
            r1.<init>(r2)
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r0 = 0
            r2.<init>(r0)
            r1.f64396c = r2
            Ge.f r2 = new Ge.f
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r2.<init>(r0)
            r1.f64397d = r2
            r1.f64398e = r3
            return
    }

    @Override // p245le.C5401f
    public final void b(int r6, int r7, android.content.Intent r8) {
            r5 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r5.f64396c
            java.lang.Object r1 = r0.get()
            le.a0 r1 = (p245le.a0) r1
            r2 = 1
            r3 = 3
            r4 = 0
            if (r6 == r2) goto L3d
            r7 = 2
            if (r6 == r7) goto L11
            goto L70
        L11:
            android.app.Activity r6 = r5.a()
            int r7 = p206je.C5159f.f61154a
            je.e r8 = r5.f64398e
            int r6 = r8.b(r6, r7)
            if (r6 != 0) goto L30
            r0.set(r4)
            le.s r5 = (p245le.C5413s) r5
            le.e r5 = r5.f64454g
            Ge.f r5 = r5.f64403H
            android.os.Message r6 = r5.obtainMessage(r3)
            r5.sendMessage(r6)
            return
        L30:
            if (r1 == 0) goto L79
            je.b r7 = r1.f64387b
            int r7 = r7.f61141b
            r8 = 18
            if (r7 != r8) goto L70
            if (r6 != r8) goto L70
            goto L79
        L3d:
            r6 = -1
            if (r7 != r6) goto L51
            r0.set(r4)
            le.s r5 = (p245le.C5413s) r5
            le.e r5 = r5.f64454g
            Ge.f r5 = r5.f64403H
            android.os.Message r6 = r5.obtainMessage(r3)
            r5.sendMessage(r6)
            return
        L51:
            if (r7 != 0) goto L70
            if (r1 == 0) goto L79
            r6 = 13
            if (r8 == 0) goto L5f
            java.lang.String r7 = "<<ResolutionFailureErrorDetail>>"
            int r6 = r8.getIntExtra(r7, r6)
        L5f:
            je.b r7 = new je.b
            je.b r8 = r1.f64387b
            java.lang.String r8 = r8.toString()
            r7.<init>(r6, r4, r8)
            int r6 = r1.f64386a
            r5.h(r7, r6)
            return
        L70:
            if (r1 == 0) goto L79
            je.b r6 = r1.f64387b
            int r7 = r1.f64386a
            r5.h(r6, r7)
        L79:
            return
    }

    @Override // p245le.C5401f
    public final void c(android.os.Bundle r5) {
            r4 = this;
            if (r5 == 0) goto L30
            java.util.concurrent.atomic.AtomicReference r4 = r4.f64396c
            java.lang.String r0 = "resolving_error"
            r1 = 0
            boolean r0 = r5.getBoolean(r0, r1)
            r1 = 0
            if (r0 == 0) goto L2d
            je.b r0 = new je.b
            java.lang.String r2 = "failed_status"
            int r2 = r5.getInt(r2)
            java.lang.String r3 = "failed_resolution"
            android.os.Parcelable r3 = r5.getParcelable(r3)
            android.app.PendingIntent r3 = (android.app.PendingIntent) r3
            r0.<init>(r2, r3, r1)
            java.lang.String r1 = "failed_client_id"
            r2 = -1
            int r5 = r5.getInt(r1, r2)
            le.a0 r1 = new le.a0
            r1.<init>(r0, r5)
        L2d:
            r4.set(r1)
        L30:
            return
    }

    @Override // p245le.C5401f
    public final void e(android.os.Bundle r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r2 = r2.f64396c
            java.lang.Object r2 = r2.get()
            le.a0 r2 = (p245le.a0) r2
            if (r2 != 0) goto Lb
            return
        Lb:
            java.lang.String r0 = "resolving_error"
            r1 = 1
            r3.putBoolean(r0, r1)
            java.lang.String r0 = "failed_client_id"
            int r1 = r2.f64386a
            r3.putInt(r0, r1)
            je.b r2 = r2.f64387b
            int r0 = r2.f61141b
            java.lang.String r1 = "failed_status"
            r3.putInt(r1, r0)
            java.lang.String r0 = "failed_resolution"
            android.app.PendingIntent r2 = r2.f61142c
            r3.putParcelable(r0, r2)
            return
    }

    public final void h(p206je.C5155b r3, int r4) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r2.f64396c
            r1 = 0
            r0.set(r1)
            le.s r2 = (p245le.C5413s) r2
            le.e r2 = r2.f64454g
            r2.h(r3, r4)
            return
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r3) {
            r2 = this;
            je.b r3 = new je.b
            r0 = 13
            r1 = 0
            r3.<init>(r0, r1, r1)
            java.util.concurrent.atomic.AtomicReference r0 = r2.f64396c
            java.lang.Object r0 = r0.get()
            le.a0 r0 = (p245le.a0) r0
            if (r0 != 0) goto L14
            r0 = -1
            goto L16
        L14:
            int r0 = r0.f64386a
        L16:
            r2.h(r3, r0)
            return
    }
}
