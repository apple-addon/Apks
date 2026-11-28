package com.airbnb.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Carousel extends EpoxyRecyclerView {

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static c f37369w1 = new a();

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static int f37370x1 = 8;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public float f37371v1;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends c {
        @Override // com.airbnb.epoxy.Carousel.c
        public final androidx.recyclerview.widget.G a() {
            return new androidx.recyclerview.widget.u();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f37372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f37375d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f37376e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final a f37377f;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ a[] $VALUES;
            public static final a DP;
            public static final a PX;
            public static final a RESOURCE;

            static {
                a aVar = new a("PX", 0);
                PX = aVar;
                a aVar2 = new a("DP", 1);
                DP = aVar2;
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

        public b(int i10, int i11, int i12, int i13, int i14) {
            a aVar = a.PX;
            this.f37372a = i10;
            this.f37373b = i11;
            this.f37374c = i12;
            this.f37375d = i13;
            this.f37376e = i14;
            this.f37377f = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f37372a == bVar.f37372a && this.f37373b == bVar.f37373b && this.f37374c == bVar.f37374c && this.f37375d == bVar.f37375d && this.f37376e == bVar.f37376e) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (((((((this.f37372a * 31) + this.f37373b) * 31) + this.f37374c) * 31) + this.f37375d) * 31) + this.f37376e;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public abstract androidx.recyclerview.widget.G a();
    }

    public Carousel(Context context) {
        super(context);
    }

    public static void setDefaultGlobalSnapHelperFactory(c cVar) {
        f37369w1 = cVar;
    }

    public static void setDefaultItemSpacingDp(int i10) {
        f37370x1 = i10;
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public final void D0() {
        super.D0();
        int defaultSpacingBetweenItemsDp = getDefaultSpacingBetweenItemsDp();
        if (defaultSpacingBetweenItemsDp >= 0) {
            setItemSpacingDp(defaultSpacingBetweenItemsDp);
            if (getPaddingLeft() == 0 && getPaddingRight() == 0 && getPaddingTop() == 0 && getPaddingBottom() == 0) {
                setPaddingDp(defaultSpacingBetweenItemsDp);
            }
        }
        c snapHelperFactory = getSnapHelperFactory();
        if (snapHelperFactory != null) {
            getContext();
            snapHelperFactory.a().b(this);
        }
        setRemoveAdapterWhenDetachedFromWindow(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void X(View view) {
        int measuredHeight;
        int paddingTop;
        int measuredWidth;
        if (this.f37371v1 > 0.0f) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            view.setTag(R.id.epoxy_recycler_view_child_initial_size_id, Integer.valueOf(layoutParams.width));
            int i10 = getSpacingDecorator().f37581a;
            int paddingBottom = 0;
            int i11 = i10 > 0 ? (int) (i10 * this.f37371v1) : 0;
            boolean zR = getLayoutManager().r();
            if (zR) {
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
            int i12 = (int) (((paddingTop - paddingBottom) - i11) / this.f37371v1);
            if (zR) {
                layoutParams.width = i12;
            } else {
                layoutParams.height = i12;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void Y(View view) {
        Object tag = view.getTag(R.id.epoxy_recycler_view_child_initial_size_id);
        if (tag instanceof Integer) {
            view.getLayoutParams().width = ((Integer) tag).intValue();
            view.setTag(R.id.epoxy_recycler_view_child_initial_size_id, null);
        }
    }

    public int getDefaultSpacingBetweenItemsDp() {
        return f37370x1;
    }

    public float getNumViewsToShowOnScreen() {
        return this.f37371v1;
    }

    public c getSnapHelperFactory() {
        return f37369w1;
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
        RecyclerView.n layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).f33099f0 = i10;
        }
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public void setModels(List<? extends AbstractC3245w<?>> list) {
        super.setModels(list);
    }

    public void setNumViewsToShowOnScreen(float f10) {
        this.f37371v1 = f10;
        setInitialPrefetchItemCount((int) Math.ceil(f10));
    }

    public void setPadding(b bVar) {
        if (bVar == null) {
            setPaddingDp(0);
            return;
        }
        b.a aVar = b.a.PX;
        int i10 = bVar.f37376e;
        int i11 = bVar.f37375d;
        int i12 = bVar.f37374c;
        int i13 = bVar.f37373b;
        int i14 = bVar.f37372a;
        b.a aVar2 = bVar.f37377f;
        if (aVar2 == aVar) {
            setPadding(i14, i13, i12, i11);
            setItemSpacingPx(i10);
        } else if (aVar2 == b.a.DP) {
            setPadding(C0(i14), C0(i13), C0(i12), C0(i11));
            setItemSpacingPx(C0(i10));
        } else if (aVar2 == b.a.RESOURCE) {
            setPadding(E0(i14), E0(i13), E0(i12), E0(i11));
            setItemSpacingPx(E0(i10));
        }
    }

    public void setPaddingDp(int i10) {
        if (i10 == -1) {
            i10 = getDefaultSpacingBetweenItemsDp();
        }
        int iC0 = C0(i10);
        setPadding(iC0, iC0, iC0, iC0);
        setItemSpacingPx(iC0);
    }

    public void setPaddingRes(int i10) {
        int iE0 = E0(i10);
        setPadding(iE0, iE0, iE0, iE0);
        setItemSpacingPx(iE0);
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
