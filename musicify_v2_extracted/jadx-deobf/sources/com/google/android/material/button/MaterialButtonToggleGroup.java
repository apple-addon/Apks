package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import p037Bf.C0379a;
import p037Bf.C0388j;
import p037Bf.InterfaceC0381c;
import p186If.C2395a;
import p472We.C7477a;
import p855rf.C22957A;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f55921l = 0;

    /* JADX INFO: renamed from: a */
    public final ArrayList f55922a;

    /* JADX INFO: renamed from: b */
    public final C17571e f55923b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet<InterfaceC17570d> f55924c;

    /* JADX INFO: renamed from: d */
    public final C17567a f55925d;

    /* JADX INFO: renamed from: e */
    public Integer[] f55926e;

    /* JADX INFO: renamed from: f */
    public boolean f55927f;

    /* JADX INFO: renamed from: g */
    public boolean f55928g;

    /* JADX INFO: renamed from: h */
    public boolean f55929h;

    /* JADX INFO: renamed from: j */
    public final int f55930j;

    /* JADX INFO: renamed from: k */
    public HashSet f55931k;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17567a implements Comparator<MaterialButton> {
        public C17567a() {
        }

        @Override // java.util.Comparator
        public final int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            MaterialButton materialButton3 = materialButton;
            MaterialButton materialButton4 = materialButton2;
            int iCompareTo = Boolean.valueOf(materialButton3.f55907L).compareTo(Boolean.valueOf(materialButton4.f55907L));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton3.isPressed()).compareTo(Boolean.valueOf(materialButton4.isPressed()));
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton3)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton4)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17568b extends C24879a {
        public C17568b() {
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            int i10;
            this.f84688a.onInitializeAccessibilityNodeInfo(view, c25281j.f86683a);
            int i11 = MaterialButtonToggleGroup.f55921l;
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            if (!(view instanceof MaterialButton)) {
                i10 = -1;
                break;
            }
            int i12 = 0;
            i10 = 0;
            while (true) {
                if (i12 >= materialButtonToggleGroup.getChildCount()) {
                    i10 = -1;
                    break;
                } else {
                    if (materialButtonToggleGroup.getChildAt(i12) == view) {
                        break;
                    }
                    if ((materialButtonToggleGroup.getChildAt(i12) instanceof MaterialButton) && materialButtonToggleGroup.m22267c(i12)) {
                        i10++;
                    }
                    i12++;
                }
            }
            c25281j.m31344j(C25281j.e.m31356a(0, 1, i10, 1, false, ((MaterialButton) view).f55907L));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17569c {

        /* JADX INFO: renamed from: e */
        public static final C0379a f55934e = new C0379a(0.0f);

        /* JADX INFO: renamed from: a */
        public final InterfaceC0381c f55935a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0381c f55936b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC0381c f55937c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC0381c f55938d;

        public C17569c(InterfaceC0381c interfaceC0381c, InterfaceC0381c interfaceC0381c2, InterfaceC0381c interfaceC0381c3, InterfaceC0381c interfaceC0381c4) {
            this.f55935a = interfaceC0381c;
            this.f55936b = interfaceC0381c3;
            this.f55937c = interfaceC0381c4;
            this.f55938d = interfaceC0381c2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17570d {
        /* JADX INFO: renamed from: a */
        void mo22270a();
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C17571e implements MaterialButton.InterfaceC17565b {
        public C17571e() {
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m22267c(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m22267c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && m22267c(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f55923b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m22265a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i10);
            int iMin = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i10 - 1)).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(-iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
                layoutParams2.setMarginStart(0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MaterialButton) {
            super.addView(view, i10, layoutParams);
            MaterialButton materialButton = (MaterialButton) view;
            setGeneratedIdIfNeeded(materialButton);
            setupButtonChild(materialButton);
            m22266b(materialButton.getId(), materialButton.f55907L);
            C0388j shapeAppearanceModel = materialButton.getShapeAppearanceModel();
            this.f55922a.add(new C17569c(shapeAppearanceModel.f1337e, shapeAppearanceModel.f1340h, shapeAppearanceModel.f1338f, shapeAppearanceModel.f1339g));
            materialButton.setEnabled(isEnabled());
            C24861E.m30926k(materialButton, new C17568b());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22266b(int i10, boolean z10) {
        if (i10 == -1) {
            return;
        }
        HashSet hashSet = new HashSet(this.f55931k);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f55928g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.f55929h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        m22268d(hashSet);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m22267c(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    /* JADX INFO: renamed from: d */
    public final void m22268d(Set<Integer> set) {
        HashSet hashSet = this.f55931k;
        this.f55931k = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = ((MaterialButton) getChildAt(i10)).getId();
            boolean zContains = set.contains(Integer.valueOf(id2));
            View viewFindViewById = findViewById(id2);
            if (viewFindViewById instanceof MaterialButton) {
                this.f55927f = true;
                ((MaterialButton) viewFindViewById).setChecked(zContains);
                this.f55927f = false;
            }
            if (hashSet.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                set.contains(Integer.valueOf(id2));
                Iterator<InterfaceC17570d> it = this.f55924c.iterator();
                while (it.hasNext()) {
                    it.next().mo22270a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f55925d);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put((MaterialButton) getChildAt(i10), Integer.valueOf(i10));
        }
        this.f55926e = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: renamed from: e */
    public final void m22269e() {
        C17569c c17569c;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i10);
            if (materialButton.getVisibility() != 8) {
                C0388j.a aVarM682g = materialButton.getShapeAppearanceModel().m682g();
                C17569c c17569c2 = (C17569c) this.f55922a.get(i10);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z10 = getOrientation() == 0;
                    C0379a c0379a = C17569c.f55934e;
                    if (i10 == firstVisibleChildIndex) {
                        c17569c = z10 ? C22957A.m29278d(this) ? new C17569c(c0379a, c0379a, c17569c2.f55936b, c17569c2.f55937c) : new C17569c(c17569c2.f55935a, c17569c2.f55938d, c0379a, c0379a) : new C17569c(c17569c2.f55935a, c0379a, c17569c2.f55936b, c0379a);
                    } else if (i10 != lastVisibleChildIndex) {
                        c17569c2 = null;
                    } else if (z10) {
                        c17569c = C22957A.m29278d(this) ? new C17569c(c17569c2.f55935a, c17569c2.f55938d, c0379a, c0379a) : new C17569c(c0379a, c0379a, c17569c2.f55936b, c17569c2.f55937c);
                    } else {
                        c17569c = new C17569c(c0379a, c17569c2.f55938d, c0379a, c17569c2.f55937c);
                    }
                    c17569c2 = c17569c;
                }
                if (c17569c2 == null) {
                    aVarM682g.m685c(0.0f);
                } else {
                    aVarM682g.f1349e = c17569c2.f55935a;
                    aVarM682g.f1352h = c17569c2.f55938d;
                    aVarM682g.f1350f = c17569c2.f55936b;
                    aVarM682g.f1351g = c17569c2.f55937c;
                }
                materialButton.setShapeAppearanceModel(aVarM682g.m684a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f55928g || this.f55931k.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f55931k.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = ((MaterialButton) getChildAt(i10)).getId();
            if (this.f55931k.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f55926e;
        return (numArr == null || i11 >= numArr.length) ? i11 : numArr[i11].intValue();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f55930j;
        if (i10 != -1) {
            m22268d(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(C25281j.d.m31355a(1, getVisibleButtonCount(), this.f55928g ? 1 : 2).f86704a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        m22269e();
        m22265a();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f55922a.remove(iIndexOfChild);
        }
        m22269e();
        m22265a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((MaterialButton) getChildAt(i10)).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.f55929h = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f55928g != z10) {
            this.f55928g = z10;
            m22268d(new HashSet());
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((MaterialButton) getChildAt(i10)).setA11yClassName((this.f55928g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, i10);
        this.f55922a = new ArrayList();
        this.f55923b = new C17571e();
        this.f55924c = new LinkedHashSet<>();
        this.f55925d = new C17567a();
        this.f55927f = false;
        this.f55931k = new HashSet();
        TypedArray typedArrayM29318d = C22984x.m29318d(getContext(), attributeSet, C7477a.f25392z, i10, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayM29318d.getBoolean(3, false));
        this.f55930j = typedArrayM29318d.getResourceId(1, -1);
        this.f55929h = typedArrayM29318d.getBoolean(2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM29318d.getBoolean(0, true));
        typedArrayM29318d.recycle();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setImportantForAccessibility(1);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
