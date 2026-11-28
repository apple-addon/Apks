package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AffiliateProcessor", f = "AffiliateProcessor.kt", l = {83}, m = "handleAffiliatePramsRedirect")
public final class C4139b extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4137a f51232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51233c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4139b(C4137a c4137a, p150gi.c cVar) {
        super(cVar);
        this.f51232b = c4137a;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f51231a = obj;
        this.f51233c |= Integer.MIN_VALUE;
        return this.f51232b.a(null, this);
    }
}
