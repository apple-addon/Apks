package Vi;

import Ei.InterfaceC1072e;
import java.util.Map;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Vi.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2608e implements Fi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2608e f24308a = new C2608e();

    @Override // Fi.b
    public final Map<p087dj.f, p190ij.g<?>> a() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // Fi.b
    public final p087dj.c c() {
        InterfaceC1072e interfaceC1072eD = p232kj.d.d(this);
        if (interfaceC1072eD != null) {
            if (wj.l.f(interfaceC1072eD)) {
                interfaceC1072eD = null;
            }
            if (interfaceC1072eD != null) {
                return p232kj.d.c(interfaceC1072eD);
            }
        }
        return null;
    }

    @Override // Fi.b
    public final AbstractC6333z getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // Fi.b
    public final Ei.b0 h() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
