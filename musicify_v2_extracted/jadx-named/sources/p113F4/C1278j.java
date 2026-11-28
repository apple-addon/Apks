package p113F4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p025B3.C0229a;
import p047C3.C0519d0;
import p112F3.C1255m;
import p924w4.InterfaceC24302h;

/* JADX INFO: renamed from: F4.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1278j implements InterfaceC24302h {

    /* JADX INFO: renamed from: a */
    public final List<C1272d> f3886a;

    /* JADX INFO: renamed from: b */
    public final long[] f3887b;

    /* JADX INFO: renamed from: c */
    public final long[] f3888c;

    public C1278j(ArrayList arrayList) {
        this.f3886a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f3887b = new long[arrayList.size() * 2];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C1272d c1272d = (C1272d) arrayList.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f3887b;
            jArr[i11] = c1272d.f3857b;
            jArr[i11 + 1] = c1272d.f3858c;
        }
        long[] jArr2 = this.f3887b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f3888c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // p924w4.InterfaceC24302h
    public final List<C0229a> getCues(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        while (true) {
            List<C1272d> list = this.f3886a;
            if (i10 >= list.size()) {
                break;
            }
            int i11 = i10 * 2;
            long[] jArr = this.f3887b;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                C1272d c1272d = list.get(i10);
                C0229a c0229a = c1272d.f3856a;
                if (c0229a.f817e == -3.4028235E38f) {
                    arrayList2.add(c1272d);
                } else {
                    arrayList.add(c0229a);
                }
            }
            i10++;
        }
        Collections.sort(arrayList2, new C1277i());
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            C0229a.a aVarM475a = ((C1272d) arrayList2.get(i12)).f3856a.m475a();
            aVarM475a.f835e = (-1) - i12;
            aVarM475a.f836f = 1;
            arrayList.add(aVarM475a.m477a());
        }
        return arrayList;
    }

    @Override // p924w4.InterfaceC24302h
    public final long getEventTime(int i10) {
        C1255m.m2200n(i10 >= 0);
        long[] jArr = this.f3888c;
        C1255m.m2200n(i10 < jArr.length);
        return jArr[i10];
    }

    @Override // p924w4.InterfaceC24302h
    public final int getEventTimeCount() {
        return this.f3888c.length;
    }

    @Override // p924w4.InterfaceC24302h
    public final int getNextEventTimeIndex(long j10) {
        long[] jArr = this.f3888c;
        int iM984b = C0519d0.m984b(jArr, j10, false);
        if (iM984b < jArr.length) {
            return iM984b;
        }
        return -1;
    }
}
