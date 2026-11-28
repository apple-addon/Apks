package androidx.paging;

import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2521r;
import p292Nj.C4111l;

/* JADX INFO: renamed from: androidx.paging.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9317f0 extends AbstractC9315e0.a<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9315e0<Object> f33222a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f33223b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9315e0.b f33224c;

    public C9317f0(AbstractC9315e0 abstractC9315e0, C4111l c4111l, AbstractC9315e0.b bVar) {
        this.f33222a = abstractC9315e0;
        this.f33223b = c4111l;
        this.f33224c = bVar;
    }

    @Override // androidx.paging.AbstractC9315e0.a
    /* JADX INFO: renamed from: a */
    public final void mo13195a(int i10, List list) {
        if (this.f33222a.mo13205d()) {
            this.f33223b.resumeWith(new AbstractC9320h.a(C10085x.f36819a, null, null, 0, 0));
        } else {
            int size = list.size();
            m13198c(this.f33224c, new AbstractC9320h.a<>(list, null, size == i10 ? null : Integer.valueOf(size), 0, i10 - list.size()));
        }
    }

    @Override // androidx.paging.AbstractC9315e0.a
    /* JADX INFO: renamed from: b */
    public final void mo13196b(int i10, List data) {
        C19981l.m26525g(data, "data");
        if (this.f33222a.mo13205d()) {
            this.f33223b.resumeWith(new AbstractC9320h.a(C10085x.f36819a, null, null, 0, 0));
        } else {
            m13198c(this.f33224c, new AbstractC9320h.a<>(data, i10 == 0 ? null : Integer.valueOf(i10), Integer.valueOf(data.size() + i10), i10, Integer.MIN_VALUE));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m13198c(AbstractC9315e0.b bVar, AbstractC9320h.a<Object> aVar) {
        int i10;
        if (bVar.f33215d) {
            int i11 = aVar.f33249d;
            if (i11 == Integer.MIN_VALUE || (i10 = aVar.f33250e) == Integer.MIN_VALUE) {
                throw new IllegalStateException("Placeholders requested, but totalCount not provided. Please call the three-parameter onResult method, or disable placeholders in the PagedList.Config");
            }
            int i12 = bVar.f33214c;
            if (i10 > 0) {
                List<Object> list = aVar.f33246a;
                if (list.size() % i12 != 0) {
                    throw new IllegalArgumentException("PositionalDataSource requires initial load size to be a multiple of page size to support internal tiling. loadSize " + list.size() + ", position " + i11 + ", totalCount " + (list.size() + i11 + i10) + ", pageSize " + i12);
                }
            }
            if (i11 % i12 != 0) {
                throw new IllegalArgumentException(C2521r.m4025d(i11, i12, "Initial load must be pageSize aligned.Position = ", ", pageSize = "));
            }
        }
        this.f33223b.resumeWith(aVar);
    }
}
