package J4;

import C3.C1005x;
import android.text.TextUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O2 implements C1373a3.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1373a3 f8213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K4.y f8214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8215c;

    public /* synthetic */ O2(C1373a3 c1373a3, K4.y yVar, int i10) {
        this.f8213a = c1373a3;
        this.f8214b = yVar;
        this.f8215c = i10;
    }

    @Override // J4.C1373a3.g
    public final void f(C1452q2.e eVar) {
        C1373a3 c1373a3 = this.f8213a;
        c1373a3.getClass();
        K4.y yVar = this.f8214b;
        if (TextUtils.isEmpty(yVar.f10672a)) {
            C1005x.g("onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        Zf.q qVarR = c1373a3.f8389f.r(eVar, Uf.E.E(C1463t.j(yVar)));
        C1383c3 c1383c3 = new C1383c3(c1373a3, eVar, this.f8215c);
        qVarR.o(new Zf.m.a(qVarR, c1383c3), Zf.h.INSTANCE);
    }
}
