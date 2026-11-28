package p552aj;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p626ej.AbstractC18320h;
import p626ej.C18319g;

/* JADX INFO: renamed from: aj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8554e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <M extends AbstractC18320h.d<M>, T> T m11045a(AbstractC18320h.d<M> dVar, AbstractC18320h.f<M, T> extension) {
        C19981l.m26525g(dVar, "<this>");
        C19981l.m26525g(extension, "extension");
        if (dVar.m24423g(extension)) {
            return (T) dVar.m24422f(extension);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <M extends AbstractC18320h.d<M>, T> T m11046b(AbstractC18320h.d<M> dVar, AbstractC18320h.f<M, List<T>> extension, int i10) {
        C19981l.m26525g(dVar, "<this>");
        C19981l.m26525g(extension, "extension");
        dVar.m24426j(extension);
        C18319g<AbstractC18320h.e> c18319g = dVar.f58905a;
        c18319g.getClass();
        AbstractC18320h.e eVar = extension.f58914d;
        if (!eVar.f58910c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM24408e = c18319g.m24408e(eVar);
        if (i10 >= (objM24408e == null ? 0 : ((List) objM24408e).size())) {
            return null;
        }
        dVar.m24426j(extension);
        if (!eVar.f58910c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM24408e2 = c18319g.m24408e(eVar);
        if (objM24408e2 != null) {
            return (T) extension.m24428a(((List) objM24408e2).get(i10));
        }
        throw new IndexOutOfBoundsException();
    }
}
