package vg;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import p082Dg.C0864h;
import sg.C23199c;

/* JADX INFO: renamed from: vg.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23766D implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final C23795n f79514a;

    /* JADX INFO: renamed from: b */
    public final C0864h f79515b;

    /* JADX INFO: renamed from: c */
    public final Thread.UncaughtExceptionHandler f79516c;

    /* JADX INFO: renamed from: d */
    public final C23199c f79517d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f79518e = new AtomicBoolean(false);

    public C23766D(C23795n c23795n, C0864h c0864h, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C23199c c23199c) {
        this.f79514a = c23795n;
        this.f79515b = c0864h;
        this.f79516c = uncaughtExceptionHandler;
        this.f79517d = c23199c;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        AtomicBoolean atomicBoolean = this.f79518e;
        atomicBoolean.set(true);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f79516c;
        if (thread == null || th2 == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
        } else {
            try {
                if (this.f79517d.mo2462b()) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    Log.isLoggable("FirebaseCrashlytics", 3);
                } else {
                    this.f79514a.m30160a(this.f79515b, thread, th2);
                }
            } catch (Exception unused) {
            } finally {
                if (uncaughtExceptionHandler != null) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                } else {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    System.exit(1);
                }
                atomicBoolean.set(false);
            }
        }
    }
}
