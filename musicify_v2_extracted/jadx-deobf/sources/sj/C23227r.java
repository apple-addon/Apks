package sj;

import bi.C10077p;
import dj.C18167f;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.AbstractC1160p;
import p106Ei.InterfaceC1143g0;
import p127Fi.C1442h;
import p127Fi.InterfaceC1441g;
import p515Yi.C7996a;
import p515Yi.C8011p;
import p515Yi.C8012q;
import p515Yi.C8013r;
import p515Yi.EnumC8018w;
import p552aj.C8551b;
import p552aj.C8556g;
import p803oi.InterfaceC21233l;
import p838qj.C22834E;
import p838qj.C22835F;
import p838qj.C22839J;
import p838qj.C22843N;
import p838qj.C22858n;
import p903uj.AbstractC23547H;
import tj.C23360c;

/* JADX INFO: renamed from: sj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23227r implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77508a;

    /* JADX INFO: renamed from: b */
    public final Object f77509b;

    public /* synthetic */ C23227r(Object obj, int i10) {
        this.f77508a = i10;
        this.f77509b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C8011p c8011pM11052a;
        C8011p c8011pM11052a2;
        switch (this.f77508a) {
            case 0:
                C18167f it = (C18167f) obj;
                C19981l.m26525g(it, "it");
                AbstractC23226q.b bVar = (AbstractC23226q.b) this.f77509b;
                byte[] bArr = (byte[]) bVar.f77498c.get(it);
                if (bArr != null) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    AbstractC23226q abstractC23226q = bVar.f77504i;
                    C8012q proto = (C8012q) C8012q.f27715M.m24337c(byteArrayInputStream, abstractC23226q.f77491b.f76176a.f76170p);
                    if (proto != null) {
                        C22834E c22834e = abstractC23226q.f77491b.f76184i;
                        c22834e.getClass();
                        C19981l.m26525g(proto, "proto");
                        List<C7996a> list = proto.f27726l;
                        C19981l.m26524f(list, "getAnnotationList(...)");
                        List<C7996a> list2 = list;
                        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            boolean zHasNext = it2.hasNext();
                            C22858n c22858n = c22834e.f76100a;
                            if (!zHasNext) {
                                InterfaceC1441g c1442h = arrayList.isEmpty() ? InterfaceC1441g.a.f4468a : new C1442h(arrayList);
                                AbstractC1160p abstractC1160pM29147a = C22839J.m29147a((EnumC8018w) C8551b.f29567d.m11038c(proto.f27719d));
                                C23360c c23360c = c22858n.f76176a.f76155a;
                                C18167f c18167fM29144b = C22835F.m29144b(c22858n.f76177b, proto.f27720e);
                                C8556g c8556g = c22858n.f76179d;
                                C23232w c23232w = new C23232w(c23360c, c22858n.f76178c, c1442h, c18167fM29144b, abstractC1160pM29147a, proto, c22858n.f76177b, c8556g, c22858n.f76180e, c22858n.f76182g);
                                List<C8013r> list3 = proto.f27721f;
                                C19981l.m26524f(list3, "getTypeParameterList(...)");
                                C22843N c22843n = c22858n.m29165a(c23232w, list3, c22858n.f76177b, c22858n.f76179d, c22858n.f76180e, c22858n.f76181f).f76183h;
                                List<InterfaceC1143g0> listM29153b = c22843n.m29153b();
                                int i10 = proto.f27718c;
                                if ((i10 & 4) == 4) {
                                    c8011pM11052a = proto.f27722g;
                                    C19981l.m26524f(c8011pM11052a, "getUnderlyingType(...)");
                                } else {
                                    if ((i10 & 8) != 8) {
                                        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
                                    }
                                    c8011pM11052a = c8556g.m11052a(proto.f27723h);
                                }
                                AbstractC23547H abstractC23547HM29155d = c22843n.m29155d(c8011pM11052a, false);
                                int i11 = proto.f27718c;
                                if ((i11 & 16) == 16) {
                                    c8011pM11052a2 = proto.f27724j;
                                    C19981l.m26524f(c8011pM11052a2, "getExpandedType(...)");
                                } else {
                                    if ((i11 & 32) != 32) {
                                        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
                                    }
                                    c8011pM11052a2 = c8556g.m11052a(proto.f27725k);
                                }
                                c23232w.m29533N0(listM29153b, abstractC23547HM29155d, c22843n.m29155d(c8011pM11052a2, false));
                                return c23232w;
                            }
                            C7996a c7996a = (C7996a) it2.next();
                            C19981l.m26522d(c7996a);
                            arrayList.add(c22834e.f76101b.m29158a(c7996a, c22858n.f76177b));
                        }
                    }
                }
                return null;
            default:
                ((List) this.f77509b).get(((Number) obj).intValue());
                return null;
        }
    }
}
