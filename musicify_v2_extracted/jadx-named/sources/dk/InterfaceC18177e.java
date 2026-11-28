package dk;

import bi.C10085x;
import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: renamed from: dk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC18177e {
    /* JADX INFO: renamed from: b */
    default boolean mo24195b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    int mo24196c(String str);

    /* JADX INFO: renamed from: d */
    int mo24197d();

    /* JADX INFO: renamed from: e */
    String mo24198e(int i10);

    /* JADX INFO: renamed from: f */
    List<Annotation> mo24199f(int i10);

    /* JADX INFO: renamed from: g */
    InterfaceC18177e mo24200g(int i10);

    default List<Annotation> getAnnotations() {
        return C10085x.f36819a;
    }

    AbstractC18181i getKind();

    /* JADX INFO: renamed from: h */
    String mo24201h();

    /* JADX INFO: renamed from: i */
    boolean mo24202i(int i10);

    default boolean isInline() {
        return false;
    }
}
