package L0;

import p506z0.C6955a1;
import p506z0.C7004v0;
import p506z0.G1;
import p506z0.InterfaceC6961c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> implements w, InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s<T, Object> f11317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f11318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T f11320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f11321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n.a f11322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G5.e f11323g = new G5.e(this, 1);

    public e(s<T, Object> sVar, n nVar, String str, T t9, Object[] objArr) {
        this.f11317a = sVar;
        this.f11318b = nVar;
        this.f11319c = str;
        this.f11320d = t9;
        this.f11321e = objArr;
    }

    @Override // L0.w
    public final boolean a(Object obj) {
        n nVar = this.f11318b;
        return nVar == null || nVar.a(obj);
    }

    public final void b() {
        String strA;
        n nVar = this.f11318b;
        if (this.f11322f != null) {
            throw new IllegalArgumentException(("entry(" + this.f11322f + ") is not null").toString());
        }
        if (nVar != null) {
            G5.e eVar = this.f11323g;
            Object objInvoke = eVar.invoke();
            if (objInvoke == null || nVar.a(objInvoke)) {
                this.f11322f = nVar.b(this.f11319c, eVar);
                return;
            }
            if (objInvoke instanceof M0.o) {
                M0.o oVar = (M0.o) objInvoke;
                if (oVar.b() == C7004v0.f86196a || oVar.b() == G1.f85886a || oVar.b() == C6955a1.f85997a) {
                    strA = "MutableState containing " + oVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strA = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strA = d.a(objInvoke);
            }
            throw new IllegalArgumentException(strA);
        }
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
        b();
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
        n.a aVar = this.f11322f;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
        n.a aVar = this.f11322f;
        if (aVar != null) {
            aVar.a();
        }
    }
}
