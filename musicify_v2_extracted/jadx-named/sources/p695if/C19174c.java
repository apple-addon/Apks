package p695if;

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
import p186If.C2395a;
import p472We.C7477a;
import p855rf.C22961a;
import p855rf.C22962b;
import p855rf.C22967g;
import p855rf.C22984x;
import p855rf.InterfaceC22969i;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.C25281j;

/* JADX INFO: renamed from: if.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19174c extends C22967g {

    /* JADX INFO: renamed from: e */
    public int f61410e;

    /* JADX INFO: renamed from: f */
    public int f61411f;

    /* JADX INFO: renamed from: g */
    public e f61412g;

    /* JADX INFO: renamed from: h */
    public final C22962b<Chip> f61413h;

    /* JADX INFO: renamed from: j */
    public final int f61414j;

    /* JADX INFO: renamed from: k */
    public final f f61415k;

    /* JADX INFO: renamed from: if.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: renamed from: if.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements e {
        public b() {
        }
    }

    /* JADX INFO: renamed from: if.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends ViewGroup.MarginLayoutParams {
    }

    /* JADX INFO: renamed from: if.c$d */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface d {
    }

    /* JADX INFO: renamed from: if.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: renamed from: if.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: a */
        public ViewGroup.OnHierarchyChangeListener f61418a;

        public f() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            C19174c c19174c = C19174c.this;
            if (view == c19174c && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    view2.setId(View.generateViewId());
                }
                Chip chip = (Chip) view2;
                C22962b<Chip> c22962b = c19174c.f61413h;
                c22962b.f76680a.put(Integer.valueOf(chip.getId()), chip);
                if (chip.isChecked()) {
                    c22962b.m29281a(chip);
                }
                chip.setInternalOnCheckedChangeListener(new C22961a(c22962b));
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f61418a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            C19174c c19174c = C19174c.this;
            if (view == c19174c && (view2 instanceof Chip)) {
                Chip chip = (Chip) view2;
                C22962b<Chip> c22962b = c19174c.f61413h;
                c22962b.getClass();
                chip.setInternalOnCheckedChangeListener(null);
                c22962b.f76680a.remove(Integer.valueOf(chip.getId()));
                c22962b.f76681b.remove(Integer.valueOf(chip.getId()));
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f61418a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public C19174c(Context context) {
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

    @Override // p855rf.C22967g
    /* JADX INFO: renamed from: a */
    public final boolean mo25394a() {
        return this.f76767c;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof c);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.f61413h.m29283c();
    }

    public List<Integer> getCheckedChipIds() {
        return this.f61413h.m29282b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f61410e;
    }

    public int getChipSpacingVertical() {
        return this.f61411f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f61414j;
        if (i10 != -1) {
            C22962b<Chip> c22962b = this.f61413h;
            InterfaceC22969i<T> interfaceC22969i = (InterfaceC22969i) c22962b.f76680a.get(Integer.valueOf(i10));
            if (interfaceC22969i != 0 && c22962b.m29281a(interfaceC22969i)) {
                c22962b.m29284d();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(C25281j.d.m31355a(getRowCount(), this.f76767c ? getVisibleChipCount() : -1, this.f61413h.f76683d ? 1 : 2).f86704a);
    }

    public void setChipSpacing(int i10) {
        setChipSpacingHorizontal(i10);
        setChipSpacingVertical(i10);
    }

    public void setChipSpacingHorizontal(int i10) {
        if (this.f61410e != i10) {
            this.f61410e = i10;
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
        if (this.f61411f != i10) {
            this.f61411f = i10;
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
        this.f61412g = eVar;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f61415k.f61418a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z10) {
        this.f61413h.f76684e = z10;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // p855rf.C22967g
    public void setSingleLine(boolean z10) {
        super.setSingleLine(z10);
    }

    public void setSingleSelection(boolean z10) {
        C22962b<Chip> c22962b = this.f61413h;
        if (c22962b.f76683d != z10) {
            c22962b.f76683d = z10;
            boolean zIsEmpty = c22962b.f76681b.isEmpty();
            Iterator it = c22962b.f76680a.values().iterator();
            while (it.hasNext()) {
                c22962b.m29285e((InterfaceC22969i) it.next(), false);
            }
            if (zIsEmpty) {
                return;
            }
            c22962b.m29284d();
        }
    }

    public C19174c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipGroupStyle);
    }

    public void setSingleLine(int i10) {
        setSingleLine(getResources().getBoolean(i10));
    }

    public C19174c(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ChipGroup), attributeSet, i10);
        C22962b<Chip> c22962b = new C22962b<>();
        this.f61413h = c22962b;
        f fVar = new f();
        this.f61415k = fVar;
        TypedArray typedArrayM29318d = C22984x.m29318d(getContext(), attributeSet, C7477a.f25377k, i10, R.style.Widget_MaterialComponents_ChipGroup, new int[0]);
        int dimensionPixelOffset = typedArrayM29318d.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(typedArrayM29318d.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayM29318d.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(typedArrayM29318d.getBoolean(5, false));
        setSingleSelection(typedArrayM29318d.getBoolean(6, false));
        setSelectionRequired(typedArrayM29318d.getBoolean(4, false));
        this.f61414j = typedArrayM29318d.getResourceId(0, -1);
        typedArrayM29318d.recycle();
        c22962b.f76682c = new a();
        super.setOnHierarchyChangeListener(fVar);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setImportantForAccessibility(1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
