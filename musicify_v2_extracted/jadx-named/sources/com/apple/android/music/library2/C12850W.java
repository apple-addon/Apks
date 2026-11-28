package com.apple.android.music.library2;

import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;

/* JADX INFO: renamed from: com.apple.android.music.library2.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel$Companion", m24904f = "LibraryViewModel.kt", m24905l = {1236}, m24906m = "getItemCountForSmartPlaylists")
public final class C12850W extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public int f45457a;

    /* JADX INFO: renamed from: b */
    public Iterator f45458b;

    /* JADX INFO: renamed from: c */
    public PlaylistLibraryAttributes f45459c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f45460d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ LibraryViewModel.Companion f45461e;

    /* JADX INFO: renamed from: f */
    public int f45462f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12850W(LibraryViewModel.Companion companion, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f45461e = companion;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f45460d = obj;
        this.f45462f |= Integer.MIN_VALUE;
        return this.f45461e.m16640a(null, this);
    }
}
