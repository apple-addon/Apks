package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17964S {

    /* JADX INFO: renamed from: a */
    public static final a f57293a = new a();

    /* JADX INFO: renamed from: b */
    public static final b f57294b = new b();

    /* JADX INFO: renamed from: com.google.protobuf.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17964S {

        /* JADX INFO: renamed from: c */
        public static final Class<?> f57295c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        /* JADX INFO: renamed from: d */
        public static List m23382d(int i10, long j10, Object obj) {
            List listMo23218k;
            List list = (List) C17963R0.f57286c.m23374k(j10, obj);
            if (list.isEmpty()) {
                if (list instanceof InterfaceC17961Q) {
                    listMo23218k = new C17959P(i10);
                } else {
                    listMo23218k = ((list instanceof InterfaceC18014t0) && (list instanceof C17949K.j)) ? ((C17949K.j) list).mo23218k(i10) : new ArrayList(i10);
                }
                C17963R0.m23355p(j10, obj, listMo23218k);
                return listMo23218k;
            }
            if (f57295c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList = new ArrayList(list.size() + i10);
                arrayList.addAll(list);
                C17963R0.m23355p(j10, obj, arrayList);
                return arrayList;
            }
            if (list instanceof C17962Q0) {
                C17959P c17959p = new C17959P(list.size() + i10);
                c17959p.addAll((C17962Q0) list);
                C17963R0.m23355p(j10, obj, c17959p);
                return c17959p;
            }
            if ((list instanceof InterfaceC18014t0) && (list instanceof C17949K.j)) {
                C17949K.j jVar = (C17949K.j) list;
                if (!jVar.mo23281j()) {
                    C17949K.j jVarMo23218k = jVar.mo23218k(list.size() + i10);
                    C17963R0.m23355p(j10, obj, jVarMo23218k);
                    return jVarMo23218k;
                }
            }
            return list;
        }

        @Override // com.google.protobuf.AbstractC17964S
        /* JADX INFO: renamed from: a */
        public final void mo23379a(long j10, Object obj) {
            Object objUnmodifiableList;
            List list = (List) C17963R0.f57286c.m23374k(j10, obj);
            if (list instanceof InterfaceC17961Q) {
                objUnmodifiableList = ((InterfaceC17961Q) list).mo23338o();
            } else {
                if (f57295c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC18014t0) && (list instanceof C17949K.j)) {
                    C17949K.j jVar = (C17949K.j) list;
                    if (jVar.mo23281j()) {
                        jVar.mo23280i();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            C17963R0.m23355p(j10, obj, objUnmodifiableList);
        }

        @Override // com.google.protobuf.AbstractC17964S
        /* JADX INFO: renamed from: b */
        public final void mo23380b(long j10, Object obj, Object obj2) {
            List list = (List) C17963R0.f57286c.m23374k(j10, obj2);
            List listM23382d = m23382d(list.size(), j10, obj);
            int size = listM23382d.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                listM23382d.addAll(list);
            }
            if (size > 0) {
                list = listM23382d;
            }
            C17963R0.m23355p(j10, obj, list);
        }

        @Override // com.google.protobuf.AbstractC17964S
        /* JADX INFO: renamed from: c */
        public final List mo23381c(long j10, Object obj) {
            return m23382d(10, j10, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.S$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17964S {
        @Override // com.google.protobuf.AbstractC17964S
        /* JADX INFO: renamed from: a */
        public final void mo23379a(long j10, Object obj) {
            ((C17949K.j) C17963R0.f57286c.m23374k(j10, obj)).mo23280i();
        }

        @Override // com.google.protobuf.AbstractC17964S
        /* JADX INFO: renamed from: b */
        public final void mo23380b(long j10, Object obj, Object obj2) {
            C17963R0.e eVar = C17963R0.f57286c;
            C17949K.j jVarMo23218k = (C17949K.j) eVar.m23374k(j10, obj);
            C17949K.j jVar = (C17949K.j) eVar.m23374k(j10, obj2);
            int size = jVarMo23218k.size();
            int size2 = jVar.size();
            if (size > 0 && size2 > 0) {
                if (!jVarMo23218k.mo23281j()) {
                    jVarMo23218k = jVarMo23218k.mo23218k(size2 + size);
                }
                jVarMo23218k.addAll(jVar);
            }
            if (size > 0) {
                jVar = jVarMo23218k;
            }
            C17963R0.m23355p(j10, obj, jVar);
        }

        @Override // com.google.protobuf.AbstractC17964S
        /* JADX INFO: renamed from: c */
        public final List mo23381c(long j10, Object obj) {
            C17949K.j jVar = (C17949K.j) C17963R0.f57286c.m23374k(j10, obj);
            if (jVar.mo23281j()) {
                return jVar;
            }
            int size = jVar.size();
            C17949K.j jVarMo23218k = jVar.mo23218k(size == 0 ? 10 : size * 2);
            C17963R0.m23355p(j10, obj, jVarMo23218k);
            return jVarMo23218k;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo23379a(long j10, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo23380b(long j10, Object obj, Object obj2);

    /* JADX INFO: renamed from: c */
    public abstract List mo23381c(long j10, Object obj);
}
