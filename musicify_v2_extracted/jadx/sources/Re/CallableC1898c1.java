package Re;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1898c1 implements Callable<List<l4>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0 f17734b;

    public CallableC1898c1(V0 v9, String str) {
        this.f17733a = str;
        this.f17734b = v9;
    }

    @Override // java.util.concurrent.Callable
    public final List<l4> call() throws Exception {
        c4 c4Var = this.f17734b.f17654f;
        c4Var.i0();
        C1956o c1956o = c4Var.f17760c;
        c4.t(c1956o);
        return c1956o.s0(this.f17733a);
    }
}
