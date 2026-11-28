package p658gc;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: gc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18718g {

    /* JADX INFO: renamed from: a */
    public static final a f60277a = new a();

    /* JADX INFO: renamed from: b */
    public static C18718g f60278b;

    /* JADX INFO: renamed from: gc.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized void m24837a() {
        synchronized (f60277a) {
            try {
                if (f60278b == null) {
                    f60278b = new C18718g();
                }
                if (f60278b == null) {
                    C19981l.m26531m("instance");
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
