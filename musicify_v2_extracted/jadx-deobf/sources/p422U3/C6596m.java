package p422U3;

import java.util.Comparator;
import java.util.List;
import p945x4.C24908b;

/* JADX INFO: renamed from: U3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6596m implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22210a;

    public /* synthetic */ C6596m(int i10) {
        this.f22210a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f22210a) {
            case 0:
                return ((C6597n.f) ((List) obj).get(0)).compareTo((C6597n.f) ((List) obj2).get(0));
            default:
                return Integer.compare(((C24908b.a) obj2).f84798b, ((C24908b.a) obj).f84798b);
        }
    }
}
