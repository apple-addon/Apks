package p451w5;

import F.C1093a;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p253m2.g;
import p253m2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f80261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f80262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f80263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<p451w5.c> f80264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f80265f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            d.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            d.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            d.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            d dVar = d.this;
            ArrayList arrayList = new ArrayList(dVar.f80264e);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((p451w5.c) arrayList.get(i10)).a(dVar);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            d dVar = d.this;
            ArrayList arrayList = new ArrayList(dVar.f80264e);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((p451w5.c) arrayList.get(i10)).b(dVar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f80268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AnimatorSet f80269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<Animator> f80270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C1093a<Animator, String> f80271d;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public d(Context context) {
        this.f80263d = null;
        this.f80264e = null;
        this.f80265f = new a();
        this.f80262c = context;
        this.f80261b = new c();
    }

    public static d a(Context context, int i10) {
        d dVar = new d(context);
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal<TypedValue> threadLocal = g.f65057a;
        Drawable drawable = resources.getDrawable(i10, theme);
        dVar.f80273a = drawable;
        drawable.setCallback(dVar.f80265f);
        new C0862d(dVar.f80273a.getConstantState());
        return dVar;
    }

    @Override // p451w5.e, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    public final void b(p451w5.c cVar) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            if (cVar.f80260a == null) {
                cVar.f80260a = new p451w5.b(cVar);
            }
            animatedVectorDrawable.registerAnimationCallback(cVar.f80260a);
            return;
        }
        if (cVar == null) {
            return;
        }
        if (this.f80264e == null) {
            this.f80264e = new ArrayList<>();
        }
        if (this.f80264e.contains(cVar)) {
            return;
        }
        this.f80264e.add(cVar);
        if (this.f80263d == null) {
            this.f80263d = new b();
        }
        this.f80261b.f80269b.addListener(this.f80263d);
    }

    public final void c(p451w5.c cVar) {
        b bVar;
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            if (cVar.f80260a == null) {
                cVar.f80260a = new p451w5.b(cVar);
            }
            animatedVectorDrawable.unregisterAnimationCallback(cVar.f80260a);
        }
        ArrayList<p451w5.c> arrayList = this.f80264e;
        if (arrayList == null || cVar == null) {
            return;
        }
        arrayList.remove(cVar);
        if (this.f80264e.size() != 0 || (bVar = this.f80263d) == null) {
            return;
        }
        this.f80261b.f80269b.removeListener(bVar);
        this.f80263d = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        c cVar = this.f80261b;
        cVar.f80268a.draw(canvas);
        if (cVar.f80269b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getAlpha() : this.f80261b.f80268a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f80261b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getColorFilter() : this.f80261b.f80268a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f80273a != null) {
            return new C0862d(this.f80273a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f80261b.f80268a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f80261b.f80268a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getOpacity() : this.f80261b.f80268a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        c cVar;
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            cVar = this.f80261b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayE = i.e(resources, theme, attributeSet, p451w5.a.f80257e);
                    int resourceId = typedArrayE.getResourceId(0, 0);
                    if (resourceId != 0) {
                        f fVar = new f();
                        ThreadLocal<TypedValue> threadLocal = g.f65057a;
                        fVar.f80273a = resources.getDrawable(resourceId, theme);
                        new f.h(fVar.f80273a.getConstantState());
                        fVar.f80279f = false;
                        fVar.setCallback(this.f80265f);
                        f fVar2 = cVar.f80268a;
                        if (fVar2 != null) {
                            fVar2.setCallback(null);
                        }
                        cVar.f80268a = fVar;
                    }
                    typedArrayE.recycle();
                } else if (InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET.equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, p451w5.a.f80258f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f80262c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(cVar.f80268a.f80275b.f80323b.f80321o.get(string));
                        if (cVar.f80270c == null) {
                            cVar.f80270c = new ArrayList<>();
                            cVar.f80271d = new C1093a<>();
                        }
                        cVar.f80270c.add(animatorLoadAnimator);
                        cVar.f80271d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (cVar.f80269b == null) {
            cVar.f80269b = new AnimatorSet();
        }
        cVar.f80269b.playTogether(cVar.f80270c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.isAutoMirrored() : this.f80261b.f80268a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f80273a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f80261b.f80269b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.isStateful() : this.f80261b.f80268a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f80261b.f80268a.setBounds(rect);
        }
    }

    @Override // p451w5.e, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.setLevel(i10) : this.f80261b.f80268a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.setState(iArr) : this.f80261b.f80268a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f80261b.f80268a.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f80261b.f80268a.setAutoMirrored(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f80261b.f80268a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            p292o2.a.a(drawable, i10);
        } else {
            this.f80261b.f80268a.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f80261b.f80268a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f80261b.f80268a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f80261b.f80268a.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        c cVar = this.f80261b;
        if (cVar.f80269b.isStarted()) {
            return;
        }
        cVar.f80269b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f80261b.f80269b.end();
        }
    }

    /* JADX INFO: renamed from: w5.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0862d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f80272a;

        public C0862d(Drawable.ConstantState constantState) {
            this.f80272a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f80272a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f80272a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f80272a.newDrawable();
            dVar.f80273a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f80265f);
            return dVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f80272a.newDrawable(resources);
            dVar.f80273a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f80265f);
            return dVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f80272a.newDrawable(resources, theme);
            dVar.f80273a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f80265f);
            return dVar;
        }
    }

    public d() {
        this(null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
