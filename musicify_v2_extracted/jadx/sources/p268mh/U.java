package p268mh;

import Ij.b;
import Pj.c;
import Pj.k;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.renderscript.Type;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderScript f65534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f65535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScriptIntrinsicBlur f65536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Allocation f65537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Allocation f65538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bitmap f65539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f65540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f65541h;

    public U(RenderScript rs, long j10) {
        l.g(rs, "rs");
        this.f65534a = rs;
        this.f65535b = j10;
        this.f65540g = k.a(-1, 6, null);
        int i10 = (int) (j10 >> 32);
        int i11 = (i10 % 4) + i10;
        int i12 = (int) (j10 & 4294967295L);
        int i13 = (i12 % 4) + i12;
        Allocation allocationCreateTyped = Allocation.createTyped(rs, new Type.Builder(rs, Element.U8_4(rs)).setX(i11).setY(i13).create(), 33);
        this.f65537d = allocationCreateTyped;
        allocationCreateTyped.setOnBufferAvailableListener(new Allocation.OnBufferAvailableListener() { // from class: mh.T
            @Override // android.renderscript.Allocation.OnBufferAvailableListener
            public final void onBufferAvailable(Allocation allocation) {
                U u9 = this.f65533a;
                if (u9.f65541h) {
                    return;
                }
                allocation.ioReceive();
                b.i(u9.f65540g, Unit.f62964a);
            }
        });
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i13, Bitmap.Config.ARGB_8888);
        this.f65539f = bitmapCreateBitmap;
        this.f65538e = Allocation.createFromBitmap(rs, bitmapCreateBitmap);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(rs, Element.U8_4(rs));
        this.f65536c = scriptIntrinsicBlurCreate;
        scriptIntrinsicBlurCreate.setInput(allocationCreateTyped);
    }
}
