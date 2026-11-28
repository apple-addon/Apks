package com.apple.android.music.common.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;", "Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ScrollInterceptingEpoxyRecyclerView extends ExclusiveViewPoolEpoxyRecyclerView {

    /* JADX INFO: renamed from: w1 */
    public float f42915w1;

    /* JADX INFO: renamed from: x1 */
    public float f42916x1;

    /* JADX INFO: renamed from: y1 */
    public boolean f42917y1;

    /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11933a extends RecyclerView.AbstractC9418s {
        public C11933a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: a */
        public final void mo13322a(RecyclerView recyclerView, int i10) {
            ScrollInterceptingEpoxyRecyclerView.this.f42917y1 = i10 != 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScrollInterceptingEpoxyRecyclerView(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        RecyclerView.AbstractC9413n layoutManager = getLayoutManager();
        if (layoutManager == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        boolean zMo13414s = true;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f42915w1 = motionEvent.getX();
            this.f42916x1 = motionEvent.getY();
            if (this.f42917y1) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(1);
                return super.onInterceptTouchEvent(motionEventObtain);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            zMo13414s = Math.abs(motionEvent.getY() - this.f42916x1) > Math.abs(motionEvent.getX() - this.f42915w1) ? layoutManager.mo13414s() : layoutManager.mo13412r();
        }
        if (zMo13414s) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScrollInterceptingEpoxyRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    public /* synthetic */ ScrollInterceptingEpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollInterceptingEpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        m13478j(new C11933a());
    }
}
