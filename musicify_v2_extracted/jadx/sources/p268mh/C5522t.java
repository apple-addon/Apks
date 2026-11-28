package p268mh;

import java.util.Iterator;

/* JADX INFO: renamed from: mh.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C5522t implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5523u f65601a;

    public /* synthetic */ C5522t(C5523u c5523u) {
        this.f65601a = c5523u;
    }

    @Override // p268mh.B
    public final void invoke() {
        Iterator it = this.f65601a.f65602L.f65558e.iterator();
        while (it.hasNext()) {
            ((B) it.next()).invoke();
        }
    }
}
