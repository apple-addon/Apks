package E7;

import J4.C1483x;
import Sa.J;

/* JADX INFO: renamed from: E7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1067a<T> implements p182ia.a.InterfaceC0705a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q9.f f3200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f3201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O4.z f3202c;

    public C1067a(Q9.f fVar, J j10, O4.z zVar) {
        this.f3200a = fVar;
        this.f3201b = j10;
        this.f3202c = zVar;
    }

    public final void a() {
        Object objInvoke = this.f3200a.invoke();
        if (objInvoke == null) {
            return;
        }
        p182ia.a.f59741a.getClass();
        if (p182ia.a.f59746f == null) {
            return;
        }
        this.f3202c.invoke();
        try {
            this.f3201b.invoke(objInvoke);
        } catch (Exception unused) {
        }
    }

    @Override // p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(C1483x mediaBrowser) {
        kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
        a();
    }
}
