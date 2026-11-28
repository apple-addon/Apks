package J6;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, a> f9234a = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9236b;

        public a(long j10, int i10) {
            this.f9235a = j10;
            this.f9236b = i10;
        }
    }

    public final long a(String storeId) {
        kotlin.jvm.internal.l.g(storeId, "storeId");
        a aVar = this.f9234a.get(storeId);
        if (aVar != null) {
            return aVar.f9235a;
        }
        return 0L;
    }

    public final void b(boolean z10, String storeId, long j10) {
        kotlin.jvm.internal.l.g(storeId, "storeId");
        HashMap<String, a> map = this.f9234a;
        a aVar = map.get(storeId);
        if (aVar == null) {
            map.put(storeId, new a(j10, z10 ? 1 : 0));
            return;
        }
        int i10 = aVar.f9236b;
        if (z10) {
            i10++;
        }
        long j11 = aVar.f9235a;
        if (j11 != 0) {
            j10 = j11;
        }
        map.put(storeId, new a(j10, i10));
    }
}
