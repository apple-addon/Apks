package p388sj;

import Ei.AbstractC1083p;
import Ei.g0;
import Fi.g;
import Fi.h;
import Yi.a;
import Yi.p;
import Yi.q;
import Yi.w;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p021aj.b;
import p087dj.f;
import p308oi.l;
import p348qj.C6251n;
import p348qj.E;
import p348qj.F;
import p348qj.J;
import p348qj.N;
import p408tj.c;
import p426uj.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f75774b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f75773a = i10;
        this.f75774b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p pVarA;
        p pVarA2;
        switch (this.f75773a) {
            case 0:
                f it = (f) obj;
                kotlin.jvm.internal.l.g(it, "it");
                q.b bVar = (q.b) this.f75774b;
                byte[] bArr = (byte[]) bVar.f75763c.get(it);
                if (bArr != null) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    q qVar = bVar.f75769i;
                    q proto = (q) q.f27334M.c(byteArrayInputStream, qVar.f75756b.f74461a.f74455p);
                    if (proto != null) {
                        E e10 = qVar.f75756b.f74469i;
                        e10.getClass();
                        kotlin.jvm.internal.l.g(proto, "proto");
                        List<a> list = proto.l;
                        kotlin.jvm.internal.l.f(list, "getAnnotationList(...)");
                        List<a> list2 = list;
                        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            boolean zHasNext = it2.hasNext();
                            C6251n c6251n = e10.f74386a;
                            if (!zHasNext) {
                                g hVar = arrayList.isEmpty() ? g.a.f4448a : new h(arrayList);
                                AbstractC1083p abstractC1083pA = J.a((w) b.f29153d.c(proto.f27338d));
                                c cVar = c6251n.f74461a.f74441a;
                                f fVarB = F.b(c6251n.f74462b, proto.f27339e);
                                p021aj.g gVar = c6251n.f74464d;
                                w wVar = new w(cVar, c6251n.f74463c, hVar, fVarB, abstractC1083pA, proto, c6251n.f74462b, gVar, c6251n.f74465e, c6251n.f74467g);
                                List<Yi.r> list3 = proto.f27340f;
                                kotlin.jvm.internal.l.f(list3, "getTypeParameterList(...)");
                                N n10 = c6251n.a(wVar, list3, c6251n.f74462b, c6251n.f74464d, c6251n.f74465e, c6251n.f74466f).f74468h;
                                List<g0> listB = n10.b();
                                int i10 = proto.f27337c;
                                if ((i10 & 4) == 4) {
                                    pVarA = proto.f27341g;
                                    kotlin.jvm.internal.l.f(pVarA, "getUnderlyingType(...)");
                                } else {
                                    if ((i10 & 8) != 8) {
                                        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
                                    }
                                    pVarA = gVar.a(proto.f27342h);
                                }
                                H hD = n10.d(pVarA, false);
                                int i11 = proto.f27337c;
                                if ((i11 & 16) == 16) {
                                    pVarA2 = proto.f27343j;
                                    kotlin.jvm.internal.l.f(pVarA2, "getExpandedType(...)");
                                } else {
                                    if ((i11 & 32) != 32) {
                                        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
                                    }
                                    pVarA2 = gVar.a(proto.f27344k);
                                }
                                wVar.N0(listB, hD, n10.d(pVarA2, false));
                                return wVar;
                            }
                            a aVar = (a) it2.next();
                            kotlin.jvm.internal.l.d(aVar);
                            arrayList.add(e10.f74387b.a(aVar, c6251n.f74462b));
                        }
                    }
                }
                return null;
            default:
                ((List) this.f75774b).get(((Number) obj).intValue());
                return null;
        }
    }
}
