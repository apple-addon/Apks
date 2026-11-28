package p174I3;

import android.util.Pair;
import p047C3.C0519d0;
import p360R3.InterfaceC4968L;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: I3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2206a extends AbstractC25712M {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f7080g = 0;

    /* JADX INFO: renamed from: e */
    public final int f7081e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC4968L f7082f;

    public AbstractC2206a(InterfaceC4968L interfaceC4968L) {
        this.f7082f = interfaceC4968L;
        this.f7081e = interfaceC4968L.getLength();
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: a */
    public final int mo3563a(boolean z10) {
        if (this.f7081e != 0) {
            int firstIndex = z10 ? this.f7082f.getFirstIndex() : 0;
            do {
                C2249v0 c2249v0 = (C2249v0) this;
                AbstractC25712M[] abstractC25712MArr = c2249v0.f7245l;
                if (!abstractC25712MArr[firstIndex].m32091p()) {
                    return abstractC25712MArr[firstIndex].mo3563a(z10) + c2249v0.f7244k[firstIndex];
                }
                firstIndex = m3572q(firstIndex, z10);
            } while (firstIndex != -1);
        }
        return -1;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: b */
    public final int mo3564b(Object obj) {
        int iMo3564b;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            C2249v0 c2249v0 = (C2249v0) this;
            Integer num = c2249v0.f7247n.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iMo3564b = c2249v0.f7245l[iIntValue].mo3564b(obj3)) != -1) {
                return c2249v0.f7243j[iIntValue] + iMo3564b;
            }
        }
        return -1;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: c */
    public final int mo3565c(boolean z10) {
        int i10 = this.f7081e;
        if (i10 != 0) {
            InterfaceC4968L interfaceC4968L = this.f7082f;
            int lastIndex = z10 ? interfaceC4968L.getLastIndex() : i10 - 1;
            do {
                C2249v0 c2249v0 = (C2249v0) this;
                AbstractC25712M[] abstractC25712MArr = c2249v0.f7245l;
                if (!abstractC25712MArr[lastIndex].m32091p()) {
                    return abstractC25712MArr[lastIndex].mo3565c(z10) + c2249v0.f7244k[lastIndex];
                }
                if (z10) {
                    lastIndex = interfaceC4968L.getPreviousIndex(lastIndex);
                } else {
                    lastIndex = lastIndex > 0 ? lastIndex - 1 : -1;
                }
            } while (lastIndex != -1);
        }
        return -1;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: e */
    public final int mo3566e(int i10, int i11, boolean z10) {
        C2249v0 c2249v0 = (C2249v0) this;
        int[] iArr = c2249v0.f7244k;
        int iM990e = C0519d0.m990e(iArr, i10 + 1, false, false);
        int i12 = iArr[iM990e];
        AbstractC25712M[] abstractC25712MArr = c2249v0.f7245l;
        int iMo3566e = abstractC25712MArr[iM990e].mo3566e(i10 - i12, i11 != 2 ? i11 : 0, z10);
        if (iMo3566e != -1) {
            return i12 + iMo3566e;
        }
        int iM3572q = m3572q(iM990e, z10);
        while (iM3572q != -1 && abstractC25712MArr[iM3572q].m32091p()) {
            iM3572q = m3572q(iM3572q, z10);
        }
        if (iM3572q != -1) {
            return abstractC25712MArr[iM3572q].mo3563a(z10) + iArr[iM3572q];
        }
        if (i11 == 2) {
            return mo3563a(z10);
        }
        return -1;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: f */
    public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b bVar, boolean z10) {
        C2249v0 c2249v0 = (C2249v0) this;
        int[] iArr = c2249v0.f7243j;
        int iM990e = C0519d0.m990e(iArr, i10 + 1, false, false);
        int i11 = c2249v0.f7244k[iM990e];
        c2249v0.f7245l[iM990e].mo3567f(i10 - iArr[iM990e], bVar, z10);
        bVar.f88426c += i11;
        if (z10) {
            Object obj = c2249v0.f7246m[iM990e];
            Object obj2 = bVar.f88425b;
            obj2.getClass();
            bVar.f88425b = Pair.create(obj, obj2);
        }
        return bVar;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: g */
    public final AbstractC25712M.b mo3568g(Object obj, AbstractC25712M.b bVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        C2249v0 c2249v0 = (C2249v0) this;
        Integer num = c2249v0.f7247n.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i10 = c2249v0.f7244k[iIntValue];
        c2249v0.f7245l[iIntValue].mo3568g(obj3, bVar);
        bVar.f88426c += i10;
        bVar.f88425b = obj;
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0030, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0030, code lost:
    
        r1 = r1 - 1;
     */
    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo3569k(int i10, int i11, boolean z10) {
        int previousIndex;
        C2249v0 c2249v0 = (C2249v0) this;
        int[] iArr = c2249v0.f7244k;
        int iM990e = C0519d0.m990e(iArr, i10 + 1, false, false);
        int i12 = iArr[iM990e];
        AbstractC25712M[] abstractC25712MArr = c2249v0.f7245l;
        int iMo3569k = abstractC25712MArr[iM990e].mo3569k(i10 - i12, i11 != 2 ? i11 : 0, z10);
        if (iMo3569k != -1) {
            return i12 + iMo3569k;
        }
        InterfaceC4968L interfaceC4968L = this.f7082f;
        if (z10) {
            previousIndex = interfaceC4968L.getPreviousIndex(iM990e);
        } else {
            previousIndex = iM990e > 0 ? previousIndex - 1 : -1;
        }
        while (previousIndex != -1 && abstractC25712MArr[previousIndex].m32091p()) {
            if (z10) {
                previousIndex = interfaceC4968L.getPreviousIndex(previousIndex);
            } else if (previousIndex > 0) {
            }
        }
        if (previousIndex != -1) {
            return abstractC25712MArr[previousIndex].mo3565c(z10) + iArr[previousIndex];
        }
        if (i11 == 2) {
            return mo3565c(z10);
        }
        return -1;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: l */
    public final Object mo3570l(int i10) {
        C2249v0 c2249v0 = (C2249v0) this;
        int[] iArr = c2249v0.f7243j;
        int iM990e = C0519d0.m990e(iArr, i10 + 1, false, false);
        return Pair.create(c2249v0.f7246m[iM990e], c2249v0.f7245l[iM990e].mo3570l(i10 - iArr[iM990e]));
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: m */
    public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d dVar, long j10) {
        C2249v0 c2249v0 = (C2249v0) this;
        int[] iArr = c2249v0.f7244k;
        int iM990e = C0519d0.m990e(iArr, i10 + 1, false, false);
        int i11 = iArr[iM990e];
        int i12 = c2249v0.f7243j[iM990e];
        c2249v0.f7245l[iM990e].mo3571m(i10 - i11, dVar, j10);
        Object objCreate = c2249v0.f7246m[iM990e];
        if (!AbstractC25712M.d.f88444r.equals(dVar.f88453a)) {
            objCreate = Pair.create(objCreate, dVar.f88453a);
        }
        dVar.f88453a = objCreate;
        dVar.f88467o += i12;
        dVar.f88468p += i12;
        return dVar;
    }

    /* JADX INFO: renamed from: q */
    public final int m3572q(int i10, boolean z10) {
        if (z10) {
            return this.f7082f.getNextIndex(i10);
        }
        if (i10 < this.f7081e - 1) {
            return i10 + 1;
        }
        return -1;
    }
}
