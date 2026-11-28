package p133G3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p000A.C0001b;
import p047C3.C0512a;
import p047C3.C0519d0;
import p091E3.C0995a;
import p091E3.C0996b;
import p091E3.C0997c;
import p112F3.C1255m;
import p118F9.C1357c;

/* JADX INFO: renamed from: G3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1495j {

    /* JADX INFO: renamed from: a */
    public final HashMap<String, C1494i> f4615a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public final SparseArray<String> f4616b = new SparseArray<>();

    /* JADX INFO: renamed from: c */
    public final SparseBooleanArray f4617c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d */
    public final SparseBooleanArray f4618d = new SparseBooleanArray();

    /* JADX INFO: renamed from: e */
    public final c f4619e;

    /* JADX INFO: renamed from: f */
    public c f4620f;

    /* JADX INFO: renamed from: G3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c {

        /* JADX INFO: renamed from: e */
        public static final String[] f4621e = {"id", "key", TtmlNode.TAG_METADATA};

        /* JADX INFO: renamed from: a */
        public final C0996b f4622a;

        /* JADX INFO: renamed from: b */
        public final SparseArray<C1494i> f4623b = new SparseArray<>();

        /* JADX INFO: renamed from: c */
        public String f4624c;

        /* JADX INFO: renamed from: d */
        public String f4625d;

        public a(C0996b c0996b) {
            this.f4622a = c0996b;
        }

        @Override // p133G3.C1495j.c
        /* JADX INFO: renamed from: a */
        public final void mo2572a(C1494i c1494i, boolean z10) {
            SparseArray<C1494i> sparseArray = this.f4623b;
            int i10 = c1494i.f4608a;
            if (z10) {
                sparseArray.delete(i10);
            } else {
                sparseArray.put(i10, null);
            }
        }

        @Override // p133G3.C1495j.c
        /* JADX INFO: renamed from: b */
        public final void mo2573b(C1494i c1494i) {
            this.f4623b.put(c1494i.f4608a, c1494i);
        }

        /* JADX INFO: renamed from: c */
        public final void m2574c(SQLiteDatabase sQLiteDatabase, C1494i c1494i) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1495j.m2566b(c1494i.f4612e, new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(c1494i.f4608a));
            contentValues.put("key", c1494i.f4609b);
            contentValues.put(TtmlNode.TAG_METADATA, byteArray);
            String str = this.f4625d;
            str.getClass();
            sQLiteDatabase.replaceOrThrow(str, null, contentValues);
        }

        /* JADX INFO: renamed from: d */
        public final void m2575d(SQLiteDatabase sQLiteDatabase) throws C0995a {
            String str = this.f4624c;
            str.getClass();
            C0997c.m1716b(sQLiteDatabase, 1, str);
            String str2 = this.f4625d;
            str2.getClass();
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f4625d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // p133G3.C1495j.c
        public final void delete() throws C0995a {
            C0996b c0996b = this.f4622a;
            String str = this.f4624c;
            str.getClass();
            try {
                String strConcat = "ExoPlayerCacheIndex".concat(str);
                SQLiteDatabase writableDatabase = c0996b.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    int i10 = C0997c.f3180a;
                    try {
                        int i11 = C0519d0.f1713a;
                        if (DatabaseUtils.queryNumEntries(writableDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0) {
                            writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                        }
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + strConcat);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (SQLException e10) {
                        throw new C0995a(e10);
                    }
                } catch (Throwable th2) {
                    writableDatabase.endTransaction();
                    throw th2;
                }
            } catch (SQLException e11) {
                throw new C0995a(e11);
            }
        }

        @Override // p133G3.C1495j.c
        public final boolean exists() throws C0995a {
            try {
                SQLiteDatabase readableDatabase = this.f4622a.getReadableDatabase();
                String str = this.f4624c;
                str.getClass();
                return C0997c.m1715a(readableDatabase, 1, str) != -1;
            } catch (SQLException e10) {
                throw new C0995a(e10);
            }
        }

        @Override // p133G3.C1495j.c
        public final void initialize(long j10) {
            String hexString = Long.toHexString(j10);
            this.f4624c = hexString;
            this.f4625d = C0001b.m5e("ExoPlayerCacheIndex", hexString);
        }

        @Override // p133G3.C1495j.c
        public final void load(HashMap<String, C1494i> map, SparseArray<String> sparseArray) throws IOException {
            C0996b c0996b = this.f4622a;
            C1255m.m2211y(this.f4623b.size() == 0);
            try {
                SQLiteDatabase readableDatabase = c0996b.getReadableDatabase();
                String str = this.f4624c;
                str.getClass();
                if (C0997c.m1715a(readableDatabase, 1, str) != 1) {
                    SQLiteDatabase writableDatabase = c0996b.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        m2575d(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th2) {
                        writableDatabase.endTransaction();
                        throw th2;
                    }
                }
                SQLiteDatabase readableDatabase2 = c0996b.getReadableDatabase();
                String str2 = this.f4625d;
                str2.getClass();
                Cursor cursorQuery = readableDatabase2.query(str2, f4621e, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    try {
                        int i10 = cursorQuery.getInt(0);
                        String string = cursorQuery.getString(1);
                        string.getClass();
                        map.put(string, new C1494i(i10, string, C1495j.m2565a(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
                        sparseArray.put(i10, string);
                    } catch (Throwable th3) {
                        if (cursorQuery == null) {
                            throw th3;
                        }
                        try {
                            cursorQuery.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                }
                cursorQuery.close();
            } catch (SQLiteException e10) {
                map.clear();
                sparseArray.clear();
                throw new C0995a(e10);
            }
        }

        @Override // p133G3.C1495j.c
        public final void storeFully(HashMap<String, C1494i> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.f4622a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m2575d(writableDatabase);
                    Iterator<C1494i> it = map.values().iterator();
                    while (it.hasNext()) {
                        m2574c(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f4623b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e10) {
                throw new C0995a(e10);
            }
        }

        @Override // p133G3.C1495j.c
        public final void storeIncremental(HashMap<String, C1494i> map) throws IOException {
            SparseArray<C1494i> sparseArray = this.f4623b;
            if (sparseArray.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f4622a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    try {
                        C1494i c1494iValueAt = sparseArray.valueAt(i10);
                        if (c1494iValueAt == null) {
                            int iKeyAt = sparseArray.keyAt(i10);
                            String str = this.f4625d;
                            str.getClass();
                            writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                        } else {
                            m2574c(writableDatabase, c1494iValueAt);
                        }
                    } catch (Throwable th2) {
                        writableDatabase.endTransaction();
                        throw th2;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                sparseArray.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e10) {
                throw new C0995a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: G3.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo2572a(C1494i c1494i, boolean z10);

        /* JADX INFO: renamed from: b */
        void mo2573b(C1494i c1494i);

        void delete() throws IOException;

        boolean exists() throws IOException;

        void initialize(long j10);

        void load(HashMap<String, C1494i> map, SparseArray<String> sparseArray) throws IOException;

        void storeFully(HashMap<String, C1494i> map) throws IOException;

        void storeIncremental(HashMap<String, C1494i> map) throws IOException;
    }

    public C1495j(C0996b c0996b, File file) {
        a aVar = c0996b != null ? new a(c0996b) : null;
        b bVar = new b(new File(file, "cached_content_index.exi"));
        if (aVar != null) {
            this.f4619e = aVar;
            this.f4620f = bVar;
        } else {
            int i10 = C0519d0.f1713a;
            this.f4619e = bVar;
            this.f4620f = aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1498m m2565a(DataInputStream dataInputStream) throws IOException {
        int i10 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String utf = dataInputStream.readUTF();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IOException(C1357c.m2282a(i12, "Invalid value size: "));
            }
            int iMin = Math.min(i12, 10485760);
            byte[] bArrCopyOf = C0519d0.f1718f;
            int i13 = 0;
            while (i13 != i12) {
                int i14 = i13 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i14);
                dataInputStream.readFully(bArrCopyOf, i13, iMin);
                iMin = Math.min(i12 - i14, 10485760);
                i13 = i14;
            }
            map.put(utf, bArrCopyOf);
        }
        return new C1498m(map);
    }

    /* JADX INFO: renamed from: b */
    public static void m2566b(C1498m c1498m, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setEntrySet = c1498m.f4635b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry<String, byte[]> entry : setEntrySet) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    /* JADX INFO: renamed from: c */
    public final C1494i m2567c(String str) {
        return this.f4615a.get(str);
    }

    /* JADX INFO: renamed from: d */
    public final C1494i m2568d(String str) {
        HashMap<String, C1494i> map = this.f4615a;
        C1494i c1494i = map.get(str);
        if (c1494i != null) {
            return c1494i;
        }
        SparseArray<String> sparseArray = this.f4616b;
        int size = sparseArray.size();
        int i10 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i10 < size && i10 == sparseArray.keyAt(i10)) {
                i10++;
            }
            iKeyAt = i10;
        }
        C1494i c1494i2 = new C1494i(iKeyAt, str, C1498m.f4633c);
        map.put(str, c1494i2);
        sparseArray.put(iKeyAt, str);
        this.f4618d.put(iKeyAt, true);
        this.f4619e.mo2573b(c1494i2);
        return c1494i2;
    }

    /* JADX INFO: renamed from: e */
    public final void m2569e(long j10) throws IOException {
        c cVar;
        c cVar2 = this.f4619e;
        cVar2.initialize(j10);
        c cVar3 = this.f4620f;
        if (cVar3 != null) {
            cVar3.initialize(j10);
        }
        boolean zExists = cVar2.exists();
        SparseArray<String> sparseArray = this.f4616b;
        HashMap<String, C1494i> map = this.f4615a;
        if (zExists || (cVar = this.f4620f) == null || !cVar.exists()) {
            cVar2.load(map, sparseArray);
        } else {
            this.f4620f.load(map, sparseArray);
            cVar2.storeFully(map);
        }
        c cVar4 = this.f4620f;
        if (cVar4 != null) {
            cVar4.delete();
            this.f4620f = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2570f(String str) {
        HashMap<String, C1494i> map = this.f4615a;
        C1494i c1494i = map.get(str);
        if (c1494i != null && c1494i.f4610c.isEmpty() && c1494i.f4611d.isEmpty()) {
            map.remove(str);
            SparseBooleanArray sparseBooleanArray = this.f4618d;
            int i10 = c1494i.f4608a;
            boolean z10 = sparseBooleanArray.get(i10);
            this.f4619e.mo2572a(c1494i, z10);
            SparseArray<String> sparseArray = this.f4616b;
            if (z10) {
                sparseArray.remove(i10);
                sparseBooleanArray.delete(i10);
            } else {
                sparseArray.put(i10, null);
                this.f4617c.put(i10, true);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2571g() throws IOException {
        this.f4619e.storeIncremental(this.f4615a);
        SparseBooleanArray sparseBooleanArray = this.f4617c;
        int size = sparseBooleanArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f4616b.remove(sparseBooleanArray.keyAt(i10));
        }
        sparseBooleanArray.clear();
        this.f4618d.clear();
    }

    /* JADX INFO: renamed from: G3.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements c {

        /* JADX INFO: renamed from: a */
        public final Cipher f4626a = null;

        /* JADX INFO: renamed from: b */
        public final SecretKeySpec f4627b = null;

        /* JADX INFO: renamed from: c */
        public final C0512a f4628c;

        /* JADX INFO: renamed from: d */
        public boolean f4629d;

        /* JADX INFO: renamed from: e */
        public C1501p f4630e;

        public b(File file) {
            this.f4628c = new C0512a(file);
        }

        /* JADX INFO: renamed from: c */
        public static int m2576c(C1494i c1494i, int i10) {
            int iHashCode = c1494i.f4609b.hashCode() + (c1494i.f4608a * 31);
            if (i10 < 2) {
                long jM2578a = InterfaceC1496k.m2578a(c1494i.f4612e);
                return (iHashCode * 31) + ((int) (jM2578a ^ (jM2578a >>> 32)));
            }
            return c1494i.f4612e.hashCode() + (iHashCode * 31);
        }

        /* JADX INFO: renamed from: d */
        public static C1494i m2577d(int i10, DataInputStream dataInputStream) throws IOException {
            C1498m c1498mM2565a;
            int i11 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i10 < 2) {
                long j10 = dataInputStream.readLong();
                C1497l c1497l = new C1497l();
                c1497l.m2579a(Long.valueOf(j10), ContentMetadata.KEY_CONTENT_LENGTH);
                c1498mM2565a = C1498m.f4633c.m2581b(c1497l);
            } else {
                c1498mM2565a = C1495j.m2565a(dataInputStream);
            }
            return new C1494i(i11, utf, c1498mM2565a);
        }

        @Override // p133G3.C1495j.c
        /* JADX INFO: renamed from: a */
        public final void mo2572a(C1494i c1494i, boolean z10) {
            this.f4629d = true;
        }

        @Override // p133G3.C1495j.c
        /* JADX INFO: renamed from: b */
        public final void mo2573b(C1494i c1494i) {
            this.f4629d = true;
        }

        @Override // p133G3.C1495j.c
        public final void delete() {
            C0512a c0512a = this.f4628c;
            c0512a.f1698a.delete();
            c0512a.f1699b.delete();
        }

        @Override // p133G3.C1495j.c
        public final boolean exists() {
            C0512a c0512a = this.f4628c;
            return c0512a.f1698a.exists() || c0512a.f1699b.exists();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x004e  */
        /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
        @Override // p133G3.C1495j.c
        public final void load(HashMap<String, C1494i> map, SparseArray<String> sparseArray) throws Throwable {
            DataInputStream dataInputStream;
            C1255m.m2211y(!this.f4629d);
            C0512a c0512a = this.f4628c;
            File file = c0512a.f1698a;
            File file2 = c0512a.f1698a;
            boolean zExists = file.exists();
            File file3 = c0512a.f1699b;
            if (zExists || file3.exists()) {
                DataInputStream dataInputStream2 = null;
                try {
                    if (file3.exists()) {
                        file2.delete();
                        file3.renameTo(file2);
                    }
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                    DataInputStream dataInputStream3 = new DataInputStream(bufferedInputStream);
                    try {
                        int i10 = dataInputStream3.readInt();
                        if (i10 < 0 || i10 > 2) {
                            C0519d0.m994h(dataInputStream3);
                        } else {
                            if ((dataInputStream3.readInt() & 1) != 0) {
                                Cipher cipher = this.f4626a;
                                if (cipher == null) {
                                    C0519d0.m994h(dataInputStream3);
                                } else {
                                    byte[] bArr = new byte[16];
                                    dataInputStream3.readFully(bArr);
                                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                                    try {
                                        SecretKeySpec secretKeySpec = this.f4627b;
                                        int i11 = C0519d0.f1713a;
                                        cipher.init(2, secretKeySpec, ivParameterSpec);
                                        dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                                    } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                                        throw new IllegalStateException(e10);
                                    }
                                }
                            } else {
                                dataInputStream = dataInputStream3;
                            }
                            try {
                                int i12 = dataInputStream.readInt();
                                int iM2576c = 0;
                                for (int i13 = 0; i13 < i12; i13++) {
                                    C1494i c1494iM2577d = m2577d(i10, dataInputStream);
                                    String str = c1494iM2577d.f4609b;
                                    map.put(str, c1494iM2577d);
                                    sparseArray.put(c1494iM2577d.f4608a, str);
                                    iM2576c += m2576c(c1494iM2577d, i10);
                                }
                                int i14 = dataInputStream.readInt();
                                boolean z10 = dataInputStream.read() == -1;
                                if (i14 == iM2576c && z10) {
                                    C0519d0.m994h(dataInputStream);
                                    return;
                                }
                                C0519d0.m994h(dataInputStream);
                            } catch (IOException unused) {
                                dataInputStream2 = dataInputStream;
                                if (dataInputStream2 != null) {
                                    C0519d0.m994h(dataInputStream2);
                                }
                            } catch (Throwable th2) {
                                dataInputStream2 = dataInputStream;
                                th = th2;
                                if (dataInputStream2 != null) {
                                    C0519d0.m994h(dataInputStream2);
                                }
                                throw th;
                            }
                        }
                    } catch (IOException unused2) {
                        dataInputStream2 = dataInputStream3;
                        if (dataInputStream2 != null) {
                            C0519d0.m994h(dataInputStream2);
                        }
                        map.clear();
                        sparseArray.clear();
                        file2.delete();
                        file3.delete();
                    } catch (Throwable th3) {
                        th = th3;
                        dataInputStream2 = dataInputStream3;
                        if (dataInputStream2 != null) {
                            C0519d0.m994h(dataInputStream2);
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                } catch (Throwable th4) {
                    th = th4;
                }
                map.clear();
                sparseArray.clear();
                file2.delete();
                file3.delete();
            }
        }

        @Override // p133G3.C1495j.c
        public final void storeFully(HashMap<String, C1494i> map) throws Throwable {
            C0512a c0512a = this.f4628c;
            DataOutputStream dataOutputStream = null;
            try {
                C0512a.a aVarM943a = c0512a.m943a();
                C1501p c1501p = this.f4630e;
                if (c1501p == null) {
                    this.f4630e = new C1501p(aVarM943a);
                } else {
                    c1501p.m2582a(aVarM943a);
                }
                DataOutputStream dataOutputStream2 = new DataOutputStream(this.f4630e);
                try {
                    dataOutputStream2.writeInt(2);
                    dataOutputStream2.writeInt(0);
                    dataOutputStream2.writeInt(map.size());
                    int iM2576c = 0;
                    for (C1494i c1494i : map.values()) {
                        dataOutputStream2.writeInt(c1494i.f4608a);
                        dataOutputStream2.writeUTF(c1494i.f4609b);
                        C1495j.m2566b(c1494i.f4612e, dataOutputStream2);
                        iM2576c += m2576c(c1494i, 2);
                    }
                    dataOutputStream2.writeInt(iM2576c);
                    dataOutputStream2.close();
                    c0512a.f1699b.delete();
                    int i10 = C0519d0.f1713a;
                    this.f4629d = false;
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = dataOutputStream2;
                    C0519d0.m994h(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        @Override // p133G3.C1495j.c
        public final void storeIncremental(HashMap<String, C1494i> map) throws Throwable {
            if (this.f4629d) {
                storeFully(map);
            }
        }

        @Override // p133G3.C1495j.c
        public final void initialize(long j10) {
        }
    }
}
