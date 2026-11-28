package p774n5;

import android.content.SharedPreferences;
import android.util.ArraySet;
import android.util.Pair;
import bg.AbstractC10027f;
import bg.C10026e;
import bg.InterfaceC10022a;
import bg.InterfaceC10024c;
import cg.C10344h;
import com.google.android.exoplayer2.C16311C;
import eg.C18300a;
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
import p000A.C0002c;
import p150H.C1787a;
import p696ig.C19199m;
import p696ig.C19203q;
import p717jg.C19546e;

/* JADX INFO: renamed from: n5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesC20750a implements SharedPreferences {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f67380a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f67381b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final InterfaceC10022a f67382c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC10024c f67383d;

    /* JADX INFO: renamed from: n5.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f67384a;

        static {
            int[] iArr = new int[c.values().length];
            f67384a = iArr;
            try {
                iArr[c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67384a[c.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67384a[c.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67384a[c.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67384a[c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f67384a[c.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: n5.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a */
        public final SharedPreferencesC20750a f67385a;

        /* JADX INFO: renamed from: b */
        public final SharedPreferences.Editor f67386b;

        /* JADX INFO: renamed from: d */
        public final AtomicBoolean f67388d = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c */
        public final CopyOnWriteArrayList f67387c = new CopyOnWriteArrayList();

        public b(SharedPreferencesC20750a sharedPreferencesC20750a, SharedPreferences.Editor editor) {
            this.f67385a = sharedPreferencesC20750a;
            this.f67386b = editor;
        }

        /* JADX INFO: renamed from: a */
        public final void m27338a() {
            if (this.f67388d.getAndSet(false)) {
                SharedPreferencesC20750a sharedPreferencesC20750a = this.f67385a;
                for (String str : ((HashMap) sharedPreferencesC20750a.getAll()).keySet()) {
                    if (!this.f67387c.contains(str) && !SharedPreferencesC20750a.m27335c(str)) {
                        this.f67386b.remove(sharedPreferencesC20750a.m27336a(str));
                    }
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            m27338a();
            this.f67386b.apply();
            m27339b();
            this.f67387c.clear();
        }

        /* JADX INFO: renamed from: b */
        public final void m27339b() {
            SharedPreferencesC20750a sharedPreferencesC20750a = this.f67385a;
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : sharedPreferencesC20750a.f67381b) {
                Iterator it = this.f67387c.iterator();
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC20750a, (String) it.next());
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m27340c(String str, byte[] bArr) {
            SharedPreferencesC20750a sharedPreferencesC20750a = this.f67385a;
            sharedPreferencesC20750a.getClass();
            if (SharedPreferencesC20750a.m27335c(str)) {
                throw new SecurityException(C0002c.m10d(str, " is a reserved key for the encryption keyset."));
            }
            this.f67387c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                String strM27336a = sharedPreferencesC20750a.m27336a(str);
                try {
                    Pair pair = new Pair(strM27336a, new String(C19546e.m25920b(sharedPreferencesC20750a.f67382c.mo14261a(bArr, strM27336a.getBytes(StandardCharsets.UTF_8))), C16311C.ASCII_NAME));
                    this.f67386b.putString((String) pair.first, (String) pair.second);
                } catch (UnsupportedEncodingException e10) {
                    throw new AssertionError(e10);
                }
            } catch (GeneralSecurityException e11) {
                throw new SecurityException("Could not encrypt data: " + e11.getMessage(), e11);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            this.f67388d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f67387c;
            m27338a();
            try {
                return this.f67386b.commit();
            } finally {
                m27339b();
                copyOnWriteArrayList.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(c.BOOLEAN.getId());
            byteBufferAllocate.put(z10 ? (byte) 1 : (byte) 0);
            m27340c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(c.FLOAT.getId());
            byteBufferAllocate.putFloat(f10);
            m27340c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(c.INT.getId());
            byteBufferAllocate.putInt(i10);
            m27340c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(c.LONG.getId());
            byteBufferAllocate.putLong(j10);
            m27340c(str, byteBufferAllocate.array());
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
            m27340c(str, byteBufferAllocate.array());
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
            m27340c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            SharedPreferencesC20750a sharedPreferencesC20750a = this.f67385a;
            sharedPreferencesC20750a.getClass();
            if (SharedPreferencesC20750a.m27335c(str)) {
                throw new SecurityException(C0002c.m10d(str, " is a reserved key for the encryption keyset."));
            }
            this.f67386b.remove(sharedPreferencesC20750a.m27336a(str));
            this.f67387c.remove(str);
            return this;
        }
    }

    /* JADX INFO: renamed from: n5.a$c */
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
    /* JADX INFO: renamed from: n5.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d AES256_SIV;
        private final C10026e mDeterministicAeadKeyTemplate;

        static {
            C10026e.b bVar = C10026e.b.TINK;
            C19203q.b bVarM25550s = C19203q.m25550s();
            bVarM25550s.m23008h();
            C19203q.m25549q((C19203q) bVarM25550s.f57008b);
            C19203q c19203qM23006f = bVarM25550s.m23006f();
            AbstractC10027f.b[] bVarArr = {new C18300a(InterfaceC10024c.class)};
            HashMap map = new HashMap();
            AbstractC10027f.b bVar2 = bVarArr[0];
            boolean zContainsKey = map.containsKey(bVar2.f36692a);
            Class<PrimitiveT> cls = bVar2.f36692a;
            if (zContainsKey) {
                throw new IllegalArgumentException(C1787a.m3018d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls, bVar2);
            GenericDeclaration genericDeclaration = bVarArr[0].f36692a;
            Collections.unmodifiableMap(map);
            d dVar = new d(C10026e.m14266a("type.googleapis.com/google.crypto.tink.AesSivKey", c19203qM23006f.toByteArray(), bVar));
            AES256_SIV = dVar;
            $VALUES = new d[]{dVar};
        }

        public d(C10026e c10026e) {
            super("AES256_SIV", 0);
            this.mDeterministicAeadKeyTemplate = c10026e;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final C10026e m27341a() {
            return this.mDeterministicAeadKeyTemplate;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: n5.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
        private static final /* synthetic */ e[] $VALUES;
        public static final e AES256_GCM;
        private final C10026e mAeadKeyTemplate;

        static {
            C10026e.b bVar = C10026e.b.TINK;
            C19199m.b bVarM25529s = C19199m.m25529s();
            bVarM25529s.m23008h();
            C19199m.m25528q((C19199m) bVarM25529s.f57008b);
            C19199m c19199mM23006f = bVarM25529s.m23006f();
            AbstractC10027f.b[] bVarArr = {new C10344h(InterfaceC10022a.class)};
            HashMap map = new HashMap();
            AbstractC10027f.b bVar2 = bVarArr[0];
            boolean zContainsKey = map.containsKey(bVar2.f36692a);
            Class<PrimitiveT> cls = bVar2.f36692a;
            if (zContainsKey) {
                throw new IllegalArgumentException(C1787a.m3018d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls, bVar2);
            GenericDeclaration genericDeclaration = bVarArr[0].f36692a;
            Collections.unmodifiableMap(map);
            e eVar = new e(C10026e.m14266a("type.googleapis.com/google.crypto.tink.AesGcmKey", c19199mM23006f.toByteArray(), bVar));
            AES256_GCM = eVar;
            $VALUES = new e[]{eVar};
        }

        public e(C10026e c10026e) {
            super("AES256_GCM", 0);
            this.mAeadKeyTemplate = c10026e;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final C10026e m27342a() {
            return this.mAeadKeyTemplate;
        }
    }

    public SharedPreferencesC20750a(SharedPreferences sharedPreferences, InterfaceC10022a interfaceC10022a, InterfaceC10024c interfaceC10024c) {
        this.f67380a = sharedPreferences;
        this.f67382c = interfaceC10022a;
        this.f67383d = interfaceC10024c;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m27335c(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m27336a(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(C19546e.m25920b(this.f67383d.mo14263a(str.getBytes(StandardCharsets.UTF_8), "storeapi_encrypted_keystore".getBytes())), C16311C.ASCII_NAME);
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not encrypt key. " + e11.getMessage(), e11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m27337b(String str) {
        c cVar;
        if (m27335c(str)) {
            throw new SecurityException(C0002c.m10d(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strM27336a = m27336a(str);
            String string = this.f67380a.getString(strM27336a, null);
            if (string != null) {
                byte[] bArrM25919a = C19546e.m25919a(string);
                InterfaceC10022a interfaceC10022a = this.f67382c;
                Charset charset = StandardCharsets.UTF_8;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(interfaceC10022a.mo14262b(bArrM25919a, strM27336a.getBytes(charset)));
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
                switch (a.f67384a[cVar.ordinal()]) {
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
        if (m27335c(str)) {
            throw new SecurityException(C0002c.m10d(str, " is a reserved key for the encryption keyset."));
        }
        return this.f67380a.contains(m27336a(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new b(this, this.f67380a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f67380a.getAll().entrySet()) {
            if (!m27335c(entry.getKey())) {
                try {
                    String str = new String(this.f67383d.mo14264b(C19546e.m25919a(entry.getKey()), "storeapi_encrypted_keystore".getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    map.put(str, m27337b(str));
                } catch (GeneralSecurityException e10) {
                    throw new SecurityException("Could not decrypt key. " + e10.getMessage(), e10);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z10) {
        Object objM27337b = m27337b(str);
        return (objM27337b == null || !(objM27337b instanceof Boolean)) ? z10 : ((Boolean) objM27337b).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f10) {
        Object objM27337b = m27337b(str);
        return (objM27337b == null || !(objM27337b instanceof Float)) ? f10 : ((Float) objM27337b).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i10) {
        Object objM27337b = m27337b(str);
        return (objM27337b == null || !(objM27337b instanceof Integer)) ? i10 : ((Integer) objM27337b).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j10) {
        Object objM27337b = m27337b(str);
        return (objM27337b == null || !(objM27337b instanceof Long)) ? j10 : ((Long) objM27337b).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object objM27337b = m27337b(str);
        return (objM27337b == null || !(objM27337b instanceof String)) ? str2 : (String) objM27337b;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        Object objM27337b = m27337b(str);
        Set<String> arraySet = objM27337b instanceof Set ? (Set) objM27337b : new ArraySet<>();
        return arraySet.size() > 0 ? arraySet : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f67381b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f67381b.remove(onSharedPreferenceChangeListener);
    }
}
