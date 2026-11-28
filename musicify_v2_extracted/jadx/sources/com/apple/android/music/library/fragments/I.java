package com.apple.android.music.library.fragments;

import android.content.Context;
import android.view.View;
import com.apple.android.music.common.C3466g;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C3466g f43765T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final /* synthetic */ LibraryFragment f43766U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(LibraryFragment libraryFragment, Context context, C3466g c3466g, C3466g c3466g2) {
        super(context, c3466g);
        this.f43766U = libraryFragment;
        this.f43765T = c3466g2;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int i10, View view, CollectionItemView collectionItemView) {
        if (this.f43765T.f(i10) != 52) {
            a0(collectionItemView, view, i10, null);
            return;
        }
        Qb.a.f15781a.getClass();
        if (Qb.a.k()) {
            SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
            StoreListener.c(new StoreListener.c());
            return;
        }
        LibraryFragment libraryFragment = this.f43766U;
        if (!libraryFragment.canLoadContent()) {
            libraryFragment.f43863j0.showErrorView(true);
        } else {
            ArrayList arrayList = LibraryFragment.f43846m0;
            libraryFragment.f45372a.notifyEvent(15, new CommerceUIPageEventPayload("subscriptionoffers", K().x0(), "LibraryCTA"));
        }
    }
}
