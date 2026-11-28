package F4;

import C3.d0;
import F3.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p450w4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<d> f3873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f3874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f3875c;

    public j(ArrayList arrayList) {
        this.f3873a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f3874b = new long[arrayList.size() * 2];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            d dVar = (d) arrayList.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f3874b;
            jArr[i11] = dVar.f3844b;
            jArr[i11 + 1] = dVar.f3845c;
        }
        long[] jArr2 = this.f3874b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f3875c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // p450w4.h
    public final List<B3.a> getCues(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        while (true) {
            List<d> list = this.f3873a;
            if (i10 >= list.size()) {
                break;
            }
            int i11 = i10 * 2;
            long[] jArr = this.f3874b;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = list.get(i10);
                B3.a aVar = dVar.f3843a;
                if (aVar.f838e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
            i10++;
        }
        Collections.sort(arrayList2, new i());
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            B3.a.C0012a c0012aA = ((d) arrayList2.get(i12)).f3843a.a();
            c0012aA.f855e = (-1) - i12;
            c0012aA.f856f = 1;
            arrayList.add(c0012aA.a());
        }
        return arrayList;
    }

    @Override // p450w4.h
    public final long getEventTime(int i10) {
        m.n(i10 >= 0);
        long[] jArr = this.f3875c;
        m.n(i10 < jArr.length);
        return jArr[i10];
    }

    @Override // p450w4.h
    public final int getEventTimeCount() {
        return this.f3875c.length;
    }

    @Override // p450w4.h
    public final int getNextEventTimeIndex(long j10) {
        long[] jArr = this.f3875c;
        int iB = d0.b(jArr, j10, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }
}
