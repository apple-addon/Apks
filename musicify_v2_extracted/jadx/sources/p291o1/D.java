package p291o1;

import java.util.Comparator;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        E e10 = (E) obj;
        E e11 = (E) obj2;
        float f10 = e10.f66496j0.f66543p.f66642h0;
        float f11 = e11.f66496j0.f66543p.f66642h0;
        return f10 == f11 ? l.h(e10.I(), e11.I()) : Float.compare(f10, f11);
    }
}
