package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p052c6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Bitmap f36566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f36567b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c6.h.a<android.graphics.Bitmap> {
        @Override // c6.h.a
        public final p052c6.h a(java.lang.Object r1, p178i6.k r2) {
                r0 = this;
                android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                c6.b r0 = new c6.b
                r0.<init>(r1, r2)
                return r0
        }
    }

    public b(android.graphics.Bitmap r1, p178i6.k r2) {
            r0 = this;
            r0.<init>()
            r0.f36566a = r1
            r0.f36567b = r2
            return
    }

    @Override // p052c6.h
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super p052c6.g> r3) {
            r2 = this;
            c6.f r3 = new c6.f
            i6.k r0 = r2.f36567b
            android.content.Context r0 = r0.f59636a
            android.content.res.Resources r0 = r0.getResources()
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            android.graphics.Bitmap r2 = r2.f36566a
            r1.<init>(r0, r2)
            r2 = 0
            Z5.f r0 = Z5.f.MEMORY
            r3.<init>(r1, r2, r0)
            return r3
    }
}
