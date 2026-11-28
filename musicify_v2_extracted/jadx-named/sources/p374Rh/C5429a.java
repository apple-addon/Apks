package p374Rh;

/* JADX INFO: renamed from: Rh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5429a<T> {

    /* JADX INFO: renamed from: a */
    public final Object[] f18534a;

    /* JADX INFO: renamed from: b */
    public Object[] f18535b;

    /* JADX INFO: renamed from: c */
    public int f18536c;

    public C5429a() {
        Object[] objArr = new Object[5];
        this.f18534a = objArr;
        this.f18535b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m8053a(T t9) {
        int i10 = this.f18536c;
        if (i10 == 4) {
            Object[] objArr = new Object[5];
            this.f18535b[4] = objArr;
            this.f18535b = objArr;
            i10 = 0;
        }
        this.f18535b[i10] = t9;
        this.f18536c = i10 + 1;
    }
}
