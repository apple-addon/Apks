package p196J4;

import android.os.Handler;
import android.util.SparseBooleanArray;
import java.util.List;
import p047C3.C0519d0;
import p533Zf.InterfaceC8292l;
import p987z3.C25738q;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.c3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2684c3 implements InterfaceC8292l<List<C25744w>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2767q2.e f8554a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f8555b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2672a3 f8556c;

    public C2684c3(C2672a3 c2672a3, C2767q2.e eVar, int i10) {
        this.f8556c = c2672a3;
        this.f8554a = eVar;
        this.f8555b = i10;
    }

    @Override // p533Zf.InterfaceC8292l
    public final void onSuccess(List<C25744w> list) {
        final List<C25744w> list2 = list;
        C2572G2 c2572g2 = this.f8556c.f8482f;
        Handler handler = c2572g2.f8179l;
        final C2767q2.e eVar = this.f8554a;
        final int i10 = this.f8555b;
        C0519d0.m974S(handler, new RunnableC2542A2(c2572g2, eVar, new Runnable() { // from class: J4.b3
            @Override // java.lang.Runnable
            public final void run() {
                C2672a3 c2672a3 = this.f8539a.f8556c;
                int i11 = i10;
                List<C25744w> list3 = list2;
                if (i11 == -1) {
                    c2672a3.f8482f.f8187t.mo4101c0(list3);
                } else {
                    c2672a3.f8482f.f8187t.mo4091V(i11, list3);
                }
                C2572G2 c2572g3 = c2672a3.f8482f;
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                sparseBooleanArray.append(20, true);
                c2572g3.m4232w(eVar, new InterfaceC25705F.a(new C25738q(sparseBooleanArray)));
            }
        }));
    }

    @Override // p533Zf.InterfaceC8292l
    /* JADX INFO: renamed from: a */
    public final void mo4236a(Throwable th2) {
    }
}
