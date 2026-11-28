package p372Rf;

import java.util.Objects;

/* JADX INFO: renamed from: Rf.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5415n extends AbstractC5413l {

    /* JADX INFO: renamed from: d */
    public static final C5415n f18520d = new C5415n(new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f18521c;

    public C5415n(Object[] objArr) {
        this.f18521c = objArr;
    }

    @Override // p372Rf.AbstractC5413l, p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: d */
    public final void mo8036d(Object[] objArr) {
        System.arraycopy(this.f18521c, 0, objArr, 0, 0);
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: e */
    public final int mo8037e() {
        return 0;
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: f */
    public final int mo8038f() {
        return 0;
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: g */
    public final Object[] mo8039g() {
        return this.f18521c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C5408g.m8031a(i10, 0);
        Object obj = this.f18521c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
