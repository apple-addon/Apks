package U3;

import W.J0;
import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22039a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f22039a) {
            case 0:
                return n.h.g((n.h) obj, (n.h) obj2);
            default:
                return kotlin.jvm.internal.l.h(((J0) obj2).f24420a, ((J0) obj).f24420a);
        }
    }
}
