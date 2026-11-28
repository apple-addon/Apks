package p082de;

import p146ge.p;

/* JADX INFO: renamed from: de.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4933l extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f56844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C4929h f56845r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4933l(C4929h c4929h, int i10) {
        super(c4929h, false);
        this.f56844q = i10;
        this.f56845r = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        this.f56845r.f56834c.d(m(), 0, 0, Integer.valueOf(this.f56844q));
    }
}
