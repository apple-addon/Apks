package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.renderscript.RenderScript f65534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f65535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.renderscript.ScriptIntrinsicBlur f65536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.renderscript.Allocation f65537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.renderscript.Allocation f65538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Bitmap f65539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Pj.c f65540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f65541h;

    public U(android.renderscript.RenderScript r5, long r6) {
            r4 = this;
            java.lang.String r0 = "rs"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>()
            r4.f65534a = r5
            r4.f65535b = r6
            r0 = -1
            r1 = 0
            r2 = 6
            Pj.c r0 = Pj.k.a(r0, r2, r1)
            r4.f65540g = r0
            r0 = 32
            long r0 = r6 >> r0
            int r0 = (int) r0
            int r1 = r0 % 4
            int r1 = r1 + r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            int r7 = r6 % 4
            int r7 = r7 + r6
            android.renderscript.Type$Builder r6 = new android.renderscript.Type$Builder
            android.renderscript.Element r0 = android.renderscript.Element.U8_4(r5)
            r6.<init>(r5, r0)
            android.renderscript.Type$Builder r6 = r6.setX(r1)
            android.renderscript.Type$Builder r6 = r6.setY(r7)
            android.renderscript.Type r6 = r6.create()
            r0 = 33
            android.renderscript.Allocation r6 = android.renderscript.Allocation.createTyped(r5, r6, r0)
            r4.f65537d = r6
            mh.T r0 = new mh.T
            r0.<init>(r4)
            r6.setOnBufferAvailableListener(r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r1, r7, r0)
            r4.f65539f = r7
            android.renderscript.Allocation r7 = android.renderscript.Allocation.createFromBitmap(r5, r7)
            r4.f65538e = r7
            android.renderscript.Element r7 = android.renderscript.Element.U8_4(r5)
            android.renderscript.ScriptIntrinsicBlur r5 = android.renderscript.ScriptIntrinsicBlur.create(r5, r7)
            r4.f65536c = r5
            r5.setInput(r6)
            return
    }
}
