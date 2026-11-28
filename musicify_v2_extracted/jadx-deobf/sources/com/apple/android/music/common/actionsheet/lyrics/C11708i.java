package com.apple.android.music.common.actionsheet.lyrics;

import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11708i extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42274a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f42275b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11708i(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        super(0);
        this.f42274a = i10;
        this.f42275b = componentCallbacksC9028o;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f42274a) {
            case 0:
                return ((ShareLyricsActionSheetFragment) this.f42275b).requireActivity().getViewModelStore();
            default:
                return ((LibraryTabbedContentFragment) this.f42275b).requireActivity().getViewModelStore();
        }
    }
}
