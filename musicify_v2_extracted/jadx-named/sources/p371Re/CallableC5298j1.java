package p371Re;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC5298j1 implements Callable<List<C5313l4>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f18133a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18134b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18135c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BinderC5218V0 f18136d;

    public CallableC5298j1(BinderC5218V0 binderC5218V0, String str, String str2, String str3) {
        this.f18133a = str;
        this.f18134b = str2;
        this.f18135c = str3;
        this.f18136d = binderC5218V0;
    }

    @Override // java.util.concurrent.Callable
    public final List<C5313l4> call() throws Exception {
        BinderC5218V0 binderC5218V0 = this.f18136d;
        binderC5218V0.f17883f.m7696i0();
        C5326o c5326o = binderC5218V0.f17883f.f17990c;
        C5259c4.m7656t(c5326o);
        return c5326o.m7830a0(this.f18133a, this.f18134b, this.f18135c);
    }
}
