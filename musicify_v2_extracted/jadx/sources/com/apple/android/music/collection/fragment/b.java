package com.apple.android.music.collection.fragment;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f38431b;

    public /* synthetic */ b(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f38430a = i10;
        this.f38431b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f38431b;
        switch (this.f38430a) {
            case 0:
                String str = DialogHostFragment.f38410d;
                DialogHostFragment dialogHostFragment = (DialogHostFragment) componentCallbacksC2867o;
                ExtensionsKt.w(dialogHostFragment);
                dialogHostFragment.e1();
                break;
            default:
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) componentCallbacksC2867o;
                libraryDetailsPageFragment.f43801V.z(-1, view, libraryDetailsPageFragment.f43810e0.getSeeMoreCollectionItemView());
                break;
        }
    }
}
