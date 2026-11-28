package p042bi;

import fk.C4980x;
import java.util.Iterator;
import p088dk.g;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements Iterable, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36211b;

    public /* synthetic */ B(Object obj, int i10) {
        this.f36210a = i10;
        this.f36211b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f36210a) {
            case 0:
                return new C((Iterator) ((p308oi.a) this.f36211b).invoke());
            default:
                return new g((C4980x) this.f36211b);
        }
    }
}
