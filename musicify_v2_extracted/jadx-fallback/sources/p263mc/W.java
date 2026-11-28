package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W implements p219k6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f65340a;

    public W(kotlin.jvm.internal.F r1) {
            r0 = this;
            r0.<init>()
            r0.f65340a = r1
            return
    }

    @Override // p219k6.a
    public final void a(android.graphics.drawable.Drawable r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable"
            kotlin.jvm.internal.l.e(r2, r0)
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            android.graphics.Bitmap r2 = r2.getBitmap()
            kotlin.jvm.internal.F r1 = r1.f65340a
            r1.f62969a = r2
            return
    }

    @Override // p219k6.a
    public final void b(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return
    }
}
