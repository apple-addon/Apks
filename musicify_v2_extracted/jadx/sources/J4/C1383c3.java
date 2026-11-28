package J4;

import android.os.Handler;
import android.util.SparseBooleanArray;
import java.util.List;
import p509z3.C7054q;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1383c3 implements Zf.l<List<C7059w>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1452q2.e f8459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1373a3 f8461c;

    public C1383c3(C1373a3 c1373a3, C1452q2.e eVar, int i10) {
        this.f8461c = c1373a3;
        this.f8459a = eVar;
        this.f8460b = i10;
    }

    @Override // Zf.l
    public final void onSuccess(List<C7059w> list) {
        final List<C7059w> list2 = list;
        G2 g10 = this.f8461c.f8389f;
        Handler handler = g10.l;
        final C1452q2.e eVar = this.f8459a;
        final int i10 = this.f8460b;
        C3.d0.S(handler, new A2(g10, eVar, new Runnable() { // from class: J4.b3
            @Override // java.lang.Runnable
            public final void run() {
                C1373a3 c1373a3 = this.f8444a.f8461c;
                int i11 = i10;
                List<C7059w> list3 = list2;
                if (i11 == -1) {
                    c1373a3.f8389f.f8095t.c0(list3);
                } else {
                    c1373a3.f8389f.f8095t.V(i11, list3);
                }
                G2 g11 = c1373a3.f8389f;
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                sparseBooleanArray.append(20, true);
                g11.w(eVar, new z3.F.a(new C7054q(sparseBooleanArray)));
            }
        }));
    }

    @Override // Zf.l
    public final void a(Throwable th2) {
    }
}
