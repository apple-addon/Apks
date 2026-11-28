package com.apple.android.music.common.recyclerview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "Lc8/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/RecyclerView$f;", "adapter", "", "setAdapter", "(Landroidx/recyclerview/widget/RecyclerView$f;)V", "Lc8/d;", "v1", "Lc8/d;", "getAdapterChangedListener", "()Lc8/d;", "setAdapterChangedListener", "(Lc8/d;)V", "adapterChangedListener", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ExclusiveViewPoolEpoxyRecyclerView extends com.airbnb.epoxy.EpoxyRecyclerView implements p054c8.i {

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public p054c8.d f41720v1;

    public ExclusiveViewPoolEpoxyRecyclerView(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public ExclusiveViewPoolEpoxyRecyclerView(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public ExclusiveViewPoolEpoxyRecyclerView(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            return
    }

    public /* synthetic */ ExclusiveViewPoolEpoxyRecyclerView(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public final boolean F0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public final void G0(androidx.recyclerview.widget.RecyclerView.f<?> r1, boolean r2) {
            r0 = this;
            r0.getAdapter()
            super.G0(r1, r2)
            c8.d r0 = r0.getAdapterChangedListener()
            if (r0 == 0) goto Lf
            r0.a()
        Lf:
            return
    }

    public p054c8.d getAdapterChangedListener() {
            r0 = this;
            c8.d r0 = r0.f41720v1
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            super.onLayout(r2, r3, r4, r5, r6)     // Catch: java.lang.NullPointerException -> L4
            return
        L4:
            r0 = move-exception
            r1 = r0
            com.google.firebase.crashlytics.FirebaseCrashlytics r2 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.String r4 = "ExclusiveViewPoolEpoxyRecyclerView - crash in onLayout"
            r3.<init>(r4, r1)
            r2.recordException(r3)
            return
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(androidx.recyclerview.widget.RecyclerView.f<?> r1) {
            r0 = this;
            r0.getAdapter()
            super.setAdapter(r1)
            c8.d r0 = r0.getAdapterChangedListener()
            if (r0 == 0) goto Lf
            r0.a()
        Lf:
            return
    }

    @Override // p054c8.i
    public void setAdapterChangedListener(p054c8.d r1) {
            r0 = this;
            r0.f41720v1 = r1
            return
    }
}
