package p001if;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.apple.android.music.R;
import com.google.android.material.chip.Chip;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p365rf.C6253a;
import p365rf.C6254b;
import p365rf.g;
import p365rf.i;
import p365rf.x;
import p468x2.E;
import p468x2.Q;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f59844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C6254b<Chip> f59845h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f59847k;

    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements e {
        public b() {
        }
    }

    /* JADX INFO: renamed from: if.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0707c extends ViewGroup.MarginLayoutParams {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ViewGroup.OnHierarchyChangeListener f59850a;

        public f() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            c cVar = c.this;
            if (view == cVar && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    view2.setId(View.generateViewId());
                }
                Chip chip = (Chip) view2;
                C6254b<Chip> c6254b = cVar.f59845h;
                c6254b.f74958a.put(Integer.valueOf(chip.getId()), chip);
                if (chip.isChecked()) {
                    c6254b.a(chip);
                }
                chip.setInternalOnCheckedChangeListener(new C6253a(c6254b));
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f59850a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            c cVar = c.this;
            if (view == cVar && (view2 instanceof Chip)) {
                Chip chip = (Chip) view2;
                C6254b<Chip> c6254b = cVar.f59845h;
                c6254b.getClass();
                chip.setInternalOnCheckedChangeListener(null);
                c6254b.f74958a.remove(Integer.valueOf(chip.getId()));
                c6254b.f74959b.remove(Integer.valueOf(chip.getId()));
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f59850a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public c(Context context) {
        this(context, null);
    }

    private int getVisibleChipCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof Chip) && getChildAt(i11).getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    @Override // p365rf.g
    public final boolean a() {
        return this.f75043c;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0707c);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0707c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0707c(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.f59845h.c();
    }

    public List<Integer> getCheckedChipIds() {
        return this.f59845h.b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f59842e;
    }

    public int getChipSpacingVertical() {
        return this.f59843f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f59846j;
        if (i10 != -1) {
            C6254b<Chip> c6254b = this.f59845h;
            i<T> iVar = (i) c6254b.f74958a.get(Integer.valueOf(i10));
            if (iVar != 0 && c6254b.a(iVar)) {
                c6254b.d();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(j.d.a(getRowCount(), this.f75043c ? getVisibleChipCount() : -1, this.f59845h.f74961d ? 1 : 2).f84818a);
    }

    public void setChipSpacing(int i10) {
        setChipSpacingHorizontal(i10);
        setChipSpacingVertical(i10);
    }

    public void setChipSpacingHorizontal(int i10) {
        if (this.f59842e != i10) {
            this.f59842e = i10;
            setItemSpacing(i10);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i10) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i10));
    }

    public void setChipSpacingResource(int i10) {
        setChipSpacing(getResources().getDimensionPixelOffset(i10));
    }

    public void setChipSpacingVertical(int i10) {
        if (this.f59843f != i10) {
            this.f59843f = i10;
            setLineSpacing(i10);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i10) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i10));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i10) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(d dVar) {
        if (dVar == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new b());
        }
    }

    public void setOnCheckedStateChangeListener(e eVar) {
        this.f59844g = eVar;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f59847k.f59850a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z10) {
        this.f59845h.f74962e = z10;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // p365rf.g
    public void setSingleLine(boolean z10) {
        super.setSingleLine(z10);
    }

    public void setSingleSelection(boolean z10) {
        C6254b<Chip> c6254b = this.f59845h;
        if (c6254b.f74961d != z10) {
            c6254b.f74961d = z10;
            boolean zIsEmpty = c6254b.f74959b.isEmpty();
            Iterator it = c6254b.f74958a.values().iterator();
            while (it.hasNext()) {
                c6254b.e((i) it.next(), false);
            }
            if (zIsEmpty) {
                return;
            }
            c6254b.d();
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipGroupStyle);
    }

    public void setSingleLine(int i10) {
        setSingleLine(getResources().getBoolean(i10));
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ChipGroup), attributeSet, i10);
        C6254b<Chip> c6254b = new C6254b<>();
        this.f59845h = c6254b;
        f fVar = new f();
        this.f59847k = fVar;
        TypedArray typedArrayD = x.d(getContext(), attributeSet, We.a.f25042k, i10, R.style.Widget_MaterialComponents_ChipGroup, new int[0]);
        int dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(typedArrayD.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayD.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(typedArrayD.getBoolean(5, false));
        setSingleSelection(typedArrayD.getBoolean(6, false));
        setSelectionRequired(typedArrayD.getBoolean(4, false));
        this.f59846j = typedArrayD.getResourceId(0, -1);
        typedArrayD.recycle();
        c6254b.f74960c = new a();
        super.setOnHierarchyChangeListener(fVar);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setImportantForAccessibility(1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0707c(layoutParams);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
