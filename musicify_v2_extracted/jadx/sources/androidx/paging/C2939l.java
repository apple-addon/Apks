package androidx.paging;

import java.util.ArrayList;
import java.util.List;
import p042bi.C3148l;

/* JADX INFO: renamed from: androidx.paging.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2939l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3148l<n0<T>> f32799c = new C3148l<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f32800d = new B();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C2951y f32801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32802f;

    /* JADX INFO: renamed from: androidx.paging.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32803a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T4.D.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32803a = iArr;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void a(C<T> event) {
        kotlin.jvm.internal.l.g(event, "event");
        this.f32802f = true;
        boolean z10 = event instanceof C.b;
        int i10 = 0;
        C3148l<n0<T>> c3148l = this.f32799c;
        B b10 = this.f32800d;
        if (z10) {
            C.b bVar = (C.b) event;
            b10.c(bVar.f32463e);
            this.f32801e = bVar.f32464f;
            int i11 = a.f32803a[bVar.f32459a.ordinal()];
            int i12 = bVar.f32461c;
            List<n0<T>> list = bVar.f32460b;
            if (i11 == 1) {
                this.f32797a = i12;
                int size = list.size() - 1;
                p425ui.e eVar = new p425ui.e(size, P0.o.k(size, 0, -1), -1);
                while (eVar.f76981c) {
                    c3148l.addFirst(list.get(eVar.a()));
                }
                return;
            }
            int i13 = bVar.f32462d;
            if (i11 == 2) {
                this.f32798b = i13;
                c3148l.addAll(list);
                return;
            } else {
                if (i11 != 3) {
                    return;
                }
                c3148l.clear();
                this.f32798b = i13;
                this.f32797a = i12;
                c3148l.addAll(list);
                return;
            }
        }
        if (!(event instanceof C.a)) {
            if (event instanceof C.c) {
                C.c cVar = (C.c) event;
                b10.c(cVar.f32465a);
                this.f32801e = cVar.f32466b;
                return;
            } else {
                if (event instanceof C.d) {
                    c3148l.clear();
                    this.f32798b = 0;
                    this.f32797a = 0;
                    c3148l.addLast(new n0<>(0, ((C.d) event).f32467a));
                    return;
                }
                return;
            }
        }
        C.a aVar = (C.a) event;
        AbstractC2950x.c cVar2 = AbstractC2950x.c.f32877c;
        T4.D d10 = aVar.f32453a;
        b10.b(d10, cVar2);
        int i14 = a.f32803a[d10.ordinal()];
        int i15 = aVar.f32456d;
        if (i14 == 1) {
            this.f32797a = i15;
            int iB = aVar.b();
            while (i10 < iB) {
                c3148l.removeFirst();
                i10++;
            }
            return;
        }
        if (i14 != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.f32798b = i15;
        int iB2 = aVar.b();
        while (i10 < iB2) {
            c3148l.removeLast();
            i10++;
        }
    }

    public final List<C<T>> b() {
        if (!this.f32802f) {
            return p042bi.x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        C2951y c2951yD = this.f32800d.d();
        C3148l<n0<T>> c3148l = this.f32799c;
        if (c3148l.isEmpty()) {
            arrayList.add(new C.c(c2951yD, this.f32801e));
            return arrayList;
        }
        C.b<Object> bVar = C.b.f32458g;
        arrayList.add(new C.b(T4.D.REFRESH, p042bi.v.M0(c3148l), this.f32797a, this.f32798b, c2951yD, this.f32801e));
        return arrayList;
    }
}
