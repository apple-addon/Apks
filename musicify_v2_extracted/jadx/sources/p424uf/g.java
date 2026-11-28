package p424uf;

import Bf.j;
import Xe.b;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import java.util.HashSet;
import java.util.WeakHashMap;
import p365rf.v;
import p433v5.C6335b;
import p448w2.d;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends ViewGroup implements k {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int[] f76925k0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int[] f76926l0 = {-16842910};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f76927H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f76928L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Drawable f76929M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public ColorStateList f76930Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f76931T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final SparseArray<Ze.a> f76932U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f76933V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f76934W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6335b f76935a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f76936a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f76937b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f76938b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f76939c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f76940c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray<View.OnTouchListener> f76941d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f76942d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76943e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f76944e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d[] f76945f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public j f76946f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f76947g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f76948g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f76949h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ColorStateList f76950h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public h f76951i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f76952j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public f f76953j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f76954k;
    public ColorStateList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ColorStateList f76955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f76956y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            h itemData = ((d) view).getItemData();
            g gVar = g.this;
            if (gVar.f76953j0.q(itemData, gVar.f76951i0, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public g(Context context) {
        super(context);
        this.f76939c = new d(5);
        this.f76941d = new SparseArray<>(5);
        this.f76947g = 0;
        this.f76949h = 0;
        this.f76932U = new SparseArray<>(5);
        this.f76933V = -1;
        this.f76934W = -1;
        this.f76936a0 = -1;
        this.f76948g0 = false;
        this.f76955x = c();
        if (isInEditMode()) {
            this.f76935a = null;
        } else {
            C6335b c6335b = new C6335b();
            this.f76935a = c6335b;
            c6335b.P(0);
            c6335b.C(p404tf.k.c(getContext(), com.apple.android.music.R.attr.motionDurationMedium4, getResources().getInteger(com.apple.android.music.R.integer.material_motion_duration_long_1)));
            c6335b.E(p404tf.k.d(getContext(), com.apple.android.music.R.attr.motionEasingStandard, b.f26356b));
            c6335b.M(new v());
        }
        this.f76937b = new a();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setImportantForAccessibility(1);
    }

    private d getNewItem() {
        d dVar = (d) this.f76939c.a();
        return dVar == null ? e(getContext()) : dVar;
    }

    private void setBadgeIfNeeded(d dVar) {
        Ze.a aVar;
        int id2 = dVar.getId();
        if (id2 == -1 || (aVar = this.f76932U.get(id2)) == null) {
            return;
        }
        dVar.setBadge(aVar);
    }

    @Override // androidx.appcompat.view.menu.k
    public final void a(f fVar) {
        this.f76953j0 = fVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void b() {
        removeAllViews();
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                if (dVar != null) {
                    this.f76939c.b(dVar);
                    if (dVar.f76915k0 != null) {
                        ImageView imageView = dVar.f76887H;
                        if (imageView != null) {
                            dVar.setClipChildren(true);
                            dVar.setClipToPadding(true);
                            Ze.a aVar = dVar.f76915k0;
                            if (aVar != null) {
                                if (aVar.d() != null) {
                                    aVar.d().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        dVar.f76915k0 = null;
                    }
                    dVar.f76893V = null;
                    dVar.f76904e0 = 0.0f;
                    dVar.f76895a = false;
                }
            }
        }
        if (this.f76953j0.f29434f.size() == 0) {
            this.f76947g = 0;
            this.f76949h = 0;
            this.f76945f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.f76953j0.f29434f.size(); i10++) {
            hashSet.add(Integer.valueOf(this.f76953j0.getItem(i10).getItemId()));
        }
        int i11 = 0;
        while (true) {
            SparseArray<Ze.a> sparseArray = this.f76932U;
            if (i11 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i11++;
        }
        this.f76945f = new d[this.f76953j0.f29434f.size()];
        int i12 = this.f76943e;
        boolean z10 = i12 != -1 ? i12 == 0 : this.f76953j0.l().size() > 3;
        for (int i13 = 0; i13 < this.f76953j0.f29434f.size(); i13++) {
            this.f76951i0.f76959b = true;
            this.f76953j0.getItem(i13).setCheckable(true);
            this.f76951i0.f76959b = false;
            d newItem = getNewItem();
            this.f76945f[i13] = newItem;
            newItem.setIconTintList(this.f76952j);
            newItem.setIconSize(this.f76954k);
            newItem.setTextColor(this.f76955x);
            newItem.setTextAppearanceInactive(this.f76956y);
            newItem.setTextAppearanceActive(this.f76927H);
            newItem.setTextAppearanceActiveBoldEnabled(this.f76928L);
            newItem.setTextColor(this.l);
            int i14 = this.f76933V;
            if (i14 != -1) {
                newItem.setItemPaddingTop(i14);
            }
            int i15 = this.f76934W;
            if (i15 != -1) {
                newItem.setItemPaddingBottom(i15);
            }
            int i16 = this.f76936a0;
            if (i16 != -1) {
                newItem.setActiveIndicatorLabelPadding(i16);
            }
            newItem.setActiveIndicatorWidth(this.f76940c0);
            newItem.setActiveIndicatorHeight(this.f76942d0);
            newItem.setActiveIndicatorMarginHorizontal(this.f76944e0);
            newItem.setActiveIndicatorDrawable(d());
            newItem.setActiveIndicatorResizeable(this.f76948g0);
            newItem.setActiveIndicatorEnabled(this.f76938b0);
            Drawable drawable = this.f76929M;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f76931T);
            }
            newItem.setItemRippleColor(this.f76930Q);
            newItem.setShifting(z10);
            newItem.setLabelVisibilityMode(this.f76943e);
            h hVar = (h) this.f76953j0.getItem(i13);
            newItem.c(hVar);
            newItem.setItemPosition(i13);
            SparseArray<View.OnTouchListener> sparseArray2 = this.f76941d;
            int i17 = hVar.f29457a;
            newItem.setOnTouchListener(sparseArray2.get(i17));
            newItem.setOnClickListener(this.f76937b);
            int i18 = this.f76947g;
            if (i18 != 0 && i17 == i18) {
                this.f76949h = i13;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f76953j0.f29434f.size() - 1, this.f76949h);
        this.f76949h = iMin;
        this.f76953j0.getItem(iMin).setChecked(true);
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListB = p235l2.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.apple.android.music.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i10 = typedValue.data;
        int defaultColor = colorStateListB.getDefaultColor();
        int[] iArr = f76926l0;
        return new ColorStateList(new int[][]{iArr, f76925k0, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListB.getColorForState(iArr, defaultColor), i10, defaultColor});
    }

    public final Bf.g d() {
        if (this.f76946f0 == null || this.f76950h0 == null) {
            return null;
        }
        Bf.g gVar = new Bf.g(this.f76946f0);
        gVar.m(this.f76950h0);
        return gVar;
    }

    public abstract p061cf.a e(Context context);

    public int getActiveIndicatorLabelPadding() {
        return this.f76936a0;
    }

    public SparseArray<Ze.a> getBadgeDrawables() {
        return this.f76932U;
    }

    public ColorStateList getIconTintList() {
        return this.f76952j;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f76950h0;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f76938b0;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f76942d0;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f76944e0;
    }

    public j getItemActiveIndicatorShapeAppearance() {
        return this.f76946f0;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f76940c0;
    }

    public Drawable getItemBackground() {
        d[] dVarArr = this.f76945f;
        return (dVarArr == null || dVarArr.length <= 0) ? this.f76929M : dVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f76931T;
    }

    public int getItemIconSize() {
        return this.f76954k;
    }

    public int getItemPaddingBottom() {
        return this.f76934W;
    }

    public int getItemPaddingTop() {
        return this.f76933V;
    }

    public ColorStateList getItemRippleColor() {
        return this.f76930Q;
    }

    public int getItemTextAppearanceActive() {
        return this.f76927H;
    }

    public int getItemTextAppearanceInactive() {
        return this.f76956y;
    }

    public ColorStateList getItemTextColor() {
        return this.l;
    }

    public int getLabelVisibilityMode() {
        return this.f76943e;
    }

    public f getMenu() {
        return this.f76953j0;
    }

    public int getSelectedItemId() {
        return this.f76947g;
    }

    public int getSelectedItemPosition() {
        return this.f76949h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(y2.j.d.a(1, this.f76953j0.l().size(), 1).f84818a);
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f76936a0 = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setActiveIndicatorLabelPadding(i10);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f76952j = colorStateList;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f76950h0 = colorStateList;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f76938b0 = z10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f76942d0 = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setActiveIndicatorHeight(i10);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f76944e0 = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setActiveIndicatorMarginHorizontal(i10);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.f76948g0 = z10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(j jVar) {
        this.f76946f0 = jVar;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f76940c0 = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setActiveIndicatorWidth(i10);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f76929M = drawable;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.f76931T = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setItemBackground(i10);
            }
        }
    }

    public void setItemIconSize(int i10) {
        this.f76954k = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setIconSize(i10);
            }
        }
    }

    public void setItemPaddingBottom(int i10) {
        this.f76934W = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setItemPaddingBottom(i10);
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        this.f76933V = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setItemPaddingTop(i10);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f76930Q = colorStateList;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f76927H = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.l;
                if (colorStateList != null) {
                    dVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f76928L = z10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setTextAppearanceActiveBoldEnabled(z10);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f76956y = i10;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.l;
                if (colorStateList != null) {
                    dVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.l = colorStateList;
        d[] dVarArr = this.f76945f;
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                dVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.f76943e = i10;
    }

    public void setPresenter(h hVar) {
        this.f76951i0 = hVar;
    }
}
