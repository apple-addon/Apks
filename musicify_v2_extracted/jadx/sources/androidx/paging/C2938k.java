package androidx.paging;

import T4.C2368s;
import T4.C2369t;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: androidx.paging.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2938k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2939l<T> f32778a = new C2939l<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zj.c f32779b = Zj.d.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32780c = -1;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(p150gi.c cVar) {
        C2368s c2368s;
        Zj.c cVar2;
        if (cVar instanceof C2368s) {
            c2368s = (C2368s) cVar;
            int i10 = c2368s.f21071e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2368s.f21071e = i10 - Integer.MIN_VALUE;
            } else {
                c2368s = new C2368s(this, cVar);
            }
        } else {
            c2368s = new C2368s(this, cVar);
        }
        Object obj = c2368s.f21069c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2368s.f21071e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            c2368s.f21067a = this;
            cVar2 = this.f32779b;
            c2368s.f21068b = cVar2;
            c2368s.f21071e = 1;
            if (cVar2.a(c2368s) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Zj.c cVar3 = c2368s.f21068b;
            C2938k<T> c2938k = c2368s.f21067a;
            p020ai.r.b(obj);
            cVar2 = cVar3;
            this = c2938k;
        }
        try {
            List<C<T>> listB = this.f32778a.b();
            int size = (this.f32780c - listB.size()) + 1;
            List<C<T>> list = listB;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
            int i12 = 0;
            for (T t9 : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                arrayList.add(new p042bi.A(i12 + size, (C) t9));
                i12 = i13;
            }
            cVar2.b(null);
            return arrayList;
        } catch (Throwable th2) {
            cVar2.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(p042bi.A a10, p150gi.c cVar) {
        C2369t c2369t;
        Zj.c cVar2;
        if (cVar instanceof C2369t) {
            c2369t = (C2369t) cVar;
            int i10 = c2369t.f21083f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2369t.f21083f = i10 - Integer.MIN_VALUE;
            } else {
                c2369t = new C2369t(this, cVar);
            }
        } else {
            c2369t = new C2369t(this, cVar);
        }
        Object obj = c2369t.f21081d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2369t.f21083f;
        if (i11 == 0) {
            p020ai.r.b(obj);
            c2369t.f21078a = this;
            c2369t.f21079b = a10;
            cVar2 = this.f32779b;
            c2369t.f21080c = cVar2;
            c2369t.f21083f = 1;
            if (cVar2.a(c2369t) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Zj.c cVar3 = c2369t.f21080c;
            a10 = c2369t.f21079b;
            C2938k<T> c2938k = c2369t.f21078a;
            p020ai.r.b(obj);
            cVar2 = cVar3;
            this = c2938k;
        }
        try {
            this.f32780c = a10.f36208a;
            this.f32778a.a((C) a10.f36209b);
            Unit unit = Unit.f62964a;
            return Unit.f62964a;
        } finally {
            cVar2.b(null);
        }
    }
}
