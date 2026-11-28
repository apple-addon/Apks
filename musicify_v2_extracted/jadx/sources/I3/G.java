package I3;

import C3.C1004w;
import J4.C1373a3;
import J4.C1441o1;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import com.apple.android.music.library.LibraryRecentlyAddedViewModel;
import kotlin.Unit;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements C1004w.a, C1373a3.g, i4.f, p152h.b, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6981b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f6980a = i10;
        this.f6981b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        ((LibraryRecentlyAddedViewModel) this.f6981b).lambda$onStart$1((p452w6.c) obj);
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a result = (p152h.a) obj;
        int i10 = com.apple.android.music.commerce.activities.p.f40018i0;
        kotlin.jvm.internal.l.g(result, "result");
        p308oi.l<p496yb.d, Unit> lVarConsumePendingPrivacySplashCallback = ((com.apple.android.music.commerce.activities.p) this.f6981b).U().consumePendingPrivacySplashCallback();
        if (lVarConsumePendingPrivacySplashCallback != null) {
            lVarConsumePendingPrivacySplashCallback.invoke(new p496yb.d());
        }
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f6981b).f8389f.f8095t.g0();
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        return g10.r(eVar, Uf.E.E((C7059w) this.f6981b));
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        z3.F.c cVar = (z3.F.c) obj;
        switch (this.f6980a) {
            case 0:
                cVar.onIsPlayingChanged(((s0) this.f6981b).m());
                break;
            default:
                cVar.onDeviceInfoChanged(((C1441o1.c) this.f6981b).f8863a.f8814s);
                break;
        }
    }
}
