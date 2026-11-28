package Rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f18297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f18298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18299c;

    public a() {
        Object[] objArr = new Object[5];
        this.f18297a = objArr;
        this.f18298b = objArr;
    }

    public final void a(T t9) {
        int i10 = this.f18299c;
        if (i10 == 4) {
            Object[] objArr = new Object[5];
            this.f18298b[4] = objArr;
            this.f18298b = objArr;
            i10 = 0;
        }
        this.f18298b[i10] = t9;
        this.f18299c = i10 + 1;
    }
}
