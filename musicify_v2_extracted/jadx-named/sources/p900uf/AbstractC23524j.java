package p900uf;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.InterfaceC8611k;
import cf.C10335b;
import com.apple.android.music.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.WeakHashMap;
import nf.C20870a;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p132G2.AbstractC1485a;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p784o.C20928g;
import p821q.C21695X;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;

/* JADX INFO: renamed from: uf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23524j extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C23520f f78720a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23521g f78721b;

    /* JADX INFO: renamed from: c */
    public final C23522h f78722c;

    /* JADX INFO: renamed from: d */
    public C20928g f78723d;

    /* JADX INFO: renamed from: e */
    public b f78724e;

    /* JADX INFO: renamed from: f */
    public a f78725f;

    /* JADX INFO: renamed from: uf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo2604a(MenuItem menuItem);
    }

    /* JADX INFO: renamed from: uf.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo5664a(MenuItem menuItem);
    }

    /* JADX INFO: renamed from: uf.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC1485a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public Bundle f78726c;

        /* JADX INFO: renamed from: uf.j$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new c[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f78726c = parcel.readBundle(classLoader == null ? c.class.getClassLoader() : classLoader);
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f78726c);
        }
    }

    public AbstractC23524j(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_Design_BottomNavigationView), attributeSet, i10);
        C23522h c23522h = new C23522h();
        c23522h.f78715b = false;
        this.f78722c = c23522h;
        Context context2 = getContext();
        C21695X c21695xM29319e = C22984x.m29319e(context2, attributeSet, C7477a.f25350K, i10, R.style.Widget_Design_BottomNavigationView, 12, 10);
        C23520f c23520f = new C23520f(context2, getClass(), getMaxItemCount());
        this.f78720a = c23520f;
        C10335b c10335b = new C10335b(context2);
        this.f78721b = c10335b;
        c23522h.f78714a = c10335b;
        c23522h.f78716c = 1;
        c10335b.setPresenter(c23522h);
        c23520f.m11234b(c23522h, c23520f.f29852a);
        getContext();
        c23522h.f78714a.f78708j0 = c23520f;
        TypedArray typedArray = c21695xM29319e.f70481b;
        if (typedArray.hasValue(6)) {
            c10335b.setIconTintList(c21695xM29319e.m28381a(6));
        } else {
            c10335b.setIconTintList(c10335b.m29850c());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(5, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(12)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(12, 0));
        }
        if (typedArray.hasValue(10)) {
            setItemTextAppearanceActive(typedArray.getResourceId(10, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(typedArray.getBoolean(11, true));
        if (typedArray.hasValue(13)) {
            setItemTextColor(c21695xM29319e.m28381a(13));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListM27437a = C20870a.m27437a(background);
        if (background == null || colorStateListM27437a != null) {
            C0385g c0385g = new C0385g(C0388j.m678c(context2, attributeSet, i10, R.style.Widget_Design_BottomNavigationView).m684a());
            if (colorStateListM27437a != null) {
                c0385g.m667m(colorStateListM27437a);
            }
            c0385g.m665k(context2);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            setBackground(c0385g);
        }
        if (typedArray.hasValue(8)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(8, 0));
        }
        if (typedArray.hasValue(7)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(7, 0));
        }
        if (typedArray.hasValue(0)) {
            setActiveIndicatorLabelPadding(typedArray.getDimensionPixelSize(0, 0));
        }
        if (typedArray.hasValue(2)) {
            setElevation(typedArray.getDimensionPixelSize(2, 0));
        }
        getBackground().mutate().setTintList(C25116c.m31233b(context2, c21695xM29319e, 1));
        setLabelVisibilityMode(typedArray.getInteger(14, -1));
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            c10335b.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(C25116c.m31233b(context2, c21695xM29319e, 9));
        }
        int resourceId2 = typedArray.getResourceId(3, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, C7477a.f25349J);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(C25116c.m31232a(context2, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(C0388j.m676a(context2, typedArrayObtainStyledAttributes.getResourceId(4, 0), 0).m684a());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(15)) {
            int resourceId3 = typedArray.getResourceId(15, 0);
            c23522h.f78715b = true;
            getMenuInflater().inflate(resourceId3, c23520f);
            c23522h.f78715b = false;
            c23522h.mo11214j(true);
        }
        c21695xM29319e.m28385g();
        addView(c10335b);
        c23520f.f29856e = new C23523i((BottomNavigationView) this);
    }

    private MenuInflater getMenuInflater() {
        if (this.f78723d == null) {
            this.f78723d = new C20928g(getContext());
        }
        return this.f78723d;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f78721b.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f78721b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f78721b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f78721b.getItemActiveIndicatorMarginHorizontal();
    }

    public C0388j getItemActiveIndicatorShapeAppearance() {
        return this.f78721b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f78721b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f78721b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f78721b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f78721b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f78721b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f78721b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f78721b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f78721b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f78721b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f78721b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f78721b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f78721b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f78720a;
    }

    public InterfaceC8611k getMenuView() {
        return this.f78721b;
    }

    public C23522h getPresenter() {
        return this.f78722c;
    }

    public int getSelectedItemId() {
        return this.f78721b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5967l(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f4562a);
        this.f78720a.m11252t(cVar.f78726c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        cVar.f78726c = bundle;
        this.f78720a.m11254v(bundle);
        return cVar;
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f78721b.setActiveIndicatorLabelPadding(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C3874b0.m5965j(this, f10);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f78721b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f78721b.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f78721b.setItemActiveIndicatorHeight(i10);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f78721b.setItemActiveIndicatorMarginHorizontal(i10);
    }

    public void setItemActiveIndicatorShapeAppearance(C0388j c0388j) {
        this.f78721b.setItemActiveIndicatorShapeAppearance(c0388j);
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f78721b.setItemActiveIndicatorWidth(i10);
    }

    public void setItemBackground(Drawable drawable) {
        this.f78721b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        this.f78721b.setItemBackgroundRes(i10);
    }

    public void setItemIconSize(int i10) {
        this.f78721b.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f78721b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i10) {
        this.f78721b.setItemPaddingBottom(i10);
    }

    public void setItemPaddingTop(int i10) {
        this.f78721b.setItemPaddingTop(i10);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f78721b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f78721b.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f78721b.setItemTextAppearanceActiveBoldEnabled(z10);
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f78721b.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f78721b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        AbstractC23521g abstractC23521g = this.f78721b;
        if (abstractC23521g.getLabelVisibilityMode() != i10) {
            abstractC23521g.setLabelVisibilityMode(i10);
            this.f78722c.mo11214j(false);
        }
    }

    public void setOnItemReselectedListener(a aVar) {
        this.f78725f = aVar;
    }

    public void setOnItemSelectedListener(b bVar) {
        this.f78724e = bVar;
    }

    public void setSelectedItemId(int i10) {
        C23520f c23520f = this.f78720a;
        MenuItem menuItemFindItem = c23520f.findItem(i10);
        if (menuItemFindItem == null || c23520f.m11249q(menuItemFindItem, this.f78722c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
