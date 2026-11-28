package p135g3;

import L0.u;
import L0.w;
import X2.s;
import kotlin.Unit;
import p042bi.o;
import p308oi.p;
import p507z1.AbstractC7027o;
import p507z1.H;

/* JADX INFO: renamed from: g3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4988b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58556a;

    public /* synthetic */ C4988b(int i10) {
        this.f58556a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f58556a) {
            case 0:
                ((n) obj).f58572d = (s) obj2;
                return Unit.f62964a;
            default:
                AbstractC7027o.b bVar = (AbstractC7027o.b) obj2;
                String str = bVar.f86387a;
                u uVar = H.f86256j;
                return o.p(str, H.a(bVar.f86388b, uVar, (w) obj));
        }
    }
}
