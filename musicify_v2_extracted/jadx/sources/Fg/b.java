package Fg;

import Bg.g;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import p501yg.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p385sg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f4410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4412c;

    public b(a aVar, boolean z10) {
        this.f4410a = aVar;
        this.f4411b = z10;
    }

    @Override // p385sg.a
    public final p385sg.e a(String str) {
        return new e(this.f4410a.b(str));
    }

    @Override // p385sg.a
    public final boolean b() {
        String str = this.f4412c;
        return str != null && d(str);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.firebase.crashlytics.ndk.b] */
    @Override // p385sg.a
    public final synchronized void c(final String str, final long j10, final B b10) throws Throwable {
        try {
            try {
                this.f4412c = str;
                ?? r10 = new Object() { // from class: com.google.firebase.crashlytics.ndk.b
                    public final void a() throws Throwable {
                        long j11 = j10;
                        B b11 = b10;
                        Fg.b bVar = this.f55559a;
                        bVar.getClass();
                        Log.isLoggable("FirebaseCrashlytics", 3);
                        Fg.a aVar = bVar.f4410a;
                        g gVar = aVar.f4409c;
                        String str2 = str;
                        try {
                            String canonicalPath = gVar.b(str2).getCanonicalPath();
                            if (((JniNativeApi) aVar.f4408b).b(aVar.f4407a.getAssets(), canonicalPath)) {
                                aVar.d(j11, str2);
                                aVar.e(str2, b11.f85266a);
                                aVar.h(str2, b11.f85267b);
                                aVar.f(str2, b11.f85268c);
                            }
                        } catch (IOException unused) {
                        }
                    }
                };
                if (this.f4411b) {
                    r10.a();
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Override // p385sg.a
    public final boolean d(String str) {
        d.b bVar = this.f4410a.b(str).f4413a;
        if (bVar == null) {
            return false;
        }
        File file = bVar.f4425a;
        return (file != null && file.exists()) || bVar.f4426b != null;
    }
}
