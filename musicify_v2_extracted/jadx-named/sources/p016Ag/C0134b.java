package p016Ag;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ag.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0134b {

    /* JADX INFO: renamed from: a */
    public int f461a;

    /* JADX INFO: renamed from: b */
    public Serializable f462b = new int[10];

    /* JADX INFO: renamed from: a */
    public int m310a(int i10) {
        int i11 = this.f461a - 1;
        return i11 >= 0 ? ((int[]) this.f462b)[i11] : i10;
    }

    /* JADX INFO: renamed from: b */
    public int m311b() {
        int[] iArr = (int[]) this.f462b;
        int i10 = this.f461a - 1;
        this.f461a = i10;
        return iArr[i10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int[], java.io.Serializable, java.lang.Object] */
    /* JADX INFO: renamed from: c */
    public void m312c(int i10) {
        int[] iArr = (int[]) this.f462b;
        int i11 = this.f461a;
        int length = iArr.length;
        Object[] objArr = iArr;
        if (i11 >= length) {
            ?? CopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            C19981l.m26524f(CopyOf, "copyOf(...)");
            this.f462b = CopyOf;
            objArr = CopyOf;
        }
        int i12 = this.f461a;
        this.f461a = i12 + 1;
        objArr[i12] = i10;
    }
}
