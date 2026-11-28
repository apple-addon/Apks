package p683i1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.ArrayList;
import p108F.C1226u;

/* JADX INFO: renamed from: i1.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19082y {

    /* JADX INFO: renamed from: a */
    public final C1226u<a> f61108a = new C1226u<>((Object) null);

    /* JADX INFO: renamed from: i1.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f61109a;

        /* JADX INFO: renamed from: b */
        public final long f61110b;

        /* JADX INFO: renamed from: c */
        public final boolean f61111c;

        public a(long j10, long j11, boolean z10) {
            this.f61109a = j10;
            this.f61110b = j11;
            this.f61111c = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C19067j m25299a(C19083z c19083z, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        boolean z10;
        long j10;
        long j11;
        ArrayList arrayList = c19083z.f61112a;
        C1226u c1226u = new C1226u(arrayList.size());
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            C19039A c19039a = (C19039A) arrayList.get(i10);
            C1226u<a> c1226u2 = this.f61108a;
            a aVarM2125b = c1226u2.m2125b(c19039a.f60970a);
            if (aVarM2125b == null) {
                j11 = c19039a.f60971b;
                j10 = c19039a.f60973d;
                z10 = false;
            } else {
                long jM11468M = viewTreeObserverOnGlobalLayoutListenerC8824a.m11468M(aVarM2125b.f61110b);
                long j12 = aVarM2125b.f61109a;
                z10 = aVarM2125b.f61111c;
                j10 = jM11468M;
                j11 = j12;
            }
            ArrayList arrayList2 = c19039a.f60978i;
            long j13 = c19039a.f60979j;
            long j14 = c19039a.f60980k;
            int i11 = i10;
            long j15 = c19039a.f60970a;
            ArrayList arrayList3 = arrayList;
            int i12 = size;
            c1226u.m2129i(j15, new C19081x(j15, c19039a.f60971b, c19039a.f60973d, c19039a.f60974e, c19039a.f60975f, j11, j10, z10, c19039a.f60976g, arrayList2, j13, j14));
            long j16 = c19039a.f60970a;
            boolean z11 = c19039a.f60974e;
            if (z11) {
                c1226u2.m2129i(j16, new a(c19039a.f60971b, c19039a.f60972c, z11));
            } else {
                c1226u2.m2130j(j16);
            }
            i10 = i11 + 1;
            arrayList = arrayList3;
            size = i12;
        }
        return new C19067j(c1226u, c19083z);
    }
}
