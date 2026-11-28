package com.apple.android.music.library.fragments;

import android.util.TypedValue;
import androidx.databinding.InterfaceC8879h;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12618C extends InterfaceC8879h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryDetailsPageFragment f44974a;

    public C12618C(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f44974a = libraryDetailsPageFragment;
    }

    @Override // androidx.databinding.InterfaceC8879h.a
    /* JADX INFO: renamed from: a */
    public final void mo11701a(int i10, InterfaceC8879h interfaceC8879h) {
        if (i10 == 182) {
            interfaceC8879h.removeOnPropertyChangedCallback(this);
            LibraryDetailsPageFragment libraryDetailsPageFragment = this.f44974a;
            float f10 = libraryDetailsPageFragment.f45046o0.f75154g0.f72858d0;
            TypedValue typedValue = new TypedValue();
            libraryDetailsPageFragment.f45046o0.f31017d.getResources().getValue(R.dimen.tooltip_sort_translation_x_multipler, typedValue, true);
            float f11 = typedValue.getFloat();
            if (libraryDetailsPageFragment.f45046o0.f31017d.getResources().getBoolean(R.bool.isrtl)) {
                f11 *= -1.0f;
            }
            libraryDetailsPageFragment.f45046o0.f75148a0.setTranslationX(f10 * f11);
        }
    }
}
