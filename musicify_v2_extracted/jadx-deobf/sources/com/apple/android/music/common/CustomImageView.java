package com.apple.android.music.common;

import ad.C8488h;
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
import bd.C9943b;
import bd.ViewOnAttachStateChangeListenerC9951j;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.apple.android.music.common.views.C12126c0;
import com.apple.android.music.common.views.C12130e0;
import com.apple.android.music.common.views.InterfaceC12132f0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15493F;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import java.util.ArrayList;
import java.util.Iterator;
import p241L8.C3480a;
import p465W7.C7423e;
import p621eb.C18265a;
import p689i7.C19120e;
import p689i7.ViewTreeObserverOnPreDrawListenerC19126k;
import p709j7.EnumC19326a;
import p821q.C21717o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomImageView extends C21717o implements InterfaceC12132f0.a, InterfaceC11819b {

    /* JADX INFO: renamed from: H */
    public C12126c0 f41588H;

    /* JADX INFO: renamed from: L */
    public C18265a f41589L;

    /* JADX INFO: renamed from: M */
    public C12130e0 f41590M;

    /* JADX INFO: renamed from: Q */
    public ArrayList f41591Q;

    /* JADX INFO: renamed from: T */
    public int f41592T;

    /* JADX INFO: renamed from: U */
    public final int f41593U;

    /* JADX INFO: renamed from: V */
    public boolean f41594V;

    /* JADX INFO: renamed from: W */
    public C3480a f41595W;

    /* JADX INFO: renamed from: a0 */
    public int f41596a0;

    /* JADX INFO: renamed from: b0 */
    public final float f41597b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC12132f0.a f41598c0;

    /* JADX INFO: renamed from: d */
    public float f41599d;

    /* JADX INFO: renamed from: d0 */
    public ViewTreeObserverOnPreDrawListenerC19126k.a f41600d0;

    /* JADX INFO: renamed from: e */
    public Drawable f41601e;

    /* JADX INFO: renamed from: e0 */
    public ViewTreeObserverOnGlobalLayoutListenerC11492a f41602e0;

    /* JADX INFO: renamed from: f */
    public boolean f41603f;

    /* JADX INFO: renamed from: g */
    public final boolean f41604g;

    /* JADX INFO: renamed from: h */
    public C3480a f41605h;

    /* JADX INFO: renamed from: j */
    public boolean f41606j;

    /* JADX INFO: renamed from: k */
    public C11494c f41607k;

    /* JADX INFO: renamed from: l */
    public final PorterDuffColorFilter f41608l;

    /* JADX INFO: renamed from: x */
    public final boolean f41609x;

    /* JADX INFO: renamed from: y */
    public boolean f41610y;

    /* JADX INFO: renamed from: com.apple.android.music.common.CustomImageView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewTreeObserverOnGlobalLayoutListenerC11492a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EnumC11495d f41611a;

        public ViewTreeObserverOnGlobalLayoutListenerC11492a(EnumC11495d enumC11495d) {
            this.f41611a = enumC11495d;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            CustomImageView customImageView = CustomImageView.this;
            ViewTreeObserver viewTreeObserver = customImageView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            customImageView.f41602e0 = null;
            customImageView.setTranslationStyleInternal(this.f41611a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.CustomImageView$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C11493b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41613a;

        static {
            int[] iArr = new int[EnumC11495d.values().length];
            f41613a = iArr;
            try {
                iArr[EnumC11495d.POSITIVE_Y_BY_VIEW_HEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.CustomImageView$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C11494c extends C9943b {

        /* JADX INFO: renamed from: k */
        public boolean f41614k;

        public C11494c(CustomImageView customImageView) {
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
        @Override // bd.AbstractC9947f, bd.InterfaceC9950i
        /* JADX INFO: renamed from: d */
        public final void mo9651d(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            mo14198j(bitmap);
            if (bitmap instanceof Animatable) {
                Animatable animatable = (Animatable) bitmap;
                this.f36436j = animatable;
                animatable.start();
            } else {
                this.f36436j = null;
            }
            InterfaceC12132f0.a aVar = CustomImageView.this.f41598c0;
            if (aVar != null) {
                aVar.mo15764d(bitmap);
            }
        }

        @Override // bd.AbstractC9947f, bd.AbstractC9952k, bd.AbstractC9942a, bd.InterfaceC9950i
        /* JADX INFO: renamed from: g */
        public final void mo9652g(Drawable drawable) {
            super.mo9652g(drawable);
            CustomImageView customImageView = CustomImageView.this;
            C12126c0 c12126c0 = customImageView.f41588H;
            if (c12126c0 != null) {
                c12126c0.m16194e();
            }
            customImageView.setBitmap(null);
            customImageView.m15766l();
        }

        @Override // bd.AbstractC9947f, bd.AbstractC9942a, bd.InterfaceC9950i
        /* JADX INFO: renamed from: i */
        public void mo11001i(Drawable drawable) {
            CustomImageView customImageView = CustomImageView.this;
            if (drawable != null) {
                customImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            } else if (this.f41614k) {
                customImageView.setVisibility(8);
            }
            customImageView.mo15757e();
            super.mo11001i(drawable);
        }

        @Override // bd.C9943b, bd.AbstractC9947f
        /* JADX INFO: renamed from: l */
        public void mo14198j(Bitmap bitmap) {
            CustomImageView.this.setBitmap(bitmap);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.CustomImageView$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC11495d {
        private static final /* synthetic */ EnumC11495d[] $VALUES;
        public static final EnumC11495d POSITIVE_Y_BY_VIEW_HEIGHT;

        static {
            EnumC11495d enumC11495d = new EnumC11495d("POSITIVE_Y_BY_VIEW_HEIGHT", 0);
            POSITIVE_Y_BY_VIEW_HEIGHT = enumC11495d;
            $VALUES = new EnumC11495d[]{enumC11495d};
        }

        public EnumC11495d() {
            throw null;
        }

        public static EnumC11495d valueOf(String str) {
            return (EnumC11495d) Enum.valueOf(EnumC11495d.class, str);
        }

        public static EnumC11495d[] values() {
            return (EnumC11495d[]) $VALUES.clone();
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
        if (!this.f41604g) {
            super.setImageDrawable(new BitmapDrawable(getResources(), bitmap));
            return;
        }
        C3480a c3480a = this.f41605h;
        if (c3480a == null) {
            C3480a c3480a2 = new C3480a(bitmap, getResources(), this.f41606j);
            this.f41605h = c3480a2;
            float f10 = this.f41597b0;
            if (f10 > 0.0f && !c3480a2.f11771k) {
                c3480a2.f11770j = f10;
                c3480a2.invalidateSelf();
            }
        } else {
            boolean z10 = this.f41606j;
            if (c3480a.f11771k != z10) {
                c3480a.f11771k = z10;
                if (z10) {
                    c3480a.f11770j = Math.min(c3480a.f11763c, c3480a.f11764d) / 2.0f;
                } else {
                    c3480a.f11770j = c3480a.f11769i;
                }
                c3480a.invalidateSelf();
            }
            C3480a c3480a3 = this.f41605h;
            c3480a3.getClass();
            c3480a3.m5407a(bitmap);
        }
        this.f41605h.f11768h.setColor(this.f41593U);
        super.setImageDrawable(this.f41605h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTranslationStyleInternal(EnumC11495d enumC11495d) {
        if (C11493b.f41613a[enumC11495d.ordinal()] != 1) {
            return;
        }
        setTranslationY(getHeight());
    }

    @Override // com.apple.android.music.common.views.InterfaceC12132f0.a
    /* JADX INFO: renamed from: c */
    public final void mo15763c() {
        InterfaceC12132f0.a aVar = this.f41598c0;
        if (aVar != null) {
            aVar.mo15763c();
        }
    }

    @Override // com.apple.android.music.common.views.InterfaceC12132f0.a
    /* JADX INFO: renamed from: d */
    public final void mo15764d(Bitmap bitmap) {
        setBitmap(bitmap);
        InterfaceC12132f0.a aVar = this.f41598c0;
        if (aVar != null) {
            aVar.mo15764d(bitmap);
        }
    }

    @Override // p821q.C21717o, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (getDrawable() != null) {
            if (!isPressed() || this.f41610y) {
                getDrawable().clearColorFilter();
            } else {
                getDrawable().setColorFilter(this.f41608l);
            }
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: e */
    public final void mo15757e() {
        Drawable drawable;
        if (this.f41592T == 0 || !this.f41594V || (drawable = getContext().getDrawable(this.f41592T)) == null) {
            return;
        }
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (this.f41604g) {
                C3480a c3480a = this.f41595W;
                if (c3480a == null) {
                    C3480a c3480a2 = new C3480a(bitmap, getResources(), this.f41606j);
                    this.f41595W = c3480a2;
                    float f10 = this.f41597b0;
                    if (f10 > 0.0f && !c3480a2.f11771k) {
                        c3480a2.f11770j = f10;
                        c3480a2.invalidateSelf();
                    }
                } else {
                    c3480a.m5407a(bitmap);
                }
                this.f41595W.f11768h.setColor(this.f41593U);
                setBackgroundDrawable(this.f41595W);
            } else {
                setBackgroundDrawable(new BitmapDrawable(getResources(), bitmap));
            }
        } else {
            setBackgroundDrawable(drawable);
        }
        this.f41594V = false;
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: f */
    public final void mo15758f(C8488h c8488h, EnumC19326a enumC19326a, String str, String str2) {
        C19120e.c cVar = new C19120e.c(str, this, this.f41607k);
        cVar.f61271d = c8488h;
        cVar.f61272e = enumC19326a;
        cVar.f61277j = str2;
        C19120e.m25345f(cVar);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: g */
    public final void mo15759g(C8488h c8488h, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            mo15757e();
            return;
        }
        int i10 = 0;
        for (String str : strArr) {
            if (str != null) {
                i10++;
            }
        }
        m15766l();
        if (i10 < 4) {
            mo15760h(c8488h, null, strArr[0]);
        } else {
            C19120e.m25343d(this, new C11504H(this, c8488h, strArr));
        }
    }

    public int getBackgroundColor() {
        return this.f41596a0;
    }

    public InterfaceC12132f0 getFourUpLayer() {
        if (this.f41588H == null) {
            this.f41588H = new C12126c0(this);
        }
        return this.f41588H;
    }

    public C11494c getImageViewTarget() {
        if (this.f41607k == null) {
            this.f41607k = new C11494c(this);
        }
        return this.f41607k;
    }

    public float getRadius() {
        C3480a c3480a = this.f41605h;
        if (c3480a != null) {
            return c3480a.f11770j;
        }
        return 0.0f;
    }

    public float getRoundedCornerRadius() {
        return this.f41597b0;
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: h */
    public final void mo15760h(C8488h c8488h, EnumC19326a enumC19326a, String str) {
        C19120e.c cVar = new C19120e.c(str, this, this.f41607k);
        cVar.f61271d = c8488h;
        cVar.f61272e = enumC19326a;
        C19120e.m25345f(cVar);
    }

    /* JADX INFO: renamed from: k */
    public final void m15765k() {
        if (getContext() != null) {
            ComponentCallbacks2C16267c.m20094d(getContext()).m20112n(getImageViewTarget());
            ((C12126c0) getFourUpLayer()).m16194e();
            C12130e0 c12130e0 = this.f41590M;
            if (c12130e0 != null) {
                this.f41591Q.remove(c12130e0);
                this.f41590M = null;
            }
            ViewTreeObserverOnPreDrawListenerC19126k.m25370a(this);
            this.f41600d0 = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m15766l() {
        if (this.f41603f) {
            Drawable drawableMutate = getContext().getDrawable(this.f41606j ? R.drawable.artwork_background_circle : R.drawable.artwork_background_rectangle).mutate();
            this.f41601e = drawableMutate;
            if (drawableMutate instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
                gradientDrawable.setColor(this.f41596a0);
                float f10 = this.f41597b0;
                if (f10 > 0.0f) {
                    gradientDrawable.setCornerRadius(f10);
                }
            }
            setBackground(this.f41601e);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f41600d0 != null) {
            Object tag = getTag(R.id.view_resize_watcher);
            if (tag instanceof ViewTreeObserverOnPreDrawListenerC19126k) {
                ViewTreeObserverOnPreDrawListenerC19126k viewTreeObserverOnPreDrawListenerC19126k = (ViewTreeObserverOnPreDrawListenerC19126k) tag;
                if (viewTreeObserverOnPreDrawListenerC19126k.f61288b == null) {
                    viewTreeObserverOnPreDrawListenerC19126k.f61288b = this.f41600d0;
                }
            }
            this.f41600d0 = null;
        }
        if (this.f41591Q == null) {
            this.f41591Q = new ArrayList();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C11494c imageViewTarget = getImageViewTarget();
        if (imageViewTarget.f36442d == null) {
            imageViewTarget.f36442d = new ViewOnAttachStateChangeListenerC9951j(imageViewTarget);
            imageViewTarget.m14201c();
        }
        ViewTreeObserverOnPreDrawListenerC19126k.a aVarM25370a = ViewTreeObserverOnPreDrawListenerC19126k.m25370a(this);
        if (aVarM25370a != null && ((C19120e.b) aVarM25370a).f61266a) {
            this.f41600d0 = aVarM25370a;
        }
        if (this.f41602e0 != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.f41602e0);
            }
            this.f41602e0 = null;
        }
        C12126c0 c12126c0 = this.f41588H;
        if (c12126c0 != null) {
            c12126c0.m16194e();
            this.f41588H = null;
        }
        if (this.f41589L != null) {
            this.f41589L = null;
        }
        if (this.f41590M != null) {
            this.f41590M = null;
        }
        ArrayList arrayList = this.f41591Q;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f41598c0 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Drawable drawable = getDrawable();
        if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && bitmap.isRecycled()) {
            return;
        }
        super.onDraw(canvas);
        for (InterfaceC12132f0 interfaceC12132f0 : this.f41591Q) {
            if (interfaceC12132f0.mo16152c()) {
                interfaceC12132f0.mo16150a(canvas);
            }
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        Iterator it = this.f41591Q.iterator();
        while (it.hasNext()) {
            ((InterfaceC12132f0) it.next()).mo16153d(getWidth(), getHeight());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (!this.f41609x) {
            super.onMeasure(i10, i11);
        } else {
            Pair pairM9872a = C7423e.m9872a(this.f41599d, i10, i11);
            super.onMeasure(((Integer) pairM9872a.first).intValue(), ((Integer) pairM9872a.second).intValue());
        }
    }

    public void setAspectRatio(float f10) {
        if (f10 > 0.0f) {
            float f11 = this.f41599d;
            if (f10 > f11 || f10 < f11) {
                this.f41599d = f10;
                setBottom(0);
                requestLayout();
            }
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setBackgroundColor(String str) {
        this.f41596a0 = C15493F.m19335o(str);
        if (this.f41601e != null) {
            m15766l();
        }
    }

    public void setBadgeContentItem(CollectionItemView collectionItemView) {
        if (this.f41589L == null) {
            C18265a c18265a = new C18265a(this);
            this.f41589L = c18265a;
            this.f41591Q.add(c18265a);
        }
        this.f41589L.m24266e(getWidth(), getHeight(), getContext(), collectionItemView);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setCircularImage(boolean z10) {
        if (z10 && this.f41599d == 1.0f) {
            this.f41606j = true;
            if (this.f41601e != null) {
                m15766l();
            }
        } else {
            this.f41606j = false;
        }
        invalidate();
    }

    public void setDefaultBackgroundVisible(boolean z10) {
        this.f41603f = z10;
        Drawable background = getBackground();
        if (z10) {
            if (background != this.f41601e) {
                m15766l();
            }
        } else {
            if (background == null || background != this.f41601e) {
                return;
            }
            setBackground(null);
        }
    }

    public void setExtraImageLoadCallback(InterfaceC12132f0.a aVar) {
        this.f41598c0 = aVar;
    }

    public void setGradientMask(boolean z10) {
        if (z10 && this.f41590M == null) {
            C12130e0 c12130e0 = new C12130e0(this);
            this.f41590M = c12130e0;
            Context context = getContext();
            getWidth();
            getHeight();
            c12130e0.f43788f = context.getResources().getDimensionPixelSize(R.dimen.artist_image_gradient_height);
            this.f41591Q.add(0, this.f41590M);
        }
    }

    @Override // p821q.C21717o, android.widget.ImageView, com.apple.android.music.common.InterfaceC11819b
    public void setImageDrawable(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            setBitmap(((BitmapDrawable) drawable).getBitmap());
        } else {
            super.setImageDrawable(drawable);
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setPlaceholderId(int i10) {
        if (this.f41592T != i10) {
            this.f41592T = i10;
            this.f41594V = true;
        }
    }

    public void setSmallBadgeSize(boolean z10) {
        C18265a c18265a = this.f41589L;
        if (c18265a != null) {
            c18265a.f58719d = c18265a.f58723h.getResources().getDimensionPixelSize(R.dimen.social_badge_small_size);
            c18265a.f58721f = c18265a.f58723h.getResources().getDimensionPixelSize(R.dimen.social_badge_small_space);
            c18265a.f58720e = c18265a.f58723h.getResources().getDimensionPixelSize(R.dimen.smaller_margin_4) + c18265a.f58719d;
            CollectionItemView collectionItemView = c18265a.f58724i;
            if (collectionItemView != null) {
                c18265a.m24267f(collectionItemView);
            }
        }
    }

    public void setSuppressClickState(boolean z10) {
        this.f41610y = z10;
    }

    public void setTranslationStyle(EnumC11495d enumC11495d) {
        if (getWidth() != 0 && getHeight() != 0) {
            setTranslationStyleInternal(enumC11495d);
            return;
        }
        if (this.f41602e0 != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.f41602e0);
            }
            this.f41602e0 = null;
        }
        this.f41602e0 = new ViewTreeObserverOnGlobalLayoutListenerC11492a(enumC11495d);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f41602e0);
    }

    public CustomImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41599d = 1.0f;
        this.f41604g = true;
        this.f41606j = false;
        this.f41609x = true;
        this.f41594V = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C10587P0.f38766e, i10, 0);
        this.f41599d = typedArrayObtainStyledAttributes.getFloat(0, 1.0f);
        this.f41609x = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.f41610y = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.f41606j = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f41604g = z10;
        this.f41597b0 = typedArrayObtainStyledAttributes.getDimension(7, -1.0f);
        this.f41593U = typedArrayObtainStyledAttributes.getColor(8, context.getColor(R.color.rounded_image_stroke_color));
        this.f41608l = new PorterDuffColorFilter(getResources().getColor(R.color.selector_tint_color), PorterDuff.Mode.SRC_ATOP);
        this.f41592T = typedArrayObtainStyledAttributes.getInteger(4, 0);
        this.f41607k = getImageViewTarget();
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.f41607k.f41614k = true;
        }
        this.f41591Q = new ArrayList();
        this.f41596a0 = getResources().getColor(R.color.artwork_background_color);
        this.f41603f = true;
        typedArrayObtainStyledAttributes.recycle();
        if (getBackground() == null && z10) {
            m15766l();
        }
    }
}
