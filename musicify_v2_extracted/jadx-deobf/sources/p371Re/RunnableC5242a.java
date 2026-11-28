package p371Re;

import ne.C20856m;
import p108F.C1199a;

/* JADX INFO: renamed from: Re.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5242a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f17921a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f17922b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5374w f17923c;

    public RunnableC5242a(C5374w c5374w, String str, long j10) {
        this.f17921a = str;
        this.f17922b = j10;
        this.f17923c = c5374w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C5374w c5374w = this.f17923c;
        c5374w.mo7517g();
        String str = this.f17921a;
        C20856m.m27424e(str);
        C1199a c1199a = c5374w.f18406c;
        boolean zIsEmpty = c1199a.isEmpty();
        long j10 = this.f17922b;
        if (zIsEmpty) {
            c5374w.f18407d = j10;
        }
        Integer num = (Integer) c1199a.get(str);
        if (num != null) {
            c1199a.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (c1199a.f3600c >= 100) {
            c5374w.mo7589j().f18227j.m7868b("Too many ads visible");
        } else {
            c1199a.put(str, 1);
            c5374w.f18405b.put(str, Long.valueOf(j10));
        }
    }
}
