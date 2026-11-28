package X;

import Nj.C1699g;
import androidx.room.AbstractC2967a;

/* JADX INFO: renamed from: X.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2694v implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25356c;

    public /* synthetic */ C2694v(Object obj, int i10, Object obj2) {
        this.f25354a = i10;
        this.f25355b = obj;
        this.f25356c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        switch (this.f25354a) {
            case 0:
                C2677d c2677d = (C2677d) this.f25355b;
                if (c2677d.c()) {
                    C1699g.c((Nj.G) this.f25356c, null, null, new C2697y(c2677d, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                p295o5.a aVarA = ((AbstractC2967a.C0400a) this.f25355b).a((String) this.f25356c);
                H1.a.j("PRAGMA query_only = 1", aVarA);
                return aVarA;
        }
    }
}
