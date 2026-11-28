package p047C3;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.AbstractC9006Y;
import p163Hd.C1938a;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2767q2;

/* JADX INFO: renamed from: C3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0516c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1707a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1708b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1709c;

    public /* synthetic */ RunnableC0516c(AbstractC9006Y abstractC9006Y, View view, Rect rect) {
        this.f1707a = 2;
        this.f1708b = view;
        this.f1709c = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1707a) {
            case 0:
                C0522f c0522f = (C0522f) this.f1708b;
                if (c0522f.f1740f == 0) {
                    c0522f.m1014b(this.f1709c);
                }
                break;
            case 1:
                ((C2572G2) this.f1708b).f8174g.m4412P3((C2767q2.e) this.f1709c, Integer.MIN_VALUE, 12, BinderC2721i4.m4385R3(new C1938a(2)));
                break;
            default:
                AbstractC9006Y.m12292g((Rect) this.f1709c, (View) this.f1708b);
                break;
        }
    }

    public /* synthetic */ RunnableC0516c(Object obj, int i10, Object obj2) {
        this.f1707a = i10;
        this.f1708b = obj;
        this.f1709c = obj2;
    }
}
