package p150H;

import p253M0.C3584q;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: H.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1807h implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3584q f5846a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5847b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1827r f5848c;

    public C1807h(C3584q c3584q, Object obj, C1827r c1827r) {
        this.f5846a = c3584q;
        this.f5847b = obj;
        this.f5848c = c1827r;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C3584q c3584q = this.f5846a;
        Object obj = this.f5847b;
        c3584q.remove(obj);
        this.f5848c.f5904e.m2044k((S) obj);
    }
}
