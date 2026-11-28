package Vc;

import P0.o;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends Drawable implements f.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f24119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f24125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24126h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Paint f24127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f24128k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f24129a;

        public a(f fVar) {
            this.f24129a = fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new c(this);
        }
    }

    public c() {
        throw null;
    }

    public c(a aVar) {
        this.f24123e = true;
        this.f24125g = -1;
        this.f24119a = aVar;
    }

    @Override // Vc.f.b
    public final void a() {
        Object callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        f fVar = this.f24119a.f24129a;
        f.a aVar = fVar.f24139i;
        if ((aVar != null ? aVar.f24148e : -1) == fVar.f24131a.l.f5267c - 1) {
            this.f24124f++;
        }
        int i10 = this.f24125g;
        if (i10 == -1 || this.f24124f < i10) {
            return;
        }
        stop();
    }

    public final void b() {
        o.f("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f24122d);
        f fVar = this.f24119a.f24129a;
        if (fVar.f24131a.l.f5267c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f24120b) {
            return;
        }
        this.f24120b = true;
        if (fVar.f24140j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        ArrayList arrayList = fVar.f24133c;
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !fVar.f24136f) {
            fVar.f24136f = true;
            fVar.f24140j = false;
            fVar.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f24122d) {
            return;
        }
        if (this.f24126h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f24128k == null) {
                this.f24128k = new Rect();
            }
            Gravity.apply(BR.duration, intrinsicWidth, intrinsicHeight, bounds, this.f24128k);
            this.f24126h = false;
        }
        f fVar = this.f24119a.f24129a;
        f.a aVar = fVar.f24139i;
        Bitmap bitmap = aVar != null ? aVar.f24150g : fVar.l;
        if (this.f24128k == null) {
            this.f24128k = new Rect();
        }
        Rect rect = this.f24128k;
        if (this.f24127j == null) {
            this.f24127j = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f24127j);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f24119a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f24119a.f24129a.f24146q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f24119a.f24129a.f24145p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f24120b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f24126h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f24127j == null) {
            this.f24127j = new Paint(2);
        }
        this.f24127j.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f24127j == null) {
            this.f24127j = new Paint(2);
        }
        this.f24127j.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        o.f("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f24122d);
        this.f24123e = z10;
        if (!z10) {
            this.f24120b = false;
            f fVar = this.f24119a.f24129a;
            ArrayList arrayList = fVar.f24133c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                fVar.f24136f = false;
            }
        } else if (this.f24121c) {
            b();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f24121c = true;
        this.f24124f = 0;
        if (this.f24123e) {
            b();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f24121c = false;
        this.f24120b = false;
        f fVar = this.f24119a.f24129a;
        ArrayList arrayList = fVar.f24133c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            fVar.f24136f = false;
        }
    }
}
