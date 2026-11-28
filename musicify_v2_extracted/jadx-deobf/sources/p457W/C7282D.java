package p457W;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.Comparator;

/* JADX INFO: renamed from: W.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7282D<T> implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC7302N f24687a;

    public C7282D(InterfaceC7302N interfaceC7302N) {
        this.f24687a = interfaceC7302N;
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        Object key = ((InterfaceC7312Y) t10).getKey();
        InterfaceC7302N interfaceC7302N = this.f24687a;
        return C13017o.m16732g(Integer.valueOf(interfaceC7302N.mo9768b(key)), Integer.valueOf(interfaceC7302N.mo9768b(((InterfaceC7312Y) t9).getKey())));
    }
}
