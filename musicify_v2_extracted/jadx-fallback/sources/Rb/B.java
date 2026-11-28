package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$captureLogsToZip$2", f = "Utils.kt", l = {512}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f16966b;

    public B(android.content.Context r1, kotlin.coroutines.Continuation<? super Rb.B> r2) {
            r0 = this;
            r0.f16966b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Rb.B r1 = new Rb.B
            android.content.Context r0 = r0.f16966b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Rb.B r0 = (Rb.B) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f16965a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r14)
            return r14
        Ld:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L15:
            p020ai.r.b(r14)
            java.util.List<java.lang.String> r14 = Rb.I.f16989a
            java.lang.String r14 = " "
            java.lang.String r1 = "Issue found on: "
            java.io.File r3 = new java.io.File
            android.content.Context r4 = r13.f16966b
            java.io.File r5 = r4.getFilesDir()
            java.lang.String r6 = "logcat.txt"
            r3.<init>(r5, r6)
            r5 = 0
            java.nio.charset.Charset r6 = Gj.C1150b.f5517b     // Catch: java.io.IOException -> Lba
            java.io.OutputStreamWriter r7 = new java.io.OutputStreamWriter     // Catch: java.io.IOException -> Lba
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: java.io.IOException -> Lba
            r8.<init>(r3)     // Catch: java.io.IOException -> Lba
            r7.<init>(r8, r6)     // Catch: java.io.IOException -> Lba
            r8 = 8192(0x2000, float:1.148E-41)
            java.io.BufferedWriter r9 = new java.io.BufferedWriter     // Catch: java.io.IOException -> Lba
            r9.<init>(r7, r8)     // Catch: java.io.IOException -> Lba
            lb.a r7 = Oc.c.h()     // Catch: java.lang.Throwable -> La6
            java.lang.String r10 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> La6
            java.lang.String r11 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> La6
            if (r10 != 0) goto L4d
            kotlin.jvm.internal.l.d(r11)     // Catch: java.lang.Throwable -> La6
            r10 = r11
        L4d:
            java.lang.String r7 = r7.c()     // Catch: java.lang.Throwable -> La6
            java.lang.String r11 = android.os.Build.VERSION.RELEASE     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r12.<init>(r1)     // Catch: java.lang.Throwable -> La6
            r12.append(r10)     // Catch: java.lang.Throwable -> La6
            r12.append(r14)     // Catch: java.lang.Throwable -> La6
            r12.append(r7)     // Catch: java.lang.Throwable -> La6
            r12.append(r14)     // Catch: java.lang.Throwable -> La6
            r12.append(r11)     // Catch: java.lang.Throwable -> La6
            java.lang.String r14 = r12.toString()     // Catch: java.lang.Throwable -> La6
            java.lang.Appendable r14 = r9.append(r14)     // Catch: java.lang.Throwable -> La6
            r1 = 10
            r14.append(r1)     // Catch: java.lang.Throwable -> La6
            r9.append(r1)     // Catch: java.lang.Throwable -> La6
            java.lang.ProcessBuilder r14 = new java.lang.ProcessBuilder     // Catch: java.lang.Throwable -> La6
            java.util.List<java.lang.String> r1 = Rb.I.f16989a     // Catch: java.lang.Throwable -> La6
            r14.<init>(r1)     // Catch: java.lang.Throwable -> La6
            java.lang.ProcessBuilder r14 = r14.redirectErrorStream(r2)     // Catch: java.lang.Throwable -> La6
            java.lang.Process r14 = r14.start()     // Catch: java.lang.Throwable -> La6
            java.io.InputStream r1 = r14.getInputStream()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r7 = "getInputStream(...)"
            kotlin.jvm.internal.l.f(r1, r7)     // Catch: java.lang.Throwable -> Laf
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Laf
            r7.<init>(r1, r6)     // Catch: java.lang.Throwable -> Laf
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Laf
            r1.<init>(r7, r8)     // Catch: java.lang.Throwable -> Laf
            com.apple.android.music.library3.librarypin.p.e(r1, r9)     // Catch: java.lang.Throwable -> La8
            r1.close()     // Catch: java.lang.Throwable -> Laf
            r14.destroy()     // Catch: java.lang.Throwable -> La6
            r9.close()     // Catch: java.io.IOException -> Lba
            goto Lbb
        La6:
            r14 = move-exception
            goto Lb4
        La8:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> Laa
        Laa:
            r6 = move-exception
            Bd.c.g(r1, r3)     // Catch: java.lang.Throwable -> Laf
            throw r6     // Catch: java.lang.Throwable -> Laf
        Laf:
            r1 = move-exception
            r14.destroy()     // Catch: java.lang.Throwable -> La6
            throw r1     // Catch: java.lang.Throwable -> La6
        Lb4:
            throw r14     // Catch: java.lang.Throwable -> Lb5
        Lb5:
            r1 = move-exception
            Bd.c.g(r9, r14)     // Catch: java.io.IOException -> Lba
            throw r1     // Catch: java.io.IOException -> Lba
        Lba:
            r3 = r5
        Lbb:
            if (r3 != 0) goto Lbe
            return r5
        Lbe:
            java.lang.String r14 = r3.getAbsolutePath()
            java.lang.String r1 = "getAbsolutePath(...)"
            kotlin.jvm.internal.l.f(r14, r1)
            java.io.File r3 = new java.io.File
            java.io.File r4 = r4.getFilesDir()
            java.lang.String r5 = "AppleMusic"
            r3.<init>(r4, r5)
            boolean r4 = r3.exists()
            if (r4 != 0) goto Ldb
            r3.mkdirs()
        Ldb:
            java.lang.String r3 = r3.getAbsolutePath()
            kotlin.jvm.internal.l.f(r3, r1)
            r13.f16965a = r2
            java.lang.Object r13 = com.apple.android.music.utils.C4153i.F(r14, r3, r13)
            if (r13 != r0) goto Leb
            return r0
        Leb:
            return r13
    }
}
