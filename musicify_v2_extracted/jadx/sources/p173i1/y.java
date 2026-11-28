package p173i1;

import F.C1112u;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1112u<a> f59545a = new C1112u<>((Object) null);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f59546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f59547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f59548c;

        public a(long j10, long j11, boolean z10) {
            this.f59546a = j10;
            this.f59547b = j11;
            this.f59548c = z10;
        }
    }

    public final C5053j a(z zVar, androidx.compose.ui.platform.a aVar) {
        boolean z10;
        long j10;
        long j11;
        ArrayList arrayList = zVar.f59549a;
        C1112u c1112u = new C1112u(arrayList.size());
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            A a10 = (A) arrayList.get(i10);
            C1112u<a> c1112u2 = this.f59545a;
            a aVarB = c1112u2.b(a10.f59408a);
            if (aVarB == null) {
                j11 = a10.f59409b;
                j10 = a10.f59411d;
                z10 = false;
            } else {
                long jM = aVar.M(aVarB.f59547b);
                long j12 = aVarB.f59546a;
                z10 = aVarB.f59548c;
                j10 = jM;
                j11 = j12;
            }
            ArrayList arrayList2 = a10.f59416i;
            long j13 = a10.f59417j;
            long j14 = a10.f59418k;
            int i11 = i10;
            long j15 = a10.f59408a;
            ArrayList arrayList3 = arrayList;
            int i12 = size;
            c1112u.i(j15, new x(j15, a10.f59409b, a10.f59411d, a10.f59412e, a10.f59413f, j11, j10, z10, a10.f59414g, arrayList2, j13, j14));
            long j16 = a10.f59408a;
            boolean z11 = a10.f59412e;
            if (z11) {
                c1112u2.i(j16, new a(a10.f59409b, a10.f59410c, z11));
            } else {
                c1112u2.j(j16);
            }
            i10 = i11 + 1;
            arrayList = arrayList3;
            size = i12;
        }
        return new C5053j(c1112u, zVar);
    }
}
