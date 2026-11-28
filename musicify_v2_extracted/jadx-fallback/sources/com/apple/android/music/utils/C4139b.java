package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AffiliateProcessor", f = "AffiliateProcessor.kt", l = {83}, m = "handleAffiliatePramsRedirect")
public final class C4139b extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f51231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4137a f51232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51233c;

    public C4139b(com.apple.android.music.utils.C4137a r1, p150gi.c r2) {
            r0 = this;
            r0.f51232b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f51231a = r2
            int r2 = r1.f51233c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f51233c = r2
            com.apple.android.music.utils.a r2 = r1.f51232b
            r0 = 0
            java.lang.Object r1 = r2.a(r0, r1)
            return r1
    }
}
