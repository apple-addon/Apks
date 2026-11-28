package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17712F {

    /* JADX INFO: renamed from: a */
    public static final a f56854a = new a();

    /* JADX INFO: renamed from: b */
    public static final b f56855b = new b();

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17712F {

        /* JADX INFO: renamed from: c */
        public static final Class<?> f56856c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        /* JADX INFO: renamed from: d */
        public static List m22609d(int i10, long j10, Object obj) {
            List listMo22604k;
            List list = (List) C17763p0.f56985d.m22966i(j10, obj);
            if (list.isEmpty()) {
                if (list instanceof InterfaceC17711E) {
                    listMo22604k = new C17710D(i10);
                } else {
                    listMo22604k = ((list instanceof InterfaceC17731Z) && (list instanceof C17776y.d)) ? ((C17776y.d) list).mo22604k(i10) : new ArrayList(i10);
                }
                C17763p0.m22952o(j10, obj, listMo22604k);
                return listMo22604k;
            }
            if (f56856c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList = new ArrayList(list.size() + i10);
                arrayList.addAll(list);
                C17763p0.m22952o(j10, obj, arrayList);
                return arrayList;
            }
            if (list instanceof C17761o0) {
                C17710D c17710d = new C17710D(list.size() + i10);
                c17710d.addAll((C17761o0) list);
                C17763p0.m22952o(j10, obj, c17710d);
                return c17710d;
            }
            if ((list instanceof InterfaceC17731Z) && (list instanceof C17776y.d)) {
                C17776y.d dVar = (C17776y.d) list;
                if (!dVar.mo22690j()) {
                    C17776y.d dVarMo22604k = dVar.mo22604k(list.size() + i10);
                    C17763p0.m22952o(j10, obj, dVarMo22604k);
                    return dVarMo22604k;
                }
            }
            return list;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17712F
        /* JADX INFO: renamed from: a */
        public final void mo22606a(long j10, Object obj) {
            Object objUnmodifiableList;
            List list = (List) C17763p0.f56985d.m22966i(j10, obj);
            if (list instanceof InterfaceC17711E) {
                objUnmodifiableList = ((InterfaceC17711E) list).mo22605o();
            } else {
                if (f56856c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC17731Z) && (list instanceof C17776y.d)) {
                    C17776y.d dVar = (C17776y.d) list;
                    if (dVar.mo22690j()) {
                        dVar.mo22689i();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            C17763p0.m22952o(j10, obj, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17712F
        /* JADX INFO: renamed from: b */
        public final void mo22607b(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2, long j10) {
            List list = (List) C17763p0.f56985d.m22966i(j10, abstractC17774w2);
            List listM22609d = m22609d(list.size(), j10, abstractC17774w);
            int size = listM22609d.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                listM22609d.addAll(list);
            }
            if (size > 0) {
                list = listM22609d;
            }
            C17763p0.m22952o(j10, abstractC17774w, list);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17712F
        /* JADX INFO: renamed from: c */
        public final List mo22608c(long j10, Object obj) {
            return m22609d(10, j10, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17712F {
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17712F
        /* JADX INFO: renamed from: a */
        public final void mo22606a(long j10, Object obj) {
            ((C17776y.d) C17763p0.f56985d.m22966i(j10, obj)).mo22689i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17712F
        /* JADX INFO: renamed from: b */
        public final void mo22607b(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2, long j10) {
            C17763p0.e eVar = C17763p0.f56985d;
            C17776y.d dVarMo22604k = (C17776y.d) eVar.m22966i(j10, abstractC17774w);
            C17776y.d dVar = (C17776y.d) eVar.m22966i(j10, abstractC17774w2);
            int size = dVarMo22604k.size();
            int size2 = dVar.size();
            if (size > 0 && size2 > 0) {
                if (!dVarMo22604k.mo22690j()) {
                    dVarMo22604k = dVarMo22604k.mo22604k(size2 + size);
                }
                dVarMo22604k.addAll(dVar);
            }
            if (size > 0) {
                dVar = dVarMo22604k;
            }
            C17763p0.m22952o(j10, abstractC17774w, dVar);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17712F
        /* JADX INFO: renamed from: c */
        public final List mo22608c(long j10, Object obj) {
            C17776y.d dVar = (C17776y.d) C17763p0.f56985d.m22966i(j10, obj);
            if (dVar.mo22690j()) {
                return dVar;
            }
            int size = dVar.size();
            C17776y.d dVarMo22604k = dVar.mo22604k(size == 0 ? 10 : size * 2);
            C17763p0.m22952o(j10, obj, dVarMo22604k);
            return dVarMo22604k;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo22606a(long j10, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo22607b(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2, long j10);

    /* JADX INFO: renamed from: c */
    public abstract List mo22608c(long j10, Object obj);
}
