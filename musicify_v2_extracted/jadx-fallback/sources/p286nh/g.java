package p286nh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f66089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.renderscript.RenderScript f66090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.renderscript.ScriptIntrinsicBlur f66091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.renderscript.Allocation f66092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66094f;

    public g(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 2
            r0.<init>(r1)
            r2.f66089a = r0
            r0 = -1
            r2.f66093e = r0
            r2.f66094f = r0
            android.renderscript.RenderScript r3 = android.renderscript.RenderScript.create(r3)
            r2.f66090b = r3
            android.renderscript.Element r0 = android.renderscript.Element.U8_4(r3)
            android.renderscript.ScriptIntrinsicBlur r3 = android.renderscript.ScriptIntrinsicBlur.create(r3, r0)
            r2.f66091c = r3
            return
    }

    public final android.graphics.Bitmap a(android.graphics.Bitmap r6, float r7) {
            r5 = this;
            android.renderscript.RenderScript r0 = r5.f66090b
            android.renderscript.ScriptIntrinsicBlur r1 = r5.f66091c
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createFromBitmap(r0, r6)     // Catch: java.lang.Exception -> L53
            int r3 = r6.getHeight()     // Catch: java.lang.Exception -> L53
            int r4 = r5.f66094f     // Catch: java.lang.Exception -> L53
            if (r3 != r4) goto L1a
            int r3 = r6.getWidth()     // Catch: java.lang.Exception -> L53
            int r4 = r5.f66093e     // Catch: java.lang.Exception -> L53
            if (r3 != r4) goto L1a
            r3 = 1
            goto L1b
        L1a:
            r3 = 0
        L1b:
            if (r3 != 0) goto L3a
            android.renderscript.Allocation r3 = r5.f66092d     // Catch: java.lang.Exception -> L53
            if (r3 == 0) goto L24
            r3.destroy()     // Catch: java.lang.Exception -> L53
        L24:
            android.renderscript.Type r3 = r2.getType()     // Catch: java.lang.Exception -> L53
            android.renderscript.Allocation r0 = android.renderscript.Allocation.createTyped(r0, r3)     // Catch: java.lang.Exception -> L53
            r5.f66092d = r0     // Catch: java.lang.Exception -> L53
            int r0 = r6.getWidth()     // Catch: java.lang.Exception -> L53
            r5.f66093e = r0     // Catch: java.lang.Exception -> L53
            int r0 = r6.getHeight()     // Catch: java.lang.Exception -> L53
            r5.f66094f = r0     // Catch: java.lang.Exception -> L53
        L3a:
            r0 = 1103626240(0x41c80000, float:25.0)
            float r7 = java.lang.Math.min(r7, r0)     // Catch: java.lang.Exception -> L53
            r1.setRadius(r7)     // Catch: java.lang.Exception -> L53
            r1.setInput(r2)     // Catch: java.lang.Exception -> L53
            android.renderscript.Allocation r7 = r5.f66092d     // Catch: java.lang.Exception -> L53
            r1.forEach(r7)     // Catch: java.lang.Exception -> L53
            android.renderscript.Allocation r5 = r5.f66092d     // Catch: java.lang.Exception -> L53
            r5.copyTo(r6)     // Catch: java.lang.Exception -> L53
            r2.destroy()     // Catch: java.lang.Exception -> L53
        L53:
            return r6
    }
}
