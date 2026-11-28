package B0;

import Ba.f0;
import W.N;
import W.Y;
import com.apple.android.music.library3.librarypin.o;
import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f753b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f752a = i10;
        this.f753b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f752a) {
            case 0:
                f0 f0Var = (f0) this.f753b;
                return o.g((Comparable) f0Var.invoke(obj), (Comparable) f0Var.invoke(obj2));
            default:
                Object key = ((Y) obj).getKey();
                N n10 = (N) this.f753b;
                return o.g(Integer.valueOf(n10.b(key)), Integer.valueOf(n10.b(((Y) obj2).getKey())));
        }
    }
}
