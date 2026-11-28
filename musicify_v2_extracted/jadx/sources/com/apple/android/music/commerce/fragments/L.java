package com.apple.android.music.commerce.fragments;

import android.os.Bundle;
import android.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import p132g0.C4984b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class L implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40088b;

    public /* synthetic */ L(Object obj, int i10) {
        this.f40087a = i10;
        this.f40088b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f40088b;
        switch (this.f40087a) {
            case 0:
                StorePageFragment storePageFragment = (StorePageFragment) obj;
                String currentlyLoadedUrl = storePageFragment.A1().getCurrentlyLoadedUrl();
                Bundle removeButtonForUrl = storePageFragment.A1().getRemoveButtonForUrl(currentlyLoadedUrl);
                if (removeButtonForUrl != null) {
                    storePageFragment.u1(2, removeButtonForUrl);
                }
                Bundle createButtonForUrl = storePageFragment.A1().getCreateButtonForUrl(currentlyLoadedUrl);
                if (createButtonForUrl == null) {
                    Toolbar toolbar = storePageFragment.f40142h;
                    if (toolbar != null) {
                        toolbar.setVisibility(8);
                    }
                } else {
                    storePageFragment.u1(1, createButtonForUrl);
                }
                break;
            case 1:
                int i10 = SwipingAddDownloadStateButton.f40662L;
                ((SwipingAddDownloadStateButton) obj).p(false);
                break;
            default:
                ActionMode actionMode = ((C4984b) obj).f58399h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                break;
        }
    }
}
