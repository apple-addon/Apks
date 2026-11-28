package Re;

import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class J1 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17440a;

    public /* synthetic */ J1(int i10) {
        this.f17440a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f17440a) {
            case 0:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            default:
                return com.apple.android.music.library3.librarypin.o.g(((p458wc.a) obj).f82298a, ((p458wc.a) obj2).f82298a);
        }
    }
}
