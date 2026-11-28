package p042bi;

import Fj.i;
import java.util.ArrayList;
import java.util.Iterator;
import p312p1.h1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterable f36256b;

    public u(Iterable iterable) {
        this.f36255a = 0;
        this.f36256b = iterable;
    }

    public void c(String str, Object obj) {
        ((ArrayList) this.f36256b).add(new h1(obj, str));
    }

    @Override // Fj.i
    public final Iterator iterator() {
        switch (this.f36255a) {
            case 0:
                return this.f36256b.iterator();
            default:
                return ((ArrayList) this.f36256b).iterator();
        }
    }

    public u() {
        this.f36255a = 1;
        this.f36256b = new ArrayList();
    }
}
