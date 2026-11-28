package p133G3;

import android.database.SQLException;
import android.os.ConditionVariable;
import com.google.android.exoplayer2.C16311C;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeSet;
import p000A.C0002c;
import p047C3.C0532k;
import p047C3.C0550x;
import p091E3.C0995a;
import p091E3.C0996b;
import p112F3.C1255m;
import p195J3.C2456G;
import p434Uf.AbstractC6772L;

/* JADX INFO: renamed from: G3.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1503r implements InterfaceC1486a {

    /* JADX INFO: renamed from: j */
    public static final HashSet<File> f4641j = new HashSet<>();

    /* JADX INFO: renamed from: a */
    public final File f4642a;

    /* JADX INFO: renamed from: b */
    public final C1500o f4643b;

    /* JADX INFO: renamed from: c */
    public final C1495j f4644c;

    /* JADX INFO: renamed from: d */
    public final C1490e f4645d;

    /* JADX INFO: renamed from: e */
    public final HashMap<String, ArrayList<InterfaceC1486a.b>> f4646e;

    /* JADX INFO: renamed from: f */
    public final Random f4647f;

    /* JADX INFO: renamed from: g */
    public final boolean f4648g;

    /* JADX INFO: renamed from: h */
    public long f4649h;

    /* JADX INFO: renamed from: i */
    public InterfaceC1486a.a f4650i;

    public C1503r(File file, C1500o c1500o, C0996b c0996b) {
        boolean zAdd;
        C1495j c1495j = new C1495j(c0996b, file);
        C1490e c1490e = c0996b != null ? new C1490e(c0996b) : null;
        synchronized (C1503r.class) {
            zAdd = f4641j.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            throw new IllegalStateException(C2456G.m3868b(file, "Another SimpleCache instance uses the folder: "));
        }
        this.f4642a = file;
        this.f4643b = c1500o;
        this.f4644c = c1495j;
        this.f4645d = c1490e;
        this.f4646e = new HashMap<>();
        this.f4647f = new Random();
        this.f4648g = true;
        this.f4649h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new C1502q(this, conditionVariable).start();
        conditionVariable.block();
    }

    /* JADX INFO: renamed from: e */
    public static void m2583e(C1503r c1503r) {
        long j10;
        C1495j c1495j = c1503r.f4644c;
        File file = c1503r.f4642a;
        if (!file.exists()) {
            try {
                m2584h(file);
            } catch (InterfaceC1486a.a e10) {
                c1503r.f4650i = e10;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            C0550x.m1059d(str);
            c1503r.f4650i = new InterfaceC1486a.a(str);
            return;
        }
        int length = fileArrListFiles.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                j10 = -1;
                break;
            }
            File file2 = fileArrListFiles[i10];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j10 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    C0550x.m1059d("Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i10++;
        }
        c1503r.f4649h = j10;
        if (j10 == -1) {
            try {
                c1503r.f4649h = m2585i(file);
            } catch (IOException e11) {
                String str2 = "Failed to create cache UID: " + file;
                C0550x.m1060e(str2, e11);
                c1503r.f4650i = new InterfaceC1486a.a(str2, e11);
                return;
            }
        }
        try {
            c1495j.m2569e(c1503r.f4649h);
            C1490e c1490e = c1503r.f4645d;
            if (c1490e != null) {
                c1490e.m2557b(c1503r.f4649h);
                HashMap mapM2556a = c1490e.m2556a();
                c1503r.m2589k(file, true, fileArrListFiles, mapM2556a);
                c1490e.m2558c(mapM2556a.keySet());
            } else {
                c1503r.m2589k(file, true, fileArrListFiles, null);
            }
            Iterator it = AbstractC6772L.m9153y(c1495j.f4615a.keySet()).iterator();
            while (it.hasNext()) {
                c1495j.m2570f((String) it.next());
            }
            try {
                c1495j.m2571g();
            } catch (IOException e12) {
                C0550x.m1060e("Storing index file failed", e12);
            }
        } catch (IOException e13) {
            String str3 = "Failed to initialize cache indices: " + file;
            C0550x.m1060e(str3, e13);
            c1503r.f4650i = new InterfaceC1486a.a(str3, e13);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m2584h(File file) throws InterfaceC1486a.a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        C0550x.m1059d(str);
        throw new InterfaceC1486a.a(str);
    }

    /* JADX INFO: renamed from: i */
    public static long m2585i(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, C0002c.m10d(Long.toString(jAbs, 16), ".uid"));
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException(C2456G.m3868b(file2, "Failed to create UID file: "));
    }

    @Override // p133G3.InterfaceC1486a
    /* JADX INFO: renamed from: a */
    public final synchronized C1504s mo2544a(long j10, String str, long j11) throws InterfaceC1486a.a {
        m2587g();
        C1504s c1504sM2588j = m2588j(j10, str, j11);
        if (c1504sM2588j.f4605d) {
            return m2592n(str, c1504sM2588j);
        }
        C1494i c1494iM2568d = this.f4644c.m2568d(str);
        long j12 = c1504sM2588j.f4604c;
        int i10 = 0;
        while (true) {
            ArrayList<C1494i.a> arrayList = c1494iM2568d.f4611d;
            if (i10 >= arrayList.size()) {
                arrayList.add(new C1494i.a(j10, j12));
                return c1504sM2588j;
            }
            C1494i.a aVar = arrayList.get(i10);
            long j13 = aVar.f4613a;
            if (j13 <= j10) {
                long j14 = aVar.f4614b;
                if (j14 == -1 || j13 + j14 > j10) {
                    return null;
                }
                i10++;
            } else {
                if (j12 == -1 || j10 + j12 > j13) {
                    return null;
                }
                i10++;
            }
        }
    }

    @Override // p133G3.InterfaceC1486a
    /* JADX INFO: renamed from: b */
    public final synchronized void mo2545b(String str, C1497l c1497l) throws InterfaceC1486a.a {
        m2587g();
        C1495j c1495j = this.f4644c;
        C1494i c1494iM2568d = c1495j.m2568d(str);
        C1498m c1498m = c1494iM2568d.f4612e;
        C1498m c1498mM2581b = c1498m.m2581b(c1497l);
        c1494iM2568d.f4612e = c1498mM2581b;
        if (!c1498mM2581b.equals(c1498m)) {
            c1495j.f4619e.mo2573b(c1494iM2568d);
        }
        try {
            this.f4644c.m2571g();
        } catch (IOException e10) {
            throw new InterfaceC1486a.a(e10);
        }
    }

    @Override // p133G3.InterfaceC1486a
    /* JADX INFO: renamed from: c */
    public final synchronized void mo2546c(C1493h c1493h) {
        C1494i c1494iM2567c = this.f4644c.m2567c(c1493h.f4602a);
        c1494iM2567c.getClass();
        long j10 = c1493h.f4603b;
        int i10 = 0;
        while (true) {
            ArrayList<C1494i.a> arrayList = c1494iM2567c.f4611d;
            if (i10 >= arrayList.size()) {
                throw new IllegalStateException();
            }
            if (arrayList.get(i10).f4613a == j10) {
                arrayList.remove(i10);
                this.f4644c.m2570f(c1494iM2567c.f4609b);
                notifyAll();
            } else {
                i10++;
            }
        }
    }

    @Override // p133G3.InterfaceC1486a
    public final synchronized void commitFile(File file, long j10) throws InterfaceC1486a.a {
        if (file.exists()) {
            if (j10 == 0) {
                file.delete();
                return;
            }
            C1504s c1504sM2593e = C1504s.m2593e(file, j10, C16311C.TIME_UNSET, this.f4644c);
            c1504sM2593e.getClass();
            C1494i c1494iM2567c = this.f4644c.m2567c(c1504sM2593e.f4602a);
            c1494iM2567c.getClass();
            C1255m.m2211y(c1494iM2567c.m2564a(c1504sM2593e.f4603b, c1504sM2593e.f4604c));
            long jM2578a = InterfaceC1496k.m2578a(c1494iM2567c.f4612e);
            if (jM2578a != -1) {
                C1255m.m2211y(c1504sM2593e.f4603b + c1504sM2593e.f4604c <= jM2578a);
            }
            if (this.f4645d == null) {
                m2586f(c1504sM2593e);
                this.f4644c.m2571g();
                notifyAll();
                return;
            }
            try {
                this.f4645d.m2559d(file.getName(), c1504sM2593e.f4604c, c1504sM2593e.f4607f);
                m2586f(c1504sM2593e);
                try {
                    this.f4644c.m2571g();
                    notifyAll();
                    return;
                } catch (IOException e10) {
                    throw new InterfaceC1486a.a(e10);
                }
            } catch (IOException e11) {
                throw new InterfaceC1486a.a(e11);
            }
            throw th;
        }
    }

    @Override // p133G3.InterfaceC1486a
    /* JADX INFO: renamed from: d */
    public final synchronized C1504s mo2547d(long j10, String str, long j11) throws InterfaceC1486a.a, InterruptedException {
        C1504s c1504sMo2544a;
        m2587g();
        while (true) {
            c1504sMo2544a = mo2544a(j10, str, j11);
            if (c1504sMo2544a == null) {
                wait();
            }
        }
        return c1504sMo2544a;
    }

    /* JADX INFO: renamed from: f */
    public final void m2586f(C1504s c1504s) {
        C1495j c1495j = this.f4644c;
        String str = c1504s.f4602a;
        c1495j.m2568d(str).f4610c.add(c1504s);
        ArrayList<InterfaceC1486a.b> arrayList = this.f4646e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo2550c(this, c1504s);
            }
        }
        this.f4643b.mo2550c(this, c1504s);
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m2587g() throws InterfaceC1486a.a {
        InterfaceC1486a.a aVar = this.f4650i;
        if (aVar != null) {
            throw aVar;
        }
    }

    @Override // p133G3.InterfaceC1486a
    public final synchronized C1498m getContentMetadata(String str) {
        C1494i c1494iM2567c;
        c1494iM2567c = this.f4644c.m2567c(str);
        return c1494iM2567c != null ? c1494iM2567c.f4612e : C1498m.f4633c;
    }

    /* JADX INFO: renamed from: j */
    public final C1504s m2588j(long j10, String str, long j11) {
        C1504s c1504sFloor;
        long j12;
        C1494i c1494iM2567c = this.f4644c.m2567c(str);
        if (c1494iM2567c == null) {
            return new C1504s(str, j10, j11, C16311C.TIME_UNSET, null);
        }
        while (true) {
            C1504s c1504s = new C1504s(c1494iM2567c.f4609b, j10, -1L, C16311C.TIME_UNSET, null);
            TreeSet<C1504s> treeSet = c1494iM2567c.f4610c;
            c1504sFloor = treeSet.floor(c1504s);
            if (c1504sFloor == null || c1504sFloor.f4603b + c1504sFloor.f4604c <= j10) {
                C1504s c1504sCeiling = treeSet.ceiling(c1504s);
                if (c1504sCeiling != null) {
                    long jMin = c1504sCeiling.f4603b - j10;
                    if (j11 != -1) {
                        jMin = Math.min(jMin, j11);
                    }
                    j12 = jMin;
                } else {
                    j12 = j11;
                }
                c1504sFloor = new C1504s(c1494iM2567c.f4609b, j10, j12, C16311C.TIME_UNSET, null);
            }
            if (!c1504sFloor.f4605d) {
                break;
            }
            File file = c1504sFloor.f4606e;
            file.getClass();
            if (file.length() == c1504sFloor.f4604c) {
                break;
            }
            m2591m();
        }
        return c1504sFloor;
    }

    /* JADX INFO: renamed from: k */
    public final void m2589k(File file, boolean z10, File[] fileArr, HashMap map) {
        long j10;
        long j11;
        if (fileArr == null || fileArr.length == 0) {
            if (z10) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z10 && name.indexOf(46) == -1) {
                m2589k(file2, false, file2.listFiles(), map);
            } else if (!z10 || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                C1489d c1489d = map != null ? (C1489d) map.remove(name) : null;
                if (c1489d != null) {
                    j10 = c1489d.f4596a;
                    j11 = c1489d.f4597b;
                } else {
                    j10 = -1;
                    j11 = C16311C.TIME_UNSET;
                }
                C1504s c1504sM2593e = C1504s.m2593e(file2, j10, j11, this.f4644c);
                if (c1504sM2593e != null) {
                    m2586f(c1504sM2593e);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2590l(C1493h c1493h) {
        String str = c1493h.f4602a;
        C1495j c1495j = this.f4644c;
        C1494i c1494iM2567c = c1495j.m2567c(str);
        if (c1494iM2567c == null || !c1494iM2567c.f4610c.remove(c1493h)) {
            return;
        }
        File file = c1493h.f4606e;
        if (file != null) {
            file.delete();
        }
        C1490e c1490e = this.f4645d;
        if (c1490e != null) {
            file.getClass();
            String name = file.getName();
            try {
                c1490e.f4600b.getClass();
                try {
                    c1490e.f4599a.getWritableDatabase().delete(c1490e.f4600b, "name = ?", new String[]{name});
                } catch (SQLException e10) {
                    throw new C0995a(e10);
                }
            } catch (IOException unused) {
                C0532k.m1029g("Failed to remove file index entry for: ", name);
            }
        }
        c1495j.m2570f(c1494iM2567c.f4609b);
        ArrayList<InterfaceC1486a.b> arrayList = this.f4646e.get(c1493h.f4602a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo2548a(c1493h);
            }
        }
        this.f4643b.mo2548a(c1493h);
    }

    /* JADX INFO: renamed from: m */
    public final void m2591m() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(this.f4644c.f4615a.values()).iterator();
        while (it.hasNext()) {
            for (C1504s c1504s : ((C1494i) it.next()).f4610c) {
                File file = c1504s.f4606e;
                file.getClass();
                if (file.length() != c1504s.f4604c) {
                    arrayList.add(c1504s);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            m2590l((C1493h) arrayList.get(i10));
        }
    }

    /* JADX INFO: renamed from: n */
    public final C1504s m2592n(String str, C1504s c1504s) {
        boolean z10;
        File file;
        if (!this.f4648g) {
            return c1504s;
        }
        File file2 = c1504s.f4606e;
        file2.getClass();
        String name = file2.getName();
        long j10 = c1504s.f4604c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1490e c1490e = this.f4645d;
        if (c1490e != null) {
            try {
                c1490e.m2559d(name, j10, jCurrentTimeMillis);
            } catch (IOException unused) {
                jCurrentTimeMillis = jCurrentTimeMillis;
                C0550x.m1062g("Failed to update index with new touch timestamp.");
            }
            z10 = false;
        } else {
            z10 = true;
        }
        C1494i c1494iM2567c = this.f4644c.m2567c(str);
        c1494iM2567c.getClass();
        TreeSet<C1504s> treeSet = c1494iM2567c.f4610c;
        C1255m.m2211y(treeSet.remove(c1504s));
        file2.getClass();
        if (z10) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileM2594g = C1504s.m2594g(parentFile, c1494iM2567c.f4608a, c1504s.f4603b, jCurrentTimeMillis);
            if (file2.renameTo(fileM2594g)) {
                file = fileM2594g;
            } else {
                C0550x.m1062g("Failed to rename " + file2 + " to " + fileM2594g);
                file = file2;
            }
        } else {
            file = file2;
        }
        C1255m.m2211y(c1504s.f4605d);
        C1504s c1504s2 = new C1504s(c1504s.f4602a, c1504s.f4603b, c1504s.f4604c, jCurrentTimeMillis, file);
        treeSet.add(c1504s2);
        ArrayList<InterfaceC1486a.b> arrayList = this.f4646e.get(c1504s.f4602a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo2549b(this, c1504s, c1504s2);
            }
        }
        this.f4643b.mo2549b(this, c1504s, c1504s2);
        return c1504s2;
    }

    @Override // p133G3.InterfaceC1486a
    public final synchronized File startFile(String str, long j10, long j11) throws InterfaceC1486a.a {
        try {
            m2587g();
            C1494i c1494iM2567c = this.f4644c.m2567c(str);
            c1494iM2567c.getClass();
            C1255m.m2211y(c1494iM2567c.m2564a(j10, j11));
            if (!this.f4642a.exists()) {
                m2584h(this.f4642a);
                m2591m();
            }
            C1500o c1500o = this.f4643b;
            if (j11 != -1) {
                while (c1500o.f4637b + j11 > 104857600) {
                    TreeSet<C1493h> treeSet = c1500o.f4636a;
                    if (treeSet.isEmpty()) {
                        break;
                    }
                    C1493h c1493hFirst = treeSet.first();
                    synchronized (this) {
                        m2590l(c1493hFirst);
                    }
                }
            } else {
                c1500o.getClass();
            }
            File file = new File(this.f4642a, Integer.toString(this.f4647f.nextInt(10)));
            if (!file.exists()) {
                m2584h(file);
            }
            return C1504s.m2594g(file, c1494iM2567c.f4608a, j10, System.currentTimeMillis());
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
