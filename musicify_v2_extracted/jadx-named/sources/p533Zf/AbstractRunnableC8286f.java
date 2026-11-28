package p533Zf;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p000A.C0002c;
import p413Tf.InterfaceC6463e;

/* JADX INFO: renamed from: Zf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC8286f<I, O, F, T> extends AbstractC8289i.a<O> implements Runnable {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f28827k = 0;

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC8297q<? extends I> f28828h;

    /* JADX INFO: renamed from: j */
    public InterfaceC6463e f28829j;

    /* JADX INFO: renamed from: Zf.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<I, O> extends AbstractRunnableC8286f<I, O, InterfaceC6463e<? super I, ? extends O>, O> {
    }

    @Override // p533Zf.AbstractC8282b
    /* JADX INFO: renamed from: c */
    public final void mo10822c() {
        InterfaceFutureC8297q<? extends I> interfaceFutureC8297q = this.f28828h;
        boolean z10 = false;
        if ((interfaceFutureC8297q != null) & (this.f28798a instanceof AbstractC8282b.b)) {
            Object obj = this.f28798a;
            if ((obj instanceof AbstractC8282b.b) && ((AbstractC8282b.b) obj).f28803a) {
                z10 = true;
            }
            interfaceFutureC8297q.cancel(z10);
        }
        this.f28828h = null;
        this.f28829j = null;
    }

    @Override // p533Zf.AbstractC8282b
    /* JADX INFO: renamed from: j */
    public final String mo10823j() {
        String string;
        InterfaceFutureC8297q<? extends I> interfaceFutureC8297q = this.f28828h;
        InterfaceC6463e interfaceC6463e = this.f28829j;
        String strMo10823j = super.mo10823j();
        if (interfaceFutureC8297q != null) {
            String strValueOf = String.valueOf(interfaceFutureC8297q);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 16);
            sb2.append("inputFuture=[");
            sb2.append(strValueOf);
            sb2.append("], ");
            string = sb2.toString();
        } else {
            string = "";
        }
        if (interfaceC6463e == null) {
            if (strMo10823j == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strMo10823j.length() != 0 ? strValueOf2.concat(strMo10823j) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(interfaceC6463e);
        StringBuilder sb3 = new StringBuilder(strValueOf3.length() + C0002c.m9c(11, string));
        sb3.append(string);
        sb3.append("function=[");
        sb3.append(strValueOf3);
        sb3.append("]");
        return sb3.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC8297q<? extends I> interfaceFutureC8297q = this.f28828h;
        InterfaceC6463e interfaceC6463e = this.f28829j;
        if (((this.f28798a instanceof AbstractC8282b.b) | (interfaceFutureC8297q == null)) || (interfaceC6463e == 0)) {
            return;
        }
        this.f28828h = null;
        if (interfaceFutureC8297q.isCancelled()) {
            m10835n(interfaceFutureC8297q);
            return;
        }
        try {
            try {
                Object objApply = interfaceC6463e.apply(C8293m.m10848i1(interfaceFutureC8297q));
                this.f28829j = null;
                ((a) this).m10833l(objApply);
            } catch (Throwable th2) {
                try {
                    m10834m(th2);
                } finally {
                    this.f28829j = null;
                }
            }
        } catch (Error e10) {
            m10834m(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e11) {
            m10834m(e11);
        } catch (ExecutionException e12) {
            m10834m(e12.getCause());
        }
    }
}
