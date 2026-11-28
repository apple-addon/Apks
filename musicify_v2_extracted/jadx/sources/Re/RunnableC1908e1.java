package Re;

/* JADX INFO: renamed from: Re.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1908e1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ V0 f17815e;

    public RunnableC1908e1(V0 v9, String str, String str2, String str3, long j10) {
        this.f17811a = str;
        this.f17812b = str2;
        this.f17813c = str3;
        this.f17814d = j10;
        this.f17815e = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f17812b;
        V0 v9 = this.f17815e;
        String str2 = this.f17811a;
        if (str2 == null) {
            c4 c4Var = v9.f17654f;
            c4Var.k().g();
            String str3 = c4Var.f17772i0;
            if (str3 == null || str3.equals(str)) {
                c4Var.f17772i0 = str;
                c4Var.f17771h0 = null;
                return;
            }
            return;
        }
        D2 d10 = new D2(this.f17813c, str2, this.f17814d);
        c4 c4Var2 = v9.f17654f;
        c4Var2.k().g();
        String str4 = c4Var2.f17772i0;
        if (str4 != null) {
            str4.equals(str);
        }
        c4Var2.f17772i0 = str;
        c4Var2.f17771h0 = d10;
    }
}
