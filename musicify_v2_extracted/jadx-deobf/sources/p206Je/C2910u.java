package p206Je;

import java.util.Objects;

/* JADX INFO: renamed from: Je.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2910u extends AbstractC2907r {

    /* JADX INFO: renamed from: e */
    public static final C2910u f9482e = new C2910u(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f9483c;

    /* JADX INFO: renamed from: d */
    public final transient int f9484d;

    public C2910u(int i10, Object[] objArr) {
        this.f9483c = objArr;
        this.f9484d = i10;
    }

    @Override // p206Je.AbstractC2907r, p206Je.AbstractC2903n
    /* JADX INFO: renamed from: d */
    public final void mo4736d(Object[] objArr) {
        System.arraycopy(this.f9483c, 0, objArr, 0, this.f9484d);
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: e */
    public final int mo4737e() {
        return this.f9484d;
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: f */
    public final int mo4738f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2899j.m4732a(i10, this.f9484d);
        Object obj = this.f9483c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: n */
    public final Object[] mo4740n() {
        return this.f9483c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9484d;
    }
}
