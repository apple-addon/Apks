package p198J6;

import java.util.HashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: J6.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2848r {

    /* JADX INFO: renamed from: a */
    public final HashMap<String, a> f9346a = new HashMap<>();

    /* JADX INFO: renamed from: J6.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f9347a;

        /* JADX INFO: renamed from: b */
        public final int f9348b;

        public a(long j10, int i10) {
            this.f9347a = j10;
            this.f9348b = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m4697a(String storeId) {
        C19981l.m26525g(storeId, "storeId");
        a aVar = this.f9346a.get(storeId);
        if (aVar != null) {
            return aVar.f9347a;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m4698b(boolean z10, String storeId, long j10) {
        C19981l.m26525g(storeId, "storeId");
        HashMap<String, a> map = this.f9346a;
        a aVar = map.get(storeId);
        if (aVar == null) {
            map.put(storeId, new a(j10, z10 ? 1 : 0));
            return;
        }
        int i10 = aVar.f9348b;
        if (z10) {
            i10++;
        }
        long j11 = aVar.f9347a;
        if (j11 != 0) {
            j10 = j11;
        }
        map.put(storeId, new a(j10, i10));
    }
}
