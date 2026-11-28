package p457W;

import p048C4.C0558f;
import p356R.C4907d;
import p757m1.InterfaceC20552w0;
import p984z0.C25512C0;

/* JADX INFO: renamed from: W.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7317b0 implements InterfaceC20552w0, InterfaceC20552w0.a, C7323e0.a {

    /* JADX INFO: renamed from: a */
    public final Object f24788a;

    /* JADX INFO: renamed from: b */
    public final C7323e0 f24789b;

    /* JADX INFO: renamed from: d */
    public int f24791d;

    /* JADX INFO: renamed from: e */
    public InterfaceC20552w0.a f24792e;

    /* JADX INFO: renamed from: f */
    public boolean f24793f;

    /* JADX INFO: renamed from: c */
    public int f24790c = -1;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f24794g = C0558f.m1093h(null);

    public C7317b0(Object obj, C7323e0 c7323e0) {
        this.f24788a = obj;
        this.f24789b = c7323e0;
    }

    @Override // p757m1.InterfaceC20552w0
    /* JADX INFO: renamed from: a */
    public final C7317b0 mo9778a() {
        if (this.f24793f) {
            C4907d.m7141c("Pin should not be called on an already disposed item ");
        }
        if (this.f24791d == 0) {
            this.f24789b.f24811a.add(this);
            InterfaceC20552w0 interfaceC20552w0 = (InterfaceC20552w0) this.f24794g.getValue();
            this.f24792e = interfaceC20552w0 != null ? interfaceC20552w0.mo9778a() : null;
        }
        this.f24791d++;
        return this;
    }

    @Override // p457W.C7323e0.a
    public final int getIndex() {
        return this.f24790c;
    }

    @Override // p457W.C7323e0.a
    public final Object getKey() {
        return this.f24788a;
    }

    @Override // p757m1.InterfaceC20552w0.a
    public final void release() {
        if (this.f24793f) {
            return;
        }
        if (this.f24791d <= 0) {
            C4907d.m7141c("Release should only be called once");
        }
        int i10 = this.f24791d - 1;
        this.f24791d = i10;
        if (i10 == 0) {
            this.f24789b.f24811a.remove(this);
            InterfaceC20552w0.a aVar = this.f24792e;
            if (aVar != null) {
                aVar.release();
            }
            this.f24792e = null;
        }
    }
}
