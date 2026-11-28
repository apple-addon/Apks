package p442vf;

import android.graphics.Canvas;
import android.graphics.Rect;
import p442vf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h<S extends c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f77705a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f77706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f77707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f77708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f77709d;
    }

    public final void a(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        this.f77705a.a();
        k kVar = (k) this;
        kVar.f77714b = rect.width();
        q qVar = (q) kVar.f77705a;
        float f11 = qVar.f77680a;
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - f11) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (qVar.f77741j) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f12 = kVar.f77714b / 2.0f;
        float f13 = f11 / 2.0f;
        canvas.clipRect(-f12, -f13, f12, f13);
        int i10 = qVar.f77680a;
        int i11 = i10 / 2;
        int i12 = qVar.f77681b;
        kVar.f77717e = i11 == i12;
        kVar.f77715c = i10 * f10;
        kVar.f77716d = Math.min(i11, i12) * f10;
        if (z10 || z11) {
            if ((z10 && qVar.f77684e == 2) || (z11 && qVar.f77685f == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z10 || (z11 && qVar.f77685f != 3)) {
                canvas.translate(0.0f, ((1.0f - f10) * qVar.f77680a) / 2.0f);
            }
        }
        if (z11 && qVar.f77685f == 3) {
            kVar.f77718f = f10;
        } else {
            kVar.f77718f = 1.0f;
        }
    }
}
