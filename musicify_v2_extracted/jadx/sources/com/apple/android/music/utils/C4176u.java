package com.apple.android.music.utils;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.utils.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AuditLibraryTool", f = "AuditLibraryTool.kt", l = {BR.isSelected}, m = "queryDownloadedItems")
public final class C4176u extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4172s f51438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51439c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4176u(C4172s c4172s, p150gi.c cVar) {
        super(cVar);
        this.f51438b = c4172s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f51437a = obj;
        this.f51439c |= Integer.MIN_VALUE;
        return C4172s.a(this.f51438b, this);
    }
}
