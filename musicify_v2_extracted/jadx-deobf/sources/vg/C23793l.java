package vg;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p038Bg.C0402g;
import p551ah.InterfaceC8517c;

/* JADX INFO: renamed from: vg.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23793l implements InterfaceC8517c {

    /* JADX INFO: renamed from: a */
    public final C23767E f79585a;

    /* JADX INFO: renamed from: b */
    public final C23792k f79586b;

    public C23793l(C23767E c23767e, C0402g c0402g) {
        this.f79585a = c23767e;
        this.f79586b = new C23792k(c0402g);
    }

    @Override // p551ah.InterfaceC8517c
    /* JADX INFO: renamed from: a */
    public final boolean mo11026a() {
        return this.f79585a.m30127b();
    }

    @Override // p551ah.InterfaceC8517c
    /* JADX INFO: renamed from: b */
    public final InterfaceC8517c.a mo11027b() {
        return InterfaceC8517c.a.CRASHLYTICS;
    }

    @Override // p551ah.InterfaceC8517c
    /* JADX INFO: renamed from: c */
    public final void mo11028c(InterfaceC8517c.b bVar) {
        Objects.toString(bVar);
        Log.isLoggable("FirebaseCrashlytics", 3);
        C23792k c23792k = this.f79586b;
        String str = bVar.f29502a;
        synchronized (c23792k) {
            if (!Objects.equals(c23792k.f79584c, str)) {
                C0402g c0402g = c23792k.f79582a;
                String str2 = c23792k.f79583b;
                if (str2 != null) {
                    try {
                        c0402g.m717c(str2, "aqs.".concat(str)).createNewFile();
                    } catch (IOException unused) {
                    }
                }
                c23792k.f79584c = str;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m30158d(String str) {
        C23792k c23792k = this.f79586b;
        synchronized (c23792k) {
            if (Objects.equals(c23792k.f79583b, str)) {
                return c23792k.f79584c;
            }
            C0402g c0402g = c23792k.f79582a;
            C23790i c23790i = C23792k.f79580d;
            File file = new File(c0402g.f1425d, str);
            file.mkdirs();
            List listM714f = C0402g.m714f(file.listFiles(c23790i));
            return listM714f.isEmpty() ? null : ((File) Collections.min(listM714f, C23792k.f79581e)).getName().substring(4);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m30159e(String str) {
        C23792k c23792k = this.f79586b;
        synchronized (c23792k) {
            if (!Objects.equals(c23792k.f79583b, str)) {
                C0402g c0402g = c23792k.f79582a;
                String str2 = c23792k.f79584c;
                if (str != null && str2 != null) {
                    try {
                        c0402g.m717c(str, "aqs.".concat(str2)).createNewFile();
                    } catch (IOException unused) {
                    }
                }
                c23792k.f79583b = str;
            }
        }
    }
}
