package V3;

import W.Y;
import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23442a;

    public /* synthetic */ m(int i10) {
        this.f23442a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f23442a) {
            case 0:
                return Float.compare(((n.a) obj).f23453c, ((n.a) obj2).f23453c);
            default:
                return kotlin.jvm.internal.l.h(((Y) obj).getIndex(), ((Y) obj2).getIndex());
        }
    }
}
