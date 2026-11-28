package p450Vc;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import p315P0.C4569o;

/* JADX INFO: renamed from: Vc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7175c extends Drawable implements C7178f.b, Animatable {

    /* JADX INFO: renamed from: a */
    public final a f24437a;

    /* JADX INFO: renamed from: b */
    public boolean f24438b;

    /* JADX INFO: renamed from: c */
    public boolean f24439c;

    /* JADX INFO: renamed from: d */
    public boolean f24440d;

    /* JADX INFO: renamed from: e */
    public boolean f24441e;

    /* JADX INFO: renamed from: f */
    public int f24442f;

    /* JADX INFO: renamed from: g */
    public final int f24443g;

    /* JADX INFO: renamed from: h */
    public boolean f24444h;

    /* JADX INFO: renamed from: j */
    public Paint f24445j;

    /* JADX INFO: renamed from: k */
    public Rect f24446k;

    /* JADX INFO: renamed from: Vc.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public final C7178f f24447a;

        public a(C7178f c7178f) {
            this.f24447a = c7178f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new C7175c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new C7175c(this);
        }
    }

    public C7175c() {
        throw null;
    }

    public C7175c(a aVar) {
        this.f24441e = true;
        this.f24443g = -1;
        this.f24437a = aVar;
    }

    @Override // p450Vc.C7178f.b
    /* JADX INFO: renamed from: a */
    public final void mo9646a() {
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
        C7178f c7178f = this.f24437a.f24447a;
        C7178f.a aVar = c7178f.f24457i;
        if ((aVar != null ? aVar.f24467e : -1) == c7178f.f24449a.f5329l.f5305c - 1) {
            this.f24442f++;
        }
        int i10 = this.f24443g;
        if (i10 == -1 || this.f24442f < i10) {
            return;
        }
        stop();
    }

    /* JADX INFO: renamed from: b */
    public final void m9647b() {
        C4569o.m6865f("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f24440d);
        C7178f c7178f = this.f24437a.f24447a;
        if (c7178f.f24449a.f5329l.f5305c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f24438b) {
            return;
        }
        this.f24438b = true;
        if (c7178f.f24458j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        ArrayList arrayList = c7178f.f24451c;
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !c7178f.f24454f) {
            c7178f.f24454f = true;
            c7178f.f24458j = false;
            c7178f.m9648a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f24440d) {
            return;
        }
        if (this.f24444h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f24446k == null) {
                this.f24446k = new Rect();
            }
            Gravity.apply(C13449BR.duration, intrinsicWidth, intrinsicHeight, bounds, this.f24446k);
            this.f24444h = false;
        }
        C7178f c7178f = this.f24437a.f24447a;
        C7178f.a aVar = c7178f.f24457i;
        Bitmap bitmap = aVar != null ? aVar.f24469g : c7178f.f24460l;
        if (this.f24446k == null) {
            this.f24446k = new Rect();
        }
        Rect rect = this.f24446k;
        if (this.f24445j == null) {
            this.f24445j = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f24445j);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f24437a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f24437a.f24447a.f24465q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f24437a.f24447a.f24464p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f24438b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f24444h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f24445j == null) {
            this.f24445j = new Paint(2);
        }
        this.f24445j.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f24445j == null) {
            this.f24445j = new Paint(2);
        }
        this.f24445j.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        C4569o.m6865f("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f24440d);
        this.f24441e = z10;
        if (!z10) {
            this.f24438b = false;
            C7178f c7178f = this.f24437a.f24447a;
            ArrayList arrayList = c7178f.f24451c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                c7178f.f24454f = false;
            }
        } else if (this.f24439c) {
            m9647b();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f24439c = true;
        this.f24442f = 0;
        if (this.f24441e) {
            m9647b();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f24439c = false;
        this.f24438b = false;
        C7178f c7178f = this.f24437a.f24447a;
        ArrayList arrayList = c7178f.f24451c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            c7178f.f24454f = false;
        }
    }
}
