package p103ed;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f57233a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f57235c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y f57236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57237b;

        public a(Y y10, int i10) {
            this.f57236a = y10;
            this.f57237b = i10;
        }
    }

    public i(long j10) {
        this.f57234b = j10;
    }

    public final synchronized Y a(T t9) {
        a aVar;
        aVar = (a) this.f57233a.get(t9);
        return aVar != null ? aVar.f57236a : null;
    }

    public int b(Y y10) {
        return 1;
    }

    public final synchronized Y d(T t9, Y y10) {
        int iB = b(y10);
        long j10 = iB;
        if (j10 >= this.f57234b) {
            c(t9, y10);
            return null;
        }
        if (y10 != null) {
            this.f57235c += j10;
        }
        a aVar = (a) this.f57233a.put(t9, y10 == null ? null : new a(y10, iB));
        if (aVar != null) {
            this.f57235c -= (long) aVar.f57237b;
            if (!aVar.f57236a.equals(y10)) {
                c(t9, aVar.f57236a);
            }
        }
        e(this.f57234b);
        return aVar != null ? aVar.f57236a : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void e(long j10) {
        while (this.f57235c > j10) {
            Iterator it = this.f57233a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f57235c -= (long) aVar.f57237b;
            Object key = entry.getKey();
            it.remove();
            c(key, aVar.f57236a);
        }
    }

    public void c(T t9, Y y10) {
    }
}
