package Zf;

import J3.B;
import java.lang.Throwable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<V, X extends Throwable, F, T> extends i.a<V> implements Runnable {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f.a f28384h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Class<X> f28385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Tf.e f28386k;

    /* JADX INFO: renamed from: Zf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0322a<V, X extends Throwable> extends a<V, X, Tf.e<? super X, ? extends V>, V> {
    }

    @Override // Zf.b
    public final void c() {
        f.a aVar = this.f28384h;
        boolean z10 = false;
        if ((aVar != null) & (this.f28391a instanceof b.C0323b)) {
            Object obj = this.f28391a;
            if ((obj instanceof b.C0323b) && ((b.C0323b) obj).f28396a) {
                z10 = true;
            }
            aVar.cancel(z10);
        }
        this.f28384h = null;
        this.f28385j = null;
        this.f28386k = null;
    }

    @Override // Zf.b
    public final String j() {
        String string;
        f.a aVar = this.f28384h;
        Class<X> cls = this.f28385j;
        Tf.e eVar = this.f28386k;
        String strJ = super.j();
        if (aVar != null) {
            String strValueOf = String.valueOf(aVar);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 16);
            sb2.append("inputFuture=[");
            sb2.append(strValueOf);
            sb2.append("], ");
            string = sb2.toString();
        } else {
            string = "";
        }
        if (cls == null || eVar == null) {
            if (strJ == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strJ.length() != 0 ? strValueOf2.concat(strJ) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(eVar);
        StringBuilder sb3 = new StringBuilder(strValueOf4.length() + strValueOf3.length() + A.c.c(29, string));
        sb3.append(string);
        sb3.append("exceptionType=[");
        sb3.append(strValueOf3);
        sb3.append("], fallback=[");
        return B.a(sb3, strValueOf4, "]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [Tf.e, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable th2;
        f.a aVar = this.f28384h;
        Class<X> cls = this.f28385j;
        Tf.e eVar = this.f28386k;
        if (((eVar == null) || ((aVar == null) | (cls == null))) || (this.f28391a instanceof b.C0323b)) {
            return;
        }
        ?? r10 = (Class<X>) null;
        this.f28384h = null;
        if (aVar != null) {
            try {
                th2 = aVar.a();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    String strValueOf = String.valueOf(aVar.getClass());
                    String strValueOf2 = String.valueOf(e10.getClass());
                    StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 35);
                    sb2.append("Future type ");
                    sb2.append(strValueOf);
                    sb2.append(" threw ");
                    sb2.append(strValueOf2);
                    sb2.append(" without a cause");
                    cause = new NullPointerException(sb2.toString());
                }
                th2 = cause;
            } catch (Throwable th3) {
                th2 = th3;
            }
        } else {
            th2 = null;
        }
        Object objI1 = th2 == null ? m.i1(aVar) : null;
        if (th2 == null) {
            l(objI1);
            return;
        }
        if (!cls.isInstance(th2)) {
            n(aVar);
            return;
        }
        try {
            Object objApply = eVar.apply(th2);
            this.f28385j = null;
            this.f28386k = null;
            ((C0322a) this).l(objApply);
        } catch (Throwable th4) {
            try {
                m(th4);
            } finally {
                this.f28385j = null;
                this.f28386k = null;
            }
        }
    }
}
