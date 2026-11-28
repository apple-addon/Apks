package p371Re;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC5304k1 implements Callable<List<C5290i>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f18151a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18152b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18153c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BinderC5218V0 f18154d;

    public CallableC5304k1(BinderC5218V0 binderC5218V0, String str, String str2, String str3) {
        this.f18151a = str;
        this.f18152b = str2;
        this.f18153c = str3;
        this.f18154d = binderC5218V0;
    }

    @Override // java.util.concurrent.Callable
    public final List<C5290i> call() throws Exception {
        BinderC5218V0 binderC5218V0 = this.f18154d;
        binderC5218V0.f17883f.m7696i0();
        C5326o c5326o = binderC5218V0.f17883f.f17990c;
        C5259c4.m7656t(c5326o);
        return c5326o.m7807B(this.f18151a, this.f18152b, this.f18153c);
    }
}
