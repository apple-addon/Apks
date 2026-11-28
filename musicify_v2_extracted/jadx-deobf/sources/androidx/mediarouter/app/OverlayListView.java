package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import p177I6.C2282P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class OverlayListView extends ListView {

    /* JADX INFO: renamed from: a */
    public final ArrayList f32626a;

    /* JADX INFO: renamed from: androidx.mediarouter.app.OverlayListView$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9245a {

        /* JADX INFO: renamed from: a */
        public final BitmapDrawable f32627a;

        /* JADX INFO: renamed from: c */
        public final Rect f32629c;

        /* JADX INFO: renamed from: d */
        public Interpolator f32630d;

        /* JADX INFO: renamed from: e */
        public long f32631e;

        /* JADX INFO: renamed from: f */
        public final Rect f32632f;

        /* JADX INFO: renamed from: g */
        public int f32633g;

        /* JADX INFO: renamed from: i */
        public long f32635i;

        /* JADX INFO: renamed from: j */
        public boolean f32636j;

        /* JADX INFO: renamed from: k */
        public boolean f32637k;

        /* JADX INFO: renamed from: l */
        public C9251f f32638l;

        /* JADX INFO: renamed from: b */
        public float f32628b = 1.0f;

        /* JADX INFO: renamed from: h */
        public float f32634h = 1.0f;

        public C9245a(BitmapDrawable bitmapDrawable, Rect rect) {
            this.f32627a = bitmapDrawable;
            this.f32632f = rect;
            Rect rect2 = new Rect(rect);
            this.f32629c = rect2;
            if (bitmapDrawable != null) {
                bitmapDrawable.setAlpha((int) (this.f32628b * 255.0f));
                bitmapDrawable.setBounds(rect2);
            }
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32626a = new ArrayList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z10;
        super.onDraw(canvas);
        ArrayList arrayList = this.f32626a;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C9245a c9245a = (C9245a) it.next();
                BitmapDrawable bitmapDrawable = c9245a.f32627a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                if (c9245a.f32637k) {
                    z10 = false;
                } else {
                    float fMax = c9245a.f32636j ? Math.max(0.0f, Math.min(1.0f, (drawingTime - c9245a.f32635i) / c9245a.f32631e)) : 0.0f;
                    Interpolator interpolator = c9245a.f32630d;
                    float interpolation = interpolator == null ? fMax : interpolator.getInterpolation(fMax);
                    int i10 = (int) (c9245a.f32633g * interpolation);
                    Rect rect = c9245a.f32632f;
                    int i11 = rect.top + i10;
                    Rect rect2 = c9245a.f32629c;
                    rect2.top = i11;
                    rect2.bottom = rect.bottom + i10;
                    float fM3637a = C2282P.m3637a(c9245a.f32634h, 1.0f, interpolation, 1.0f);
                    c9245a.f32628b = fM3637a;
                    BitmapDrawable bitmapDrawable2 = c9245a.f32627a;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (fM3637a * 255.0f));
                        bitmapDrawable2.setBounds(rect2);
                    }
                    if (c9245a.f32636j && fMax >= 1.0f) {
                        c9245a.f32637k = true;
                        C9251f c9251f = c9245a.f32638l;
                        if (c9251f != null) {
                            DialogC9254i dialogC9254i = c9251f.f32678b;
                            dialogC9254i.f32726l0.remove(c9251f.f32677a);
                            dialogC9254i.f32719h0.notifyDataSetChanged();
                        }
                    }
                    z10 = !c9245a.f32637k;
                }
                if (!z10) {
                    it.remove();
                }
            }
        }
    }
}
