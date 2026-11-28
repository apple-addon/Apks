package p234L0;

import p135G5.C1549e;
import p253M0.InterfaceC3582o;
import p984z0.C25525G1;
import p984z0.C25567a1;
import p984z0.C25629v0;
import p984z0.InterfaceC25573c1;

/* JADX INFO: renamed from: L0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3412e<T> implements InterfaceC3430w, InterfaceC25573c1 {

    /* JADX INFO: renamed from: a */
    public InterfaceC3426s<T, Object> f11443a;

    /* JADX INFO: renamed from: b */
    public InterfaceC3421n f11444b;

    /* JADX INFO: renamed from: c */
    public String f11445c;

    /* JADX INFO: renamed from: d */
    public T f11446d;

    /* JADX INFO: renamed from: e */
    public Object[] f11447e;

    /* JADX INFO: renamed from: f */
    public InterfaceC3421n.a f11448f;

    /* JADX INFO: renamed from: g */
    public final C1549e f11449g = new C1549e(this, 1);

    public C3412e(InterfaceC3426s<T, Object> interfaceC3426s, InterfaceC3421n interfaceC3421n, String str, T t9, Object[] objArr) {
        this.f11443a = interfaceC3426s;
        this.f11444b = interfaceC3421n;
        this.f11445c = str;
        this.f11446d = t9;
        this.f11447e = objArr;
    }

    @Override // p234L0.InterfaceC3430w
    /* JADX INFO: renamed from: a */
    public final boolean mo5324a(Object obj) {
        InterfaceC3421n interfaceC3421n = this.f11444b;
        return interfaceC3421n == null || interfaceC3421n.mo5327a(obj);
    }

    /* JADX INFO: renamed from: b */
    public final void m5325b() {
        String strM5320a;
        InterfaceC3421n interfaceC3421n = this.f11444b;
        if (this.f11448f != null) {
            throw new IllegalArgumentException(("entry(" + this.f11448f + ") is not null").toString());
        }
        if (interfaceC3421n != null) {
            C1549e c1549e = this.f11449g;
            Object objInvoke = c1549e.invoke();
            if (objInvoke == null || interfaceC3421n.mo5327a(objInvoke)) {
                this.f11448f = interfaceC3421n.mo5328b(this.f11445c, c1549e);
                return;
            }
            if (objInvoke instanceof InterfaceC3582o) {
                InterfaceC3582o interfaceC3582o = (InterfaceC3582o) objInvoke;
                if (interfaceC3582o.mo5551b() == C25629v0.f88111a || interfaceC3582o.mo5551b() == C25525G1.f87792a || interfaceC3582o.mo5551b() == C25567a1.f87906a) {
                    strM5320a = "MutableState containing " + interfaceC3582o.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strM5320a = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strM5320a = C3411d.m5320a(objInvoke);
            }
            throw new IllegalArgumentException(strM5320a);
        }
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
        m5325b();
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: e */
    public final void mo1183e() {
        InterfaceC3421n.a aVar = this.f11448f;
        if (aVar != null) {
            aVar.mo5331a();
        }
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: f */
    public final void mo1184f() {
        InterfaceC3421n.a aVar = this.f11448f;
        if (aVar != null) {
            aVar.mo5331a();
        }
    }
}
