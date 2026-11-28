package p839qk;

import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.exoplayer2.util.Log;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p739kk.C19958b;
import p939wk.C24728C;
import p939wk.C24742f;
import p939wk.C24745i;
import p939wk.C24758v;

/* JADX INFO: renamed from: qk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22874d {

    /* JADX INFO: renamed from: a */
    public static final C22873c[] f76222a;

    /* JADX INFO: renamed from: b */
    public static final Map<C24745i, Integer> f76223b;

    /* JADX INFO: renamed from: qk.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public final C24728C f76226c;

        /* JADX INFO: renamed from: f */
        public int f76229f;

        /* JADX INFO: renamed from: g */
        public int f76230g;

        /* JADX INFO: renamed from: a */
        public int f76224a = 4096;

        /* JADX INFO: renamed from: b */
        public final ArrayList f76225b = new ArrayList();

        /* JADX INFO: renamed from: d */
        public C22873c[] f76227d = new C22873c[8];

        /* JADX INFO: renamed from: e */
        public int f76228e = 7;

        public a(C22887q.b bVar) {
            this.f76226c = C24758v.m30835b(bVar);
        }

        /* JADX INFO: renamed from: a */
        public final int m29172a(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f76227d.length;
                while (true) {
                    length--;
                    i11 = this.f76228e;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    C22873c c22873c = this.f76227d[length];
                    C19981l.m26522d(c22873c);
                    int i13 = c22873c.f76221c;
                    i10 -= i13;
                    this.f76230g -= i13;
                    this.f76229f--;
                    i12++;
                }
                C22873c[] c22873cArr = this.f76227d;
                System.arraycopy(c22873cArr, i11 + 1, c22873cArr, i11 + 1 + i12, this.f76229f);
                this.f76228e += i12;
            }
            return i12;
        }

        /* JADX INFO: renamed from: b */
        public final C24745i m29173b(int i10) throws IOException {
            if (i10 >= 0) {
                C22873c[] c22873cArr = C22874d.f76222a;
                if (i10 <= c22873cArr.length - 1) {
                    return c22873cArr[i10].f76219a;
                }
            }
            int length = this.f76228e + 1 + (i10 - C22874d.f76222a.length);
            if (length >= 0) {
                C22873c[] c22873cArr2 = this.f76227d;
                if (length < c22873cArr2.length) {
                    C22873c c22873c = c22873cArr2[length];
                    C19981l.m26522d(c22873c);
                    return c22873c.f76219a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        /* JADX INFO: renamed from: c */
        public final void m29174c(C22873c c22873c) {
            this.f76225b.add(c22873c);
            int i10 = this.f76224a;
            int i11 = c22873c.f76221c;
            if (i11 > i10) {
                C22873c[] c22873cArr = this.f76227d;
                C20236f0.m26740v(c22873cArr, null, 0, c22873cArr.length);
                this.f76228e = this.f76227d.length - 1;
                this.f76229f = 0;
                this.f76230g = 0;
                return;
            }
            m29172a((this.f76230g + i11) - i10);
            int i12 = this.f76229f + 1;
            C22873c[] c22873cArr2 = this.f76227d;
            if (i12 > c22873cArr2.length) {
                C22873c[] c22873cArr3 = new C22873c[c22873cArr2.length * 2];
                System.arraycopy(c22873cArr2, 0, c22873cArr3, c22873cArr2.length, c22873cArr2.length);
                this.f76228e = this.f76227d.length - 1;
                this.f76227d = c22873cArr3;
            }
            int i13 = this.f76228e;
            this.f76228e = i13 - 1;
            this.f76227d[i13] = c22873c;
            this.f76229f++;
            this.f76230g += i11;
        }

        /* JADX INFO: renamed from: d */
        public final C24745i m29175d() throws IOException {
            int i10;
            C24728C source = this.f76226c;
            byte bM30733c = source.m30733c();
            byte[] bArr = C19958b.f64575a;
            int i11 = bM30733c & 255;
            int i12 = 0;
            boolean z10 = (bM30733c & 128) == 128;
            long jM29176e = m29176e(i11, 127);
            if (!z10) {
                return source.m30735h(jM29176e);
            }
            C24742f c24742f = new C24742f();
            int[] iArr = C22890t.f76357a;
            C19981l.m26525g(source, "source");
            C22890t.a aVar = C22890t.f76359c;
            C22890t.a aVar2 = aVar;
            int i13 = 0;
            for (long j10 = 0; j10 < jM29176e; j10++) {
                byte bM30733c2 = source.m30733c();
                byte[] bArr2 = C19958b.f64575a;
                i12 = (i12 << 8) | (bM30733c2 & 255);
                i13 += 8;
                while (i13 >= 8) {
                    C22890t.a[] aVarArr = aVar2.f76360a;
                    C19981l.m26522d(aVarArr);
                    aVar2 = aVarArr[(i12 >>> (i13 - 8)) & 255];
                    C19981l.m26522d(aVar2);
                    if (aVar2.f76360a == null) {
                        c24742f.m30804o0(aVar2.f76361b);
                        i13 -= aVar2.f76362c;
                        aVar2 = aVar;
                    } else {
                        i13 -= 8;
                    }
                }
            }
            while (i13 > 0) {
                C22890t.a[] aVarArr2 = aVar2.f76360a;
                C19981l.m26522d(aVarArr2);
                C22890t.a aVar3 = aVarArr2[(i12 << (8 - i13)) & 255];
                C19981l.m26522d(aVar3);
                if (aVar3.f76360a != null || (i10 = aVar3.f76362c) > i13) {
                    break;
                }
                c24742f.m30804o0(aVar3.f76361b);
                i13 -= i10;
                aVar2 = aVar;
            }
            return c24742f.m30803o(c24742f.f84259b);
        }

        /* JADX INFO: renamed from: e */
        public final int m29176e(int i10, int i11) throws IOException {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                byte bM30733c = this.f76226c.m30733c();
                byte[] bArr = C19958b.f64575a;
                int i14 = bM30733c & 255;
                if ((bM30733c & 128) == 0) {
                    return i11 + (i14 << i13);
                }
                i11 += (bM30733c & 127) << i13;
                i13 += 7;
            }
        }
    }

    /* JADX INFO: renamed from: qk.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C24742f f76231a;

        /* JADX INFO: renamed from: c */
        public boolean f76233c;

        /* JADX INFO: renamed from: g */
        public int f76237g;

        /* JADX INFO: renamed from: h */
        public int f76238h;

        /* JADX INFO: renamed from: b */
        public int f76232b = Log.LOG_LEVEL_OFF;

        /* JADX INFO: renamed from: d */
        public int f76234d = 4096;

        /* JADX INFO: renamed from: e */
        public C22873c[] f76235e = new C22873c[8];

        /* JADX INFO: renamed from: f */
        public int f76236f = 7;

        public b(C24742f c24742f) {
            this.f76231a = c24742f;
        }

        /* JADX INFO: renamed from: a */
        public final void m29177a(int i10) {
            int i11;
            if (i10 > 0) {
                int length = this.f76235e.length - 1;
                int i12 = 0;
                while (true) {
                    i11 = this.f76236f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    C22873c c22873c = this.f76235e[length];
                    C19981l.m26522d(c22873c);
                    i10 -= c22873c.f76221c;
                    int i13 = this.f76238h;
                    C22873c c22873c2 = this.f76235e[length];
                    C19981l.m26522d(c22873c2);
                    this.f76238h = i13 - c22873c2.f76221c;
                    this.f76237g--;
                    i12++;
                    length--;
                }
                C22873c[] c22873cArr = this.f76235e;
                int i14 = i11 + 1;
                System.arraycopy(c22873cArr, i14, c22873cArr, i14 + i12, this.f76237g);
                C22873c[] c22873cArr2 = this.f76235e;
                int i15 = this.f76236f + 1;
                Arrays.fill(c22873cArr2, i15, i15 + i12, (Object) null);
                this.f76236f += i12;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m29178b(C22873c c22873c) {
            int i10 = this.f76234d;
            int i11 = c22873c.f76221c;
            if (i11 > i10) {
                C22873c[] c22873cArr = this.f76235e;
                C20236f0.m26740v(c22873cArr, null, 0, c22873cArr.length);
                this.f76236f = this.f76235e.length - 1;
                this.f76237g = 0;
                this.f76238h = 0;
                return;
            }
            m29177a((this.f76238h + i11) - i10);
            int i12 = this.f76237g + 1;
            C22873c[] c22873cArr2 = this.f76235e;
            if (i12 > c22873cArr2.length) {
                C22873c[] c22873cArr3 = new C22873c[c22873cArr2.length * 2];
                System.arraycopy(c22873cArr2, 0, c22873cArr3, c22873cArr2.length, c22873cArr2.length);
                this.f76236f = this.f76235e.length - 1;
                this.f76235e = c22873cArr3;
            }
            int i13 = this.f76236f;
            this.f76236f = i13 - 1;
            this.f76235e[i13] = c22873c;
            this.f76237g++;
            this.f76238h += i11;
        }

        /* JADX INFO: renamed from: c */
        public final void m29179c(C24745i data) throws IOException {
            C19981l.m26525g(data, "data");
            C24742f c24742f = this.f76231a;
            int[] iArr = C22890t.f76357a;
            int iMo30760n = data.mo30760n();
            long j10 = 0;
            for (int i10 = 0; i10 < iMo30760n; i10++) {
                byte bMo30764s = data.mo30764s(i10);
                byte[] bArr = C19958b.f64575a;
                j10 += (long) C22890t.f76358b[bMo30764s & 255];
            }
            if (((int) ((j10 + ((long) 7)) >> 3)) >= data.mo30760n()) {
                m29181e(data.mo30760n(), 127, 0);
                c24742f.m30794e0(data);
                return;
            }
            C24742f c24742f2 = new C24742f();
            int[] iArr2 = C22890t.f76357a;
            int iMo30760n2 = data.mo30760n();
            long j11 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < iMo30760n2; i12++) {
                byte bMo30764s2 = data.mo30764s(i12);
                byte[] bArr2 = C19958b.f64575a;
                int i13 = bMo30764s2 & 255;
                int i14 = C22890t.f76357a[i13];
                byte b10 = C22890t.f76358b[i13];
                j11 = (j11 << b10) | ((long) i14);
                i11 += b10;
                while (i11 >= 8) {
                    i11 -= 8;
                    c24742f2.m30804o0((int) (j11 >> i11));
                }
            }
            if (i11 > 0) {
                c24742f2.m30804o0((int) ((255 >>> i11) | (j11 << (8 - i11))));
            }
            C24745i c24745iM30803o = c24742f2.m30803o(c24742f2.f84259b);
            m29181e(c24745iM30803o.mo30760n(), 127, 128);
            c24742f.m30794e0(c24745iM30803o);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX INFO: renamed from: d */
        public final void m29180d(ArrayList arrayList) throws IOException {
            int length;
            int length2;
            if (this.f76233c) {
                int i10 = this.f76232b;
                if (i10 < this.f76234d) {
                    m29181e(i10, 31, 32);
                }
                this.f76233c = false;
                this.f76232b = Log.LOG_LEVEL_OFF;
                m29181e(this.f76234d, 31, 32);
            }
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                C22873c c22873c = (C22873c) arrayList.get(i11);
                C24745i c24745iMo30769z = c22873c.f76219a.mo30769z();
                Integer num = C22874d.f76223b.get(c24745iMo30769z);
                C24745i c24745i = c22873c.f76220b;
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else {
                        C22873c[] c22873cArr = C22874d.f76222a;
                        if (C19981l.m26521c(c22873cArr[iIntValue].f76220b, c24745i)) {
                            length = length2;
                        } else if (C19981l.m26521c(c22873cArr[length2].f76220b, c24745i)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        } else {
                            length = length2;
                            length2 = -1;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.f76235e.length;
                    for (int i12 = this.f76236f + 1; i12 < length3; i12++) {
                        C22873c c22873c2 = this.f76235e[i12];
                        C19981l.m26522d(c22873c2);
                        if (C19981l.m26521c(c22873c2.f76219a, c24745iMo30769z)) {
                            C22873c c22873c3 = this.f76235e[i12];
                            C19981l.m26522d(c22873c3);
                            if (C19981l.m26521c(c22873c3.f76220b, c24745i)) {
                                length2 = C22874d.f76222a.length + (i12 - this.f76236f);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.f76236f) + C22874d.f76222a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    m29181e(length2, 127, 128);
                } else if (length == -1) {
                    this.f76231a.m30804o0(64);
                    m29179c(c24745iMo30769z);
                    m29179c(c24745i);
                    m29178b(c22873c);
                } else {
                    C24745i prefix = C22873c.f76213d;
                    c24745iMo30769z.getClass();
                    C19981l.m26525g(prefix, "prefix");
                    if (!c24745iMo30769z.mo30767w(0, prefix, prefix.mo30760n()) || C19981l.m26521c(C22873c.f76218i, c24745iMo30769z)) {
                        m29181e(length, 63, 64);
                        m29179c(c24745i);
                        m29178b(c22873c);
                    } else {
                        m29181e(length, 15, 0);
                        m29179c(c24745i);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m29181e(int i10, int i11, int i12) {
            C24742f c24742f = this.f76231a;
            if (i10 < i11) {
                c24742f.m30804o0(i10 | i12);
                return;
            }
            c24742f.m30804o0(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                c24742f.m30804o0(128 | (i13 & 127));
                i13 >>>= 7;
            }
            c24742f.m30804o0(i13);
        }
    }

    static {
        C22873c c22873c = new C22873c(C22873c.f76218i, "");
        C24745i c24745i = C22873c.f76215f;
        C22873c c22873c2 = new C22873c(c24745i, "GET");
        C22873c c22873c3 = new C22873c(c24745i, "POST");
        C24745i c24745i2 = C22873c.f76216g;
        C22873c c22873c4 = new C22873c(c24745i2, "/");
        C22873c c22873c5 = new C22873c(c24745i2, "/index.html");
        C24745i c24745i3 = C22873c.f76217h;
        C22873c c22873c6 = new C22873c(c24745i3, "http");
        C22873c c22873c7 = new C22873c(c24745i3, "https");
        C24745i c24745i4 = C22873c.f76214e;
        C22873c[] c22873cArr = {c22873c, c22873c2, c22873c3, c22873c4, c22873c5, c22873c6, c22873c7, new C22873c(c24745i4, "200"), new C22873c(c24745i4, "204"), new C22873c(c24745i4, "206"), new C22873c(c24745i4, "304"), new C22873c(c24745i4, "400"), new C22873c(c24745i4, "404"), new C22873c(c24745i4, "500"), new C22873c("accept-charset", ""), new C22873c(AppleHeaderName.AcceptEncoding, "gzip, deflate"), new C22873c("accept-language", ""), new C22873c("accept-ranges", ""), new C22873c("accept", ""), new C22873c("access-control-allow-origin", ""), new C22873c("age", ""), new C22873c("allow", ""), new C22873c("authorization", ""), new C22873c("cache-control", ""), new C22873c("content-disposition", ""), new C22873c(AppleHeaderName.ContentEncoding, ""), new C22873c("content-language", ""), new C22873c("content-length", ""), new C22873c("content-location", ""), new C22873c("content-range", ""), new C22873c(AppleHeaderName.ContentType, ""), new C22873c("cookie", ""), new C22873c("date", ""), new C22873c("etag", ""), new C22873c("expect", ""), new C22873c("expires", ""), new C22873c(Constants.MessagePayloadKeys.FROM, ""), new C22873c("host", ""), new C22873c("if-match", ""), new C22873c("if-modified-since", ""), new C22873c("if-none-match", ""), new C22873c("if-range", ""), new C22873c("if-unmodified-since", ""), new C22873c("last-modified", ""), new C22873c(OfferKt.LINK_OFFER, ""), new C22873c("location", ""), new C22873c("max-forwards", ""), new C22873c("proxy-authenticate", ""), new C22873c("proxy-authorization", ""), new C22873c("range", ""), new C22873c("referer", ""), new C22873c("refresh", ""), new C22873c("retry-after", ""), new C22873c("server", ""), new C22873c("set-cookie", ""), new C22873c("strict-transport-security", ""), new C22873c("transfer-encoding", ""), new C22873c("user-agent", ""), new C22873c(AppleHeaderName.Vary, ""), new C22873c("via", ""), new C22873c("www-authenticate", "")};
        f76222a = c22873cArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i10 = 0; i10 < 61; i10++) {
            if (!linkedHashMap.containsKey(c22873cArr[i10].f76219a)) {
                linkedHashMap.put(c22873cArr[i10].f76219a, Integer.valueOf(i10));
            }
        }
        Map<C24745i, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C19981l.m26524f(mapUnmodifiableMap, "unmodifiableMap(result)");
        f76223b = mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: a */
    public static void m29171a(C24745i name) throws IOException {
        C19981l.m26525g(name, "name");
        int iMo30760n = name.mo30760n();
        for (int i10 = 0; i10 < iMo30760n; i10++) {
            byte bMo30764s = name.mo30764s(i10);
            if (65 <= bMo30764s && bMo30764s < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(name.m30816A()));
            }
        }
    }
}
