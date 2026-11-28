package Re;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1938k1 implements Callable<List<C1926i>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V0 f17922d;

    public CallableC1938k1(V0 v9, String str, String str2, String str3) {
        this.f17919a = str;
        this.f17920b = str2;
        this.f17921c = str3;
        this.f17922d = v9;
    }

    @Override // java.util.concurrent.Callable
    public final List<C1926i> call() throws Exception {
        V0 v9 = this.f17922d;
        v9.f17654f.i0();
        C1956o c1956o = v9.f17654f.f17760c;
        c4.t(c1956o);
        return c1956o.B(this.f17919a, this.f17920b, this.f17921c);
    }
}
