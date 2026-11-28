package p781nh;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import com.apple.android.music.R;

/* JADX INFO: renamed from: nh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20878c {

    /* JADX INFO: renamed from: a */
    public static Paint f67721a;

    /* JADX INFO: renamed from: a */
    public static void m27439a(Canvas canvas, Context context, int i10, int i11) {
        if (f67721a == null) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.blue_noise);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setAlpha(38);
            canvas2.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, paint);
            Paint paint2 = new Paint();
            f67721a = paint2;
            paint2.setAntiAlias(true);
            f67721a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            Paint paint3 = f67721a;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint3.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        }
        canvas.drawRect(0.0f, 0.0f, i10, i11, f67721a);
    }
}
