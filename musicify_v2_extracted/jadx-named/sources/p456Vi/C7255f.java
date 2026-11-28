package p456Vi;

import bi.C10084w;
import dj.C18164c;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;

/* JADX INFO: renamed from: Vi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7255f implements InterfaceC1441g {

    /* JADX INFO: renamed from: a */
    public final C18164c f24628a;

    public C7255f(C18164c fqNameToMatch) {
        C19981l.m26525g(fqNameToMatch, "fqNameToMatch");
        this.f24628a = fqNameToMatch;
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: c0 */
    public final boolean mo2478c0(C18164c c18164c) {
        return InterfaceC1441g.b.m2481b(this, c18164c);
    }

    @Override // p127Fi.InterfaceC1441g
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC1436b> iterator() {
        return C10084w.f36818a;
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: x */
    public final InterfaceC1436b mo2479x(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        if (fqName.equals(this.f24628a)) {
            return C7254e.f24627a;
        }
        return null;
    }
}
