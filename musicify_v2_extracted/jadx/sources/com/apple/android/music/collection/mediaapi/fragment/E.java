package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/E;", "Landroidx/fragment/app/DialogFragment;", "Lcom/apple/android/music/collection/mediaapi/fragment/F;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E extends DialogFragment implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f38718a = 0;

    /* JADX WARN: Code duplicated, block: B:9:0x0042  */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Spanned spannedFromHtml;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        p338q8.O1 o10 = (p338q8.O1) androidx.databinding.g.d(inflater, R.layout.collection_notes_dialog, viewGroup, false, androidx.databinding.g.f30585b);
        androidx.fragment.app.G parentFragmentManager = getParentFragmentManager();
        kotlin.jvm.internal.l.f(parentFragmentManager, "getParentFragmentManager(...)");
        if (e(this, parentFragmentManager)) {
            CustomTextView notesText = o10.f70704Z;
            kotlin.jvm.internal.l.f(notesText, "notesText");
            Bundle arguments = getArguments();
            F.a aVar = F.f38723s;
            String string = null;
            if (arguments != null) {
                aVar.getClass();
                String string2 = arguments.getString(F.a.f38725b);
                if (string2 != null) {
                    spannedFromHtml = Html.fromHtml(string2, 63, null, null);
                } else {
                    spannedFromHtml = null;
                }
            } else {
                spannedFromHtml = null;
            }
            notesText.setText(spannedFromHtml);
            ImageView imageView = o10.f70702X;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.D
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i10 = E.f38718a;
                        ExtensionsKt.w(this.f38713a);
                    }
                });
            }
            CustomTextView notesCollectionTitle = o10.f70703Y;
            kotlin.jvm.internal.l.f(notesCollectionTitle, "notesCollectionTitle");
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                aVar.getClass();
                string = arguments2.getString(F.a.f38726c);
            }
            notesCollectionTitle.setText(string);
        }
        return o10.f30564d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        try {
            if (com.apple.android.music.utils.f1.j(getContext())) {
                Window window = requireDialog().getWindow();
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.larger_margin);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.notes_dialog_width_tablet);
                int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.notes_dialog_height_tablet);
                int i10 = com.apple.android.music.utils.f1.g().widthPixels;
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
