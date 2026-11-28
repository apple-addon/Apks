package p533Zf;

import java.lang.Throwable;
import java.util.concurrent.ExecutionException;
import p000A.C0002c;
import p195J3.C2446B;
import p413Tf.InterfaceC6463e;

/* JADX INFO: renamed from: Zf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC8281a<V, X extends Throwable, F, T> extends AbstractC8289i.a<V> implements Runnable {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f28790l = 0;

    /* JADX INFO: renamed from: h */
    public AbstractRunnableC8286f.a f28791h;

    /* JADX INFO: renamed from: j */
    public Class<X> f28792j;

    /* JADX INFO: renamed from: k */
    public InterfaceC6463e f28793k;

    /* JADX INFO: renamed from: Zf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V, X extends Throwable> extends AbstractRunnableC8281a<V, X, InterfaceC6463e<? super X, ? extends V>, V> {
    }

    @Override // p533Zf.AbstractC8282b
    /* JADX INFO: renamed from: c */
    public final void mo10822c() {
        AbstractRunnableC8286f.a aVar = this.f28791h;
        boolean z10 = false;
        if ((aVar != null) & (this.f28798a instanceof AbstractC8282b.b)) {
            Object obj = this.f28798a;
            if ((obj instanceof AbstractC8282b.b) && ((AbstractC8282b.b) obj).f28803a) {
                z10 = true;
            }
            aVar.cancel(z10);
        }
        this.f28791h = null;
        this.f28792j = null;
        this.f28793k = null;
    }

    @Override // p533Zf.AbstractC8282b
    /* JADX INFO: renamed from: j */
    public final String mo10823j() {
        String string;
        AbstractRunnableC8286f.a aVar = this.f28791h;
        Class<X> cls = this.f28792j;
        InterfaceC6463e interfaceC6463e = this.f28793k;
        String strMo10823j = super.mo10823j();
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
        if (cls == null || interfaceC6463e == null) {
            if (strMo10823j == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strMo10823j.length() != 0 ? strValueOf2.concat(strMo10823j) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(interfaceC6463e);
        StringBuilder sb3 = new StringBuilder(strValueOf4.length() + strValueOf3.length() + C0002c.m9c(29, string));
        sb3.append(string);
        sb3.append("exceptionType=[");
        sb3.append(strValueOf3);
        sb3.append("], fallback=[");
        return C2446B.m3847a(sb3, strValueOf4, "]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [Tf.e, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable th2;
        AbstractRunnableC8286f.a aVar = this.f28791h;
        Class<X> cls = this.f28792j;
        InterfaceC6463e interfaceC6463e = this.f28793k;
        if (((interfaceC6463e == null) || ((aVar == null) | (cls == null))) || (this.f28798a instanceof AbstractC8282b.b)) {
            return;
        }
        ?? r10 = (Class<X>) null;
        this.f28791h = null;
        if (aVar != null) {
            try {
                th2 = aVar.mo10829a();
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
        Object objM10848i1 = th2 == null ? C8293m.m10848i1(aVar) : null;
        if (th2 == null) {
            m10833l(objM10848i1);
            return;
        }
        if (!cls.isInstance(th2)) {
            m10835n(aVar);
            return;
        }
        try {
            Object objApply = interfaceC6463e.apply(th2);
            this.f28792j = null;
            this.f28793k = null;
            ((a) this).m10833l(objApply);
        } catch (Throwable th4) {
            try {
                m10834m(th4);
            } finally {
                this.f28792j = null;
                this.f28793k = null;
            }
        }
    }
}
