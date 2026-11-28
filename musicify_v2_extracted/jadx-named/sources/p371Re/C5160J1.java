package p371Re;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.Comparator;
import p932wc.C24676a;

/* JADX INFO: renamed from: Re.J1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C5160J1 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17664a;

    public /* synthetic */ C5160J1(int i10) {
        this.f17664a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f17664a) {
            case 0:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            default:
                return C13017o.m16732g(((C24676a) obj).f84142a, ((C24676a) obj2).f84142a);
        }
    }
}
