package p286nh;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RenderScript f66090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScriptIntrinsicBlur f66091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Allocation f66092d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f66089a = new Paint(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66093e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66094f = -1;

    public g(Context context) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        this.f66090b = renderScriptCreate;
        this.f66091c = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    public final Bitmap a(Bitmap bitmap, float f10) {
        RenderScript renderScript = this.f66090b;
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f66091c;
        try {
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmap);
            if (!(bitmap.getHeight() == this.f66094f && bitmap.getWidth() == this.f66093e)) {
                Allocation allocation = this.f66092d;
                if (allocation != null) {
                    allocation.destroy();
                }
                this.f66092d = Allocation.createTyped(renderScript, allocationCreateFromBitmap.getType());
                this.f66093e = bitmap.getWidth();
                this.f66094f = bitmap.getHeight();
            }
            scriptIntrinsicBlur.setRadius(Math.min(f10, 25.0f));
            scriptIntrinsicBlur.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlur.forEach(this.f66092d);
            this.f66092d.copyTo(bitmap);
            allocationCreateFromBitmap.destroy();
        } catch (Exception unused) {
        }
        return bitmap;
    }
}
