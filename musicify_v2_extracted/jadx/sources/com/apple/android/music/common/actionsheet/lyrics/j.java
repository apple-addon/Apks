package com.apple.android.music.common.actionsheet.lyrics;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.library2.LibraryTabbedContentFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f41085b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        super(0);
        this.f41084a = i10;
        this.f41085b = componentCallbacksC2867o;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f41084a) {
            case 0:
                return ((ShareLyricsActionSheetFragment) this.f41085b).requireActivity().getDefaultViewModelCreationExtras();
            default:
                return ((LibraryTabbedContentFragment) this.f41085b).requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
