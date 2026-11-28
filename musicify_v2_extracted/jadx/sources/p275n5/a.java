package p275n5;

import H.C1151a;
import android.content.SharedPreferences;
import android.util.ArraySet;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.GenericDeclaration;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p040bg.f;
import p062cg.h;
import p187ig.m;
import p187ig.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f65724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f65725b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p040bg.a f65726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p040bg.c f65727d;

    /* JADX INFO: renamed from: n5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0775a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65728a;

        static {
            int[] iArr = new int[c.values().length];
            f65728a = iArr;
            try {
                iArr[c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65728a[c.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65728a[c.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65728a[c.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65728a[c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f65728a[c.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f65729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SharedPreferences.Editor f65730b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f65732d = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList f65731c = new CopyOnWriteArrayList();

        public b(a aVar, SharedPreferences.Editor editor) {
            this.f65729a = aVar;
            this.f65730b = editor;
        }

        public final void a() {
            if (this.f65732d.getAndSet(false)) {
                a aVar = this.f65729a;
                for (String str : ((HashMap) aVar.getAll()).keySet()) {
                    if (!this.f65731c.contains(str) && !a.c(str)) {
                        this.f65730b.remove(aVar.a(str));
                    }
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            a();
            this.f65730b.apply();
            b();
            this.f65731c.clear();
        }

        public final void b() {
            a aVar = this.f65729a;
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : aVar.f65725b) {
                Iterator it = this.f65731c.iterator();
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(aVar, (String) it.next());
                }
            }
        }

        public final void c(String str, byte[] bArr) {
            a aVar = this.f65729a;
            aVar.getClass();
            if (a.c(str)) {
                throw new SecurityException(A.c.d(str, " is a reserved key for the encryption keyset."));
            }
            this.f65731c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                String strA = aVar.a(str);
                try {
                    Pair pair = new Pair(strA, new String(p208jg.e.b(aVar.f65726c.a(bArr, strA.getBytes(StandardCharsets.UTF_8))), C.ASCII_NAME));
                    this.f65730b.putString((String) pair.first, (String) pair.second);
                } catch (UnsupportedEncodingException e10) {
                    throw new AssertionError(e10);
                }
            } catch (GeneralSecurityException e11) {
                throw new SecurityException("Could not encrypt data: " + e11.getMessage(), e11);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            this.f65732d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f65731c;
            a();
            try {
                return this.f65730b.commit();
            } finally {
                b();
                copyOnWriteArrayList.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(c.BOOLEAN.getId());
            byteBufferAllocate.put(z10 ? (byte) 1 : (byte) 0);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(c.FLOAT.getId());
            byteBufferAllocate.putFloat(f10);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(c.INT.getId());
            byteBufferAllocate.putInt(i10);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(c.LONG.getId());
            byteBufferAllocate.putLong(j10);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(c.STRING.getId());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            Set set2 = set;
            if (set == null) {
                ArraySet arraySet = new ArraySet();
                arraySet.add("__NULL__");
                set2 = arraySet;
            }
            ArrayList<byte[]> arrayList = new ArrayList(set2.size());
            int size = set2.size() * 4;
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                byte[] bytes = ((String) it.next()).getBytes(StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(c.STRING_SET.getId());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            a aVar = this.f65729a;
            aVar.getClass();
            if (a.c(str)) {
                throw new SecurityException(A.c.d(str, " is a reserved key for the encryption keyset."));
            }
            this.f65730b.remove(aVar.a(str));
            this.f65731c.remove(str);
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);

        private final int mId;

        c(int i10) {
            this.mId = i10;
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d AES256_SIV;
        private final p040bg.e mDeterministicAeadKeyTemplate;

        static {
            bg.e.b bVar = bg.e.b.TINK;
            q.b bVarS = q.s();
            bVarS.h();
            q.q((q) bVarS.f55534b);
            q qVarF = bVarS.f();
            f.b[] bVarArr = {new p106eg.a(p040bg.c.class)};
            HashMap map = new HashMap();
            f.b bVar2 = bVarArr[0];
            boolean zContainsKey = map.containsKey(bVar2.f36131a);
            Class<PrimitiveT> cls = bVar2.f36131a;
            if (zContainsKey) {
                throw new IllegalArgumentException(C1151a.d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls, bVar2);
            GenericDeclaration genericDeclaration = bVarArr[0].f36131a;
            Collections.unmodifiableMap(map);
            d dVar = new d(p040bg.e.a("type.googleapis.com/google.crypto.tink.AesSivKey", qVarF.toByteArray(), bVar));
            AES256_SIV = dVar;
            $VALUES = new d[]{dVar};
        }

        public d(p040bg.e eVar) {
            super("AES256_SIV", 0);
            this.mDeterministicAeadKeyTemplate = eVar;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        public final p040bg.e a() {
            return this.mDeterministicAeadKeyTemplate;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
        private static final /* synthetic */ e[] $VALUES;
        public static final e AES256_GCM;
        private final p040bg.e mAeadKeyTemplate;

        static {
            bg.e.b bVar = bg.e.b.TINK;
            m.b bVarS = m.s();
            bVarS.h();
            m.q((m) bVarS.f55534b);
            m mVarF = bVarS.f();
            f.b[] bVarArr = {new h(p040bg.a.class)};
            HashMap map = new HashMap();
            f.b bVar2 = bVarArr[0];
            boolean zContainsKey = map.containsKey(bVar2.f36131a);
            Class<PrimitiveT> cls = bVar2.f36131a;
            if (zContainsKey) {
                throw new IllegalArgumentException(C1151a.d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls, bVar2);
            GenericDeclaration genericDeclaration = bVarArr[0].f36131a;
            Collections.unmodifiableMap(map);
            e eVar = new e(p040bg.e.a("type.googleapis.com/google.crypto.tink.AesGcmKey", mVarF.toByteArray(), bVar));
            AES256_GCM = eVar;
            $VALUES = new e[]{eVar};
        }

        public e(p040bg.e eVar) {
            super("AES256_GCM", 0);
            this.mAeadKeyTemplate = eVar;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }

        public final p040bg.e a() {
            return this.mAeadKeyTemplate;
        }
    }

    public a(SharedPreferences sharedPreferences, p040bg.a aVar, p040bg.c cVar) {
        this.f65724a = sharedPreferences;
        this.f65726c = aVar;
        this.f65727d = cVar;
    }

    public static boolean c(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    public final String a(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(p208jg.e.b(this.f65727d.a(str.getBytes(StandardCharsets.UTF_8), "storeapi_encrypted_keystore".getBytes())), C.ASCII_NAME);
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not encrypt key. " + e11.getMessage(), e11);
        }
    }

    public final Object b(String str) {
        c cVar;
        if (c(str)) {
            throw new SecurityException(A.c.d(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strA = a(str);
            String string = this.f65724a.getString(strA, null);
            if (string != null) {
                byte[] bArrA = p208jg.e.a(string);
                p040bg.a aVar = this.f65726c;
                Charset charset = StandardCharsets.UTF_8;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(aVar.b(bArrA, strA.getBytes(charset)));
                byteBufferWrap.position(0);
                int i10 = byteBufferWrap.getInt();
                if (i10 == 0) {
                    cVar = c.STRING;
                } else if (i10 == 1) {
                    cVar = c.STRING_SET;
                } else if (i10 == 2) {
                    cVar = c.INT;
                } else if (i10 == 3) {
                    cVar = c.LONG;
                } else if (i10 != 4) {
                    cVar = i10 != 5 ? null : c.BOOLEAN;
                } else {
                    cVar = c.FLOAT;
                }
                switch (C0775a.f65728a[cVar.ordinal()]) {
                    case 1:
                        int i11 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i11);
                        String string2 = charset.decode(byteBufferSlice).toString();
                        if (!string2.equals("__NULL__")) {
                            return string2;
                        }
                        break;
                    case 2:
                        return Integer.valueOf(byteBufferWrap.getInt());
                    case 3:
                        return Long.valueOf(byteBufferWrap.getLong());
                    case 4:
                        return Float.valueOf(byteBufferWrap.getFloat());
                    case 5:
                        return Boolean.valueOf(byteBufferWrap.get() != 0);
                    case 6:
                        ArraySet arraySet = new ArraySet();
                        while (byteBufferWrap.hasRemaining()) {
                            int i12 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i12);
                            byteBufferWrap.position(byteBufferWrap.position() + i12);
                            arraySet.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                        }
                        if (arraySet.size() != 1 || !"__NULL__".equals(arraySet.valueAt(0))) {
                            return arraySet;
                        }
                        break;
                        break;
                    default:
                        break;
                }
            }
            return null;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not decrypt value. " + e10.getMessage(), e10);
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (c(str)) {
            throw new SecurityException(A.c.d(str, " is a reserved key for the encryption keyset."));
        }
        return this.f65724a.contains(a(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new b(this, this.f65724a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f65724a.getAll().entrySet()) {
            if (!c(entry.getKey())) {
                try {
                    String str = new String(this.f65727d.b(p208jg.e.a(entry.getKey()), "storeapi_encrypted_keystore".getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    map.put(str, b(str));
                } catch (GeneralSecurityException e10) {
                    throw new SecurityException("Could not decrypt key. " + e10.getMessage(), e10);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z10) {
        Object objB = b(str);
        return (objB == null || !(objB instanceof Boolean)) ? z10 : ((Boolean) objB).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f10) {
        Object objB = b(str);
        return (objB == null || !(objB instanceof Float)) ? f10 : ((Float) objB).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i10) {
        Object objB = b(str);
        return (objB == null || !(objB instanceof Integer)) ? i10 : ((Integer) objB).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j10) {
        Object objB = b(str);
        return (objB == null || !(objB instanceof Long)) ? j10 : ((Long) objB).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object objB = b(str);
        return (objB == null || !(objB instanceof String)) ? str2 : (String) objB;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        Object objB = b(str);
        Set<String> arraySet = objB instanceof Set ? (Set) objB : new ArraySet<>();
        return arraySet.size() > 0 ? arraySet : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f65725b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f65725b.remove(onSharedPreferenceChangeListener);
    }
}
