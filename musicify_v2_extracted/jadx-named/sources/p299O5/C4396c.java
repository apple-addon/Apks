package p299O5;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.C9552a;
import androidx.work.impl.utils.C9568l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p094E6.C1002a;
import p149Gj.C1715f;
import p196J4.C2746n;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p258M5.C3626e;
import p279N5.C3868X;
import p279N5.C3901p;
import p279N5.C3908v;
import p279N5.C3909w;
import p279N5.InterfaceC3873b;
import p279N5.InterfaceC3904r;
import p292Nj.InterfaceC4124r0;
import p341Q5.AbstractC4729b;
import p341Q5.C4736i;
import p341Q5.C4738k;
import p341Q5.InterfaceC4734g;
import p383S5.C5749p;
import p424U5.C6657r;
import p424U5.C6665z;
import p443V5.InterfaceC7045b;

/* JADX INFO: renamed from: O5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4396c implements InterfaceC3904r, InterfaceC4734g, InterfaceC3873b {

    /* JADX INFO: renamed from: H */
    public final C4397d f14945H;

    /* JADX INFO: renamed from: a */
    public final Context f14946a;

    /* JADX INFO: renamed from: c */
    public final C4395b f14948c;

    /* JADX INFO: renamed from: d */
    public boolean f14949d;

    /* JADX INFO: renamed from: g */
    public final C3901p f14952g;

    /* JADX INFO: renamed from: h */
    public final C3868X f14953h;

    /* JADX INFO: renamed from: j */
    public final C9552a f14954j;

    /* JADX INFO: renamed from: l */
    public Boolean f14956l;

    /* JADX INFO: renamed from: x */
    public final C4736i f14957x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC7045b f14958y;

    /* JADX INFO: renamed from: b */
    public final HashMap f14947b = new HashMap();

    /* JADX INFO: renamed from: e */
    public final Object f14950e = new Object();

    /* JADX INFO: renamed from: f */
    public final C3909w f14951f = new C3909w(new C1002a());

    /* JADX INFO: renamed from: k */
    public final HashMap f14955k = new HashMap();

    /* JADX INFO: renamed from: O5.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f14959a;

        /* JADX INFO: renamed from: b */
        public final long f14960b;

        public a(int i10, long j10) {
            this.f14959a = i10;
            this.f14960b = j10;
        }
    }

    static {
        AbstractC3639r.m5644b("GreedyScheduler");
    }

    public C4396c(Context context, C9552a c9552a, C5749p c5749p, C3901p c3901p, C3868X c3868x, InterfaceC7045b interfaceC7045b) {
        this.f14946a = context;
        C2746n c2746n = c9552a.f34576g;
        this.f14948c = new C4395b(this, c2746n, c9552a.f34573d);
        this.f14945H = new C4397d(c2746n, c3868x);
        this.f14958y = interfaceC7045b;
        this.f14957x = new C4736i(c5749p);
        this.f14954j = c9552a;
        this.f14952g = c3901p;
        this.f14953h = c3868x;
    }

    @Override // p279N5.InterfaceC3904r
    /* JADX INFO: renamed from: a */
    public final void mo5980a(String workSpecId) {
        List<C3908v> listM1725b;
        Runnable runnable;
        if (this.f14956l == null) {
            this.f14956l = Boolean.valueOf(C9568l.m13955a(this.f14946a, this.f14954j));
        }
        if (!this.f14956l.booleanValue()) {
            AbstractC3639r.m5643a().getClass();
            return;
        }
        if (!this.f14949d) {
            this.f14952g.m5975a(this);
            this.f14949d = true;
        }
        AbstractC3639r.m5643a().getClass();
        C4395b c4395b = this.f14948c;
        if (c4395b != null && (runnable = (Runnable) c4395b.f14944d.remove(workSpecId)) != null) {
            c4395b.f14942b.m4519a(runnable);
        }
        C3909w c3909w = this.f14951f;
        c3909w.getClass();
        C19981l.m26525g(workSpecId, "workSpecId");
        synchronized (c3909w.f13288b) {
            listM1725b = ((C1002a) c3909w.f13287a).m1725b(workSpecId);
        }
        for (C3908v c3908v : listM1725b) {
            this.f14945H.m6727a(c3908v);
            this.f14953h.m5947b(c3908v, -512);
        }
    }

    @Override // p279N5.InterfaceC3904r
    /* JADX INFO: renamed from: b */
    public final void mo5981b(C6665z... c6665zArr) {
        long jMax;
        if (this.f14956l == null) {
            this.f14956l = Boolean.valueOf(C9568l.m13955a(this.f14946a, this.f14954j));
        }
        if (!this.f14956l.booleanValue()) {
            AbstractC3639r.m5643a().getClass();
            return;
        }
        if (!this.f14949d) {
            this.f14952g.m5975a(this);
            this.f14949d = true;
        }
        HashSet<C6665z> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C6665z c6665z : c6665zArr) {
            if (!this.f14951f.m5985a(C1715f.m2924j(c6665z))) {
                synchronized (this.f14950e) {
                    try {
                        C6657r c6657rM2924j = C1715f.m2924j(c6665z);
                        a aVar = (a) this.f14955k.get(c6657rM2924j);
                        if (aVar == null) {
                            int i10 = c6665z.f22462k;
                            this.f14954j.f34573d.getClass();
                            aVar = new a(i10, System.currentTimeMillis());
                            this.f14955k.put(c6657rM2924j, aVar);
                        }
                        jMax = (((long) Math.max((c6665z.f22462k - aVar.f14959a) - 5, 0)) * 30000) + aVar.f14960b;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                long jMax2 = Math.max(c6665z.m9023a(), jMax);
                this.f14954j.f34573d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c6665z.f22453b == C3615C.b.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax2) {
                        C4395b c4395b = this.f14948c;
                        if (c4395b != null) {
                            HashMap map = c4395b.f14944d;
                            Runnable runnable = (Runnable) map.remove(c6665z.f22452a);
                            C2746n c2746n = c4395b.f14942b;
                            if (runnable != null) {
                                c2746n.m4519a(runnable);
                            }
                            RunnableC4394a runnableC4394a = new RunnableC4394a(c4395b, 0, c6665z);
                            map.put(c6665z.f22452a, runnableC4394a);
                            c4395b.f14943c.getClass();
                            c2746n.m4520b(runnableC4394a, jMax2 - System.currentTimeMillis());
                        }
                    } else if (!C19981l.m26521c(C3626e.f12406j, c6665z.f22461j)) {
                        C3626e c3626e = c6665z.f22461j;
                        if (c3626e.f12410d) {
                            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                            c6665z.toString();
                            abstractC3639rM5643a.getClass();
                        } else if (c3626e.m5639a()) {
                            AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
                            c6665z.toString();
                            abstractC3639rM5643a2.getClass();
                        } else {
                            hashSet.add(c6665z);
                            hashSet2.add(c6665z.f22452a);
                        }
                    } else if (!this.f14951f.m5985a(C1715f.m2924j(c6665z))) {
                        AbstractC3639r.m5643a().getClass();
                        C3909w c3909w = this.f14951f;
                        c3909w.getClass();
                        C3908v c3908vM5987d = c3909w.m5987d(C1715f.m2924j(c6665z));
                        this.f14945H.m6728b(c3908vM5987d);
                        this.f14953h.m5946a(c3908vM5987d, null);
                    }
                }
            }
        }
        synchronized (this.f14950e) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    AbstractC3639r.m5643a().getClass();
                    for (C6665z c6665z2 : hashSet) {
                        C6657r c6657rM2924j2 = C1715f.m2924j(c6665z2);
                        if (!this.f14947b.containsKey(c6657rM2924j2)) {
                            this.f14947b.put(c6657rM2924j2, C4738k.m7027a(this.f14957x, c6665z2, this.f14958y.mo9552a(), this));
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // p341Q5.InterfaceC4734g
    /* JADX INFO: renamed from: c */
    public final void mo6726c(C6665z c6665z, AbstractC4729b abstractC4729b) {
        C6657r c6657rM2924j = C1715f.m2924j(c6665z);
        boolean z10 = abstractC4729b instanceof AbstractC4729b.a;
        C3868X c3868x = this.f14953h;
        C4397d c4397d = this.f14945H;
        C3909w c3909w = this.f14951f;
        if (z10) {
            if (c3909w.m5985a(c6657rM2924j)) {
                return;
            }
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            c6657rM2924j.toString();
            abstractC3639rM5643a.getClass();
            C3908v c3908vM5987d = c3909w.m5987d(c6657rM2924j);
            c4397d.m6728b(c3908vM5987d);
            c3868x.m5946a(c3908vM5987d, null);
            return;
        }
        AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
        c6657rM2924j.toString();
        abstractC3639rM5643a2.getClass();
        C3908v c3908vM5986c = c3909w.m5986c(c6657rM2924j);
        if (c3908vM5986c != null) {
            c4397d.m6727a(c3908vM5986c);
            c3868x.m5947b(c3908vM5986c, ((AbstractC4729b.b) abstractC4729b).f15855a);
        }
    }

    @Override // p279N5.InterfaceC3873b
    /* JADX INFO: renamed from: d */
    public final void mo5956d(C6657r c6657r, boolean z10) {
        InterfaceC4124r0 interfaceC4124r0;
        C3908v c3908vM5986c = this.f14951f.m5986c(c6657r);
        if (c3908vM5986c != null) {
            this.f14945H.m6727a(c3908vM5986c);
        }
        synchronized (this.f14950e) {
            interfaceC4124r0 = (InterfaceC4124r0) this.f14947b.remove(c6657r);
        }
        if (interfaceC4124r0 != null) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            Objects.toString(c6657r);
            abstractC3639rM5643a.getClass();
            interfaceC4124r0.mo6132a(null);
        }
        if (z10) {
            return;
        }
        synchronized (this.f14950e) {
            this.f14955k.remove(c6657r);
        }
    }

    @Override // p279N5.InterfaceC3904r
    /* JADX INFO: renamed from: e */
    public final boolean mo5982e() {
        return false;
    }
}
