package gk;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f58904a = new ArrayList();

    public final void a(l element) {
        kotlin.jvm.internal.l.g(element, "element");
        this.f58904a.add(element);
    }

    public final C5006d b() {
        return new C5006d(this.f58904a);
    }
}
