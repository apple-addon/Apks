package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class S1 implements Re.InterfaceC1988u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.I1 f17626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.util.concurrent.atomic.AtomicReference f17627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Re.R3 f17628c;

    @Override // Re.InterfaceC1988u2
    public final void a(int r9, java.io.IOException r10, byte[] r11) {
            r8 = this;
            Re.I1 r11 = r8.f17626a
            java.util.concurrent.atomic.AtomicReference r1 = r8.f17627b
            Re.R3 r8 = r8.f17628c
            r11.g()
            r0 = 200(0xc8, float:2.8E-43)
            if (r9 == r0) goto L15
            r0 = 204(0xcc, float:2.86E-43)
            if (r9 == r0) goto L15
            r0 = 304(0x130, float:4.26E-43)
            if (r9 != r0) goto L2b
        L15:
            if (r10 != 0) goto L2b
            Re.m0 r9 = r11.j()
            Re.o0 r9 = r9.f17987H
            java.lang.String r10 = "[sgtm] Upload succeeded for row_id"
            long r2 = r8.f17609a
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r9.a(r0, r10)
            Re.C2 r9 = Re.C2.zzb
            goto L62
        L2b:
            Re.m0 r0 = r11.j()
            Re.o0 r0 = r0.f17994j
            java.lang.String r2 = "[sgtm] Upload failed for row_id. response, exception"
            long r3 = r8.f17609a
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            r0.d(r2, r3, r4, r10)
            Re.S<java.lang.String> r10 = Re.I.f17402u
            r0 = 0
            java.lang.Object r10 = r10.a(r0)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r0 = ","
            java.lang.String[] r10 = r10.split(r0)
            java.util.List r10 = java.util.Arrays.asList(r10)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            boolean r9 = r10.contains(r9)
            if (r9 == 0) goto L60
            Re.C2 r9 = Re.C2.zzd
            goto L62
        L60:
            Re.C2 r9 = Re.C2.zzc
        L62:
            Re.R0 r10 = r11.f18141a
            Re.K2 r10 = r10.s()
            Re.g r2 = new Re.g
            long r3 = r8.f17609a
            int r5 = r9.a()
            long r6 = r8.f17614f
            r2.<init>(r3, r5, r6)
            r10.g()
            r10.n()
            r0 = 1
            Re.k4 r0 = r10.B(r0)
            Re.P2 r3 = new Re.P2
            r3.<init>()
            r3.f17558a = r10
            r3.f17559b = r0
            r3.f17560c = r2
            r10.t(r3)
            Re.m0 r10 = r11.j()
            Re.o0 r10 = r10.f17987H
            java.lang.String r11 = "[sgtm] Updated status for row_id"
            long r2 = r8.f17609a
            java.lang.Long r8 = java.lang.Long.valueOf(r2)
            r10.c(r11, r8, r9)
            monitor-enter(r1)
            r1.set(r9)     // Catch: java.lang.Throwable -> La8
            r1.notifyAll()     // Catch: java.lang.Throwable -> La8
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La8
            return
        La8:
            r0 = move-exception
            r8 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La8
            throw r8
    }
}
