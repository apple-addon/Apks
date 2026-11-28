package p457W;

import p356R.C4907d;

/* JADX INFO: renamed from: W.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7326g<T> {

    /* JADX INFO: renamed from: a */
    public final int f24823a;

    /* JADX INFO: renamed from: b */
    public final int f24824b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7348r.a f24825c;

    public C7326g(int i10, int i11, AbstractC7348r.a aVar) {
        this.f24823a = i10;
        this.f24824b = i11;
        this.f24825c = aVar;
        if (i10 < 0) {
            C4907d.m7139a("startIndex should be >= 0");
        }
        if (i11 > 0) {
            return;
        }
        C4907d.m7139a("size should be > 0");
    }
}
