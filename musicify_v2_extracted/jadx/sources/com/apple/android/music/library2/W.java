package com.apple.android.music.library2;

import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$Companion", f = "LibraryViewModel.kt", l = {1236}, m = "getItemCountForSmartPlaylists")
public final class W extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f44229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PlaylistLibraryAttributes f44230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f44231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LibraryViewModel.Companion f44232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f44233f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(LibraryViewModel.Companion companion, p150gi.c cVar) {
        super(cVar);
        this.f44232e = companion;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f44231d = obj;
        this.f44233f |= Integer.MIN_VALUE;
        return this.f44232e.a(null, this);
    }
}
