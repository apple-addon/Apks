package com.apple.android.music.common.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;", "Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollInterceptingEpoxyRecyclerView extends ExclusiveViewPoolEpoxyRecyclerView {

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public float f41721w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public float f41722x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public boolean f41723y1;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends RecyclerView.s {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(RecyclerView recyclerView, int i10) {
            ScrollInterceptingEpoxyRecyclerView.this.f41723y1 = i10 != 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScrollInterceptingEpoxyRecyclerView(Context context) {
        this(context, null, 6, 0);
        l.g(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        RecyclerView.n layoutManager = getLayoutManager();
        if (layoutManager == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        boolean zS = true;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f41721w1 = motionEvent.getX();
            this.f41722x1 = motionEvent.getY();
            if (this.f41723y1) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(1);
                return super.onInterceptTouchEvent(motionEventObtain);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            zS = Math.abs(motionEvent.getY() - this.f41722x1) > Math.abs(motionEvent.getX() - this.f41721w1) ? layoutManager.s() : layoutManager.r();
        }
        if (zS) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScrollInterceptingEpoxyRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        l.g(context, "context");
    }

    public /* synthetic */ ScrollInterceptingEpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollInterceptingEpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        l.g(context, "context");
        j(new a());
    }
}
