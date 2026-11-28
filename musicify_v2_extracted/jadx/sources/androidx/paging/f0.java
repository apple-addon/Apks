package androidx.paging;

import Nj.C1709l;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends e0.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object> f32725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f32726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0.b f32727c;

    public f0(e0 e0Var, C1709l c1709l, e0.b bVar) {
        this.f32725a = e0Var;
        this.f32726b = c1709l;
        this.f32727c = bVar;
    }

    @Override // androidx.paging.e0.a
    public final void a(int i10, List list) {
        if (this.f32725a.d()) {
            this.f32726b.resumeWith(new AbstractC2935h.a(p042bi.x.f36258a, null, null, 0, 0));
        } else {
            int size = list.size();
            c(this.f32727c, new AbstractC2935h.a<>(list, null, size == i10 ? null : Integer.valueOf(size), 0, i10 - list.size()));
        }
    }

    @Override // androidx.paging.e0.a
    public final void b(int i10, List data) {
        kotlin.jvm.internal.l.g(data, "data");
        if (this.f32725a.d()) {
            this.f32726b.resumeWith(new AbstractC2935h.a(p042bi.x.f36258a, null, null, 0, 0));
        } else {
            c(this.f32727c, new AbstractC2935h.a<>(data, i10 == 0 ? null : Integer.valueOf(i10), Integer.valueOf(data.size() + i10), i10, Integer.MIN_VALUE));
        }
    }

    public final void c(e0.b bVar, AbstractC2935h.a<Object> aVar) {
        int i10;
        if (bVar.f32718d) {
            int i11 = aVar.f32751d;
            if (i11 == Integer.MIN_VALUE || (i10 = aVar.f32752e) == Integer.MIN_VALUE) {
                throw new IllegalStateException("Placeholders requested, but totalCount not provided. Please call the three-parameter onResult method, or disable placeholders in the PagedList.Config");
            }
            int i12 = bVar.f32717c;
            if (i10 > 0) {
                List<Object> list = aVar.f32748a;
                if (list.size() % i12 != 0) {
                    throw new IllegalArgumentException("PositionalDataSource requires initial load size to be a multiple of page size to support internal tiling. loadSize " + list.size() + ", position " + i11 + ", totalCount " + (list.size() + i11 + i10) + ", pageSize " + i12);
                }
            }
            if (i11 % i12 != 0) {
                throw new IllegalArgumentException(J3.r.d(i11, i12, "Initial load must be pageSize aligned.Position = ", ", pageSize = "));
            }
        }
        this.f32726b.resumeWith(aVar);
    }
}
