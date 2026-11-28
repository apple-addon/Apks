package p750le;

import java.util.Objects;
import java.util.Set;
import je.C19512b;
import ke.C19920a;
import ne.AbstractC20834b;
import ne.InterfaceC20848i;

/* JADX INFO: renamed from: le.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20328B implements AbstractC20834b.c {

    /* JADX INFO: renamed from: a */
    public final C19920a.f f65979a;

    /* JADX INFO: renamed from: b */
    public final C20352a f65980b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20848i f65981c;

    /* JADX INFO: renamed from: d */
    public Set f65982d;

    /* JADX INFO: renamed from: e */
    public boolean f65983e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20360e f65984f;

    public C20328B(C20360e c20360e, C19920a.f fVar, C20352a c20352a) {
        Objects.requireNonNull(c20360e);
        this.f65984f = c20360e;
        this.f65981c = null;
        this.f65982d = null;
        this.f65983e = false;
        this.f65979a = fVar;
        this.f65980b = c20352a;
    }

    @Override // ne.AbstractC20834b.c
    /* JADX INFO: renamed from: a */
    public final void mo26800a(C19512b c19512b) {
        this.f65984f.f66046H.post(new RunnableC20327A(this, c19512b));
    }

    /* JADX INFO: renamed from: b */
    public final void m26801b(C19512b c19512b) {
        C20385y c20385y = (C20385y) this.f65984f.f66057k.get(this.f65980b);
        if (c20385y != null) {
            c20385y.m26856l(c19512b);
        }
    }
}
