package p021aj;

import java.util.List;
import kotlin.jvm.internal.l;
import p109ej.g;
import p109ej.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <M extends h.d<M>, T> T a(h.d<M> dVar, h.f<M, T> extension) {
        l.g(dVar, "<this>");
        l.g(extension, "extension");
        if (dVar.g(extension)) {
            return (T) dVar.f(extension);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <M extends h.d<M>, T> T b(h.d<M> dVar, h.f<M, List<T>> extension, int i10) {
        l.g(dVar, "<this>");
        l.g(extension, "extension");
        dVar.j(extension);
        g<h.e> gVar = dVar.f57384a;
        gVar.getClass();
        h.e eVar = extension.f57393d;
        if (!eVar.f57389c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objE = gVar.e(eVar);
        if (i10 >= (objE == null ? 0 : ((List) objE).size())) {
            return null;
        }
        dVar.j(extension);
        if (!eVar.f57389c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objE2 = gVar.e(eVar);
        if (objE2 != null) {
            return (T) extension.a(((List) objE2).get(i10));
        }
        throw new IndexOutOfBoundsException();
    }
}
