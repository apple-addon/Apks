package p038Bg;

import androidx.media3.p556ui.C9242b;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: renamed from: Bg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0399d implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1411a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1411a) {
            case 0:
                String name = ((File) obj).getName();
                int i10 = C0400e.f1413f;
                return name.substring(0, i10).compareTo(((File) obj2).getName().substring(0, i10));
            default:
                C9242b.b bVar = (C9242b.b) obj;
                C9242b.b bVar2 = (C9242b.b) obj2;
                int iCompare = Integer.compare(bVar2.f32595b, bVar.f32595b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = bVar.f32596c.compareTo(bVar2.f32596c);
                return iCompareTo != 0 ? iCompareTo : bVar.f32597d.compareTo(bVar2.f32597d);
        }
    }
}
