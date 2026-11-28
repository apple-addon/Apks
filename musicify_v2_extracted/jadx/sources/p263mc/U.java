package p263mc;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p219k6.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f65335a;

    public U(F f10) {
        this.f65335a = f10;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, android.graphics.Bitmap] */
    @Override // p219k6.a
    public final void a(Drawable drawable) {
        l.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        this.f65335a.f62969a = ((BitmapDrawable) drawable).getBitmap();
    }

    @Override // p219k6.a
    public final void b(Drawable drawable) {
    }
}
