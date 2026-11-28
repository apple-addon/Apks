package com.google.protobuf;

import H.C1151a;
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
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4908q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f56377a = Logger.getLogger(C4908q.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f56378b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b[] f56379c = new b[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g[] f56380d = new g[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e[] f56381e = new e[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l[] f56382f = new l[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k[] f56383g = new k[0];

    /* JADX INFO: renamed from: com.google.protobuf.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f56385b;

        static {
            int[] iArr = new int[g.b.values().length];
            f56385b = iArr;
            try {
                iArr[g.b.ENUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56385b[g.b.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[g.c.values().length];
            f56384a = iArr2;
            try {
                iArr2[g.c.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56384a[g.c.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f56384a[g.c.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f56384a[g.c.UINT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f56384a[g.c.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f56384a[g.c.INT64.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f56384a[g.c.SINT64.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f56384a[g.c.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f56384a[g.c.UINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f56384a[g.c.FIXED64.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f56384a[g.c.FLOAT.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f56384a[g.c.DOUBLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f56384a[g.c.BOOL.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f56384a[g.c.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f56384a[g.c.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f56384a[g.c.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f56384a[g.c.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f56384a[g.c.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<h> f56396a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f56398c = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f56397b = true;

        /* JADX INFO: renamed from: com.google.protobuf.q$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f56399a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f56400b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final h f56401c;

            public a(String str, String str2, h hVar) {
                this.f56401c = hVar;
                this.f56400b = str2;
                this.f56399a = str;
            }

            @Override // com.google.protobuf.C4908q.i
            public final h a() {
                return this.f56401c;
            }

            @Override // com.google.protobuf.C4908q.i
            public final String e() {
                return this.f56400b;
            }

            @Override // com.google.protobuf.C4908q.i
            public final String g() {
                return this.f56399a;
            }

            @Override // com.google.protobuf.C4908q.i
            public final InterfaceC4883d0 n() {
                return this.f56401c.f56429a;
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
            this.f56396a = Collections.newSetFromMap(new IdentityHashMap(hVarArr.length));
            for (h hVar : hVarArr) {
                this.f56396a.add(hVar);
                d(hVar);
            }
            for (h hVar2 : this.f56396a) {
                try {
                    a(hVar2, hVar2.f56429a.b());
                } catch (d e10) {
                    throw new AssertionError(e10);
                }
            }
        }

        public final void a(h hVar, String str) throws d {
            String strSubstring;
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                strSubstring = str;
            } else {
                a(hVar, str.substring(0, iLastIndexOf));
                strSubstring = str.substring(iLastIndexOf + 1);
            }
            a aVar = new a(strSubstring, str, hVar);
            HashMap map = this.f56398c;
            i iVar = (i) map.put(str, aVar);
            if (iVar != null) {
                map.put(str, iVar);
                if (iVar instanceof a) {
                    return;
                }
                StringBuilder sbH = C1151a.h("\"", strSubstring, "\" is already defined (as something other than a package) in file \"");
                sbH.append(iVar.a().f56429a.getName());
                sbH.append("\".");
                throw new d(hVar, sbH.toString());
            }
        }

        public final void b(i iVar) throws d {
            String strG = iVar.g();
            if (strG.length() == 0) {
                throw new d(iVar, "Missing name.");
            }
            for (int i10 = 0; i10 < strG.length(); i10++) {
                char cCharAt = strG.charAt(i10);
                if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && cCharAt != '_' && ('0' > cCharAt || cCharAt > '9' || i10 <= 0))) {
                    throw new d(iVar, F9.j.c("\"", strG, "\" is not a valid identifier."));
                }
            }
            String strE = iVar.e();
            HashMap map = this.f56398c;
            i iVar2 = (i) map.put(strE, iVar);
            if (iVar2 != null) {
                map.put(strE, iVar2);
                if (iVar.a() != iVar2.a()) {
                    StringBuilder sbH = C1151a.h("\"", strE, "\" is already defined in file \"");
                    sbH.append(iVar2.a().f56429a.getName());
                    sbH.append("\".");
                    throw new d(iVar, sbH.toString());
                }
                int iLastIndexOf = strE.lastIndexOf(46);
                if (iLastIndexOf == -1) {
                    throw new d(iVar, F9.j.c("\"", strE, "\" is already defined."));
                }
                throw new d(iVar, "\"" + strE.substring(iLastIndexOf + 1) + "\" is already defined in \"" + strE.substring(0, iLastIndexOf) + "\".");
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
        
            if ((r0 instanceof com.google.protobuf.C4908q.l) != false) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.google.protobuf.C4908q.i c(java.lang.String r3, com.google.protobuf.C4908q.c.b r4) {
            /*
                r2 = this;
                java.util.HashMap r0 = r2.f56398c
                java.lang.Object r0 = r0.get(r3)
                com.google.protobuf.q$i r0 = (com.google.protobuf.C4908q.i) r0
                if (r0 == 0) goto L30
                com.google.protobuf.q$c$b r1 = com.google.protobuf.C4908q.c.b.ALL_SYMBOLS
                if (r4 == r1) goto L2f
                com.google.protobuf.q$c$b r1 = com.google.protobuf.C4908q.c.b.TYPES_ONLY
                if (r4 != r1) goto L1b
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.b
                if (r1 != 0) goto L1a
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.e
                if (r1 == 0) goto L1b
            L1a:
                return r0
            L1b:
                com.google.protobuf.q$c$b r1 = com.google.protobuf.C4908q.c.b.AGGREGATES_ONLY
                if (r4 != r1) goto L30
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.b
                if (r1 != 0) goto L2f
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.e
                if (r1 != 0) goto L2f
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.c.a
                if (r1 != 0) goto L2f
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.l
                if (r1 == 0) goto L30
            L2f:
                return r0
            L30:
                java.util.Set<com.google.protobuf.q$h> r2 = r2.f56396a
                java.util.Iterator r2 = r2.iterator()
            L36:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L74
                java.lang.Object r0 = r2.next()
                com.google.protobuf.q$h r0 = (com.google.protobuf.C4908q.h) r0
                com.google.protobuf.q$c r0 = r0.f56435g
                java.util.HashMap r0 = r0.f56398c
                java.lang.Object r0 = r0.get(r3)
                com.google.protobuf.q$i r0 = (com.google.protobuf.C4908q.i) r0
                if (r0 == 0) goto L36
                com.google.protobuf.q$c$b r1 = com.google.protobuf.C4908q.c.b.ALL_SYMBOLS
                if (r4 == r1) goto L73
                com.google.protobuf.q$c$b r1 = com.google.protobuf.C4908q.c.b.TYPES_ONLY
                if (r4 != r1) goto L5f
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.b
                if (r1 != 0) goto L5e
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.e
                if (r1 == 0) goto L5f
            L5e:
                return r0
            L5f:
                com.google.protobuf.q$c$b r1 = com.google.protobuf.C4908q.c.b.AGGREGATES_ONLY
                if (r4 != r1) goto L36
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.b
                if (r1 != 0) goto L73
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.e
                if (r1 != 0) goto L73
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.c.a
                if (r1 != 0) goto L73
                boolean r1 = r0 instanceof com.google.protobuf.C4908q.l
                if (r1 == 0) goto L36
            L73:
                return r0
            L74:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C4908q.c.c(java.lang.String, com.google.protobuf.q$c$b):com.google.protobuf.q$i");
        }

        public final void d(h hVar) {
            for (h hVar2 : Collections.unmodifiableList(Arrays.asList(hVar.f56434f))) {
                if (this.f56396a.add(hVar2)) {
                    d(hVar2);
                }
            }
        }

        public final i e(String str, i iVar, b bVar) throws d {
            i iVarC;
            String string;
            if (str.startsWith(".")) {
                string = str.substring(1);
                iVarC = c(string, bVar);
            } else {
                int iIndexOf = str.indexOf(46);
                String strSubstring = iIndexOf == -1 ? str : str.substring(0, iIndexOf);
                StringBuilder sb2 = new StringBuilder(iVar.e());
                while (true) {
                    int iLastIndexOf = sb2.lastIndexOf(".");
                    if (iLastIndexOf == -1) {
                        iVarC = c(str, bVar);
                        string = str;
                        break;
                    }
                    int i10 = iLastIndexOf + 1;
                    sb2.setLength(i10);
                    sb2.append(strSubstring);
                    i iVarC2 = c(sb2.toString(), b.AGGREGATES_ONLY);
                    if (iVarC2 != null) {
                        if (iIndexOf != -1) {
                            sb2.setLength(i10);
                            sb2.append(str);
                            iVarC = c(sb2.toString(), bVar);
                        } else {
                            iVarC = iVarC2;
                        }
                        string = sb2.toString();
                        break;
                    }
                    sb2.setLength(iLastIndexOf);
                }
            }
            if (iVarC != null) {
                return iVarC;
            }
            if (!this.f56397b || bVar != b.TYPES_ONLY) {
                throw new d(iVar, F9.j.c("\"", str, "\" is not defined."));
            }
            C4908q.f56377a.warning("The descriptor for message type \"" + str + "\" cannot be found and a placeholder is created for it");
            b bVar2 = new b(string);
            this.f56396a.add(bVar2.f56388c);
            return bVar2;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends i implements K.d<f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C4906p.b f56403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f56404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f56405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f[] f56406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final f[] f56407e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f56408f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap f56409g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ReferenceQueue<f> f56410h = null;

        /* JADX INFO: renamed from: com.google.protobuf.q$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends WeakReference<f> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f56411a;

            public a(int i10, f fVar) {
                super(fVar);
                this.f56411a = i10;
            }
        }

        public e(C4906p.b bVar, h hVar, b bVar2) throws d {
            this.f56403a = bVar;
            this.f56404b = C4908q.a(hVar, bVar2, bVar.getName());
            this.f56405c = hVar;
            if (bVar.f56051c.size() == 0) {
                throw new d(this, "Enums must contain at least one value.");
            }
            this.f56406d = new f[bVar.f56051c.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < bVar.f56051c.size(); i11++) {
                this.f56406d[i11] = new f(bVar.f56051c.get(i11), hVar, this, i11);
            }
            f[] fVarArr = (f[]) this.f56406d.clone();
            this.f56407e = fVarArr;
            Arrays.sort(fVarArr, f.f56412e);
            for (int i12 = 1; i12 < bVar.f56051c.size(); i12++) {
                f[] fVarArr2 = this.f56407e;
                f fVar = fVarArr2[i10];
                f fVar2 = fVarArr2[i12];
                if (fVar.f56414b.f56090c != fVar2.f56414b.f56090c) {
                    i10++;
                    fVarArr2[i10] = fVar2;
                }
            }
            int i13 = i10 + 1;
            this.f56408f = i13;
            Arrays.fill(this.f56407e, i13, bVar.f56051c.size(), (Object) null);
            hVar.f56435g.b(this);
        }

        @Override // com.google.protobuf.C4908q.i
        public final h a() {
            return this.f56405c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String e() {
            return this.f56404b;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String g() {
            return this.f56403a.getName();
        }

        @Override // com.google.protobuf.C4908q.i
        public final InterfaceC4883d0 n() {
            return this.f56403a;
        }

        public final f o(int i10) {
            int i11 = this.f56408f - 1;
            int i12 = 0;
            while (i12 <= i11) {
                int i13 = (i12 + i11) / 2;
                f fVar = this.f56407e[i13];
                int i14 = fVar.f56414b.f56090c;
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

        public final f p(int i10) {
            f fVar;
            f fVarO = o(i10);
            if (fVarO != null) {
                return fVarO;
            }
            synchronized (this) {
                try {
                    if (this.f56410h == null) {
                        this.f56410h = new ReferenceQueue<>();
                        this.f56409g = new HashMap();
                    } else {
                        while (true) {
                            a aVar = (a) this.f56410h.poll();
                            if (aVar == null) {
                                break;
                            }
                            this.f56409g.remove(Integer.valueOf(aVar.f56411a));
                        }
                    }
                    WeakReference weakReference = (WeakReference) this.f56409g.get(Integer.valueOf(i10));
                    fVar = weakReference == null ? null : (f) weakReference.get();
                    if (fVar == null) {
                        fVar = new f(this, Integer.valueOf(i10));
                        this.f56409g.put(Integer.valueOf(i10), new a(i10, fVar));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return fVar;
        }

        public final List<f> q() {
            return Collections.unmodifiableList(Arrays.asList(this.f56406d));
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends i implements Comparable<g>, D.c<g> {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final T0.b[] f56417y = T0.b.values();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C4906p.g f56419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f56420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h f56421d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f56422e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f56423f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c f56424g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f56425h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public b f56426j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final k f56427k;
        public e l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f56428x;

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
            BYTE_STRING(AbstractC4890h.f55854b),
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

            public static c g(C4906p.g.d dVar) {
                return types[dVar.getNumber() - 1];
            }

            public static c valueOf(String str) {
                return (c) Enum.valueOf(c.class, str);
            }

            public static c[] values() {
                return (c[]) $VALUES.clone();
            }

            public final b e() {
                return this.javaType;
            }
        }

        static {
            if (c.types.length != C4906p.g.d.values().length) {
                throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
            }
        }

        public g(C4906p.g gVar, h hVar, b bVar, int i10, boolean z10) throws d {
            this.f56418a = i10;
            this.f56419b = gVar;
            this.f56420c = C4908q.a(hVar, bVar, gVar.getName());
            this.f56421d = hVar;
            if (gVar.hasType()) {
                C4906p.g.d dVarA = C4906p.g.d.a(gVar.f56121e);
                this.f56424g = c.g(dVarA == null ? C4906p.g.d.TYPE_DOUBLE : dVarA);
            }
            this.f56423f = gVar.f56127x;
            if (gVar.f56119c <= 0) {
                throw new d(this, "Field numbers must be positive integers.");
            }
            if (z10) {
                if (!gVar.g()) {
                    throw new d(this, "FieldDescriptorProto.extendee not set for extension field.");
                }
                this.f56425h = null;
                if (bVar != null) {
                    this.f56422e = bVar;
                } else {
                    this.f56422e = null;
                }
                if (gVar.j()) {
                    throw new d(this, "FieldDescriptorProto.oneof_index set for extension field.");
                }
                this.f56427k = null;
            } else {
                if (gVar.g()) {
                    throw new d(this, "FieldDescriptorProto.extendee set for non-extension field.");
                }
                this.f56425h = bVar;
                if (gVar.j()) {
                    int i11 = gVar.f56125j;
                    if (i11 < 0 || i11 >= bVar.f56386a.f56004h.size()) {
                        throw new d(this, "FieldDescriptorProto.oneof_index is out of range for type " + bVar.f56386a.getName());
                    }
                    k kVar = bVar.u().get(gVar.f56125j);
                    this.f56427k = kVar;
                    kVar.f56444f++;
                } else {
                    this.f56427k = null;
                }
                this.f56422e = null;
            }
            hVar.f56435g.b(this);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void o(g gVar) throws d {
            C4906p.g gVar2 = gVar.f56419b;
            boolean zG = gVar2.g();
            h hVar = gVar.f56421d;
            if (zG) {
                i iVarE = hVar.f56435g.e(gVar2.b(), gVar, c.b.TYPES_ONLY);
                if (!(iVarE instanceof b)) {
                    throw new d(gVar, "\"" + gVar2.b() + "\" is not a message type.");
                }
                b bVar = (b) iVarE;
                gVar.f56425h = bVar;
                int i10 = gVar2.f56119c;
                int iBinarySearch = Arrays.binarySearch(bVar.f56395k, i10);
                if (iBinarySearch < 0) {
                    iBinarySearch = (~iBinarySearch) - 1;
                }
                if (iBinarySearch < 0 || i10 >= bVar.l[iBinarySearch]) {
                    StringBuilder sb2 = new StringBuilder("\"");
                    sb2.append(gVar.f56425h.f56387b);
                    sb2.append("\" does not declare ");
                    throw new d(gVar, G8.m.b(gVar2.f56119c, " as an extension number.", sb2));
                }
            }
            if (gVar2.l()) {
                i iVarE2 = hVar.f56435g.e(gVar2.e(), gVar, c.b.TYPES_ONLY);
                if (!gVar2.hasType()) {
                    if (iVarE2 instanceof b) {
                        gVar.f56424g = c.MESSAGE;
                    } else {
                        if (!(iVarE2 instanceof e)) {
                            throw new d(gVar, "\"" + gVar2.e() + "\" is not a type.");
                        }
                        gVar.f56424g = c.ENUM;
                    }
                }
                if (gVar.f56424g.e() == b.MESSAGE) {
                    if (!(iVarE2 instanceof b)) {
                        throw new d(gVar, "\"" + gVar2.e() + "\" is not a message type.");
                    }
                    gVar.f56426j = (b) iVarE2;
                    if (gVar2.f()) {
                        throw new d(gVar, "Messages can't have default values.");
                    }
                } else {
                    if (gVar.f56424g.e() != b.ENUM) {
                        throw new d(gVar, "Field with primitive type has type_name.");
                    }
                    if (!(iVarE2 instanceof e)) {
                        throw new d(gVar, "\"" + gVar2.e() + "\" is not an enum type.");
                    }
                    gVar.l = (e) iVarE2;
                }
            } else if (gVar.f56424g.e() == b.MESSAGE || gVar.f56424g.e() == b.ENUM) {
                throw new d(gVar, "Field with message or enum type missing type_name.");
            }
            if (gVar2.d().f56145d && !gVar.u()) {
                throw new d(gVar, "[packed = true] can only be specified for repeated primitive fields.");
            }
            if (gVar2.f()) {
                if (gVar.i()) {
                    throw new d(gVar, "Repeated fields cannot have default values.");
                }
                try {
                    switch (a.f56384a[gVar.f56424g.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            gVar.f56428x = Integer.valueOf((int) G0.c(gVar2.a(), true, false));
                            break;
                        case 4:
                        case 5:
                            gVar.f56428x = Integer.valueOf((int) G0.c(gVar2.a(), false, false));
                            break;
                        case 6:
                        case 7:
                        case 8:
                            gVar.f56428x = Long.valueOf(G0.c(gVar2.a(), true, true));
                            break;
                        case 9:
                        case 10:
                            gVar.f56428x = Long.valueOf(G0.c(gVar2.a(), false, true));
                            break;
                        case 11:
                            if (gVar2.a().equals("inf")) {
                                gVar.f56428x = Float.valueOf(Float.POSITIVE_INFINITY);
                            } else if (gVar2.a().equals("-inf")) {
                                gVar.f56428x = Float.valueOf(Float.NEGATIVE_INFINITY);
                            } else if (!gVar2.a().equals("nan")) {
                                gVar.f56428x = Float.valueOf(gVar2.a());
                            } else {
                                gVar.f56428x = Float.valueOf(Float.NaN);
                            }
                            break;
                        case 12:
                            if (gVar2.a().equals("inf")) {
                                gVar.f56428x = Double.valueOf(Double.POSITIVE_INFINITY);
                            } else if (gVar2.a().equals("-inf")) {
                                gVar.f56428x = Double.valueOf(Double.NEGATIVE_INFINITY);
                            } else if (!gVar2.a().equals("nan")) {
                                gVar.f56428x = Double.valueOf(gVar2.a());
                            } else {
                                gVar.f56428x = Double.valueOf(Double.NaN);
                            }
                            break;
                        case 13:
                            gVar.f56428x = Boolean.valueOf(gVar2.a());
                            break;
                        case 14:
                            gVar.f56428x = gVar2.a();
                            break;
                        case 15:
                            try {
                                gVar.f56428x = G0.d(gVar2.a());
                            } catch (G0.b e10) {
                                d dVar = new d(gVar, "Couldn't parse default value: " + e10.getMessage());
                                dVar.initCause(e10);
                                throw dVar;
                            }
                            break;
                        case 16:
                            e eVar = gVar.l;
                            String strA = gVar2.a();
                            i iVarC = eVar.f56405c.f56435g.c(eVar.f56404b + '.' + strA, c.b.ALL_SYMBOLS);
                            f fVar = iVarC instanceof f ? (f) iVarC : null;
                            gVar.f56428x = fVar;
                            if (fVar == null) {
                                throw new d(gVar, "Unknown enum default value: \"" + gVar2.a() + '\"');
                            }
                            break;
                            break;
                        case 17:
                        case 18:
                            throw new d(gVar, "Message type had default value.");
                    }
                } catch (NumberFormatException e11) {
                    d dVar2 = new d(gVar, "Could not parse default value: \"" + gVar2.a() + '\"');
                    dVar2.initCause(e11);
                    throw dVar2;
                }
            } else if (gVar.i()) {
                gVar.f56428x = Collections.EMPTY_LIST;
            } else {
                int i11 = a.f56385b[gVar.f56424g.e().ordinal()];
                if (i11 == 1) {
                    gVar.f56428x = gVar.l.q().get(0);
                } else if (i11 != 2) {
                    gVar.f56428x = gVar.f56424g.e().defaultDefault;
                } else {
                    gVar.f56428x = null;
                }
            }
            b bVar2 = gVar.f56425h;
            if (bVar2 == null || !bVar2.f56386a.a().f56243c) {
                return;
            }
            if (!gVar2.g()) {
                throw new d(gVar, "MessageSets cannot have fields, only extensions.");
            }
            if (!gVar.t() || gVar.f56424g != c.MESSAGE) {
                throw new d(gVar, "Extensions of MessageSets must be optional messages.");
            }
        }

        @Override // com.google.protobuf.C4908q.i
        public final h a() {
            return this.f56421d;
        }

        @Override // java.lang.Comparable
        public final int compareTo(g gVar) {
            g gVar2 = gVar;
            if (gVar2.f56425h == this.f56425h) {
                return this.f56419b.f56119c - gVar2.f56419b.f56119c;
            }
            throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
        }

        @Override // com.google.protobuf.C4908q.i
        public final String e() {
            return this.f56420c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String g() {
            return this.f56419b.getName();
        }

        @Override // com.google.protobuf.D.c
        public final int getNumber() {
            return this.f56419b.f56119c;
        }

        @Override // com.google.protobuf.D.c
        public final T0.c h() {
            return j().a();
        }

        @Override // com.google.protobuf.D.c
        public final boolean i() {
            C4906p.g.c cVarA = C4906p.g.c.a(this.f56419b.f56120d);
            if (cVarA == null) {
                cVarA = C4906p.g.c.LABEL_OPTIONAL;
            }
            return cVarA == C4906p.g.c.LABEL_REPEATED;
        }

        @Override // com.google.protobuf.D.c
        public final T0.b j() {
            return f56417y[this.f56424g.ordinal()];
        }

        @Override // com.google.protobuf.D.c
        public final boolean k() {
            if (!u()) {
                return false;
            }
            h.a aVarR = this.f56421d.r();
            h.a aVar = h.a.PROTO2;
            C4906p.g gVar = this.f56419b;
            if (aVarR == aVar) {
                return gVar.d().f56145d;
            }
            return !gVar.d().e() || gVar.d().f56145d;
        }

        @Override // com.google.protobuf.D.c
        public final InterfaceC4889g0.a l(InterfaceC4889g0.a aVar, InterfaceC4889g0 interfaceC4889g0) {
            return ((InterfaceC4883d0.a) aVar).mergeFrom((InterfaceC4883d0) interfaceC4889g0);
        }

        @Override // com.google.protobuf.C4908q.i
        public final InterfaceC4883d0 n() {
            return this.f56419b;
        }

        public final Object p() {
            if (this.f56424g.e() != b.MESSAGE) {
                return this.f56428x;
            }
            throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
        }

        public final e q() {
            if (this.f56424g.e() == b.ENUM) {
                return this.l;
            }
            throw new UnsupportedOperationException(J3.B.a(new StringBuilder("This field is not of enum type. ("), this.f56420c, ")"));
        }

        public final b r() {
            if (this.f56424g.e() == b.MESSAGE) {
                return this.f56426j;
            }
            throw new UnsupportedOperationException(J3.B.a(new StringBuilder("This field is not of message type. ("), this.f56420c, ")"));
        }

        public final boolean s() {
            return this.f56424g == c.MESSAGE && i() && r().f56386a.a().f56246f;
        }

        public final boolean t() {
            C4906p.g.c cVarA = C4906p.g.c.a(this.f56419b.f56120d);
            if (cVarA == null) {
                cVarA = C4906p.g.c.LABEL_OPTIONAL;
            }
            return cVarA == C4906p.g.c.LABEL_OPTIONAL;
        }

        public final String toString() {
            return this.f56420c;
        }

        public final boolean u() {
            return i() && j().g();
        }

        public final boolean v() {
            C4906p.g.c cVarA = C4906p.g.c.a(this.f56419b.f56120d);
            if (cVarA == null) {
                cVarA = C4906p.g.c.LABEL_OPTIONAL;
            }
            return cVarA == C4906p.g.c.LABEL_REQUIRED;
        }

        public final boolean w() {
            if (this.f56424g != c.STRING) {
                return false;
            }
            if (this.f56425h.f56386a.a().f56246f) {
                return true;
            }
            h hVar = this.f56421d;
            if (hVar.r() == h.a.PROTO3) {
                return true;
            }
            return hVar.f56429a.a().f56212g;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$i */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class i {
        public abstract h a();

        public abstract String e();

        public abstract String g();

        public abstract InterfaceC4883d0 n();
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C4906p.l f56436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f56437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f56438c;

        public j(C4906p.l lVar, h hVar, l lVar2) throws d {
            this.f56436a = lVar;
            this.f56438c = hVar;
            this.f56437b = lVar2.f56447b + '.' + lVar.getName();
            hVar.f56435g.b(this);
        }

        @Override // com.google.protobuf.C4908q.i
        public final h a() {
            return this.f56438c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String e() {
            return this.f56437b;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String g() {
            return this.f56436a.getName();
        }

        @Override // com.google.protobuf.C4908q.i
        public final InterfaceC4883d0 n() {
            return this.f56436a;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C4906p.n f56440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f56441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h f56442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f56443e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f56444f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public g[] f56445g;

        public k(C4906p.n nVar, h hVar, b bVar, int i10) {
            this.f56440b = nVar;
            this.f56441c = C4908q.a(hVar, bVar, nVar.getName());
            this.f56442d = hVar;
            this.f56439a = i10;
            this.f56443e = bVar;
        }

        @Override // com.google.protobuf.C4908q.i
        public final h a() {
            return this.f56442d;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String e() {
            return this.f56441c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String g() {
            return this.f56440b.getName();
        }

        @Override // com.google.protobuf.C4908q.i
        public final InterfaceC4883d0 n() {
            return this.f56440b;
        }

        public final boolean o() {
            g[] gVarArr = this.f56445g;
            return gVarArr.length == 1 && gVarArr[0].f56423f;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C4906p.C0654p f56446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f56447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f56448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final j[] f56449d;

        public l(C4906p.C0654p c0654p, h hVar) throws d {
            this.f56446a = c0654p;
            this.f56447b = C4908q.a(hVar, null, c0654p.getName());
            this.f56448c = hVar;
            this.f56449d = new j[c0654p.f56307c.size()];
            for (int i10 = 0; i10 < c0654p.f56307c.size(); i10++) {
                this.f56449d[i10] = new j(c0654p.f56307c.get(i10), hVar, this);
            }
            hVar.f56435g.b(this);
        }

        @Override // com.google.protobuf.C4908q.i
        public final h a() {
            return this.f56448c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String e() {
            return this.f56447b;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String g() {
            return this.f56446a.getName();
        }

        @Override // com.google.protobuf.C4908q.i
        public final InterfaceC4883d0 n() {
            return this.f56446a;
        }
    }

    public static String a(h hVar, b bVar, String str) {
        if (bVar != null) {
            return bVar.f56387b + '.' + str;
        }
        String strB = hVar.f56429a.b();
        if (strB.isEmpty()) {
            return str;
        }
        return strB + '.' + str;
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Exception {
        private static final long serialVersionUID = 5750205775490483148L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC4883d0 f56402a;

        public d(i iVar, String str) {
            super(iVar.e() + ": " + str);
            iVar.e();
            this.f56402a = iVar.n();
        }

        public d(h hVar, String str) {
            super(hVar.f56429a.getName() + ": " + str);
            hVar.g();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends i implements K.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f56412e = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C4906p.d f56414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f56415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final e f56416d;

        /* JADX INFO: renamed from: com.google.protobuf.q$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Comparator<f> {
            @Override // java.util.Comparator
            public final int compare(f fVar, f fVar2) {
                return Integer.valueOf(fVar.f56414b.f56090c).compareTo(Integer.valueOf(fVar2.f56414b.f56090c));
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.q$f$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b {
        }

        public f(C4906p.d dVar, h hVar, e eVar, int i10) throws d {
            this.f56413a = i10;
            this.f56414b = dVar;
            this.f56416d = eVar;
            this.f56415c = eVar.f56404b + '.' + dVar.getName();
            hVar.f56435g.b(this);
        }

        @Override // com.google.protobuf.C4908q.i
        public final h a() {
            return this.f56416d.f56405c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String e() {
            return this.f56415c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String g() {
            return this.f56414b.getName();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.f56414b.f56090c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final InterfaceC4883d0 n() {
            return this.f56414b;
        }

        public final String toString() {
            return this.f56414b.getName();
        }

        public f(e eVar, Integer num) {
            String str = "UNKNOWN_ENUM_VALUE_" + eVar.f56403a.getName() + "_" + num;
            C4906p.d.b bVarC = C4906p.d.f56086f.toBuilder();
            str.getClass();
            bVarC.f56094b = str;
            bVarC.f56093a |= 1;
            bVarC.onChanged();
            bVarC.f56095c = num.intValue();
            bVarC.f56093a |= 2;
            bVarC.onChanged();
            C4906p.d dVarA = bVarC.buildPartial();
            if (dVarA.isInitialized()) {
                this.f56413a = -1;
                this.f56414b = dVarA;
                this.f56416d = eVar;
                this.f56415c = eVar.f56404b + '.' + dVarA.getName();
                return;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) dVarA);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C4906p.i f56429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b[] f56430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e[] f56431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final l[] f56432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final g[] f56433e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final h[] f56434f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final c f56435g;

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

        public h(C4906p.i iVar, h[] hVarArr, c cVar) throws d {
            this.f56435g = cVar;
            this.f56429a = iVar;
            HashMap map = new HashMap();
            for (h hVar : hVarArr) {
                map.put(hVar.f56429a.getName(), hVar);
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < iVar.f56168e.size(); i10++) {
                int iG = ((J) iVar.f56168e).g(i10);
                if (iG < 0 || iG >= iVar.f56167d.size()) {
                    throw new d(this, "Invalid public dependency index.");
                }
                h hVar2 = (h) map.get(iVar.f56167d.get(iG));
                if (hVar2 != null) {
                    arrayList.add(hVar2);
                }
            }
            h[] hVarArr2 = new h[arrayList.size()];
            this.f56434f = hVarArr2;
            arrayList.toArray(hVarArr2);
            cVar.a(this, this.f56429a.b());
            this.f56430b = iVar.f56170g.size() > 0 ? new b[iVar.f56170g.size()] : C4908q.f56379c;
            for (int i11 = 0; i11 < iVar.f56170g.size(); i11++) {
                this.f56430b[i11] = new b(iVar.f56170g.get(i11), this, null);
            }
            this.f56431c = iVar.f56171h.size() > 0 ? new e[iVar.f56171h.size()] : C4908q.f56381e;
            for (int i12 = 0; i12 < iVar.f56171h.size(); i12++) {
                this.f56431c[i12] = new e(iVar.f56171h.get(i12), this, null);
            }
            this.f56432d = iVar.f56172j.size() > 0 ? new l[iVar.f56172j.size()] : C4908q.f56382f;
            for (int i13 = 0; i13 < iVar.f56172j.size(); i13++) {
                this.f56432d[i13] = new l(iVar.f56172j.get(i13), this);
            }
            this.f56433e = iVar.f56173k.size() > 0 ? new g[iVar.f56173k.size()] : C4908q.f56380d;
            for (int i14 = 0; i14 < iVar.f56173k.size(); i14++) {
                this.f56433e[i14] = new g(iVar.f56173k.get(i14), this, null, i14, true);
            }
        }

        public static h o(C4906p.i iVar, h[] hVarArr) throws d {
            h hVar = new h(iVar, hVarArr, new c(hVarArr));
            for (b bVar : hVar.f56430b) {
                bVar.o();
            }
            for (l lVar : hVar.f56432d) {
                for (j jVar : lVar.f56449d) {
                    h hVar2 = jVar.f56438c;
                    c cVar = hVar2.f56435g;
                    C4906p.l lVar2 = jVar.f56436a;
                    String strA = lVar2.a();
                    c.b bVar2 = c.b.TYPES_ONLY;
                    i iVarE = cVar.e(strA, jVar, bVar2);
                    if (!(iVarE instanceof b)) {
                        throw new d(jVar, "\"" + lVar2.a() + "\" is not a message type.");
                    }
                    i iVarE2 = hVar2.f56435g.e(lVar2.c(), jVar, bVar2);
                    if (!(iVarE2 instanceof b)) {
                        throw new d(jVar, "\"" + lVar2.c() + "\" is not a message type.");
                    }
                }
            }
            for (g gVar : hVar.f56433e) {
                g.o(gVar);
            }
            return hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static h s(String[] strArr, h[] hVarArr) {
            byte[] bytes;
            if (strArr.length == 1) {
                bytes = strArr[0].getBytes(K.f55773b);
            } else {
                StringBuilder sb2 = new StringBuilder();
                for (String str : strArr) {
                    sb2.append(str);
                }
                bytes = sb2.toString().getBytes(K.f55773b);
            }
            try {
                C4906p.i iVar = (C4906p.i) C4906p.i.f56162M.parseFrom(bytes);
                try {
                    return o(iVar, hVarArr);
                } catch (d e10) {
                    throw new IllegalArgumentException("Invalid embedded descriptor for \"" + iVar.getName() + "\".", e10);
                }
            } catch (L e11) {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e11);
            }
        }

        @Override // com.google.protobuf.C4908q.i
        public final String e() {
            return this.f56429a.getName();
        }

        @Override // com.google.protobuf.C4908q.i
        public final String g() {
            return this.f56429a.getName();
        }

        @Override // com.google.protobuf.C4908q.i
        public final InterfaceC4883d0 n() {
            return this.f56429a;
        }

        public final List<e> p() {
            return Collections.unmodifiableList(Arrays.asList(this.f56431c));
        }

        public final List<b> q() {
            return Collections.unmodifiableList(Arrays.asList(this.f56430b));
        }

        public final a r() {
            a aVar = a.PROTO3;
            return aVar.name.equals(this.f56429a.d()) ? aVar : a.PROTO2;
        }

        @Override // com.google.protobuf.C4908q.i
        public final h a() {
            return this;
        }

        public h(String str, b bVar) throws d {
            c cVar = new c(new h[0]);
            this.f56435g = cVar;
            C4906p.i.b bVarH = C4906p.i.f56161L.toBuilder();
            String str2 = bVar.f56387b + ".placeholder.proto";
            str2.getClass();
            bVarH.f56183b = str2;
            bVarH.f56182a |= 1;
            bVarH.onChanged();
            str.getClass();
            bVarH.f56184c = str;
            bVarH.f56182a |= 2;
            bVarH.onChanged();
            z0<C4906p.a, C4906p.a.b, Object> z0Var = bVarH.f56189h;
            C4906p.a aVar = bVar.f56386a;
            if (z0Var == null) {
                aVar.getClass();
                bVarH.c();
                bVarH.f56188g.add(aVar);
                bVarH.onChanged();
            } else {
                z0Var.f(aVar);
            }
            C4906p.i iVarA = bVarH.buildPartial();
            if (iVarA.isInitialized()) {
                this.f56429a = iVarA;
                this.f56434f = new h[0];
                this.f56430b = new b[]{bVar};
                this.f56431c = C4908q.f56381e;
                this.f56432d = C4908q.f56382f;
                this.f56433e = C4908q.f56380d;
                cVar.a(this, str);
                cVar.b(bVar);
                return;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) iVarA);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C4906p.a f56386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f56387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f56388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b[] f56389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e[] f56390e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final g[] f56391f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final g[] f56392g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final g[] f56393h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final k[] f56394j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int[] f56395k;
        public final int[] l;

        public b(C4906p.a aVar, h hVar, b bVar) throws d {
            this.f56386a = aVar;
            this.f56387b = C4908q.a(hVar, bVar, aVar.getName());
            this.f56388c = hVar;
            this.f56394j = aVar.f56004h.size() > 0 ? new k[aVar.f56004h.size()] : C4908q.f56383g;
            int i10 = 0;
            for (int i11 = 0; i11 < aVar.f56004h.size(); i11++) {
                this.f56394j[i11] = new k(aVar.f56004h.get(i11), hVar, this, i11);
            }
            this.f56389d = aVar.f56001e.size() > 0 ? new b[aVar.f56001e.size()] : C4908q.f56379c;
            for (int i12 = 0; i12 < aVar.f56001e.size(); i12++) {
                this.f56389d[i12] = new b(aVar.f56001e.get(i12), hVar, this);
            }
            this.f56390e = aVar.f56002f.size() > 0 ? new e[aVar.f56002f.size()] : C4908q.f56381e;
            for (int i13 = 0; i13 < aVar.f56002f.size(); i13++) {
                this.f56390e[i13] = new e(aVar.f56002f.get(i13), hVar, this);
            }
            this.f56391f = aVar.f55999c.size() > 0 ? new g[aVar.f55999c.size()] : C4908q.f56380d;
            for (int i14 = 0; i14 < aVar.f55999c.size(); i14++) {
                this.f56391f[i14] = new g(aVar.f55999c.get(i14), hVar, this, i14, false);
            }
            this.f56392g = aVar.f55999c.size() > 0 ? (g[]) this.f56391f.clone() : C4908q.f56380d;
            this.f56393h = aVar.f56000d.size() > 0 ? new g[aVar.f56000d.size()] : C4908q.f56380d;
            for (int i15 = 0; i15 < aVar.f56000d.size(); i15++) {
                this.f56393h[i15] = new g(aVar.f56000d.get(i15), hVar, this, i15, true);
            }
            for (int i16 = 0; i16 < aVar.f56004h.size(); i16++) {
                k kVar = this.f56394j[i16];
                kVar.f56445g = new g[kVar.f56444f];
                kVar.f56444f = 0;
            }
            for (int i17 = 0; i17 < aVar.f55999c.size(); i17++) {
                g gVar = this.f56391f[i17];
                k kVar2 = gVar.f56427k;
                if (kVar2 != null) {
                    g[] gVarArr = kVar2.f56445g;
                    int i18 = kVar2.f56444f;
                    kVar2.f56444f = i18 + 1;
                    gVarArr[i18] = gVar;
                }
            }
            int i19 = 0;
            for (k kVar3 : this.f56394j) {
                if (kVar3.o()) {
                    i19++;
                } else if (i19 > 0) {
                    throw new d(this, "Synthetic oneofs must come last.");
                }
            }
            int length = this.f56394j.length;
            hVar.f56435g.b(this);
            if (aVar.f56003g.size() <= 0) {
                int[] iArr = C4908q.f56378b;
                this.f56395k = iArr;
                this.l = iArr;
                return;
            }
            this.f56395k = new int[aVar.f56003g.size()];
            this.l = new int[aVar.f56003g.size()];
            for (C4906p.a.c cVar : aVar.f56003g) {
                this.f56395k[i10] = cVar.f56029b;
                this.l[i10] = cVar.f56030c;
                i10++;
            }
            Arrays.sort(this.f56395k);
            Arrays.sort(this.l);
        }

        @Override // com.google.protobuf.C4908q.i
        public final h a() {
            return this.f56388c;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String e() {
            return this.f56387b;
        }

        @Override // com.google.protobuf.C4908q.i
        public final String g() {
            return this.f56386a.getName();
        }

        @Override // com.google.protobuf.C4908q.i
        public final InterfaceC4883d0 n() {
            return this.f56386a;
        }

        public final void o() throws d {
            for (b bVar : this.f56389d) {
                bVar.o();
            }
            for (g gVar : this.f56391f) {
                g.o(gVar);
            }
            g[] gVarArr = this.f56392g;
            Arrays.sort(gVarArr);
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= gVarArr.length) {
                    for (g gVar2 : this.f56393h) {
                        g.o(gVar2);
                    }
                    return;
                }
                g gVar3 = gVarArr[i10];
                g gVar4 = gVarArr[i11];
                if (gVar3.f56419b.f56119c == gVar4.f56419b.f56119c) {
                    throw new d(gVar4, "Field number " + gVar4.f56419b.f56119c + " has already been used in \"" + gVar4.f56425h.f56387b + "\" by field \"" + gVar3.f56419b.getName() + "\".");
                }
                i10 = i11;
            }
        }

        public final g p(String str) {
            i iVarC = this.f56388c.f56435g.c(this.f56387b + '.' + str, c.b.ALL_SYMBOLS);
            if (iVarC instanceof g) {
                return (g) iVarC;
            }
            return null;
        }

        public final g q(int i10) {
            g[] gVarArr = this.f56392g;
            int length = gVarArr.length;
            T0.b[] bVarArr = g.f56417y;
            Logger logger = C4908q.f56377a;
            int i11 = length - 1;
            int i12 = 0;
            while (i12 <= i11) {
                int i13 = (i12 + i11) / 2;
                g gVar = gVarArr[i13];
                int i14 = gVar.f56419b.f56119c;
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

        public final List<e> r() {
            return Collections.unmodifiableList(Arrays.asList(this.f56390e));
        }

        public final List<g> s() {
            return Collections.unmodifiableList(Arrays.asList(this.f56391f));
        }

        public final List<b> t() {
            return Collections.unmodifiableList(Arrays.asList(this.f56389d));
        }

        public final List<k> u() {
            return Collections.unmodifiableList(Arrays.asList(this.f56394j));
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
            C4906p.a.b bVarB = C4906p.a.f55996y.toBuilder();
            strSubstring2.getClass();
            bVarB.f56015b = strSubstring2;
            bVarB.f56014a |= 1;
            bVarB.onChanged();
            C4906p.a.c.b bVarC = C4906p.a.c.f56026f.toBuilder();
            bVarC.f56034b = 1;
            bVarC.f56033a |= 1;
            bVarC.onChanged();
            bVarC.f56035c = 536870912;
            bVarC.f56033a |= 2;
            bVarC.onChanged();
            C4906p.a.c cVarA = bVarC.buildPartial();
            if (cVarA.isInitialized()) {
                z0<C4906p.a.c, C4906p.a.c.b, Object> z0Var = bVarB.f56024x;
                if (z0Var == null) {
                    bVarB.c();
                    bVarB.l.add(cVarA);
                    bVarB.onChanged();
                } else {
                    z0Var.f(cVarA);
                }
                C4906p.a aVarA = bVarB.buildPartial();
                if (aVarA.isInitialized()) {
                    this.f56386a = aVarA;
                    this.f56387b = str;
                    this.f56389d = C4908q.f56379c;
                    this.f56390e = C4908q.f56381e;
                    g[] gVarArr = C4908q.f56380d;
                    this.f56391f = gVarArr;
                    this.f56392g = gVarArr;
                    this.f56393h = gVarArr;
                    this.f56394j = C4908q.f56383g;
                    this.f56388c = new h(strSubstring, this);
                    this.f56395k = new int[]{1};
                    this.l = new int[]{536870912};
                    return;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) aVarA);
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarA);
        }
    }
}
