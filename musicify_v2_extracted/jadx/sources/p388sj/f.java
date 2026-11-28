package p388sj;

import p042bi.v;
import p308oi.a;
import p503yi.a0;
import p503yi.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f75717b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f75716a = i10;
        this.f75717b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f75716a) {
            case 0:
                j jVar = (j) this.f75717b;
                return v.M0(jVar.f75739x.f74461a.f74445e.a(jVar.f75731Y));
            default:
                return b0.a((a0.c) this.f75717b, false);
        }
    }
}
