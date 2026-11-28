package p683i1;

import java.util.ArrayList;
import p108F.C1226u;

/* JADX INFO: renamed from: i1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19067j {

    /* JADX INFO: renamed from: a */
    public final C1226u<C19081x> f61059a;

    /* JADX INFO: renamed from: b */
    public final C19083z f61060b;

    /* JADX INFO: renamed from: c */
    public boolean f61061c;

    public C19067j(C1226u<C19081x> c1226u, C19083z c19083z) {
        this.f61059a = c1226u;
        this.f61060b = c19083z;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m25283a(long j10) {
        Object obj;
        ArrayList arrayList = this.f61060b.f61112a;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            if (C19080w.m25295a(((C19039A) obj).f60970a, j10)) {
                break;
            }
            i10++;
        }
        C19039A c19039a = (C19039A) obj;
        if (c19039a != null) {
            return c19039a.f60977h;
        }
        return false;
    }
}
