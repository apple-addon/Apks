package androidx.work.impl.utils;

import N5.C1665p;
import N5.C1670v;
import N5.j0;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1665p f34112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1670v f34113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34115d;

    public o(C1665p processor, C1670v token, boolean z10, int i10) {
        kotlin.jvm.internal.l.g(processor, "processor");
        kotlin.jvm.internal.l.g(token, "token");
        this.f34112a = processor;
        this.f34113b = token;
        this.f34114c = z10;
        this.f34115d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0VarB;
        if (this.f34114c) {
            C1665p c1665p = this.f34112a;
            C1670v c1670v = this.f34113b;
            int i10 = this.f34115d;
            c1665p.getClass();
            String str = c1670v.f13121a.f22155a;
            synchronized (c1665p.f13109k) {
                j0VarB = c1665p.b(str);
            }
            C1665p.d(j0VarB, i10);
        } else {
            C1665p c1665p2 = this.f34112a;
            C1670v c1670v2 = this.f34113b;
            int i11 = this.f34115d;
            c1665p2.getClass();
            String str2 = c1670v2.f13121a.f22155a;
            synchronized (c1665p2.f13109k) {
                try {
                    if (c1665p2.f13104f.get(str2) != null) {
                        M5.r.a().getClass();
                    } else {
                        Set set = (Set) c1665p2.f13106h.get(str2);
                        if (set != null && set.contains(c1670v2)) {
                            C1665p.d(c1665p2.b(str2), i11);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        M5.r rVarA = M5.r.a();
        M5.r.b("StopWorkRunnable");
        String str3 = this.f34113b.f13121a.f22155a;
        rVarA.getClass();
    }
}
