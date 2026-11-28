package p374Rh;

import p017Ah.InterfaceC0136b;

/* JADX INFO: renamed from: Rh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5436h<T> {

    /* JADX INFO: renamed from: a */
    public int f18540a;

    /* JADX INFO: renamed from: b */
    public int f18541b;

    /* JADX INFO: renamed from: c */
    public int f18542c;

    /* JADX INFO: renamed from: d */
    public T[] f18543d;

    /* JADX INFO: renamed from: a */
    public final void m8063a(InterfaceC0136b interfaceC0136b) {
        T t9;
        Object obj;
        Object[] objArr = this.f18543d;
        int i10 = this.f18540a;
        int iHashCode = interfaceC0136b.hashCode() * (-1640531527);
        int i11 = (iHashCode ^ (iHashCode >>> 16)) & i10;
        Object obj2 = objArr[i11];
        if (obj2 != null) {
            if (obj2.equals(interfaceC0136b)) {
                return;
            }
            do {
                i11 = (i11 + 1) & i10;
                obj = objArr[i11];
                if (obj == null) {
                }
            } while (!obj.equals(interfaceC0136b));
            return;
        }
        objArr[i11] = interfaceC0136b;
        int i12 = this.f18541b + 1;
        this.f18541b = i12;
        if (i12 < this.f18542c) {
            return;
        }
        T[] tArr = this.f18543d;
        int length = tArr.length;
        int i13 = length << 1;
        int i14 = i13 - 1;
        T[] tArr2 = (T[]) new Object[i13];
        while (true) {
            int i15 = i12 - 1;
            if (i12 == 0) {
                this.f18540a = i14;
                this.f18542c = (int) (i13 * 0.75f);
                this.f18543d = tArr2;
                return;
            }
            do {
                length--;
                t9 = tArr[length];
            } while (t9 == null);
            int iHashCode2 = t9.hashCode() * (-1640531527);
            int i16 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i14;
            if (tArr2[i16] != null) {
                do {
                    i16 = (i16 + 1) & i14;
                } while (tArr2[i16] != null);
            }
            tArr2[i16] = tArr[length];
            i12 = i15;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8064b(Object[] objArr, int i10, int i11) {
        int i12;
        Object obj;
        this.f18541b--;
        while (true) {
            int i13 = i10 + 1;
            while (true) {
                i12 = i13 & i11;
                obj = objArr[i12];
                if (obj != null) {
                    int iHashCode = obj.hashCode() * (-1640531527);
                    int i14 = (iHashCode ^ (iHashCode >>> 16)) & i11;
                    if (i10 > i12) {
                        if (i10 >= i14 && i14 > i12) {
                            break;
                        } else {
                            i13 = i12 + 1;
                        }
                    } else if (i10 >= i14 || i14 > i12) {
                        break;
                    } else {
                        i13 = i12 + 1;
                    }
                } else {
                    objArr[i10] = null;
                    return;
                }
            }
            objArr[i10] = obj;
            i10 = i12;
        }
    }
}
