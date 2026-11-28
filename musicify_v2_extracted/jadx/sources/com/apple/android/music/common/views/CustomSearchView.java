package com.apple.android.music.common.views;

import C3.C0993k;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.apple.android.music.R;
import com.apple.android.music.utils.i1;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/common/views/CustomSearchView;", "Landroidx/appcompat/widget/SearchView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View$OnFocusChangeListener;", "listener", "", "setEditTextFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomSearchView extends SearchView {

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final TextView f42231M0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSearchView(Context context) {
        this(context, null, 6, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    public final void setEditTextFocusChangeListener(View.OnFocusChangeListener listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        TextView textView = this.f42231M0;
        if (textView != null) {
            textView.setOnFocusChangeListener(listener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
        TextView textView = (TextView) findViewById(R.id.search_src_text);
        if (textView != null) {
            this.f42231M0 = textView;
        } else {
            textView = null;
        }
        if (textView != null) {
            i1.q(textView, attributeSet, null, false, 12);
        } else {
            C0993k.e();
        }
    }

    public /* synthetic */ CustomSearchView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }
}
