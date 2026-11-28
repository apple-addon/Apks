package p466x0;

import K.C1567x;
import Nj.G;
import kotlin.Unit;
import p308oi.l;
import p446w0.i6;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.H;
import p447w1.L;

/* JADX INFO: renamed from: x0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6756z implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f82733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i6 f82734c;

    public /* synthetic */ C6756z(String str, G g10, i6 i6Var) {
        this.f82732a = str;
        this.f82733b = g10;
        this.f82734c = i6Var;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C1567x c1567x = new C1567x(this.f82733b, 5, this.f82734c);
        p445vi.l<Object>[] lVarArr = H.f80111a;
        ((L) obj).d(C6561p.f80155c, new C6546a(this.f82732a, c1567x));
        return Unit.f62964a;
    }
}
