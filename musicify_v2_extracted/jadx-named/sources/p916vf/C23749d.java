package p916vf;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.provider.Settings;
import de.AbstractC18125f;
import p035Bd.C0354c;
import p111F2.C1236a;
import p338Q2.C4723d;
import p338Q2.C4724e;
import p916vf.AbstractC23748c;

/* JADX INFO: renamed from: vf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23749d<S extends AbstractC23748c> extends AbstractC23752g {

    /* JADX INFO: renamed from: Q */
    public static final a f79447Q = new a(5);

    /* JADX INFO: renamed from: H */
    public final C4723d f79448H;

    /* JADX INFO: renamed from: L */
    public final AbstractC23753h.a f79449L;

    /* JADX INFO: renamed from: M */
    public boolean f79450M;

    /* JADX INFO: renamed from: x */
    public final C23756k f79451x;

    /* JADX INFO: renamed from: y */
    public final C4724e f79452y;

    /* JADX INFO: renamed from: vf.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC18125f {
        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: W0 */
        public final float mo7015W0(Object obj) {
            return ((C23749d) obj).f79449L.f79468b * 10000.0f;
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: e1 */
        public final void mo7016e1(Object obj, float f10) {
            C23749d c23749d = (C23749d) obj;
            c23749d.f79449L.f79468b = f10 / 10000.0f;
            c23749d.invalidateSelf();
        }
    }

    public C23749d(Context context, AbstractC23748c abstractC23748c, C23756k c23756k) {
        super(context, abstractC23748c);
        this.f79450M = false;
        this.f79451x = c23756k;
        this.f79449L = new AbstractC23753h.a();
        C4724e c4724e = new C4724e();
        this.f79452y = c4724e;
        c4724e.m7020a(1.0f);
        c4724e.m7021b(50.0f);
        C4723d c4723d = new C4723d(f79447Q, this);
        this.f79448H = c4723d;
        c4723d.f15839s = c4724e;
        if (this.f79463h != 1.0f) {
            this.f79463h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // p916vf.AbstractC23752g
    /* JADX INFO: renamed from: d */
    public final boolean mo30101d(boolean z10, boolean z11, boolean z12) {
        boolean zMo30101d = super.mo30101d(z10, z11, z12);
        C23746a c23746a = this.f79458c;
        ContentResolver contentResolver = this.f79456a.getContentResolver();
        c23746a.getClass();
        float f10 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f10 == 0.0f) {
            this.f79450M = true;
            return zMo30101d;
        }
        this.f79450M = false;
        this.f79452y.m7021b(50.0f / f10);
        return zMo30101d;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            C23756k c23756k = this.f79451x;
            Rect bounds = getBounds();
            float fM30103b = m30103b();
            ObjectAnimator objectAnimator = this.f79459d;
            boolean z10 = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f79460e;
            c23756k.m30106a(canvas, bounds, fM30103b, z10, objectAnimator2 != null && objectAnimator2.isRunning());
            Paint paint = this.f79464j;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            paint.setAntiAlias(true);
            AbstractC23748c abstractC23748c = this.f79457b;
            int i10 = abstractC23748c.f79442c[0];
            AbstractC23753h.a aVar = this.f79449L;
            aVar.f79469c = i10;
            int iM561e = abstractC23748c.f79446g;
            if (iM561e > 0) {
                if (this.f79451x == null) {
                    iM561e = (int) ((C0354c.m561e(aVar.f79468b, 0.0f, 0.01f) * iM561e) / 0.01f);
                }
                this.f79451x.m30115d(canvas, paint, aVar.f79468b, 1.0f, abstractC23748c.f79443d, this.f79465k, iM561e);
            } else {
                this.f79451x.m30115d(canvas, paint, 0.0f, 1.0f, abstractC23748c.f79443d, this.f79465k, 0);
            }
            C23756k c23756k2 = this.f79451x;
            int i11 = this.f79465k;
            c23756k2.getClass();
            int iM2152d = C1236a.m2152d(aVar.f79469c, i11);
            float f10 = aVar.f79467a;
            float f11 = aVar.f79468b;
            int i12 = aVar.f79470d;
            c23756k2.m30113b(canvas, paint, f10, f11, iM2152d, i12, i12);
            C23756k c23756k3 = this.f79451x;
            int i13 = abstractC23748c.f79442c[0];
            int i14 = this.f79465k;
            c23756k3.getClass();
            int iM2152d2 = C1236a.m2152d(i13, i14);
            C23762q c23762q = (C23762q) c23756k3.f79466a;
            if (c23762q.f79504k > 0 && iM2152d2 != 0) {
                paint.setStyle(style);
                paint.setColor(iM2152d2);
                PointF pointF = new PointF((c23756k3.f79475b / 2.0f) - (c23756k3.f79476c / 2.0f), 0.0f);
                float f12 = c23762q.f79504k;
                c23756k3.m30114c(canvas, paint, pointF, null, f12, f12);
            }
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((C23762q) this.f79451x.f79466a).f79440a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.f79451x.getClass();
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f79448H.m7018e();
        this.f79449L.f79468b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        boolean z10 = this.f79450M;
        AbstractC23753h.a aVar = this.f79449L;
        C4723d c4723d = this.f79448H;
        if (z10) {
            c4723d.m7018e();
            aVar.f79468b = i10 / 10000.0f;
            invalidateSelf();
        } else {
            c4723d.f15824b = aVar.f79468b * 10000.0f;
            c4723d.f15825c = true;
            float f10 = i10;
            if (c4723d.f15828f) {
                c4723d.f15840t = f10;
            } else {
                if (c4723d.f15839s == null) {
                    c4723d.f15839s = new C4724e(f10);
                }
                c4723d.f15839s.f15850i = f10;
                c4723d.m7019f();
            }
        }
        return true;
    }
}
