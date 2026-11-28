package C3;

import J4.C1452q2;
import J4.G2;
import J4.i4;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: C3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0985c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1716c;

    public /* synthetic */ RunnableC0985c(androidx.fragment.app.Y y10, View view, Rect rect) {
        this.f1714a = 2;
        this.f1715b = view;
        this.f1716c = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1714a) {
            case 0:
                C0988f c0988f = (C0988f) this.f1715b;
                if (c0988f.f1746f == 0) {
                    c0988f.b(this.f1716c);
                }
                break;
            case 1:
                ((G2) this.f1715b).f8083g.P3((C1452q2.e) this.f1716c, Integer.MIN_VALUE, 12, i4.R3(new Hd.a(2)));
                break;
            default:
                androidx.fragment.app.Y.g((Rect) this.f1716c, (View) this.f1715b);
                break;
        }
    }

    public /* synthetic */ RunnableC0985c(Object obj, int i10, Object obj2) {
        this.f1714a = i10;
        this.f1715b = obj;
        this.f1716c = obj2;
    }
}
