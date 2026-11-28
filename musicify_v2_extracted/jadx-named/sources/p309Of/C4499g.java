package p309Of;

import android.os.RemoteException;
import android.util.Log;
import p330Pf.AbstractRunnableC4650h;
import p330Pf.C4649g;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Of.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4499g extends AbstractRunnableC4650h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7202l f15246b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4501i f15247c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4499g(C4501i c4501i, C7202l c7202l, C7202l c7202l2) {
        super(c7202l);
        this.f15247c = c4501i;
        this.f15246b = c7202l2;
    }

    @Override // p330Pf.AbstractRunnableC4650h
    /* JADX INFO: renamed from: a */
    public final void mo6827a() {
        C7202l c7202l = this.f15246b;
        C4501i c4501i = this.f15247c;
        try {
            c4501i.f15252a.f15649m.mo6912c3(c4501i.f15253b, C4502j.m6828a(), new BinderC4500h(c4501i, c7202l));
        } catch (RemoteException e10) {
            C4649g c4649g = C4501i.f15251c;
            Object[] objArr = {c4501i.f15253b};
            c4649g.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                C4649g.m6913b(c4649g.f15626a, "error requesting in-app review for %s", objArr);
            }
            c7202l.m9687c(new RuntimeException(e10));
        }
    }
}
