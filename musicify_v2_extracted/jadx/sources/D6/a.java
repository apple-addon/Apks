package D6;

import Ah.b;
import p522zh.m;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2672b;

    public a(int i10, String str) {
        this.f2671a = i10;
        this.f2672b = str;
    }

    public abstract boolean o();

    public final String p() {
        return String.format("id: %d name: %s", Integer.valueOf(this.f2671a), this.f2672b);
    }

    public abstract b q();

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(o<? super T> oVar, T t9, Runnable runnable) {
        b bVarQ = q();
        if (bVarQ != null && bVarQ.e()) {
            if (runnable != null) {
                runnable.run();
            }
            p();
        } else {
            if (o()) {
                oVar.onSuccess(t9);
                return;
            }
            if (runnable != null) {
                runnable.run();
            }
            oVar.onError(new A6.b(p().concat(" cannot notify result")));
        }
    }

    public abstract void s(b bVar);
}
