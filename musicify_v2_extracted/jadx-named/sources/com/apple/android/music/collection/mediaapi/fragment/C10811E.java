package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.databinding.C8878g;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22109O1;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/E;", "Landroidx/fragment/app/DialogFragment;", "Lcom/apple/android/music/collection/mediaapi/fragment/F;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C10811E extends DialogFragment implements InterfaceC10814F {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f39889a = 0;

    /* JADX WARN: Code duplicated, block: B:9:0x0042  */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Spanned spannedFromHtml;
        C19981l.m26525g(inflater, "inflater");
        AbstractC22109O1 abstractC22109O1 = (AbstractC22109O1) C8878g.m11715d(inflater, R.layout.collection_notes_dialog, viewGroup, false, C8878g.f31039b);
        AbstractC8989G parentFragmentManager = getParentFragmentManager();
        C19981l.m26524f(parentFragmentManager, "getParentFragmentManager(...)");
        if (m15476e(this, parentFragmentManager)) {
            CustomTextView notesText = abstractC22109O1.f72412Z;
            C19981l.m26524f(notesText, "notesText");
            Bundle arguments = getArguments();
            InterfaceC10814F.a aVar = InterfaceC10814F.f39894s;
            String string = null;
            if (arguments != null) {
                aVar.getClass();
                String string2 = arguments.getString(InterfaceC10814F.a.f39896b);
                if (string2 != null) {
                    spannedFromHtml = Html.fromHtml(string2, 63, null, null);
                } else {
                    spannedFromHtml = null;
                }
            } else {
                spannedFromHtml = null;
            }
            notesText.setText(spannedFromHtml);
            ImageView imageView = abstractC22109O1.f72410X;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.D
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i10 = C10811E.f39889a;
                        ExtensionsKt.m19317w(this.f39884a);
                    }
                });
            }
            CustomTextView notesCollectionTitle = abstractC22109O1.f72411Y;
            C19981l.m26524f(notesCollectionTitle, "notesCollectionTitle");
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                aVar.getClass();
                string = arguments2.getString(InterfaceC10814F.a.f39897c);
            }
            notesCollectionTitle.setText(string);
        }
        return abstractC22109O1.f31017d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        try {
            if (C15557f1.m19406j(getContext())) {
                Window window = requireDialog().getWindow();
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.larger_margin);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.notes_dialog_width_tablet);
                int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.notes_dialog_height_tablet);
                int i10 = C15557f1.m19403g().widthPixels;
                if (i10 <= dimensionPixelSize2) {
                    dimensionPixelSize2 = i10 - (dimensionPixelSize * 2);
                }
                if (window != null) {
                    window.setLayout(dimensionPixelSize2, dimensionPixelSize3);
                }
                if (window != null) {
                    window.setGravity(17);
                }
            }
        } catch (IllegalStateException e10) {
            e10.getMessage();
        }
        super.onResume();
    }
}
