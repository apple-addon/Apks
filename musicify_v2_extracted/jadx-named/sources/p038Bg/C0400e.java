package p038Bg;

import com.google.android.exoplayer2.C16311C;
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
import p082Dg.C0860d;
import p082Dg.C0864h;
import p118F9.C1364j;
import p978yg.AbstractC25403F;
import p999zg.C25914a;
import vg.C23793l;

/* JADX INFO: renamed from: Bg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0400e {

    /* JADX INFO: renamed from: e */
    public static final Charset f1412e = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: f */
    public static final int f1413f = 15;

    /* JADX INFO: renamed from: g */
    public static final C25914a f1414g = new C25914a();

    /* JADX INFO: renamed from: h */
    public static final C0396a f1415h = new C0396a();

    /* JADX INFO: renamed from: i */
    public static final C0397b f1416i = new C0397b();

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f1417a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public final C0402g f1418b;

    /* JADX INFO: renamed from: c */
    public final C0864h f1419c;

    /* JADX INFO: renamed from: d */
    public final C23793l f1420d;

    public C0400e(C0402g c0402g, C0864h c0864h, C23793l c23793l) {
        this.f1418b = c0402g;
        this.f1419c = c0864h;
        this.f1420d = c23793l;
    }

    /* JADX INFO: renamed from: a */
    public static void m706a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m707e(File file) throws IOException {
        byte[] bArr = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f1412e);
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

    /* JADX INFO: renamed from: f */
    public static void m708f(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f1412e);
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

    /* JADX INFO: renamed from: b */
    public final ArrayList m709b() {
        ArrayList arrayList = new ArrayList();
        C0402g c0402g = this.f1418b;
        arrayList.addAll(C0402g.m714f(c0402g.f1427f.listFiles()));
        arrayList.addAll(C0402g.m714f(c0402g.f1428g.listFiles()));
        C0396a c0396a = f1415h;
        Collections.sort(arrayList, c0396a);
        List listM714f = C0402g.m714f(c0402g.f1426e.listFiles());
        Collections.sort(listM714f, c0396a);
        arrayList.addAll(listM714f);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final NavigableSet m710c() {
        return new TreeSet(C0402g.m714f(this.f1418b.f1425d.list())).descendingSet();
    }

    /* JADX INFO: renamed from: d */
    public final void m711d(AbstractC25403F.e.d dVar, String str, boolean z10) {
        C0402g c0402g = this.f1418b;
        C0860d.b bVar = this.f1419c.m1525b().f2869a;
        f1414g.getClass();
        try {
            m708f(c0402g.m717c(str, C1364j.m2297c("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f1417a.getAndIncrement())), z10 ? "_" : "")), C25914a.f89469a.m1293b(dVar));
        } catch (IOException unused) {
        }
        C0398c c0398c = new C0398c();
        c0402g.getClass();
        File file = new File(c0402g.f1425d, str);
        file.mkdirs();
        List<File> listM714f = C0402g.m714f(file.listFiles(c0398c));
        Collections.sort(listM714f, new C0399d(0));
        int size = listM714f.size();
        for (File file2 : listM714f) {
            if (size <= bVar.f2878a) {
                return;
            }
            C0402g.m713e(file2);
            size--;
        }
    }
}
