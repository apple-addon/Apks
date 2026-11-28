package p424uf;

import N5.b0;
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
import androidx.appcompat.view.menu.k;
import com.apple.android.music.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.WeakHashMap;
import p289o.g;
import p330q.X;
import p365rf.x;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f76964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f76965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f76966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f76967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f76968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f76969f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(MenuItem menuItem);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean a(MenuItem menuItem);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends G2.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bundle f76970c;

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
            this.f76970c = parcel.readBundle(classLoader == null ? c.class.getClassLoader() : classLoader);
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f76970c);
        }
    }

    public j(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_Design_BottomNavigationView), attributeSet, i10);
        h hVar = new h();
        hVar.f76959b = false;
        this.f76966c = hVar;
        Context context2 = getContext();
        X xE = x.e(context2, attributeSet, We.a.f25015K, i10, R.style.Widget_Design_BottomNavigationView, 12, 10);
        f fVar = new f(context2, getClass(), getMaxItemCount());
        this.f76964a = fVar;
        p061cf.b bVar = new p061cf.b(context2);
        this.f76965b = bVar;
        hVar.f76958a = bVar;
        hVar.f76960c = 1;
        bVar.setPresenter(hVar);
        fVar.b(hVar, fVar.f29429a);
        getContext();
        hVar.f76958a.f76953j0 = fVar;
        TypedArray typedArray = xE.f68786b;
        if (typedArray.hasValue(6)) {
            bVar.setIconTintList(xE.a(6));
        } else {
            bVar.setIconTintList(bVar.c());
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
            setItemTextColor(xE.a(13));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListA = p284nf.a.a(background);
        if (background == null || colorStateListA != null) {
            Bf.g gVar = new Bf.g(Bf.j.c(context2, attributeSet, i10, R.style.Widget_Design_BottomNavigationView).a());
            if (colorStateListA != null) {
                gVar.m(colorStateListA);
            }
            gVar.k(context2);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            setBackground(gVar);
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
        getBackground().mutate().setTintList(p480xf.c.b(context2, xE, 1));
        setLabelVisibilityMode(typedArray.getInteger(14, -1));
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            bVar.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(p480xf.c.b(context2, xE, 9));
        }
        int resourceId2 = typedArray.getResourceId(3, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, We.a.f25014J);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(p480xf.c.a(context2, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(Bf.j.a(context2, typedArrayObtainStyledAttributes.getResourceId(4, 0), 0).a());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(15)) {
            int resourceId3 = typedArray.getResourceId(15, 0);
            hVar.f76959b = true;
            getMenuInflater().inflate(resourceId3, fVar);
            hVar.f76959b = false;
            hVar.j(true);
        }
        xE.g();
        addView(bVar);
        fVar.f29433e = new i((BottomNavigationView) this);
    }

    private MenuInflater getMenuInflater() {
        if (this.f76967d == null) {
            this.f76967d = new g(getContext());
        }
        return this.f76967d;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f76965b.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f76965b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f76965b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f76965b.getItemActiveIndicatorMarginHorizontal();
    }

    public Bf.j getItemActiveIndicatorShapeAppearance() {
        return this.f76965b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f76965b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f76965b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f76965b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f76965b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f76965b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f76965b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f76965b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f76965b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f76965b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f76965b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f76965b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f76965b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f76964a;
    }

    public k getMenuView() {
        return this.f76965b;
    }

    public h getPresenter() {
        return this.f76966c;
    }

    public int getSelectedItemId() {
        return this.f76965b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0.l(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f4542a);
        this.f76964a.t(cVar.f76970c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        cVar.f76970c = bundle;
        this.f76964a.v(bundle);
        return cVar;
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f76965b.setActiveIndicatorLabelPadding(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        b0.j(this, f10);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f76965b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f76965b.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f76965b.setItemActiveIndicatorHeight(i10);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f76965b.setItemActiveIndicatorMarginHorizontal(i10);
    }

    public void setItemActiveIndicatorShapeAppearance(Bf.j jVar) {
        this.f76965b.setItemActiveIndicatorShapeAppearance(jVar);
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f76965b.setItemActiveIndicatorWidth(i10);
    }

    public void setItemBackground(Drawable drawable) {
        this.f76965b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        this.f76965b.setItemBackgroundRes(i10);
    }

    public void setItemIconSize(int i10) {
        this.f76965b.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f76965b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i10) {
        this.f76965b.setItemPaddingBottom(i10);
    }

    public void setItemPaddingTop(int i10) {
        this.f76965b.setItemPaddingTop(i10);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f76965b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f76965b.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f76965b.setItemTextAppearanceActiveBoldEnabled(z10);
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f76965b.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f76965b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        g gVar = this.f76965b;
        if (gVar.getLabelVisibilityMode() != i10) {
            gVar.setLabelVisibilityMode(i10);
            this.f76966c.j(false);
        }
    }

    public void setOnItemReselectedListener(a aVar) {
        this.f76969f = aVar;
    }

    public void setOnItemSelectedListener(b bVar) {
        this.f76968e = bVar;
    }

    public void setSelectedItemId(int i10) {
        f fVar = this.f76964a;
        MenuItem menuItemFindItem = fVar.findItem(i10);
        if (menuItemFindItem == null || fVar.q(menuItemFindItem, this.f76966c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
