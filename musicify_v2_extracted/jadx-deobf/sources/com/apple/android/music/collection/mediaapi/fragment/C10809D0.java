package com.apple.android.music.collection.mediaapi.fragment;

import androidx.fragment.app.ComponentCallbacksC9028o;
import bi.C10083v;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p803oi.InterfaceC21222a;
import p939wk.AbstractC24746j;
import p939wk.AbstractC24748l;
import p939wk.C24728C;
import p939wk.C24736K;
import p939wk.C24758v;
import p939wk.C24762z;
import p961xk.C25210d;
import p961xk.C25212f;
import p961xk.C25213g;
import p961xk.C25214h;
import p961xk.C25218l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10809D0 extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39885a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39886b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10809D0(Object obj, int i10) {
        super(0);
        this.f39885a = i10;
        this.f39886b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws IOException {
        int iM2862S;
        Pair pair;
        Pair pair2;
        Object obj = this.f39886b;
        switch (this.f39885a) {
            case 0:
                return (ComponentCallbacksC9028o) obj;
            default:
                C25212f c25212f = (C25212f) obj;
                ClassLoader classLoader = c25212f.f86014b;
                Enumeration<URL> resources = classLoader.getResources("");
                C19981l.m26524f(resources, "getResources(...)");
                ArrayList list = Collections.list(resources);
                C19981l.m26524f(list, "list(...)");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    AbstractC24748l fileSystem = c25212f.f86015c;
                    if (!zHasNext) {
                        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                        C19981l.m26524f(resources2, "getResources(...)");
                        ArrayList<URL> list2 = Collections.list(resources2);
                        C19981l.m26524f(list2, "list(...)");
                        ArrayList arrayList2 = new ArrayList();
                        for (URL url : list2) {
                            C19981l.m26522d(url);
                            String string = url.toString();
                            C19981l.m26524f(string, "toString(...)");
                            if (C1732w.m2973E(string, "jar:file:", false) && (iM2862S = C1708A.m2862S(string, "!", 0, 6)) != -1) {
                                String str = C24762z.f84300b;
                                String strSubstring = string.substring(4, iM2862S);
                                C19981l.m26524f(strSubstring, "substring(...)");
                                C24762z c24762zM30849b = C24762z.a.m30849b(new File(URI.create(strSubstring)));
                                C19981l.m26525g(fileSystem, "fileSystem");
                                C25213g predicate = C25213g.f86017a;
                                C19981l.m26525g(predicate, "predicate");
                                AbstractC24746j abstractC24746jMo10955g = fileSystem.mo10955g(c24762zM30849b);
                                try {
                                    long jM30825h = abstractC24746jMo10955g.m30825h() - ((long) 22);
                                    long j10 = 0;
                                    if (jM30825h < 0) {
                                        throw new IOException("not a zip: size=" + abstractC24746jMo10955g.m30825h());
                                    }
                                    long jMax = Math.max(jM30825h - 65536, 0L);
                                    while (true) {
                                        C24728C c24728cM30835b = C24758v.m30835b(abstractC24746jMo10955g.m30826i(jM30825h));
                                        try {
                                            if (c24728cM30835b.m30738j() == 101010256) {
                                                int iM30741m = c24728cM30835b.m30741m() & 65535;
                                                int iM30741m2 = c24728cM30835b.m30741m() & 65535;
                                                long j11 = j10;
                                                long jM30741m = c24728cM30835b.m30741m() & 65535;
                                                if (jM30741m != (c24728cM30835b.m30741m() & 65535) || iM30741m != 0 || iM30741m2 != 0) {
                                                    throw new IOException("unsupported zip: spanned");
                                                }
                                                long j12 = jM30825h;
                                                c24728cM30835b.m30745r(4L);
                                                long jM30738j = ((long) c24728cM30835b.m30738j()) & 4294967295L;
                                                int iM30741m3 = c24728cM30835b.m30741m() & 65535;
                                                C25210d c25210d = new C25210d(iM30741m3, jM30741m, jM30738j);
                                                c24728cM30835b.m30742n(iM30741m3);
                                                c24728cM30835b.close();
                                                long j13 = j12 - ((long) 20);
                                                if (j13 > j11) {
                                                    C24728C c24728cM30835b2 = C24758v.m30835b(abstractC24746jMo10955g.m30826i(j13));
                                                    try {
                                                        if (c24728cM30835b2.m30738j() == 117853008) {
                                                            int iM30738j = c24728cM30835b2.m30738j();
                                                            long jM30739k = c24728cM30835b2.m30739k();
                                                            if (c24728cM30835b2.m30738j() != 1 || iM30738j != 0) {
                                                                throw new IOException("unsupported zip: spanned");
                                                            }
                                                            C24728C c24728cM30835b3 = C24758v.m30835b(abstractC24746jMo10955g.m30826i(jM30739k));
                                                            try {
                                                                int iM30738j2 = c24728cM30835b3.m30738j();
                                                                if (iM30738j2 != 101075792) {
                                                                    throw new IOException("bad zip: expected " + C25218l.m31323b(101075792) + " but was " + C25218l.m31323b(iM30738j2));
                                                                }
                                                                c24728cM30835b3.m30745r(12L);
                                                                int iM30738j3 = c24728cM30835b3.m30738j();
                                                                int iM30738j4 = c24728cM30835b3.m30738j();
                                                                long jM30739k2 = c24728cM30835b3.m30739k();
                                                                if (jM30739k2 != c24728cM30835b3.m30739k() || iM30738j3 != 0 || iM30738j4 != 0) {
                                                                    throw new IOException("unsupported zip: spanned");
                                                                }
                                                                c24728cM30835b3.m30745r(8L);
                                                                C25210d c25210d2 = new C25210d(iM30741m3, jM30739k2, c24728cM30835b3.m30739k());
                                                                Unit unit = Unit.f64582a;
                                                                c24728cM30835b3.close();
                                                                c25210d = c25210d2;
                                                            } catch (Throwable th2) {
                                                                try {
                                                                    throw th2;
                                                                } catch (Throwable th3) {
                                                                    C0354c.m563g(c24728cM30835b3, th2);
                                                                    throw th3;
                                                                }
                                                            }
                                                        }
                                                        Unit unit2 = Unit.f64582a;
                                                        c24728cM30835b2.close();
                                                    } catch (Throwable th4) {
                                                        try {
                                                            throw th4;
                                                        } catch (Throwable th5) {
                                                            C0354c.m563g(c24728cM30835b2, th4);
                                                            throw th5;
                                                        }
                                                    }
                                                }
                                                C25210d c25210d3 = c25210d;
                                                long j14 = c25210d3.f86009b;
                                                ArrayList arrayList3 = new ArrayList();
                                                C24728C c24728cM30835b4 = C24758v.m30835b(abstractC24746jMo10955g.m30826i(j14));
                                                try {
                                                    long j15 = c25210d3.f86008a;
                                                    while (j11 < j15) {
                                                        C25214h c25214hM31324c = C25218l.m31324c(c24728cM30835b4);
                                                        if (c25214hM31324c.f86024g >= j14) {
                                                            throw new IOException("bad zip: local file header offset >= central directory offset");
                                                        }
                                                        if (((Boolean) predicate.invoke(c25214hM31324c)).booleanValue()) {
                                                            arrayList3.add(c25214hM31324c);
                                                        }
                                                        j11++;
                                                    }
                                                    Unit unit3 = Unit.f64582a;
                                                    c24728cM30835b4.close();
                                                    C24736K c24736k = new C24736K(c24762zM30849b, fileSystem, C25218l.m31322a(arrayList3));
                                                    abstractC24746jMo10955g.close();
                                                    pair = new Pair(c24736k, C25212f.f86013e);
                                                } catch (Throwable th6) {
                                                    try {
                                                        throw th6;
                                                    } catch (Throwable th7) {
                                                        C0354c.m563g(c24728cM30835b4, th6);
                                                        throw th7;
                                                    }
                                                }
                                                try {
                                                    throw th;
                                                } catch (Throwable th8) {
                                                    C0354c.m563g(abstractC24746jMo10955g, th);
                                                    throw th8;
                                                }
                                            }
                                            long j16 = jM30825h;
                                            long j17 = j10;
                                            c24728cM30835b.close();
                                            jM30825h = j16 - 1;
                                            if (jM30825h < jMax) {
                                                throw new IOException("not a zip: end of central directory signature not found");
                                            }
                                            j10 = j17;
                                        } catch (Throwable th9) {
                                            c24728cM30835b.close();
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
                        return C10083v.m14465u0(arrayList2, arrayList);
                    }
                    URL url2 = (URL) it.next();
                    C19981l.m26522d(url2);
                    if (C19981l.m26521c(url2.getProtocol(), "file")) {
                        String str2 = C24762z.f84300b;
                        pair2 = new Pair(fileSystem, C24762z.a.m30849b(new File(url2.toURI())));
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
