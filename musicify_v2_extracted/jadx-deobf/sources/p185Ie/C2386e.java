package p185Ie;

import java.util.Objects;

/* JADX INFO: renamed from: Ie.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2386e extends AbstractC2387f {

    /* JADX INFO: renamed from: c */
    public final transient int f7702c;

    /* JADX INFO: renamed from: d */
    public final transient int f7703d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC2387f f7704e;

    public C2386e(AbstractC2387f abstractC2387f, int i10, int i11) {
        Objects.requireNonNull(abstractC2387f);
        this.f7704e = abstractC2387f;
        this.f7702c = i10;
        this.f7703d = i11;
    }

    @Override // p185Ie.AbstractC2383b
    /* JADX INFO: renamed from: d */
    public final Object[] mo3752d() {
        return this.f7704e.mo3752d();
    }

    @Override // p185Ie.AbstractC2383b
    /* JADX INFO: renamed from: e */
    public final int mo3753e() {
        return this.f7704e.mo3753e() + this.f7702c;
    }

    @Override // p185Ie.AbstractC2383b
    /* JADX INFO: renamed from: f */
    public final int mo3754f() {
        return this.f7704e.mo3753e() + this.f7702c + this.f7703d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2393l.m3765a(i10, this.f7703d);
        return this.f7704e.get(i10 + this.f7702c);
    }

    @Override // p185Ie.AbstractC2387f, java.util.List
    /* JADX INFO: renamed from: q */
    public final AbstractC2387f subList(int i10, int i11) {
        C2393l.m3766b(i10, i11, this.f7703d);
        int i12 = this.f7702c;
        return this.f7704e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7703d;
    }
}
