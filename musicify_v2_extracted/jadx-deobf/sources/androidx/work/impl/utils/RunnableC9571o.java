package androidx.work.impl.utils;

import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p279N5.C3890j0;
import p279N5.C3901p;
import p279N5.C3908v;

/* JADX INFO: renamed from: androidx.work.impl.utils.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9571o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C3901p f34633a;

    /* JADX INFO: renamed from: b */
    public final C3908v f34634b;

    /* JADX INFO: renamed from: c */
    public final boolean f34635c;

    /* JADX INFO: renamed from: d */
    public final int f34636d;

    public RunnableC9571o(C3901p processor, C3908v token, boolean z10, int i10) {
        C19981l.m26525g(processor, "processor");
        C19981l.m26525g(token, "token");
        this.f34633a = processor;
        this.f34634b = token;
        this.f34635c = z10;
        this.f34636d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3890j0 c3890j0M5976b;
        if (this.f34635c) {
            C3901p c3901p = this.f34633a;
            C3908v c3908v = this.f34634b;
            int i10 = this.f34636d;
            c3901p.getClass();
            String str = c3908v.f13286a.f22438a;
            synchronized (c3901p.f13274k) {
                c3890j0M5976b = c3901p.m5976b(str);
            }
            C3901p.m5974d(c3890j0M5976b, i10);
        } else {
            C3901p c3901p2 = this.f34633a;
            C3908v c3908v2 = this.f34634b;
            int i11 = this.f34636d;
            c3901p2.getClass();
            String str2 = c3908v2.f13286a.f22438a;
            synchronized (c3901p2.f13274k) {
                try {
                    if (c3901p2.f13269f.get(str2) != null) {
                        AbstractC3639r.m5643a().getClass();
                    } else {
                        Set set = (Set) c3901p2.f13271h.get(str2);
                        if (set != null && set.contains(c3908v2)) {
                            C3901p.m5974d(c3901p2.m5976b(str2), i11);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        AbstractC3639r.m5644b("StopWorkRunnable");
        String str3 = this.f34634b.f13286a.f22438a;
        abstractC3639rM5643a.getClass();
    }
}
