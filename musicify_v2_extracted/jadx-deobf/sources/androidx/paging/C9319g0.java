package androidx.paging;

import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;

/* JADX INFO: renamed from: androidx.paging.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9319g0 extends AbstractC9315e0.c<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9315e0.d f33241a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9315e0<Object> f33242b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4111l f33243c;

    public C9319g0(AbstractC9315e0.d dVar, AbstractC9315e0 abstractC9315e0, C4111l c4111l) {
        this.f33241a = dVar;
        this.f33242b = abstractC9315e0;
        this.f33243c = c4111l;
    }

    @Override // androidx.paging.AbstractC9315e0.c
    /* JADX INFO: renamed from: a */
    public final void mo13197a(List<? extends Object> data) {
        C19981l.m26525g(data, "data");
        int i10 = this.f33241a.f33216a;
        Integer numValueOf = i10 == 0 ? null : Integer.valueOf(i10);
        boolean zMo13205d = this.f33242b.mo13205d();
        C4111l c4111l = this.f33243c;
        if (zMo13205d) {
            c4111l.resumeWith(new AbstractC9320h.a(C10085x.f36819a, null, null, 0, 0));
        } else {
            c4111l.resumeWith(new AbstractC9320h.a(data, numValueOf, Integer.valueOf(data.size() + i10), Integer.MIN_VALUE, Integer.MIN_VALUE));
        }
    }
}
