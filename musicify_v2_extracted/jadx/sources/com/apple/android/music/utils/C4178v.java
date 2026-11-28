package com.apple.android.music.utils;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.utils.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AuditLibraryTool", f = "AuditLibraryTool.kt", l = {BR.isLaunchAsLibraryItem}, m = "queryDownloadedItemsFromPlaylist")
public final class C4178v extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4172s f51455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51456c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4178v(C4172s c4172s, p150gi.c cVar) {
        super(cVar);
        this.f51455b = c4172s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f51454a = obj;
        this.f51456c |= Integer.MIN_VALUE;
        return C4172s.b(this.f51455b, 0L, this);
    }
}
