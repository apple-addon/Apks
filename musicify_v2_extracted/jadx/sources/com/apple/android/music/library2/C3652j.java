package com.apple.android.music.library2;

import Nj.C1699g;
import Nj.J0;
import Nj.Y;
import android.os.Bundle;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.C3589f0;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.player.viewmodel.EmojiBar;
import java.util.Collection;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: com.apple.android.music.library2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3652j implements b0, androidx.fragment.app.M, p522zh.p, OnDuplicatesDialogEvent.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f44259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44260b;

    public /* synthetic */ C3652j(Object obj, Object obj2) {
        this.f44259a = obj;
        this.f44260b = obj2;
    }

    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
    public void a(boolean z10) {
        PlaylistDialogJNIConnectorKotlin.lambda$call$0((int[]) this.f44259a, (Semaphore) this.f44260b, z10);
    }

    @Override // androidx.fragment.app.M
    public void b(String s10, Bundle bundle) {
        String str = PlayerSongViewFragment.f46687t0;
        kotlin.jvm.internal.l.g(s10, "s");
        if (s10.hashCode() == 733475211 && s10.equals("result_emojikeyboard")) {
            ((PlayerSongViewFragment) this.f44259a).W1((EmojiBar) this.f44260b, bundle.getString(EmojiClass.TABLE_NAME));
        }
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        LibraryMainContentEpoxyController.buildPageTitleModel$lambda$31$lambda$30((LibraryMainContentEpoxyController) this.f44259a, (C3589f0) this.f44260b, (C3589f0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // p522zh.p
    public void subscribe(p522zh.n nVar) {
        Xj.c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        final J0 j0C = C1699g.c(Nj.H.a(Xj.b.f26480b), null, null, new p224kb.k((Collection) this.f44259a, (String) this.f44260b, c0120a, null), 3);
        c0120a.b(new Dh.d() { // from class: kb.i
            @Override // Dh.d
            public final void cancel() {
                j0C.a(null);
            }
        });
    }
}
