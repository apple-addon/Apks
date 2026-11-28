package p144gc;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f58720a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f58721b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public static final synchronized void a() {
        synchronized (f58720a) {
            try {
                if (f58721b == null) {
                    f58721b = new g();
                }
                if (f58721b == null) {
                    l.m("instance");
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
