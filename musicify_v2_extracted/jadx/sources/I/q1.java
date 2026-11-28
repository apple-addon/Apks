package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q1<V extends AbstractC1262s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f6835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V f6836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V f6837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f6838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6839e;

    public q1(G g10) {
        this.f6835a = g10;
        this.f6839e = g10.b();
    }

    public final float a() {
        return this.f6839e;
    }

    public final V b(V v9, V v10) {
        if (this.f6838d == null) {
            this.f6838d = (V) v9.c();
        }
        V v11 = this.f6838d;
        if (v11 == null) {
            kotlin.jvm.internal.l.m("targetVector");
            throw null;
        }
        int iB = v11.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v12 = this.f6838d;
            if (v12 == null) {
                kotlin.jvm.internal.l.m("targetVector");
                throw null;
            }
            v12.e(this.f6835a.d(v9.a(i10), v10.a(i10)), i10);
        }
        V v13 = this.f6838d;
        if (v13 != null) {
            return v13;
        }
        kotlin.jvm.internal.l.m("targetVector");
        throw null;
    }

    public final V c(long j10, V v9, V v10) {
        if (this.f6837c == null) {
            this.f6837c = (V) v9.c();
        }
        V v11 = this.f6837c;
        if (v11 == null) {
            kotlin.jvm.internal.l.m("velocityVector");
            throw null;
        }
        int iB = v11.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v12 = this.f6837c;
            if (v12 == null) {
                kotlin.jvm.internal.l.m("velocityVector");
                throw null;
            }
            v9.getClass();
            v12.e(this.f6835a.e(j10, v10.a(i10)), i10);
        }
        V v13 = this.f6837c;
        if (v13 != null) {
            return v13;
        }
        kotlin.jvm.internal.l.m("velocityVector");
        throw null;
    }
}
