package p170I;

import kotlin.jvm.internal.C19981l;
import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2142q1<V extends AbstractC2146s> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2053G f6900a;

    /* JADX INFO: renamed from: b */
    public V f6901b;

    /* JADX INFO: renamed from: c */
    public V f6902c;

    /* JADX INFO: renamed from: d */
    public V f6903d;

    /* JADX INFO: renamed from: e */
    public final float f6904e;

    public C2142q1(InterfaceC2053G interfaceC2053G) {
        this.f6900a = interfaceC2053G;
        this.f6904e = interfaceC2053G.mo3031b();
    }

    /* JADX INFO: renamed from: a */
    public final float m3519a() {
        return this.f6904e;
    }

    /* JADX INFO: renamed from: b */
    public final V m3520b(V v9, V v10) {
        if (this.f6903d == null) {
            this.f6903d = (V) v9.mo3516c();
        }
        V v11 = this.f6903d;
        if (v11 == null) {
            C19981l.m26531m("targetVector");
            throw null;
        }
        int iMo3515b = v11.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            V v12 = this.f6903d;
            if (v12 == null) {
                C19981l.m26531m("targetVector");
                throw null;
            }
            v12.mo3518e(this.f6900a.mo3033d(v9.mo3514a(i10), v10.mo3514a(i10)), i10);
        }
        V v13 = this.f6903d;
        if (v13 != null) {
            return v13;
        }
        C19981l.m26531m("targetVector");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final V m3521c(long j10, V v9, V v10) {
        if (this.f6902c == null) {
            this.f6902c = (V) v9.mo3516c();
        }
        V v11 = this.f6902c;
        if (v11 == null) {
            C19981l.m26531m("velocityVector");
            throw null;
        }
        int iMo3515b = v11.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            V v12 = this.f6902c;
            if (v12 == null) {
                C19981l.m26531m("velocityVector");
                throw null;
            }
            v9.getClass();
            v12.mo3518e(this.f6900a.mo3034e(j10, v10.mo3514a(i10)), i10);
        }
        V v13 = this.f6902c;
        if (v13 != null) {
            return v13;
        }
        C19981l.m26531m("velocityVector");
        throw null;
    }
}
