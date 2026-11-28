package Ag;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f490b = new int[10];

    public int a(int i10) {
        int i11 = this.f489a - 1;
        return i11 >= 0 ? ((int[]) this.f490b)[i11] : i10;
    }

    public int b() {
        int[] iArr = (int[]) this.f490b;
        int i10 = this.f489a - 1;
        this.f489a = i10;
        return iArr[i10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int[], java.io.Serializable, java.lang.Object] */
    public void c(int i10) {
        int[] iArr = (int[]) this.f490b;
        int i11 = this.f489a;
        int length = iArr.length;
        Object[] objArr = iArr;
        if (i11 >= length) {
            ?? CopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            l.f(CopyOf, "copyOf(...)");
            this.f490b = CopyOf;
            objArr = CopyOf;
        }
        int i12 = this.f489a;
        this.f489a = i12 + 1;
        objArr[i12] = i10;
    }
}
