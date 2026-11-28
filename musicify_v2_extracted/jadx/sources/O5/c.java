package O5;

import Gj.f;
import J4.C1434n;
import M5.C;
import M5.C1645e;
import N5.C1665p;
import N5.C1670v;
import N5.C1671w;
import N5.InterfaceC1651b;
import N5.X;
import N5.r;
import Nj.InterfaceC1721r0;
import Q5.g;
import Q5.i;
import Q5.k;
import S5.p;
import U5.z;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.impl.utils.l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements r, g, InterfaceC1651b {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final d f14757H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14758a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f14760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14761d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1665p f14764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X f14765h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.work.a f14766j;
    public Boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i f14768x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final V5.b f14769y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f14759b = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f14762e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1671w f14763f = new C1671w(new E6.a());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f14767k = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14771b;

        public a(int i10, long j10) {
            this.f14770a = i10;
            this.f14771b = j10;
        }
    }

    static {
        M5.r.b("GreedyScheduler");
    }

    public c(Context context, androidx.work.a aVar, p pVar, C1665p c1665p, X x10, V5.b bVar) {
        this.f14758a = context;
        C1434n c1434n = aVar.f34056g;
        this.f14760c = new b(this, c1434n, aVar.f34053d);
        this.f14757H = new d(c1434n, x10);
        this.f14769y = bVar;
        this.f14768x = new i(pVar);
        this.f14766j = aVar;
        this.f14764g = c1665p;
        this.f14765h = x10;
    }

    @Override // N5.r
    public final void a(String workSpecId) {
        List<C1670v> listB;
        Runnable runnable;
        if (this.l == null) {
            this.l = Boolean.valueOf(l.a(this.f14758a, this.f14766j));
        }
        if (!this.l.booleanValue()) {
            M5.r.a().getClass();
            return;
        }
        if (!this.f14761d) {
            this.f14764g.a(this);
            this.f14761d = true;
        }
        M5.r.a().getClass();
        b bVar = this.f14760c;
        if (bVar != null && (runnable = (Runnable) bVar.f14756d.remove(workSpecId)) != null) {
            bVar.f14754b.a(runnable);
        }
        C1671w c1671w = this.f14763f;
        c1671w.getClass();
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        synchronized (c1671w.f13123b) {
            listB = ((E6.a) c1671w.f13122a).b(workSpecId);
        }
        for (C1670v c1670v : listB) {
            this.f14757H.a(c1670v);
            this.f14765h.b(c1670v, -512);
        }
    }

    @Override // N5.r
    public final void b(z... zVarArr) {
        long jMax;
        if (this.l == null) {
            this.l = Boolean.valueOf(l.a(this.f14758a, this.f14766j));
        }
        if (!this.l.booleanValue()) {
            M5.r.a().getClass();
            return;
        }
        if (!this.f14761d) {
            this.f14764g.a(this);
            this.f14761d = true;
        }
        HashSet<z> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (z zVar : zVarArr) {
            if (!this.f14763f.a(f.j(zVar))) {
                synchronized (this.f14762e) {
                    try {
                        U5.r rVarJ = f.j(zVar);
                        a aVar = (a) this.f14767k.get(rVarJ);
                        if (aVar == null) {
                            int i10 = zVar.f22179k;
                            this.f14766j.f34053d.getClass();
                            aVar = new a(i10, System.currentTimeMillis());
                            this.f14767k.put(rVarJ, aVar);
                        }
                        jMax = (((long) Math.max((zVar.f22179k - aVar.f14770a) - 5, 0)) * 30000) + aVar.f14771b;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                long jMax2 = Math.max(zVar.a(), jMax);
                this.f14766j.f34053d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (zVar.f22170b == C.b.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax2) {
                        b bVar = this.f14760c;
                        if (bVar != null) {
                            HashMap map = bVar.f14756d;
                            Runnable runnable = (Runnable) map.remove(zVar.f22169a);
                            C1434n c1434n = bVar.f14754b;
                            if (runnable != null) {
                                c1434n.a(runnable);
                            }
                            O5.a aVar2 = new O5.a(bVar, 0, zVar);
                            map.put(zVar.f22169a, aVar2);
                            bVar.f14755c.getClass();
                            c1434n.b(aVar2, jMax2 - System.currentTimeMillis());
                        }
                    } else if (!kotlin.jvm.internal.l.c(C1645e.f12254j, zVar.f22178j)) {
                        C1645e c1645e = zVar.f22178j;
                        if (c1645e.f12258d) {
                            M5.r rVarA = M5.r.a();
                            zVar.toString();
                            rVarA.getClass();
                        } else if (c1645e.a()) {
                            M5.r rVarA2 = M5.r.a();
                            zVar.toString();
                            rVarA2.getClass();
                        } else {
                            hashSet.add(zVar);
                            hashSet2.add(zVar.f22169a);
                        }
                    } else if (!this.f14763f.a(f.j(zVar))) {
                        M5.r.a().getClass();
                        C1671w c1671w = this.f14763f;
                        c1671w.getClass();
                        C1670v c1670vD = c1671w.d(f.j(zVar));
                        this.f14757H.b(c1670vD);
                        this.f14765h.a(c1670vD, null);
                    }
                }
            }
        }
        synchronized (this.f14762e) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    M5.r.a().getClass();
                    for (z zVar2 : hashSet) {
                        U5.r rVarJ2 = f.j(zVar2);
                        if (!this.f14759b.containsKey(rVarJ2)) {
                            this.f14759b.put(rVarJ2, k.a(this.f14768x, zVar2, this.f14769y.a(), this));
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // Q5.g
    public final void c(z zVar, Q5.b bVar) {
        U5.r rVarJ = f.j(zVar);
        boolean z10 = bVar instanceof Q5.b.a;
        X x10 = this.f14765h;
        d dVar = this.f14757H;
        C1671w c1671w = this.f14763f;
        if (z10) {
            if (c1671w.a(rVarJ)) {
                return;
            }
            M5.r rVarA = M5.r.a();
            rVarJ.toString();
            rVarA.getClass();
            C1670v c1670vD = c1671w.d(rVarJ);
            dVar.b(c1670vD);
            x10.a(c1670vD, null);
            return;
        }
        M5.r rVarA2 = M5.r.a();
        rVarJ.toString();
        rVarA2.getClass();
        C1670v c1670vC = c1671w.c(rVarJ);
        if (c1670vC != null) {
            dVar.a(c1670vC);
            x10.b(c1670vC, ((Q5.b.C0167b) bVar).f15659a);
        }
    }

    @Override // N5.InterfaceC1651b
    public final void d(U5.r rVar, boolean z10) {
        InterfaceC1721r0 interfaceC1721r0;
        C1670v c1670vC = this.f14763f.c(rVar);
        if (c1670vC != null) {
            this.f14757H.a(c1670vC);
        }
        synchronized (this.f14762e) {
            interfaceC1721r0 = (InterfaceC1721r0) this.f14759b.remove(rVar);
        }
        if (interfaceC1721r0 != null) {
            M5.r rVarA = M5.r.a();
            Objects.toString(rVar);
            rVarA.getClass();
            interfaceC1721r0.a(null);
        }
        if (z10) {
            return;
        }
        synchronized (this.f14762e) {
            this.f14767k.remove(rVar);
        }
    }

    @Override // N5.r
    public final boolean e() {
        return false;
    }
}
