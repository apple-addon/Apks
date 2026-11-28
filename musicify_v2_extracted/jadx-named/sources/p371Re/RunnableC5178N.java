package p371Re;

import ne.C20856m;
import p108F.C1199a;

/* JADX INFO: renamed from: Re.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5178N implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f17705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f17706b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5374w f17707c;

    public RunnableC5178N(C5374w c5374w, String str, long j10) {
        this.f17705a = str;
        this.f17706b = j10;
        this.f17707c = c5374w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C5374w c5374w = this.f17707c;
        c5374w.mo7517g();
        String str = this.f17705a;
        C20856m.m27424e(str);
        C1199a c1199a = c5374w.f18406c;
        Integer num = (Integer) c1199a.get(str);
        if (num == null) {
            c5374w.mo7589j().f18224f.m7867a(str, "Call to endAdUnitExposure for unknown ad unit id");
            return;
        }
        C5131D2 c5131d2M7428p = c5374w.m7519i().m7428p(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            c1199a.put(str, Integer.valueOf(iIntValue));
            return;
        }
        c1199a.remove(str);
        C1199a c1199a2 = c5374w.f18405b;
        Long l = (Long) c1199a2.get(str);
        long j10 = this.f17706b;
        if (l == null) {
            c5374w.mo7589j().f18224f.m7868b("First ad unit exposure time was never set");
        } else {
            long jLongValue = j10 - l.longValue();
            c1199a2.remove(str);
            c5374w.m7975p(str, jLongValue, c5131d2M7428p);
        }
        if (c1199a.isEmpty()) {
            long j11 = c5374w.f18407d;
            if (j11 == 0) {
                c5374w.mo7589j().f18224f.m7868b("First ad exposure time was never set");
            } else {
                c5374w.m7973n(j10 - j11, c5131d2M7428p);
                c5374w.f18407d = 0L;
            }
        }
    }
}
