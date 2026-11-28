package p786o1;

import java.util.Comparator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: o1.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C20954D implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C20956E c20956e = (C20956E) obj;
        C20956E c20956e2 = (C20956E) obj2;
        float f10 = c20956e.f68165j0.f68214p.f68315h0;
        float f11 = c20956e2.f68165j0.f68214p.f68315h0;
        return f10 == f11 ? C19981l.m26526h(c20956e.m27564I(), c20956e2.m27564I()) : Float.compare(f10, f11);
    }
}
