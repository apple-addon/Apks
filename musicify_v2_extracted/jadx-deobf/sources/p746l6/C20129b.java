package p746l6;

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
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p523Z5.C8221h;
import p708j6.AbstractC19315a;
import p708j6.C19321g;
import p708j6.EnumC19320f;
import p837qi.C22829a;

/* JADX INFO: renamed from: l6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20129b implements InterfaceC20130c {

    /* JADX INFO: renamed from: a */
    public final float f65055a;

    /* JADX INFO: renamed from: b */
    public final float f65056b;

    /* JADX INFO: renamed from: c */
    public final float f65057c;

    /* JADX INFO: renamed from: d */
    public final float f65058d;

    /* JADX INFO: renamed from: e */
    public final String f65059e;

    public C20129b() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: a */
    public final String mo8649a() {
        return this.f65059e;
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: b */
    public final Bitmap mo8650b(Bitmap bitmap, C19321g c19321g) {
        Pair pair;
        Paint paint = new Paint(3);
        if (C19981l.m26521c(c19321g, C19321g.f61795c)) {
            pair = new Pair(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        } else {
            AbstractC19315a abstractC19315a = c19321g.f61796a;
            boolean z10 = abstractC19315a instanceof AbstractC19315a.a;
            AbstractC19315a abstractC19315a2 = c19321g.f61797b;
            if (z10 && (abstractC19315a2 instanceof AbstractC19315a.a)) {
                pair = new Pair(Integer.valueOf(((AbstractC19315a.a) abstractC19315a).f61790a), Integer.valueOf(((AbstractC19315a.a) abstractC19315a2).f61790a));
            } else {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                AbstractC19315a abstractC19315a3 = c19321g.f61796a;
                double dM10761a = C8221h.m10761a(width, height, abstractC19315a3 instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a3).f61790a : Integer.MIN_VALUE, abstractC19315a2 instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a2).f61790a : Integer.MIN_VALUE, EnumC19320f.FILL);
                pair = new Pair(Integer.valueOf(C22829a.m29133a(((double) bitmap.getWidth()) * dM10761a)), Integer.valueOf(C22829a.m29133a(dM10761a * ((double) bitmap.getHeight()))));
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
        float fM10761a = (float) C8221h.m10761a(bitmap.getWidth(), bitmap.getHeight(), iIntValue, iIntValue2, EnumC19320f.FILL);
        float f10 = 2;
        matrix.setTranslate((iIntValue - (bitmap.getWidth() * fM10761a)) / f10, (iIntValue2 - (bitmap.getHeight() * fM10761a)) / f10);
        matrix.preScale(fM10761a, fM10761a);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        float f11 = this.f65055a;
        float f12 = this.f65056b;
        float f13 = this.f65058d;
        float f14 = this.f65057c;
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
        if (!(obj instanceof C20129b)) {
            return false;
        }
        C20129b c20129b = (C20129b) obj;
        return this.f65055a == c20129b.f65055a && this.f65056b == c20129b.f65056b && this.f65057c == c20129b.f65057c && this.f65058d == c20129b.f65058d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f65058d) + C1361g.m2290b(this.f65057c, C1361g.m2290b(this.f65056b, Float.hashCode(this.f65055a) * 31, 31), 31);
    }

    public C20129b(float f10, float f11, float f12, float f13) {
        this.f65055a = f10;
        this.f65056b = f11;
        this.f65057c = f12;
        this.f65058d = f13;
        if (f10 < 0.0f || f11 < 0.0f || f12 < 0.0f || f13 < 0.0f) {
            throw new IllegalArgumentException("All radii must be >= 0.");
        }
        this.f65059e = C20129b.class.getName() + '-' + f10 + ',' + f11 + ',' + f12 + ',' + f13;
    }
}
