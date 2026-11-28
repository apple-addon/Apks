package p925w5;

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
import p108F.C1199a;
import p758m2.C20565g;
import p758m2.C20567i;
import p787o2.C21040a;

/* JADX INFO: renamed from: w5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24315d extends AbstractC24316e implements Animatable {

    /* JADX INFO: renamed from: b */
    public final c f82088b;

    /* JADX INFO: renamed from: c */
    public final Context f82089c;

    /* JADX INFO: renamed from: d */
    public b f82090d;

    /* JADX INFO: renamed from: e */
    public ArrayList<AbstractC24314c> f82091e;

    /* JADX INFO: renamed from: f */
    public final a f82092f;

    /* JADX INFO: renamed from: w5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            C24315d.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            C24315d.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C24315d.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: w5.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C24315d c24315d = C24315d.this;
            ArrayList arrayList = new ArrayList(c24315d.f82091e);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC24314c) arrayList.get(i10)).mo15404a(c24315d);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            C24315d c24315d = C24315d.this;
            ArrayList arrayList = new ArrayList(c24315d.f82091e);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC24314c) arrayList.get(i10)).mo25151b(c24315d);
            }
        }
    }

    /* JADX INFO: renamed from: w5.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public C24317f f82095a;

        /* JADX INFO: renamed from: b */
        public AnimatorSet f82096b;

        /* JADX INFO: renamed from: c */
        public ArrayList<Animator> f82097c;

        /* JADX INFO: renamed from: d */
        public C1199a<Animator, String> f82098d;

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

    public C24315d(Context context) {
        this.f82090d = null;
        this.f82091e = null;
        this.f82092f = new a();
        this.f82089c = context;
        this.f82088b = new c();
    }

    /* JADX INFO: renamed from: a */
    public static C24315d m30523a(Context context, int i10) {
        C24315d c24315d = new C24315d(context);
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
        Drawable drawable = resources.getDrawable(i10, theme);
        c24315d.f82100a = drawable;
        drawable.setCallback(c24315d.f82092f);
        new d(c24315d.f82100a.getConstantState());
        return c24315d;
    }

    @Override // p925w5.AbstractC24316e, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30524b(AbstractC24314c abstractC24314c) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            if (abstractC24314c.f82087a == null) {
                abstractC24314c.f82087a = new C24313b(abstractC24314c);
            }
            animatedVectorDrawable.registerAnimationCallback(abstractC24314c.f82087a);
            return;
        }
        if (abstractC24314c == null) {
            return;
        }
        if (this.f82091e == null) {
            this.f82091e = new ArrayList<>();
        }
        if (this.f82091e.contains(abstractC24314c)) {
            return;
        }
        this.f82091e.add(abstractC24314c);
        if (this.f82090d == null) {
            this.f82090d = new b();
        }
        this.f82088b.f82096b.addListener(this.f82090d);
    }

    /* JADX INFO: renamed from: c */
    public final void m30525c(AbstractC24314c abstractC24314c) {
        b bVar;
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            if (abstractC24314c.f82087a == null) {
                abstractC24314c.f82087a = new C24313b(abstractC24314c);
            }
            animatedVectorDrawable.unregisterAnimationCallback(abstractC24314c.f82087a);
        }
        ArrayList<AbstractC24314c> arrayList = this.f82091e;
        if (arrayList == null || abstractC24314c == null) {
            return;
        }
        arrayList.remove(abstractC24314c);
        if (this.f82091e.size() != 0 || (bVar = this.f82090d) == null) {
            return;
        }
        this.f82088b.f82096b.removeListener(bVar);
        this.f82090d = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        c cVar = this.f82088b;
        cVar.f82095a.draw(canvas);
        if (cVar.f82096b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getAlpha() : this.f82088b.f82095a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f82088b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getColorFilter() : this.f82088b.f82095a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f82100a != null) {
            return new d(this.f82100a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f82088b.f82095a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f82088b.f82095a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getOpacity() : this.f82088b.f82095a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        c cVar;
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            cVar = this.f82088b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM27121e = C20567i.m27121e(resources, theme, attributeSet, C24312a.f82084e);
                    int resourceId = typedArrayM27121e.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C24317f c24317f = new C24317f();
                        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
                        c24317f.f82100a = resources.getDrawable(resourceId, theme);
                        new C24317f.h(c24317f.f82100a.getConstantState());
                        c24317f.f82106f = false;
                        c24317f.setCallback(this.f82092f);
                        C24317f c24317f2 = cVar.f82095a;
                        if (c24317f2 != null) {
                            c24317f2.setCallback(null);
                        }
                        cVar.f82095a = c24317f;
                    }
                    typedArrayM27121e.recycle();
                } else if (InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET.equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, C24312a.f82085f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f82089c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(cVar.f82095a.f82102b.f82152b.f82150o.get(string));
                        if (cVar.f82097c == null) {
                            cVar.f82097c = new ArrayList<>();
                            cVar.f82098d = new C1199a<>();
                        }
                        cVar.f82097c.add(animatorLoadAnimator);
                        cVar.f82098d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (cVar.f82096b == null) {
            cVar.f82096b = new AnimatorSet();
        }
        cVar.f82096b.playTogether(cVar.f82097c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.isAutoMirrored() : this.f82088b.f82095a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f82100a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f82088b.f82096b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.isStateful() : this.f82088b.f82095a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f82088b.f82095a.setBounds(rect);
        }
    }

    @Override // p925w5.AbstractC24316e, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.setLevel(i10) : this.f82088b.f82095a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.setState(iArr) : this.f82088b.f82095a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f82088b.f82095a.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f82088b.f82095a.setAutoMirrored(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f82088b.f82095a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            C21040a.m27803a(drawable, i10);
        } else {
            this.f82088b.f82095a.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f82088b.f82095a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f82088b.f82095a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f82088b.f82095a.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        c cVar = this.f82088b;
        if (cVar.f82096b.isStarted()) {
            return;
        }
        cVar.f82096b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f82088b.f82096b.end();
        }
    }

    /* JADX INFO: renamed from: w5.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public final Drawable.ConstantState f82099a;

        public d(Drawable.ConstantState constantState) {
            this.f82099a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f82099a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f82099a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            C24315d c24315d = new C24315d();
            Drawable drawableNewDrawable = this.f82099a.newDrawable();
            c24315d.f82100a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c24315d.f82092f);
            return c24315d;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            C24315d c24315d = new C24315d();
            Drawable drawableNewDrawable = this.f82099a.newDrawable(resources);
            c24315d.f82100a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c24315d.f82092f);
            return c24315d;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C24315d c24315d = new C24315d();
            Drawable drawableNewDrawable = this.f82099a.newDrawable(resources, theme);
            c24315d.f82100a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c24315d.f82092f);
            return c24315d;
        }
    }

    public C24315d() {
        this(null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
