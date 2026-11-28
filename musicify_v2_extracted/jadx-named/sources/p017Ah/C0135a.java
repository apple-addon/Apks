package p017Ah;

import java.util.ArrayList;
import java.util.Objects;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p374Rh.C5434f;
import p374Rh.C5436h;

/* JADX INFO: renamed from: Ah.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0135a implements InterfaceC0136b, InterfaceC0137c {

    /* JADX INFO: renamed from: a */
    public C5436h<InterfaceC0136b> f463a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f464b;

    /* JADX INFO: renamed from: f */
    public static void m313f(C5436h c5436h) {
        if (c5436h == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : c5436h.f18543d) {
            if (obj instanceof InterfaceC0136b) {
                try {
                    ((InterfaceC0136b) obj).dispose();
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new C0403a(arrayList);
            }
            throw C5434f.m8062c((Throwable) arrayList.get(0));
        }
    }

    @Override // p017Ah.InterfaceC0137c
    /* JADX INFO: renamed from: a */
    public final boolean mo314a(InterfaceC0136b interfaceC0136b) {
        if (!mo315b(interfaceC0136b)) {
            return false;
        }
        interfaceC0136b.dispose();
        return true;
    }

    @Override // p017Ah.InterfaceC0137c
    /* JADX INFO: renamed from: b */
    public final boolean mo315b(InterfaceC0136b interfaceC0136b) {
        InterfaceC0136b interfaceC0136b2;
        Objects.requireNonNull(interfaceC0136b, "disposable is null");
        if (this.f464b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f464b) {
                    return false;
                }
                C5436h<InterfaceC0136b> c5436h = this.f463a;
                if (c5436h != null) {
                    InterfaceC0136b[] interfaceC0136bArr = c5436h.f18543d;
                    int i10 = c5436h.f18540a;
                    int iHashCode = interfaceC0136b.hashCode() * (-1640531527);
                    int i11 = (iHashCode ^ (iHashCode >>> 16)) & i10;
                    InterfaceC0136b interfaceC0136b3 = interfaceC0136bArr[i11];
                    if (interfaceC0136b3 != null) {
                        if (interfaceC0136b3.equals(interfaceC0136b)) {
                            c5436h.m8064b(interfaceC0136bArr, i11, i10);
                        } else {
                            do {
                                i11 = (i11 + 1) & i10;
                                interfaceC0136b2 = interfaceC0136bArr[i11];
                                if (interfaceC0136b2 == null) {
                                }
                            } while (!interfaceC0136b2.equals(interfaceC0136b));
                            c5436h.m8064b(interfaceC0136bArr, i11, i10);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T[], java.lang.Object[]] */
    @Override // p017Ah.InterfaceC0137c
    /* JADX INFO: renamed from: c */
    public final boolean mo316c(InterfaceC0136b interfaceC0136b) {
        Objects.requireNonNull(interfaceC0136b, "disposable is null");
        if (!this.f464b) {
            synchronized (this) {
                try {
                    if (!this.f464b) {
                        C5436h<InterfaceC0136b> c5436h = this.f463a;
                        if (c5436h == null) {
                            c5436h = new C5436h<>();
                            int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                            c5436h.f18540a = iNumberOfLeadingZeros - 1;
                            c5436h.f18542c = (int) (0.75f * iNumberOfLeadingZeros);
                            c5436h.f18543d = new Object[iNumberOfLeadingZeros];
                            this.f463a = c5436h;
                        }
                        c5436h.m8063a(interfaceC0136b);
                        return true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        interfaceC0136b.dispose();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m317d() {
        if (this.f464b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f464b) {
                    return;
                }
                C5436h<InterfaceC0136b> c5436h = this.f463a;
                this.f463a = null;
                m313f(c5436h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        if (this.f464b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f464b) {
                    return;
                }
                this.f464b = true;
                C5436h<InterfaceC0136b> c5436h = this.f463a;
                this.f463a = null;
                m313f(c5436h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this.f464b;
    }

    /* JADX INFO: renamed from: g */
    public final void m319g() {
        if (this.f464b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f464b) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
