package p916vf;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.Property;
import java.util.ArrayList;
import p491Xe.C7829b;

/* JADX INFO: renamed from: vf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23752g extends Drawable implements Animatable {

    /* JADX INFO: renamed from: l */
    public static final a f79455l = new a(Float.class, "growFraction");

    /* JADX INFO: renamed from: a */
    public final Context f79456a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23748c f79457b;

    /* JADX INFO: renamed from: d */
    public ObjectAnimator f79459d;

    /* JADX INFO: renamed from: e */
    public ObjectAnimator f79460e;

    /* JADX INFO: renamed from: f */
    public ArrayList f79461f;

    /* JADX INFO: renamed from: g */
    public boolean f79462g;

    /* JADX INFO: renamed from: h */
    public float f79463h;

    /* JADX INFO: renamed from: k */
    public int f79465k;

    /* JADX INFO: renamed from: j */
    public final Paint f79464j = new Paint();

    /* JADX INFO: renamed from: c */
    public C23746a f79458c = new C23746a();

    /* JADX INFO: renamed from: vf.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<AbstractC23752g, Float> {
        @Override // android.util.Property
        public final Float get(AbstractC23752g abstractC23752g) {
            return Float.valueOf(abstractC23752g.m30103b());
        }

        @Override // android.util.Property
        public final void set(AbstractC23752g abstractC23752g, Float f10) {
            AbstractC23752g abstractC23752g2 = abstractC23752g;
            float fFloatValue = f10.floatValue();
            if (abstractC23752g2.f79463h != fFloatValue) {
                abstractC23752g2.f79463h = fFloatValue;
                abstractC23752g2.invalidateSelf();
            }
        }
    }

    public AbstractC23752g(Context context, AbstractC23748c abstractC23748c) {
        this.f79456a = context;
        this.f79457b = abstractC23748c;
        setAlpha(255);
    }

    /* JADX INFO: renamed from: b */
    public final float m30103b() {
        AbstractC23748c abstractC23748c = this.f79457b;
        if (abstractC23748c.f79444e == 0 && abstractC23748c.f79445f == 0) {
            return 1.0f;
        }
        return this.f79463h;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30104c(boolean z10, boolean z11, boolean z12) {
        C23746a c23746a = this.f79458c;
        ContentResolver contentResolver = this.f79456a.getContentResolver();
        c23746a.getClass();
        return mo30101d(z10, z11, z12 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo30101d(boolean z10, boolean z11, boolean z12) {
        ObjectAnimator objectAnimator = this.f79459d;
        a aVar = f79455l;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, aVar, 0.0f, 1.0f);
            this.f79459d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f79459d.setInterpolator(C7829b.f26709b);
            ObjectAnimator objectAnimator2 = this.f79459d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f79459d = objectAnimator2;
            objectAnimator2.addListener(new C23750e(this));
        }
        if (this.f79460e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, aVar, 1.0f, 0.0f);
            this.f79460e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f79460e.setInterpolator(C7829b.f26709b);
            ObjectAnimator objectAnimator3 = this.f79460e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f79460e = objectAnimator3;
            objectAnimator3.addListener(new C23751f(this));
        }
        if (isVisible() || z10) {
            ObjectAnimator objectAnimator4 = z10 ? this.f79459d : this.f79460e;
            ObjectAnimator objectAnimator5 = z10 ? this.f79460e : this.f79459d;
            if (!z12) {
                if (objectAnimator5.isRunning()) {
                    boolean z13 = this.f79462g;
                    this.f79462g = true;
                    new ValueAnimator[]{objectAnimator5}[0].cancel();
                    this.f79462g = z13;
                }
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z14 = this.f79462g;
                    this.f79462g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f79462g = z14;
                }
                return super.setVisible(z10, false);
            }
            if (!objectAnimator4.isRunning()) {
                boolean z15 = !z10 || super.setVisible(z10, false);
                AbstractC23748c abstractC23748c = this.f79457b;
                if (!z10 ? abstractC23748c.f79445f != 0 : abstractC23748c.f79444e != 0) {
                    boolean z16 = this.f79462g;
                    this.f79462g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f79462g = z16;
                    return z15;
                }
                if (z11 || !objectAnimator4.isPaused()) {
                    objectAnimator4.start();
                    return z15;
                }
                objectAnimator4.resume();
                return z15;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m30105e(AbstractC23747b.d dVar) {
        ArrayList arrayList = this.f79461f;
        if (arrayList == null || !arrayList.contains(dVar)) {
            return;
        }
        this.f79461f.remove(dVar);
        if (this.f79461f.isEmpty()) {
            this.f79461f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f79465k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ObjectAnimator objectAnimator = this.f79459d;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return true;
        }
        ObjectAnimator objectAnimator2 = this.f79460e;
        return objectAnimator2 != null && objectAnimator2.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f79465k = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f79464j.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        return m30104c(z10, z11, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        mo30101d(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        mo30101d(false, true, false);
    }
}
