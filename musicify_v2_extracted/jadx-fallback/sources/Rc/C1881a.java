package Rc;

/* JADX INFO: renamed from: Rc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1881a<DataType> implements Ic.k<DataType, android.graphics.drawable.BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.k<DataType, android.graphics.Bitmap> f17099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.res.Resources f17100b;

    public C1881a(android.content.res.Resources r1, Ic.k<DataType, android.graphics.Bitmap> r2) {
            r0 = this;
            r0.<init>()
            r0.f17100b = r1
            r0.f17099a = r2
            return
    }

    @Override // Ic.k
    public final boolean a(DataType r1, Ic.i r2) throws java.io.IOException {
            r0 = this;
            Ic.k<DataType, android.graphics.Bitmap> r0 = r0.f17099a
            boolean r0 = r0.a(r1, r2)
            return r0
    }

    @Override // Ic.k
    public final Kc.v<android.graphics.drawable.BitmapDrawable> b(DataType r2, int r3, int r4, Ic.i r5) throws java.io.IOException {
            r1 = this;
            Ic.k<DataType, android.graphics.Bitmap> r0 = r1.f17099a
            Kc.v r2 = r0.b(r2, r3, r4, r5)
            if (r2 != 0) goto La
            r1 = 0
            return r1
        La:
            Rc.v r3 = new Rc.v
            android.content.res.Resources r1 = r1.f17100b
            r3.<init>(r1, r2)
            return r3
    }
}
