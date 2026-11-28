package p469Wb;

import bi.C10076o;
import bi.C10077p;
import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p012Ac.C0114a;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4295i;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p837qi.C22829a;
import p902ui.C23539j;

/* JADX INFO: renamed from: Wb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7454q implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7435A f25280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC7437C f25281b;

    public C7454q(C7435A c7435a, EnumC7437C enumC7437C) {
        this.f25280a = c7435a;
        this.f25281b = enumC7437C;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 Layout, List<? extends InterfaceC20506Z> measurables, long j10) {
        C19981l.m26525g(Layout, "$this$Layout");
        C19981l.m26525g(measurables, "measurables");
        int iM6453h = C4287a.m6453h(j10);
        int iM6452g = C4287a.m6448c(j10) ? C4287a.m6452g(j10) : C4287a.m6454i(j10);
        C7435A c7435a = this.f25280a;
        EnumC7437C enumC7437C = this.f25281b;
        int iM9880a = c7435a.m9880a(enumC7437C);
        int[] iArr = new int[iM9880a];
        if (iM9880a != 0) {
            float fM9884e = c7435a.m9884e();
            int i10 = enumC7437C == EnumC7437C.Start ? 0 : iM9880a - 1;
            float fM9882c = 1.0f - c7435a.m9882c(enumC7437C);
            int i11 = 0;
            for (int i12 = 0; i12 < iM9880a; i12++) {
                if (i12 != i10) {
                    int iM29134b = C22829a.m29134b(C23539j.m29859g(iM6453h - (c7435a.m9885f(enumC7437C, i12) * fM9884e), 0.0f, fM9884e) * fM9882c);
                    iArr[i12] = iM29134b;
                    i11 += iM29134b;
                }
            }
            int i13 = iM6453h - i11;
            if (i13 < 0) {
                i13 = 0;
            }
            iArr[i10] = i13;
        }
        List<? extends InterfaceC20506Z> list = measurables;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C10076o.m14396z();
                throw null;
            }
            InterfaceC20506Z interfaceC20506Z = (InterfaceC20506Z) obj;
            int i16 = iArr[i14];
            if (!((iM6452g >= 0) & (i16 >= 0))) {
                C4295i.m6479a("width and height must be >= 0");
            }
            arrayList.add(interfaceC20506Z.mo27057z(C4288b.m6466h(i16, i16, iM6452g, iM6452g)));
            i14 = i15;
        }
        return Layout.mo9770G0(iM6453h, iM6452g, C10086y.f36820a, new C0114a(arrayList, 2));
    }
}
