package p371Re;

/* JADX INFO: renamed from: Re.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5268e1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f18042a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18043b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18044c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f18045d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BinderC5218V0 f18046e;

    public RunnableC5268e1(BinderC5218V0 binderC5218V0, String str, String str2, String str3, long j10) {
        this.f18042a = str;
        this.f18043b = str2;
        this.f18044c = str3;
        this.f18045d = j10;
        this.f18046e = binderC5218V0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f18043b;
        BinderC5218V0 binderC5218V0 = this.f18046e;
        String str2 = this.f18042a;
        if (str2 == null) {
            C5259c4 c5259c4 = binderC5218V0.f17883f;
            c5259c4.mo7590k().mo7517g();
            String str3 = c5259c4.f18002i0;
            if (str3 == null || str3.equals(str)) {
                c5259c4.f18002i0 = str;
                c5259c4.f18001h0 = null;
                return;
            }
            return;
        }
        C5131D2 c5131d2 = new C5131D2(this.f18044c, str2, this.f18045d);
        C5259c4 c5259c5 = binderC5218V0.f17883f;
        c5259c5.mo7590k().mo7517g();
        String str4 = c5259c5.f18002i0;
        if (str4 != null) {
            str4.equals(str);
        }
        c5259c5.f18002i0 = str;
        c5259c5.f18001h0 = c5131d2;
    }
}
