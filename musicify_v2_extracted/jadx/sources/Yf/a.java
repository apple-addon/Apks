package Yf;

import F3.m;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f26975c = new a(new int[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f26976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26977b;

    public a(int[] iArr) {
        int length = iArr.length;
        this.f26976a = iArr;
        this.f26977b = length;
    }

    public final int a(int i10) {
        m.s(i10, this.f26977b);
        return this.f26976a[i10];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            int i10 = aVar.f26977b;
            int i11 = this.f26977b;
            if (i11 == i10) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (a(i12) == aVar.a(i12)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f26977b; i11++) {
            i10 = (i10 * 31) + this.f26976a[i11];
        }
        return i10;
    }

    public Object readResolve() {
        return this.f26977b == 0 ? f26975c : this;
    }

    public final String toString() {
        int i10 = this.f26977b;
        if (i10 == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(i10 * 5);
        sb2.append('[');
        int[] iArr = this.f26976a;
        sb2.append(iArr[0]);
        for (int i11 = 1; i11 < i10; i11++) {
            sb2.append(", ");
            sb2.append(iArr[i11]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public Object writeReplace() {
        int[] iArr = this.f26976a;
        int length = iArr.length;
        int i10 = this.f26977b;
        return i10 < length ? new a(Arrays.copyOfRange(iArr, 0, i10)) : this;
    }
}
