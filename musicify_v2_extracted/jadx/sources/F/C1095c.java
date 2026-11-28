package F;

import p242la.C5335f0;

/* JADX INFO: renamed from: F.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1095c<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E[] f3591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3594d;

    public final void a(p116f5.e eVar) {
        E[] eArr = this.f3591a;
        int i10 = this.f3593c;
        eArr[i10] = eVar;
        int i11 = this.f3594d & (i10 + 1);
        this.f3593c = i11;
        int i12 = this.f3592b;
        if (i11 == i12) {
            int length = eArr.length;
            int i13 = length - i12;
            int i14 = length << 1;
            if (i14 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            E[] eArr2 = (E[]) new Object[i14];
            C5335f0.g(0, i12, length, eArr, eArr2);
            C5335f0.g(i13, 0, this.f3592b, this.f3591a, eArr2);
            this.f3591a = eArr2;
            this.f3592b = 0;
            this.f3593c = length;
            this.f3594d = i14 - 1;
        }
    }
}
