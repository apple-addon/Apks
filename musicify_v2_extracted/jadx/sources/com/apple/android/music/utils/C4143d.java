package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppIntegrityManager", f = "AppIntegrityManager.kt", l = {37}, m = "requestIntegrityToken")
public final class C4143d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.F f51240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f51241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4141c f51242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51243d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4143d(C4141c c4141c, p150gi.c cVar) {
        super(cVar);
        this.f51242c = c4141c;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f51241b = obj;
        this.f51243d |= Integer.MIN_VALUE;
        return this.f51242c.a(this);
    }
}
