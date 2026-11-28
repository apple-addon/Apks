package p238l6;

import Z5.h;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p198j6.a;
import p198j6.f;
import p198j6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f63431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f63432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f63433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f63434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f63435e;

    public b() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p238l6.c
    public final String a() {
        return this.f63435e;
    }

    @Override // p238l6.c
    public final Bitmap b(Bitmap bitmap, g gVar) {
        Pair pair;
        Paint paint = new Paint(3);
        if (l.c(gVar, g.f60224c)) {
            pair = new Pair(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        } else {
            a aVar = gVar.f60225a;
            boolean z10 = aVar instanceof a.C0719a;
            a aVar2 = gVar.f60226b;
            if (z10 && (aVar2 instanceof a.C0719a)) {
                pair = new Pair(Integer.valueOf(((a.C0719a) aVar).f60219a), Integer.valueOf(((a.C0719a) aVar2).f60219a));
            } else {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                a aVar3 = gVar.f60225a;
                double dA = h.a(width, height, aVar3 instanceof a.C0719a ? ((a.C0719a) aVar3).f60219a : Integer.MIN_VALUE, aVar2 instanceof a.C0719a ? ((a.C0719a) aVar2).f60219a : Integer.MIN_VALUE, f.FILL);
                pair = new Pair(Integer.valueOf(p347qi.a.a(((double) bitmap.getWidth()) * dA)), Integer.valueOf(p347qi.a.a(dA * ((double) bitmap.getHeight()))));
            }
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue2, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Matrix matrix = new Matrix();
        float fA = (float) h.a(bitmap.getWidth(), bitmap.getHeight(), iIntValue, iIntValue2, f.FILL);
        float f10 = 2;
        matrix.setTranslate((iIntValue - (bitmap.getWidth() * fA)) / f10, (iIntValue2 - (bitmap.getHeight() * fA)) / f10);
        matrix.preScale(fA, fA);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        float f11 = this.f63431a;
        float f12 = this.f63432b;
        float f13 = this.f63434d;
        float f14 = this.f63433c;
        float[] fArr = {f11, f11, f12, f12, f13, f13, f14, f14};
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f63431a == bVar.f63431a && this.f63432b == bVar.f63432b && this.f63433c == bVar.f63433c && this.f63434d == bVar.f63434d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f63434d) + F9.g.b(this.f63433c, F9.g.b(this.f63432b, Float.hashCode(this.f63431a) * 31, 31), 31);
    }

    public b(float f10, float f11, float f12, float f13) {
        this.f63431a = f10;
        this.f63432b = f11;
        this.f63433c = f12;
        this.f63434d = f13;
        if (f10 < 0.0f || f11 < 0.0f || f12 < 0.0f || f13 < 0.0f) {
            throw new IllegalArgumentException("All radii must be >= 0.");
        }
        this.f63435e = b.class.getName() + '-' + f10 + ',' + f11 + ',' + f12 + ',' + f13;
    }
}
