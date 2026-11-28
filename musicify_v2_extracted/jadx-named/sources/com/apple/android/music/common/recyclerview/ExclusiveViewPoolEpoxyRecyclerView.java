package com.apple.android.music.common.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p579c8.InterfaceC10153d;
import p579c8.InterfaceC10158i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "Lc8/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/RecyclerView$f;", "adapter", "", "setAdapter", "(Landroidx/recyclerview/widget/RecyclerView$f;)V", "Lc8/d;", "v1", "Lc8/d;", "getAdapterChangedListener", "()Lc8/d;", "setAdapterChangedListener", "(Lc8/d;)V", "adapterChangedListener", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class ExclusiveViewPoolEpoxyRecyclerView extends EpoxyRecyclerView implements InterfaceC10158i {

    /* JADX INFO: renamed from: v1, reason: from kotlin metadata */
    public InterfaceC10153d adapterChangedListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExclusiveViewPoolEpoxyRecyclerView(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    /* JADX INFO: renamed from: F0 */
    public final boolean mo14700F0() {
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    /* JADX INFO: renamed from: G0 */
    public final void mo14889G0(RecyclerView.AbstractC9405f<?> abstractC9405f, boolean z10) {
        getAdapter();
        super.mo14889G0(abstractC9405f, z10);
        InterfaceC10153d adapterChangedListener = getAdapterChangedListener();
        if (adapterChangedListener != null) {
            adapterChangedListener.mo14699a();
        }
    }

    public InterfaceC10153d getAdapterChangedListener() {
        return this.adapterChangedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        try {
            super.onLayout(z10, i10, i11, i12, i13);
        } catch (NullPointerException e10) {
            FirebaseCrashlytics.getInstance().recordException(new Throwable("ExclusiveViewPoolEpoxyRecyclerView - crash in onLayout", e10));
        }
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.AbstractC9405f<?> adapter) {
        getAdapter();
        super.setAdapter(adapter);
        InterfaceC10153d adapterChangedListener = getAdapterChangedListener();
        if (adapterChangedListener != null) {
            adapterChangedListener.mo14699a();
        }
    }

    @Override // p579c8.InterfaceC10158i
    public void setAdapterChangedListener(InterfaceC10153d interfaceC10153d) {
        this.adapterChangedListener = interfaceC10153d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExclusiveViewPoolEpoxyRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    public /* synthetic */ ExclusiveViewPoolEpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExclusiveViewPoolEpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
    }
}
