package p439V1;

/* JADX INFO: renamed from: V1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7023e<T> {

    /* JADX INFO: renamed from: a */
    public final Object[] f23651a = new Object[256];

    /* JADX INFO: renamed from: b */
    public int f23652b;

    /* JADX INFO: renamed from: a */
    public final void m9519a(C7020b c7020b) {
        int i10 = this.f23652b;
        Object[] objArr = this.f23651a;
        if (i10 < objArr.length) {
            objArr[i10] = c7020b;
            this.f23652b = i10 + 1;
        }
    }
}
