package com.apple.android.music.common.actionsheet.lyrics;

import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11709j extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42276a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f42277b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11709j(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        super(0);
        this.f42276a = i10;
        this.f42277b = componentCallbacksC9028o;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f42276a) {
            case 0:
                return ((ShareLyricsActionSheetFragment) this.f42277b).requireActivity().getDefaultViewModelCreationExtras();
            default:
                return ((LibraryTabbedContentFragment) this.f42277b).requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
