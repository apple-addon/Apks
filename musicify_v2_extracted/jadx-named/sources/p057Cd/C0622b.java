package p057Cd;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import kotlin.jvm.internal.C19981l;
import p194J2.C2443a;
import p419U0.C6546f;

/* JADX INFO: renamed from: Cd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0622b implements Drawable.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0621a f2125a;

    public C0622b(C0621a c0621a) {
        this.f2125a = c0621a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable d10) {
        C19981l.m26525g(d10, "d");
        C0621a c0621a = this.f2125a;
        c0621a.f2120g.setValue(Integer.valueOf(((Number) c0621a.f2120g.getValue()).intValue() + 1));
        Object obj = C0623c.f2126a;
        Drawable drawable = c0621a.f2119f;
        c0621a.f2121h.setValue(new C6546f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : C2443a.m3839b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable d10, Runnable what, long j10) {
        C19981l.m26525g(d10, "d");
        C19981l.m26525g(what, "what");
        ((Handler) C0623c.f2126a.getValue()).postAtTime(what, j10);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable d10, Runnable what) {
        C19981l.m26525g(d10, "d");
        C19981l.m26525g(what, "what");
        ((Handler) C0623c.f2126a.getValue()).removeCallbacks(what);
    }
}
