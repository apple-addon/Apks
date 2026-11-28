package p349r;

import android.os.Handler;
import android.os.Looper;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC4927f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c f74649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f74650d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f74651e = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f74652b;

    public c() {
        super(24);
        this.f74652b = new d();
    }

    public static c h1() {
        if (f74649c != null) {
            return f74649c;
        }
        synchronized (c.class) {
            try {
                if (f74649c == null) {
                    f74649c = new c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f74649c;
    }

    public final void i1(Runnable runnable) {
        d dVar = this.f74652b;
        if (dVar.f74655d == null) {
            synchronized (dVar.f74653b) {
                try {
                    if (dVar.f74655d == null) {
                        dVar.f74655d = Handler.createAsync(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        dVar.f74655d.post(runnable);
    }
}
