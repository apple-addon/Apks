package Bg;

import Dg.h;
import F9.j;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import p443vg.C6357l;
import p501yg.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f1424e = Charset.forName(C.UTF8_NAME);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1425f = 15;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p521zg.a f1426g = new p521zg.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f1427h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f1428i = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f1429a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f1430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f1431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C6357l f1432d;

    public e(g gVar, h hVar, C6357l c6357l) {
        this.f1430b = gVar;
        this.f1431c = hVar;
        this.f1432d = c6357l;
    }

    public static void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String e(File file) throws IOException {
        byte[] bArr = new byte[C.ROLE_FLAG_EASY_TO_READ];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f1424e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void f(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f1424e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        g gVar = this.f1430b;
        arrayList.addAll(g.f(gVar.f1439f.listFiles()));
        arrayList.addAll(g.f(gVar.f1440g.listFiles()));
        a aVar = f1427h;
        Collections.sort(arrayList, aVar);
        List listF = g.f(gVar.f1438e.listFiles());
        Collections.sort(listF, aVar);
        arrayList.addAll(listF);
        return arrayList;
    }

    public final NavigableSet c() {
        return new TreeSet(g.f(this.f1430b.f1437d.list())).descendingSet();
    }

    public final void d(F.e.d dVar, String str, boolean z10) {
        g gVar = this.f1430b;
        Dg.d.b bVar = this.f1431c.b().f2867a;
        f1426g.getClass();
        try {
            f(gVar.c(str, j.c("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f1429a.getAndIncrement())), z10 ? "_" : "")), p521zg.a.f87518a.b(dVar));
        } catch (IOException unused) {
        }
        c cVar = new c();
        gVar.getClass();
        File file = new File(gVar.f1437d, str);
        file.mkdirs();
        List<File> listF = g.f(file.listFiles(cVar));
        Collections.sort(listF, new d(0));
        int size = listF.size();
        for (File file2 : listF) {
            if (size <= bVar.f2876a) {
                return;
            }
            g.e(file2);
            size--;
        }
    }
}
