package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;

/* JADX INFO: renamed from: K2.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C3096M<T> implements InterfaceC3112b0<T> {

    /* JADX INFO: renamed from: a */
    public final File f10046a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3116d0<T> f10047b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f10048c;

    public C3096M(File file, InterfaceC3116d0<T> serializer) {
        C19981l.m26525g(serializer, "serializer");
        this.f10046a = file;
        this.f10047b = serializer;
        this.f10048c = new AtomicBoolean(false);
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
    /* JADX INFO: renamed from: f */
    public static Object m4902f(C3096M c3096m, AbstractC18775c abstractC18775c) {
        C3095L c3095l;
        Throwable th2;
        Closeable closeable;
        FileInputStream fileInputStream;
        Throwable th3;
        if (abstractC18775c instanceof C3095L) {
            c3095l = (C3095L) abstractC18775c;
            int i10 = c3095l.f10045e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3095l.f10045e = i10 - Integer.MIN_VALUE;
            } else {
                c3095l = new C3095L(c3096m, abstractC18775c);
            }
        } else {
            c3095l = new C3095L(c3096m, abstractC18775c);
        }
        Object obj = c3095l.f10043c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c3095l.f10045e;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    fileInputStream = c3095l.f10042b;
                    r10 = (C3096M) c3095l.f10041a;
                    try {
                        C8541r.m11034b(obj);
                        C0354c.m563g(fileInputStream, null);
                        return obj;
                    } catch (Throwable th4) {
                        th3 = th4;
                        try {
                            throw th3;
                        } catch (Throwable th5) {
                            C0354c.m563g(fileInputStream, th3);
                            throw th5;
                        }
                    }
                }
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) c3095l.f10041a;
                try {
                    C8541r.m11034b(obj);
                    C0354c.m563g(closeable, null);
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    try {
                        throw th2;
                    } catch (Throwable th7) {
                        C0354c.m563g(closeable, th2);
                        throw th7;
                    }
                }
            }
            C8541r.m11034b(obj);
            if (c3096m.f10048c.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(c3096m.f10046a);
                try {
                    InterfaceC3116d0<T> interfaceC3116d0 = c3096m.f10047b;
                    c3095l.f10041a = c3096m;
                    c3095l.f10042b = fileInputStream2;
                    c3095l.f10045e = 1;
                    Object objMo4916c = interfaceC3116d0.mo4916c(fileInputStream2);
                    if (objMo4916c != enumC18475a) {
                        fileInputStream = fileInputStream2;
                        obj = objMo4916c;
                        C0354c.m563g(fileInputStream, null);
                        return obj;
                    }
                    return enumC18475a;
                } catch (Throwable th8) {
                    r10 = c3096m;
                    fileInputStream = fileInputStream2;
                    th3 = th8;
                    throw th3;
                }
            } catch (FileNotFoundException unused) {
                boolean zExists = c3096m.f10046a.exists();
                InterfaceC3116d0<T> interfaceC3116d1 = c3096m.f10047b;
                if (!zExists) {
                    return interfaceC3116d1.mo4915b();
                }
                FileInputStream fileInputStream3 = new FileInputStream(c3096m.f10046a);
                try {
                    c3095l.f10041a = fileInputStream3;
                    c3095l.f10042b = null;
                    c3095l.f10045e = 2;
                    Object objMo4916c2 = interfaceC3116d1.mo4916c(fileInputStream3);
                    if (objMo4916c2 != enumC18475a) {
                        obj = objMo4916c2;
                        closeable = fileInputStream3;
                        C0354c.m563g(closeable, null);
                        return obj;
                    }
                } catch (Throwable th9) {
                    th2 = th9;
                    closeable = fileInputStream3;
                    throw th2;
                }
            }
        } catch (FileNotFoundException unused2) {
            c3096m = r10;
        }
    }

    @Override // p215K2.InterfaceC3109a
    public final void close() {
        this.f10048c.set(true);
    }

    @Override // p215K2.InterfaceC3112b0
    /* JADX INFO: renamed from: d */
    public final Object mo4903d(C3134m0 c3134m0) {
        return m4902f(this, c3134m0);
    }
}
