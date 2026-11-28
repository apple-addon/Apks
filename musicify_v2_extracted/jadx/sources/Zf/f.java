package Zf;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<I, O, F, T> extends i.a<O> implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f28420k = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q<? extends I> f28421h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Tf.e f28422j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<I, O> extends f<I, O, Tf.e<? super I, ? extends O>, O> {
    }

    @Override // Zf.b
    public final void c() {
        q<? extends I> qVar = this.f28421h;
        boolean z10 = false;
        if ((qVar != null) & (this.f28391a instanceof b.C0323b)) {
            Object obj = this.f28391a;
            if ((obj instanceof b.C0323b) && ((b.C0323b) obj).f28396a) {
                z10 = true;
            }
            qVar.cancel(z10);
        }
        this.f28421h = null;
        this.f28422j = null;
    }

    @Override // Zf.b
    public final String j() {
        String string;
        q<? extends I> qVar = this.f28421h;
        Tf.e eVar = this.f28422j;
        String strJ = super.j();
        if (qVar != null) {
            String strValueOf = String.valueOf(qVar);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 16);
            sb2.append("inputFuture=[");
            sb2.append(strValueOf);
            sb2.append("], ");
            string = sb2.toString();
        } else {
            string = "";
        }
        if (eVar == null) {
            if (strJ == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strJ.length() != 0 ? strValueOf2.concat(strJ) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(eVar);
        StringBuilder sb3 = new StringBuilder(strValueOf3.length() + A.c.c(11, string));
        sb3.append(string);
        sb3.append("function=[");
        sb3.append(strValueOf3);
        sb3.append("]");
        return sb3.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        q<? extends I> qVar = this.f28421h;
        Tf.e eVar = this.f28422j;
        if (((this.f28391a instanceof b.C0323b) | (qVar == null)) || (eVar == 0)) {
            return;
        }
        this.f28421h = null;
        if (qVar.isCancelled()) {
            n(qVar);
            return;
        }
        try {
            try {
                Object objApply = eVar.apply(m.i1(qVar));
                this.f28422j = null;
                ((a) this).l(objApply);
            } catch (Throwable th2) {
                try {
                    m(th2);
                } finally {
                    this.f28422j = null;
                }
            }
        } catch (Error e10) {
            m(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e11) {
            m(e11);
        } catch (ExecutionException e12) {
            m(e12.getCause());
        }
    }
}
