package p301O7;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p083Dh.InterfaceC0869a;
import p603dc.C18088c;

/* JADX INFO: renamed from: O7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4405f implements InterfaceC0869a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4406g f14976a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicInteger f14977b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f14978c;

    public /* synthetic */ C4405f(C4406g c4406g, AtomicInteger atomicInteger, List list) {
        this.f14976a = c4406g;
        this.f14977b = atomicInteger;
        this.f14978c = list;
    }

    @Override // p083Dh.InterfaceC0869a
    public final void run() {
        C4406g c4406g = this.f14976a;
        c4406g.getClass();
        if (this.f14977b.decrementAndGet() <= 0) {
            C18088c.m24076c(new C4400a("REPAIRED " + this.f14978c.size() + " artwork instances"));
            c4406g.f14983d = 4;
            c4406g.f14984e.mo1744c(new C4403d(4));
        }
    }
}
