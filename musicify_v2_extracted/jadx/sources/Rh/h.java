package Rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T[] f18306d;

    public final void a(Ah.b bVar) {
        T t9;
        Object obj;
        Object[] objArr = this.f18306d;
        int i10 = this.f18303a;
        int iHashCode = bVar.hashCode() * (-1640531527);
        int i11 = (iHashCode ^ (iHashCode >>> 16)) & i10;
        Object obj2 = objArr[i11];
        if (obj2 != null) {
            if (obj2.equals(bVar)) {
                return;
            }
            do {
                i11 = (i11 + 1) & i10;
                obj = objArr[i11];
                if (obj == null) {
                }
            } while (!obj.equals(bVar));
            return;
        }
        objArr[i11] = bVar;
        int i12 = this.f18304b + 1;
        this.f18304b = i12;
        if (i12 < this.f18305c) {
            return;
        }
        T[] tArr = this.f18306d;
        int length = tArr.length;
        int i13 = length << 1;
        int i14 = i13 - 1;
        T[] tArr2 = (T[]) new Object[i13];
        while (true) {
            int i15 = i12 - 1;
            if (i12 == 0) {
                this.f18303a = i14;
                this.f18305c = (int) (i13 * 0.75f);
                this.f18306d = tArr2;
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

    public final void b(Object[] objArr, int i10, int i11) {
        int i12;
        Object obj;
        this.f18304b--;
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
