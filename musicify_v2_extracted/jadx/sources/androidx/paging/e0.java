package androidx.paging;

import Nj.C1709l;
import java.util.List;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public abstract class e0<T> extends AbstractC2935h<Integer, T> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> {
        public abstract void a(int i10, List list);

        public abstract void b(int i10, List list);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f32718d;

        public b(int i10, int i11, int i12, boolean z10) {
            this.f32715a = i10;
            this.f32716b = i11;
            this.f32717c = i12;
            this.f32718d = z10;
            if (i10 < 0) {
                throw new IllegalStateException(F9.c.a(i10, "invalid start position: ").toString());
            }
            if (i11 < 0) {
                throw new IllegalStateException(F9.c.a(i11, "invalid load size: ").toString());
            }
            if (i12 < 0) {
                throw new IllegalStateException(F9.c.a(i12, "invalid page size: ").toString());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<T> {
        public abstract void a(List<? extends T> list);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32720b;

        public d(int i10, int i11) {
            this.f32719a = i10;
            this.f32720b = i11;
        }
    }

    public e0() {
        super(AbstractC2935h.d.POSITIONAL);
    }

    @Override // androidx.paging.AbstractC2935h
    public final Integer b(Object obj) {
        throw new IllegalStateException("Cannot get key by item in positionalDataSource");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.paging.AbstractC2935h
    public final Object e(AbstractC2935h.e eVar, p150gi.c cVar) throws Throwable {
        T4.D d10 = eVar.f32753a;
        T4.D d11 = T4.D.REFRESH;
        K k10 = eVar.f32754b;
        int iMin = eVar.f32757e;
        if (d10 != d11) {
            kotlin.jvm.internal.l.d(k10);
            int iIntValue = ((Number) k10).intValue();
            if (eVar.f32753a == T4.D.PREPEND) {
                iMin = Math.min(iMin, iIntValue);
                iIntValue -= iMin;
            }
            d dVar = new d(iIntValue, iMin);
            C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(cVar));
            c1709l.s();
            h(dVar, new g0(dVar, this, c1709l));
            Object objR = c1709l.r();
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            return objR;
        }
        int iMax = 0;
        boolean z10 = eVar.f32756d;
        int iMax2 = eVar.f32755c;
        if (k10 != 0) {
            int iIntValue2 = ((Number) k10).intValue();
            if (z10) {
                iMax2 = Math.max(iMax2 / iMin, 2) * iMin;
                iMax = Math.max(0, ((iIntValue2 - (iMax2 / 2)) / iMin) * iMin);
            } else {
                iMax = Math.max(0, iIntValue2 - (iMax2 / 2));
            }
        }
        b bVar = new b(iMax, iMax2, iMin, z10);
        C1709l c1709l2 = new C1709l(1, com.apple.android.music.library3.W.c(cVar));
        c1709l2.s();
        g(bVar, new f0(this, c1709l2, bVar));
        Object objR2 = c1709l2.r();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objR2;
    }

    public abstract void g(b bVar, a<T> aVar);

    public abstract void h(d dVar, c<T> cVar);
}
