package L4;

import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        androidx.media3.ui.b.C0378b c0378b = (androidx.media3.ui.b.C0378b) obj;
        androidx.media3.ui.b.C0378b c0378b2 = (androidx.media3.ui.b.C0378b) obj2;
        int iCompare = Integer.compare(c0378b2.f32111a, c0378b.f32111a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = c0378b2.f32113c.compareTo(c0378b.f32113c);
        return iCompareTo != 0 ? iCompareTo : c0378b2.f32114d.compareTo(c0378b.f32114d);
    }
}
