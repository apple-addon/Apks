package p057cb;

import U.InterfaceC2412l;
import U.L;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f36840b;

    public /* synthetic */ Y(L l, int i10) {
        this.f36839a = i10;
        this.f36840b = l;
    }

    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        switch (this.f36839a) {
            case 0:
                L l = this.f36840b;
                return Boolean.valueOf(l.h() > 0 || l.i() > 0);
            default:
                List<InterfaceC2412l> listH = this.f36840b.j().h();
                if ((listH instanceof Collection) && listH.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator<T> it = listH.iterator();
                    while (it.hasNext()) {
                        z10 = true;
                        if (((InterfaceC2412l) it.next()).getIndex() == 1) {
                        }
                    }
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }
}
