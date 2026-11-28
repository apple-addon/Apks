package p047C3;

import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.AbstractC9015d0;
import androidx.fragment.app.C9022i;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p089E1.ExecutorC0961V;
import p196J4.BinderC2721i4;
import p196J4.C2554D;
import p196J4.C2572G2;
import p196J4.C2767q2;
import p196J4.RunnableC2549C;
import p829q8.AbstractC21898Bb;

/* JADX INFO: renamed from: C3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0520e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1730b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1731c;

    public /* synthetic */ RunnableC0520e(Object obj, int i10, Object obj2) {
        this.f1729a = i10;
        this.f1730b = obj;
        this.f1731c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1729a) {
            case 0:
                C0522f c0522f = (C0522f) this.f1730b;
                int i10 = c0522f.f1740f - 1;
                c0522f.f1740f = i10;
                if (i10 == 0) {
                    c0522f.m1014b(this.f1731c);
                }
                break;
            case 1:
                C2554D c2554d = (C2554D) this.f1730b;
                T t9 = (T) this.f1731c;
                c2554d.f8117j = t9;
                if (c2554d.f8118k) {
                    c2554d.m10833l(t9);
                }
                c2554d.mo8594o(new RunnableC2549C(c2554d, t9), new ExecutorC0961V(c2554d, 1));
                break;
            case 2:
                ((C2572G2) this.f1730b).f8174g.m4412P3((C2767q2.e) this.f1731c, Integer.MIN_VALUE, 3, BinderC2721i4.m4385R3(new C0087m()));
                break;
            case 3:
                C9022i.c transitionInfo = (C9022i.c) this.f1730b;
                C19981l.m26525g(transitionInfo, "$transitionInfo");
                AbstractC9015d0.b operation = (AbstractC9015d0.b) this.f1731c;
                C19981l.m26525g(operation, "$operation");
                transitionInfo.m12327a();
                if (AbstractC8989G.m12151M(2)) {
                    operation.toString();
                }
                break;
            default:
                AbstractC21898Bb abstractC21898Bb = (AbstractC21898Bb) this.f1731c;
                Integer numValueOf = Integer.valueOf(abstractC21898Bb.f71348i0.getLineCount());
                ListenNowEpoxyController.C13062C c13062c = (ListenNowEpoxyController.C13062C) this.f1730b;
                c13062c.f46108b = numValueOf;
                if (c13062c.f46107a != null) {
                    c13062c.m16814a(abstractC21898Bb);
                }
                break;
        }
    }
}
