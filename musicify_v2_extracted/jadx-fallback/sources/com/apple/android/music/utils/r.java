package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppUtil$zipFiles$3", f = "AppUtil.kt", l = {}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51398b;

    public r(java.lang.String r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.r> r3) {
            r0 = this;
            r0.f51397a = r1
            r0.f51398b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.utils.r r2 = new com.apple.android.music.utils.r
            java.lang.String r0 = r1.f51397a
            java.lang.String r1 = r1.f51398b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.r r0 = (com.apple.android.music.utils.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            java.lang.String r8 = java.io.File.separator
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.l.f(r8, r0)
            java.lang.String r0 = r7.f51397a
            r1 = 0
            r2 = 6
            int r3 = Gj.A.S(r0, r8, r1, r2)
            int r3 = r3 + 1
            java.lang.String r3 = r0.substring(r3)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.String r5 = "."
            boolean r5 = Gj.A.F(r3, r5, r1)
            if (r5 == 0) goto L36
            r5 = 46
            int r2 = Gj.A.R(r3, r5, r1, r2)
            java.lang.String r3 = r3.substring(r1, r2)
            kotlin.jvm.internal.l.f(r3, r4)
        L36:
            java.lang.String r2 = ".zip"
            java.lang.String r2 = r3.concat(r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = r7.f51398b
            java.lang.String r7 = F9.k.c(r4, r7, r8, r2)
            java.io.File r8 = new java.io.File
            r8.<init>(r7)
            r8.exists()
            boolean r2 = r8.exists()
            if (r2 == 0) goto L5b
            java.io.FileOutputStream r2 = new java.io.FileOutputStream
            r2.<init>(r8)
            goto L60
        L5b:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream
            r2.<init>(r7)
        L60:
            java.util.zip.ZipOutputStream r8 = new java.util.zip.ZipOutputStream
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream
            r4.<init>(r2)
            r8.<init>(r4)
            r2 = 80000(0x13880, float:1.12104E-40)
            byte[] r4 = new byte[r2]
            java.io.FileInputStream r5 = new java.io.FileInputStream
            r5.<init>(r0)
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream
            r0.<init>(r5, r2)
            java.util.zip.ZipEntry r6 = new java.util.zip.ZipEntry
            r6.<init>(r3)
            r8.putNextEntry(r6)
        L81:
            int r3 = r0.read(r4, r1, r2)
            r6 = -1
            if (r3 == r6) goto L8c
            r8.write(r4, r1, r3)
            goto L81
        L8c:
            r0.close()
            r8.close()
            r5.close()
            return r7
    }
}
