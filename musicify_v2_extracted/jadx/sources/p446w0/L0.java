package p446w0;

import Bd.c;
import kotlin.Unit;
import p308oi.l;
import p447w1.D;
import p447w1.H;
import p447w1.L;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f78342b;

    public /* synthetic */ L0(String str, int i10) {
        this.f78341a = i10;
        this.f78342b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String str = this.f78342b;
        L semantics = (L) obj;
        switch (this.f78341a) {
            case 0:
                C7015c c7015c = new C7015c(str);
                p445vi.l<Object>[] lVarArr = H.f80111a;
                semantics.d(D.f80051B, c.l(c7015c));
                H.n(semantics, 0);
                break;
            case 1:
                H.h(str, semantics);
                H.n(semantics, 5);
                break;
            default:
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                H.n(semantics, 0);
                H.h(str, semantics);
                break;
        }
        return Unit.f62964a;
    }
}
