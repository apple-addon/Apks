package p442vf;

import Q2.e;
import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.provider.Settings;
import p082de.AbstractC4927f;
import p442vf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<S extends c> extends g {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final a f77687Q = new a(5);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Q2.d f77688H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final h.a f77689L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f77690M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final k f77691x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final e f77692y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC4927f {
        @Override // p082de.AbstractC4927f
        public final float W0(Object obj) {
            return ((d) obj).f77689L.f77707b * 10000.0f;
        }

        @Override // p082de.AbstractC4927f
        public final void e1(Object obj, float f10) {
            d dVar = (d) obj;
            dVar.f77689L.f77707b = f10 / 10000.0f;
            dVar.invalidateSelf();
        }
    }

    public d(Context context, c cVar, k kVar) {
        super(context, cVar);
        this.f77690M = false;
        this.f77691x = kVar;
        this.f77689L = new h.a();
        e eVar = new e();
        this.f77692y = eVar;
        eVar.a(1.0f);
        eVar.b(50.0f);
        Q2.d dVar = new Q2.d(f77687Q, this);
        this.f77688H = dVar;
        dVar.f15643s = eVar;
        if (this.f77702h != 1.0f) {
            this.f77702h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // p442vf.g
    public final boolean d(boolean z10, boolean z11, boolean z12) {
        boolean zD = super.d(z10, z11, z12);
        p442vf.a aVar = this.f77697c;
        ContentResolver contentResolver = this.f77695a.getContentResolver();
        aVar.getClass();
        float f10 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f10 == 0.0f) {
            this.f77690M = true;
            return zD;
        }
        this.f77690M = false;
        this.f77692y.b(50.0f / f10);
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            k kVar = this.f77691x;
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.f77698d;
            boolean z10 = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f77699e;
            kVar.a(canvas, bounds, fB, z10, objectAnimator2 != null && objectAnimator2.isRunning());
            Paint paint = this.f77703j;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            paint.setAntiAlias(true);
            c cVar = this.f77696b;
            int i10 = cVar.f77682c[0];
            h.a aVar = this.f77689L;
            aVar.f77708c = i10;
            int iE = cVar.f77686g;
            if (iE > 0) {
                if (this.f77691x == null) {
                    iE = (int) ((Bd.c.e(aVar.f77707b, 0.0f, 0.01f) * iE) / 0.01f);
                }
                this.f77691x.d(canvas, paint, aVar.f77707b, 1.0f, cVar.f77683d, this.f77704k, iE);
            } else {
                this.f77691x.d(canvas, paint, 0.0f, 1.0f, cVar.f77683d, this.f77704k, 0);
            }
            k kVar2 = this.f77691x;
            int i11 = this.f77704k;
            kVar2.getClass();
            int iD = F2.a.d(aVar.f77708c, i11);
            float f10 = aVar.f77706a;
            float f11 = aVar.f77707b;
            int i12 = aVar.f77709d;
            kVar2.b(canvas, paint, f10, f11, iD, i12, i12);
            k kVar3 = this.f77691x;
            int i13 = cVar.f77682c[0];
            int i14 = this.f77704k;
            kVar3.getClass();
            int iD2 = F2.a.d(i13, i14);
            q qVar = (q) kVar3.f77705a;
            if (qVar.f77742k > 0 && iD2 != 0) {
                paint.setStyle(style);
                paint.setColor(iD2);
                PointF pointF = new PointF((kVar3.f77714b / 2.0f) - (kVar3.f77715c / 2.0f), 0.0f);
                float f12 = qVar.f77742k;
                kVar3.c(canvas, paint, pointF, null, f12, f12);
            }
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((q) this.f77691x.f77705a).f77680a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.f77691x.getClass();
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f77688H.e();
        this.f77689L.f77707b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        boolean z10 = this.f77690M;
        h.a aVar = this.f77689L;
        Q2.d dVar = this.f77688H;
        if (z10) {
            dVar.e();
            aVar.f77707b = i10 / 10000.0f;
            invalidateSelf();
        } else {
            dVar.f15629b = aVar.f77707b * 10000.0f;
            dVar.f15630c = true;
            float f10 = i10;
            if (dVar.f15633f) {
                dVar.f15644t = f10;
            } else {
                if (dVar.f15643s == null) {
                    dVar.f15643s = new e(f10);
                }
                dVar.f15643s.f15654i = f10;
                dVar.f();
            }
        }
        return true;
    }
}
