package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p1<V extends AbstractC1262s> implements o1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1264t f6824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V f6825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V f6826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f6827d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1264t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F f6828a;

        public a(F f10) {
            this.f6828a = f10;
        }

        @Override // I.InterfaceC1264t
        public final F get(int i10) {
            return this.f6828a;
        }
    }

    public p1(InterfaceC1264t interfaceC1264t) {
        this.f6824a = interfaceC1264t;
    }

    @Override // I.j1
    public final long b(V v9, V v10, V v11) {
        int iB = v9.b();
        long jMax = 0;
        for (int i10 = 0; i10 < iB; i10++) {
            jMax = Math.max(jMax, this.f6824a.get(i10).e(v9.a(i10), v10.a(i10), v11.a(i10)));
        }
        return jMax;
    }

    @Override // I.j1
    public final V d(V v9, V v10, V v11) {
        if (this.f6827d == null) {
            this.f6827d = (V) v11.c();
        }
        V v12 = this.f6827d;
        if (v12 == null) {
            kotlin.jvm.internal.l.m("endVelocityVector");
            throw null;
        }
        int iB = v12.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v13 = this.f6827d;
            if (v13 == null) {
                kotlin.jvm.internal.l.m("endVelocityVector");
                throw null;
            }
            v13.e(this.f6824a.get(i10).b(v9.a(i10), v10.a(i10), v11.a(i10)), i10);
        }
        V v14 = this.f6827d;
        if (v14 != null) {
            return v14;
        }
        kotlin.jvm.internal.l.m("endVelocityVector");
        throw null;
    }

    @Override // I.j1
    public final V h(long j10, V v9, V v10, V v11) {
        if (this.f6825b == null) {
            this.f6825b = (V) v9.c();
        }
        V v12 = this.f6825b;
        if (v12 == null) {
            kotlin.jvm.internal.l.m("valueVector");
            throw null;
        }
        int iB = v12.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v13 = this.f6825b;
            if (v13 == null) {
                kotlin.jvm.internal.l.m("valueVector");
                throw null;
            }
            v13.e(this.f6824a.get(i10).c(j10, v9.a(i10), v10.a(i10), v11.a(i10)), i10);
        }
        V v14 = this.f6825b;
        if (v14 != null) {
            return v14;
        }
        kotlin.jvm.internal.l.m("valueVector");
        throw null;
    }

    @Override // I.j1
    public final V i(long j10, V v9, V v10, V v11) {
        if (this.f6826c == null) {
            this.f6826c = (V) v11.c();
        }
        V v12 = this.f6826c;
        if (v12 == null) {
            kotlin.jvm.internal.l.m("velocityVector");
            throw null;
        }
        int iB = v12.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v13 = this.f6826c;
            if (v13 == null) {
                kotlin.jvm.internal.l.m("velocityVector");
                throw null;
            }
            v13.e(this.f6824a.get(i10).d(j10, v9.a(i10), v10.a(i10), v11.a(i10)), i10);
        }
        V v14 = this.f6826c;
        if (v14 != null) {
            return v14;
        }
        kotlin.jvm.internal.l.m("velocityVector");
        throw null;
    }

    public p1(F f10) {
        this(new a(f10));
    }
}
