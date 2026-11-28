package com.apple.android.music.common;

import com.apple.android.medialibrary.library.MediaLibrary;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f40402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p452w6.c, Unit> f40403b;

    /* JADX WARN: Multi-variable type inference failed */
    public C(B b10, p308oi.l<? super p452w6.c, Unit> lVar) {
        this.f40402a = b10;
        this.f40403b = lVar;
    }

    @Override // Dh.e
    public final void accept(Object obj) {
        Hh.i iVar;
        MediaLibrary.MediaLibraryState mediaLibraryState = (MediaLibrary.MediaLibraryState) obj;
        kotlin.jvm.internal.l.g(mediaLibraryState, "mediaLibraryState");
        boolean z10 = mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED;
        B b10 = this.f40402a;
        String str = b10.f40332d;
        mediaLibraryState.toString();
        if (!z10) {
            if (MediaLibrary.MediaLibraryState.ERROR != mediaLibraryState || (iVar = b10.f40329a) == null) {
                return;
            }
            Eh.b.a(iVar);
            return;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        p308oi.l<p452w6.c, Unit> lVar = this.f40403b;
        if (mediaLibraryD0 == null) {
            lVar.invoke(null);
        } else {
            b10.f40330b = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37788r.i(p502yh.a.a()).j(new A(b10, lVar), new D0().a());
        }
        Hh.i iVar2 = b10.f40329a;
        if (iVar2 != null) {
            Eh.b.a(iVar2);
        }
    }
}
