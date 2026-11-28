package G3;

import C3.C0983a;
import C3.d0;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, i> f4594a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<String> f4595b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f4596c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseBooleanArray f4597d = new SparseBooleanArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f4598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f4599f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String[] f4600e = {"id", "key", TtmlNode.TAG_METADATA};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E3.b f4601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseArray<i> f4602b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f4604d;

        public a(E3.b bVar) {
            this.f4601a = bVar;
        }

        @Override // G3.j.c
        public final void a(i iVar, boolean z10) {
            SparseArray<i> sparseArray = this.f4602b;
            int i10 = iVar.f4587a;
            if (z10) {
                sparseArray.delete(i10);
            } else {
                sparseArray.put(i10, null);
            }
        }

        @Override // G3.j.c
        public final void b(i iVar) {
            this.f4602b.put(iVar.f4587a, iVar);
        }

        public final void c(SQLiteDatabase sQLiteDatabase, i iVar) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            j.b(iVar.f4591e, new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(iVar.f4587a));
            contentValues.put("key", iVar.f4588b);
            contentValues.put(TtmlNode.TAG_METADATA, byteArray);
            String str = this.f4604d;
            str.getClass();
            sQLiteDatabase.replaceOrThrow(str, null, contentValues);
        }

        public final void d(SQLiteDatabase sQLiteDatabase) throws E3.a {
            String str = this.f4603c;
            str.getClass();
            E3.c.b(sQLiteDatabase, 1, str);
            String str2 = this.f4604d;
            str2.getClass();
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f4604d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // G3.j.c
        public final void delete() throws E3.a {
            E3.b bVar = this.f4601a;
            String str = this.f4603c;
            str.getClass();
            try {
                String strConcat = "ExoPlayerCacheIndex".concat(str);
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    int i10 = E3.c.f3175a;
                    try {
                        int i11 = d0.f1720a;
                        if (DatabaseUtils.queryNumEntries(writableDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0) {
                            writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                        }
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + strConcat);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (SQLException e10) {
                        throw new E3.a(e10);
                    }
                } catch (Throwable th2) {
                    writableDatabase.endTransaction();
                    throw th2;
                }
            } catch (SQLException e11) {
                throw new E3.a(e11);
            }
        }

        @Override // G3.j.c
        public final boolean exists() throws E3.a {
            try {
                SQLiteDatabase readableDatabase = this.f4601a.getReadableDatabase();
                String str = this.f4603c;
                str.getClass();
                return E3.c.a(readableDatabase, 1, str) != -1;
            } catch (SQLException e10) {
                throw new E3.a(e10);
            }
        }

        @Override // G3.j.c
        public final void initialize(long j10) {
            String hexString = Long.toHexString(j10);
            this.f4603c = hexString;
            this.f4604d = A.b.e("ExoPlayerCacheIndex", hexString);
        }

        @Override // G3.j.c
        public final void load(HashMap<String, i> map, SparseArray<String> sparseArray) throws IOException {
            E3.b bVar = this.f4601a;
            F3.m.y(this.f4602b.size() == 0);
            try {
                SQLiteDatabase readableDatabase = bVar.getReadableDatabase();
                String str = this.f4603c;
                str.getClass();
                if (E3.c.a(readableDatabase, 1, str) != 1) {
                    SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        d(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th2) {
                        writableDatabase.endTransaction();
                        throw th2;
                    }
                }
                SQLiteDatabase readableDatabase2 = bVar.getReadableDatabase();
                String str2 = this.f4604d;
                str2.getClass();
                Cursor cursorQuery = readableDatabase2.query(str2, f4600e, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    try {
                        int i10 = cursorQuery.getInt(0);
                        String string = cursorQuery.getString(1);
                        string.getClass();
                        map.put(string, new i(i10, string, j.a(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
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
                throw new E3.a(e10);
            }
        }

        @Override // G3.j.c
        public final void storeFully(HashMap<String, i> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.f4601a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    d(writableDatabase);
                    Iterator<i> it = map.values().iterator();
                    while (it.hasNext()) {
                        c(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f4602b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e10) {
                throw new E3.a(e10);
            }
        }

        @Override // G3.j.c
        public final void storeIncremental(HashMap<String, i> map) throws IOException {
            SparseArray<i> sparseArray = this.f4602b;
            if (sparseArray.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f4601a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    try {
                        i iVarValueAt = sparseArray.valueAt(i10);
                        if (iVarValueAt == null) {
                            int iKeyAt = sparseArray.keyAt(i10);
                            String str = this.f4604d;
                            str.getClass();
                            writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                        } else {
                            c(writableDatabase, iVarValueAt);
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
                throw new E3.a(e10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(i iVar, boolean z10);

        void b(i iVar);

        void delete() throws IOException;

        boolean exists() throws IOException;

        void initialize(long j10);

        void load(HashMap<String, i> map, SparseArray<String> sparseArray) throws IOException;

        void storeFully(HashMap<String, i> map) throws IOException;

        void storeIncremental(HashMap<String, i> map) throws IOException;
    }

    public j(E3.b bVar, File file) {
        a aVar = bVar != null ? new a(bVar) : null;
        b bVar2 = new b(new File(file, "cached_content_index.exi"));
        if (aVar != null) {
            this.f4598e = aVar;
            this.f4599f = bVar2;
        } else {
            int i10 = d0.f1720a;
            this.f4598e = bVar2;
            this.f4599f = aVar;
        }
    }

    public static m a(DataInputStream dataInputStream) throws IOException {
        int i10 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String utf = dataInputStream.readUTF();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IOException(F9.c.a(i12, "Invalid value size: "));
            }
            int iMin = Math.min(i12, 10485760);
            byte[] bArrCopyOf = d0.f1725f;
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
        return new m(map);
    }

    public static void b(m mVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setEntrySet = mVar.f4614b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry<String, byte[]> entry : setEntrySet) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    public final i c(String str) {
        return this.f4594a.get(str);
    }

    public final i d(String str) {
        HashMap<String, i> map = this.f4594a;
        i iVar = map.get(str);
        if (iVar != null) {
            return iVar;
        }
        SparseArray<String> sparseArray = this.f4595b;
        int size = sparseArray.size();
        int i10 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i10 < size && i10 == sparseArray.keyAt(i10)) {
                i10++;
            }
            iKeyAt = i10;
        }
        i iVar2 = new i(iKeyAt, str, m.f4612c);
        map.put(str, iVar2);
        sparseArray.put(iKeyAt, str);
        this.f4597d.put(iKeyAt, true);
        this.f4598e.b(iVar2);
        return iVar2;
    }

    public final void e(long j10) throws IOException {
        c cVar;
        c cVar2 = this.f4598e;
        cVar2.initialize(j10);
        c cVar3 = this.f4599f;
        if (cVar3 != null) {
            cVar3.initialize(j10);
        }
        boolean zExists = cVar2.exists();
        SparseArray<String> sparseArray = this.f4595b;
        HashMap<String, i> map = this.f4594a;
        if (zExists || (cVar = this.f4599f) == null || !cVar.exists()) {
            cVar2.load(map, sparseArray);
        } else {
            this.f4599f.load(map, sparseArray);
            cVar2.storeFully(map);
        }
        c cVar4 = this.f4599f;
        if (cVar4 != null) {
            cVar4.delete();
            this.f4599f = null;
        }
    }

    public final void f(String str) {
        HashMap<String, i> map = this.f4594a;
        i iVar = map.get(str);
        if (iVar != null && iVar.f4589c.isEmpty() && iVar.f4590d.isEmpty()) {
            map.remove(str);
            SparseBooleanArray sparseBooleanArray = this.f4597d;
            int i10 = iVar.f4587a;
            boolean z10 = sparseBooleanArray.get(i10);
            this.f4598e.a(iVar, z10);
            SparseArray<String> sparseArray = this.f4595b;
            if (z10) {
                sparseArray.remove(i10);
                sparseBooleanArray.delete(i10);
            } else {
                sparseArray.put(i10, null);
                this.f4596c.put(i10, true);
            }
        }
    }

    public final void g() throws IOException {
        this.f4598e.storeIncremental(this.f4594a);
        SparseBooleanArray sparseBooleanArray = this.f4596c;
        int size = sparseBooleanArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f4595b.remove(sparseBooleanArray.keyAt(i10));
        }
        sparseBooleanArray.clear();
        this.f4597d.clear();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Cipher f4605a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SecretKeySpec f4606b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0983a f4607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p f4609e;

        public b(File file) {
            this.f4607c = new C0983a(file);
        }

        public static int c(i iVar, int i10) {
            int iHashCode = iVar.f4588b.hashCode() + (iVar.f4587a * 31);
            if (i10 < 2) {
                long jA = k.a(iVar.f4591e);
                return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
            }
            return iVar.f4591e.hashCode() + (iHashCode * 31);
        }

        public static i d(int i10, DataInputStream dataInputStream) throws IOException {
            m mVarA;
            int i11 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i10 < 2) {
                long j10 = dataInputStream.readLong();
                l lVar = new l();
                lVar.a(Long.valueOf(j10), ContentMetadata.KEY_CONTENT_LENGTH);
                mVarA = m.f4612c.b(lVar);
            } else {
                mVarA = j.a(dataInputStream);
            }
            return new i(i11, utf, mVarA);
        }

        @Override // G3.j.c
        public final void a(i iVar, boolean z10) {
            this.f4608d = true;
        }

        @Override // G3.j.c
        public final void b(i iVar) {
            this.f4608d = true;
        }

        @Override // G3.j.c
        public final void delete() {
            C0983a c0983a = this.f4607c;
            c0983a.f1705a.delete();
            c0983a.f1706b.delete();
        }

        @Override // G3.j.c
        public final boolean exists() {
            C0983a c0983a = this.f4607c;
            return c0983a.f1705a.exists() || c0983a.f1706b.exists();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x004e  */
        /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
        @Override // G3.j.c
        public final void load(HashMap<String, i> map, SparseArray<String> sparseArray) throws Throwable {
            DataInputStream dataInputStream;
            F3.m.y(!this.f4608d);
            C0983a c0983a = this.f4607c;
            File file = c0983a.f1705a;
            File file2 = c0983a.f1705a;
            boolean zExists = file.exists();
            File file3 = c0983a.f1706b;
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
                            d0.h(dataInputStream3);
                        } else {
                            if ((dataInputStream3.readInt() & 1) != 0) {
                                Cipher cipher = this.f4605a;
                                if (cipher == null) {
                                    d0.h(dataInputStream3);
                                } else {
                                    byte[] bArr = new byte[16];
                                    dataInputStream3.readFully(bArr);
                                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                                    try {
                                        SecretKeySpec secretKeySpec = this.f4606b;
                                        int i11 = d0.f1720a;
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
                                int iC = 0;
                                for (int i13 = 0; i13 < i12; i13++) {
                                    i iVarD = d(i10, dataInputStream);
                                    String str = iVarD.f4588b;
                                    map.put(str, iVarD);
                                    sparseArray.put(iVarD.f4587a, str);
                                    iC += c(iVarD, i10);
                                }
                                int i14 = dataInputStream.readInt();
                                boolean z10 = dataInputStream.read() == -1;
                                if (i14 == iC && z10) {
                                    d0.h(dataInputStream);
                                    return;
                                }
                                d0.h(dataInputStream);
                            } catch (IOException unused) {
                                dataInputStream2 = dataInputStream;
                                if (dataInputStream2 != null) {
                                    d0.h(dataInputStream2);
                                }
                            } catch (Throwable th2) {
                                dataInputStream2 = dataInputStream;
                                th = th2;
                                if (dataInputStream2 != null) {
                                    d0.h(dataInputStream2);
                                }
                                throw th;
                            }
                        }
                    } catch (IOException unused2) {
                        dataInputStream2 = dataInputStream3;
                        if (dataInputStream2 != null) {
                            d0.h(dataInputStream2);
                        }
                        map.clear();
                        sparseArray.clear();
                        file2.delete();
                        file3.delete();
                    } catch (Throwable th3) {
                        th = th3;
                        dataInputStream2 = dataInputStream3;
                        if (dataInputStream2 != null) {
                            d0.h(dataInputStream2);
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

        @Override // G3.j.c
        public final void storeFully(HashMap<String, i> map) throws Throwable {
            C0983a c0983a = this.f4607c;
            DataOutputStream dataOutputStream = null;
            try {
                C0983a.C0017a c0017aA = c0983a.a();
                p pVar = this.f4609e;
                if (pVar == null) {
                    this.f4609e = new p(c0017aA);
                } else {
                    pVar.a(c0017aA);
                }
                DataOutputStream dataOutputStream2 = new DataOutputStream(this.f4609e);
                try {
                    dataOutputStream2.writeInt(2);
                    dataOutputStream2.writeInt(0);
                    dataOutputStream2.writeInt(map.size());
                    int iC = 0;
                    for (i iVar : map.values()) {
                        dataOutputStream2.writeInt(iVar.f4587a);
                        dataOutputStream2.writeUTF(iVar.f4588b);
                        j.b(iVar.f4591e, dataOutputStream2);
                        iC += c(iVar, 2);
                    }
                    dataOutputStream2.writeInt(iC);
                    dataOutputStream2.close();
                    c0983a.f1706b.delete();
                    int i10 = d0.f1720a;
                    this.f4608d = false;
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = dataOutputStream2;
                    d0.h(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        @Override // G3.j.c
        public final void storeIncremental(HashMap<String, i> map) throws Throwable {
            if (this.f4608d) {
                storeFully(map);
            }
        }

        @Override // G3.j.c
        public final void initialize(long j10) {
        }
    }
}
