package p185Ie;

import java.util.Objects;

/* JADX INFO: renamed from: Ie.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2389h extends AbstractC2387f {

    /* JADX INFO: renamed from: e */
    public static final C2389h f7706e = new C2389h(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f7707c;

    /* JADX INFO: renamed from: d */
    public final transient int f7708d;

    public C2389h(int i10, Object[] objArr) {
        this.f7707c = objArr;
        this.f7708d = i10;
    }

    @Override // p185Ie.AbstractC2383b
    /* JADX INFO: renamed from: d */
    public final Object[] mo3752d() {
        return this.f7707c;
    }

    @Override // p185Ie.AbstractC2383b
    /* JADX INFO: renamed from: e */
    public final int mo3753e() {
        return 0;
    }

    @Override // p185Ie.AbstractC2383b
    /* JADX INFO: renamed from: f */
    public final int mo3754f() {
        return this.f7708d;
    }

    @Override // p185Ie.AbstractC2387f, p185Ie.AbstractC2383b
    /* JADX INFO: renamed from: g */
    public final int mo3755g(Object[] objArr) {
        Object[] objArr2 = this.f7707c;
        int i10 = this.f7708d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2393l.m3765a(i10, this.f7708d);
        Object obj = this.f7707c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7708d;
    }
}
