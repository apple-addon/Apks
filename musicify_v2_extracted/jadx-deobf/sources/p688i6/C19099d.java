package p688i6;

import kotlin.jvm.internal.C19981l;
import p708j6.EnumC19317c;
import p708j6.EnumC19320f;
import p708j6.InterfaceC19322h;
import p762m6.InterfaceC20580c;

/* JADX INFO: renamed from: i6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19099d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19322h f61138a;

    /* JADX INFO: renamed from: b */
    public final EnumC19320f f61139b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20580c.a f61140c;

    /* JADX INFO: renamed from: d */
    public final EnumC19317c f61141d;

    /* JADX INFO: renamed from: e */
    public final Boolean f61142e;

    public C19099d(InterfaceC19322h interfaceC19322h, EnumC19320f enumC19320f, InterfaceC20580c.a aVar, EnumC19317c enumC19317c, Boolean bool) {
        this.f61138a = interfaceC19322h;
        this.f61139b = enumC19320f;
        this.f61140c = aVar;
        this.f61141d = enumC19317c;
        this.f61142e = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19099d)) {
            return false;
        }
        C19099d c19099d = (C19099d) obj;
        c19099d.getClass();
        return C19981l.m26521c(this.f61138a, c19099d.f61138a) && this.f61139b == c19099d.f61139b && C19981l.m26521c(this.f61140c, c19099d.f61140c) && this.f61141d == c19099d.f61141d && C19981l.m26521c(this.f61142e, c19099d.f61142e);
    }

    public final int hashCode() {
        InterfaceC19322h interfaceC19322h = this.f61138a;
        int iHashCode = (interfaceC19322h != null ? interfaceC19322h.hashCode() : 0) * 31;
        EnumC19320f enumC19320f = this.f61139b;
        int iHashCode2 = (iHashCode + (enumC19320f != null ? enumC19320f.hashCode() : 0)) * 28629151;
        InterfaceC20580c.a aVar = this.f61140c;
        int iHashCode3 = (iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        EnumC19317c enumC19317c = this.f61141d;
        int iHashCode4 = (iHashCode3 + (enumC19317c != null ? enumC19317c.hashCode() : 0)) * 961;
        Boolean bool = this.f61142e;
        return (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 923521;
    }
}
