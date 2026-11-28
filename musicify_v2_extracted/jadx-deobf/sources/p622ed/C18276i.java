package p622ed;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: ed.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C18276i<T, Y> {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f58750a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b */
    public final long f58751b;

    /* JADX INFO: renamed from: c */
    public long f58752c;

    /* JADX INFO: renamed from: ed.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Y> {

        /* JADX INFO: renamed from: a */
        public final Y f58753a;

        /* JADX INFO: renamed from: b */
        public final int f58754b;

        public a(Y y10, int i10) {
            this.f58753a = y10;
            this.f58754b = i10;
        }
    }

    public C18276i(long j10) {
        this.f58751b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Y m24283a(T t9) {
        a aVar;
        aVar = (a) this.f58750a.get(t9);
        return aVar != null ? aVar.f58753a : null;
    }

    /* JADX INFO: renamed from: b */
    public int mo5721b(Y y10) {
        return 1;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Y m24284d(T t9, Y y10) {
        int iMo5721b = mo5721b(y10);
        long j10 = iMo5721b;
        if (j10 >= this.f58751b) {
            mo5722c(t9, y10);
            return null;
        }
        if (y10 != null) {
            this.f58752c += j10;
        }
        a aVar = (a) this.f58750a.put(t9, y10 == null ? null : new a(y10, iMo5721b));
        if (aVar != null) {
            this.f58752c -= (long) aVar.f58754b;
            if (!aVar.f58753a.equals(y10)) {
                mo5722c(t9, aVar.f58753a);
            }
        }
        m24285e(this.f58751b);
        return aVar != null ? aVar.f58753a : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final synchronized void m24285e(long j10) {
        while (this.f58752c > j10) {
            Iterator it = this.f58750a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f58752c -= (long) aVar.f58754b;
            Object key = entry.getKey();
            it.remove();
            mo5722c(key, aVar.f58753a);
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo5722c(T t9, Y y10) {
    }
}
