package p371Re;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC5256c1 implements Callable<List<C5313l4>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f17963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC5218V0 f17964b;

    public CallableC5256c1(BinderC5218V0 binderC5218V0, String str) {
        this.f17963a = str;
        this.f17964b = binderC5218V0;
    }

    @Override // java.util.concurrent.Callable
    public final List<C5313l4> call() throws Exception {
        C5259c4 c5259c4 = this.f17964b.f17883f;
        c5259c4.m7696i0();
        C5326o c5326o = c5259c4.f17990c;
        C5259c4.m7656t(c5326o);
        return c5326o.m7852s0(this.f17963a);
    }
}
