package p805ok;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.C19981l;
import p134G4.C1516L;
import p234L0.C3408a;
import p721jk.AbstractC19574C;
import p721jk.AbstractC19577F;
import p721jk.AbstractC19595p;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.InterfaceC19601v;
import p783nk.C20911c;
import p783nk.C20913e;
import p783nk.C20915g;
import p839qk.C22871a;
import p939wk.C24727B;
import p939wk.C24758v;

/* JADX INFO: renamed from: ok.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21255b implements InterfaceC19601v {
    /* JADX WARN: Code duplicated, block: B:102:0x0193 A[Catch: IOException -> 0x0103, TryCatch #11 {IOException -> 0x0103, blocks: (B:70:0x00f5, B:72:0x00fe, B:75:0x0106, B:83:0x012a, B:85:0x0133, B:86:0x0136, B:87:0x014a, B:89:0x0169, B:98:0x0186, B:102:0x0193, B:104:0x01a4, B:106:0x01ae, B:107:0x01b8, B:91:0x0173), top: B:134:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01a4 A[Catch: IOException -> 0x0103, TryCatch #11 {IOException -> 0x0103, blocks: (B:70:0x00f5, B:72:0x00fe, B:75:0x0106, B:83:0x012a, B:85:0x0133, B:86:0x0136, B:87:0x014a, B:89:0x0169, B:98:0x0186, B:102:0x0193, B:104:0x01a4, B:106:0x01ae, B:107:0x01b8, B:91:0x0173), top: B:134:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c2 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fe A[Catch: IOException -> 0x0103, TryCatch #11 {IOException -> 0x0103, blocks: (B:70:0x00f5, B:72:0x00fe, B:75:0x0106, B:83:0x012a, B:85:0x0133, B:86:0x0136, B:87:0x014a, B:89:0x0169, B:98:0x0186, B:102:0x0193, B:104:0x01a4, B:106:0x01ae, B:107:0x01b8, B:91:0x0173), top: B:134:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0133 A[Catch: IOException -> 0x0103, TryCatch #11 {IOException -> 0x0103, blocks: (B:70:0x00f5, B:72:0x00fe, B:75:0x0106, B:83:0x012a, B:85:0x0133, B:86:0x0136, B:87:0x014a, B:89:0x0169, B:98:0x0186, B:102:0x0193, B:104:0x01a4, B:106:0x01ae, B:107:0x01b8, B:91:0x0173), top: B:134:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0173 A[Catch: IOException -> 0x0103, TRY_LEAVE, TryCatch #11 {IOException -> 0x0103, blocks: (B:70:0x00f5, B:72:0x00fe, B:75:0x0106, B:83:0x012a, B:85:0x0133, B:86:0x0136, B:87:0x014a, B:89:0x0169, B:98:0x0186, B:102:0x0193, B:104:0x01a4, B:106:0x01ae, B:107:0x01b8, B:91:0x0173), top: B:134:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0182  */
    /* JADX WARN: Code duplicated, block: B:98:0x0186 A[Catch: IOException -> 0x0103, TRY_ENTER, TryCatch #11 {IOException -> 0x0103, blocks: (B:70:0x00f5, B:72:0x00fe, B:75:0x0106, B:83:0x012a, B:85:0x0133, B:86:0x0136, B:87:0x014a, B:89:0x0169, B:98:0x0186, B:102:0x0193, B:104:0x01a4, B:106:0x01ae, B:107:0x01b8, B:91:0x0173), top: B:134:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x018b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, jk.D$a] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [jk.D$a] */
    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) throws Throwable {
        Object objM27469c;
        InterfaceC21257d interfaceC21257d;
        IOException iOException;
        ?? M27469c;
        C19575D c19575dM25978a;
        int i10;
        C19575D c19575dM25978a2;
        AbstractC19577F abstractC19577F;
        long jMo392b;
        Long lValueOf;
        IOException iOException2;
        Object obj;
        boolean z10;
        boolean z11;
        C20911c c20911c = c21259f.f69115d;
        C19981l.m26522d(c20911c);
        AbstractC19595p abstractC19595p = c20911c.f67819b;
        C20913e c20913e = c20911c.f67818a;
        InterfaceC21257d interfaceC21257d2 = c20911c.f67821d;
        C20915g c20915g = c20911c.f67823f;
        C19572A c19572a = c21259f.f69116e;
        AbstractC19574C abstractC19574C = c19572a.f62870d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z12 = true;
        try {
            try {
                abstractC19595p.requestHeadersStart(c20913e);
                interfaceC21257d2.mo28029d(c19572a);
                abstractC19595p.requestHeadersEnd(c20913e, c19572a);
                try {
                    if (!C1516L.m2615d(c19572a.f62868b) || abstractC19574C == null) {
                        interfaceC21257d = interfaceC21257d2;
                        iOException2 = null;
                        c20913e.m27481g(c20911c, true, false, null);
                        objM27469c = null;
                    } else {
                        try {
                            try {
                                if ("100-continue".equalsIgnoreCase(c19572a.f62869c.m26022d("Expect"))) {
                                    try {
                                        interfaceC21257d2.mo28032g();
                                        objM27469c = c20911c.m27469c(true);
                                        try {
                                            abstractC19595p.responseHeadersStart(c20913e);
                                            obj = objM27469c;
                                            z10 = false;
                                        } catch (IOException e10) {
                                            e = e10;
                                            interfaceC21257d = interfaceC21257d2;
                                            if (e instanceof C22871a) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    } catch (IOException e11) {
                                        abstractC19595p.requestFailed(c20913e, e11);
                                        c20911c.m27470d(e11);
                                        throw e11;
                                    }
                                } else {
                                    z10 = true;
                                    obj = null;
                                }
                                try {
                                    if (obj == null) {
                                        try {
                                            AbstractC19574C abstractC19574C2 = c19572a.f62870d;
                                            C19981l.m26522d(abstractC19574C2);
                                            long jMo345a = abstractC19574C2.mo345a();
                                            abstractC19595p.requestBodyStart(c20913e);
                                            z11 = z10;
                                            try {
                                                interfaceC21257d = interfaceC21257d2;
                                                C24727B c24727bM30834a = C24758v.m30834a(new C20911c.a(c20911c, interfaceC21257d2.mo28030e(c19572a, jMo345a), jMo345a));
                                                abstractC19574C.mo347c(c24727bM30834a);
                                                c24727bM30834a.close();
                                            } catch (IOException e12) {
                                                e = e12;
                                                interfaceC21257d = interfaceC21257d2;
                                                objM27469c = obj;
                                                z12 = z11;
                                                if (e instanceof C22871a) {
                                                    throw e;
                                                }
                                                throw e;
                                            }
                                        } catch (IOException e13) {
                                            e = e13;
                                            interfaceC21257d = interfaceC21257d2;
                                            z11 = z10;
                                        }
                                    } else {
                                        interfaceC21257d = interfaceC21257d2;
                                        z11 = z10;
                                        c20913e.m27481g(c20911c, true, false, null);
                                        if (c20915g.f67871g == null) {
                                            z12 = false;
                                        }
                                        if (!z12) {
                                            interfaceC21257d.mo28027b().m27495k();
                                        }
                                    }
                                    objM27469c = obj;
                                    z12 = z11;
                                    iOException2 = null;
                                } catch (IOException e14) {
                                    e = e14;
                                }
                            } catch (IOException e15) {
                                e = e15;
                                interfaceC21257d = interfaceC21257d2;
                                objM27469c = null;
                                if (e instanceof C22871a) {
                                    throw e;
                                }
                                throw e;
                            }
                        } catch (IOException e16) {
                            e = e16;
                        }
                    }
                    try {
                        interfaceC21257d.mo28026a();
                        M27469c = objM27469c;
                        iOException = iOException2;
                        if (M27469c == 0) {
                            try {
                                M27469c = c20911c.m27469c(false);
                                C19981l.m26522d(M27469c);
                                if (z12) {
                                    abstractC19595p.responseHeadersStart(c20913e);
                                    z12 = false;
                                }
                            } catch (IOException e17) {
                                if (iOException == null) {
                                    throw e17;
                                }
                                C3408a.m5302g(iOException, e17);
                                throw iOException;
                            }
                        }
                        M27469c.f62895a = c19572a;
                        M27469c.f62899e = c20915g.f67869e;
                        M27469c.f62905k = jCurrentTimeMillis;
                        M27469c.f62906l = System.currentTimeMillis();
                        c19575dM25978a = M27469c.m25978a();
                        i10 = c19575dM25978a.f62885d;
                        if (i10 != 100 || (102 <= i10 && i10 < 200)) {
                            C19575D.a aVarM27469c = c20911c.m27469c(false);
                            C19981l.m26522d(aVarM27469c);
                            if (z12) {
                                abstractC19595p.responseHeadersStart(c20913e);
                            }
                            aVarM27469c.f62895a = c19572a;
                            aVarM27469c.f62899e = c20915g.f67869e;
                            aVarM27469c.f62905k = jCurrentTimeMillis;
                            aVarM27469c.f62906l = System.currentTimeMillis();
                            c19575dM25978a = aVarM27469c.m25978a();
                            i10 = c19575dM25978a.f62885d;
                        }
                        abstractC19595p.responseHeadersEnd(c20913e, c19575dM25978a);
                        C19575D.a aVarM25976h = c19575dM25978a.m25976h();
                        aVarM25976h.f62901g = c20911c.m27468b(c19575dM25978a);
                        c19575dM25978a2 = aVarM25976h.m25978a();
                        if ("close".equalsIgnoreCase(c19575dM25978a2.f62882a.f62869c.m26022d("Connection")) || "close".equalsIgnoreCase(C19575D.m25973b("Connection", c19575dM25978a2))) {
                            interfaceC21257d.mo28027b().m27495k();
                        }
                        if (i10 != 204 || i10 == 205) {
                            abstractC19577F = c19575dM25978a2.f62888g;
                            if (abstractC19577F != null) {
                                jMo392b = abstractC19577F.mo392b();
                            } else {
                                jMo392b = -1;
                            }
                            if (jMo392b > 0) {
                                StringBuilder sb2 = new StringBuilder("HTTP ");
                                sb2.append(i10);
                                sb2.append(" had non-zero Content-Length: ");
                                if (abstractC19577F != null) {
                                    lValueOf = Long.valueOf(abstractC19577F.mo392b());
                                } else {
                                    lValueOf = null;
                                }
                                sb2.append(lValueOf);
                                throw new ProtocolException(sb2.toString());
                            }
                        }
                        return c19575dM25978a2;
                    } catch (IOException e18) {
                        try {
                            abstractC19595p.requestFailed(c20913e, e18);
                            c20911c.m27470d(e18);
                            throw e18;
                        } catch (IOException e19) {
                            e = e19;
                            if (e instanceof C22871a) {
                                throw e;
                            }
                            throw e;
                        }
                    }
                } catch (IOException e20) {
                    e = e20;
                    interfaceC21257d = interfaceC21257d2;
                    interfaceC21257d2 = null;
                    objM27469c = interfaceC21257d2;
                    if ((e instanceof C22871a) || !c20911c.f67822e) {
                        throw e;
                    }
                    Object obj2 = objM27469c;
                    iOException = e;
                    M27469c = obj2;
                    if (M27469c == 0) {
                        M27469c = c20911c.m27469c(false);
                        C19981l.m26522d(M27469c);
                        if (z12) {
                            abstractC19595p.responseHeadersStart(c20913e);
                            z12 = false;
                        }
                    }
                    M27469c.f62895a = c19572a;
                    M27469c.f62899e = c20915g.f67869e;
                    M27469c.f62905k = jCurrentTimeMillis;
                    M27469c.f62906l = System.currentTimeMillis();
                    c19575dM25978a = M27469c.m25978a();
                    i10 = c19575dM25978a.f62885d;
                    if (i10 != 100) {
                        C19575D.a aVarM27469c2 = c20911c.m27469c(false);
                        C19981l.m26522d(aVarM27469c2);
                        if (z12) {
                            abstractC19595p.responseHeadersStart(c20913e);
                        }
                        aVarM27469c2.f62895a = c19572a;
                        aVarM27469c2.f62899e = c20915g.f67869e;
                        aVarM27469c2.f62905k = jCurrentTimeMillis;
                        aVarM27469c2.f62906l = System.currentTimeMillis();
                        c19575dM25978a = aVarM27469c2.m25978a();
                        i10 = c19575dM25978a.f62885d;
                    } else {
                        C19575D.a aVarM27469c3 = c20911c.m27469c(false);
                        C19981l.m26522d(aVarM27469c3);
                        if (z12) {
                            abstractC19595p.responseHeadersStart(c20913e);
                        }
                        aVarM27469c3.f62895a = c19572a;
                        aVarM27469c3.f62899e = c20915g.f67869e;
                        aVarM27469c3.f62905k = jCurrentTimeMillis;
                        aVarM27469c3.f62906l = System.currentTimeMillis();
                        c19575dM25978a = aVarM27469c3.m25978a();
                        i10 = c19575dM25978a.f62885d;
                    }
                    abstractC19595p.responseHeadersEnd(c20913e, c19575dM25978a);
                    C19575D.a aVarM25976h2 = c19575dM25978a.m25976h();
                    aVarM25976h2.f62901g = c20911c.m27468b(c19575dM25978a);
                    c19575dM25978a2 = aVarM25976h2.m25978a();
                    if ("close".equalsIgnoreCase(c19575dM25978a2.f62882a.f62869c.m26022d("Connection"))) {
                        interfaceC21257d.mo28027b().m27495k();
                    } else {
                        interfaceC21257d.mo28027b().m27495k();
                    }
                    if (i10 != 204) {
                        abstractC19577F = c19575dM25978a2.f62888g;
                        if (abstractC19577F != null) {
                            jMo392b = abstractC19577F.mo392b();
                        } else {
                            jMo392b = -1;
                        }
                        if (jMo392b > 0) {
                            StringBuilder sb3 = new StringBuilder("HTTP ");
                            sb3.append(i10);
                            sb3.append(" had non-zero Content-Length: ");
                            if (abstractC19577F != null) {
                                lValueOf = Long.valueOf(abstractC19577F.mo392b());
                            } else {
                                lValueOf = null;
                            }
                            sb3.append(lValueOf);
                            throw new ProtocolException(sb3.toString());
                        }
                    } else {
                        abstractC19577F = c19575dM25978a2.f62888g;
                        if (abstractC19577F != null) {
                            jMo392b = abstractC19577F.mo392b();
                        } else {
                            jMo392b = -1;
                        }
                        if (jMo392b > 0) {
                            StringBuilder sb4 = new StringBuilder("HTTP ");
                            sb4.append(i10);
                            sb4.append(" had non-zero Content-Length: ");
                            if (abstractC19577F != null) {
                                lValueOf = Long.valueOf(abstractC19577F.mo392b());
                            } else {
                                lValueOf = null;
                            }
                            sb4.append(lValueOf);
                            throw new ProtocolException(sb4.toString());
                        }
                    }
                    return c19575dM25978a2;
                }
            } catch (IOException e21) {
                abstractC19595p.requestFailed(c20913e, e21);
                c20911c.m27470d(e21);
                throw e21;
            }
        } catch (IOException e22) {
            e = e22;
        }
    }
}
