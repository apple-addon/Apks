package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AuditLibraryTool", f = "AuditLibraryTool.kt", l = {253}, m = "queryDownloadedItems")
public final class C4176u extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f51437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4172s f51438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51439c;

    public C4176u(com.apple.android.music.utils.C4172s r1, p150gi.c r2) {
            r0 = this;
            r0.f51438b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f51437a = r2
            int r2 = r1.f51439c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f51439c = r2
            com.apple.android.music.utils.s r2 = r1.f51438b
            java.io.Serializable r1 = com.apple.android.music.utils.C4172s.a(r2, r1)
            return r1
    }
}
