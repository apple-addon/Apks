package p206Je;

/* JADX INFO: renamed from: Je.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2906q extends AbstractC2907r {

    /* JADX INFO: renamed from: c */
    public final transient int f9474c;

    /* JADX INFO: renamed from: d */
    public final transient int f9475d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC2907r f9476e;

    public C2906q(AbstractC2907r abstractC2907r, int i10, int i11) {
        this.f9476e = abstractC2907r;
        this.f9474c = i10;
        this.f9475d = i11;
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: e */
    public final int mo4737e() {
        return this.f9476e.mo4738f() + this.f9474c + this.f9475d;
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: f */
    public final int mo4738f() {
        return this.f9476e.mo4738f() + this.f9474c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2899j.m4732a(i10, this.f9475d);
        return this.f9476e.get(i10 + this.f9474c);
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: n */
    public final Object[] mo4740n() {
        return this.f9476e.mo4740n();
    }

    @Override // p206Je.AbstractC2907r, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final AbstractC2907r subList(int i10, int i11) {
        C2899j.m4733b(i10, i11, this.f9475d);
        int i12 = this.f9474c;
        return this.f9476e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9475d;
    }
}
