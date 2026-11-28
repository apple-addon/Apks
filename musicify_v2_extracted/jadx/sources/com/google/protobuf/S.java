package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f55815a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f55816b = new b();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends S {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Class<?> f55817c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public static List d(int i10, long j10, Object obj) {
            List listK;
            List list = (List) R0.f55808c.k(j10, obj);
            if (list.isEmpty()) {
                if (list instanceof Q) {
                    listK = new P(i10);
                } else {
                    listK = ((list instanceof InterfaceC4914t0) && (list instanceof K.j)) ? ((K.j) list).k(i10) : new ArrayList(i10);
                }
                R0.p(j10, obj, listK);
                return listK;
            }
            if (f55817c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList = new ArrayList(list.size() + i10);
                arrayList.addAll(list);
                R0.p(j10, obj, arrayList);
                return arrayList;
            }
            if (list instanceof Q0) {
                P p8 = new P(list.size() + i10);
                p8.addAll((Q0) list);
                R0.p(j10, obj, p8);
                return p8;
            }
            if ((list instanceof InterfaceC4914t0) && (list instanceof K.j)) {
                K.j jVar = (K.j) list;
                if (!jVar.j()) {
                    K.j jVarK = jVar.k(list.size() + i10);
                    R0.p(j10, obj, jVarK);
                    return jVarK;
                }
            }
            return list;
        }

        @Override // com.google.protobuf.S
        public final void a(long j10, Object obj) {
            Object objUnmodifiableList;
            List list = (List) R0.f55808c.k(j10, obj);
            if (list instanceof Q) {
                objUnmodifiableList = ((Q) list).o();
            } else {
                if (f55817c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC4914t0) && (list instanceof K.j)) {
                    K.j jVar = (K.j) list;
                    if (jVar.j()) {
                        jVar.i();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            R0.p(j10, obj, objUnmodifiableList);
        }

        @Override // com.google.protobuf.S
        public final void b(long j10, Object obj, Object obj2) {
            List list = (List) R0.f55808c.k(j10, obj2);
            List listD = d(list.size(), j10, obj);
            int size = listD.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                listD.addAll(list);
            }
            if (size > 0) {
                list = listD;
            }
            R0.p(j10, obj, list);
        }

        @Override // com.google.protobuf.S
        public final List c(long j10, Object obj) {
            return d(10, j10, obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends S {
        @Override // com.google.protobuf.S
        public final void a(long j10, Object obj) {
            ((K.j) R0.f55808c.k(j10, obj)).i();
        }

        @Override // com.google.protobuf.S
        public final void b(long j10, Object obj, Object obj2) {
            R0.e eVar = R0.f55808c;
            K.j jVarK = (K.j) eVar.k(j10, obj);
            K.j jVar = (K.j) eVar.k(j10, obj2);
            int size = jVarK.size();
            int size2 = jVar.size();
            if (size > 0 && size2 > 0) {
                if (!jVarK.j()) {
                    jVarK = jVarK.k(size2 + size);
                }
                jVarK.addAll(jVar);
            }
            if (size > 0) {
                jVar = jVarK;
            }
            R0.p(j10, obj, jVar);
        }

        @Override // com.google.protobuf.S
        public final List c(long j10, Object obj) {
            K.j jVar = (K.j) R0.f55808c.k(j10, obj);
            if (jVar.j()) {
                return jVar;
            }
            int size = jVar.size();
            K.j jVarK = jVar.k(size == 0 ? 10 : size * 2);
            R0.p(j10, obj, jVarK);
            return jVarK;
        }
    }

    public abstract void a(long j10, Object obj);

    public abstract void b(long j10, Object obj, Object obj2);

    public abstract List c(long j10, Object obj);
}
