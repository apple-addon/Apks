package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import p650g2.C18632d;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8840d extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public C8839c f30867a;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends ConstraintLayout.C8835b {

        /* JADX INFO: renamed from: A0 */
        public float f30868A0;

        /* JADX INFO: renamed from: B0 */
        public float f30869B0;

        /* JADX INFO: renamed from: C0 */
        public float f30870C0;

        /* JADX INFO: renamed from: D0 */
        public float f30871D0;

        /* JADX INFO: renamed from: r0 */
        public float f30872r0;

        /* JADX INFO: renamed from: s0 */
        public boolean f30873s0;

        /* JADX INFO: renamed from: t0 */
        public float f30874t0;

        /* JADX INFO: renamed from: u0 */
        public float f30875u0;

        /* JADX INFO: renamed from: v0 */
        public float f30876v0;

        /* JADX INFO: renamed from: w0 */
        public float f30877w0;

        /* JADX INFO: renamed from: x0 */
        public float f30878x0;

        /* JADX INFO: renamed from: y0 */
        public float f30879y0;

        /* JADX INFO: renamed from: z0 */
        public float f30880z0;

        public a() {
            super(-2);
            this.f30872r0 = 1.0f;
            this.f30873s0 = false;
            this.f30874t0 = 0.0f;
            this.f30875u0 = 0.0f;
            this.f30876v0 = 0.0f;
            this.f30877w0 = 0.0f;
            this.f30878x0 = 1.0f;
            this.f30879y0 = 1.0f;
            this.f30880z0 = 0.0f;
            this.f30868A0 = 0.0f;
            this.f30869B0 = 0.0f;
            this.f30870C0 = 0.0f;
            this.f30871D0 = 0.0f;
        }
    }

    public C8840d(Context context) {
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
        aVar.f30872r0 = 1.0f;
        aVar.f30873s0 = false;
        aVar.f30874t0 = 0.0f;
        aVar.f30875u0 = 0.0f;
        aVar.f30876v0 = 0.0f;
        aVar.f30877w0 = 0.0f;
        aVar.f30878x0 = 1.0f;
        aVar.f30879y0 = 1.0f;
        aVar.f30880z0 = 0.0f;
        aVar.f30868A0 = 0.0f;
        aVar.f30869B0 = 0.0f;
        aVar.f30870C0 = 0.0f;
        aVar.f30871D0 = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60063e);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 15) {
                aVar.f30872r0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30872r0);
            } else if (index == 28) {
                aVar.f30874t0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30874t0);
                aVar.f30873s0 = true;
            } else if (index == 23) {
                aVar.f30876v0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30876v0);
            } else if (index == 24) {
                aVar.f30877w0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30877w0);
            } else if (index == 22) {
                aVar.f30875u0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30875u0);
            } else if (index == 20) {
                aVar.f30878x0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30878x0);
            } else if (index == 21) {
                aVar.f30879y0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30879y0);
            } else if (index == 16) {
                aVar.f30880z0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30880z0);
            } else if (index == 17) {
                aVar.f30868A0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30868A0);
            } else if (index == 18) {
                aVar.f30869B0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30869B0);
            } else if (index == 19) {
                aVar.f30870C0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30870C0);
            } else if (index == 27) {
                aVar.f30871D0 = typedArrayObtainStyledAttributes.getFloat(index, aVar.f30871D0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public C8839c getConstraintSet() {
        if (this.f30867a == null) {
            this.f30867a = new C8839c();
        }
        C8839c c8839c = this.f30867a;
        c8839c.getClass();
        int childCount = getChildCount();
        HashMap<Integer, C8839c.a> map = c8839c.f30743f;
        map.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            a aVar = (a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (c8839c.f30742e && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new C8839c.a());
            }
            C8839c.a aVar2 = map.get(Integer.valueOf(id2));
            if (aVar2 != null) {
                if (childAt instanceof AbstractC8838b) {
                    AbstractC8838b abstractC8838b = (AbstractC8838b) childAt;
                    aVar2.m11579d(id2, aVar);
                    if (abstractC8838b instanceof Barrier) {
                        C8839c.b bVar = aVar2.f30748e;
                        bVar.f30808i0 = 1;
                        Barrier barrier = (Barrier) abstractC8838b;
                        bVar.f30804g0 = barrier.getType();
                        bVar.f30810j0 = barrier.getReferencedIds();
                        bVar.f30806h0 = barrier.getMargin();
                    }
                }
                aVar2.m11579d(id2, aVar);
            }
        }
        return this.f30867a;
    }

    public C8840d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public C8840d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C8835b(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
