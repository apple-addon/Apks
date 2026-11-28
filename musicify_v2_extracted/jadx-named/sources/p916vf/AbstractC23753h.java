package p916vf;

import android.graphics.Canvas;
import android.graphics.Rect;
import p916vf.AbstractC23748c;

/* JADX INFO: renamed from: vf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23753h<S extends AbstractC23748c> {

    /* JADX INFO: renamed from: a */
    public S f79466a;

    /* JADX INFO: renamed from: vf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public float f79467a;

        /* JADX INFO: renamed from: b */
        public float f79468b;

        /* JADX INFO: renamed from: c */
        public int f79469c;

        /* JADX INFO: renamed from: d */
        public int f79470d;
    }

    /* JADX INFO: renamed from: a */
    public final void m30106a(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        this.f79466a.mo30100a();
        C23756k c23756k = (C23756k) this;
        c23756k.f79475b = rect.width();
        C23762q c23762q = (C23762q) c23756k.f79466a;
        float f11 = c23762q.f79440a;
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - f11) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (c23762q.f79503j) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f12 = c23756k.f79475b / 2.0f;
        float f13 = f11 / 2.0f;
        canvas.clipRect(-f12, -f13, f12, f13);
        int i10 = c23762q.f79440a;
        int i11 = i10 / 2;
        int i12 = c23762q.f79441b;
        c23756k.f79478e = i11 == i12;
        c23756k.f79476c = i10 * f10;
        c23756k.f79477d = Math.min(i11, i12) * f10;
        if (z10 || z11) {
            if ((z10 && c23762q.f79444e == 2) || (z11 && c23762q.f79445f == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z10 || (z11 && c23762q.f79445f != 3)) {
                canvas.translate(0.0f, ((1.0f - f10) * c23762q.f79440a) / 2.0f);
            }
        }
        if (z11 && c23762q.f79445f == 3) {
            c23756k.f79479f = f10;
        } else {
            c23756k.f79479f = 1.0f;
        }
    }
}
