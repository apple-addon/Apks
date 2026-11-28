package p125Fg;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p038Bg.C0402g;
import p125Fg.C1429a;
import p125Fg.C1430b;
import p978yg.C25399B;
import sg.InterfaceC23197a;
import sg.InterfaceC23201e;

/* JADX INFO: renamed from: Fg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1430b implements InterfaceC23197a {

    /* JADX INFO: renamed from: a */
    public final C1429a f4430a;

    /* JADX INFO: renamed from: b */
    public final boolean f4431b;

    /* JADX INFO: renamed from: c */
    public String f4432c;

    public C1430b(C1429a c1429a, boolean z10) {
        this.f4430a = c1429a;
        this.f4431b = z10;
    }

    @Override // sg.InterfaceC23197a
    /* JADX INFO: renamed from: a */
    public final InterfaceC23201e mo2461a(String str) {
        return new C1433e(this.f4430a.m2456b(str));
    }

    @Override // sg.InterfaceC23197a
    /* JADX INFO: renamed from: b */
    public final boolean mo2462b() {
        String str = this.f4432c;
        return str != null && mo2464d(str);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.firebase.crashlytics.ndk.b] */
    @Override // sg.InterfaceC23197a
    /* JADX INFO: renamed from: c */
    public final synchronized void mo2463c(final String str, final long j10, final C25399B c25399b) throws Throwable {
        try {
            try {
                this.f4432c = str;
                ?? r10 = new Object() { // from class: com.google.firebase.crashlytics.ndk.b
                    /* JADX INFO: renamed from: a */
                    public final void m23025a() throws Throwable {
                        long j11 = j10;
                        C25399B c25399b2 = c25399b;
                        C1430b c1430b = this.f57033a;
                        c1430b.getClass();
                        Log.isLoggable("FirebaseCrashlytics", 3);
                        C1429a c1429a = c1430b.f4430a;
                        C0402g c0402g = c1429a.f4429c;
                        String str2 = str;
                        try {
                            String canonicalPath = c0402g.m716b(str2).getCanonicalPath();
                            if (((JniNativeApi) c1429a.f4428b).m23024b(c1429a.f4427a.getAssets(), canonicalPath)) {
                                c1429a.m2457d(j11, str2);
                                c1429a.m2458e(str2, c25399b2.f87161a);
                                c1429a.m2460h(str2, c25399b2.f87162b);
                                c1429a.m2459f(str2, c25399b2.f87163c);
                            }
                        } catch (IOException unused) {
                        }
                    }
                };
                if (this.f4431b) {
                    r10.m23025a();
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

    @Override // sg.InterfaceC23197a
    /* JADX INFO: renamed from: d */
    public final boolean mo2464d(String str) {
        C1432d.b bVar = this.f4430a.m2456b(str).f4433a;
        if (bVar == null) {
            return false;
        }
        File file = bVar.f4445a;
        return (file != null && file.exists()) || bVar.f4446b != null;
    }
}
