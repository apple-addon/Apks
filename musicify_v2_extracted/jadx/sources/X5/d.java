package X5;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.a<p138g6.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.a f25800a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g.a aVar) {
        super(0);
        this.f25800a = aVar;
    }

    @Override // p308oi.a
    public final p138g6.b invoke() {
        int i10;
        int largeMemoryClass;
        Context context = this.f25800a.f25803a;
        Bitmap.Config[] configArr = p276n6.g.f65741a;
        double d10 = 0.2d;
        try {
            Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
            kotlin.jvm.internal.l.d(systemService);
            if (((ActivityManager) systemService).isLowRamDevice()) {
                d10 = 0.15d;
            }
        } catch (Exception unused) {
        }
        p138g6.f fVar = new p138g6.f();
        if (d10 > 0.0d) {
            Bitmap.Config[] configArr2 = p276n6.g.f65741a;
            try {
                Object systemService2 = context.getSystemService((Class<Object>) ActivityManager.class);
                kotlin.jvm.internal.l.d(systemService2);
                ActivityManager activityManager = (ActivityManager) systemService2;
                largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
            } catch (Exception unused2) {
                largeMemoryClass = 256;
            }
            double d11 = 1024;
            i10 = (int) (d10 * ((double) largeMemoryClass) * d11 * d11);
        } else {
            i10 = 0;
        }
        return new p138g6.d(i10 > 0 ? new p138g6.e(i10, fVar) : new p138g6.a(fVar), fVar);
    }
}
