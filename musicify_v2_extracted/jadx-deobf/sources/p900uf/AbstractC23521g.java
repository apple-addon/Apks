package p900uf;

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
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8611k;
import cf.C10334a;
import java.util.HashSet;
import java.util.WeakHashMap;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p491Xe.C7829b;
import p532Ze.C8279a;
import p742l2.C20117a;
import p855rf.C22982v;
import p910v5.C23645b;
import p922w2.C24289d;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.C25281j;
import tf.C23338k;

/* JADX INFO: renamed from: uf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23521g extends ViewGroup implements InterfaceC8611k {

    /* JADX INFO: renamed from: k0 */
    public static final int[] f78680k0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: l0 */
    public static final int[] f78681l0 = {-16842910};

    /* JADX INFO: renamed from: H */
    public int f78682H;

    /* JADX INFO: renamed from: L */
    public boolean f78683L;

    /* JADX INFO: renamed from: M */
    public Drawable f78684M;

    /* JADX INFO: renamed from: Q */
    public ColorStateList f78685Q;

    /* JADX INFO: renamed from: T */
    public int f78686T;

    /* JADX INFO: renamed from: U */
    public final SparseArray<C8279a> f78687U;

    /* JADX INFO: renamed from: V */
    public int f78688V;

    /* JADX INFO: renamed from: W */
    public int f78689W;

    /* JADX INFO: renamed from: a */
    public final C23645b f78690a;

    /* JADX INFO: renamed from: a0 */
    public int f78691a0;

    /* JADX INFO: renamed from: b */
    public final a f78692b;

    /* JADX INFO: renamed from: b0 */
    public boolean f78693b0;

    /* JADX INFO: renamed from: c */
    public final C24289d f78694c;

    /* JADX INFO: renamed from: c0 */
    public int f78695c0;

    /* JADX INFO: renamed from: d */
    public final SparseArray<View.OnTouchListener> f78696d;

    /* JADX INFO: renamed from: d0 */
    public int f78697d0;

    /* JADX INFO: renamed from: e */
    public int f78698e;

    /* JADX INFO: renamed from: e0 */
    public int f78699e0;

    /* JADX INFO: renamed from: f */
    public AbstractC23518d[] f78700f;

    /* JADX INFO: renamed from: f0 */
    public C0388j f78701f0;

    /* JADX INFO: renamed from: g */
    public int f78702g;

    /* JADX INFO: renamed from: g0 */
    public boolean f78703g0;

    /* JADX INFO: renamed from: h */
    public int f78704h;

    /* JADX INFO: renamed from: h0 */
    public ColorStateList f78705h0;

    /* JADX INFO: renamed from: i0 */
    public C23522h f78706i0;

    /* JADX INFO: renamed from: j */
    public ColorStateList f78707j;

    /* JADX INFO: renamed from: j0 */
    public C8606f f78708j0;

    /* JADX INFO: renamed from: k */
    public int f78709k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f78710l;

    /* JADX INFO: renamed from: x */
    public final ColorStateList f78711x;

    /* JADX INFO: renamed from: y */
    public int f78712y;

    /* JADX INFO: renamed from: uf.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C8608h itemData = ((AbstractC23518d) view).getItemData();
            AbstractC23521g abstractC23521g = AbstractC23521g.this;
            if (abstractC23521g.f78708j0.m11249q(itemData, abstractC23521g.f78706i0, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public AbstractC23521g(Context context) {
        super(context);
        this.f78694c = new C24289d(5);
        this.f78696d = new SparseArray<>(5);
        this.f78702g = 0;
        this.f78704h = 0;
        this.f78687U = new SparseArray<>(5);
        this.f78688V = -1;
        this.f78689W = -1;
        this.f78691a0 = -1;
        this.f78703g0 = false;
        this.f78711x = m29850c();
        if (isInEditMode()) {
            this.f78690a = null;
        } else {
            C23645b c23645b = new C23645b();
            this.f78690a = c23645b;
            c23645b.m30042P(0);
            c23645b.mo30009C(C23338k.m29646c(getContext(), com.apple.android.music.R.attr.motionDurationMedium4, getResources().getInteger(com.apple.android.music.R.integer.material_motion_duration_long_1)));
            c23645b.mo30011E(C23338k.m29647d(getContext(), com.apple.android.music.R.attr.motionEasingStandard, C7829b.f26709b));
            c23645b.m30039M(new C22982v());
        }
        this.f78692b = new a();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setImportantForAccessibility(1);
    }

    private AbstractC23518d getNewItem() {
        AbstractC23518d abstractC23518d = (AbstractC23518d) this.f78694c.mo30512a();
        return abstractC23518d == null ? mo14820e(getContext()) : abstractC23518d;
    }

    private void setBadgeIfNeeded(AbstractC23518d abstractC23518d) {
        C8279a c8279a;
        int id2 = abstractC23518d.getId();
        if (id2 == -1 || (c8279a = this.f78687U.get(id2)) == null) {
            return;
        }
        abstractC23518d.setBadge(c8279a);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k
    /* JADX INFO: renamed from: a */
    public final void mo11203a(C8606f c8606f) {
        this.f78708j0 = c8606f;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: b */
    public final void m29849b() {
        removeAllViews();
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                if (abstractC23518d != null) {
                    this.f78694c.mo30513b(abstractC23518d);
                    if (abstractC23518d.f78669k0 != null) {
                        ImageView imageView = abstractC23518d.f78641H;
                        if (imageView != null) {
                            abstractC23518d.setClipChildren(true);
                            abstractC23518d.setClipToPadding(true);
                            C8279a c8279a = abstractC23518d.f78669k0;
                            if (c8279a != null) {
                                if (c8279a.m10815d() != null) {
                                    c8279a.m10815d().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(c8279a);
                                }
                            }
                        }
                        abstractC23518d.f78669k0 = null;
                    }
                    abstractC23518d.f78647V = null;
                    abstractC23518d.f78658e0 = 0.0f;
                    abstractC23518d.f78649a = false;
                }
            }
        }
        if (this.f78708j0.f29857f.size() == 0) {
            this.f78702g = 0;
            this.f78704h = 0;
            this.f78700f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.f78708j0.f29857f.size(); i10++) {
            hashSet.add(Integer.valueOf(this.f78708j0.getItem(i10).getItemId()));
        }
        int i11 = 0;
        while (true) {
            SparseArray<C8279a> sparseArray = this.f78687U;
            if (i11 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i11++;
        }
        this.f78700f = new AbstractC23518d[this.f78708j0.f29857f.size()];
        int i12 = this.f78698e;
        boolean z10 = i12 != -1 ? i12 == 0 : this.f78708j0.m11244l().size() > 3;
        for (int i13 = 0; i13 < this.f78708j0.f29857f.size(); i13++) {
            this.f78706i0.f78715b = true;
            this.f78708j0.getItem(i13).setCheckable(true);
            this.f78706i0.f78715b = false;
            AbstractC23518d newItem = getNewItem();
            this.f78700f[i13] = newItem;
            newItem.setIconTintList(this.f78707j);
            newItem.setIconSize(this.f78709k);
            newItem.setTextColor(this.f78711x);
            newItem.setTextAppearanceInactive(this.f78712y);
            newItem.setTextAppearanceActive(this.f78682H);
            newItem.setTextAppearanceActiveBoldEnabled(this.f78683L);
            newItem.setTextColor(this.f78710l);
            int i14 = this.f78688V;
            if (i14 != -1) {
                newItem.setItemPaddingTop(i14);
            }
            int i15 = this.f78689W;
            if (i15 != -1) {
                newItem.setItemPaddingBottom(i15);
            }
            int i16 = this.f78691a0;
            if (i16 != -1) {
                newItem.setActiveIndicatorLabelPadding(i16);
            }
            newItem.setActiveIndicatorWidth(this.f78695c0);
            newItem.setActiveIndicatorHeight(this.f78697d0);
            newItem.setActiveIndicatorMarginHorizontal(this.f78699e0);
            newItem.setActiveIndicatorDrawable(m29851d());
            newItem.setActiveIndicatorResizeable(this.f78703g0);
            newItem.setActiveIndicatorEnabled(this.f78693b0);
            Drawable drawable = this.f78684M;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f78686T);
            }
            newItem.setItemRippleColor(this.f78685Q);
            newItem.setShifting(z10);
            newItem.setLabelVisibilityMode(this.f78698e);
            C8608h c8608h = (C8608h) this.f78708j0.getItem(i13);
            newItem.mo11198c(c8608h);
            newItem.setItemPosition(i13);
            SparseArray<View.OnTouchListener> sparseArray2 = this.f78696d;
            int i17 = c8608h.f29882a;
            newItem.setOnTouchListener(sparseArray2.get(i17));
            newItem.setOnClickListener(this.f78692b);
            int i18 = this.f78702g;
            if (i18 != 0 && i17 == i18) {
                this.f78704h = i13;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f78708j0.f29857f.size() - 1, this.f78704h);
        this.f78704h = iMin;
        this.f78708j0.getItem(iMin).setChecked(true);
    }

    /* JADX INFO: renamed from: c */
    public final ColorStateList m29850c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM26662b = C20117a.m26662b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.apple.android.music.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i10 = typedValue.data;
        int defaultColor = colorStateListM26662b.getDefaultColor();
        int[] iArr = f78681l0;
        return new ColorStateList(new int[][]{iArr, f78680k0, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListM26662b.getColorForState(iArr, defaultColor), i10, defaultColor});
    }

    /* JADX INFO: renamed from: d */
    public final C0385g m29851d() {
        if (this.f78701f0 == null || this.f78705h0 == null) {
            return null;
        }
        C0385g c0385g = new C0385g(this.f78701f0);
        c0385g.m667m(this.f78705h0);
        return c0385g;
    }

    /* JADX INFO: renamed from: e */
    public abstract C10334a mo14820e(Context context);

    public int getActiveIndicatorLabelPadding() {
        return this.f78691a0;
    }

    public SparseArray<C8279a> getBadgeDrawables() {
        return this.f78687U;
    }

    public ColorStateList getIconTintList() {
        return this.f78707j;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f78705h0;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f78693b0;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f78697d0;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f78699e0;
    }

    public C0388j getItemActiveIndicatorShapeAppearance() {
        return this.f78701f0;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f78695c0;
    }

    public Drawable getItemBackground() {
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        return (abstractC23518dArr == null || abstractC23518dArr.length <= 0) ? this.f78684M : abstractC23518dArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f78686T;
    }

    public int getItemIconSize() {
        return this.f78709k;
    }

    public int getItemPaddingBottom() {
        return this.f78689W;
    }

    public int getItemPaddingTop() {
        return this.f78688V;
    }

    public ColorStateList getItemRippleColor() {
        return this.f78685Q;
    }

    public int getItemTextAppearanceActive() {
        return this.f78682H;
    }

    public int getItemTextAppearanceInactive() {
        return this.f78712y;
    }

    public ColorStateList getItemTextColor() {
        return this.f78710l;
    }

    public int getLabelVisibilityMode() {
        return this.f78698e;
    }

    public C8606f getMenu() {
        return this.f78708j0;
    }

    public int getSelectedItemId() {
        return this.f78702g;
    }

    public int getSelectedItemPosition() {
        return this.f78704h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(C25281j.d.m31355a(1, this.f78708j0.m11244l().size(), 1).f86704a);
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f78691a0 = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setActiveIndicatorLabelPadding(i10);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f78707j = colorStateList;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f78705h0 = colorStateList;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setActiveIndicatorDrawable(m29851d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f78693b0 = z10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f78697d0 = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setActiveIndicatorHeight(i10);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f78699e0 = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setActiveIndicatorMarginHorizontal(i10);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.f78703g0 = z10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(C0388j c0388j) {
        this.f78701f0 = c0388j;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setActiveIndicatorDrawable(m29851d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f78695c0 = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setActiveIndicatorWidth(i10);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f78684M = drawable;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.f78686T = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setItemBackground(i10);
            }
        }
    }

    public void setItemIconSize(int i10) {
        this.f78709k = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setIconSize(i10);
            }
        }
    }

    public void setItemPaddingBottom(int i10) {
        this.f78689W = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setItemPaddingBottom(i10);
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        this.f78688V = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setItemPaddingTop(i10);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f78685Q = colorStateList;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f78682H = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.f78710l;
                if (colorStateList != null) {
                    abstractC23518d.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f78683L = z10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setTextAppearanceActiveBoldEnabled(z10);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f78712y = i10;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.f78710l;
                if (colorStateList != null) {
                    abstractC23518d.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f78710l = colorStateList;
        AbstractC23518d[] abstractC23518dArr = this.f78700f;
        if (abstractC23518dArr != null) {
            for (AbstractC23518d abstractC23518d : abstractC23518dArr) {
                abstractC23518d.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.f78698e = i10;
    }

    public void setPresenter(C23522h c23522h) {
        this.f78706i0 = c23522h;
    }
}
