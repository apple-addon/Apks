package p106Ei;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ei.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1160p extends AbstractC1164r {

    /* JADX INFO: renamed from: a */
    public final AbstractC1163q0 f3449a;

    public AbstractC1160p(AbstractC1163q0 delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f3449a = delegate;
    }

    @Override // p106Ei.AbstractC1164r
    /* JADX INFO: renamed from: a */
    public final AbstractC1163q0 mo1912a() {
        return this.f3449a;
    }

    @Override // p106Ei.AbstractC1164r
    /* JADX INFO: renamed from: b */
    public final String mo1913b() {
        return this.f3449a.mo1915s();
    }

    @Override // p106Ei.AbstractC1164r
    /* JADX INFO: renamed from: d */
    public final AbstractC1164r mo1914d() {
        return C1162q.m1922g(this.f3449a.mo1960u());
    }
}
