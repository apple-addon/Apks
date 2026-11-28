package hk;

import gk.AbstractC5005c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends C5033o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC5005c f59369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59370d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(H h3, AbstractC5005c json) {
        super(h3);
        kotlin.jvm.internal.l.g(json, "json");
        this.f59369c = json;
    }

    @Override // hk.C5033o
    public final void a() {
        this.f59366b = true;
        this.f59370d++;
    }

    @Override // hk.C5033o
    public final void b() {
        this.f59366b = false;
        h("\n");
        int i10 = this.f59370d;
        for (int i11 = 0; i11 < i10; i11++) {
            h(this.f59369c.f58900a.f58926f);
        }
    }

    @Override // hk.C5033o
    public final void c() {
        if (this.f59366b) {
            this.f59366b = false;
        } else {
            b();
        }
    }

    @Override // hk.C5033o
    public final void k() {
        e(' ');
    }

    @Override // hk.C5033o
    public final void l() {
        this.f59370d--;
    }
}
