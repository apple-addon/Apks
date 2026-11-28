package com.apple.android.music.commerce.fragments;

import android.os.Bundle;
import android.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import p648g0.C18596b;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC11329L implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41267a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41268b;

    public /* synthetic */ RunnableC11329L(Object obj, int i10) {
        this.f41267a = i10;
        this.f41268b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f41268b;
        switch (this.f41267a) {
            case 0:
                StorePageFragment storePageFragment = (StorePageFragment) obj;
                String currentlyLoadedUrl = storePageFragment.mo15664A1().getCurrentlyLoadedUrl();
                Bundle removeButtonForUrl = storePageFragment.mo15664A1().getRemoveButtonForUrl(currentlyLoadedUrl);
                if (removeButtonForUrl != null) {
                    storePageFragment.m15716u1(2, removeButtonForUrl);
                }
                Bundle createButtonForUrl = storePageFragment.mo15664A1().getCreateButtonForUrl(currentlyLoadedUrl);
                if (createButtonForUrl == null) {
                    Toolbar toolbar = storePageFragment.f41323h;
                    if (toolbar != null) {
                        toolbar.setVisibility(8);
                    }
                } else {
                    storePageFragment.m15716u1(1, createButtonForUrl);
                }
                break;
            case 1:
                int i10 = SwipingAddDownloadStateButton.f41849L;
                ((SwipingAddDownloadStateButton) obj).m15871p(false);
                break;
            default:
                ActionMode actionMode = ((C18596b) obj).f59950h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                break;
        }
    }
}
