package p170I;

import kotlin.jvm.internal.C19981l;
import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2139p1<V extends AbstractC2146s> implements InterfaceC2136o1<V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2149t f6889a;

    /* JADX INFO: renamed from: b */
    public V f6890b;

    /* JADX INFO: renamed from: c */
    public V f6891c;

    /* JADX INFO: renamed from: d */
    public V f6892d;

    /* JADX INFO: renamed from: I.p1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2149t {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2051F f6893a;

        public a(InterfaceC2051F interfaceC2051F) {
            this.f6893a = interfaceC2051F;
        }

        @Override // p170I.InterfaceC2149t
        public final InterfaceC2051F get(int i10) {
            return this.f6893a;
        }
    }

    public C2139p1(InterfaceC2149t interfaceC2149t) {
        this.f6889a = interfaceC2149t;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: b */
    public final long mo1508b(V v9, V v10, V v11) {
        int iMo3515b = v9.mo3515b();
        long jMax = 0;
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            jMax = Math.max(jMax, this.f6889a.get(i10).mo3415e(v9.mo3514a(i10), v10.mo3514a(i10), v11.mo3514a(i10)));
        }
        return jMax;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: d */
    public final V mo1510d(V v9, V v10, V v11) {
        if (this.f6892d == null) {
            this.f6892d = (V) v11.mo3516c();
        }
        V v12 = this.f6892d;
        if (v12 == null) {
            C19981l.m26531m("endVelocityVector");
            throw null;
        }
        int iMo3515b = v12.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            V v13 = this.f6892d;
            if (v13 == null) {
                C19981l.m26531m("endVelocityVector");
                throw null;
            }
            v13.mo3518e(this.f6889a.get(i10).mo3412b(v9.mo3514a(i10), v10.mo3514a(i10), v11.mo3514a(i10)), i10);
        }
        V v14 = this.f6892d;
        if (v14 != null) {
            return v14;
        }
        C19981l.m26531m("endVelocityVector");
        throw null;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: h */
    public final V mo1511h(long j10, V v9, V v10, V v11) {
        if (this.f6890b == null) {
            this.f6890b = (V) v9.mo3516c();
        }
        V v12 = this.f6890b;
        if (v12 == null) {
            C19981l.m26531m("valueVector");
            throw null;
        }
        int iMo3515b = v12.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            V v13 = this.f6890b;
            if (v13 == null) {
                C19981l.m26531m("valueVector");
                throw null;
            }
            v13.mo3518e(this.f6889a.get(i10).mo3413c(j10, v9.mo3514a(i10), v10.mo3514a(i10), v11.mo3514a(i10)), i10);
        }
        V v14 = this.f6890b;
        if (v14 != null) {
            return v14;
        }
        C19981l.m26531m("valueVector");
        throw null;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: i */
    public final V mo1512i(long j10, V v9, V v10, V v11) {
        if (this.f6891c == null) {
            this.f6891c = (V) v11.mo3516c();
        }
        V v12 = this.f6891c;
        if (v12 == null) {
            C19981l.m26531m("velocityVector");
            throw null;
        }
        int iMo3515b = v12.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            V v13 = this.f6891c;
            if (v13 == null) {
                C19981l.m26531m("velocityVector");
                throw null;
            }
            v13.mo3518e(this.f6889a.get(i10).mo3414d(j10, v9.mo3514a(i10), v10.mo3514a(i10), v11.mo3514a(i10)), i10);
        }
        V v14 = this.f6891c;
        if (v14 != null) {
            return v14;
        }
        C19981l.m26531m("velocityVector");
        throw null;
    }

    public C2139p1(InterfaceC2051F interfaceC2051F) {
        this(new a(interfaceC2051F));
    }
}
