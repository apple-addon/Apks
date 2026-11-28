package p212K;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p195J3.C2519q;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p378S0.InterfaceC5653c;
import p438V0.C6997i0;
import p438V0.InterfaceC6991f0;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;

/* JADX INFO: renamed from: K.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/L;", "Lo1/Y;", "LK/K;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C2963L extends AbstractC20986Y<C2961K> {

    /* JADX INFO: renamed from: a */
    public final float f9591a;

    /* JADX INFO: renamed from: b */
    public final C6997i0 f9592b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6991f0 f9593c;

    public C2963L(float f10, C6997i0 c6997i0, InterfaceC6991f0 interfaceC6991f0) {
        this.f9591a = f10;
        this.f9592b = c6997i0;
        this.f9593c = interfaceC6991f0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C2961K(this.f9591a, this.f9592b, this.f9593c);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C2961K c2961k = (C2961K) cVar;
        float f10 = c2961k.f9585T;
        float f11 = this.f9591a;
        boolean zM6472e = C4292f.m6472e(f10, f11);
        InterfaceC5653c interfaceC5653c = c2961k.f9588W;
        if (!zM6472e) {
            c2961k.f9585T = f11;
            interfaceC5653c.mo8251W0();
        }
        C6997i0 c6997i0 = c2961k.f9586U;
        C6997i0 c6997i1 = this.f9592b;
        if (!C19981l.m26521c(c6997i0, c6997i1)) {
            c2961k.f9586U = c6997i1;
            interfaceC5653c.mo8251W0();
        }
        InterfaceC6991f0 interfaceC6991f0 = c2961k.f9587V;
        InterfaceC6991f0 interfaceC6991f1 = this.f9593c;
        if (C19981l.m26521c(interfaceC6991f0, interfaceC6991f1)) {
            return;
        }
        c2961k.f9587V = interfaceC6991f1;
        interfaceC5653c.mo8251W0();
        C21008k.m27770g(c2961k).m27572Q();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2963L)) {
            return false;
        }
        C2963L c2963l = (C2963L) obj;
        return C4292f.m6472e(this.f9591a, c2963l.f9591a) && C19981l.m26521c(this.f9592b, c2963l.f9592b) && C19981l.m26521c(this.f9593c, c2963l.f9593c);
    }

    public final int hashCode() {
        return this.f9593c.hashCode() + ((this.f9592b.hashCode() + (Float.hashCode(this.f9591a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BorderModifierNodeElement(width=");
        C2519q.m4022e(this.f9591a, ", brush=", sb2);
        sb2.append(this.f9592b);
        sb2.append(", shape=");
        sb2.append(this.f9593c);
        sb2.append(')');
        return sb2.toString();
    }
}
