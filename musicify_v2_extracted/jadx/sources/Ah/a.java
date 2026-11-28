package Ah;

import Rh.f;
import Rh.h;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements b, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h<b> f491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f492b;

    public static void f(h hVar) {
        if (hVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : hVar.f18306d) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new Bh.a(arrayList);
            }
            throw f.c((Throwable) arrayList.get(0));
        }
    }

    @Override // Ah.c
    public final boolean a(b bVar) {
        if (!b(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // Ah.c
    public final boolean b(b bVar) {
        b bVar2;
        Objects.requireNonNull(bVar, "disposable is null");
        if (this.f492b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f492b) {
                    return false;
                }
                h<b> hVar = this.f491a;
                if (hVar != null) {
                    b[] bVarArr = hVar.f18306d;
                    int i10 = hVar.f18303a;
                    int iHashCode = bVar.hashCode() * (-1640531527);
                    int i11 = (iHashCode ^ (iHashCode >>> 16)) & i10;
                    b bVar3 = bVarArr[i11];
                    if (bVar3 != null) {
                        if (bVar3.equals(bVar)) {
                            hVar.b(bVarArr, i11, i10);
                        } else {
                            do {
                                i11 = (i11 + 1) & i10;
                                bVar2 = bVarArr[i11];
                                if (bVar2 == null) {
                                }
                            } while (!bVar2.equals(bVar));
                            hVar.b(bVarArr, i11, i10);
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
    @Override // Ah.c
    public final boolean c(b bVar) {
        Objects.requireNonNull(bVar, "disposable is null");
        if (!this.f492b) {
            synchronized (this) {
                try {
                    if (!this.f492b) {
                        h<b> hVar = this.f491a;
                        if (hVar == null) {
                            hVar = new h<>();
                            int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                            hVar.f18303a = iNumberOfLeadingZeros - 1;
                            hVar.f18305c = (int) (0.75f * iNumberOfLeadingZeros);
                            hVar.f18306d = new Object[iNumberOfLeadingZeros];
                            this.f491a = hVar;
                        }
                        hVar.a(bVar);
                        return true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    public final void d() {
        if (this.f492b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f492b) {
                    return;
                }
                h<b> hVar = this.f491a;
                this.f491a = null;
                f(hVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ah.b
    public final void dispose() {
        if (this.f492b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f492b) {
                    return;
                }
                this.f492b = true;
                h<b> hVar = this.f491a;
                this.f491a = null;
                f(hVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ah.b
    public final boolean e() {
        return this.f492b;
    }

    public final void g() {
        if (this.f492b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f492b) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
