package p382sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements jk.InterfaceC5167f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f75588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Throwable f75589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.storeapi.modelprivate.Request f75590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.io.InputStream> f75591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<byte[]> f75592e;

    public i(Nj.C1709l r1, java.lang.Throwable r2, com.apple.android.music.storeapi.modelprivate.Request r3, kotlin.jvm.internal.F r4, kotlin.jvm.internal.F r5) {
            r0 = this;
            r0.<init>()
            r0.f75588a = r1
            r0.f75589b = r2
            r0.f75590c = r3
            r0.f75591d = r4
            r0.f75592e = r5
            return
    }

    @Override // jk.InterfaceC5167f
    public final void onFailure(jk.InterfaceC5166e r3, java.io.IOException r4) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            jk.A r0 = r3.u()
            jk.u r0 = r0.f61278a
            L0.a.w(r4)
            Nj.l r0 = r2.f75588a
            boolean r1 = r0.isActive()
            if (r1 != 0) goto L1d
            jk.A r2 = r3.u()
            jk.u r2 = r2.f61278a
            return
        L1d:
            boolean r3 = r4 instanceof java.net.UnknownHostException
            if (r3 != 0) goto L29
            boolean r3 = r4 instanceof java.net.ConnectException
            if (r3 != 0) goto L29
            boolean r3 = r4 instanceof java.net.SocketException
            if (r3 == 0) goto L31
        L29:
            rb.a r3 = new rb.a
            java.lang.String r1 = "Network unavailable"
            r3.<init>(r1, r4)
            r4 = r3
        L31:
            java.lang.StackTraceElement[] r3 = r4.getStackTrace()
            java.lang.String r1 = "getStackTrace(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            java.lang.Throwable r2 = r2.f75589b
            java.lang.StackTraceElement[] r2 = r2.getStackTrace()
            kotlin.jvm.internal.l.f(r2, r1)
            java.lang.Object[] r2 = p242la.C5335f0.F(r3, r2)
            java.lang.StackTraceElement[] r2 = (java.lang.StackTraceElement[]) r2
            r4.setStackTrace(r2)
            ai.q$a r2 = p020ai.r.a(r4)
            r0.resumeWith(r2)
            return
    }

    @Override // jk.InterfaceC5167f
    public final void onResponse(jk.InterfaceC5166e r6, jk.D r7) {
            r5 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r6, r0)
            Nj.l r0 = r5.f75588a
            boolean r1 = r0.isActive()
            jk.F r2 = r7.f61299g
            if (r1 != 0) goto L1b
            jk.A r5 = r6.u()
            jk.u r5 = r5.f61278a
            if (r2 == 0) goto L1a
            r2.close()
        L1a:
            return
        L1b:
            if (r2 == 0) goto L22
            java.io.InputStream r6 = r2.a()
            goto L23
        L22:
            r6 = 0
        L23:
            java.lang.String r1 = "content-encoding"
            java.lang.String r1 = jk.D.b(r1, r7)
            r2 = 0
            if (r1 == 0) goto L33
            java.lang.String r3 = "gzip"
            boolean r1 = r1.equals(r3)
            goto L34
        L33:
            r1 = r2
        L34:
            com.apple.android.music.storeapi.modelprivate.Request r3 = r5.f75590c
            if (r1 == 0) goto L46
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = r3.getMethod()
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head
            if (r1 == r4) goto L46
            java.util.zip.GZIPInputStream r1 = new java.util.zip.GZIPInputStream
            r1.<init>(r6)
            r6 = r1
        L46:
            boolean r1 = r3.getStreamMode()
            if (r1 == 0) goto L5a
            if (r6 != 0) goto L55
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            byte[] r1 = new byte[r2]
            r6.<init>(r1)
        L55:
            kotlin.jvm.internal.F<java.io.InputStream> r5 = r5.f75591d
            r5.f62969a = r6
            goto L66
        L5a:
            byte[] r6 = E.a.o(r6)
            if (r6 != 0) goto L62
            byte[] r6 = new byte[r2]
        L62:
            kotlin.jvm.internal.F<byte[]> r5 = r5.f75592e
            r5.f62969a = r6
        L66:
            r0.resumeWith(r7)
            return
    }
}
