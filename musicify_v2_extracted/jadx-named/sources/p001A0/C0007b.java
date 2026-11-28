package p001A0;

import java.util.ArrayList;
import p016Ag.C0134b;
import p984z0.AbstractC25634x;
import p984z0.C25565a;
import p984z0.C25597k1;
import p984z0.C25608o0;
import p984z0.C25611p0;
import p984z0.C25613q;
import p984z0.C25628v;

/* JADX INFO: renamed from: A0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0007b {

    /* JADX INFO: renamed from: a */
    public final C25613q f9a;

    /* JADX INFO: renamed from: b */
    public C0006a f10b;

    /* JADX INFO: renamed from: c */
    public boolean f11c;

    /* JADX INFO: renamed from: f */
    public int f14f;

    /* JADX INFO: renamed from: g */
    public int f15g;

    /* JADX INFO: renamed from: l */
    public int f20l;

    /* JADX INFO: renamed from: d */
    public final C0134b f12d = new C0134b();

    /* JADX INFO: renamed from: e */
    public boolean f13e = true;

    /* JADX INFO: renamed from: h */
    public final ArrayList<Object> f16h = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    public int f17i = -1;

    /* JADX INFO: renamed from: j */
    public int f18j = -1;

    /* JADX INFO: renamed from: k */
    public int f19k = -1;

    public C0007b(C25613q c25613q, C0006a c0006a) {
        this.f9a = c25613q;
        this.f10b = c0006a;
    }

    /* JADX INFO: renamed from: a */
    public final void m35a(C25608o0 c25608o0, AbstractC25634x abstractC25634x, C25611p0 c25611p0, C25611p0 c25611p1) {
        C0006a c0006a = this.f10b;
        c0006a.getClass();
        AbstractC0009d.C26317e c26317e = AbstractC0009d.C26317e.f39c;
        C0013h c0013h = c0006a.f8b;
        c0013h.m50l1(c26317e);
        int i10 = c0013h.f71g - c0013h.f66b[c0013h.f67c - 1].f24b;
        Object[] objArr = c0013h.f70f;
        objArr[i10] = c25608o0;
        objArr[i10 + 1] = abstractC25634x;
        objArr[i10 + 3] = c25611p1;
        objArr[i10 + 2] = c25611p0;
    }

    /* JADX INFO: renamed from: b */
    public final void m36b() {
        m38d();
        ArrayList<Object> arrayList = this.f16h;
        if (arrayList.isEmpty()) {
            this.f15g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m37c() {
        int i10 = this.f15g;
        if (i10 > 0) {
            C0006a c0006a = this.f10b;
            c0006a.getClass();
            AbstractC0009d.I i11 = AbstractC0009d.I.f33c;
            C0013h c0013h = c0006a.f8b;
            c0013h.m50l1(i11);
            c0013h.f68d[c0013h.f69e - c0013h.f66b[c0013h.f67c - 1].f23a] = i10;
            this.f15g = 0;
        }
        ArrayList<Object> arrayList = this.f16h;
        if (arrayList.isEmpty()) {
            return;
        }
        C0006a c0006a2 = this.f10b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i12 = 0; i12 < size; i12++) {
            objArr[i12] = arrayList.get(i12);
        }
        c0006a2.getClass();
        if (size != 0) {
            AbstractC0009d.C26320h c26320h = AbstractC0009d.C26320h.f42c;
            C0013h c0013h2 = c0006a2.f8b;
            c0013h2.m50l1(c26320h);
            C0013h.b.m53a(c0013h2, 0, objArr);
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m38d() {
        int i10 = this.f20l;
        if (i10 > 0) {
            int i11 = this.f17i;
            if (i11 >= 0) {
                m37c();
                C0006a c0006a = this.f10b;
                c0006a.getClass();
                AbstractC0009d.y yVar = AbstractC0009d.y.f59c;
                C0013h c0013h = c0006a.f8b;
                c0013h.m50l1(yVar);
                int i12 = c0013h.f69e - c0013h.f66b[c0013h.f67c - 1].f23a;
                int[] iArr = c0013h.f68d;
                iArr[i12] = i11;
                iArr[i12 + 1] = i10;
                this.f17i = -1;
            } else {
                int i13 = this.f19k;
                int i14 = this.f18j;
                m37c();
                C0006a c0006a2 = this.f10b;
                c0006a2.getClass();
                AbstractC0009d.s sVar = AbstractC0009d.s.f53c;
                C0013h c0013h2 = c0006a2.f8b;
                c0013h2.m50l1(sVar);
                int i15 = c0013h2.f69e - c0013h2.f66b[c0013h2.f67c - 1].f23a;
                int[] iArr2 = c0013h2.f68d;
                iArr2[i15 + 1] = i13;
                iArr2[i15] = i14;
                iArr2[i15 + 2] = i10;
                this.f18j = -1;
                this.f19k = -1;
            }
            this.f20l = 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m39e(boolean z10) {
        C25613q c25613q = this.f9a;
        int i10 = z10 ? c25613q.f88040G.f87966i : c25613q.f88040G.f87964g;
        int i11 = i10 - this.f14f;
        if (i11 < 0) {
            C25628v.m31960a("Tried to seek backward");
        }
        if (i11 > 0) {
            C0006a c0006a = this.f10b;
            c0006a.getClass();
            AbstractC0009d.C26313a c26313a = AbstractC0009d.C26313a.f35c;
            C0013h c0013h = c0006a.f8b;
            c0013h.m50l1(c26313a);
            c0013h.f68d[c0013h.f69e - c0013h.f66b[c0013h.f67c - 1].f23a] = i11;
            this.f14f = i10;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m40f() {
        C25597k1 c25597k1 = this.f9a.f88040G;
        if (c25597k1.f87960c > 0) {
            int i10 = c25597k1.f87966i;
            C0134b c0134b = this.f12d;
            if (c0134b.m310a(-2) != i10) {
                if (!this.f11c && this.f13e) {
                    m39e(false);
                    C0006a c0006a = this.f10b;
                    c0006a.getClass();
                    c0006a.f8b.m50l1(AbstractC0009d.n.f48c);
                    this.f11c = true;
                }
                if (i10 > 0) {
                    C25565a c25565aM31766a = c25597k1.m31766a(i10);
                    c0134b.m312c(i10);
                    m39e(false);
                    C0006a c0006a2 = this.f10b;
                    c0006a2.getClass();
                    AbstractC0009d.m mVar = AbstractC0009d.m.f47c;
                    C0013h c0013h = c0006a2.f8b;
                    c0013h.m50l1(mVar);
                    C0013h.b.m53a(c0013h, 0, c25565aM31766a);
                    this.f11c = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m41g(int i10, int i11) {
        if (i11 > 0) {
            if (!(i10 >= 0)) {
                C25628v.m31960a("Invalid remove index " + i10);
            }
            if (this.f17i == i10) {
                this.f20l += i11;
                return;
            }
            m38d();
            this.f17i = i10;
            this.f20l = i11;
        }
    }
}
