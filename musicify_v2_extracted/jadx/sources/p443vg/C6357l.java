package p443vg;

import Bg.g;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p019ah.c;

/* JADX INFO: renamed from: vg.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6357l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f77823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6356k f77824b;

    public C6357l(E e10, g gVar) {
        this.f77823a = e10;
        this.f77824b = new C6356k(gVar);
    }

    @Override // p019ah.c
    public final boolean a() {
        return this.f77823a.b();
    }

    @Override // p019ah.c
    public final c.a b() {
        return c.a.CRASHLYTICS;
    }

    @Override // p019ah.c
    public final void c(c.b bVar) {
        Objects.toString(bVar);
        Log.isLoggable("FirebaseCrashlytics", 3);
        C6356k c6356k = this.f77824b;
        String str = bVar.f29088a;
        synchronized (c6356k) {
            if (!Objects.equals(c6356k.f77822c, str)) {
                g gVar = c6356k.f77820a;
                String str2 = c6356k.f77821b;
                if (str2 != null) {
                    try {
                        gVar.c(str2, "aqs.".concat(str)).createNewFile();
                    } catch (IOException unused) {
                    }
                }
                c6356k.f77822c = str;
            }
        }
    }

    public final String d(String str) {
        C6356k c6356k = this.f77824b;
        synchronized (c6356k) {
            if (Objects.equals(c6356k.f77821b, str)) {
                return c6356k.f77822c;
            }
            g gVar = c6356k.f77820a;
            C6354i c6354i = C6356k.f77818d;
            File file = new File(gVar.f1437d, str);
            file.mkdirs();
            List listF = g.f(file.listFiles(c6354i));
            return listF.isEmpty() ? null : ((File) Collections.min(listF, C6356k.f77819e)).getName().substring(4);
        }
    }

    public final void e(String str) {
        C6356k c6356k = this.f77824b;
        synchronized (c6356k) {
            if (!Objects.equals(c6356k.f77821b, str)) {
                g gVar = c6356k.f77820a;
                String str2 = c6356k.f77822c;
                if (str != null && str2 != null) {
                    try {
                        gVar.c(str, "aqs.".concat(str2)).createNewFile();
                    } catch (IOException unused) {
                    }
                }
                c6356k.f77821b = str;
            }
        }
    }
}
