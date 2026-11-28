package p212K;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0697j0;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: K.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/h0;", "Lo1/Y;", "LK/l0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C3014h0 extends AbstractC20986Y<C3026l0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4709k f9806a;

    public C3014h0(InterfaceC4709k interfaceC4709k) {
        this.f9806a = interfaceC4709k;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C3026l0(this.f9806a, (C0697j0) null, 6);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C3026l0) cVar).m4861w2(this.f9806a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3014h0) {
            return C19981l.m26521c(this.f9806a, ((C3014h0) obj).f9806a);
        }
        return false;
    }

    public final int hashCode() {
        InterfaceC4709k interfaceC4709k = this.f9806a;
        if (interfaceC4709k != null) {
            return interfaceC4709k.hashCode();
        }
        return 0;
    }
}
