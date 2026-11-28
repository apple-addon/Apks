package com.apple.android.music.library2;

import android.os.Bundle;
import androidx.fragment.app.InterfaceC8995M;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.C12375f0;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.player.viewmodel.EmojiBar;
import java.util.Collection;
import java.util.concurrent.Semaphore;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0872d;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p734kb.C19897k;

/* JADX INFO: renamed from: com.apple.android.music.library2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12860j implements InterfaceC10411b0, InterfaceC8995M, InterfaceC25930p, OnDuplicatesDialogEvent.InterfaceC10506a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f45488a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45489b;

    public /* synthetic */ C12860j(Object obj, Object obj2) {
        this.f45488a = obj;
        this.f45489b = obj2;
    }

    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.InterfaceC10506a
    /* JADX INFO: renamed from: a */
    public void mo3650a(boolean z10) {
        PlaylistDialogJNIConnectorKotlin.lambda$call$0((int[]) this.f45488a, (Semaphore) this.f45489b, z10);
    }

    @Override // androidx.fragment.app.InterfaceC8995M
    /* JADX INFO: renamed from: b */
    public void mo831b(String s10, Bundle bundle) {
        String str = PlayerSongViewFragment.f47959t0;
        C19981l.m26525g(s10, "s");
        if (s10.hashCode() == 733475211 && s10.equals("result_emojikeyboard")) {
            ((PlayerSongViewFragment) this.f45488a).m17420W1((EmojiBar) this.f45489b, bundle.getString(EmojiClass.TABLE_NAME));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        LibraryMainContentEpoxyController.buildPageTitleModel$lambda$31$lambda$30((LibraryMainContentEpoxyController) this.f45488a, (C12375f0) this.f45489b, (C12375f0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p1000zh.InterfaceC25930p
    public void subscribe(InterfaceC25928n interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        final C4059J0 c4059j0M6221c = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C19897k((Collection) this.f45488a, (String) this.f45489b, aVar, null), 3);
        aVar.m5759b(new InterfaceC0872d() { // from class: kb.i
            @Override // p083Dh.InterfaceC0872d
            public final void cancel() {
                c4059j0M6221c.mo6132a(null);
            }
        });
    }
}
