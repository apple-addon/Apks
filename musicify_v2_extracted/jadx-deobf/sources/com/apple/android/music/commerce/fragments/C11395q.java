package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.library2.C12855e;
import com.apple.android.music.library2.LibraryEditEpoxyController;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11395q implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41458a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f41459b;

    public /* synthetic */ C11395q(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f41458a = i10;
        this.f41459b = componentCallbacksC9028o;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f41459b;
        switch (this.f41458a) {
            case 0:
                OffersFragment offersFragment = (OffersFragment) componentCallbacksC9028o;
                String str = offersFragment.f41282f;
                if (!((Boolean) obj).booleanValue()) {
                    CustomTextButton customTextButton = offersFragment.f41284h;
                    if (customTextButton != null) {
                        customTextButton.setEnabled(false);
                    }
                    offersFragment.showLoader(true, false);
                    offersFragment.m15691n1().restartService();
                } else {
                    offersFragment.showLoader(false, false);
                    CustomTextButton customTextButton2 = offersFragment.f41284h;
                    if (customTextButton2 != null) {
                        customTextButton2.setEnabled(true);
                    }
                    offersFragment.m15691n1().getOffersToDisplay();
                }
                break;
            default:
                List headerSectionsList = (List) obj;
                int i10 = C12855e.f45472e;
                C19981l.m26525g(headerSectionsList, "headerSectionsList");
                LibraryEditEpoxyController libraryEditEpoxyController = ((C12855e) componentCallbacksC9028o).f45475c;
                if (libraryEditEpoxyController != null) {
                    libraryEditEpoxyController.setData(headerSectionsList);
                }
                break;
        }
    }
}
