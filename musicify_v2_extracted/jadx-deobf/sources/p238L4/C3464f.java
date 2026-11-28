package p238L4;

import java.util.Comparator;
import p025B3.C0229a;

/* JADX INFO: renamed from: L4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3464f implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Float.compare(Math.abs(((C0229a) obj).f817e), Math.abs(((C0229a) obj2).f817e)) * (-1);
    }
}
