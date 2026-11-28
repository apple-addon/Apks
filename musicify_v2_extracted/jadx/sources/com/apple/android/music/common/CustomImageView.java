package com.apple.android.music.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.common.views.C3533c0;
import com.apple.android.music.common.views.C3537e0;
import com.apple.android.music.common.views.InterfaceC3539f0;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Iterator;
import p330q.C5736o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomImageView extends C5736o implements InterfaceC3539f0.a, InterfaceC3450b {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public C3533c0 f40405H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p101eb.a f40406L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C3537e0 f40407M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public ArrayList f40408Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f40409T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f40410U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f40411V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public L8.a f40412W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f40413a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f40414b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public InterfaceC3539f0.a f40415c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f40416d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public i7.k.a f40417d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f40418e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public a f40419e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f40420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f40421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public L8.a f40422h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f40423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f40424k;
    public final PorterDuffColorFilter l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f40425x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f40426y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f40427a;

        public a(d dVar) {
            this.f40427a = dVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            CustomImageView customImageView = CustomImageView.this;
            ViewTreeObserver viewTreeObserver = customImageView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            customImageView.f40419e0 = null;
            customImageView.setTranslationStyleInternal(this.f40427a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40429a;

        static {
            int[] iArr = new int[d.values().length];
            f40429a = iArr;
            try {
                iArr[d.POSITIVE_Y_BY_VIEW_HEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends p037bd.b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f40430k;

        public c(CustomImageView customImageView) {
            super(customImageView);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p037bd.f, p037bd.i
        public final void d(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            j(bitmap);
            if (bitmap instanceof Animatable) {
                Animatable animatable = (Animatable) bitmap;
                this.f35881j = animatable;
                animatable.start();
            } else {
                this.f35881j = null;
            }
            InterfaceC3539f0.a aVar = CustomImageView.this.f40415c0;
            if (aVar != null) {
                aVar.d(bitmap);
            }
        }

        @Override // p037bd.f, p037bd.k, p037bd.a, p037bd.i
        public final void g(Drawable drawable) {
            super.g(drawable);
            CustomImageView customImageView = CustomImageView.this;
            C3533c0 c3533c0 = customImageView.f40405H;
            if (c3533c0 != null) {
                c3533c0.e();
            }
            customImageView.setBitmap(null);
            customImageView.l();
        }

        @Override // p037bd.f, p037bd.a, p037bd.i
        public void i(Drawable drawable) {
            CustomImageView customImageView = CustomImageView.this;
            if (drawable != null) {
                customImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            } else if (this.f40430k) {
                customImageView.setVisibility(8);
            }
            customImageView.e();
            super.i(drawable);
        }

        @Override // p037bd.b, p037bd.f
        /* JADX INFO: renamed from: l */
        public void j(Bitmap bitmap) {
            CustomImageView.this.setBitmap(bitmap);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d POSITIVE_Y_BY_VIEW_HEIGHT;

        static {
            d dVar = new d("POSITIVE_Y_BY_VIEW_HEIGHT", 0);
            POSITIVE_Y_BY_VIEW_HEIGHT = dVar;
            $VALUES = new d[]{dVar};
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    public CustomImageView(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            super.setImageDrawable(null);
            return;
        }
        if (!this.f40421g) {
            super.setImageDrawable(new BitmapDrawable(getResources(), bitmap));
            return;
        }
        L8.a aVar = this.f40422h;
        if (aVar == null) {
            L8.a aVar2 = new L8.a(bitmap, getResources(), this.f40423j);
            this.f40422h = aVar2;
            float f10 = this.f40414b0;
            if (f10 > 0.0f && !aVar2.f11637k) {
                aVar2.f11636j = f10;
                aVar2.invalidateSelf();
            }
        } else {
            boolean z10 = this.f40423j;
            if (aVar.f11637k != z10) {
                aVar.f11637k = z10;
                if (z10) {
                    aVar.f11636j = Math.min(aVar.f11629c, aVar.f11630d) / 2.0f;
                } else {
                    aVar.f11636j = aVar.f11635i;
                }
                aVar.invalidateSelf();
            }
            L8.a aVar3 = this.f40422h;
            aVar3.getClass();
            aVar3.a(bitmap);
        }
        this.f40422h.f11634h.setColor(this.f40410U);
        super.setImageDrawable(this.f40422h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTranslationStyleInternal(d dVar) {
        if (b.f40429a[dVar.ordinal()] != 1) {
            return;
        }
        setTranslationY(getHeight());
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void c() {
        InterfaceC3539f0.a aVar = this.f40415c0;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void d(Bitmap bitmap) {
        setBitmap(bitmap);
        InterfaceC3539f0.a aVar = this.f40415c0;
        if (aVar != null) {
            aVar.d(bitmap);
        }
    }

    @Override // p330q.C5736o, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (getDrawable() != null) {
            if (!isPressed() || this.f40426y) {
                getDrawable().clearColorFilter();
            } else {
                getDrawable().setColorFilter(this.l);
            }
        }
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void e() {
        Drawable drawable;
        if (this.f40409T == 0 || !this.f40411V || (drawable = getContext().getDrawable(this.f40409T)) == null) {
            return;
        }
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (this.f40421g) {
                L8.a aVar = this.f40412W;
                if (aVar == null) {
                    L8.a aVar2 = new L8.a(bitmap, getResources(), this.f40423j);
                    this.f40412W = aVar2;
                    float f10 = this.f40414b0;
                    if (f10 > 0.0f && !aVar2.f11637k) {
                        aVar2.f11636j = f10;
                        aVar2.invalidateSelf();
                    }
                } else {
                    aVar.a(bitmap);
                }
                this.f40412W.f11634h.setColor(this.f40410U);
                setBackgroundDrawable(this.f40412W);
            } else {
                setBackgroundDrawable(new BitmapDrawable(getResources(), bitmap));
            }
        } else {
            setBackgroundDrawable(drawable);
        }
        this.f40411V = false;
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void f(p015ad.h hVar, p199j7.a aVar, String str, String str2) {
        i7.e.c cVar = new i7.e.c(str, this, this.f40424k);
        cVar.f59703d = hVar;
        cVar.f59704e = aVar;
        cVar.f59709j = str2;
        p179i7.e.f(cVar);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void g(p015ad.h hVar, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            e();
            return;
        }
        int i10 = 0;
        for (String str : strArr) {
            if (str != null) {
                i10++;
            }
        }
        l();
        if (i10 < 4) {
            h(hVar, null, strArr[0]);
        } else {
            p179i7.e.d(this, new H(this, hVar, strArr));
        }
    }

    public int getBackgroundColor() {
        return this.f40413a0;
    }

    public InterfaceC3539f0 getFourUpLayer() {
        if (this.f40405H == null) {
            this.f40405H = new C3533c0(this);
        }
        return this.f40405H;
    }

    public c getImageViewTarget() {
        if (this.f40424k == null) {
            this.f40424k = new c(this);
        }
        return this.f40424k;
    }

    public float getRadius() {
        L8.a aVar = this.f40422h;
        if (aVar != null) {
            return aVar.f11636j;
        }
        return 0.0f;
    }

    public float getRoundedCornerRadius() {
        return this.f40414b0;
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void h(p015ad.h hVar, p199j7.a aVar, String str) {
        i7.e.c cVar = new i7.e.c(str, this, this.f40424k);
        cVar.f59703d = hVar;
        cVar.f59704e = aVar;
        p179i7.e.f(cVar);
    }

    public final void k() {
        if (getContext() != null) {
            com.bumptech.glide.c.d(getContext()).n(getImageViewTarget());
            ((C3533c0) getFourUpLayer()).e();
            C3537e0 c3537e0 = this.f40407M;
            if (c3537e0 != null) {
                this.f40408Q.remove(c3537e0);
                this.f40407M = null;
            }
            p179i7.k.a(this);
            this.f40417d0 = null;
        }
    }

    public final void l() {
        if (this.f40420f) {
            Drawable drawableMutate = getContext().getDrawable(this.f40423j ? R.drawable.artwork_background_circle : R.drawable.artwork_background_rectangle).mutate();
            this.f40418e = drawableMutate;
            if (drawableMutate instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
                gradientDrawable.setColor(this.f40413a0);
                float f10 = this.f40414b0;
                if (f10 > 0.0f) {
                    gradientDrawable.setCornerRadius(f10);
                }
            }
            setBackground(this.f40418e);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f40417d0 != null) {
            Object tag = getTag(R.id.view_resize_watcher);
            if (tag instanceof p179i7.k) {
                p179i7.k kVar = (p179i7.k) tag;
                if (kVar.f59720b == null) {
                    kVar.f59720b = this.f40417d0;
                }
            }
            this.f40417d0 = null;
        }
        if (this.f40408Q == null) {
            this.f40408Q = new ArrayList();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c imageViewTarget = getImageViewTarget();
        if (imageViewTarget.f35887d == null) {
            imageViewTarget.f35887d = new p037bd.j(imageViewTarget);
            imageViewTarget.c();
        }
        i7.k.a aVarA = p179i7.k.a(this);
        if (aVarA != null && ((i7.e.b) aVarA).f59698a) {
            this.f40417d0 = aVarA;
        }
        if (this.f40419e0 != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.f40419e0);
            }
            this.f40419e0 = null;
        }
        C3533c0 c3533c0 = this.f40405H;
        if (c3533c0 != null) {
            c3533c0.e();
            this.f40405H = null;
        }
        if (this.f40406L != null) {
            this.f40406L = null;
        }
        if (this.f40407M != null) {
            this.f40407M = null;
        }
        ArrayList arrayList = this.f40408Q;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f40415c0 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Drawable drawable = getDrawable();
        if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && bitmap.isRecycled()) {
            return;
        }
        super.onDraw(canvas);
        for (InterfaceC3539f0 interfaceC3539f0 : this.f40408Q) {
            if (interfaceC3539f0.c()) {
                interfaceC3539f0.a(canvas);
            }
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        Iterator it = this.f40408Q.iterator();
        while (it.hasNext()) {
            ((InterfaceC3539f0) it.next()).d(getWidth(), getHeight());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (!this.f40425x) {
            super.onMeasure(i10, i11);
        } else {
            Pair pairA = W7.e.a(this.f40416d, i10, i11);
            super.onMeasure(((Integer) pairA.first).intValue(), ((Integer) pairA.second).intValue());
        }
    }

    public void setAspectRatio(float f10) {
        if (f10 > 0.0f) {
            float f11 = this.f40416d;
            if (f10 > f11 || f10 < f11) {
                this.f40416d = f10;
                setBottom(0);
                requestLayout();
            }
        }
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setBackgroundColor(String str) {
        this.f40413a0 = com.apple.android.music.utils.F.o(str);
        if (this.f40418e != null) {
            l();
        }
    }

    public void setBadgeContentItem(CollectionItemView collectionItemView) {
        if (this.f40406L == null) {
            p101eb.a aVar = new p101eb.a(this);
            this.f40406L = aVar;
            this.f40408Q.add(aVar);
        }
        this.f40406L.e(getWidth(), getHeight(), getContext(), collectionItemView);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setCircularImage(boolean z10) {
        if (z10 && this.f40416d == 1.0f) {
            this.f40423j = true;
            if (this.f40418e != null) {
                l();
            }
        } else {
            this.f40423j = false;
        }
        invalidate();
    }

    public void setDefaultBackgroundVisible(boolean z10) {
        this.f40420f = z10;
        Drawable background = getBackground();
        if (z10) {
            if (background != this.f40418e) {
                l();
            }
        } else {
            if (background == null || background != this.f40418e) {
                return;
            }
            setBackground(null);
        }
    }

    public void setExtraImageLoadCallback(InterfaceC3539f0.a aVar) {
        this.f40415c0 = aVar;
    }

    public void setGradientMask(boolean z10) {
        if (z10 && this.f40407M == null) {
            C3537e0 c3537e0 = new C3537e0(this);
            this.f40407M = c3537e0;
            Context context = getContext();
            getWidth();
            getHeight();
            c3537e0.f42582f = context.getResources().getDimensionPixelSize(R.dimen.artist_image_gradient_height);
            this.f40408Q.add(0, this.f40407M);
        }
    }

    @Override // p330q.C5736o, android.widget.ImageView, com.apple.android.music.common.InterfaceC3450b
    public void setImageDrawable(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            setBitmap(((BitmapDrawable) drawable).getBitmap());
        } else {
            super.setImageDrawable(drawable);
        }
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setPlaceholderId(int i10) {
        if (this.f40409T != i10) {
            this.f40409T = i10;
            this.f40411V = true;
        }
    }

    public void setSmallBadgeSize(boolean z10) {
        p101eb.a aVar = this.f40406L;
        if (aVar != null) {
            aVar.f57203d = aVar.f57207h.getResources().getDimensionPixelSize(R.dimen.social_badge_small_size);
            aVar.f57205f = aVar.f57207h.getResources().getDimensionPixelSize(R.dimen.social_badge_small_space);
            aVar.f57204e = aVar.f57207h.getResources().getDimensionPixelSize(R.dimen.smaller_margin_4) + aVar.f57203d;
            CollectionItemView collectionItemView = aVar.f57208i;
            if (collectionItemView != null) {
                aVar.f(collectionItemView);
            }
        }
    }

    public void setSuppressClickState(boolean z10) {
        this.f40426y = z10;
    }

    public void setTranslationStyle(d dVar) {
        if (getWidth() != 0 && getHeight() != 0) {
            setTranslationStyleInternal(dVar);
            return;
        }
        if (this.f40419e0 != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.f40419e0);
            }
            this.f40419e0 = null;
        }
        this.f40419e0 = new a(dVar);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f40419e0);
    }

    public CustomImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40416d = 1.0f;
        this.f40421g = true;
        this.f40423j = false;
        this.f40425x = true;
        this.f40411V = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.apple.android.music.P0.f38141e, i10, 0);
        this.f40416d = typedArrayObtainStyledAttributes.getFloat(0, 1.0f);
        this.f40425x = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.f40426y = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.f40423j = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f40421g = z10;
        this.f40414b0 = typedArrayObtainStyledAttributes.getDimension(7, -1.0f);
        this.f40410U = typedArrayObtainStyledAttributes.getColor(8, context.getColor(R.color.rounded_image_stroke_color));
        this.l = new PorterDuffColorFilter(getResources().getColor(R.color.selector_tint_color), PorterDuff.Mode.SRC_ATOP);
        this.f40409T = typedArrayObtainStyledAttributes.getInteger(4, 0);
        this.f40424k = getImageViewTarget();
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.f40424k.f40430k = true;
        }
        this.f40408Q = new ArrayList();
        this.f40413a0 = getResources().getColor(R.color.artwork_background_color);
        this.f40420f = true;
        typedArrayObtainStyledAttributes.recycle();
        if (getBackground() == null && z10) {
            l();
        }
    }
}
