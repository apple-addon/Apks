package com.google.protobuf;

import com.apple.android.music.playback.model.PlaybackSource;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import p118F9.C1364j;
import p138G8.C1592m;
import p150H.C1787a;
import p195J3.C2446B;

/* JADX INFO: renamed from: com.google.protobuf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18007q {

    /* JADX INFO: renamed from: a */
    public static final Logger f57872a = Logger.getLogger(C18007q.class.getName());

    /* JADX INFO: renamed from: b */
    public static final int[] f57873b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final b[] f57874c = new b[0];

    /* JADX INFO: renamed from: d */
    public static final g[] f57875d = new g[0];

    /* JADX INFO: renamed from: e */
    public static final e[] f57876e = new e[0];

    /* JADX INFO: renamed from: f */
    public static final l[] f57877f = new l[0];

    /* JADX INFO: renamed from: g */
    public static final k[] f57878g = new k[0];

    /* JADX INFO: renamed from: com.google.protobuf.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57879a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f57880b;

        static {
            int[] iArr = new int[g.b.values().length];
            f57880b = iArr;
            try {
                iArr[g.b.ENUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57880b[g.b.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[g.c.values().length];
            f57879a = iArr2;
            try {
                iArr2[g.c.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57879a[g.c.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57879a[g.c.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57879a[g.c.UINT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57879a[g.c.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57879a[g.c.INT64.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57879a[g.c.SINT64.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57879a[g.c.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57879a[g.c.UINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57879a[g.c.FIXED64.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57879a[g.c.FLOAT.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57879a[g.c.DOUBLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57879a[g.c.BOOL.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57879a[g.c.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57879a[g.c.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57879a[g.c.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f57879a[g.c.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f57879a[g.c.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Set<h> f57892a;

        /* JADX INFO: renamed from: c */
        public final HashMap f57894c = new HashMap();

        /* JADX INFO: renamed from: b */
        public final boolean f57893b = true;

        /* JADX INFO: renamed from: com.google.protobuf.q$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends i {

            /* JADX INFO: renamed from: a */
            public final String f57895a;

            /* JADX INFO: renamed from: b */
            public final String f57896b;

            /* JADX INFO: renamed from: c */
            public final h f57897c;

            public a(String str, String str2, h hVar) {
                this.f57897c = hVar;
                this.f57896b = str2;
                this.f57895a = str;
            }

            @Override // com.google.protobuf.C18007q.i
            /* JADX INFO: renamed from: a */
            public final h mo23940a() {
                return this.f57897c;
            }

            @Override // com.google.protobuf.C18007q.i
            /* JADX INFO: renamed from: e */
            public final String mo23941e() {
                return this.f57896b;
            }

            @Override // com.google.protobuf.C18007q.i
            /* JADX INFO: renamed from: g */
            public final String mo23942g() {
                return this.f57895a;
            }

            @Override // com.google.protobuf.C18007q.i
            /* JADX INFO: renamed from: n */
            public final InterfaceC17982d0 mo23943n() {
                return this.f57897c.f57926a;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: com.google.protobuf.q$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b {
            private static final /* synthetic */ b[] $VALUES;
            public static final b AGGREGATES_ONLY;
            public static final b ALL_SYMBOLS;
            public static final b TYPES_ONLY;

            static {
                b bVar = new b("TYPES_ONLY", 0);
                TYPES_ONLY = bVar;
                b bVar2 = new b("AGGREGATES_ONLY", 1);
                AGGREGATES_ONLY = bVar2;
                b bVar3 = new b("ALL_SYMBOLS", 2);
                ALL_SYMBOLS = bVar3;
                $VALUES = new b[]{bVar, bVar2, bVar3};
            }

            public b() {
                throw null;
            }

            public static b valueOf(String str) {
                return (b) Enum.valueOf(b.class, str);
            }

            public static b[] values() {
                return (b[]) $VALUES.clone();
            }
        }

        public c(h[] hVarArr) {
            this.f57892a = Collections.newSetFromMap(new IdentityHashMap(hVarArr.length));
            for (h hVar : hVarArr) {
                this.f57892a.add(hVar);
                m23954d(hVar);
            }
            for (h hVar2 : this.f57892a) {
                try {
                    m23951a(hVar2, hVar2.f57926a.m23796b());
                } catch (d e10) {
                    throw new AssertionError(e10);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m23951a(h hVar, String str) throws d {
            String strSubstring;
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                strSubstring = str;
            } else {
                m23951a(hVar, str.substring(0, iLastIndexOf));
                strSubstring = str.substring(iLastIndexOf + 1);
            }
            a aVar = new a(strSubstring, str, hVar);
            HashMap map = this.f57894c;
            i iVar = (i) map.put(str, aVar);
            if (iVar != null) {
                map.put(str, iVar);
                if (iVar instanceof a) {
                    return;
                }
                StringBuilder sbM3022h = C1787a.m3022h("\"", strSubstring, "\" is already defined (as something other than a package) in file \"");
                sbM3022h.append(iVar.mo23940a().f57926a.getName());
                sbM3022h.append("\".");
                throw new d(hVar, sbM3022h.toString());
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m23952b(i iVar) throws d {
            String strMo23942g = iVar.mo23942g();
            if (strMo23942g.length() == 0) {
                throw new d(iVar, "Missing name.");
            }
            for (int i10 = 0; i10 < strMo23942g.length(); i10++) {
                char cCharAt = strMo23942g.charAt(i10);
                if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && cCharAt != '_' && ('0' > cCharAt || cCharAt > '9' || i10 <= 0))) {
                    throw new d(iVar, C1364j.m2297c("\"", strMo23942g, "\" is not a valid identifier."));
                }
            }
            String strMo23941e = iVar.mo23941e();
            HashMap map = this.f57894c;
            i iVar2 = (i) map.put(strMo23941e, iVar);
            if (iVar2 != null) {
                map.put(strMo23941e, iVar2);
                if (iVar.mo23940a() != iVar2.mo23940a()) {
                    StringBuilder sbM3022h = C1787a.m3022h("\"", strMo23941e, "\" is already defined in file \"");
                    sbM3022h.append(iVar2.mo23940a().f57926a.getName());
                    sbM3022h.append("\".");
                    throw new d(iVar, sbM3022h.toString());
                }
                int iLastIndexOf = strMo23941e.lastIndexOf(46);
                if (iLastIndexOf == -1) {
                    throw new d(iVar, C1364j.m2297c("\"", strMo23941e, "\" is already defined."));
                }
                throw new d(iVar, "\"" + strMo23941e.substring(iLastIndexOf + 1) + "\" is already defined in \"" + strMo23941e.substring(0, iLastIndexOf) + "\".");
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
        
            if ((r0 instanceof com.google.protobuf.C18007q.l) != false) goto L23;
         */
        /* JADX INFO: renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final i m23953c(String str, b bVar) {
            i iVar = (i) this.f57894c.get(str);
            if (iVar != null) {
                if (bVar == b.ALL_SYMBOLS || (bVar == b.TYPES_ONLY && ((iVar instanceof b) || (iVar instanceof e)))) {
                    return iVar;
                }
                if (bVar == b.AGGREGATES_ONLY) {
                    if (!(iVar instanceof b)) {
                        if (!(iVar instanceof e)) {
                            if (!(iVar instanceof a)) {
                            }
                        }
                    }
                    return iVar;
                }
            }
            Iterator<h> it = this.f57892a.iterator();
            while (it.hasNext()) {
                i iVar2 = (i) it.next().f57932g.f57894c.get(str);
                if (iVar2 != null) {
                    if (bVar != b.ALL_SYMBOLS) {
                        if (bVar == b.TYPES_ONLY && ((iVar2 instanceof b) || (iVar2 instanceof e))) {
                            return iVar2;
                        }
                        if (bVar != b.AGGREGATES_ONLY || (!(iVar2 instanceof b) && !(iVar2 instanceof e) && !(iVar2 instanceof a) && !(iVar2 instanceof l))) {
                        }
                    }
                    return iVar2;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public final void m23954d(h hVar) {
            for (h hVar2 : Collections.unmodifiableList(Arrays.asList(hVar.f57931f))) {
                if (this.f57892a.add(hVar2)) {
                    m23954d(hVar2);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final i m23955e(String str, i iVar, b bVar) throws d {
            i iVarM23953c;
            String string;
            if (str.startsWith(".")) {
                string = str.substring(1);
                iVarM23953c = m23953c(string, bVar);
            } else {
                int iIndexOf = str.indexOf(46);
                String strSubstring = iIndexOf == -1 ? str : str.substring(0, iIndexOf);
                StringBuilder sb2 = new StringBuilder(iVar.mo23941e());
                while (true) {
                    int iLastIndexOf = sb2.lastIndexOf(".");
                    if (iLastIndexOf == -1) {
                        iVarM23953c = m23953c(str, bVar);
                        string = str;
                        break;
                    }
                    int i10 = iLastIndexOf + 1;
                    sb2.setLength(i10);
                    sb2.append(strSubstring);
                    i iVarM23953c2 = m23953c(sb2.toString(), b.AGGREGATES_ONLY);
                    if (iVarM23953c2 != null) {
                        if (iIndexOf != -1) {
                            sb2.setLength(i10);
                            sb2.append(str);
                            iVarM23953c = m23953c(sb2.toString(), bVar);
                        } else {
                            iVarM23953c = iVarM23953c2;
                        }
                        string = sb2.toString();
                        break;
                    }
                    sb2.setLength(iLastIndexOf);
                }
            }
            if (iVarM23953c != null) {
                return iVarM23953c;
            }
            if (!this.f57893b || bVar != b.TYPES_ONLY) {
                throw new d(iVar, C1364j.m2297c("\"", str, "\" is not defined."));
            }
            C18007q.f57872a.warning("The descriptor for message type \"" + str + "\" cannot be found and a placeholder is created for it");
            b bVar2 = new b(string);
            this.f57892a.add(bVar2.f57883c);
            return bVar2;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends i implements C17949K.d<f> {

        /* JADX INFO: renamed from: a */
        public final C18005p.b f57899a;

        /* JADX INFO: renamed from: b */
        public final String f57900b;

        /* JADX INFO: renamed from: c */
        public final h f57901c;

        /* JADX INFO: renamed from: d */
        public final f[] f57902d;

        /* JADX INFO: renamed from: e */
        public final f[] f57903e;

        /* JADX INFO: renamed from: f */
        public final int f57904f;

        /* JADX INFO: renamed from: g */
        public HashMap f57905g = null;

        /* JADX INFO: renamed from: h */
        public ReferenceQueue<f> f57906h = null;

        /* JADX INFO: renamed from: com.google.protobuf.q$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends WeakReference<f> {

            /* JADX INFO: renamed from: a */
            public final int f57907a;

            public a(int i10, f fVar) {
                super(fVar);
                this.f57907a = i10;
            }
        }

        public e(C18005p.b bVar, h hVar, b bVar2) throws d {
            this.f57899a = bVar;
            this.f57900b = C18007q.m23939a(hVar, bVar2, bVar.getName());
            this.f57901c = hVar;
            if (bVar.f57536c.size() == 0) {
                throw new d(this, "Enums must contain at least one value.");
            }
            this.f57902d = new f[bVar.f57536c.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < bVar.f57536c.size(); i11++) {
                this.f57902d[i11] = new f(bVar.f57536c.get(i11), hVar, this, i11);
            }
            f[] fVarArr = (f[]) this.f57902d.clone();
            this.f57903e = fVarArr;
            Arrays.sort(fVarArr, f.f57908e);
            for (int i12 = 1; i12 < bVar.f57536c.size(); i12++) {
                f[] fVarArr2 = this.f57903e;
                f fVar = fVarArr2[i10];
                f fVar2 = fVarArr2[i12];
                if (fVar.f57910b.f57575c != fVar2.f57910b.f57575c) {
                    i10++;
                    fVarArr2[i10] = fVar2;
                }
            }
            int i13 = i10 + 1;
            this.f57904f = i13;
            Arrays.fill(this.f57903e, i13, bVar.f57536c.size(), (Object) null);
            hVar.f57932g.m23952b(this);
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: a */
        public final h mo23940a() {
            return this.f57901c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: e */
        public final String mo23941e() {
            return this.f57900b;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: g */
        public final String mo23942g() {
            return this.f57899a.getName();
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: n */
        public final InterfaceC17982d0 mo23943n() {
            return this.f57899a;
        }

        /* JADX INFO: renamed from: o */
        public final f m23956o(int i10) {
            int i11 = this.f57904f - 1;
            int i12 = 0;
            while (i12 <= i11) {
                int i13 = (i12 + i11) / 2;
                f fVar = this.f57903e[i13];
                int i14 = fVar.f57910b.f57575c;
                if (i10 < i14) {
                    i11 = i13 - 1;
                } else {
                    if (i10 <= i14) {
                        return fVar;
                    }
                    i12 = i13 + 1;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: p */
        public final f m23957p(int i10) {
            f fVar;
            f fVarM23956o = m23956o(i10);
            if (fVarM23956o != null) {
                return fVarM23956o;
            }
            synchronized (this) {
                try {
                    if (this.f57906h == null) {
                        this.f57906h = new ReferenceQueue<>();
                        this.f57905g = new HashMap();
                    } else {
                        while (true) {
                            a aVar = (a) this.f57906h.poll();
                            if (aVar == null) {
                                break;
                            }
                            this.f57905g.remove(Integer.valueOf(aVar.f57907a));
                        }
                    }
                    WeakReference weakReference = (WeakReference) this.f57905g.get(Integer.valueOf(i10));
                    fVar = weakReference == null ? null : (f) weakReference.get();
                    if (fVar == null) {
                        fVar = new f(this, Integer.valueOf(i10));
                        this.f57905g.put(Integer.valueOf(i10), new a(i10, fVar));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return fVar;
        }

        /* JADX INFO: renamed from: q */
        public final List<f> m23958q() {
            return Collections.unmodifiableList(Arrays.asList(this.f57902d));
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends i implements Comparable<g>, C17935D.c<g> {

        /* JADX INFO: renamed from: y */
        public static final C17967T0.b[] f57913y = C17967T0.b.values();

        /* JADX INFO: renamed from: a */
        public final int f57914a;

        /* JADX INFO: renamed from: b */
        public final C18005p.g f57915b;

        /* JADX INFO: renamed from: c */
        public final String f57916c;

        /* JADX INFO: renamed from: d */
        public final h f57917d;

        /* JADX INFO: renamed from: e */
        public final b f57918e;

        /* JADX INFO: renamed from: f */
        public final boolean f57919f;

        /* JADX INFO: renamed from: g */
        public c f57920g;

        /* JADX INFO: renamed from: h */
        public b f57921h;

        /* JADX INFO: renamed from: j */
        public b f57922j;

        /* JADX INFO: renamed from: k */
        public final k f57923k;

        /* JADX INFO: renamed from: l */
        public e f57924l;

        /* JADX INFO: renamed from: x */
        public Object f57925x;

        /* JADX INFO: renamed from: com.google.protobuf.q$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a {
        }

        /* JADX INFO: renamed from: com.google.protobuf.q$g$b */
        /* JADX INFO: compiled from: MusicApp */
        public enum b {
            INT(0),
            LONG(0L),
            FLOAT(Float.valueOf(0.0f)),
            DOUBLE(Double.valueOf(0.0d)),
            BOOLEAN(Boolean.FALSE),
            STRING(""),
            BYTE_STRING(AbstractC17989h.f57332b),
            ENUM(null),
            MESSAGE(null);

            private final Object defaultDefault;

            b(Serializable serializable) {
                this.defaultDefault = serializable;
            }
        }

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
        	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: renamed from: com.google.protobuf.q$g$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c {
            private static final /* synthetic */ c[] $VALUES;
            public static final c BOOL;
            public static final c BYTES;
            public static final c DOUBLE;
            public static final c ENUM;
            public static final c FIXED32;
            public static final c FIXED64;
            public static final c FLOAT;
            public static final c GROUP;
            public static final c INT32;
            public static final c INT64;
            public static final c MESSAGE;
            public static final c SFIXED32;
            public static final c SFIXED64;
            public static final c SINT32;
            public static final c SINT64;
            public static final c STRING;
            public static final c UINT32;
            public static final c UINT64;
            private static final c[] types;
            private final b javaType;

            static {
                c cVar = new c("DOUBLE", 0, b.DOUBLE);
                DOUBLE = cVar;
                c cVar2 = new c("FLOAT", 1, b.FLOAT);
                FLOAT = cVar2;
                b bVar = b.LONG;
                c cVar3 = new c("INT64", 2, bVar);
                INT64 = cVar3;
                c cVar4 = new c("UINT64", 3, bVar);
                UINT64 = cVar4;
                b bVar2 = b.INT;
                c cVar5 = new c("INT32", 4, bVar2);
                INT32 = cVar5;
                c cVar6 = new c("FIXED64", 5, bVar);
                FIXED64 = cVar6;
                c cVar7 = new c("FIXED32", 6, bVar2);
                FIXED32 = cVar7;
                c cVar8 = new c("BOOL", 7, b.BOOLEAN);
                BOOL = cVar8;
                c cVar9 = new c("STRING", 8, b.STRING);
                STRING = cVar9;
                b bVar3 = b.MESSAGE;
                c cVar10 = new c("GROUP", 9, bVar3);
                GROUP = cVar10;
                c cVar11 = new c("MESSAGE", 10, bVar3);
                MESSAGE = cVar11;
                c cVar12 = new c("BYTES", 11, b.BYTE_STRING);
                BYTES = cVar12;
                c cVar13 = new c("UINT32", 12, bVar2);
                UINT32 = cVar13;
                c cVar14 = new c("ENUM", 13, b.ENUM);
                ENUM = cVar14;
                c cVar15 = new c("SFIXED32", 14, bVar2);
                SFIXED32 = cVar15;
                c cVar16 = new c("SFIXED64", 15, bVar);
                SFIXED64 = cVar16;
                c cVar17 = new c("SINT32", 16, bVar2);
                SINT32 = cVar17;
                c cVar18 = new c("SINT64", 17, bVar);
                SINT64 = cVar18;
                $VALUES = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, cVar17, cVar18};
                types = values();
            }

            public c(String str, int i10, b bVar) {
                super(str, i10);
                this.javaType = bVar;
            }

            /* JADX INFO: renamed from: g */
            public static c m23970g(C18005p.g.d dVar) {
                return types[dVar.getNumber() - 1];
            }

            public static c valueOf(String str) {
                return (c) Enum.valueOf(c.class, str);
            }

            public static c[] values() {
                return (c[]) $VALUES.clone();
            }

            /* JADX INFO: renamed from: e */
            public final b m23971e() {
                return this.javaType;
            }
        }

        static {
            if (c.types.length != C18005p.g.d.values().length) {
                throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
            }
        }

        public g(C18005p.g gVar, h hVar, b bVar, int i10, boolean z10) throws d {
            this.f57914a = i10;
            this.f57915b = gVar;
            this.f57916c = C18007q.m23939a(hVar, bVar, gVar.getName());
            this.f57917d = hVar;
            if (gVar.hasType()) {
                C18005p.g.d dVarM23781a = C18005p.g.d.m23781a(gVar.f57606e);
                this.f57920g = c.m23970g(dVarM23781a == null ? C18005p.g.d.TYPE_DOUBLE : dVarM23781a);
            }
            this.f57919f = gVar.f57613x;
            if (gVar.f57604c <= 0) {
                throw new d(this, "Field numbers must be positive integers.");
            }
            if (z10) {
                if (!gVar.m23768g()) {
                    throw new d(this, "FieldDescriptorProto.extendee not set for extension field.");
                }
                this.f57921h = null;
                if (bVar != null) {
                    this.f57918e = bVar;
                } else {
                    this.f57918e = null;
                }
                if (gVar.m23771j()) {
                    throw new d(this, "FieldDescriptorProto.oneof_index set for extension field.");
                }
                this.f57923k = null;
            } else {
                if (gVar.m23768g()) {
                    throw new d(this, "FieldDescriptorProto.extendee set for non-extension field.");
                }
                this.f57921h = bVar;
                if (gVar.m23771j()) {
                    int i11 = gVar.f57610j;
                    if (i11 < 0 || i11 >= bVar.f57881a.f57487h.size()) {
                        throw new d(this, "FieldDescriptorProto.oneof_index is out of range for type " + bVar.f57881a.getName());
                    }
                    k kVar = bVar.m23950u().get(gVar.f57610j);
                    this.f57923k = kVar;
                    kVar.f57941f++;
                } else {
                    this.f57923k = null;
                }
                this.f57918e = null;
            }
            hVar.f57932g.m23952b(this);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX INFO: renamed from: o */
        public static void m23959o(g gVar) throws d {
            C18005p.g gVar2 = gVar.f57915b;
            boolean zM23768g = gVar2.m23768g();
            h hVar = gVar.f57917d;
            if (zM23768g) {
                i iVarM23955e = hVar.f57932g.m23955e(gVar2.m23763b(), gVar, c.b.TYPES_ONLY);
                if (!(iVarM23955e instanceof b)) {
                    throw new d(gVar, "\"" + gVar2.m23763b() + "\" is not a message type.");
                }
                b bVar = (b) iVarM23955e;
                gVar.f57921h = bVar;
                int i10 = gVar2.f57604c;
                int iBinarySearch = Arrays.binarySearch(bVar.f57890k, i10);
                if (iBinarySearch < 0) {
                    iBinarySearch = (~iBinarySearch) - 1;
                }
                if (iBinarySearch < 0 || i10 >= bVar.f57891l[iBinarySearch]) {
                    StringBuilder sb2 = new StringBuilder("\"");
                    sb2.append(gVar.f57921h.f57882b);
                    sb2.append("\" does not declare ");
                    throw new d(gVar, C1592m.m2677b(gVar2.f57604c, " as an extension number.", sb2));
                }
            }
            if (gVar2.m23773l()) {
                i iVarM23955e2 = hVar.f57932g.m23955e(gVar2.m23766e(), gVar, c.b.TYPES_ONLY);
                if (!gVar2.hasType()) {
                    if (iVarM23955e2 instanceof b) {
                        gVar.f57920g = c.MESSAGE;
                    } else {
                        if (!(iVarM23955e2 instanceof e)) {
                            throw new d(gVar, "\"" + gVar2.m23766e() + "\" is not a type.");
                        }
                        gVar.f57920g = c.ENUM;
                    }
                }
                if (gVar.f57920g.m23971e() == b.MESSAGE) {
                    if (!(iVarM23955e2 instanceof b)) {
                        throw new d(gVar, "\"" + gVar2.m23766e() + "\" is not a message type.");
                    }
                    gVar.f57922j = (b) iVarM23955e2;
                    if (gVar2.m23767f()) {
                        throw new d(gVar, "Messages can't have default values.");
                    }
                } else {
                    if (gVar.f57920g.m23971e() != b.ENUM) {
                        throw new d(gVar, "Field with primitive type has type_name.");
                    }
                    if (!(iVarM23955e2 instanceof e)) {
                        throw new d(gVar, "\"" + gVar2.m23766e() + "\" is not an enum type.");
                    }
                    gVar.f57924l = (e) iVarM23955e2;
                }
            } else if (gVar.f57920g.m23971e() == b.MESSAGE || gVar.f57920g.m23971e() == b.ENUM) {
                throw new d(gVar, "Field with message or enum type missing type_name.");
            }
            if (gVar2.m23765d().f57632d && !gVar.m23965u()) {
                throw new d(gVar, "[packed = true] can only be specified for repeated primitive fields.");
            }
            if (gVar2.m23767f()) {
                if (gVar.mo23196i()) {
                    throw new d(gVar, "Repeated fields cannot have default values.");
                }
                try {
                    switch (a.f57879a[gVar.f57920g.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            gVar.f57925x = Integer.valueOf((int) C17942G0.m23228c(gVar2.m23762a(), true, false));
                            break;
                        case 4:
                        case 5:
                            gVar.f57925x = Integer.valueOf((int) C17942G0.m23228c(gVar2.m23762a(), false, false));
                            break;
                        case 6:
                        case 7:
                        case 8:
                            gVar.f57925x = Long.valueOf(C17942G0.m23228c(gVar2.m23762a(), true, true));
                            break;
                        case 9:
                        case 10:
                            gVar.f57925x = Long.valueOf(C17942G0.m23228c(gVar2.m23762a(), false, true));
                            break;
                        case 11:
                            if (gVar2.m23762a().equals("inf")) {
                                gVar.f57925x = Float.valueOf(Float.POSITIVE_INFINITY);
                            } else if (gVar2.m23762a().equals("-inf")) {
                                gVar.f57925x = Float.valueOf(Float.NEGATIVE_INFINITY);
                            } else if (!gVar2.m23762a().equals("nan")) {
                                gVar.f57925x = Float.valueOf(gVar2.m23762a());
                            } else {
                                gVar.f57925x = Float.valueOf(Float.NaN);
                            }
                            break;
                        case 12:
                            if (gVar2.m23762a().equals("inf")) {
                                gVar.f57925x = Double.valueOf(Double.POSITIVE_INFINITY);
                            } else if (gVar2.m23762a().equals("-inf")) {
                                gVar.f57925x = Double.valueOf(Double.NEGATIVE_INFINITY);
                            } else if (!gVar2.m23762a().equals("nan")) {
                                gVar.f57925x = Double.valueOf(gVar2.m23762a());
                            } else {
                                gVar.f57925x = Double.valueOf(Double.NaN);
                            }
                            break;
                        case 13:
                            gVar.f57925x = Boolean.valueOf(gVar2.m23762a());
                            break;
                        case 14:
                            gVar.f57925x = gVar2.m23762a();
                            break;
                        case 15:
                            try {
                                gVar.f57925x = C17942G0.m23229d(gVar2.m23762a());
                            } catch (C17942G0.b e10) {
                                d dVar = new d(gVar, "Couldn't parse default value: " + e10.getMessage());
                                dVar.initCause(e10);
                                throw dVar;
                            }
                            break;
                        case 16:
                            e eVar = gVar.f57924l;
                            String strM23762a = gVar2.m23762a();
                            i iVarM23953c = eVar.f57901c.f57932g.m23953c(eVar.f57900b + '.' + strM23762a, c.b.ALL_SYMBOLS);
                            f fVar = iVarM23953c instanceof f ? (f) iVarM23953c : null;
                            gVar.f57925x = fVar;
                            if (fVar == null) {
                                throw new d(gVar, "Unknown enum default value: \"" + gVar2.m23762a() + '\"');
                            }
                            break;
                            break;
                        case 17:
                        case 18:
                            throw new d(gVar, "Message type had default value.");
                    }
                } catch (NumberFormatException e11) {
                    d dVar2 = new d(gVar, "Could not parse default value: \"" + gVar2.m23762a() + '\"');
                    dVar2.initCause(e11);
                    throw dVar2;
                }
            } else if (gVar.mo23196i()) {
                gVar.f57925x = Collections.EMPTY_LIST;
            } else {
                int i11 = a.f57880b[gVar.f57920g.m23971e().ordinal()];
                if (i11 == 1) {
                    gVar.f57925x = gVar.f57924l.m23958q().get(0);
                } else if (i11 != 2) {
                    gVar.f57925x = gVar.f57920g.m23971e().defaultDefault;
                } else {
                    gVar.f57925x = null;
                }
            }
            b bVar2 = gVar.f57921h;
            if (bVar2 == null || !bVar2.f57881a.m23697a().f57736c) {
                return;
            }
            if (!gVar2.m23768g()) {
                throw new d(gVar, "MessageSets cannot have fields, only extensions.");
            }
            if (!gVar.m23964t() || gVar.f57920g != c.MESSAGE) {
                throw new d(gVar, "Extensions of MessageSets must be optional messages.");
            }
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: a */
        public final h mo23940a() {
            return this.f57917d;
        }

        @Override // java.lang.Comparable
        public final int compareTo(g gVar) {
            g gVar2 = gVar;
            if (gVar2.f57921h == this.f57921h) {
                return this.f57915b.f57604c - gVar2.f57915b.f57604c;
            }
            throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: e */
        public final String mo23941e() {
            return this.f57916c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: g */
        public final String mo23942g() {
            return this.f57915b.getName();
        }

        @Override // com.google.protobuf.C17935D.c
        public final int getNumber() {
            return this.f57915b.f57604c;
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: h */
        public final C17967T0.c mo23195h() {
            return mo23197j().m23403a();
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: i */
        public final boolean mo23196i() {
            C18005p.g.c cVarM23780a = C18005p.g.c.m23780a(this.f57915b.f57605d);
            if (cVarM23780a == null) {
                cVarM23780a = C18005p.g.c.LABEL_OPTIONAL;
            }
            return cVarM23780a == C18005p.g.c.LABEL_REPEATED;
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: j */
        public final C17967T0.b mo23197j() {
            return f57913y[this.f57920g.ordinal()];
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: k */
        public final boolean mo23198k() {
            if (!m23965u()) {
                return false;
            }
            h.a aVarM23976r = this.f57917d.m23976r();
            h.a aVar = h.a.PROTO2;
            C18005p.g gVar = this.f57915b;
            if (aVarM23976r == aVar) {
                return gVar.m23765d().f57632d;
            }
            return !gVar.m23765d().m23785e() || gVar.m23765d().f57632d;
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: l */
        public final InterfaceC17988g0.a mo23199l(InterfaceC17988g0.a aVar, InterfaceC17988g0 interfaceC17988g0) {
            return ((InterfaceC17982d0.a) aVar).mergeFrom((InterfaceC17982d0) interfaceC17988g0);
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: n */
        public final InterfaceC17982d0 mo23943n() {
            return this.f57915b;
        }

        /* JADX INFO: renamed from: p */
        public final Object m23960p() {
            if (this.f57920g.m23971e() != b.MESSAGE) {
                return this.f57925x;
            }
            throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
        }

        /* JADX INFO: renamed from: q */
        public final e m23961q() {
            if (this.f57920g.m23971e() == b.ENUM) {
                return this.f57924l;
            }
            throw new UnsupportedOperationException(C2446B.m3847a(new StringBuilder("This field is not of enum type. ("), this.f57916c, ")"));
        }

        /* JADX INFO: renamed from: r */
        public final b m23962r() {
            if (this.f57920g.m23971e() == b.MESSAGE) {
                return this.f57922j;
            }
            throw new UnsupportedOperationException(C2446B.m3847a(new StringBuilder("This field is not of message type. ("), this.f57916c, ")"));
        }

        /* JADX INFO: renamed from: s */
        public final boolean m23963s() {
            return this.f57920g == c.MESSAGE && mo23196i() && m23962r().f57881a.m23697a().f57739f;
        }

        /* JADX INFO: renamed from: t */
        public final boolean m23964t() {
            C18005p.g.c cVarM23780a = C18005p.g.c.m23780a(this.f57915b.f57605d);
            if (cVarM23780a == null) {
                cVarM23780a = C18005p.g.c.LABEL_OPTIONAL;
            }
            return cVarM23780a == C18005p.g.c.LABEL_OPTIONAL;
        }

        public final String toString() {
            return this.f57916c;
        }

        /* JADX INFO: renamed from: u */
        public final boolean m23965u() {
            return mo23196i() && mo23197j().mo23405g();
        }

        /* JADX INFO: renamed from: v */
        public final boolean m23966v() {
            C18005p.g.c cVarM23780a = C18005p.g.c.m23780a(this.f57915b.f57605d);
            if (cVarM23780a == null) {
                cVarM23780a = C18005p.g.c.LABEL_OPTIONAL;
            }
            return cVarM23780a == C18005p.g.c.LABEL_REQUIRED;
        }

        /* JADX INFO: renamed from: w */
        public final boolean m23967w() {
            if (this.f57920g != c.STRING) {
                return false;
            }
            if (this.f57921h.f57881a.m23697a().f57739f) {
                return true;
            }
            h hVar = this.f57917d;
            if (hVar.m23976r() == h.a.PROTO3) {
                return true;
            }
            return hVar.f57926a.m23795a().f57703g;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$i */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class i {
        /* JADX INFO: renamed from: a */
        public abstract h mo23940a();

        /* JADX INFO: renamed from: e */
        public abstract String mo23941e();

        /* JADX INFO: renamed from: g */
        public abstract String mo23942g();

        /* JADX INFO: renamed from: n */
        public abstract InterfaceC17982d0 mo23943n();
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends i {

        /* JADX INFO: renamed from: a */
        public final C18005p.l f57933a;

        /* JADX INFO: renamed from: b */
        public final String f57934b;

        /* JADX INFO: renamed from: c */
        public final h f57935c;

        public j(C18005p.l lVar, h hVar, l lVar2) throws d {
            this.f57933a = lVar;
            this.f57935c = hVar;
            this.f57934b = lVar2.f57944b + '.' + lVar.getName();
            hVar.f57932g.m23952b(this);
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: a */
        public final h mo23940a() {
            return this.f57935c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: e */
        public final String mo23941e() {
            return this.f57934b;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: g */
        public final String mo23942g() {
            return this.f57933a.getName();
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: n */
        public final InterfaceC17982d0 mo23943n() {
            return this.f57933a;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends i {

        /* JADX INFO: renamed from: a */
        public final int f57936a;

        /* JADX INFO: renamed from: b */
        public final C18005p.n f57937b;

        /* JADX INFO: renamed from: c */
        public final String f57938c;

        /* JADX INFO: renamed from: d */
        public final h f57939d;

        /* JADX INFO: renamed from: e */
        public final b f57940e;

        /* JADX INFO: renamed from: f */
        public int f57941f = 0;

        /* JADX INFO: renamed from: g */
        public g[] f57942g;

        public k(C18005p.n nVar, h hVar, b bVar, int i10) {
            this.f57937b = nVar;
            this.f57938c = C18007q.m23939a(hVar, bVar, nVar.getName());
            this.f57939d = hVar;
            this.f57936a = i10;
            this.f57940e = bVar;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: a */
        public final h mo23940a() {
            return this.f57939d;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: e */
        public final String mo23941e() {
            return this.f57938c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: g */
        public final String mo23942g() {
            return this.f57937b.getName();
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: n */
        public final InterfaceC17982d0 mo23943n() {
            return this.f57937b;
        }

        /* JADX INFO: renamed from: o */
        public final boolean m23978o() {
            g[] gVarArr = this.f57942g;
            return gVarArr.length == 1 && gVarArr[0].f57919f;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends i {

        /* JADX INFO: renamed from: a */
        public final C18005p.p f57943a;

        /* JADX INFO: renamed from: b */
        public final String f57944b;

        /* JADX INFO: renamed from: c */
        public final h f57945c;

        /* JADX INFO: renamed from: d */
        public final j[] f57946d;

        public l(C18005p.p pVar, h hVar) throws d {
            this.f57943a = pVar;
            this.f57944b = C18007q.m23939a(hVar, null, pVar.getName());
            this.f57945c = hVar;
            this.f57946d = new j[pVar.f57800c.size()];
            for (int i10 = 0; i10 < pVar.f57800c.size(); i10++) {
                this.f57946d[i10] = new j(pVar.f57800c.get(i10), hVar, this);
            }
            hVar.f57932g.m23952b(this);
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: a */
        public final h mo23940a() {
            return this.f57945c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: e */
        public final String mo23941e() {
            return this.f57944b;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: g */
        public final String mo23942g() {
            return this.f57943a.getName();
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: n */
        public final InterfaceC17982d0 mo23943n() {
            return this.f57943a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m23939a(h hVar, b bVar, String str) {
        if (bVar != null) {
            return bVar.f57882b + '.' + str;
        }
        String strM23796b = hVar.f57926a.m23796b();
        if (strM23796b.isEmpty()) {
            return str;
        }
        return strM23796b + '.' + str;
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Exception {
        private static final long serialVersionUID = 5750205775490483148L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC17982d0 f57898a;

        public d(i iVar, String str) {
            super(iVar.mo23941e() + ": " + str);
            iVar.mo23941e();
            this.f57898a = iVar.mo23943n();
        }

        public d(h hVar, String str) {
            super(hVar.f57926a.getName() + ": " + str);
            hVar.mo23942g();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends i implements C17949K.c {

        /* JADX INFO: renamed from: e */
        public static final a f57908e = new a();

        /* JADX INFO: renamed from: a */
        public final int f57909a;

        /* JADX INFO: renamed from: b */
        public final C18005p.d f57910b;

        /* JADX INFO: renamed from: c */
        public final String f57911c;

        /* JADX INFO: renamed from: d */
        public final e f57912d;

        /* JADX INFO: renamed from: com.google.protobuf.q$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Comparator<f> {
            @Override // java.util.Comparator
            public final int compare(f fVar, f fVar2) {
                return Integer.valueOf(fVar.f57910b.f57575c).compareTo(Integer.valueOf(fVar2.f57910b.f57575c));
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.q$f$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b {
        }

        public f(C18005p.d dVar, h hVar, e eVar, int i10) throws d {
            this.f57909a = i10;
            this.f57910b = dVar;
            this.f57912d = eVar;
            this.f57911c = eVar.f57900b + '.' + dVar.getName();
            hVar.f57932g.m23952b(this);
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: a */
        public final h mo23940a() {
            return this.f57912d.f57901c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: e */
        public final String mo23941e() {
            return this.f57911c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: g */
        public final String mo23942g() {
            return this.f57910b.getName();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.f57910b.f57575c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: n */
        public final InterfaceC17982d0 mo23943n() {
            return this.f57910b;
        }

        public final String toString() {
            return this.f57910b.getName();
        }

        public f(e eVar, Integer num) {
            String str = "UNKNOWN_ENUM_VALUE_" + eVar.f57899a.getName() + "_" + num;
            C18005p.d.b bVarM23746c = C18005p.d.f57571f.toBuilder();
            str.getClass();
            bVarM23746c.f57579b = str;
            bVarM23746c.f57578a |= 1;
            bVarM23746c.onChanged();
            bVarM23746c.f57580c = num.intValue();
            bVarM23746c.f57578a |= 2;
            bVarM23746c.onChanged();
            C18005p.d dVarM23747a = bVarM23746c.buildPartial();
            if (dVarM23747a.isInitialized()) {
                this.f57909a = -1;
                this.f57910b = dVarM23747a;
                this.f57912d = eVar;
                this.f57911c = eVar.f57900b + '.' + dVarM23747a.getName();
                return;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) dVarM23747a);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends i {

        /* JADX INFO: renamed from: a */
        public final C18005p.i f57926a;

        /* JADX INFO: renamed from: b */
        public final b[] f57927b;

        /* JADX INFO: renamed from: c */
        public final e[] f57928c;

        /* JADX INFO: renamed from: d */
        public final l[] f57929d;

        /* JADX INFO: renamed from: e */
        public final g[] f57930e;

        /* JADX INFO: renamed from: f */
        public final h[] f57931f;

        /* JADX INFO: renamed from: g */
        public final c f57932g;

        /* JADX INFO: renamed from: com.google.protobuf.q$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public enum a {
            UNKNOWN(PlaybackSource.UNKNOWN),
            PROTO2("proto2"),
            PROTO3("proto3");

            private final String name;

            a(String str) {
                this.name = str;
            }
        }

        public h(C18005p.i iVar, h[] hVarArr, c cVar) throws d {
            this.f57932g = cVar;
            this.f57926a = iVar;
            HashMap map = new HashMap();
            for (h hVar : hVarArr) {
                map.put(hVar.f57926a.getName(), hVar);
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < iVar.f57657e.size(); i10++) {
                int iM23275g = ((C17947J) iVar.f57657e).m23275g(i10);
                if (iM23275g < 0 || iM23275g >= iVar.f57656d.size()) {
                    throw new d(this, "Invalid public dependency index.");
                }
                h hVar2 = (h) map.get(iVar.f57656d.get(iM23275g));
                if (hVar2 != null) {
                    arrayList.add(hVar2);
                }
            }
            h[] hVarArr2 = new h[arrayList.size()];
            this.f57931f = hVarArr2;
            arrayList.toArray(hVarArr2);
            cVar.m23951a(this, this.f57926a.m23796b());
            this.f57927b = iVar.f57659g.size() > 0 ? new b[iVar.f57659g.size()] : C18007q.f57874c;
            for (int i11 = 0; i11 < iVar.f57659g.size(); i11++) {
                this.f57927b[i11] = new b(iVar.f57659g.get(i11), this, null);
            }
            this.f57928c = iVar.f57660h.size() > 0 ? new e[iVar.f57660h.size()] : C18007q.f57876e;
            for (int i12 = 0; i12 < iVar.f57660h.size(); i12++) {
                this.f57928c[i12] = new e(iVar.f57660h.get(i12), this, null);
            }
            this.f57929d = iVar.f57661j.size() > 0 ? new l[iVar.f57661j.size()] : C18007q.f57877f;
            for (int i13 = 0; i13 < iVar.f57661j.size(); i13++) {
                this.f57929d[i13] = new l(iVar.f57661j.get(i13), this);
            }
            this.f57930e = iVar.f57662k.size() > 0 ? new g[iVar.f57662k.size()] : C18007q.f57875d;
            for (int i14 = 0; i14 < iVar.f57662k.size(); i14++) {
                this.f57930e[i14] = new g(iVar.f57662k.get(i14), this, null, i14, true);
            }
        }

        /* JADX INFO: renamed from: o */
        public static h m23972o(C18005p.i iVar, h[] hVarArr) throws d {
            h hVar = new h(iVar, hVarArr, new c(hVarArr));
            for (b bVar : hVar.f57927b) {
                bVar.m23944o();
            }
            for (l lVar : hVar.f57929d) {
                for (j jVar : lVar.f57946d) {
                    h hVar2 = jVar.f57935c;
                    c cVar = hVar2.f57932g;
                    C18005p.l lVar2 = jVar.f57933a;
                    String strM23859a = lVar2.m23859a();
                    c.b bVar2 = c.b.TYPES_ONLY;
                    i iVarM23955e = cVar.m23955e(strM23859a, jVar, bVar2);
                    if (!(iVarM23955e instanceof b)) {
                        throw new d(jVar, "\"" + lVar2.m23859a() + "\" is not a message type.");
                    }
                    i iVarM23955e2 = hVar2.f57932g.m23955e(lVar2.m23861c(), jVar, bVar2);
                    if (!(iVarM23955e2 instanceof b)) {
                        throw new d(jVar, "\"" + lVar2.m23861c() + "\" is not a message type.");
                    }
                }
            }
            for (g gVar : hVar.f57930e) {
                g.m23959o(gVar);
            }
            return hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: s */
        public static h m23973s(String[] strArr, h[] hVarArr) {
            byte[] bytes;
            if (strArr.length == 1) {
                bytes = strArr[0].getBytes(C17949K.f57251b);
            } else {
                StringBuilder sb2 = new StringBuilder();
                for (String str : strArr) {
                    sb2.append(str);
                }
                bytes = sb2.toString().getBytes(C17949K.f57251b);
            }
            try {
                C18005p.i iVar = (C18005p.i) C18005p.i.f57651M.parseFrom(bytes);
                try {
                    return m23972o(iVar, hVarArr);
                } catch (d e10) {
                    throw new IllegalArgumentException("Invalid embedded descriptor for \"" + iVar.getName() + "\".", e10);
                }
            } catch (C17951L e11) {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e11);
            }
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: e */
        public final String mo23941e() {
            return this.f57926a.getName();
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: g */
        public final String mo23942g() {
            return this.f57926a.getName();
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: n */
        public final InterfaceC17982d0 mo23943n() {
            return this.f57926a;
        }

        /* JADX INFO: renamed from: p */
        public final List<e> m23974p() {
            return Collections.unmodifiableList(Arrays.asList(this.f57928c));
        }

        /* JADX INFO: renamed from: q */
        public final List<b> m23975q() {
            return Collections.unmodifiableList(Arrays.asList(this.f57927b));
        }

        /* JADX INFO: renamed from: r */
        public final a m23976r() {
            a aVar = a.PROTO3;
            return aVar.name.equals(this.f57926a.m23798d()) ? aVar : a.PROTO2;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: a */
        public final h mo23940a() {
            return this;
        }

        public h(String str, b bVar) throws d {
            c cVar = new c(new h[0]);
            this.f57932g = cVar;
            C18005p.i.b bVarM23802h = C18005p.i.f57650L.toBuilder();
            String str2 = bVar.f57882b + ".placeholder.proto";
            str2.getClass();
            bVarM23802h.f57673b = str2;
            bVarM23802h.f57672a |= 1;
            bVarM23802h.onChanged();
            str.getClass();
            bVarM23802h.f57674c = str;
            bVarM23802h.f57672a |= 2;
            bVarM23802h.onChanged();
            C18026z0<C18005p.a, C18005p.a.b, Object> c18026z0 = bVarM23802h.f57679h;
            C18005p.a aVar = bVar.f57881a;
            if (c18026z0 == null) {
                aVar.getClass();
                bVarM23802h.m23805c();
                bVarM23802h.f57678g.add(aVar);
                bVarM23802h.onChanged();
            } else {
                c18026z0.m23997f(aVar);
            }
            C18005p.i iVarM23803a = bVarM23802h.buildPartial();
            if (iVarM23803a.isInitialized()) {
                this.f57926a = iVarM23803a;
                this.f57931f = new h[0];
                this.f57927b = new b[]{bVar};
                this.f57928c = C18007q.f57876e;
                this.f57929d = C18007q.f57877f;
                this.f57930e = C18007q.f57875d;
                cVar.m23951a(this, str);
                cVar.m23952b(bVar);
                return;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) iVarM23803a);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends i {

        /* JADX INFO: renamed from: a */
        public final C18005p.a f57881a;

        /* JADX INFO: renamed from: b */
        public final String f57882b;

        /* JADX INFO: renamed from: c */
        public final h f57883c;

        /* JADX INFO: renamed from: d */
        public final b[] f57884d;

        /* JADX INFO: renamed from: e */
        public final e[] f57885e;

        /* JADX INFO: renamed from: f */
        public final g[] f57886f;

        /* JADX INFO: renamed from: g */
        public final g[] f57887g;

        /* JADX INFO: renamed from: h */
        public final g[] f57888h;

        /* JADX INFO: renamed from: j */
        public final k[] f57889j;

        /* JADX INFO: renamed from: k */
        public final int[] f57890k;

        /* JADX INFO: renamed from: l */
        public final int[] f57891l;

        public b(C18005p.a aVar, h hVar, b bVar) throws d {
            this.f57881a = aVar;
            this.f57882b = C18007q.m23939a(hVar, bVar, aVar.getName());
            this.f57883c = hVar;
            this.f57889j = aVar.f57487h.size() > 0 ? new k[aVar.f57487h.size()] : C18007q.f57878g;
            int i10 = 0;
            for (int i11 = 0; i11 < aVar.f57487h.size(); i11++) {
                this.f57889j[i11] = new k(aVar.f57487h.get(i11), hVar, this, i11);
            }
            this.f57884d = aVar.f57484e.size() > 0 ? new b[aVar.f57484e.size()] : C18007q.f57874c;
            for (int i12 = 0; i12 < aVar.f57484e.size(); i12++) {
                this.f57884d[i12] = new b(aVar.f57484e.get(i12), hVar, this);
            }
            this.f57885e = aVar.f57485f.size() > 0 ? new e[aVar.f57485f.size()] : C18007q.f57876e;
            for (int i13 = 0; i13 < aVar.f57485f.size(); i13++) {
                this.f57885e[i13] = new e(aVar.f57485f.get(i13), hVar, this);
            }
            this.f57886f = aVar.f57482c.size() > 0 ? new g[aVar.f57482c.size()] : C18007q.f57875d;
            for (int i14 = 0; i14 < aVar.f57482c.size(); i14++) {
                this.f57886f[i14] = new g(aVar.f57482c.get(i14), hVar, this, i14, false);
            }
            this.f57887g = aVar.f57482c.size() > 0 ? (g[]) this.f57886f.clone() : C18007q.f57875d;
            this.f57888h = aVar.f57483d.size() > 0 ? new g[aVar.f57483d.size()] : C18007q.f57875d;
            for (int i15 = 0; i15 < aVar.f57483d.size(); i15++) {
                this.f57888h[i15] = new g(aVar.f57483d.get(i15), hVar, this, i15, true);
            }
            for (int i16 = 0; i16 < aVar.f57487h.size(); i16++) {
                k kVar = this.f57889j[i16];
                kVar.f57942g = new g[kVar.f57941f];
                kVar.f57941f = 0;
            }
            for (int i17 = 0; i17 < aVar.f57482c.size(); i17++) {
                g gVar = this.f57886f[i17];
                k kVar2 = gVar.f57923k;
                if (kVar2 != null) {
                    g[] gVarArr = kVar2.f57942g;
                    int i18 = kVar2.f57941f;
                    kVar2.f57941f = i18 + 1;
                    gVarArr[i18] = gVar;
                }
            }
            int i19 = 0;
            for (k kVar3 : this.f57889j) {
                if (kVar3.m23978o()) {
                    i19++;
                } else if (i19 > 0) {
                    throw new d(this, "Synthetic oneofs must come last.");
                }
            }
            int length = this.f57889j.length;
            hVar.f57932g.m23952b(this);
            if (aVar.f57486g.size() <= 0) {
                int[] iArr = C18007q.f57873b;
                this.f57890k = iArr;
                this.f57891l = iArr;
                return;
            }
            this.f57890k = new int[aVar.f57486g.size()];
            this.f57891l = new int[aVar.f57486g.size()];
            for (C18005p.a.c cVar : aVar.f57486g) {
                this.f57890k[i10] = cVar.f57514b;
                this.f57891l[i10] = cVar.f57515c;
                i10++;
            }
            Arrays.sort(this.f57890k);
            Arrays.sort(this.f57891l);
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: a */
        public final h mo23940a() {
            return this.f57883c;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: e */
        public final String mo23941e() {
            return this.f57882b;
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: g */
        public final String mo23942g() {
            return this.f57881a.getName();
        }

        @Override // com.google.protobuf.C18007q.i
        /* JADX INFO: renamed from: n */
        public final InterfaceC17982d0 mo23943n() {
            return this.f57881a;
        }

        /* JADX INFO: renamed from: o */
        public final void m23944o() throws d {
            for (b bVar : this.f57884d) {
                bVar.m23944o();
            }
            for (g gVar : this.f57886f) {
                g.m23959o(gVar);
            }
            g[] gVarArr = this.f57887g;
            Arrays.sort(gVarArr);
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= gVarArr.length) {
                    for (g gVar2 : this.f57888h) {
                        g.m23959o(gVar2);
                    }
                    return;
                }
                g gVar3 = gVarArr[i10];
                g gVar4 = gVarArr[i11];
                if (gVar3.f57915b.f57604c == gVar4.f57915b.f57604c) {
                    throw new d(gVar4, "Field number " + gVar4.f57915b.f57604c + " has already been used in \"" + gVar4.f57921h.f57882b + "\" by field \"" + gVar3.f57915b.getName() + "\".");
                }
                i10 = i11;
            }
        }

        /* JADX INFO: renamed from: p */
        public final g m23945p(String str) {
            i iVarM23953c = this.f57883c.f57932g.m23953c(this.f57882b + '.' + str, c.b.ALL_SYMBOLS);
            if (iVarM23953c instanceof g) {
                return (g) iVarM23953c;
            }
            return null;
        }

        /* JADX INFO: renamed from: q */
        public final g m23946q(int i10) {
            g[] gVarArr = this.f57887g;
            int length = gVarArr.length;
            C17967T0.b[] bVarArr = g.f57913y;
            Logger logger = C18007q.f57872a;
            int i11 = length - 1;
            int i12 = 0;
            while (i12 <= i11) {
                int i13 = (i12 + i11) / 2;
                g gVar = gVarArr[i13];
                int i14 = gVar.f57915b.f57604c;
                if (i10 < i14) {
                    i11 = i13 - 1;
                } else {
                    if (i10 <= i14) {
                        return gVar;
                    }
                    i12 = i13 + 1;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: r */
        public final List<e> m23947r() {
            return Collections.unmodifiableList(Arrays.asList(this.f57885e));
        }

        /* JADX INFO: renamed from: s */
        public final List<g> m23948s() {
            return Collections.unmodifiableList(Arrays.asList(this.f57886f));
        }

        /* JADX INFO: renamed from: t */
        public final List<b> m23949t() {
            return Collections.unmodifiableList(Arrays.asList(this.f57884d));
        }

        /* JADX INFO: renamed from: u */
        public final List<k> m23950u() {
            return Collections.unmodifiableList(Arrays.asList(this.f57889j));
        }

        public b(String str) throws d {
            String strSubstring;
            String strSubstring2;
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                strSubstring2 = str.substring(iLastIndexOf + 1);
                strSubstring = str.substring(0, iLastIndexOf);
            } else {
                strSubstring = "";
                strSubstring2 = str;
            }
            C18005p.a.b bVarM23698b = C18005p.a.f57479y.toBuilder();
            strSubstring2.getClass();
            bVarM23698b.f57499b = strSubstring2;
            bVarM23698b.f57498a |= 1;
            bVarM23698b.onChanged();
            C18005p.a.c.b bVarM23713c = C18005p.a.c.f57511f.toBuilder();
            bVarM23713c.f57519b = 1;
            bVarM23713c.f57518a |= 1;
            bVarM23713c.onChanged();
            bVarM23713c.f57520c = 536870912;
            bVarM23713c.f57518a |= 2;
            bVarM23713c.onChanged();
            C18005p.a.c cVarM23714a = bVarM23713c.buildPartial();
            if (cVarM23714a.isInitialized()) {
                C18026z0<C18005p.a.c, C18005p.a.c.b, Object> c18026z0 = bVarM23698b.f57509x;
                if (c18026z0 == null) {
                    bVarM23698b.m23701c();
                    bVarM23698b.f57508l.add(cVarM23714a);
                    bVarM23698b.onChanged();
                } else {
                    c18026z0.m23997f(cVarM23714a);
                }
                C18005p.a aVarM23699a = bVarM23698b.buildPartial();
                if (aVarM23699a.isInitialized()) {
                    this.f57881a = aVarM23699a;
                    this.f57882b = str;
                    this.f57884d = C18007q.f57874c;
                    this.f57885e = C18007q.f57876e;
                    g[] gVarArr = C18007q.f57875d;
                    this.f57886f = gVarArr;
                    this.f57887g = gVarArr;
                    this.f57888h = gVarArr;
                    this.f57889j = C18007q.f57878g;
                    this.f57883c = new h(strSubstring, this);
                    this.f57890k = new int[]{1};
                    this.f57891l = new int[]{536870912};
                    return;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) aVarM23699a);
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) cVarM23714a);
        }
    }
}
