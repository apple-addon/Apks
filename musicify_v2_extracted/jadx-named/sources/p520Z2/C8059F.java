package p520Z2;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p651g3.C18641a;

/* JADX INFO: renamed from: Z2.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8059F {

    /* JADX INFO: renamed from: a */
    public final EnumC8062G0 f28032a;

    /* JADX INFO: renamed from: b */
    public final int f28033b;

    /* JADX INFO: renamed from: c */
    public final C18641a.a f28034c;

    /* JADX INFO: renamed from: d */
    public final C18641a.b f28035d;

    public C8059F(EnumC8062G0 enumC8062G0, int i10, C18641a.a aVar, C18641a.b bVar) {
        this.f28032a = enumC8062G0;
        this.f28033b = i10;
        this.f28034c = aVar;
        this.f28035d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8059F)) {
            return false;
        }
        C8059F c8059f = (C8059F) obj;
        return this.f28032a == c8059f.f28032a && this.f28033b == c8059f.f28033b && C19981l.m26521c(this.f28034c, c8059f.f28034c) && C19981l.m26521c(this.f28035d, c8059f.f28035d);
    }

    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f28033b, this.f28032a.hashCode() * 31, 31);
        C18641a.a aVar = this.f28034c;
        int iHashCode = (iM3470a + (aVar == null ? 0 : Integer.hashCode(aVar.f60109a))) * 31;
        C18641a.b bVar = this.f28035d;
        return iHashCode + (bVar != null ? Integer.hashCode(bVar.f60110a) : 0);
    }

    public final String toString() {
        return "ContainerSelector(type=" + this.f28032a + ", numChildren=" + this.f28033b + ", horizontalAlignment=" + this.f28034c + ", verticalAlignment=" + this.f28035d + ')';
    }

    public /* synthetic */ C8059F(EnumC8062G0 enumC8062G0, int i10, C18641a.a aVar, C18641a.b bVar, int i11) {
        this(enumC8062G0, i10, (i11 & 4) != 0 ? null : aVar, (i11 & 8) != 0 ? null : bVar);
    }
}
