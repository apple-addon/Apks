package Cd;

import U0.f;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f2128a;

    public b(a aVar) {
        this.f2128a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable d10) {
        l.g(d10, "d");
        a aVar = this.f2128a;
        aVar.f2123g.setValue(Integer.valueOf(((Number) aVar.f2123g.getValue()).intValue() + 1));
        Object obj = c.f2129a;
        Drawable drawable = aVar.f2122f;
        aVar.f2124h.setValue(new f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : J2.a.b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable d10, Runnable what, long j10) {
        l.g(d10, "d");
        l.g(what, "what");
        ((Handler) c.f2129a.getValue()).postAtTime(what, j10);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable d10, Runnable what) {
        l.g(d10, "d");
        l.g(what, "what");
        ((Handler) c.f2129a.getValue()).removeCallbacks(what);
    }
}
