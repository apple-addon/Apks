package p095e5;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f57116c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f57117d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f57118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f57119b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public b(String filename, boolean z10) {
        ReentrantLock reentrantLock;
        l.g(filename, "filename");
        synchronized (f57116c) {
            try {
                LinkedHashMap linkedHashMap = f57117d;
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
        this.f57118a = reentrantLock;
        this.f57119b = z10 ? new c(filename) : null;
    }
}
