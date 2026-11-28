package p786o1;

import java.util.Comparator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: o1.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21015n0 implements Comparator<C20956E> {

    /* JADX INFO: renamed from: a */
    public static final C21015n0 f68461a = new C21015n0();

    @Override // java.util.Comparator
    public final int compare(C20956E c20956e, C20956E c20956e2) {
        C20956E c20956e3 = c20956e;
        C20956E c20956e4 = c20956e2;
        int iM26526h = C19981l.m26526h(c20956e4.f68139Q, c20956e3.f68139Q);
        return iM26526h != 0 ? iM26526h : C19981l.m26526h(c20956e3.hashCode(), c20956e4.hashCode());
    }
}
