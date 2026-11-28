package com.apple.android.music.library.fragments;

import android.util.TypedValue;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C extends androidx.databinding.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f43748a;

    public C(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f43748a = libraryDetailsPageFragment;
    }

    @Override // androidx.databinding.h.a
    public final void a(int i10, androidx.databinding.h hVar) {
        if (i10 == 182) {
            hVar.removeOnPropertyChangedCallback(this);
            LibraryDetailsPageFragment libraryDetailsPageFragment = this.f43748a;
            float f10 = libraryDetailsPageFragment.f43820o0.f73446g0.f71150d0;
            TypedValue typedValue = new TypedValue();
            libraryDetailsPageFragment.f43820o0.f30564d.getResources().getValue(R.dimen.tooltip_sort_translation_x_multipler, typedValue, true);
            float f11 = typedValue.getFloat();
            if (libraryDetailsPageFragment.f43820o0.f30564d.getResources().getBoolean(R.bool.isrtl)) {
                f11 *= -1.0f;
            }
            libraryDetailsPageFragment.f43820o0.f73440a0.setTranslationX(f10 * f11);
        }
    }
}
