package p725k2;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: k2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19651k extends AbstractC19655o {

    /* JADX INFO: renamed from: b */
    public IconCompat f63383b;

    /* JADX INFO: renamed from: c */
    public IconCompat f63384c;

    /* JADX INFO: renamed from: d */
    public boolean f63385d;

    /* JADX INFO: renamed from: k2.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m26221a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
            bigPictureStyle.bigLargeIcon(icon);
        }
    }

    /* JADX INFO: renamed from: k2.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m26222a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
            bigPictureStyle.bigPicture(icon);
        }

        /* JADX INFO: renamed from: b */
        public static void m26223b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
            bigPictureStyle.setContentDescription(charSequence);
        }

        /* JADX INFO: renamed from: c */
        public static void m26224c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
            bigPictureStyle.showBigPictureWhenCollapsed(z10);
        }
    }

    @Override // p725k2.AbstractC19655o
    /* JADX INFO: renamed from: b */
    public final void mo4458b(C19656p c19656p) {
        Bitmap bitmap;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(c19656p.f63412a).setBigContentTitle(null);
        IconCompat iconCompat = this.f63383b;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                b.m26222a(bigContentTitle, iconCompat.m11646i());
            } else if (iconCompat.m11643f() == 1) {
                IconCompat iconCompat2 = this.f63383b;
                int i10 = iconCompat2.f30944a;
                if (i10 == -1) {
                    Object obj = iconCompat2.f30945b;
                    bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i10 == 1) {
                    bitmap = (Bitmap) iconCompat2.f30945b;
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                    }
                    Bitmap bitmap2 = (Bitmap) iconCompat2.f30945b;
                    int iMin = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.6666667f);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint(3);
                    float f10 = iMin;
                    float f11 = 0.5f * f10;
                    float f12 = 0.9166667f * f11;
                    float f13 = 0.010416667f * f10;
                    paint.setColor(0);
                    paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
                    canvas.drawCircle(f11, f11, f12, paint);
                    paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
                    canvas.drawCircle(f11, f11, f12, paint);
                    paint.clearShadowLayer();
                    paint.setColor(-16777216);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    matrix.setTranslate((-(bitmap2.getWidth() - iMin)) / 2.0f, (-(bitmap2.getHeight() - iMin)) / 2.0f);
                    bitmapShader.setLocalMatrix(matrix);
                    paint.setShader(bitmapShader);
                    canvas.drawCircle(f11, f11, f12, paint);
                    canvas.setBitmap(null);
                    bitmap = bitmapCreateBitmap;
                }
                bigContentTitle = bigContentTitle.bigPicture(bitmap);
            }
        }
        if (this.f63385d) {
            IconCompat iconCompat3 = this.f63384c;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                a.m26221a(bigContentTitle, iconCompat3.m11646i());
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            b.m26224c(bigContentTitle, false);
            b.m26223b(bigContentTitle, null);
        }
    }

    @Override // p725k2.AbstractC19655o
    /* JADX INFO: renamed from: c */
    public final String mo26220c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
