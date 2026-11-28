package K2;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T<T> implements l0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f9958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0<T> f9959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y f9960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f9961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f9962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Zj.c f9963f;

    public T(File file, d0 serializer, Y coordinator, O o10) {
        kotlin.jvm.internal.l.g(serializer, "serializer");
        kotlin.jvm.internal.l.g(coordinator, "coordinator");
        this.f9958a = file;
        this.f9959b = serializer;
        this.f9960c = coordinator;
        this.f9961d = o10;
        this.f9962e = new AtomicBoolean(false);
        this.f9963f = Zj.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00db A[Catch: all -> 0x011c, IOException -> 0x011e, TRY_ENTER, TryCatch #6 {all -> 0x011c, blocks: (B:43:0x00db, B:45:0x00e1, B:46:0x00e3, B:51:0x00fb, B:52:0x011b, B:57:0x0122, B:60:0x012a, B:67:0x0138, B:66:0x0135), top: B:86:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1 A[Catch: all -> 0x011c, IOException -> 0x011e, TRY_LEAVE, TryCatch #6 {all -> 0x011c, blocks: (B:43:0x00db, B:45:0x00e1, B:46:0x00e3, B:51:0x00fb, B:52:0x011b, B:57:0x0122, B:60:0x012a, B:67:0x0138, B:66:0x0135), top: B:86:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb A[Catch: all -> 0x011c, IOException -> 0x011e, TRY_ENTER, TryCatch #6 {all -> 0x011c, blocks: (B:43:0x00db, B:45:0x00e1, B:46:0x00e3, B:51:0x00fb, B:52:0x011b, B:57:0x0122, B:60:0x012a, B:67:0x0138, B:66:0x0135), top: B:86:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x012a A[Catch: all -> 0x011c, IOException -> 0x011e, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x011c, blocks: (B:43:0x00db, B:45:0x00e1, B:46:0x00e3, B:51:0x00fb, B:52:0x011b, B:57:0x0122, B:60:0x012a, B:67:0x0138, B:66:0x0135), top: B:86:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00fb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.File, java.lang.Object] */
    @Override // K2.l0
    public final Object a(J j10, p150gi.c cVar) throws Throwable {
        S s10;
        ?? file;
        Zj.a aVar;
        p308oi.p pVar;
        V v9;
        Throwable th2;
        V v10;
        T<T> t9;
        Zj.a aVar2;
        ?? r12;
        boolean z10 = false;
        if (cVar instanceof S) {
            s10 = (S) cVar;
            int i10 = s10.f9957g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                s10.f9957g = i10 - Integer.MIN_VALUE;
            } else {
                s10 = new S(this, cVar);
            }
        } else {
            s10 = new S(this, cVar);
        }
        ?? r13 = s10.f9955e;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = s10.f9957g;
        try {
            try {
                try {
                    try {
                        try {
                            if (i11 == 0) {
                                p020ai.r.b(r13);
                                if (this.f9962e.get()) {
                                    throw new IllegalStateException("StorageConnection has already been disposed.");
                                }
                                File file2 = this.f9958a;
                                File parentFile = file2.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        throw new IOException(J3.G.b(file2, "Unable to create parent directories of "));
                                    }
                                }
                                s10.f9951a = this;
                                s10.f9952b = j10;
                                aVar = this.f9963f;
                                s10.f9953c = aVar;
                                s10.f9957g = 1;
                                pVar = j10;
                                if (aVar.a(s10) != aVar3) {
                                }
                                return aVar3;
                            }
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                v10 = s10.f9954d;
                                File file3 = (File) s10.f9953c;
                                aVar2 = (Zj.a) s10.f9952b;
                                t9 = s10.f9951a;
                                try {
                                    p020ai.r.b(r13);
                                    r12 = file3;
                                    Unit unit = Unit.f62964a;
                                    try {
                                        v10.close();
                                        th = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r12.exists()) {
                                        try {
                                            Files.move(r12.toPath(), t9.f9958a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                            z10 = true;
                                        } catch (IOException unused) {
                                        }
                                        if (!z10) {
                                            throw new IOException("Unable to rename " + r12 + " to " + t9.f9958a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    Unit unit2 = Unit.f62964a;
                                    aVar2.b(null);
                                    return Unit.f62964a;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    try {
                                        v10.close();
                                    } catch (Throwable th5) {
                                        L0.a.g(th2, th5);
                                    }
                                    throw th2;
                                }
                            }
                            Zj.a aVar4 = (Zj.a) s10.f9953c;
                            p308oi.p pVar2 = (p308oi.p) s10.f9952b;
                            T<T> t10 = s10.f9951a;
                            p020ai.r.b(r13);
                            aVar = aVar4;
                            this = t10;
                            pVar = pVar2;
                            s10.f9951a = this;
                            s10.f9952b = aVar;
                            s10.f9953c = file;
                            s10.f9954d = v9;
                            s10.f9957g = 2;
                            if (pVar.invoke(v9, s10) != aVar3) {
                                t9 = this;
                                aVar2 = aVar;
                                r12 = file;
                                v10 = v9;
                                Unit unit3 = Unit.f62964a;
                                v10.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r12.exists()) {
                                    Files.move(r12.toPath(), t9.f9958a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    z10 = true;
                                    if (!z10) {
                                        throw new IOException("Unable to rename " + r12 + " to " + t9.f9958a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                Unit unit4 = Unit.f62964a;
                                aVar2.b(null);
                                return Unit.f62964a;
                            }
                            return aVar3;
                        } catch (Throwable th6) {
                            th2 = th6;
                            v10 = v9;
                            v10.close();
                            throw th2;
                        }
                        d0<T> serializer = this.f9959b;
                        kotlin.jvm.internal.l.g(serializer, "serializer");
                        v9 = new V(file, serializer);
                    } catch (IOException e10) {
                        e = e10;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(this.f9958a.getAbsolutePath() + ".tmp");
                } catch (Throwable th7) {
                    th = th7;
                    r13.b(null);
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                r13 = aVar3;
                r13.b(null);
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            file = j10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:57:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.l0
    public final Object b(m0 m0Var, p150gi.c cVar) throws Throwable {
        Q q2;
        boolean zF;
        Throwable th2;
        M m10;
        T<T> t9;
        boolean z10;
        if (cVar instanceof Q) {
            q2 = (Q) cVar;
            int i10 = q2.f9950f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                q2.f9950f = i10 - Integer.MIN_VALUE;
            } else {
                q2 = new Q(this, cVar);
            }
        } else {
            q2 = new Q(this, cVar);
        }
        Object obj = q2.f9948d;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = q2.f9950f;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (this.f9962e.get()) {
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            zF = this.f9963f.f();
            try {
                M m11 = new M(this.f9958a, this.f9959b);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zF);
                    q2.f9945a = this;
                    q2.f9946b = m11;
                    q2.f9947c = zF;
                    q2.f9950f = 1;
                    Object objInvoke = m0Var.invoke(m11, boolValueOf, q2);
                    if (objInvoke == obj2) {
                        return obj2;
                    }
                    t9 = this;
                    z10 = zF;
                    obj = objInvoke;
                    m10 = m11;
                    m10.close();
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                    if (z10) {
                        t9.f9963f.b(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    m10 = m11;
                    m10.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = q2.f9947c;
            m10 = q2.f9946b;
            t9 = q2.f9945a;
            try {
                p020ai.r.b(obj);
                try {
                    m10.close();
                    th = null;
                } catch (Throwable th5) {
                    th = th5;
                }
                if (th != null) {
                    if (z10) {
                        t9.f9963f.b(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    zF = z10;
                    this = t9;
                }
            } catch (Throwable th7) {
                zF = z10;
                this = t9;
                th2 = th7;
                try {
                    m10.close();
                    throw th2;
                } catch (Throwable th8) {
                    L0.a.g(th2, th8);
                    throw th2;
                }
            }
        }
        if (zF) {
            this.f9963f.b(null);
        }
        throw th;
    }

    @Override // K2.InterfaceC1573a
    public final void close() {
        this.f9962e.set(true);
        this.f9961d.invoke();
    }

    @Override // K2.l0
    public final Y e() {
        return this.f9960c;
    }
}
