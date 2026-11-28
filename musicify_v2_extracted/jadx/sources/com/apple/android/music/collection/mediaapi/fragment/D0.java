package com.apple.android.music.collection.mediaapi.fragment;

import androidx.fragment.app.ComponentCallbacksC2867o;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import wk.AbstractC6720j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38715b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D0(Object obj, int i10) {
        super(0);
        this.f38714a = i10;
        this.f38715b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() throws IOException {
        int iS;
        Pair pair;
        Pair pair2;
        Object obj = this.f38715b;
        switch (this.f38714a) {
            case 0:
                return (ComponentCallbacksC2867o) obj;
            default:
                xk.f fVar = (xk.f) obj;
                ClassLoader classLoader = fVar.f84152b;
                Enumeration<URL> resources = classLoader.getResources("");
                kotlin.jvm.internal.l.f(resources, "getResources(...)");
                ArrayList list = Collections.list(resources);
                kotlin.jvm.internal.l.f(list, "list(...)");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    wk.l fileSystem = fVar.f84153c;
                    if (!zHasNext) {
                        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                        kotlin.jvm.internal.l.f(resources2, "getResources(...)");
                        ArrayList<URL> list2 = Collections.list(resources2);
                        kotlin.jvm.internal.l.f(list2, "list(...)");
                        ArrayList arrayList2 = new ArrayList();
                        for (URL url : list2) {
                            kotlin.jvm.internal.l.d(url);
                            String string = url.toString();
                            kotlin.jvm.internal.l.f(string, "toString(...)");
                            if (Gj.w.E(string, "jar:file:", false) && (iS = Gj.A.S(string, "!", 0, 6)) != -1) {
                                String str = wk.z.f82455b;
                                String strSubstring = string.substring(4, iS);
                                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                                wk.z zVarB = wk.z.a.b(new File(URI.create(strSubstring)));
                                kotlin.jvm.internal.l.g(fileSystem, "fileSystem");
                                xk.g predicate = xk.g.f84155a;
                                kotlin.jvm.internal.l.g(predicate, "predicate");
                                AbstractC6720j abstractC6720jG = fileSystem.g(zVarB);
                                try {
                                    long jH = abstractC6720jG.h() - ((long) 22);
                                    long j10 = 0;
                                    if (jH < 0) {
                                        throw new IOException("not a zip: size=" + abstractC6720jG.h());
                                    }
                                    long jMax = Math.max(jH - 65536, 0L);
                                    while (true) {
                                        wk.C cB = wk.v.b(abstractC6720jG.i(jH));
                                        try {
                                            if (cB.j() == 101010256) {
                                                int iM = cB.m() & 65535;
                                                int iM2 = cB.m() & 65535;
                                                long j11 = j10;
                                                long jM = cB.m() & 65535;
                                                if (jM != (cB.m() & 65535) || iM != 0 || iM2 != 0) {
                                                    throw new IOException("unsupported zip: spanned");
                                                }
                                                long j12 = jH;
                                                cB.r(4L);
                                                long j13 = ((long) cB.j()) & 4294967295L;
                                                int iM3 = cB.m() & 65535;
                                                xk.d dVar = new xk.d(iM3, jM, j13);
                                                cB.n(iM3);
                                                cB.close();
                                                long j14 = j12 - ((long) 20);
                                                if (j14 > j11) {
                                                    wk.C cB2 = wk.v.b(abstractC6720jG.i(j14));
                                                    try {
                                                        if (cB2.j() == 117853008) {
                                                            int iJ = cB2.j();
                                                            long jK = cB2.k();
                                                            if (cB2.j() != 1 || iJ != 0) {
                                                                throw new IOException("unsupported zip: spanned");
                                                            }
                                                            wk.C cB3 = wk.v.b(abstractC6720jG.i(jK));
                                                            try {
                                                                int iJ2 = cB3.j();
                                                                if (iJ2 != 101075792) {
                                                                    throw new IOException("bad zip: expected " + xk.l.b(101075792) + " but was " + xk.l.b(iJ2));
                                                                }
                                                                cB3.r(12L);
                                                                int iJ3 = cB3.j();
                                                                int iJ4 = cB3.j();
                                                                long jK2 = cB3.k();
                                                                if (jK2 != cB3.k() || iJ3 != 0 || iJ4 != 0) {
                                                                    throw new IOException("unsupported zip: spanned");
                                                                }
                                                                cB3.r(8L);
                                                                xk.d dVar2 = new xk.d(iM3, jK2, cB3.k());
                                                                Unit unit = Unit.f62964a;
                                                                cB3.close();
                                                                dVar = dVar2;
                                                            } catch (Throwable th2) {
                                                                try {
                                                                    throw th2;
                                                                } catch (Throwable th3) {
                                                                    Bd.c.g(cB3, th2);
                                                                    throw th3;
                                                                }
                                                            }
                                                        }
                                                        Unit unit2 = Unit.f62964a;
                                                        cB2.close();
                                                    } catch (Throwable th4) {
                                                        try {
                                                            throw th4;
                                                        } catch (Throwable th5) {
                                                            Bd.c.g(cB2, th4);
                                                            throw th5;
                                                        }
                                                    }
                                                }
                                                xk.d dVar3 = dVar;
                                                long j15 = dVar3.f84147b;
                                                ArrayList arrayList3 = new ArrayList();
                                                wk.C cB4 = wk.v.b(abstractC6720jG.i(j15));
                                                try {
                                                    long j16 = dVar3.f84146a;
                                                    while (j11 < j16) {
                                                        xk.h hVarC = xk.l.c(cB4);
                                                        if (hVarC.f84162g >= j15) {
                                                            throw new IOException("bad zip: local file header offset >= central directory offset");
                                                        }
                                                        if (((Boolean) predicate.invoke(hVarC)).booleanValue()) {
                                                            arrayList3.add(hVarC);
                                                        }
                                                        j11++;
                                                    }
                                                    Unit unit3 = Unit.f62964a;
                                                    cB4.close();
                                                    wk.K k10 = new wk.K(zVarB, fileSystem, xk.l.a(arrayList3));
                                                    abstractC6720jG.close();
                                                    pair = new Pair(k10, xk.f.f84151e);
                                                } catch (Throwable th6) {
                                                    try {
                                                        throw th6;
                                                    } catch (Throwable th7) {
                                                        Bd.c.g(cB4, th6);
                                                        throw th7;
                                                    }
                                                }
                                                try {
                                                    throw th;
                                                } catch (Throwable th8) {
                                                    Bd.c.g(abstractC6720jG, th);
                                                    throw th8;
                                                }
                                            }
                                            long j17 = jH;
                                            long j18 = j10;
                                            cB.close();
                                            jH = j17 - 1;
                                            if (jH < jMax) {
                                                throw new IOException("not a zip: end of central directory signature not found");
                                            }
                                            j10 = j18;
                                        } catch (Throwable th9) {
                                            cB.close();
                                            throw th9;
                                        }
                                    }
                                } catch (Throwable th10) {
                                    throw th10;
                                }
                            } else {
                                pair = null;
                            }
                            if (pair != null) {
                                arrayList2.add(pair);
                            }
                        }
                        return p042bi.v.u0(arrayList2, arrayList);
                    }
                    URL url2 = (URL) it.next();
                    kotlin.jvm.internal.l.d(url2);
                    if (kotlin.jvm.internal.l.c(url2.getProtocol(), "file")) {
                        String str2 = wk.z.f82455b;
                        pair2 = new Pair(fileSystem, wk.z.a.b(new File(url2.toURI())));
                    } else {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        arrayList.add(pair2);
                    }
                }
                break;
        }
    }
}
