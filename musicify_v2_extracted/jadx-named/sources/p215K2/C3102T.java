package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p195J3.C2456G;
import p234L0.C3408a;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3102T<T> implements InterfaceC3132l0<T> {

    /* JADX INFO: renamed from: a */
    public final File f10070a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3116d0<T> f10071b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3107Y f10072c;

    /* JADX INFO: renamed from: d */
    public final C3098O f10073d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f10074e;

    /* JADX INFO: renamed from: f */
    public final C8348c f10075f;

    public C3102T(File file, InterfaceC3116d0 serializer, InterfaceC3107Y coordinator, C3098O c3098o) {
        C19981l.m26525g(serializer, "serializer");
        C19981l.m26525g(coordinator, "coordinator");
        this.f10070a = file;
        this.f10071b = serializer;
        this.f10072c = coordinator;
        this.f10073d = c3098o;
        this.f10074e = new AtomicBoolean(false);
        this.f10075f = C8349d.m10877a();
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
    @Override // p215K2.InterfaceC3132l0
    /* JADX INFO: renamed from: a */
    public final Object mo4904a(C3093J c3093j, AbstractC18775c abstractC18775c) throws Throwable {
        C3101S c3101s;
        ?? file;
        InterfaceC8346a interfaceC8346a;
        InterfaceC21237p interfaceC21237p;
        C3104V c3104v;
        Throwable th2;
        C3104V c3104v2;
        C3102T<T> c3102t;
        InterfaceC8346a interfaceC8346a2;
        ?? r12;
        boolean z10 = false;
        if (abstractC18775c instanceof C3101S) {
            c3101s = (C3101S) abstractC18775c;
            int i10 = c3101s.f10069g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3101s.f10069g = i10 - Integer.MIN_VALUE;
            } else {
                c3101s = new C3101S(this, abstractC18775c);
            }
        } else {
            c3101s = new C3101S(this, abstractC18775c);
        }
        ?? r13 = c3101s.f10067e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3101s.f10069g;
        try {
            try {
                try {
                    try {
                        try {
                            if (i11 == 0) {
                                C8541r.m11034b(r13);
                                if (this.f10074e.get()) {
                                    throw new IllegalStateException("StorageConnection has already been disposed.");
                                }
                                File file2 = this.f10070a;
                                File parentFile = file2.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        throw new IOException(C2456G.m3868b(file2, "Unable to create parent directories of "));
                                    }
                                }
                                c3101s.f10063a = this;
                                c3101s.f10064b = c3093j;
                                interfaceC8346a = this.f10075f;
                                c3101s.f10065c = interfaceC8346a;
                                c3101s.f10069g = 1;
                                interfaceC21237p = c3093j;
                                if (interfaceC8346a.mo10873a(c3101s) != enumC18475a) {
                                }
                                return enumC18475a;
                            }
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c3104v2 = c3101s.f10066d;
                                File file3 = (File) c3101s.f10065c;
                                interfaceC8346a2 = (InterfaceC8346a) c3101s.f10064b;
                                c3102t = c3101s.f10063a;
                                try {
                                    C8541r.m11034b(r13);
                                    r12 = file3;
                                    Unit unit = Unit.f64582a;
                                    try {
                                        c3104v2.close();
                                        th = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r12.exists()) {
                                        try {
                                            Files.move(r12.toPath(), c3102t.f10070a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                            z10 = true;
                                        } catch (IOException unused) {
                                        }
                                        if (!z10) {
                                            throw new IOException("Unable to rename " + r12 + " to " + c3102t.f10070a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    Unit unit2 = Unit.f64582a;
                                    interfaceC8346a2.mo10874b(null);
                                    return Unit.f64582a;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    try {
                                        c3104v2.close();
                                    } catch (Throwable th5) {
                                        C3408a.m5302g(th2, th5);
                                    }
                                    throw th2;
                                }
                            }
                            InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c3101s.f10065c;
                            InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) c3101s.f10064b;
                            C3102T<T> c3102t2 = c3101s.f10063a;
                            C8541r.m11034b(r13);
                            interfaceC8346a = interfaceC8346a3;
                            this = c3102t2;
                            interfaceC21237p = interfaceC21237p2;
                            c3101s.f10063a = this;
                            c3101s.f10064b = interfaceC8346a;
                            c3101s.f10065c = file;
                            c3101s.f10066d = c3104v;
                            c3101s.f10069g = 2;
                            if (interfaceC21237p.invoke(c3104v, c3101s) != enumC18475a) {
                                c3102t = this;
                                interfaceC8346a2 = interfaceC8346a;
                                r12 = file;
                                c3104v2 = c3104v;
                                Unit unit3 = Unit.f64582a;
                                c3104v2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r12.exists()) {
                                    Files.move(r12.toPath(), c3102t.f10070a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    z10 = true;
                                    if (!z10) {
                                        throw new IOException("Unable to rename " + r12 + " to " + c3102t.f10070a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                Unit unit4 = Unit.f64582a;
                                interfaceC8346a2.mo10874b(null);
                                return Unit.f64582a;
                            }
                            return enumC18475a;
                        } catch (Throwable th6) {
                            th2 = th6;
                            c3104v2 = c3104v;
                            c3104v2.close();
                            throw th2;
                        }
                        InterfaceC3116d0<T> serializer = this.f10071b;
                        C19981l.m26525g(serializer, "serializer");
                        c3104v = new C3104V(file, serializer);
                    } catch (IOException e10) {
                        e = e10;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(this.f10070a.getAbsolutePath() + ".tmp");
                } catch (Throwable th7) {
                    th = th7;
                    r13.mo10874b(null);
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                r13 = enumC18475a;
                r13.mo10874b(null);
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            file = c3093j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:57:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p215K2.InterfaceC3132l0
    /* JADX INFO: renamed from: b */
    public final Object mo4905b(C3134m0 c3134m0, AbstractC18775c abstractC18775c) throws Throwable {
        C3100Q c3100q;
        boolean zM10876f;
        Throwable th2;
        C3096M c3096m;
        C3102T<T> c3102t;
        boolean z10;
        if (abstractC18775c instanceof C3100Q) {
            c3100q = (C3100Q) abstractC18775c;
            int i10 = c3100q.f10062f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3100q.f10062f = i10 - Integer.MIN_VALUE;
            } else {
                c3100q = new C3100Q(this, abstractC18775c);
            }
        } else {
            c3100q = new C3100Q(this, abstractC18775c);
        }
        Object obj = c3100q.f10060d;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3100q.f10062f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (this.f10074e.get()) {
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            zM10876f = this.f10075f.m10876f();
            try {
                C3096M c3096m2 = new C3096M(this.f10070a, this.f10071b);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zM10876f);
                    c3100q.f10057a = this;
                    c3100q.f10058b = c3096m2;
                    c3100q.f10059c = zM10876f;
                    c3100q.f10062f = 1;
                    Object objInvoke = c3134m0.invoke(c3096m2, boolValueOf, c3100q);
                    if (objInvoke == obj2) {
                        return obj2;
                    }
                    c3102t = this;
                    z10 = zM10876f;
                    obj = objInvoke;
                    c3096m = c3096m2;
                    c3096m.close();
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                    if (z10) {
                        c3102t.f10075f.mo10874b(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    c3096m = c3096m2;
                    c3096m.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c3100q.f10059c;
            c3096m = c3100q.f10058b;
            c3102t = c3100q.f10057a;
            try {
                C8541r.m11034b(obj);
                try {
                    c3096m.close();
                    th = null;
                } catch (Throwable th5) {
                    th = th5;
                }
                if (th != null) {
                    if (z10) {
                        c3102t.f10075f.mo10874b(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    zM10876f = z10;
                    this = c3102t;
                }
            } catch (Throwable th7) {
                zM10876f = z10;
                this = c3102t;
                th2 = th7;
                try {
                    c3096m.close();
                    throw th2;
                } catch (Throwable th8) {
                    C3408a.m5302g(th2, th8);
                    throw th2;
                }
            }
        }
        if (zM10876f) {
            this.f10075f.mo10874b(null);
        }
        throw th;
    }

    @Override // p215K2.InterfaceC3109a
    public final void close() {
        this.f10074e.set(true);
        this.f10073d.invoke();
    }

    @Override // p215K2.InterfaceC3132l0
    /* JADX INFO: renamed from: e */
    public final InterfaceC3107Y mo4906e() {
        return this.f10072c;
    }
}
