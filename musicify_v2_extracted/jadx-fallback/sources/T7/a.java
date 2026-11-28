package T7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f21159b;

    public a(int r3) {
            r2 = this;
            r2.<init>()
            r2.f21158a = r3
            java.lang.Class<T7.a> r0 = T7.a.class
            java.lang.String r0 = r0.getName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "-"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = "-0.75-2.0"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r2.f21159b = r3
            return
    }

    @Override // p238l6.c
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f21159b
            return r0
    }

    @Override // p238l6.c
    public final android.graphics.Bitmap b(android.graphics.Bitmap r3, p198j6.g r4) {
            r2 = this;
            j6.a r0 = r4.f60225a
            boolean r1 = r0 instanceof p198j6.a.C0719a
            if (r1 == 0) goto Lb
            j6.a$a r0 = (p198j6.a.C0719a) r0
            int r0 = r0.f60219a
            goto Lf
        Lb:
            int r0 = r3.getWidth()
        Lf:
            j6.a r4 = r4.f60226b
            boolean r1 = r4 instanceof p198j6.a.C0719a
            if (r1 == 0) goto L1a
            j6.a$a r4 = (p198j6.a.C0719a) r4
            int r4 = r4.f60219a
            goto L1e
        L1a:
            int r4 = r3.getHeight()
        L1e:
            int r2 = r2.f21158a
            r1 = 420(0x1a4, float:5.89E-43)
            if (r2 < r1) goto L27
            r2 = 1107296256(0x42000000, float:32.0)
            goto L29
        L27:
            r2 = 1094713344(0x41400000, float:12.0)
        L29:
            float r0 = (float) r0
            float r1 = r0 / r2
            float r4 = (float) r4
            float r2 = r4 / r2
            android.graphics.Bitmap r2 = com.apple.android.music.utils.C4160l0.d(r3, r1, r2)
            r3 = -1
            r1 = 1061158912(0x3f400000, float:0.75)
            com.apple.android.music.utils.C4160l0.a(r2, r3, r1)
            r3 = 1073741824(0x40000000, float:2.0)
            com.apple.android.music.utils.C4160l0.b(r2, r3)
            com.google.android.renderscript.Toolkit r3 = com.google.android.renderscript.Toolkit.f55374a
            kotlin.jvm.internal.l.d(r2)
            r1 = 25
            android.graphics.Bitmap r3 = com.google.android.renderscript.Toolkit.a(r3, r2, r1)
            android.graphics.Bitmap r4 = com.apple.android.music.utils.C4160l0.d(r3, r0, r4)
            r2.recycle()
            r3.recycle()
            kotlin.jvm.internal.l.d(r4)
            return r4
    }
}
