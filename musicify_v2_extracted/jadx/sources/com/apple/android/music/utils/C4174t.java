package com.apple.android.music.utils;

import com.apple.android.medialibrary.library.MediaLibrary;

/* JADX INFO: renamed from: com.apple.android.music.utils.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4174t<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4172s f51431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4172s.a f51432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f51433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f51434d;

    public C4174t(C4172s c4172s, C4172s.a aVar, long j10, boolean z10) {
        this.f51431a = c4172s;
        this.f51432b = aVar;
        this.f51433c = j10;
        this.f51434d = z10;
    }

    @Override // Dh.e
    public final void accept(Object obj) {
        Hh.i iVar;
        MediaLibrary.MediaLibraryState it = (MediaLibrary.MediaLibraryState) obj;
        kotlin.jvm.internal.l.g(it, "it");
        MediaLibrary.MediaLibraryState mediaLibraryState = MediaLibrary.MediaLibraryState.INITIALIZED;
        C4172s c4172s = this.f51431a;
        if (it != mediaLibraryState) {
            if (it != MediaLibrary.MediaLibraryState.ERROR || (iVar = c4172s.f51409a) == null) {
                return;
            }
            Eh.b.a(iVar);
            return;
        }
        C4172s.b bVar = C4172s.f51405c;
        c4172s.e(this.f51432b, this.f51433c, this.f51434d);
        Hh.i iVar2 = c4172s.f51409a;
        if (iVar2 != null) {
            Eh.b.a(iVar2);
        }
    }
}
