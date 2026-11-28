package com.apple.android.music.collection.fragment;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.collection.fragment.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10671b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39599a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f39600b;

    public /* synthetic */ ViewOnClickListenerC10671b(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f39599a = i10;
        this.f39600b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f39600b;
        switch (this.f39599a) {
            case 0:
                String str = DialogHostFragment.f39579d;
                DialogHostFragment dialogHostFragment = (DialogHostFragment) componentCallbacksC9028o;
                ExtensionsKt.m19317w(dialogHostFragment);
                dialogHostFragment.m15257e1();
                break;
            default:
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) componentCallbacksC9028o;
                libraryDetailsPageFragment.f45027V.mo2737z(-1, view, libraryDetailsPageFragment.f45036e0.getSeeMoreCollectionItemView());
                break;
        }
    }
}
