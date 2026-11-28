package C3;

import android.net.Uri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1700c;

    public /* synthetic */ X(Object obj, int i10, Object obj2) {
        this.f1698a = i10;
        this.f1699b = obj;
        this.f1700c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1698a) {
            case 0:
                Zf.v vVar = (Zf.v) this.f1699b;
                Zf.q qVar = (Zf.q) this.f1700c;
                if (vVar.f28391a instanceof Zf.b.C0323b) {
                    qVar.cancel(false);
                    return;
                }
                return;
            case 1:
                M3.b.C0112b c0112b = (M3.b.C0112b) this.f1699b;
                c0112b.f12007k = false;
                c0112b.b((Uri) this.f1700c);
                return;
            case 2:
                androidx.fragment.app.d0 this$0 = (androidx.fragment.app.d0) this.f1699b;
                kotlin.jvm.internal.l.g(this$0, "this$0");
                androidx.fragment.app.d0.a aVar = (androidx.fragment.app.d0.a) this.f1700c;
                this$0.f31053b.remove(aVar);
                this$0.f31054c.remove(aVar);
                return;
            default:
                Runnable runnable = (Runnable) this.f1699b;
                androidx.room.E e10 = (androidx.room.E) this.f1700c;
                try {
                    runnable.run();
                    return;
                } finally {
                    e10.a();
                }
        }
    }
}
