package p443vg;

import Dg.h;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import p385sg.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6359n f77752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f77753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f77754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f77755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f77756e = new AtomicBoolean(false);

    public D(C6359n c6359n, h hVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, c cVar) {
        this.f77752a = c6359n;
        this.f77753b = hVar;
        this.f77754c = uncaughtExceptionHandler;
        this.f77755d = cVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        AtomicBoolean atomicBoolean = this.f77756e;
        atomicBoolean.set(true);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f77754c;
        if (thread == null || th2 == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
        } else {
            try {
                if (this.f77755d.b()) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    Log.isLoggable("FirebaseCrashlytics", 3);
                } else {
                    this.f77752a.a(this.f77753b, thread, th2);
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
