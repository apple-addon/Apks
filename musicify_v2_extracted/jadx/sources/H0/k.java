package H0;

import java.util.Set;
import p506z0.C6964d1;
import p506z0.InterfaceC6961c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<InterfaceC6961c1> f5947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B0.c<C6964d1> f5948b = new B0.c<>(0, new C6964d1[16]);

    public k(Set<InterfaceC6961c1> set) {
        this.f5947a = set;
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
        B0.c<C6964d1> cVar = this.f5948b;
        C6964d1[] c6964d1Arr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            InterfaceC6961c1 interfaceC6961c1 = c6964d1Arr[i11].f86007a;
            this.f5947a.remove(interfaceC6961c1);
            interfaceC6961c1.d();
        }
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
    }
}
