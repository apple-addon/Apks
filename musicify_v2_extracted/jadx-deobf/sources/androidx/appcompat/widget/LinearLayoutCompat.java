package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import p133G3.C1491f;
import p701j.C19253a;
import p821q.C21695X;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* JADX INFO: renamed from: H */
    public int f30036H;

    /* JADX INFO: renamed from: L */
    public int f30037L;

    /* JADX INFO: renamed from: a */
    public boolean f30038a;

    /* JADX INFO: renamed from: b */
    public int f30039b;

    /* JADX INFO: renamed from: c */
    public int f30040c;

    /* JADX INFO: renamed from: d */
    public int f30041d;

    /* JADX INFO: renamed from: e */
    public int f30042e;

    /* JADX INFO: renamed from: f */
    public int f30043f;

    /* JADX INFO: renamed from: g */
    public float f30044g;

    /* JADX INFO: renamed from: h */
    public boolean f30045h;

    /* JADX INFO: renamed from: j */
    public int[] f30046j;

    /* JADX INFO: renamed from: k */
    public int[] f30047k;

    /* JADX INFO: renamed from: l */
    public Drawable f30048l;

    /* JADX INFO: renamed from: x */
    public int f30049x;

    /* JADX INFO: renamed from: y */
    public int f30050y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.LinearLayoutCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8627a extends LinearLayout.LayoutParams {
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8627a;
    }

    /* JADX INFO: renamed from: f */
    public final void m11297f(Canvas canvas, int i10) {
        this.f30048l.setBounds(getPaddingLeft() + this.f30037L, i10, (getWidth() - getPaddingRight()) - this.f30037L, this.f30050y + i10);
        this.f30048l.draw(canvas);
    }

    /* JADX INFO: renamed from: g */
    public final void m11298g(Canvas canvas, int i10) {
        this.f30048l.setBounds(i10, getPaddingTop() + this.f30037L, this.f30049x + i10, (getHeight() - getPaddingBottom()) - this.f30037L);
        this.f30048l.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.f30039b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.f30039b;
        if (childCount <= i11) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i11);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f30039b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int iM2560a = this.f30040c;
        if (this.f30041d == 1 && (i10 = this.f30042e & 112) != 48) {
            if (i10 == 16) {
                iM2560a = C1491f.m2560a(((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom(), this.f30043f, 2, iM2560a);
            } else if (i10 == 80) {
                iM2560a = ((getBottom() - getTop()) - getPaddingBottom()) - this.f30043f;
            }
        }
        return iM2560a + ((LinearLayout.LayoutParams) ((C8627a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f30039b;
    }

    public Drawable getDividerDrawable() {
        return this.f30048l;
    }

    public int getDividerPadding() {
        return this.f30037L;
    }

    public int getDividerWidth() {
        return this.f30049x;
    }

    public int getGravity() {
        return this.f30042e;
    }

    public int getOrientation() {
        return this.f30041d;
    }

    public int getShowDividers() {
        return this.f30036H;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f30044g;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C8627a generateDefaultLayoutParams() {
        int i10 = this.f30041d;
        if (i10 == 0) {
            return new C8627a(-2, -2);
        }
        if (i10 == 1) {
            return new C8627a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C8627a generateLayoutParams(AttributeSet attributeSet) {
        return new C8627a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C8627a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C8627a) {
            return new C8627a((C8627a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C8627a((ViewGroup.MarginLayoutParams) layoutParams) : new C8627a(layoutParams);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m11299k(int i10) {
        if (i10 == 0) {
            return (this.f30036H & 1) != 0;
        }
        if (i10 == getChildCount()) {
            return (this.f30036H & 4) != 0;
        }
        if ((this.f30036H & 2) != 0) {
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                if (getChildAt(i11).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i10;
        int bottom;
        if (this.f30048l == null) {
            return;
        }
        int i11 = 0;
        if (this.f30041d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i11 < virtualChildCount) {
                View childAt = getChildAt(i11);
                if (childAt != null && childAt.getVisibility() != 8 && m11299k(i11)) {
                    m11297f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C8627a) childAt.getLayoutParams())).topMargin) - this.f30050y);
                }
                i11++;
            }
            if (m11299k(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.f30050y;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C8627a) childAt2.getLayoutParams())).bottomMargin;
                }
                m11297f(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z10 = getLayoutDirection() == 1;
        while (i11 < virtualChildCount2) {
            View childAt3 = getChildAt(i11);
            if (childAt3 != null && childAt3.getVisibility() != 8 && m11299k(i11)) {
                C8627a c8627a = (C8627a) childAt3.getLayoutParams();
                m11298g(canvas, z10 ? childAt3.getRight() + ((LinearLayout.LayoutParams) c8627a).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) c8627a).leftMargin) - this.f30049x);
            }
            i11++;
        }
        if (m11299k(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C8627a c8627a2 = (C8627a) childAt4.getLayoutParams();
                if (z10) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) c8627a2).leftMargin;
                    i10 = this.f30049x;
                    right = left - i10;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) c8627a2).rightMargin;
                }
            } else if (z10) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i10 = this.f30049x;
                right = left - i10;
            }
            m11298g(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v11 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r22v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 'this'  ??, new type: androidx.appcompat.widget.LinearLayoutCompat
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v16 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v17 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r22v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 'this'  ??, new type: androidx.appcompat.widget.LinearLayoutCompat
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:228:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:231:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:233:0x0502  */
    /* JADX WARN: Code duplicated, block: B:235:0x0506  */
    /* JADX WARN: Code duplicated, block: B:237:0x0527  */
    /* JADX WARN: Code duplicated, block: B:243:0x0537  */
    /* JADX WARN: Code duplicated, block: B:246:0x053e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:248:0x0541  */
    /* JADX WARN: Code duplicated, block: B:250:0x0548 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x054b  */
    /* JADX WARN: Code duplicated, block: B:366:0x079d  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int iMax;
        int i15;
        int baseline;
        int i16;
        int i17;
        int[] iArr;
        int i18;
        int i19;
        boolean z10;
        boolean z11;
        C8627a c8627a;
        View view;
        int i20;
        int[] iArr2;
        int i21;
        int i22;
        boolean z12;
        int i23;
        int measuredHeight;
        boolean z13;
        boolean z14;
        int iMax2;
        int i24;
        int baseline2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        boolean z15;
        int i30;
        int i31;
        int i32;
        View view2;
        boolean z16;
        LinearLayoutCompat linearLayoutCompat = this;
        int i33 = linearLayoutCompat.f30041d;
        int i34 = -2;
        int i35 = C16311C.BUFFER_FLAG_ENCRYPTED;
        int i36 = 8;
        int iMax3 = 0;
        if (i33 == 1) {
            linearLayoutCompat.f30043f = 0;
            int virtualChildCount = linearLayoutCompat.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int i37 = linearLayoutCompat.f30039b;
            boolean z17 = linearLayoutCompat.f30045h;
            int i38 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z18 = false;
            int i39 = 0;
            boolean z19 = false;
            boolean z20 = true;
            float f10 = 0.0f;
            int iMax6 = 0;
            while (i38 < virtualChildCount) {
                int i40 = mode;
                View childAt = linearLayoutCompat.getChildAt(i38);
                if (childAt == null) {
                    linearLayoutCompat.f30043f = linearLayoutCompat.f30043f;
                } else {
                    if (childAt.getVisibility() != i36) {
                        if (linearLayoutCompat.m11299k(i38)) {
                            linearLayoutCompat.f30043f += linearLayoutCompat.f30050y;
                        }
                        C8627a c8627a2 = (C8627a) childAt.getLayoutParams();
                        float f11 = ((LinearLayout.LayoutParams) c8627a2).weight;
                        f10 += f11;
                        if (mode2 == i35 && ((LinearLayout.LayoutParams) c8627a2).height == 0 && f11 > 0.0f) {
                            int i41 = linearLayoutCompat.f30043f;
                            linearLayoutCompat.f30043f = Math.max(i41, ((LinearLayout.LayoutParams) c8627a2).topMargin + i41 + ((LinearLayout.LayoutParams) c8627a2).bottomMargin);
                            view2 = childAt;
                            i29 = mode2;
                            i30 = i37;
                            z15 = z17;
                            i31 = i38;
                            z18 = true;
                            i32 = i40;
                        } else {
                            if (((LinearLayout.LayoutParams) c8627a2).height != 0 || f11 <= 0.0f) {
                                i28 = Integer.MIN_VALUE;
                            } else {
                                ((LinearLayout.LayoutParams) c8627a2).height = i34;
                                i28 = 0;
                            }
                            i29 = mode2;
                            z15 = z17;
                            i30 = i37;
                            i31 = i38;
                            i32 = i40;
                            linearLayoutCompat.measureChildWithMargins(childAt, i10, 0, i11, f10 == 0.0f ? linearLayoutCompat.f30043f : 0);
                            if (i28 != Integer.MIN_VALUE) {
                                ((LinearLayout.LayoutParams) c8627a2).height = i28;
                            }
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            int i42 = linearLayoutCompat.f30043f;
                            view2 = childAt;
                            linearLayoutCompat.f30043f = Math.max(i42, i42 + measuredHeight2 + ((LinearLayout.LayoutParams) c8627a2).topMargin + ((LinearLayout.LayoutParams) c8627a2).bottomMargin);
                            if (z15) {
                                iMax6 = Math.max(measuredHeight2, iMax6);
                            }
                        }
                        if (i30 >= 0 && i30 == i31 + 1) {
                            linearLayoutCompat.f30040c = linearLayoutCompat.f30043f;
                        }
                        if (i31 < i30 && ((LinearLayout.LayoutParams) c8627a2).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        if (i32 == 1073741824 || ((LinearLayout.LayoutParams) c8627a2).width != -1) {
                            z16 = false;
                        } else {
                            z16 = true;
                            z19 = true;
                        }
                        int i43 = ((LinearLayout.LayoutParams) c8627a2).leftMargin + ((LinearLayout.LayoutParams) c8627a2).rightMargin;
                        int measuredWidth = view2.getMeasuredWidth() + i43;
                        int iMax7 = Math.max(iMax3, measuredWidth);
                        int measuredState = view2.getMeasuredState();
                        boolean z21 = z16;
                        int iCombineMeasuredStates = View.combineMeasuredStates(i39, measuredState);
                        if (z20) {
                            i39 = iCombineMeasuredStates;
                            boolean z22 = ((LinearLayout.LayoutParams) c8627a2).width == -1;
                            if (((LinearLayout.LayoutParams) c8627a2).weight > 0.0f) {
                                if (!z21) {
                                    i43 = measuredWidth;
                                }
                                iMax5 = Math.max(iMax5, i43);
                            } else {
                                if (!z21) {
                                    i43 = measuredWidth;
                                }
                                iMax4 = Math.max(iMax4, i43);
                            }
                            z20 = z22;
                            iMax3 = iMax7;
                        } else {
                            i39 = iCombineMeasuredStates;
                        }
                        if (((LinearLayout.LayoutParams) c8627a2).weight > 0.0f) {
                            if (!z21) {
                                i43 = measuredWidth;
                            }
                            iMax5 = Math.max(iMax5, i43);
                        } else {
                            if (!z21) {
                                i43 = measuredWidth;
                            }
                            iMax4 = Math.max(iMax4, i43);
                        }
                        z20 = z22;
                        iMax3 = iMax7;
                    }
                    i38 = i31 + 1;
                    i37 = i30;
                    mode = i32;
                    z17 = z15;
                    mode2 = i29;
                    i34 = -2;
                    i35 = C16311C.BUFFER_FLAG_ENCRYPTED;
                    i36 = 8;
                }
                i29 = mode2;
                i30 = i37;
                z15 = z17;
                i31 = i38;
                i32 = i40;
                i38 = i31 + 1;
                i37 = i30;
                mode = i32;
                z17 = z15;
                mode2 = i29;
                i34 = -2;
                i35 = C16311C.BUFFER_FLAG_ENCRYPTED;
                i36 = 8;
            }
            int i44 = mode;
            int i45 = mode2;
            boolean z23 = z17;
            int i46 = i39;
            int i47 = i11;
            if (linearLayoutCompat.f30043f > 0 && linearLayoutCompat.m11299k(virtualChildCount)) {
                linearLayoutCompat.f30043f += linearLayoutCompat.f30050y;
            }
            if (z23 && (i45 == Integer.MIN_VALUE || i45 == 0)) {
                linearLayoutCompat.f30043f = 0;
                for (int i48 = 0; i48 < virtualChildCount; i48++) {
                    View childAt2 = linearLayoutCompat.getChildAt(i48);
                    if (childAt2 == null) {
                        linearLayoutCompat.f30043f = linearLayoutCompat.f30043f;
                    } else if (childAt2.getVisibility() != 8) {
                        C8627a c8627a3 = (C8627a) childAt2.getLayoutParams();
                        int i49 = linearLayoutCompat.f30043f;
                        linearLayoutCompat.f30043f = Math.max(i49, i49 + iMax6 + ((LinearLayout.LayoutParams) c8627a3).topMargin + ((LinearLayout.LayoutParams) c8627a3).bottomMargin);
                    }
                }
            }
            int paddingBottom = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.f30043f;
            linearLayoutCompat.f30043f = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, linearLayoutCompat.getSuggestedMinimumHeight()), i47, 0);
            int i50 = (iResolveSizeAndState & 16777215) - linearLayoutCompat.f30043f;
            if (z18 || (i50 != 0 && f10 > 0.0f)) {
                float f12 = linearLayoutCompat.f30044g;
                if (f12 > 0.0f) {
                    f10 = f12;
                }
                linearLayoutCompat.f30043f = 0;
                int iCombineMeasuredStates2 = i46;
                int i51 = 0;
                while (i51 < virtualChildCount) {
                    View childAt3 = linearLayoutCompat.getChildAt(i51);
                    if (childAt3.getVisibility() == 8) {
                        i51 = i51;
                    } else {
                        C8627a c8627a4 = (C8627a) childAt3.getLayoutParams();
                        float f13 = ((LinearLayout.LayoutParams) c8627a4).weight;
                        if (f13 > 0.0f) {
                            int i52 = (int) ((i50 * f13) / f10);
                            f10 -= f13;
                            i50 -= i52;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + ((LinearLayout.LayoutParams) c8627a4).leftMargin + ((LinearLayout.LayoutParams) c8627a4).rightMargin, ((LinearLayout.LayoutParams) c8627a4).width);
                            if (((LinearLayout.LayoutParams) c8627a4).height == 0) {
                                i27 = C16311C.BUFFER_FLAG_ENCRYPTED;
                                if (i45 == 1073741824) {
                                    if (i52 <= 0) {
                                        i52 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i52, C16311C.BUFFER_FLAG_ENCRYPTED));
                                }
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                            } else {
                                i27 = C16311C.BUFFER_FLAG_ENCRYPTED;
                            }
                            int measuredHeight3 = childAt3.getMeasuredHeight() + i52;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i27));
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                        }
                        int i53 = ((LinearLayout.LayoutParams) c8627a4).leftMargin + ((LinearLayout.LayoutParams) c8627a4).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i53;
                        iMax3 = Math.max(iMax3, measuredWidth2);
                        if (i44 != 1073741824) {
                            i26 = -1;
                            if (((LinearLayout.LayoutParams) c8627a4).width == -1) {
                                measuredWidth2 = i53;
                            }
                        } else {
                            i26 = -1;
                        }
                        iMax4 = Math.max(iMax4, measuredWidth2);
                        boolean z24 = z20 && ((LinearLayout.LayoutParams) c8627a4).width == i26;
                        int i54 = linearLayoutCompat.f30043f;
                        linearLayoutCompat.f30043f = Math.max(i54, childAt3.getMeasuredHeight() + i54 + ((LinearLayout.LayoutParams) c8627a4).topMargin + ((LinearLayout.LayoutParams) c8627a4).bottomMargin);
                        z20 = z24;
                    }
                    i51++;
                }
                linearLayoutCompat.f30043f = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.f30043f;
                i46 = iCombineMeasuredStates2;
            } else {
                iMax4 = Math.max(iMax4, iMax5);
                if (z23 && i45 != 1073741824) {
                    for (int i55 = 0; i55 < virtualChildCount; i55++) {
                        View childAt4 = linearLayoutCompat.getChildAt(i55);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C8627a) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(iMax6, C16311C.BUFFER_FLAG_ENCRYPTED));
                        }
                    }
                }
            }
            if (z20 || i44 == 1073741824) {
                iMax4 = iMax3;
            }
            linearLayoutCompat.setMeasuredDimension(View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + iMax4, linearLayoutCompat.getSuggestedMinimumWidth()), i10, i46), iResolveSizeAndState);
            if (z19) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredWidth(), C16311C.BUFFER_FLAG_ENCRYPTED);
                int i56 = 0;
                while (i56 < virtualChildCount) {
                    View childAt5 = linearLayoutCompat.getChildAt(i56);
                    if (childAt5.getVisibility() != 8) {
                        C8627a c8627a5 = (C8627a) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) c8627a5).width == -1) {
                            int i57 = ((LinearLayout.LayoutParams) c8627a5).height;
                            ((LinearLayout.LayoutParams) c8627a5).height = childAt5.getMeasuredHeight();
                            linearLayoutCompat.measureChildWithMargins(childAt5, iMakeMeasureSpec, 0, i47, 0);
                            ((LinearLayout.LayoutParams) c8627a5).height = i57;
                        }
                    }
                    i56++;
                    i47 = i11;
                }
                return;
            }
            return;
        }
        int i58 = i10;
        linearLayoutCompat.f30043f = 0;
        int virtualChildCount2 = linearLayoutCompat.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i58);
        int mode4 = View.MeasureSpec.getMode(i11);
        if (linearLayoutCompat.f30046j == null || linearLayoutCompat.f30047k == null) {
            linearLayoutCompat.f30046j = new int[4];
            linearLayoutCompat.f30047k = new int[4];
        }
        int[] iArr3 = linearLayoutCompat.f30046j;
        int[] iArr4 = linearLayoutCompat.f30047k;
        iArr3[3] = -1;
        char c10 = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z25 = linearLayoutCompat.f30038a;
        boolean z26 = linearLayoutCompat.f30045h;
        boolean z27 = mode3 == 1073741824;
        float f14 = 0.0f;
        boolean z28 = true;
        int i59 = 0;
        int i60 = 0;
        int i61 = 0;
        int iMax8 = 0;
        int iMax9 = 0;
        int iCombineMeasuredStates3 = 0;
        boolean z29 = false;
        boolean z30 = false;
        while (i59 < virtualChildCount2) {
            char c11 = c10;
            View childAt6 = linearLayoutCompat.getChildAt(i59);
            if (childAt6 == null) {
                linearLayoutCompat.f30043f = linearLayoutCompat.f30043f;
                i19 = i59;
                i24 = i61;
                iArr2 = iArr3;
                iArr = iArr4;
                z10 = z25;
                z11 = z26;
            } else {
                int i62 = i60;
                if (childAt6.getVisibility() == 8) {
                    i58 = i10;
                    i19 = i59;
                    i24 = i61;
                    iArr = iArr4;
                    z10 = z25;
                    z11 = z26;
                    i60 = i62;
                    iArr2 = iArr3;
                } else {
                    if (linearLayoutCompat.m11299k(i59)) {
                        linearLayoutCompat.f30043f += linearLayoutCompat.f30049x;
                    }
                    C8627a c8627a6 = (C8627a) childAt6.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) c8627a6).weight;
                    f14 += f15;
                    int i63 = i59;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) c8627a6).width == 0 && f15 > 0.0f) {
                        if (z27) {
                            linearLayoutCompat.f30043f = ((LinearLayout.LayoutParams) c8627a6).leftMargin + ((LinearLayout.LayoutParams) c8627a6).rightMargin + linearLayoutCompat.f30043f;
                        } else {
                            int i64 = linearLayoutCompat.f30043f;
                            linearLayoutCompat.f30043f = Math.max(i64, ((LinearLayout.LayoutParams) c8627a6).leftMargin + i64 + ((LinearLayout.LayoutParams) c8627a6).rightMargin);
                        }
                        if (z25) {
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                            view = childAt6;
                            z10 = z25;
                            z11 = z26;
                            i20 = i62;
                            i19 = i63;
                            c8627a = c8627a6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i58 = i10;
                            i21 = i61;
                            i18 = iMax8;
                        } else {
                            view = childAt6;
                            z10 = z25;
                            z11 = z26;
                            z30 = true;
                            i20 = i62;
                            i19 = i63;
                            i22 = C16311C.BUFFER_FLAG_ENCRYPTED;
                            c8627a = c8627a6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i58 = i10;
                            i21 = i61;
                            i18 = iMax8;
                        }
                        if (mode4 == i22 && ((LinearLayout.LayoutParams) c8627a).height == -1) {
                            z12 = true;
                            z29 = true;
                        } else {
                            z12 = false;
                        }
                        i23 = ((LinearLayout.LayoutParams) c8627a).topMargin + ((LinearLayout.LayoutParams) c8627a).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i23;
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                        if (z10) {
                            baseline2 = view.getBaseline();
                            z13 = z12;
                            if (baseline2 != -1) {
                                i25 = ((LinearLayout.LayoutParams) c8627a).gravity;
                                if (i25 < 0) {
                                    i25 = linearLayoutCompat.f30042e;
                                }
                                int i65 = (((i25 & 112) >> 4) & (-2)) >> 1;
                                iArr2[i65] = Math.max(iArr2[i65], baseline2);
                                iArr[i65] = Math.max(iArr[i65], measuredHeight - baseline2);
                            }
                        } else {
                            z13 = z12;
                        }
                        int iMax10 = Math.max(i20, measuredHeight);
                        if (z28 || ((LinearLayout.LayoutParams) c8627a).height != -1) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        if (((LinearLayout.LayoutParams) c8627a).weight > 0.0f) {
                            if (!z13) {
                                i23 = measuredHeight;
                            }
                            iMax8 = Math.max(i18, i23);
                            iMax2 = i21;
                        } else {
                            if (!z13) {
                                i23 = measuredHeight;
                            }
                            iMax2 = Math.max(i21, i23);
                            iMax8 = i18;
                        }
                        int i66 = iMax2;
                        i60 = iMax10;
                        i24 = i66;
                        z28 = z14;
                    } else {
                        if (((LinearLayout.LayoutParams) c8627a6).width != 0 || f15 <= 0.0f) {
                            i17 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) c8627a6).width = -2;
                            i17 = 0;
                        }
                        iArr = iArr4;
                        i18 = iMax8;
                        i19 = i63;
                        z10 = z25;
                        z11 = z26;
                        int i67 = i17;
                        c8627a = c8627a6;
                        view = childAt6;
                        i20 = i62;
                        i58 = i10;
                        iArr2 = iArr3;
                        i21 = i61;
                        linearLayoutCompat.measureChildWithMargins(view, i58, f14 == 0.0f ? linearLayoutCompat.f30043f : 0, i11, 0);
                        if (i67 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c8627a).width = i67;
                        }
                        int measuredWidth3 = view.getMeasuredWidth();
                        if (z27) {
                            linearLayoutCompat.f30043f = ((LinearLayout.LayoutParams) c8627a).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) c8627a).rightMargin + linearLayoutCompat.f30043f;
                        } else {
                            int i68 = linearLayoutCompat.f30043f;
                            linearLayoutCompat.f30043f = Math.max(i68, i68 + measuredWidth3 + ((LinearLayout.LayoutParams) c8627a).leftMargin + ((LinearLayout.LayoutParams) c8627a).rightMargin);
                        }
                        if (z11) {
                            iMax9 = Math.max(measuredWidth3, iMax9);
                        }
                    }
                    i22 = C16311C.BUFFER_FLAG_ENCRYPTED;
                    if (mode4 == i22) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    i23 = ((LinearLayout.LayoutParams) c8627a).topMargin + ((LinearLayout.LayoutParams) c8627a).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i23;
                    iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                    if (z10) {
                        baseline2 = view.getBaseline();
                        z13 = z12;
                        if (baseline2 != -1) {
                            i25 = ((LinearLayout.LayoutParams) c8627a).gravity;
                            if (i25 < 0) {
                                i25 = linearLayoutCompat.f30042e;
                            }
                            int i69 = (((i25 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i69] = Math.max(iArr2[i69], baseline2);
                            iArr[i69] = Math.max(iArr[i69], measuredHeight - baseline2);
                        }
                    } else {
                        z13 = z12;
                    }
                    int iMax11 = Math.max(i20, measuredHeight);
                    if (z28) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (((LinearLayout.LayoutParams) c8627a).weight > 0.0f) {
                        if (!z13) {
                            i23 = measuredHeight;
                        }
                        iMax8 = Math.max(i18, i23);
                        iMax2 = i21;
                    } else {
                        if (!z13) {
                            i23 = measuredHeight;
                        }
                        iMax2 = Math.max(i21, i23);
                        iMax8 = i18;
                    }
                    int i610 = iMax2;
                    i60 = iMax11;
                    i24 = i610;
                    z28 = z14;
                }
            }
            i61 = i24;
            i59 = i19 + 1;
            c10 = c11;
            iArr3 = iArr2;
            iArr4 = iArr;
            z25 = z10;
            z26 = z11;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c12 = c10;
        boolean z31 = z25;
        boolean z32 = z26;
        int i70 = i60;
        int i71 = i61;
        int i72 = iMax8;
        if (linearLayoutCompat.f30043f > 0 && linearLayoutCompat.m11299k(virtualChildCount2)) {
            linearLayoutCompat.f30043f += linearLayoutCompat.f30049x;
        }
        int i73 = iArr5[1];
        int iMax12 = (i73 == -1 && iArr5[0] == -1 && iArr5[c12] == -1 && iArr5[3] == -1) ? i70 : Math.max(i70, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c12]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i73, iArr5[c12]))));
        if (z32 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            linearLayoutCompat.f30043f = 0;
            for (int i74 = 0; i74 < virtualChildCount2; i74++) {
                View childAt7 = linearLayoutCompat.getChildAt(i74);
                if (childAt7 == null) {
                    linearLayoutCompat.f30043f = linearLayoutCompat.f30043f;
                } else if (childAt7.getVisibility() != 8) {
                    C8627a c8627a7 = (C8627a) childAt7.getLayoutParams();
                    if (z27) {
                        linearLayoutCompat.f30043f = ((LinearLayout.LayoutParams) c8627a7).leftMargin + iMax9 + ((LinearLayout.LayoutParams) c8627a7).rightMargin + linearLayoutCompat.f30043f;
                    } else {
                        int i75 = linearLayoutCompat.f30043f;
                        linearLayoutCompat.f30043f = Math.max(i75, i75 + iMax9 + ((LinearLayout.LayoutParams) c8627a7).leftMargin + ((LinearLayout.LayoutParams) c8627a7).rightMargin);
                    }
                }
            }
        }
        int paddingRight = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.f30043f;
        linearLayoutCompat.f30043f = paddingRight;
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, linearLayoutCompat.getSuggestedMinimumWidth()), i58, 0);
        int i76 = (iResolveSizeAndState2 & 16777215) - linearLayoutCompat.f30043f;
        if (z30 || (i76 != 0 && f14 > 0.0f)) {
            float f16 = linearLayoutCompat.f30044g;
            if (f16 > 0.0f) {
                f14 = f16;
            }
            iArr5[3] = -1;
            iArr5[c12] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c12] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            linearLayoutCompat.f30043f = 0;
            iMax12 = -1;
            int i77 = 0;
            while (i77 < virtualChildCount2) {
                View childAt8 = linearLayoutCompat.getChildAt(i77);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    iResolveSizeAndState2 = iResolveSizeAndState2;
                } else {
                    C8627a c8627a8 = (C8627a) childAt8.getLayoutParams();
                    float f17 = ((LinearLayout.LayoutParams) c8627a8).weight;
                    if (f17 > 0.0f) {
                        int i78 = (int) ((i76 * f17) / f14);
                        f14 -= f17;
                        i76 -= i78;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + ((LinearLayout.LayoutParams) c8627a8).topMargin + ((LinearLayout.LayoutParams) c8627a8).bottomMargin, ((LinearLayout.LayoutParams) c8627a8).height);
                        if (((LinearLayout.LayoutParams) c8627a8).width == 0) {
                            i16 = C16311C.BUFFER_FLAG_ENCRYPTED;
                            if (mode3 == 1073741824) {
                                if (i78 <= 0) {
                                    i78 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i78, C16311C.BUFFER_FLAG_ENCRYPTED), childMeasureSpec2);
                            }
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                        } else {
                            i16 = C16311C.BUFFER_FLAG_ENCRYPTED;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i78;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i16), childMeasureSpec2);
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                    }
                    if (z27) {
                        linearLayoutCompat.f30043f = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) c8627a8).leftMargin + ((LinearLayout.LayoutParams) c8627a8).rightMargin + linearLayoutCompat.f30043f;
                    } else {
                        int i79 = linearLayoutCompat.f30043f;
                        linearLayoutCompat.f30043f = Math.max(i79, childAt8.getMeasuredWidth() + i79 + ((LinearLayout.LayoutParams) c8627a8).leftMargin + ((LinearLayout.LayoutParams) c8627a8).rightMargin);
                    }
                    boolean z33 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) c8627a8).height == -1;
                    int i80 = ((LinearLayout.LayoutParams) c8627a8).topMargin + ((LinearLayout.LayoutParams) c8627a8).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i80;
                    iMax12 = Math.max(iMax12, measuredHeight4);
                    if (!z33) {
                        i80 = measuredHeight4;
                    }
                    int iMax13 = Math.max(i71, i80);
                    if (z28) {
                        i15 = -1;
                        boolean z34 = ((LinearLayout.LayoutParams) c8627a8).height == -1;
                        if (!z31 && (baseline = childAt8.getBaseline()) != i15) {
                            int i81 = ((LinearLayout.LayoutParams) c8627a8).gravity;
                            if (i81 < 0) {
                                i81 = linearLayoutCompat.f30042e;
                            }
                            int i82 = (((i81 & 112) >> 4) & (-2)) >> 1;
                            iArr5[i82] = Math.max(iArr5[i82], baseline);
                            iArr6[i82] = Math.max(iArr6[i82], measuredHeight4 - baseline);
                        }
                        z28 = z34;
                        i71 = iMax13;
                    } else {
                        i15 = -1;
                    }
                    if (!z31) {
                    }
                    z28 = z34;
                    i71 = iMax13;
                }
                i77++;
                iResolveSizeAndState2 = iResolveSizeAndState2;
            }
            i12 = iResolveSizeAndState2;
            i13 = -16777216;
            linearLayoutCompat.f30043f = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.f30043f;
            int i83 = iArr5[1];
            if (i83 == -1 && iArr5[0] == -1 && iArr5[c12] == -1 && iArr5[3] == -1) {
                i14 = 0;
            } else {
                i14 = 0;
                iMax12 = Math.max(iMax12, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c12]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i83, iArr5[c12]))));
            }
            iMax = i71;
        } else {
            iMax = Math.max(i71, i72);
            if (z32 && mode3 != 1073741824) {
                for (int i84 = 0; i84 < virtualChildCount2; i84++) {
                    View childAt9 = linearLayoutCompat.getChildAt(i84);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C8627a) childAt9.getLayoutParams())).weight > 0.0f) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(iMax9, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), C16311C.BUFFER_FLAG_ENCRYPTED));
                    }
                }
            }
            i12 = iResolveSizeAndState2;
            i13 = -16777216;
            i14 = 0;
        }
        if (!z28 && mode4 != 1073741824) {
            iMax12 = iMax;
        }
        linearLayoutCompat.setMeasuredDimension(i12 | (iCombineMeasuredStates3 & i13), View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + iMax12, linearLayoutCompat.getSuggestedMinimumHeight()), i11, iCombineMeasuredStates3 << 16));
        if (z29) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredHeight(), C16311C.BUFFER_FLAG_ENCRYPTED);
            int i85 = i14;
            while (i85 < virtualChildCount2) {
                View childAt10 = linearLayoutCompat.getChildAt(i85);
                if (childAt10.getVisibility() != 8) {
                    C8627a c8627a9 = (C8627a) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) c8627a9).height == -1) {
                        int i86 = ((LinearLayout.LayoutParams) c8627a9).width;
                        ((LinearLayout.LayoutParams) c8627a9).width = childAt10.getMeasuredWidth();
                        linearLayoutCompat.measureChildWithMargins(childAt10, i58, 0, iMakeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) c8627a9).width = i86;
                    }
                }
                i85++;
                linearLayoutCompat = this;
                i58 = i10;
            }
        }
    }

    public void setBaselineAligned(boolean z10) {
        this.f30038a = z10;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.f30039b = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f30048l) {
            return;
        }
        this.f30048l = drawable;
        if (drawable != null) {
            this.f30049x = drawable.getIntrinsicWidth();
            this.f30050y = drawable.getIntrinsicHeight();
        } else {
            this.f30049x = 0;
            this.f30050y = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.f30037L = i10;
    }

    public void setGravity(int i10) {
        if (this.f30042e != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f30042e = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.f30042e;
        if ((8388615 & i12) != i11) {
            this.f30042e = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.f30045h = z10;
    }

    public void setOrientation(int i10) {
        if (this.f30041d != i10) {
            this.f30041d = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.f30036H) {
            requestLayout();
        }
        this.f30036H = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & 112;
        int i12 = this.f30042e;
        if ((i12 & 112) != i11) {
            this.f30042e = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.f30044g = Math.max(0.0f, f10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30038a = true;
        this.f30039b = -1;
        this.f30040c = 0;
        this.f30042e = 8388659;
        int[] iArr = C19253a.f61526o;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(this, context, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        TypedArray typedArray = c21695xM28380f.f70481b;
        int i11 = typedArray.getInt(1, -1);
        if (i11 >= 0) {
            setOrientation(i11);
        }
        int i12 = typedArray.getInt(0, -1);
        if (i12 >= 0) {
            setGravity(i12);
        }
        boolean z10 = typedArray.getBoolean(2, true);
        if (!z10) {
            setBaselineAligned(z10);
        }
        this.f30044g = typedArray.getFloat(4, -1.0f);
        this.f30039b = typedArray.getInt(3, -1);
        this.f30045h = typedArray.getBoolean(7, false);
        setDividerDrawable(c21695xM28380f.m28382b(5));
        this.f30036H = typedArray.getInt(8, 0);
        this.f30037L = typedArray.getDimensionPixelSize(6, 0);
        c21695xM28380f.m28385g();
    }
}
