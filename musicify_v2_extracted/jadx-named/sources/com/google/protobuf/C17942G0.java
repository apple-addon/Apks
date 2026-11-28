package com.google.protobuf;

import com.apple.android.music.playback.C13449BR;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import p118F9.C1357c;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.google.protobuf.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17942G0 {

    /* JADX INFO: renamed from: a */
    public static final Logger f57163a = Logger.getLogger(C17942G0.class.getName());

    /* JADX INFO: renamed from: com.google.protobuf.G0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57164a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f57165b;

        static {
            int[] iArr = new int[C18007q.g.c.values().length];
            f57165b = iArr;
            try {
                iArr[C18007q.g.c.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57165b[C18007q.g.c.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57165b[C18007q.g.c.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57165b[C18007q.g.c.INT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57165b[C18007q.g.c.SINT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57165b[C18007q.g.c.SFIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57165b[C18007q.g.c.BOOL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57165b[C18007q.g.c.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57165b[C18007q.g.c.DOUBLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57165b[C18007q.g.c.UINT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57165b[C18007q.g.c.FIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57165b[C18007q.g.c.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57165b[C18007q.g.c.FIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57165b[C18007q.g.c.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57165b[C18007q.g.c.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57165b[C18007q.g.c.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57165b[C18007q.g.c.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57165b[C18007q.g.c.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[C18007q.g.b.values().length];
            f57164a = iArr2;
            try {
                iArr2[C18007q.g.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f57164a[C18007q.g.b.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f57164a[C18007q.g.b.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f57164a[C18007q.g.b.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.G0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends IOException {
        private static final long serialVersionUID = -8164033650142593304L;
    }

    /* JADX INFO: renamed from: com.google.protobuf.G0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f57166b;

        /* JADX INFO: renamed from: a */
        public final C17948J0 f57167a;

        /* JADX INFO: renamed from: com.google.protobuf.G0$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements Comparable<a> {

            /* JADX INFO: renamed from: a */
            public final Object f57168a;

            /* JADX INFO: renamed from: b */
            public final C17970V f57169b;

            public a(C18007q.g gVar, Object obj) {
                if (obj instanceof C17970V) {
                    this.f57169b = (C17970V) obj;
                } else {
                    this.f57168a = obj;
                }
                gVar.m23962r().m23948s().get(0).f57920g.m23971e();
            }

            @Override // java.lang.Comparable
            public final int compareTo(a aVar) {
                C17942G0.f57163a.info("Invalid key for map field.");
                return -1;
            }
        }

        static {
            int i10 = C17948J0.f57247b;
            f57166b = new c(C17948J0.a.f57249a);
        }

        public c(C17948J0 c17948j0) {
            this.f57167a = c17948j0;
        }

        /* JADX INFO: renamed from: d */
        public static void m23230d(int i10, int i11, List<?> list, d dVar) throws IOException {
            for (Object obj : list) {
                dVar.m23237c(String.valueOf(i10));
                dVar.m23237c(": ");
                int i12 = i11 & 7;
                if (i12 == 0) {
                    long jLongValue = ((Long) obj).longValue();
                    Logger logger = C17942G0.f57163a;
                    dVar.m23237c(jLongValue >= 0 ? Long.toString(jLongValue) : BigInteger.valueOf(jLongValue & Long.MAX_VALUE).setBit(63).toString());
                } else if (i12 == 1) {
                    dVar.m23237c(String.format(null, "0x%016x", (Long) obj));
                } else if (i12 == 2) {
                    try {
                        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                        C17954M0 c17954m0 = C17954M0.f57256b;
                        C17954M0.a aVar = new C17954M0.a();
                        try {
                            try {
                                AbstractC17991i abstractC17991iMo23445s = abstractC17989h.mo23445s();
                                aVar.m23319f(abstractC17991iMo23445s);
                                abstractC17991iMo23445s.mo23465a(0);
                                C17954M0 c17954m0Build = aVar.build();
                                dVar.m23237c("{");
                                dVar.m23235a();
                                dVar.f57171b.append("  ");
                                m23231e(c17954m0Build, dVar);
                                dVar.m23236b();
                                dVar.m23237c("}");
                            } catch (C17951L e10) {
                                throw e10;
                            }
                        } catch (IOException e11) {
                            throw new RuntimeException("Reading from a ByteString threw an IOException (should never happen).", e11);
                        }
                    } catch (C17951L unused) {
                        dVar.m23237c("\"");
                        Logger logger2 = C17942G0.f57163a;
                        dVar.m23237c(C17944H0.m23241a((AbstractC17989h) obj));
                        dVar.m23237c("\"");
                    }
                } else if (i12 == 3) {
                    m23231e((C17954M0) obj, dVar);
                } else {
                    if (i12 != 5) {
                        throw new IllegalArgumentException(C1357c.m2282a(i11, "Bad tag: "));
                    }
                    dVar.m23237c(String.format(null, "0x%08x", (Integer) obj));
                }
                dVar.m23235a();
            }
        }

        /* JADX INFO: renamed from: e */
        public static void m23231e(C17954M0 c17954m0, d dVar) throws IOException {
            for (Map.Entry entry : ((Map) c17954m0.f57258a.clone()).entrySet()) {
                int iIntValue = ((Integer) entry.getKey()).intValue();
                C17954M0.b bVar = (C17954M0.b) entry.getValue();
                m23230d(iIntValue, 0, bVar.f57261a, dVar);
                m23230d(iIntValue, 5, bVar.f57262b, dVar);
                m23230d(iIntValue, 1, bVar.f57263c, dVar);
                m23230d(iIntValue, 2, bVar.f57264d, dVar);
                for (C17954M0 c17954m1 : bVar.f57265e) {
                    dVar.m23237c(((Integer) entry.getKey()).toString());
                    dVar.m23237c(" {");
                    dVar.m23235a();
                    dVar.f57171b.append("  ");
                    m23231e(c17954m1, dVar);
                    dVar.m23236b();
                    dVar.m23237c("}");
                    dVar.m23235a();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m23232a(InterfaceC17994j0 interfaceC17994j0, d dVar) throws IOException {
            if (interfaceC17994j0.getDescriptorForType().f57882b.equals("google.protobuf.Any")) {
                C18007q.b descriptorForType = interfaceC17994j0.getDescriptorForType();
                C18007q.g gVarM23946q = descriptorForType.m23946q(1);
                C18007q.g gVarM23946q2 = descriptorForType.m23946q(2);
                if (gVarM23946q != null && gVarM23946q.f57920g == C18007q.g.c.STRING && gVarM23946q2 != null && gVarM23946q2.f57920g == C18007q.g.c.BYTES) {
                    String str = (String) interfaceC17994j0.getField(gVarM23946q);
                    if (!str.isEmpty()) {
                        Object field = interfaceC17994j0.getField(gVarM23946q2);
                        try {
                            this.f57167a.getClass();
                            String[] strArrSplit = str.split("/");
                            if (strArrSplit.length == 1) {
                                throw new C17951L("Invalid type url found: ".concat(str));
                            }
                            C18007q.b bVar = (C18007q.b) Collections.EMPTY_MAP.get(strArrSplit[strArrSplit.length - 1]);
                            if (bVar != null) {
                                C18011s.c cVar = new C18011s.c(C18011s.m23981a(bVar).f57954a);
                                cVar.mergeFrom((AbstractC17989h) field);
                                dVar.m23237c("[");
                                dVar.m23237c(str);
                                dVar.m23237c("] {");
                                dVar.m23235a();
                                dVar.f57171b.append("  ");
                                m23232a(cVar, dVar);
                                dVar.m23236b();
                                dVar.m23237c("}");
                                dVar.m23235a();
                                return;
                            }
                        } catch (C17951L unused) {
                        }
                    }
                }
            }
            for (Map.Entry<C18007q.g, Object> entry : interfaceC17994j0.getAllFields().entrySet()) {
                C18007q.g key = entry.getKey();
                Object value = entry.getValue();
                if (key.m23963s()) {
                    ArrayList<a> arrayList = new ArrayList();
                    Iterator it = ((List) value).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new a(key, it.next()));
                    }
                    Collections.sort(arrayList);
                    for (a aVar : arrayList) {
                        Object obj = aVar.f57169b;
                        if (obj == null) {
                            obj = aVar.f57168a;
                        }
                        m23233b(key, obj, dVar);
                    }
                } else if (key.mo23196i()) {
                    Iterator it2 = ((List) value).iterator();
                    while (it2.hasNext()) {
                        m23233b(key, it2.next(), dVar);
                    }
                } else {
                    m23233b(key, value, dVar);
                }
            }
            m23231e(interfaceC17994j0.getUnknownFields(), dVar);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004f  */
        /* JADX INFO: renamed from: b */
        public final void m23233b(C18007q.g gVar, Object obj, d dVar) throws IOException {
            boolean zM23768g = gVar.f57915b.m23768g();
            C18005p.g gVar2 = gVar.f57915b;
            if (zM23768g) {
                dVar.m23237c("[");
                boolean z10 = gVar.f57921h.f57881a.m23697a().f57736c;
                String str = gVar.f57916c;
                if (!z10 || gVar.f57920g != C18007q.g.c.MESSAGE || !gVar.m23964t()) {
                    dVar.m23237c(str);
                } else {
                    if (!gVar2.m23768g()) {
                        throw new UnsupportedOperationException(C1364j.m2297c("This field is not an extension. (", str, ")"));
                    }
                    if (gVar.f57918e == gVar.m23962r()) {
                        dVar.m23237c(gVar.m23962r().f57882b);
                    } else {
                        dVar.m23237c(str);
                    }
                }
                dVar.m23237c("]");
            } else if (gVar.f57920g == C18007q.g.c.GROUP) {
                dVar.m23237c(gVar.m23962r().f57881a.getName());
            } else {
                dVar.m23237c(gVar2.getName());
            }
            C18007q.g.b bVarM23971e = gVar.f57920g.m23971e();
            C18007q.g.b bVar = C18007q.g.b.MESSAGE;
            if (bVarM23971e == bVar) {
                dVar.m23237c(" {");
                dVar.m23235a();
                dVar.f57171b.append("  ");
            } else {
                dVar.m23237c(": ");
            }
            switch (a.f57165b[gVar.f57920g.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    dVar.m23237c(((Integer) obj).toString());
                    break;
                case 4:
                case 5:
                case 6:
                    dVar.m23237c(((Long) obj).toString());
                    break;
                case 7:
                    dVar.m23237c(((Boolean) obj).toString());
                    break;
                case 8:
                    dVar.m23237c(((Float) obj).toString());
                    break;
                case 9:
                    dVar.m23237c(((Double) obj).toString());
                    break;
                case 10:
                case 11:
                    int iIntValue = ((Integer) obj).intValue();
                    Logger logger = C17942G0.f57163a;
                    dVar.m23237c(iIntValue >= 0 ? Integer.toString(iIntValue) : Long.toString(((long) iIntValue) & 4294967295L));
                    break;
                case 12:
                case 13:
                    long jLongValue = ((Long) obj).longValue();
                    Logger logger2 = C17942G0.f57163a;
                    dVar.m23237c(jLongValue >= 0 ? Long.toString(jLongValue) : BigInteger.valueOf(jLongValue & Long.MAX_VALUE).setBit(63).toString());
                    break;
                case 14:
                    dVar.m23237c("\"");
                    dVar.m23237c(C17944H0.m23241a(AbstractC17989h.m23436g((String) obj)));
                    dVar.m23237c("\"");
                    break;
                case 15:
                    dVar.m23237c("\"");
                    if (obj instanceof AbstractC17989h) {
                        Logger logger3 = C17942G0.f57163a;
                        dVar.m23237c(C17944H0.m23241a((AbstractC17989h) obj));
                    } else {
                        Logger logger4 = C17942G0.f57163a;
                        dVar.m23237c(C17944H0.m23242b(new C17946I0((byte[]) obj)));
                    }
                    dVar.m23237c("\"");
                    break;
                case 16:
                    dVar.m23237c(((C18007q.f) obj).f57910b.getName());
                    break;
                case 17:
                case 18:
                    m23232a((InterfaceC17994j0) obj, dVar);
                    break;
            }
            if (gVar.f57920g.m23971e() == bVar) {
                dVar.m23236b();
                dVar.m23237c("}");
            }
            dVar.m23235a();
        }

        /* JADX INFO: renamed from: c */
        public final String m23234c(InterfaceC17994j0 interfaceC17994j0) {
            try {
                StringBuilder sb2 = new StringBuilder();
                Logger logger = C17942G0.f57163a;
                m23232a(interfaceC17994j0, new d(sb2));
                return sb2.toString();
            } catch (IOException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.G0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final StringBuilder f57170a;

        /* JADX INFO: renamed from: b */
        public final StringBuilder f57171b = new StringBuilder();

        /* JADX INFO: renamed from: c */
        public boolean f57172c = false;

        public d(StringBuilder sb2) {
            this.f57170a = sb2;
        }

        /* JADX INFO: renamed from: a */
        public final void m23235a() throws IOException {
            this.f57170a.append((CharSequence) "\n");
            this.f57172c = true;
        }

        /* JADX INFO: renamed from: b */
        public final void m23236b() {
            StringBuilder sb2 = this.f57171b;
            int length = sb2.length();
            if (length == 0) {
                throw new IllegalArgumentException(" Outdent() without matching Indent().");
            }
            sb2.setLength(length - 2);
        }

        /* JADX INFO: renamed from: c */
        public final void m23237c(CharSequence charSequence) throws IOException {
            boolean z10 = this.f57172c;
            StringBuilder sb2 = this.f57170a;
            if (z10) {
                this.f57172c = false;
                sb2.append((CharSequence) this.f57171b);
            }
            sb2.append(charSequence);
        }
    }

    static {
        int i10 = C17948J0.f57247b;
        C17948J0 c17948j0 = C17948J0.a.f57249a;
    }

    /* JADX INFO: renamed from: a */
    public static int m23226a(byte b10) {
        if (48 > b10 || b10 > 57) {
            return (97 > b10 || b10 > 122) ? b10 - 55 : b10 - 87;
        }
        return b10 - 48;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m23227b(byte b10) {
        if (48 <= b10 && b10 <= 57) {
            return true;
        }
        if (97 > b10 || b10 > 102) {
            return 65 <= b10 && b10 <= 70;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static long m23228c(String str, boolean z10, boolean z11) throws NumberFormatException {
        int i10;
        int i11 = 0;
        if (str.startsWith("-", 0)) {
            if (!z10) {
                throw new NumberFormatException("Number must be positive: ".concat(str));
            }
            i11 = 1;
        }
        int i12 = i11;
        if (str.startsWith("0x", i11)) {
            i11 += 2;
            i10 = 16;
        } else {
            i10 = str.startsWith("0", i11) ? 8 : 10;
        }
        String strSubstring = str.substring(i11);
        if (strSubstring.length() < 16) {
            long j10 = Long.parseLong(strSubstring, i10);
            if (i12 != 0) {
                j10 = -j10;
            }
            if (!z11) {
                if (z10) {
                    if (j10 > 2147483647L || j10 < -2147483648L) {
                        throw new NumberFormatException("Number out of range for 32-bit signed integer: ".concat(str));
                    }
                } else if (j10 >= 4294967296L || j10 < 0) {
                    throw new NumberFormatException("Number out of range for 32-bit unsigned integer: ".concat(str));
                }
            }
            return j10;
        }
        BigInteger bigInteger = new BigInteger(strSubstring, i10);
        if (i12 != 0) {
            bigInteger = bigInteger.negate();
        }
        if (z11) {
            if (z10) {
                if (bigInteger.bitLength() > 63) {
                    throw new NumberFormatException("Number out of range for 64-bit signed integer: ".concat(str));
                }
            } else if (bigInteger.bitLength() > 64) {
                throw new NumberFormatException("Number out of range for 64-bit unsigned integer: ".concat(str));
            }
        } else if (z10) {
            if (bigInteger.bitLength() > 31) {
                throw new NumberFormatException("Number out of range for 32-bit signed integer: ".concat(str));
            }
        } else if (bigInteger.bitLength() > 32) {
            throw new NumberFormatException("Number out of range for 32-bit unsigned integer: ".concat(str));
        }
        return bigInteger.longValue();
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC17989h.h m23229d(String str) throws b {
        int i10;
        int i11;
        int length;
        int i12;
        byte b10;
        byte b11;
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g(str.toString());
        byte[] bArr = hVarM23436g.f57340d;
        int length2 = bArr.length;
        byte[] bArr2 = new byte[length2];
        int i13 = 0;
        int i14 = 0;
        while (i13 < bArr.length) {
            byte b12 = bArr[i13];
            if (b12 == 92) {
                int i15 = i13 + 1;
                if (i15 >= bArr.length) {
                    throw new b("Invalid escape sequence: '\\' at end of string.");
                }
                byte b13 = bArr[i15];
                if (48 > b13 || b13 > 55) {
                    if (b13 == 34) {
                        i10 = i14 + 1;
                        bArr2[i14] = 34;
                    } else if (b13 == 39) {
                        i10 = i14 + 1;
                        bArr2[i14] = 39;
                    } else if (b13 != 63) {
                        if (b13 == 85) {
                            int i16 = i13 + 2;
                            i11 = i13 + 9;
                            if (i11 >= bArr.length) {
                                throw new b("Invalid escape sequence: '\\U' with too few hex chars");
                            }
                            int iM23226a = 0;
                            int i17 = i16;
                            while (true) {
                                int i18 = i13 + 10;
                                if (i17 < i18) {
                                    byte b14 = bArr[i17];
                                    if (!m23227b(b14)) {
                                        throw new b("Invalid escape sequence: '\\U' with too few hex chars");
                                    }
                                    iM23226a = (iM23226a << 4) | m23226a(b14);
                                    i17++;
                                } else {
                                    if (!Character.isValidCodePoint(iM23226a)) {
                                        StringBuilder sb2 = new StringBuilder("Invalid escape sequence: '\\U");
                                        AbstractC17989h abstractC17989hMo23447y = hVarM23436g.mo23447y(i16, i18);
                                        abstractC17989hMo23447y.getClass();
                                        sb2.append(abstractC17989hMo23447y.m23438B(C17949K.f57250a));
                                        sb2.append("' is not a valid code point value");
                                        throw new b(sb2.toString());
                                    }
                                    Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iM23226a);
                                    if (unicodeBlockOf != null && (unicodeBlockOf.equals(Character.UnicodeBlock.LOW_SURROGATES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIGH_SURROGATES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIGH_PRIVATE_USE_SURROGATES))) {
                                        StringBuilder sb3 = new StringBuilder("Invalid escape sequence: '\\U");
                                        AbstractC17989h abstractC17989hMo23447y2 = hVarM23436g.mo23447y(i16, i18);
                                        abstractC17989hMo23447y2.getClass();
                                        sb3.append(abstractC17989hMo23447y2.m23438B(C17949K.f57250a));
                                        sb3.append("' refers to a surrogate code unit");
                                        throw new b(sb3.toString());
                                    }
                                    byte[] bytes = new String(new int[]{iM23226a}, 0, 1).getBytes(C17949K.f57250a);
                                    System.arraycopy(bytes, 0, bArr2, i14, bytes.length);
                                    length = bytes.length;
                                }
                            }
                        } else if (b13 == 92) {
                            i10 = i14 + 1;
                            bArr2[i14] = 92;
                        } else if (b13 == 102) {
                            i10 = i14 + 1;
                            bArr2[i14] = 12;
                        } else if (b13 == 110) {
                            i10 = i14 + 1;
                            bArr2[i14] = 10;
                        } else if (b13 == 114) {
                            i10 = i14 + 1;
                            bArr2[i14] = 13;
                        } else if (b13 == 120) {
                            int i19 = i13 + 2;
                            if (i19 >= bArr.length || !m23227b(bArr[i19])) {
                                throw new b("Invalid escape sequence: '\\x' with no digits");
                            }
                            int iM23226a2 = m23226a(bArr[i19]);
                            i13 += 3;
                            if (i13 >= bArr.length || !m23227b(bArr[i13])) {
                                i13 = i19;
                            } else {
                                iM23226a2 = (iM23226a2 * 16) + m23226a(bArr[i13]);
                            }
                            i12 = i14 + 1;
                            bArr2[i14] = (byte) iM23226a2;
                        } else if (b13 == 97) {
                            i10 = i14 + 1;
                            bArr2[i14] = 7;
                        } else if (b13 != 98) {
                            switch (b13) {
                                case C13449BR.displayTextTitle /* 116 */:
                                    i10 = i14 + 1;
                                    bArr2[i14] = 9;
                                    break;
                                case C13449BR.downloaded /* 117 */:
                                    int i20 = i13 + 2;
                                    i11 = i13 + 5;
                                    if (i11 < bArr.length && m23227b(bArr[i20])) {
                                        int i21 = i13 + 3;
                                        if (m23227b(bArr[i21])) {
                                            int i22 = i13 + 4;
                                            if (m23227b(bArr[i22]) && m23227b(bArr[i11])) {
                                                char cM23226a = (char) ((m23226a(bArr[i22]) << 4) | (m23226a(bArr[i20]) << 12) | (m23226a(bArr[i21]) << 8) | m23226a(bArr[i11]));
                                                if (cM23226a >= 55296 && cM23226a <= 57343) {
                                                    throw new b("Invalid escape sequence: '\\u' refers to a surrogate");
                                                }
                                                byte[] bytes2 = Character.toString(cM23226a).getBytes(C17949K.f57250a);
                                                System.arraycopy(bytes2, 0, bArr2, i14, bytes2.length);
                                                length = bytes2.length;
                                                break;
                                            }
                                        }
                                    }
                                    throw new b("Invalid escape sequence: '\\u' with too few hex chars");
                                case C13449BR.drawableResId /* 118 */:
                                    i10 = i14 + 1;
                                    bArr2[i14] = 11;
                                    break;
                                default:
                                    throw new b("Invalid escape sequence: '\\" + ((char) b13) + '\'');
                            }
                        } else {
                            i10 = i14 + 1;
                            bArr2[i14] = 8;
                        }
                        i14 += length;
                        i13 = i11;
                    } else {
                        i10 = i14 + 1;
                        bArr2[i14] = 63;
                    }
                    i14 = i10;
                    i13 = i15;
                } else {
                    int iM23226a3 = m23226a(b13);
                    int i23 = i13 + 2;
                    if (i23 < bArr.length && 48 <= (b11 = bArr[i23]) && b11 <= 55) {
                        iM23226a3 = (iM23226a3 * 8) + m23226a(b11);
                        i15 = i23;
                    }
                    i13 = i15 + 1;
                    if (i13 >= bArr.length || 48 > (b10 = bArr[i13]) || b10 > 55) {
                        i13 = i15;
                    } else {
                        iM23226a3 = (iM23226a3 * 8) + m23226a(b10);
                    }
                    i12 = i14 + 1;
                    bArr2[i14] = (byte) iM23226a3;
                }
                i14 = i12;
            } else {
                bArr2[i14] = b12;
                i14++;
            }
            i13++;
        }
        return length2 == i14 ? new AbstractC17989h.h(bArr2) : AbstractC17989h.m23435f(bArr2, 0, i14);
    }
}
