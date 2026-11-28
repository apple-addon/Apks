package ok;

import G4.L;
import java.io.IOException;
import java.net.ProtocolException;
import jk.A;
import jk.C;
import jk.D;
import jk.F;
import jk.p;
import jk.v;
import kotlin.jvm.internal.l;
import wk.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements v {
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
    @Override // jk.v
    public final D a(f fVar) throws Throwable {
        Object objC;
        d dVar;
        IOException iOException;
        ?? C10;
        D dA;
        int i10;
        D dA2;
        F f10;
        long jB;
        Long lValueOf;
        IOException iOException2;
        Object obj;
        boolean z10;
        boolean z11;
        nk.c cVar = fVar.f67437d;
        l.d(cVar);
        p pVar = cVar.f66158b;
        nk.e eVar = cVar.f66157a;
        d dVar2 = cVar.f66160d;
        nk.g gVar = cVar.f66162f;
        A a10 = fVar.f67438e;
        C c10 = a10.f61281d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z12 = true;
        try {
            try {
                pVar.requestHeadersStart(eVar);
                dVar2.d(a10);
                pVar.requestHeadersEnd(eVar, a10);
                try {
                    if (!L.d(a10.f61279b) || c10 == null) {
                        dVar = dVar2;
                        iOException2 = null;
                        eVar.g(cVar, true, false, null);
                        objC = null;
                    } else {
                        try {
                            try {
                                if ("100-continue".equalsIgnoreCase(a10.f61280c.d("Expect"))) {
                                    try {
                                        dVar2.g();
                                        objC = cVar.c(true);
                                        try {
                                            pVar.responseHeadersStart(eVar);
                                            obj = objC;
                                            z10 = false;
                                        } catch (IOException e10) {
                                            e = e10;
                                            dVar = dVar2;
                                            if (e instanceof qk.a) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    } catch (IOException e11) {
                                        pVar.requestFailed(eVar, e11);
                                        cVar.d(e11);
                                        throw e11;
                                    }
                                } else {
                                    z10 = true;
                                    obj = null;
                                }
                                try {
                                    if (obj == null) {
                                        try {
                                            C c11 = a10.f61281d;
                                            l.d(c11);
                                            long jA = c11.a();
                                            pVar.requestBodyStart(eVar);
                                            z11 = z10;
                                            try {
                                                dVar = dVar2;
                                                B bA = wk.v.a(new nk.c.a(cVar, dVar2.e(a10, jA), jA));
                                                c10.c(bA);
                                                bA.close();
                                            } catch (IOException e12) {
                                                e = e12;
                                                dVar = dVar2;
                                                objC = obj;
                                                z12 = z11;
                                                if (e instanceof qk.a) {
                                                    throw e;
                                                }
                                                throw e;
                                            }
                                        } catch (IOException e13) {
                                            e = e13;
                                            dVar = dVar2;
                                            z11 = z10;
                                        }
                                    } else {
                                        dVar = dVar2;
                                        z11 = z10;
                                        eVar.g(cVar, true, false, null);
                                        if (gVar.f66209g == null) {
                                            z12 = false;
                                        }
                                        if (!z12) {
                                            dVar.b().k();
                                        }
                                    }
                                    objC = obj;
                                    z12 = z11;
                                    iOException2 = null;
                                } catch (IOException e14) {
                                    e = e14;
                                }
                            } catch (IOException e15) {
                                e = e15;
                                dVar = dVar2;
                                objC = null;
                                if (e instanceof qk.a) {
                                    throw e;
                                }
                                throw e;
                            }
                        } catch (IOException e16) {
                            e = e16;
                        }
                    }
                    try {
                        dVar.a();
                        C10 = objC;
                        iOException = iOException2;
                        if (C10 == 0) {
                            try {
                                C10 = cVar.c(false);
                                l.d(C10);
                                if (z12) {
                                    pVar.responseHeadersStart(eVar);
                                    z12 = false;
                                }
                            } catch (IOException e17) {
                                if (iOException == null) {
                                    throw e17;
                                }
                                L0.a.g(iOException, e17);
                                throw iOException;
                            }
                        }
                        C10.f61305a = a10;
                        C10.f61309e = gVar.f66207e;
                        C10.f61315k = jCurrentTimeMillis;
                        C10.l = System.currentTimeMillis();
                        dA = C10.a();
                        i10 = dA.f61296d;
                        if (i10 != 100 || (102 <= i10 && i10 < 200)) {
                            D.a aVarC = cVar.c(false);
                            l.d(aVarC);
                            if (z12) {
                                pVar.responseHeadersStart(eVar);
                            }
                            aVarC.f61305a = a10;
                            aVarC.f61309e = gVar.f66207e;
                            aVarC.f61315k = jCurrentTimeMillis;
                            aVarC.l = System.currentTimeMillis();
                            dA = aVarC.a();
                            i10 = dA.f61296d;
                        }
                        pVar.responseHeadersEnd(eVar, dA);
                        D.a aVarH = dA.h();
                        aVarH.f61311g = cVar.b(dA);
                        dA2 = aVarH.a();
                        if ("close".equalsIgnoreCase(dA2.f61293a.f61280c.d("Connection")) || "close".equalsIgnoreCase(D.b("Connection", dA2))) {
                            dVar.b().k();
                        }
                        if (i10 != 204 || i10 == 205) {
                            f10 = dA2.f61299g;
                            if (f10 != null) {
                                jB = f10.b();
                            } else {
                                jB = -1;
                            }
                            if (jB > 0) {
                                StringBuilder sb2 = new StringBuilder("HTTP ");
                                sb2.append(i10);
                                sb2.append(" had non-zero Content-Length: ");
                                if (f10 != null) {
                                    lValueOf = Long.valueOf(f10.b());
                                } else {
                                    lValueOf = null;
                                }
                                sb2.append(lValueOf);
                                throw new ProtocolException(sb2.toString());
                            }
                        }
                        return dA2;
                    } catch (IOException e18) {
                        try {
                            pVar.requestFailed(eVar, e18);
                            cVar.d(e18);
                            throw e18;
                        } catch (IOException e19) {
                            e = e19;
                            if (e instanceof qk.a) {
                                throw e;
                            }
                            throw e;
                        }
                    }
                } catch (IOException e20) {
                    e = e20;
                    dVar = dVar2;
                    dVar2 = null;
                    objC = dVar2;
                    if ((e instanceof qk.a) || !cVar.f66161e) {
                        throw e;
                    }
                    Object obj2 = objC;
                    iOException = e;
                    C10 = obj2;
                    if (C10 == 0) {
                        C10 = cVar.c(false);
                        l.d(C10);
                        if (z12) {
                            pVar.responseHeadersStart(eVar);
                            z12 = false;
                        }
                    }
                    C10.f61305a = a10;
                    C10.f61309e = gVar.f66207e;
                    C10.f61315k = jCurrentTimeMillis;
                    C10.l = System.currentTimeMillis();
                    dA = C10.a();
                    i10 = dA.f61296d;
                    if (i10 != 100) {
                        D.a aVarC2 = cVar.c(false);
                        l.d(aVarC2);
                        if (z12) {
                            pVar.responseHeadersStart(eVar);
                        }
                        aVarC2.f61305a = a10;
                        aVarC2.f61309e = gVar.f66207e;
                        aVarC2.f61315k = jCurrentTimeMillis;
                        aVarC2.l = System.currentTimeMillis();
                        dA = aVarC2.a();
                        i10 = dA.f61296d;
                    } else {
                        D.a aVarC3 = cVar.c(false);
                        l.d(aVarC3);
                        if (z12) {
                            pVar.responseHeadersStart(eVar);
                        }
                        aVarC3.f61305a = a10;
                        aVarC3.f61309e = gVar.f66207e;
                        aVarC3.f61315k = jCurrentTimeMillis;
                        aVarC3.l = System.currentTimeMillis();
                        dA = aVarC3.a();
                        i10 = dA.f61296d;
                    }
                    pVar.responseHeadersEnd(eVar, dA);
                    D.a aVarH2 = dA.h();
                    aVarH2.f61311g = cVar.b(dA);
                    dA2 = aVarH2.a();
                    if ("close".equalsIgnoreCase(dA2.f61293a.f61280c.d("Connection"))) {
                        dVar.b().k();
                    } else {
                        dVar.b().k();
                    }
                    if (i10 != 204) {
                        f10 = dA2.f61299g;
                        if (f10 != null) {
                            jB = f10.b();
                        } else {
                            jB = -1;
                        }
                        if (jB > 0) {
                            StringBuilder sb3 = new StringBuilder("HTTP ");
                            sb3.append(i10);
                            sb3.append(" had non-zero Content-Length: ");
                            if (f10 != null) {
                                lValueOf = Long.valueOf(f10.b());
                            } else {
                                lValueOf = null;
                            }
                            sb3.append(lValueOf);
                            throw new ProtocolException(sb3.toString());
                        }
                    } else {
                        f10 = dA2.f61299g;
                        if (f10 != null) {
                            jB = f10.b();
                        } else {
                            jB = -1;
                        }
                        if (jB > 0) {
                            StringBuilder sb4 = new StringBuilder("HTTP ");
                            sb4.append(i10);
                            sb4.append(" had non-zero Content-Length: ");
                            if (f10 != null) {
                                lValueOf = Long.valueOf(f10.b());
                            } else {
                                lValueOf = null;
                            }
                            sb4.append(lValueOf);
                            throw new ProtocolException(sb4.toString());
                        }
                    }
                    return dA2;
                }
            } catch (IOException e21) {
                pVar.requestFailed(eVar, e21);
                cVar.d(e21);
                throw e21;
            }
        } catch (IOException e22) {
            e = e22;
        }
    }
}
