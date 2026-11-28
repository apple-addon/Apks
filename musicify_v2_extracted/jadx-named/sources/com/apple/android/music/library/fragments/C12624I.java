package com.apple.android.music.library.fragments;

import android.content.Context;
import android.view.View;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.ArrayList;
import p137G7.C1573a;
import p347Qb.C4777a;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12624I extends C11931r {

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ C11909g f44991T;

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ LibraryFragment f44992U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12624I(LibraryFragment libraryFragment, Context context, C11909g c11909g, C11909g c11909g2) {
        super(context, c11909g);
        this.f44992U = libraryFragment;
        this.f44991T = c11909g2;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        if (this.f44991T.mo7344f(i10) != 52) {
            m16077a0(collectionItemView, view, i10, null);
            return;
        }
        C4777a.f15977a.getClass();
        if (C4777a.m7057k()) {
            SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
            StoreListener.m19379c(new StoreListener.C15523c());
            return;
        }
        LibraryFragment libraryFragment = this.f44992U;
        if (!libraryFragment.canLoadContent()) {
            libraryFragment.f45089j0.showErrorView(true);
        } else {
            ArrayList arrayList = LibraryFragment.f45072m0;
            libraryFragment.f46613a.notifyEvent(15, new CommerceUIPageEventPayload("subscriptionoffers", m16067K().mo15980x0(), "LibraryCTA"));
        }
    }
}
