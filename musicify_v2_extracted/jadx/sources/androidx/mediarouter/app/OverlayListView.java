package androidx.mediarouter.app;

import I6.P;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class OverlayListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32142a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BitmapDrawable f32143a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f32145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Interpolator f32146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f32147e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Rect f32148f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32149g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f32151i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f32152j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f32153k;
        public f l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f32144b = 1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f32150h = 1.0f;

        public a(BitmapDrawable bitmapDrawable, Rect rect) {
            this.f32143a = bitmapDrawable;
            this.f32148f = rect;
            Rect rect2 = new Rect(rect);
            this.f32145c = rect2;
            if (bitmapDrawable != null) {
                bitmapDrawable.setAlpha((int) (this.f32144b * 255.0f));
                bitmapDrawable.setBounds(rect2);
            }
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32142a = new ArrayList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z10;
        super.onDraw(canvas);
        ArrayList arrayList = this.f32142a;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                BitmapDrawable bitmapDrawable = aVar.f32143a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                if (aVar.f32153k) {
                    z10 = false;
                } else {
                    float fMax = aVar.f32152j ? Math.max(0.0f, Math.min(1.0f, (drawingTime - aVar.f32151i) / aVar.f32147e)) : 0.0f;
                    Interpolator interpolator = aVar.f32146d;
                    float interpolation = interpolator == null ? fMax : interpolator.getInterpolation(fMax);
                    int i10 = (int) (aVar.f32149g * interpolation);
                    Rect rect = aVar.f32148f;
                    int i11 = rect.top + i10;
                    Rect rect2 = aVar.f32145c;
                    rect2.top = i11;
                    rect2.bottom = rect.bottom + i10;
                    float fA = P.a(aVar.f32150h, 1.0f, interpolation, 1.0f);
                    aVar.f32144b = fA;
                    BitmapDrawable bitmapDrawable2 = aVar.f32143a;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (fA * 255.0f));
                        bitmapDrawable2.setBounds(rect2);
                    }
                    if (aVar.f32152j && fMax >= 1.0f) {
                        aVar.f32153k = true;
                        f fVar = aVar.l;
                        if (fVar != null) {
                            i iVar = fVar.f32192b;
                            iVar.f32239l0.remove(fVar.f32191a);
                            iVar.f32233h0.notifyDataSetChanged();
                        }
                    }
                    z10 = !aVar.f32153k;
                }
                if (!z10) {
                    it.remove();
                }
            }
        }
    }
}
