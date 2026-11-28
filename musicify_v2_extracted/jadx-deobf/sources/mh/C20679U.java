package mh;

import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.renderscript.Type;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p190Ij.C2430b;
import p334Pj.C4677c;
import p334Pj.C4685k;

/* JADX INFO: renamed from: mh.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20679U {

    /* JADX INFO: renamed from: a */
    public final RenderScript f67190a;

    /* JADX INFO: renamed from: b */
    public final long f67191b;

    /* JADX INFO: renamed from: c */
    public final ScriptIntrinsicBlur f67192c;

    /* JADX INFO: renamed from: d */
    public final Allocation f67193d;

    /* JADX INFO: renamed from: e */
    public final Allocation f67194e;

    /* JADX INFO: renamed from: f */
    public final Bitmap f67195f;

    /* JADX INFO: renamed from: g */
    public final C4677c f67196g;

    /* JADX INFO: renamed from: h */
    public boolean f67197h;

    public C20679U(RenderScript rs, long j10) {
        C19981l.m26525g(rs, "rs");
        this.f67190a = rs;
        this.f67191b = j10;
        this.f67196g = C4685k.m6971a(-1, 6, null);
        int i10 = (int) (j10 >> 32);
        int i11 = (i10 % 4) + i10;
        int i12 = (int) (j10 & 4294967295L);
        int i13 = (i12 % 4) + i12;
        Allocation allocationCreateTyped = Allocation.createTyped(rs, new Type.Builder(rs, Element.U8_4(rs)).setX(i11).setY(i13).create(), 33);
        this.f67193d = allocationCreateTyped;
        allocationCreateTyped.setOnBufferAvailableListener(new Allocation.OnBufferAvailableListener() { // from class: mh.T
            @Override // android.renderscript.Allocation.OnBufferAvailableListener
            public final void onBufferAvailable(Allocation allocation) {
                C20679U c20679u = this.f67189a;
                if (c20679u.f67197h) {
                    return;
                }
                allocation.ioReceive();
                C2430b.m3835i(c20679u.f67196g, Unit.f64582a);
            }
        });
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i13, Bitmap.Config.ARGB_8888);
        this.f67195f = bitmapCreateBitmap;
        this.f67194e = Allocation.createFromBitmap(rs, bitmapCreateBitmap);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(rs, Element.U8_4(rs));
        this.f67192c = scriptIntrinsicBlurCreate;
        scriptIntrinsicBlurCreate.setInput(allocationCreateTyped);
    }
}
