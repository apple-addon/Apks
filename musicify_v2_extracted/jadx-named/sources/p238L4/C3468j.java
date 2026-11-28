package p238L4;

import androidx.media3.p556ui.C9242b;
import java.util.Comparator;

/* JADX INFO: renamed from: L4.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3468j implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C9242b.b bVar = (C9242b.b) obj;
        C9242b.b bVar2 = (C9242b.b) obj2;
        int iCompare = Integer.compare(bVar2.f32594a, bVar.f32594a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = bVar2.f32596c.compareTo(bVar.f32596c);
        return iCompareTo != 0 ? iCompareTo : bVar2.f32597d.compareTo(bVar.f32597d);
    }
}
