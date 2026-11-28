package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AuditLibraryTool", f = "AuditLibraryTool.kt", l = {235}, m = "queryDownloadedItemsFromPlaylist")
public final class C4178v extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f51454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4172s f51455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51456c;

    public C4178v(com.apple.android.music.utils.C4172s r1, p150gi.c r2) {
            r0 = this;
            r0.f51455b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f51454a = r3
            int r3 = r2.f51456c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f51456c = r3
            com.apple.android.music.utils.s r3 = r2.f51455b
            r0 = 0
            java.io.Serializable r2 = com.apple.android.music.utils.C4172s.b(r3, r0, r2)
            return r2
    }
}
