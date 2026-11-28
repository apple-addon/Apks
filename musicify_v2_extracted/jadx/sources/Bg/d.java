package Bg;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1423a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1423a) {
            case 0:
                String name = ((File) obj).getName();
                int i10 = e.f1425f;
                return name.substring(0, i10).compareTo(((File) obj2).getName().substring(0, i10));
            default:
                androidx.media3.ui.b.C0378b c0378b = (androidx.media3.ui.b.C0378b) obj;
                androidx.media3.ui.b.C0378b c0378b2 = (androidx.media3.ui.b.C0378b) obj2;
                int iCompare = Integer.compare(c0378b2.f32112b, c0378b.f32112b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = c0378b.f32113c.compareTo(c0378b2.f32113c);
                return iCompareTo != 0 ? iCompareTo : c0378b.f32114d.compareTo(c0378b2.f32114d);
        }
    }
}
