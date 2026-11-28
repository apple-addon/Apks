package p518zd;

import Bd.i;
import J3.B;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p164hd.InterfaceC5015i;
import p303od.c;
import p303od.l;
import p303od.v;
import p303od.w;
import p323pd.a;
import p478xd.h;

/* JADX INFO: renamed from: zd.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class C7072m extends T<Enum<?>> implements h {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f87416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f87417d;

    public C7072m(i iVar, Boolean bool) {
        super(iVar.f1254a);
        this.f87416c = iVar;
        this.f87417d = bool;
    }

    public static Boolean o(Class<?> cls, InterfaceC5015i.d dVar, boolean z10, Boolean bool) {
        InterfaceC5015i.c cVar = dVar == null ? null : dVar.f59204b;
        if (cVar == null || cVar == InterfaceC5015i.c.ANY || cVar == InterfaceC5015i.c.SCALAR) {
            return bool;
        }
        if (cVar == InterfaceC5015i.c.STRING || cVar == InterfaceC5015i.c.NATURAL) {
            return Boolean.FALSE;
        }
        if (cVar.a() || cVar == InterfaceC5015i.c.ARRAY) {
            return Boolean.TRUE;
        }
        String name = cls.getName();
        String str = z10 ? "class" : "property";
        StringBuilder sb2 = new StringBuilder("Unsupported serialization shape (");
        sb2.append(cVar);
        sb2.append(") for Enum ");
        sb2.append(name);
        sb2.append(", not supported as ");
        throw new IllegalArgumentException(B.a(sb2, str, " annotation"));
    }

    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws p303od.i {
        Boolean bool;
        Boolean boolO;
        Class<T> cls = this.f87388a;
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, cls);
        return (dVarK == null || (boolO = o(cls, dVarK, false, (bool = this.f87417d))) == bool) ? this : new C7072m(this.f87416c, boolO);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        boolean zJ;
        Enum r10 = (Enum) obj;
        Boolean bool = this.f87417d;
        if (bool != null) {
            zJ = bool.booleanValue();
        } else {
            zJ = wVar.f67407a.j(v.WRITE_ENUMS_USING_INDEX);
        }
        if (zJ) {
            fVar.u(r10.ordinal());
            return;
        }
        if (wVar.f67407a.j(v.WRITE_ENUMS_USING_TO_STRING)) {
            fVar.o0(r10.toString());
        } else {
            fVar.v0(this.f87416c.f1255b[r10.ordinal()]);
        }
    }
}
