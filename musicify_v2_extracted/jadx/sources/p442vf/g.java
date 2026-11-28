package p442vf;

import Xe.b;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends Drawable implements Animatable {
    public static final a l = new a(Float.class, "growFraction");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f77695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f77696b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f77698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f77699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f77700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f77701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f77702h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f77704k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f77703j = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p442vf.a f77697c = new p442vf.a();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<g, Float> {
        @Override // android.util.Property
        public final Float get(g gVar) {
            return Float.valueOf(gVar.b());
        }

        @Override // android.util.Property
        public final void set(g gVar, Float f10) {
            g gVar2 = gVar;
            float fFloatValue = f10.floatValue();
            if (gVar2.f77702h != fFloatValue) {
                gVar2.f77702h = fFloatValue;
                gVar2.invalidateSelf();
            }
        }
    }

    public g(Context context, c cVar) {
        this.f77695a = context;
        this.f77696b = cVar;
        setAlpha(255);
    }

    public final float b() {
        c cVar = this.f77696b;
        if (cVar.f77684e == 0 && cVar.f77685f == 0) {
            return 1.0f;
        }
        return this.f77702h;
    }

    public final boolean c(boolean z10, boolean z11, boolean z12) {
        p442vf.a aVar = this.f77697c;
        ContentResolver contentResolver = this.f77695a.getContentResolver();
        aVar.getClass();
        return d(z10, z11, z12 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    public boolean d(boolean z10, boolean z11, boolean z12) {
        ObjectAnimator objectAnimator = this.f77698d;
        a aVar = l;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, aVar, 0.0f, 1.0f);
            this.f77698d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f77698d.setInterpolator(b.f26356b);
            ObjectAnimator objectAnimator2 = this.f77698d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f77698d = objectAnimator2;
            objectAnimator2.addListener(new e(this));
        }
        if (this.f77699e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, aVar, 1.0f, 0.0f);
            this.f77699e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f77699e.setInterpolator(b.f26356b);
            ObjectAnimator objectAnimator3 = this.f77699e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f77699e = objectAnimator3;
            objectAnimator3.addListener(new f(this));
        }
        if (isVisible() || z10) {
            ObjectAnimator objectAnimator4 = z10 ? this.f77698d : this.f77699e;
            ObjectAnimator objectAnimator5 = z10 ? this.f77699e : this.f77698d;
            if (!z12) {
                if (objectAnimator5.isRunning()) {
                    boolean z13 = this.f77701g;
                    this.f77701g = true;
                    new ValueAnimator[]{objectAnimator5}[0].cancel();
                    this.f77701g = z13;
                }
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z14 = this.f77701g;
                    this.f77701g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f77701g = z14;
                }
                return super.setVisible(z10, false);
            }
            if (!objectAnimator4.isRunning()) {
                boolean z15 = !z10 || super.setVisible(z10, false);
                c cVar = this.f77696b;
                if (!z10 ? cVar.f77685f != 0 : cVar.f77684e != 0) {
                    boolean z16 = this.f77701g;
                    this.f77701g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f77701g = z16;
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

    public final void e(b.d dVar) {
        ArrayList arrayList = this.f77700f;
        if (arrayList == null || !arrayList.contains(dVar)) {
            return;
        }
        this.f77700f.remove(dVar);
        if (this.f77700f.isEmpty()) {
            this.f77700f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f77704k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ObjectAnimator objectAnimator = this.f77698d;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return true;
        }
        ObjectAnimator objectAnimator2 = this.f77699e;
        return objectAnimator2 != null && objectAnimator2.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f77704k = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f77703j.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        return c(z10, z11, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        d(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        d(false, true, false);
    }
}
