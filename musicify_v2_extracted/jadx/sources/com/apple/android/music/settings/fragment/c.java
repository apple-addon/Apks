package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings/fragment/c;", "Lcom/apple/android/music/common/fragment/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends C3464a {
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(R.layout.layout_about_diagnostics, viewGroup, false);
        kotlin.jvm.internal.l.d(viewInflate);
        CustomTextView customTextView = (CustomTextView) viewInflate.findViewById(R.id.diagnostics_about_text);
        customTextView.setMovementMethod(new ScrollingMovementMethod());
        customTextView.setText(Html.fromHtml(getString(R.string.diagnostics_about_text), 0));
        customTextView.setMovementMethod(LinkMovementMethod.getInstance());
        return viewInflate;
    }
}
