package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f30417a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends ConstraintLayout.b {

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public float f30418A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public float f30419B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        public float f30420C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        public float f30421D0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public float f30422r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public boolean f30423s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public float f30424t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public float f30425u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public float f30426v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public float f30427w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public float f30428x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public float f30429y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public float f30430z0;

        public a() {
            super(-2);
            this.f30422r0 = 1.0f;
            this.f30423s0 = false;
            this.f30424t0 = 0.0f;
            this.f30425u0 = 0.0f;
            this.f30426v0 = 0.0f;
            this.f30427w0 = 0.0f;
            this.f30428x0 = 1.0f;
            this.f30429y0 = 1.0f;
            this.f30430z0 = 0.0f;
            this.f30418A0 = 0.0f;
            this.f30419B0 = 0.0f;
            this.f30420C0 = 0.0f;
            this.f30421D0 = 0.0f;
        }
    }

    public d(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        a aVar = new a(context, attributeSet);
        aVar.f30422r0 = 1.0f;
        aVar.f30423s0 = false;
        aVar.f30424t0 = 0.0f;
        aVar.f30425u0 = 0.0f;
        aVar.f30426v0 = 0.0f;
        aVar.f30427w0 = 0.0f;
        aVar.f30428x0 = 1.0f;
        aVar.f30429y0 = 1.0f;
        aVar.f30430z0 = 0.0f;
        aVar.f30418A0 = 0.0f;
        aVar.f30419B0 = 0.0f;
        aVar.f30420C0 = 0.0f;
        aVar.f30421D0 = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58510e);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 15) {
                aVar.f30422r0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30422r0);
            } else if (index == 28) {
                aVar.f30424t0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30424t0);
                aVar.f30423s0 = true;
            } else if (index == 23) {
                aVar.f30426v0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30426v0);
            } else if (index == 24) {
                aVar.f30427w0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30427w0);
            } else if (index == 22) {
                aVar.f30425u0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30425u0);
            } else if (index == 20) {
                aVar.f30428x0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30428x0);
            } else if (index == 21) {
                aVar.f30429y0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30429y0);
            } else if (index == 16) {
                aVar.f30430z0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30430z0);
            } else if (index == 17) {
                aVar.f30418A0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30418A0);
            } else if (index == 18) {
                aVar.f30419B0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30419B0);
            } else if (index == 19) {
                aVar.f30420C0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30420C0);
            } else if (index == 27) {
                aVar.f30421D0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30421D0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public c getConstraintSet() {
        if (this.f30417a == null) {
            this.f30417a = new c();
        }
        c cVar = this.f30417a;
        cVar.getClass();
        int childCount = getChildCount();
        HashMap<Integer, c.a> map = cVar.f30298f;
        map.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            a aVar = (a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (cVar.f30297e && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new c.a());
            }
            c.a aVar2 = map.get(Integer.valueOf(id2));
            if (aVar2 != null) {
                if (childAt instanceof b) {
                    b bVar = (b) childAt;
                    aVar2.d(id2, aVar);
                    if (bVar instanceof Barrier) {
                        c.b bVar2 = aVar2.f30303e;
                        bVar2.f30362i0 = 1;
                        Barrier barrier = (Barrier) bVar;
                        bVar2.f30358g0 = barrier.getType();
                        bVar2.f30364j0 = barrier.getReferencedIds();
                        bVar2.f30360h0 = barrier.getMargin();
                    }
                }
                aVar2.d(id2, aVar);
            }
        }
        return this.f30417a;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
