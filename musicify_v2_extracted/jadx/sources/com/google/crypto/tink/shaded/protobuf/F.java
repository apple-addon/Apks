package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f55381a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f55382b = new b();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Class<?> f55383c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public static List d(int i10, long j10, Object obj) {
            List listK;
            List list = (List) p0.f55511d.i(j10, obj);
            if (list.isEmpty()) {
                if (list instanceof E) {
                    listK = new D(i10);
                } else {
                    listK = ((list instanceof Z) && (list instanceof C4873y.d)) ? ((C4873y.d) list).k(i10) : new ArrayList(i10);
                }
                p0.o(j10, obj, listK);
                return listK;
            }
            if (f55383c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList = new ArrayList(list.size() + i10);
                arrayList.addAll(list);
                p0.o(j10, obj, arrayList);
                return arrayList;
            }
            if (list instanceof o0) {
                D d10 = new D(list.size() + i10);
                d10.addAll((o0) list);
                p0.o(j10, obj, d10);
                return d10;
            }
            if ((list instanceof Z) && (list instanceof C4873y.d)) {
                C4873y.d dVar = (C4873y.d) list;
                if (!dVar.j()) {
                    C4873y.d dVarK = dVar.k(list.size() + i10);
                    p0.o(j10, obj, dVarK);
                    return dVarK;
                }
            }
            return list;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final void a(long j10, Object obj) {
            Object objUnmodifiableList;
            List list = (List) p0.f55511d.i(j10, obj);
            if (list instanceof E) {
                objUnmodifiableList = ((E) list).o();
            } else {
                if (f55383c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof Z) && (list instanceof C4873y.d)) {
                    C4873y.d dVar = (C4873y.d) list;
                    if (dVar.j()) {
                        dVar.i();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            p0.o(j10, obj, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final void b(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2, long j10) {
            List list = (List) p0.f55511d.i(j10, abstractC4871w2);
            List listD = d(list.size(), j10, abstractC4871w);
            int size = listD.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                listD.addAll(list);
            }
            if (size > 0) {
                list = listD;
            }
            p0.o(j10, abstractC4871w, list);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final List c(long j10, Object obj) {
            return d(10, j10, obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends F {
        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final void a(long j10, Object obj) {
            ((C4873y.d) p0.f55511d.i(j10, obj)).i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final void b(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2, long j10) {
            p0.e eVar = p0.f55511d;
            C4873y.d dVarK = (C4873y.d) eVar.i(j10, abstractC4871w);
            C4873y.d dVar = (C4873y.d) eVar.i(j10, abstractC4871w2);
            int size = dVarK.size();
            int size2 = dVar.size();
            if (size > 0 && size2 > 0) {
                if (!dVarK.j()) {
                    dVarK = dVarK.k(size2 + size);
                }
                dVarK.addAll(dVar);
            }
            if (size > 0) {
                dVar = dVarK;
            }
            p0.o(j10, abstractC4871w, dVar);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final List c(long j10, Object obj) {
            C4873y.d dVar = (C4873y.d) p0.f55511d.i(j10, obj);
            if (dVar.j()) {
                return dVar;
            }
            int size = dVar.size();
            C4873y.d dVarK = dVar.k(size == 0 ? 10 : size * 2);
            p0.o(j10, obj, dVarK);
            return dVarK;
        }
    }

    public abstract void a(long j10, Object obj);

    public abstract void b(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2, long j10);

    public abstract List c(long j10, Object obj);
}
