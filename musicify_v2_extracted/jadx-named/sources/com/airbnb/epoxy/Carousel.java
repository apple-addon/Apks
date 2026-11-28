package com.airbnb.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC9385G;
import androidx.recyclerview.widget.C9452u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Carousel extends EpoxyRecyclerView {

    /* JADX INFO: renamed from: w1 */
    public static AbstractC10381c f37953w1 = new C10379a();

    /* JADX INFO: renamed from: x1 */
    public static int f37954x1 = 8;

    /* JADX INFO: renamed from: v1 */
    public float f37955v1;

    /* JADX INFO: renamed from: com.airbnb.epoxy.Carousel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C10379a extends AbstractC10381c {
        @Override // com.airbnb.epoxy.Carousel.AbstractC10381c
        /* JADX INFO: renamed from: a */
        public final AbstractC9385G mo14883a() {
            return new C9452u();
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.Carousel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C10380b {

        /* JADX INFO: renamed from: a */
        public final int f37956a;

        /* JADX INFO: renamed from: b */
        public final int f37957b;

        /* JADX INFO: renamed from: c */
        public final int f37958c;

        /* JADX INFO: renamed from: d */
        public final int f37959d;

        /* JADX INFO: renamed from: e */
        public final int f37960e;

        /* JADX INFO: renamed from: f */
        public final a f37961f;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: com.airbnb.epoxy.Carousel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ a[] $VALUES;

            /* JADX INFO: renamed from: DP */
            public static final a f37962DP;

            /* JADX INFO: renamed from: PX */
            public static final a f37963PX;
            public static final a RESOURCE;

            static {
                a aVar = new a("PX", 0);
                f37963PX = aVar;
                a aVar2 = new a("DP", 1);
                f37962DP = aVar2;
                a aVar3 = new a("RESOURCE", 2);
                RESOURCE = aVar3;
                $VALUES = new a[]{aVar, aVar2, aVar3};
            }

            public a() {
                throw null;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) $VALUES.clone();
            }
        }

        public C10380b(int i10, int i11, int i12, int i13, int i14) {
            a aVar = a.f37963PX;
            this.f37956a = i10;
            this.f37957b = i11;
            this.f37958c = i12;
            this.f37959d = i13;
            this.f37960e = i14;
            this.f37961f = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C10380b.class == obj.getClass()) {
                C10380b c10380b = (C10380b) obj;
                if (this.f37956a == c10380b.f37956a && this.f37957b == c10380b.f37957b && this.f37958c == c10380b.f37958c && this.f37959d == c10380b.f37959d && this.f37960e == c10380b.f37960e) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (((((((this.f37956a * 31) + this.f37957b) * 31) + this.f37958c) * 31) + this.f37959d) * 31) + this.f37960e;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.Carousel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC10381c {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC9385G mo14883a();
    }

    public Carousel(Context context) {
        super(context);
    }

    public static void setDefaultGlobalSnapHelperFactory(AbstractC10381c abstractC10381c) {
        f37953w1 = abstractC10381c;
    }

    public static void setDefaultItemSpacingDp(int i10) {
        f37954x1 = i10;
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    /* JADX INFO: renamed from: D0 */
    public final void mo14882D0() {
        super.mo14882D0();
        int defaultSpacingBetweenItemsDp = getDefaultSpacingBetweenItemsDp();
        if (defaultSpacingBetweenItemsDp >= 0) {
            setItemSpacingDp(defaultSpacingBetweenItemsDp);
            if (getPaddingLeft() == 0 && getPaddingRight() == 0 && getPaddingTop() == 0 && getPaddingBottom() == 0) {
                setPaddingDp(defaultSpacingBetweenItemsDp);
            }
        }
        AbstractC10381c snapHelperFactory = getSnapHelperFactory();
        if (snapHelperFactory != null) {
            getContext();
            snapHelperFactory.mo14883a().mo13319b(this);
        }
        setRemoveAdapterWhenDetachedFromWindow(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: X */
    public void mo13462X(View view) {
        int measuredHeight;
        int paddingTop;
        int measuredWidth;
        if (this.f37955v1 > 0.0f) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            view.setTag(R.id.epoxy_recycler_view_child_initial_size_id, Integer.valueOf(layoutParams.width));
            int i10 = getSpacingDecorator().f38170a;
            int paddingBottom = 0;
            int i11 = i10 > 0 ? (int) (i10 * this.f37955v1) : 0;
            boolean zMo13412r = getLayoutManager().mo13412r();
            if (zMo13412r) {
                if (getWidth() > 0) {
                    measuredWidth = getWidth();
                } else {
                    measuredWidth = getMeasuredWidth() > 0 ? getMeasuredWidth() : getContext().getResources().getDisplayMetrics().widthPixels;
                }
                paddingTop = measuredWidth - getPaddingLeft();
                if (getClipToPadding()) {
                    paddingBottom = getPaddingRight();
                }
            } else {
                if (getHeight() > 0) {
                    measuredHeight = getHeight();
                } else {
                    measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : getContext().getResources().getDisplayMetrics().heightPixels;
                }
                paddingTop = measuredHeight - getPaddingTop();
                if (getClipToPadding()) {
                    paddingBottom = getPaddingBottom();
                }
            }
            int i12 = (int) (((paddingTop - paddingBottom) - i11) / this.f37955v1);
            if (zMo13412r) {
                layoutParams.width = i12;
            } else {
                layoutParams.height = i12;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: Y */
    public final void mo13463Y(View view) {
        Object tag = view.getTag(R.id.epoxy_recycler_view_child_initial_size_id);
        if (tag instanceof Integer) {
            view.getLayoutParams().width = ((Integer) tag).intValue();
            view.setTag(R.id.epoxy_recycler_view_child_initial_size_id, null);
        }
    }

    public int getDefaultSpacingBetweenItemsDp() {
        return f37954x1;
    }

    public float getNumViewsToShowOnScreen() {
        return this.f37955v1;
    }

    public AbstractC10381c getSnapHelperFactory() {
        return f37953w1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setHasFixedSize(boolean z10) {
        super.setHasFixedSize(z10);
    }

    public void setInitialPrefetchItemCount(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("numItemsToPrefetch must be greater than 0");
        }
        if (i10 == 0) {
            i10 = 2;
        }
        RecyclerView.AbstractC9413n layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).f33600f0 = i10;
        }
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public void setModels(List<? extends AbstractC10469w<?>> list) {
        super.setModels(list);
    }

    public void setNumViewsToShowOnScreen(float f10) {
        this.f37955v1 = f10;
        setInitialPrefetchItemCount((int) Math.ceil(f10));
    }

    public void setPadding(C10380b c10380b) {
        if (c10380b == null) {
            setPaddingDp(0);
            return;
        }
        C10380b.a aVar = C10380b.a.f37963PX;
        int i10 = c10380b.f37960e;
        int i11 = c10380b.f37959d;
        int i12 = c10380b.f37958c;
        int i13 = c10380b.f37957b;
        int i14 = c10380b.f37956a;
        C10380b.a aVar2 = c10380b.f37961f;
        if (aVar2 == aVar) {
            setPadding(i14, i13, i12, i11);
            setItemSpacingPx(i10);
        } else if (aVar2 == C10380b.a.f37962DP) {
            setPadding(m14887C0(i14), m14887C0(i13), m14887C0(i12), m14887C0(i11));
            setItemSpacingPx(m14887C0(i10));
        } else if (aVar2 == C10380b.a.RESOURCE) {
            setPadding(m14888E0(i14), m14888E0(i13), m14888E0(i12), m14888E0(i11));
            setItemSpacingPx(m14888E0(i10));
        }
    }

    public void setPaddingDp(int i10) {
        if (i10 == -1) {
            i10 = getDefaultSpacingBetweenItemsDp();
        }
        int iM14887C0 = m14887C0(i10);
        setPadding(iM14887C0, iM14887C0, iM14887C0, iM14887C0);
        setItemSpacingPx(iM14887C0);
    }

    public void setPaddingRes(int i10) {
        int iM14888E0 = m14888E0(i10);
        setPadding(iM14888E0, iM14888E0, iM14888E0, iM14888E0);
        setItemSpacingPx(iM14888E0);
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
