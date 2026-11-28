package K2;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class M<T> implements b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f9934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0<T> f9935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f9936c;

    public M(File file, d0<T> serializer) {
        kotlin.jvm.internal.l.g(serializer, "serializer");
        this.f9934a = file;
        this.f9935b = serializer;
        this.f9936c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [K2.M] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [K2.M, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [K2.M] */
    public static Object f(M m10, p150gi.c cVar) {
        L l;
        Throwable th2;
        Closeable closeable;
        FileInputStream fileInputStream;
        Throwable th3;
        if (cVar instanceof L) {
            l = (L) cVar;
            int i10 = l.f9933e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                l.f9933e = i10 - Integer.MIN_VALUE;
            } else {
                l = new L(m10, cVar);
            }
        } else {
            l = new L(m10, cVar);
        }
        Object obj = l.f9931c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        ?? r10 = l.f9933e;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    fileInputStream = l.f9930b;
                    r10 = (M) l.f9929a;
                    try {
                        p020ai.r.b(obj);
                        Bd.c.g(fileInputStream, null);
                        return obj;
                    } catch (Throwable th4) {
                        th3 = th4;
                        try {
                            throw th3;
                        } catch (Throwable th5) {
                            Bd.c.g(fileInputStream, th3);
                            throw th5;
                        }
                    }
                }
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) l.f9929a;
                try {
                    p020ai.r.b(obj);
                    Bd.c.g(closeable, null);
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    try {
                        throw th2;
                    } catch (Throwable th7) {
                        Bd.c.g(closeable, th2);
                        throw th7;
                    }
                }
            }
            p020ai.r.b(obj);
            if (m10.f9936c.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(m10.f9934a);
                try {
                    d0<T> d0Var = m10.f9935b;
                    l.f9929a = m10;
                    l.f9930b = fileInputStream2;
                    l.f9933e = 1;
                    Object objC = d0Var.c(fileInputStream2);
                    if (objC != aVar) {
                        fileInputStream = fileInputStream2;
                        obj = objC;
                        Bd.c.g(fileInputStream, null);
                        return obj;
                    }
                    return aVar;
                } catch (Throwable th8) {
                    r10 = m10;
                    fileInputStream = fileInputStream2;
                    th3 = th8;
                    throw th3;
                }
            } catch (FileNotFoundException unused) {
                boolean zExists = m10.f9934a.exists();
                d0<T> d0Var2 = m10.f9935b;
                if (!zExists) {
                    return d0Var2.b();
                }
                FileInputStream fileInputStream3 = new FileInputStream(m10.f9934a);
                try {
                    l.f9929a = fileInputStream3;
                    l.f9930b = null;
                    l.f9933e = 2;
                    Object objC2 = d0Var2.c(fileInputStream3);
                    if (objC2 != aVar) {
                        obj = objC2;
                        closeable = fileInputStream3;
                        Bd.c.g(closeable, null);
                        return obj;
                    }
                } catch (Throwable th9) {
                    th2 = th9;
                    closeable = fileInputStream3;
                    throw th2;
                }
            }
        } catch (FileNotFoundException unused2) {
            m10 = r10;
        }
    }

    @Override // K2.InterfaceC1573a
    public final void close() {
        this.f9936c.set(true);
    }

    @Override // K2.b0
    public final Object d(m0 m0Var) {
        return f(this, m0Var);
    }
}
