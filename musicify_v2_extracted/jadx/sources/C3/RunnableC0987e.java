package C3;

import J4.C1452q2;
import J4.G2;
import J4.i4;
import androidx.fragment.app.C2861i;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import p338q8.Bb;

/* JADX INFO: renamed from: C3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0987e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1737c;

    public /* synthetic */ RunnableC0987e(Object obj, int i10, Object obj2) {
        this.f1735a = i10;
        this.f1736b = obj;
        this.f1737c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1735a) {
            case 0:
                C0988f c0988f = (C0988f) this.f1736b;
                int i10 = c0988f.f1746f - 1;
                c0988f.f1746f = i10;
                if (i10 == 0) {
                    c0988f.b(this.f1737c);
                }
                break;
            case 1:
                J4.D d10 = (J4.D) this.f1736b;
                T t9 = (T) this.f1737c;
                d10.f8026j = t9;
                if (d10.f8027k) {
                    d10.l(t9);
                }
                d10.o(new J4.C(d10, t9), new E1.V(d10, 1));
                break;
            case 2:
                ((G2) this.f1736b).f8083g.P3((C1452q2.e) this.f1737c, Integer.MIN_VALUE, 3, i4.R3(new A6.m()));
                break;
            case 3:
                C2861i.c transitionInfo = (C2861i.c) this.f1736b;
                kotlin.jvm.internal.l.g(transitionInfo, "$transitionInfo");
                androidx.fragment.app.d0.b operation = (androidx.fragment.app.d0.b) this.f1737c;
                kotlin.jvm.internal.l.g(operation, "$operation");
                transitionInfo.a();
                if (androidx.fragment.app.G.M(2)) {
                    operation.toString();
                }
                break;
            default:
                Bb bb2 = (Bb) this.f1737c;
                Integer numValueOf = Integer.valueOf(bb2.f69640i0.getLineCount());
                ListenNowEpoxyController.C c10 = (ListenNowEpoxyController.C) this.f1736b;
                c10.f44877b = numValueOf;
                if (c10.f44876a != null) {
                    c10.a(bb2);
                }
                break;
        }
    }
}
