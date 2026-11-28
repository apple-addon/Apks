package Ak;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends z<Iterable<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f709a;

    public x(z zVar) {
        this.f709a = zVar;
    }

    @Override // Ak.z
    public final void a(C c10, Iterable<Object> iterable) throws IOException {
        Iterable<Object> iterable2 = iterable;
        if (iterable2 == null) {
            return;
        }
        Iterator<Object> it = iterable2.iterator();
        while (it.hasNext()) {
            this.f709a.a(c10, it.next());
        }
    }
}
