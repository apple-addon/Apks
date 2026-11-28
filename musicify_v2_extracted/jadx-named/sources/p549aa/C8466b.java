package p549aa;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p527Z9.InterfaceC8251a;
import p932wc.C24676a;

/* JADX INFO: renamed from: aa.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8466b implements InterfaceC8251a {

    /* JADX INFO: renamed from: a */
    public final ArrayList f29340a = new ArrayList();

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: a */
    public final void mo10793a(InterfaceC8251a.a aVar) {
        this.f29340a.add(aVar);
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: c */
    public final String mo10795c() {
        return null;
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: d */
    public final C24676a[] mo10796d() {
        return new C24676a[0];
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: e */
    public final String mo10797e() {
        return "";
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: f */
    public final void mo10798f(InterfaceC8251a.a listener) {
        C19981l.m26525g(listener, "listener");
        this.f29340a.remove(listener);
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: k */
    public final boolean mo10799k() {
        return false;
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: b */
    public final void mo10794b() {
    }

    @Override // p527Z9.InterfaceC8251a
    public final void setVolume(float f10) {
    }
}
