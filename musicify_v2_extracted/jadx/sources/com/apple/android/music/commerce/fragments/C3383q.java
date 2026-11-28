package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.library2.C3647e;
import com.apple.android.music.library2.LibraryEditEpoxyController;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3383q implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f40276b;

    public /* synthetic */ C3383q(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40275a = i10;
        this.f40276b = componentCallbacksC2867o;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f40276b;
        switch (this.f40275a) {
            case 0:
                OffersFragment offersFragment = (OffersFragment) componentCallbacksC2867o;
                String str = offersFragment.f40102f;
                if (!((Boolean) obj).booleanValue()) {
                    CustomTextButton customTextButton = offersFragment.f40104h;
                    if (customTextButton != null) {
                        customTextButton.setEnabled(false);
                    }
                    offersFragment.showLoader(true, false);
                    offersFragment.n1().restartService();
                } else {
                    offersFragment.showLoader(false, false);
                    CustomTextButton customTextButton2 = offersFragment.f40104h;
                    if (customTextButton2 != null) {
                        customTextButton2.setEnabled(true);
                    }
                    offersFragment.n1().getOffersToDisplay();
                }
                break;
            default:
                List headerSectionsList = (List) obj;
                int i10 = C3647e.f44243e;
                kotlin.jvm.internal.l.g(headerSectionsList, "headerSectionsList");
                LibraryEditEpoxyController libraryEditEpoxyController = ((C3647e) componentCallbacksC2867o).f44246c;
                if (libraryEditEpoxyController != null) {
                    libraryEditEpoxyController.setData(headerSectionsList);
                }
                break;
        }
    }
}
