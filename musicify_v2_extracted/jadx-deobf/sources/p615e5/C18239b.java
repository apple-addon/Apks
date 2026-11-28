package p615e5;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: e5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18239b {

    /* JADX INFO: renamed from: c */
    public static final a f58631c = new a();

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f58632d = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f58633a;

    /* JADX INFO: renamed from: b */
    public final C18240c f58634b;

    /* JADX INFO: renamed from: e5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C18239b(String filename, boolean z10) {
        ReentrantLock reentrantLock;
        C19981l.m26525g(filename, "filename");
        synchronized (f58631c) {
            try {
                LinkedHashMap linkedHashMap = f58632d;
                Object reentrantLock2 = linkedHashMap.get(filename);
                if (reentrantLock2 == null) {
                    reentrantLock2 = new ReentrantLock();
                    linkedHashMap.put(filename, reentrantLock2);
                }
                reentrantLock = (ReentrantLock) reentrantLock2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f58633a = reentrantLock;
        this.f58634b = z10 ? new C18240c(filename) : null;
    }
}
