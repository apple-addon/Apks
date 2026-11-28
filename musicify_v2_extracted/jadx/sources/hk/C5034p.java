package hk;

/* JADX INFO: renamed from: hk.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5034p extends C5033o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59367c;

    public C5034p(H h3, boolean z10) {
        super(h3);
        this.f59367c = z10;
    }

    @Override // hk.C5033o
    public final void j(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (this.f59367c) {
            super.j(value);
        } else {
            h(value);
        }
    }
}
