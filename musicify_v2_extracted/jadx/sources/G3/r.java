package G3;

import C3.C0993k;
import C3.C1005x;
import J3.G;
import Uf.L;
import android.database.SQLException;
import android.os.ConditionVariable;
import com.google.android.exoplayer2.C;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashSet<File> f4620j = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f4621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f4622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f4623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f4624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, ArrayList<a.b>> f4625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Random f4626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a.C0053a f4629i;

    public r(File file, o oVar, E3.b bVar) {
        boolean zAdd;
        j jVar = new j(bVar, file);
        e eVar = bVar != null ? new e(bVar) : null;
        synchronized (r.class) {
            zAdd = f4620j.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            throw new IllegalStateException(G.b(file, "Another SimpleCache instance uses the folder: "));
        }
        this.f4621a = file;
        this.f4622b = oVar;
        this.f4623c = jVar;
        this.f4624d = eVar;
        this.f4625e = new HashMap<>();
        this.f4626f = new Random();
        this.f4627g = true;
        this.f4628h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new q(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void e(r rVar) {
        long j10;
        j jVar = rVar.f4623c;
        File file = rVar.f4621a;
        if (!file.exists()) {
            try {
                h(file);
            } catch (a.C0053a e10) {
                rVar.f4629i = e10;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            C1005x.d(str);
            rVar.f4629i = new a.C0053a(str);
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
                    C1005x.d("Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i10++;
        }
        rVar.f4628h = j10;
        if (j10 == -1) {
            try {
                rVar.f4628h = i(file);
            } catch (IOException e11) {
                String str2 = "Failed to create cache UID: " + file;
                C1005x.e(str2, e11);
                rVar.f4629i = new a.C0053a(str2, e11);
                return;
            }
        }
        try {
            jVar.e(rVar.f4628h);
            e eVar = rVar.f4624d;
            if (eVar != null) {
                eVar.b(rVar.f4628h);
                HashMap mapA = eVar.a();
                rVar.k(file, true, fileArrListFiles, mapA);
                eVar.c(mapA.keySet());
            } else {
                rVar.k(file, true, fileArrListFiles, null);
            }
            Iterator it = L.y(jVar.f4594a.keySet()).iterator();
            while (it.hasNext()) {
                jVar.f((String) it.next());
            }
            try {
                jVar.g();
            } catch (IOException e12) {
                C1005x.e("Storing index file failed", e12);
            }
        } catch (IOException e13) {
            String str3 = "Failed to initialize cache indices: " + file;
            C1005x.e(str3, e13);
            rVar.f4629i = new a.C0053a(str3, e13);
        }
    }

    public static void h(File file) throws a.C0053a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        C1005x.d(str);
        throw new a.C0053a(str);
    }

    public static long i(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, A.c.d(Long.toString(jAbs, 16), ".uid"));
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException(G.b(file2, "Failed to create UID file: "));
    }

    @Override // G3.a
    public final synchronized s a(long j10, String str, long j11) throws a.C0053a {
        g();
        s sVarJ = j(j10, str, j11);
        if (sVarJ.f4584d) {
            return n(str, sVarJ);
        }
        i iVarD = this.f4623c.d(str);
        long j12 = sVarJ.f4583c;
        int i10 = 0;
        while (true) {
            ArrayList<i.a> arrayList = iVarD.f4590d;
            if (i10 >= arrayList.size()) {
                arrayList.add(new i.a(j10, j12));
                return sVarJ;
            }
            i.a aVar = arrayList.get(i10);
            long j13 = aVar.f4592a;
            if (j13 <= j10) {
                long j14 = aVar.f4593b;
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

    @Override // G3.a
    public final synchronized void b(String str, l lVar) throws a.C0053a {
        g();
        j jVar = this.f4623c;
        i iVarD = jVar.d(str);
        m mVar = iVarD.f4591e;
        m mVarB = mVar.b(lVar);
        iVarD.f4591e = mVarB;
        if (!mVarB.equals(mVar)) {
            jVar.f4598e.b(iVarD);
        }
        try {
            this.f4623c.g();
        } catch (IOException e10) {
            throw new a.C0053a(e10);
        }
    }

    @Override // G3.a
    public final synchronized void c(h hVar) {
        i iVarC = this.f4623c.c(hVar.f4581a);
        iVarC.getClass();
        long j10 = hVar.f4582b;
        int i10 = 0;
        while (true) {
            ArrayList<i.a> arrayList = iVarC.f4590d;
            if (i10 >= arrayList.size()) {
                throw new IllegalStateException();
            }
            if (arrayList.get(i10).f4592a == j10) {
                arrayList.remove(i10);
                this.f4623c.f(iVarC.f4588b);
                notifyAll();
            } else {
                i10++;
            }
        }
    }

    @Override // G3.a
    public final synchronized void commitFile(File file, long j10) throws a.C0053a {
        if (file.exists()) {
            if (j10 == 0) {
                file.delete();
                return;
            }
            s sVarE = s.e(file, j10, C.TIME_UNSET, this.f4623c);
            sVarE.getClass();
            i iVarC = this.f4623c.c(sVarE.f4581a);
            iVarC.getClass();
            F3.m.y(iVarC.a(sVarE.f4582b, sVarE.f4583c));
            long jA = k.a(iVarC.f4591e);
            if (jA != -1) {
                F3.m.y(sVarE.f4582b + sVarE.f4583c <= jA);
            }
            if (this.f4624d == null) {
                f(sVarE);
                this.f4623c.g();
                notifyAll();
                return;
            }
            try {
                this.f4624d.d(file.getName(), sVarE.f4583c, sVarE.f4586f);
                f(sVarE);
                try {
                    this.f4623c.g();
                    notifyAll();
                    return;
                } catch (IOException e10) {
                    throw new a.C0053a(e10);
                }
            } catch (IOException e11) {
                throw new a.C0053a(e11);
            }
            throw th;
        }
    }

    @Override // G3.a
    public final synchronized s d(long j10, String str, long j11) throws a.C0053a, InterruptedException {
        s sVarA;
        g();
        while (true) {
            sVarA = a(j10, str, j11);
            if (sVarA == null) {
                wait();
            }
        }
        return sVarA;
    }

    public final void f(s sVar) {
        j jVar = this.f4623c;
        String str = sVar.f4581a;
        jVar.d(str).f4589c.add(sVar);
        ArrayList<a.b> arrayList = this.f4625e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).c(this, sVar);
            }
        }
        this.f4622b.c(this, sVar);
    }

    public final synchronized void g() throws a.C0053a {
        a.C0053a c0053a = this.f4629i;
        if (c0053a != null) {
            throw c0053a;
        }
    }

    @Override // G3.a
    public final synchronized m getContentMetadata(String str) {
        i iVarC;
        iVarC = this.f4623c.c(str);
        return iVarC != null ? iVarC.f4591e : m.f4612c;
    }

    public final s j(long j10, String str, long j11) {
        s sVarFloor;
        long j12;
        i iVarC = this.f4623c.c(str);
        if (iVarC == null) {
            return new s(str, j10, j11, C.TIME_UNSET, null);
        }
        while (true) {
            s sVar = new s(iVarC.f4588b, j10, -1L, C.TIME_UNSET, null);
            TreeSet<s> treeSet = iVarC.f4589c;
            sVarFloor = treeSet.floor(sVar);
            if (sVarFloor == null || sVarFloor.f4582b + sVarFloor.f4583c <= j10) {
                s sVarCeiling = treeSet.ceiling(sVar);
                if (sVarCeiling != null) {
                    long jMin = sVarCeiling.f4582b - j10;
                    if (j11 != -1) {
                        jMin = Math.min(jMin, j11);
                    }
                    j12 = jMin;
                } else {
                    j12 = j11;
                }
                sVarFloor = new s(iVarC.f4588b, j10, j12, C.TIME_UNSET, null);
            }
            if (!sVarFloor.f4584d) {
                break;
            }
            File file = sVarFloor.f4585e;
            file.getClass();
            if (file.length() == sVarFloor.f4583c) {
                break;
            }
            m();
        }
        return sVarFloor;
    }

    public final void k(File file, boolean z10, File[] fileArr, HashMap map) {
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
                k(file2, false, file2.listFiles(), map);
            } else if (!z10 || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                d dVar = map != null ? (d) map.remove(name) : null;
                if (dVar != null) {
                    j10 = dVar.f4575a;
                    j11 = dVar.f4576b;
                } else {
                    j10 = -1;
                    j11 = C.TIME_UNSET;
                }
                s sVarE = s.e(file2, j10, j11, this.f4623c);
                if (sVarE != null) {
                    f(sVarE);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final void l(h hVar) {
        String str = hVar.f4581a;
        j jVar = this.f4623c;
        i iVarC = jVar.c(str);
        if (iVarC == null || !iVarC.f4589c.remove(hVar)) {
            return;
        }
        File file = hVar.f4585e;
        if (file != null) {
            file.delete();
        }
        e eVar = this.f4624d;
        if (eVar != null) {
            file.getClass();
            String name = file.getName();
            try {
                eVar.f4579b.getClass();
                try {
                    eVar.f4578a.getWritableDatabase().delete(eVar.f4579b, "name = ?", new String[]{name});
                } catch (SQLException e10) {
                    throw new E3.a(e10);
                }
            } catch (IOException unused) {
                C0993k.g("Failed to remove file index entry for: ", name);
            }
        }
        jVar.f(iVarC.f4588b);
        ArrayList<a.b> arrayList = this.f4625e.get(hVar.f4581a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(hVar);
            }
        }
        this.f4622b.a(hVar);
    }

    public final void m() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(this.f4623c.f4594a.values()).iterator();
        while (it.hasNext()) {
            for (s sVar : ((i) it.next()).f4589c) {
                File file = sVar.f4585e;
                file.getClass();
                if (file.length() != sVar.f4583c) {
                    arrayList.add(sVar);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            l((h) arrayList.get(i10));
        }
    }

    public final s n(String str, s sVar) {
        boolean z10;
        File file;
        if (!this.f4627g) {
            return sVar;
        }
        File file2 = sVar.f4585e;
        file2.getClass();
        String name = file2.getName();
        long j10 = sVar.f4583c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = this.f4624d;
        if (eVar != null) {
            try {
                eVar.d(name, j10, jCurrentTimeMillis);
            } catch (IOException unused) {
                jCurrentTimeMillis = jCurrentTimeMillis;
                C1005x.g("Failed to update index with new touch timestamp.");
            }
            z10 = false;
        } else {
            z10 = true;
        }
        i iVarC = this.f4623c.c(str);
        iVarC.getClass();
        TreeSet<s> treeSet = iVarC.f4589c;
        F3.m.y(treeSet.remove(sVar));
        file2.getClass();
        if (z10) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileG = s.g(parentFile, iVarC.f4587a, sVar.f4582b, jCurrentTimeMillis);
            if (file2.renameTo(fileG)) {
                file = fileG;
            } else {
                C1005x.g("Failed to rename " + file2 + " to " + fileG);
                file = file2;
            }
        } else {
            file = file2;
        }
        F3.m.y(sVar.f4584d);
        s sVar2 = new s(sVar.f4581a, sVar.f4582b, sVar.f4583c, jCurrentTimeMillis, file);
        treeSet.add(sVar2);
        ArrayList<a.b> arrayList = this.f4625e.get(sVar.f4581a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).b(this, sVar, sVar2);
            }
        }
        this.f4622b.b(this, sVar, sVar2);
        return sVar2;
    }

    @Override // G3.a
    public final synchronized File startFile(String str, long j10, long j11) throws a.C0053a {
        try {
            g();
            i iVarC = this.f4623c.c(str);
            iVarC.getClass();
            F3.m.y(iVarC.a(j10, j11));
            if (!this.f4621a.exists()) {
                h(this.f4621a);
                m();
            }
            o oVar = this.f4622b;
            if (j11 != -1) {
                while (oVar.f4616b + j11 > 104857600) {
                    TreeSet<h> treeSet = oVar.f4615a;
                    if (treeSet.isEmpty()) {
                        break;
                    }
                    h hVarFirst = treeSet.first();
                    synchronized (this) {
                        l(hVarFirst);
                    }
                }
            } else {
                oVar.getClass();
            }
            File file = new File(this.f4621a, Integer.toString(this.f4626f.nextInt(10)));
            if (!file.exists()) {
                h(file);
            }
            return s.g(file, iVarC.f4587a, j10, System.currentTimeMillis());
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
