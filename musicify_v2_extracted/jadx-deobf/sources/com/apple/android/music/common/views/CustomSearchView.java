package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15566i1;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/common/views/CustomSearchView;", "Landroidx/appcompat/widget/SearchView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View$OnFocusChangeListener;", "listener", "", "setEditTextFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CustomSearchView extends SearchView {

    /* JADX INFO: renamed from: M0 */
    public final TextView f43428M0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSearchView(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    public final void setEditTextFocusChangeListener(View.OnFocusChangeListener listener) {
        C19981l.m26525g(listener, "listener");
        TextView textView = this.f43428M0;
        if (textView != null) {
            textView.setOnFocusChangeListener(listener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        TextView textView = (TextView) findViewById(R.id.search_src_text);
        if (textView != null) {
            this.f43428M0 = textView;
        } else {
            textView = null;
        }
        if (textView != null) {
            C15566i1.m19449q(textView, attributeSet, null, false, 12);
        } else {
            C0532k.m1028e();
        }
    }

    public /* synthetic */ CustomSearchView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }
}
