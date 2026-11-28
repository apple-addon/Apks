package V1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f23349a = new Object[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23350b;

    public final void a(b bVar) {
        int i10 = this.f23350b;
        Object[] objArr = this.f23349a;
        if (i10 < objArr.length) {
            objArr[i10] = bVar;
            this.f23350b = i10 + 1;
        }
    }
}
