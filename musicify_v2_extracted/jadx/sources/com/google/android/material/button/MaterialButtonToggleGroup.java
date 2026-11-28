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
import p365rf.A;
import p365rf.x;
import p468x2.C6757a;
import p468x2.E;
import p468x2.Q;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonToggleGroup extends LinearLayout {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f54469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f54470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet<d> f54471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f54472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer[] f54473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f54474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f54475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f54476h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f54477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashSet f54478k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<MaterialButton> {
        public a() {
        }

        @Override // java.util.Comparator
        public final int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            MaterialButton materialButton3 = materialButton;
            MaterialButton materialButton4 = materialButton2;
            int iCompareTo = Boolean.valueOf(materialButton3.f54456L).compareTo(Boolean.valueOf(materialButton4.f54456L));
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

    /* JADX INFO: compiled from: MusicApp */
    public class b extends C6757a {
        public b() {
        }

        @Override // p468x2.C6757a
        public final void d(View view, j jVar) {
            int i10;
            this.f82839a.onInitializeAccessibilityNodeInfo(view, jVar.f84798a);
            int i11 = MaterialButtonToggleGroup.l;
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
                    if ((materialButtonToggleGroup.getChildAt(i12) instanceof MaterialButton) && materialButtonToggleGroup.c(i12)) {
                        i10++;
                    }
                    i12++;
                }
            }
            jVar.j(j.e.a(0, 1, i10, 1, false, ((MaterialButton) view).f54456L));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Bf.a f54481e = new Bf.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bf.c f54482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bf.c f54483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bf.c f54484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bf.c f54485d;

        public c(Bf.c cVar, Bf.c cVar2, Bf.c cVar3, Bf.c cVar4) {
            this.f54482a = cVar;
            this.f54483b = cVar3;
            this.f54484c = cVar4;
            this.f54485d = cVar2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements MaterialButton.b {
        public e() {
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (c(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && c(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f54470b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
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
            b(materialButton.getId(), materialButton.f54456L);
            Bf.j shapeAppearanceModel = materialButton.getShapeAppearanceModel();
            this.f54469a.add(new c(shapeAppearanceModel.f1352e, shapeAppearanceModel.f1355h, shapeAppearanceModel.f1353f, shapeAppearanceModel.f1354g));
            materialButton.setEnabled(isEnabled());
            E.k(materialButton, new b());
        }
    }

    public final void b(int i10, boolean z10) {
        if (i10 == -1) {
            return;
        }
        HashSet hashSet = new HashSet(this.f54478k);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f54475g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.f54476h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        d(hashSet);
    }

    public final boolean c(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    public final void d(Set<Integer> set) {
        HashSet hashSet = this.f54478k;
        this.f54478k = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = ((MaterialButton) getChildAt(i10)).getId();
            boolean zContains = set.contains(Integer.valueOf(id2));
            View viewFindViewById = findViewById(id2);
            if (viewFindViewById instanceof MaterialButton) {
                this.f54474f = true;
                ((MaterialButton) viewFindViewById).setChecked(zContains);
                this.f54474f = false;
            }
            if (hashSet.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                set.contains(Integer.valueOf(id2));
                Iterator<d> it = this.f54471c.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f54472d);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put((MaterialButton) getChildAt(i10), Integer.valueOf(i10));
        }
        this.f54473e = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        c cVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i10);
            if (materialButton.getVisibility() != 8) {
                Bf.j.a aVarG = materialButton.getShapeAppearanceModel().g();
                c cVar2 = (c) this.f54469a.get(i10);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z10 = getOrientation() == 0;
                    Bf.a aVar = c.f54481e;
                    if (i10 == firstVisibleChildIndex) {
                        cVar = z10 ? A.d(this) ? new c(aVar, aVar, cVar2.f54483b, cVar2.f54484c) : new c(cVar2.f54482a, cVar2.f54485d, aVar, aVar) : new c(cVar2.f54482a, aVar, cVar2.f54483b, aVar);
                    } else if (i10 != lastVisibleChildIndex) {
                        cVar2 = null;
                    } else if (z10) {
                        cVar = A.d(this) ? new c(cVar2.f54482a, cVar2.f54485d, aVar, aVar) : new c(aVar, aVar, cVar2.f54483b, cVar2.f54484c);
                    } else {
                        cVar = new c(aVar, cVar2.f54485d, aVar, cVar2.f54484c);
                    }
                    cVar2 = cVar;
                }
                if (cVar2 == null) {
                    aVarG.c(0.0f);
                } else {
                    aVarG.f1363e = cVar2.f54482a;
                    aVarG.f1366h = cVar2.f54485d;
                    aVarG.f1364f = cVar2.f54483b;
                    aVarG.f1365g = cVar2.f54484c;
                }
                materialButton.setShapeAppearanceModel(aVarG.a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f54475g || this.f54478k.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f54478k.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = ((MaterialButton) getChildAt(i10)).getId();
            if (this.f54478k.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f54473e;
        return (numArr == null || i11 >= numArr.length) ? i11 : numArr[i11].intValue();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f54477j;
        if (i10 != -1) {
            d(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(j.d.a(1, getVisibleButtonCount(), this.f54475g ? 1 : 2).f84818a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        e();
        a();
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
            this.f54469a.remove(iIndexOfChild);
        }
        e();
        a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((MaterialButton) getChildAt(i10)).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.f54476h = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f54475g != z10) {
            this.f54475g = z10;
            d(new HashSet());
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((MaterialButton) getChildAt(i10)).setA11yClassName((this.f54475g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, i10);
        this.f54469a = new ArrayList();
        this.f54470b = new e();
        this.f54471c = new LinkedHashSet<>();
        this.f54472d = new a();
        this.f54474f = false;
        this.f54478k = new HashSet();
        TypedArray typedArrayD = x.d(getContext(), attributeSet, We.a.f25055z, i10, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayD.getBoolean(3, false));
        this.f54477j = typedArrayD.getResourceId(1, -1);
        this.f54476h = typedArrayD.getBoolean(2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayD.getBoolean(0, true));
        typedArrayD.recycle();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setImportantForAccessibility(1);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
