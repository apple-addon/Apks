package p781nh;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: renamed from: nh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C20882g {

    /* JADX INFO: renamed from: b */
    public final RenderScript f67750b;

    /* JADX INFO: renamed from: c */
    public final ScriptIntrinsicBlur f67751c;

    /* JADX INFO: renamed from: d */
    public Allocation f67752d;

    /* JADX INFO: renamed from: a */
    public final Paint f67749a = new Paint(2);

    /* JADX INFO: renamed from: e */
    public int f67753e = -1;

    /* JADX INFO: renamed from: f */
    public int f67754f = -1;

    public C20882g(Context context) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        this.f67750b = renderScriptCreate;
        this.f67751c = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m27444a(Bitmap bitmap, float f10) {
        RenderScript renderScript = this.f67750b;
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f67751c;
        try {
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmap);
            if (!(bitmap.getHeight() == this.f67754f && bitmap.getWidth() == this.f67753e)) {
                Allocation allocation = this.f67752d;
                if (allocation != null) {
                    allocation.destroy();
                }
                this.f67752d = Allocation.createTyped(renderScript, allocationCreateFromBitmap.getType());
                this.f67753e = bitmap.getWidth();
                this.f67754f = bitmap.getHeight();
            }
            scriptIntrinsicBlur.setRadius(Math.min(f10, 25.0f));
            scriptIntrinsicBlur.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlur.forEach(this.f67752d);
            this.f67752d.copyTo(bitmap);
            allocationCreateFromBitmap.destroy();
        } catch (Exception unused) {
        }
        return bitmap;
    }
}
