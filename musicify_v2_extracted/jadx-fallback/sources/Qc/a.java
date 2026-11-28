package Qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements android.graphics.ImageDecoder.OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rc.s f15812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.b f15815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rc.m f15816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f15817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ic.j f15818g;

    /* JADX INFO: renamed from: Qc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0170a implements android.graphics.ImageDecoder.OnPartialImageListener {
        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public final boolean onPartialImage(android.graphics.ImageDecoder.DecodeException r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    public a(int r2, int r3, Ic.i r4) {
            r1 = this;
            r1.<init>()
            Rc.s r0 = Rc.s.a()
            r1.f15812a = r0
            r1.f15813b = r2
            r1.f15814c = r3
            Ic.h<Ic.b> r2 = Rc.n.f17125f
            java.lang.Object r2 = r4.c(r2)
            Ic.b r2 = (Ic.b) r2
            r1.f15815d = r2
            Ic.h<Rc.m> r2 = Rc.m.f17123f
            java.lang.Object r2 = r4.c(r2)
            Rc.m r2 = (Rc.m) r2
            r1.f15816e = r2
            Ic.h<java.lang.Boolean> r2 = Rc.n.f17128i
            java.lang.Object r3 = r4.c(r2)
            if (r3 == 0) goto L37
            java.lang.Object r2 = r4.c(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L37
            r2 = 1
            goto L38
        L37:
            r2 = 0
        L38:
            r1.f15817f = r2
            Ic.h<Ic.j> r2 = Rc.n.f17126g
            java.lang.Object r2 = r4.c(r2)
            Ic.j r2 = (Ic.j) r2
            r1.f15818g = r2
            return
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(android.graphics.ImageDecoder r6, android.graphics.ImageDecoder.ImageInfo r7, android.graphics.ImageDecoder.Source r8) {
            r5 = this;
            Rc.s r8 = r5.f15812a
            int r0 = r5.f15813b
            int r1 = r5.f15814c
            boolean r2 = r5.f15817f
            r3 = 0
            boolean r8 = r8.b(r0, r1, r2, r3)
            if (r8 == 0) goto L14
            r8 = 3
            r6.setAllocator(r8)
            goto L18
        L14:
            r8 = 1
            r6.setAllocator(r8)
        L18:
            Ic.b r8 = r5.f15815d
            Ic.b r2 = Ic.b.PREFER_RGB_565
            if (r8 != r2) goto L21
            r6.setMemorySizePolicy(r3)
        L21:
            Qc.a$a r8 = new Qc.a$a
            r8.<init>()
            r6.setOnPartialImageListener(r8)
            android.util.Size r8 = r7.getSize()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r2) goto L35
            int r0 = r8.getWidth()
        L35:
            if (r1 != r2) goto L3b
            int r1 = r8.getHeight()
        L3b:
            int r2 = r8.getWidth()
            int r3 = r8.getHeight()
            Rc.m r4 = r5.f15816e
            float r0 = r4.b(r2, r3, r0, r1)
            int r1 = r8.getWidth()
            float r1 = (float) r1
            float r1 = r1 * r0
            int r1 = java.lang.Math.round(r1)
            int r2 = r8.getHeight()
            float r2 = (float) r2
            float r0 = r0 * r2
            int r0 = java.lang.Math.round(r0)
            java.lang.String r2 = "ImageDecoder"
            r3 = 2
            boolean r2 = android.util.Log.isLoggable(r2, r3)
            if (r2 == 0) goto L6c
            r8.getWidth()
            r8.getHeight()
        L6c:
            r6.setTargetSize(r1, r0)
            Ic.j r5 = r5.f15818g
            if (r5 == 0) goto L93
            Ic.j r8 = Ic.j.DISPLAY_P3
            if (r5 != r8) goto L8a
            android.graphics.ColorSpace r5 = r7.getColorSpace()
            if (r5 == 0) goto L8a
            android.graphics.ColorSpace r5 = r7.getColorSpace()
            boolean r5 = r5.isWideGamut()
            if (r5 == 0) goto L8a
            android.graphics.ColorSpace$Named r5 = android.graphics.ColorSpace.Named.DISPLAY_P3
            goto L8c
        L8a:
            android.graphics.ColorSpace$Named r5 = android.graphics.ColorSpace.Named.SRGB
        L8c:
            android.graphics.ColorSpace r5 = android.graphics.ColorSpace.get(r5)
            r6.setTargetColorSpace(r5)
        L93:
            return
    }
}
