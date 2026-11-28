package Re;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1928i1 implements Callable<List<l4>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V0 f17881d;

    public CallableC1928i1(V0 v9, String str, String str2, String str3) {
        this.f17878a = str;
        this.f17879b = str2;
        this.f17880c = str3;
        this.f17881d = v9;
    }

    @Override // java.util.concurrent.Callable
    public final List<l4> call() throws Exception {
        V0 v9 = this.f17881d;
        v9.f17654f.i0();
        C1956o c1956o = v9.f17654f.f17760c;
        c4.t(c1956o);
        return c1956o.a0(this.f17878a, this.f17879b, this.f17880c);
    }
}
