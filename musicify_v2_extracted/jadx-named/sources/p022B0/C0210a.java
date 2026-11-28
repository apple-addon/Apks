package p022B0;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.Comparator;
import p032Ba.C0314f0;
import p457W.InterfaceC7302N;
import p457W.InterfaceC7312Y;

/* JADX INFO: renamed from: B0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0210a implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f730b;

    public /* synthetic */ C0210a(Object obj, int i10) {
        this.f729a = i10;
        this.f730b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f729a) {
            case 0:
                C0314f0 c0314f0 = (C0314f0) this.f730b;
                return C13017o.m16732g((Comparable) c0314f0.invoke(obj), (Comparable) c0314f0.invoke(obj2));
            default:
                Object key = ((InterfaceC7312Y) obj).getKey();
                InterfaceC7302N interfaceC7302N = (InterfaceC7302N) this.f730b;
                return C13017o.m16732g(Integer.valueOf(interfaceC7302N.mo9768b(key)), Integer.valueOf(interfaceC7302N.mo9768b(((InterfaceC7312Y) obj2).getKey())));
        }
    }
}
