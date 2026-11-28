package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements p052c6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f36572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f36573b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c6.h.a<android.graphics.drawable.Drawable> {
        @Override // c6.h.a
        public final p052c6.h a(java.lang.Object r1, p178i6.k r2) {
                r0 = this;
                android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
                c6.e r0 = new c6.e
                r0.<init>(r1, r2)
                return r0
        }
    }

    public e(android.graphics.drawable.Drawable r1, p178i6.k r2) {
            r0 = this;
            r0.<init>()
            r0.f36572a = r1
            r0.f36573b = r2
            return
    }

    @Override // p052c6.h
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super p052c6.g> r7) {
            r6 = this;
            android.graphics.drawable.Drawable r7 = r6.f36572a
            android.graphics.Bitmap$Config[] r0 = p276n6.g.f65741a
            boolean r0 = r7 instanceof android.graphics.drawable.VectorDrawable
            if (r0 != 0) goto Lf
            boolean r0 = r7 instanceof p451w5.f
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            c6.f r1 = new c6.f
            if (r0 == 0) goto L2e
            i6.k r6 = r6.f36573b
            android.graphics.Bitmap$Config r2 = r6.f59637b
            j6.g r3 = r6.f59639d
            j6.f r4 = r6.f59640e
            boolean r5 = r6.f59641f
            android.graphics.Bitmap r7 = p276n6.i.a(r7, r2, r3, r4, r5)
            android.content.Context r6 = r6.f59636a
            android.content.res.Resources r6 = r6.getResources()
            android.graphics.drawable.BitmapDrawable r2 = new android.graphics.drawable.BitmapDrawable
            r2.<init>(r6, r7)
            r7 = r2
        L2e:
            Z5.f r6 = Z5.f.MEMORY
            r1.<init>(r7, r0, r6)
            return r1
    }
}
