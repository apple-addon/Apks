package p518zd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.net.InetAddress;
import p164hd.InterfaceC5015i;
import p264md.a;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.w;
import p440vd.d;
import p478xd.h;

/* JADX INFO: renamed from: zd.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7075p extends T<InetAddress> implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f87418c;

    public C7075p(boolean z10) {
        super(InetAddress.class);
        this.f87418c = z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        boolean z10;
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, this.f87388a);
        if (dVarK != null) {
            InterfaceC5015i.c cVar2 = dVarK.f59204b;
            if (cVar2.a() || cVar2 == InterfaceC5015i.c.ARRAY) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return z10 != this.f87418c ? new C7075p(z10) : this;
    }

    @Override // p303od.l
    public final /* bridge */ /* synthetic */ void f(Object obj, f fVar, w wVar) throws IOException {
        o((InetAddress) obj, fVar);
    }

    @Override // p518zd.T, p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        InetAddress inetAddress = (InetAddress) obj;
        a aVarD = dVar.d(inetAddress, k.VALUE_STRING);
        aVarD.f65460b = InetAddress.class;
        a aVarE = dVar.e(fVar, aVarD);
        o(inetAddress, fVar);
        dVar.f(fVar, aVarE);
    }

    public final void o(InetAddress inetAddress, f fVar) throws IOException {
        String strTrim;
        if (this.f87418c) {
            strTrim = inetAddress.getHostAddress();
        } else {
            strTrim = inetAddress.toString().trim();
            int iIndexOf = strTrim.indexOf(47);
            if (iIndexOf >= 0) {
                strTrim = iIndexOf == 0 ? strTrim.substring(1) : strTrim.substring(0, iIndexOf);
            }
        }
        fVar.o0(strTrim);
    }
}
