package qk;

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
import p242la.C5335f0;
import wk.C;
import wk.C6716f;
import wk.C6719i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c[] f74506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<C6719i, Integer> f74507b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C f74510c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74513f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f74514g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74508a = 4096;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f74509b = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c[] f74511d = new c[8];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74512e = 7;

        public a(q.b bVar) {
            this.f74510c = wk.v.b(bVar);
        }

        public final int a(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f74511d.length;
                while (true) {
                    length--;
                    i11 = this.f74512e;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    c cVar = this.f74511d[length];
                    kotlin.jvm.internal.l.d(cVar);
                    int i13 = cVar.f74505c;
                    i10 -= i13;
                    this.f74514g -= i13;
                    this.f74513f--;
                    i12++;
                }
                c[] cVarArr = this.f74511d;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f74513f);
                this.f74512e += i12;
            }
            return i12;
        }

        public final C6719i b(int i10) throws IOException {
            if (i10 >= 0) {
                c[] cVarArr = d.f74506a;
                if (i10 <= cVarArr.length - 1) {
                    return cVarArr[i10].f74503a;
                }
            }
            int length = this.f74512e + 1 + (i10 - d.f74506a.length);
            if (length >= 0) {
                c[] cVarArr2 = this.f74511d;
                if (length < cVarArr2.length) {
                    c cVar = cVarArr2[length];
                    kotlin.jvm.internal.l.d(cVar);
                    return cVar.f74503a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        public final void c(c cVar) {
            this.f74509b.add(cVar);
            int i10 = this.f74508a;
            int i11 = cVar.f74505c;
            if (i11 > i10) {
                c[] cVarArr = this.f74511d;
                C5335f0.v(cVarArr, null, 0, cVarArr.length);
                this.f74512e = this.f74511d.length - 1;
                this.f74513f = 0;
                this.f74514g = 0;
                return;
            }
            a((this.f74514g + i11) - i10);
            int i12 = this.f74513f + 1;
            c[] cVarArr2 = this.f74511d;
            if (i12 > cVarArr2.length) {
                c[] cVarArr3 = new c[cVarArr2.length * 2];
                System.arraycopy(cVarArr2, 0, cVarArr3, cVarArr2.length, cVarArr2.length);
                this.f74512e = this.f74511d.length - 1;
                this.f74511d = cVarArr3;
            }
            int i13 = this.f74512e;
            this.f74512e = i13 - 1;
            this.f74511d[i13] = cVar;
            this.f74513f++;
            this.f74514g += i11;
        }

        public final C6719i d() throws IOException {
            int i10;
            C source = this.f74510c;
            byte bC = source.c();
            byte[] bArr = kk.b.f62957a;
            int i11 = bC & 255;
            int i12 = 0;
            boolean z10 = (bC & 128) == 128;
            long jE = e(i11, 127);
            if (!z10) {
                return source.h(jE);
            }
            C6716f c6716f = new C6716f();
            int[] iArr = t.f74639a;
            kotlin.jvm.internal.l.g(source, "source");
            t.a aVar = t.f74641c;
            t.a aVar2 = aVar;
            int i13 = 0;
            for (long j10 = 0; j10 < jE; j10++) {
                byte bC2 = source.c();
                byte[] bArr2 = kk.b.f62957a;
                i12 = (i12 << 8) | (bC2 & 255);
                i13 += 8;
                while (i13 >= 8) {
                    t.a[] aVarArr = aVar2.f74642a;
                    kotlin.jvm.internal.l.d(aVarArr);
                    aVar2 = aVarArr[(i12 >>> (i13 - 8)) & 255];
                    kotlin.jvm.internal.l.d(aVar2);
                    if (aVar2.f74642a == null) {
                        c6716f.o0(aVar2.f74643b);
                        i13 -= aVar2.f74644c;
                        aVar2 = aVar;
                    } else {
                        i13 -= 8;
                    }
                }
            }
            while (i13 > 0) {
                t.a[] aVarArr2 = aVar2.f74642a;
                kotlin.jvm.internal.l.d(aVarArr2);
                t.a aVar3 = aVarArr2[(i12 << (8 - i13)) & 255];
                kotlin.jvm.internal.l.d(aVar3);
                if (aVar3.f74642a != null || (i10 = aVar3.f74644c) > i13) {
                    break;
                }
                c6716f.o0(aVar3.f74643b);
                i13 -= i10;
                aVar2 = aVar;
            }
            return c6716f.o(c6716f.f82414b);
        }

        public final int e(int i10, int i11) throws IOException {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                byte bC = this.f74510c.c();
                byte[] bArr = kk.b.f62957a;
                int i14 = bC & 255;
                if ((bC & 128) == 0) {
                    return i11 + (i14 << i13);
                }
                i11 += (bC & 127) << i13;
                i13 += 7;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C6716f f74515a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f74517c;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f74521g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f74522h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74516b = Log.LOG_LEVEL_OFF;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74518d = 4096;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c[] f74519e = new c[8];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74520f = 7;

        public b(C6716f c6716f) {
            this.f74515a = c6716f;
        }

        public final void a(int i10) {
            int i11;
            if (i10 > 0) {
                int length = this.f74519e.length - 1;
                int i12 = 0;
                while (true) {
                    i11 = this.f74520f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    c cVar = this.f74519e[length];
                    kotlin.jvm.internal.l.d(cVar);
                    i10 -= cVar.f74505c;
                    int i13 = this.f74522h;
                    c cVar2 = this.f74519e[length];
                    kotlin.jvm.internal.l.d(cVar2);
                    this.f74522h = i13 - cVar2.f74505c;
                    this.f74521g--;
                    i12++;
                    length--;
                }
                c[] cVarArr = this.f74519e;
                int i14 = i11 + 1;
                System.arraycopy(cVarArr, i14, cVarArr, i14 + i12, this.f74521g);
                c[] cVarArr2 = this.f74519e;
                int i15 = this.f74520f + 1;
                Arrays.fill(cVarArr2, i15, i15 + i12, (Object) null);
                this.f74520f += i12;
            }
        }

        public final void b(c cVar) {
            int i10 = this.f74518d;
            int i11 = cVar.f74505c;
            if (i11 > i10) {
                c[] cVarArr = this.f74519e;
                C5335f0.v(cVarArr, null, 0, cVarArr.length);
                this.f74520f = this.f74519e.length - 1;
                this.f74521g = 0;
                this.f74522h = 0;
                return;
            }
            a((this.f74522h + i11) - i10);
            int i12 = this.f74521g + 1;
            c[] cVarArr2 = this.f74519e;
            if (i12 > cVarArr2.length) {
                c[] cVarArr3 = new c[cVarArr2.length * 2];
                System.arraycopy(cVarArr2, 0, cVarArr3, cVarArr2.length, cVarArr2.length);
                this.f74520f = this.f74519e.length - 1;
                this.f74519e = cVarArr3;
            }
            int i13 = this.f74520f;
            this.f74520f = i13 - 1;
            this.f74519e[i13] = cVar;
            this.f74521g++;
            this.f74522h += i11;
        }

        public final void c(C6719i data) throws IOException {
            kotlin.jvm.internal.l.g(data, "data");
            C6716f c6716f = this.f74515a;
            int[] iArr = t.f74639a;
            int iN = data.n();
            long j10 = 0;
            for (int i10 = 0; i10 < iN; i10++) {
                byte bS = data.s(i10);
                byte[] bArr = kk.b.f62957a;
                j10 += (long) t.f74640b[bS & 255];
            }
            if (((int) ((j10 + ((long) 7)) >> 3)) >= data.n()) {
                e(data.n(), 127, 0);
                c6716f.e0(data);
                return;
            }
            C6716f c6716f2 = new C6716f();
            int[] iArr2 = t.f74639a;
            int iN2 = data.n();
            long j11 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < iN2; i12++) {
                byte bS2 = data.s(i12);
                byte[] bArr2 = kk.b.f62957a;
                int i13 = bS2 & 255;
                int i14 = t.f74639a[i13];
                byte b10 = t.f74640b[i13];
                j11 = (j11 << b10) | ((long) i14);
                i11 += b10;
                while (i11 >= 8) {
                    i11 -= 8;
                    c6716f2.o0((int) (j11 >> i11));
                }
            }
            if (i11 > 0) {
                c6716f2.o0((int) ((255 >>> i11) | (j11 << (8 - i11))));
            }
            C6719i c6719iO = c6716f2.o(c6716f2.f82414b);
            e(c6719iO.n(), 127, 128);
            c6716f.e0(c6719iO);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        public final void d(ArrayList arrayList) throws IOException {
            int length;
            int length2;
            if (this.f74517c) {
                int i10 = this.f74516b;
                if (i10 < this.f74518d) {
                    e(i10, 31, 32);
                }
                this.f74517c = false;
                this.f74516b = Log.LOG_LEVEL_OFF;
                e(this.f74518d, 31, 32);
            }
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                c cVar = (c) arrayList.get(i11);
                C6719i c6719iZ = cVar.f74503a.z();
                Integer num = d.f74507b.get(c6719iZ);
                C6719i c6719i = cVar.f74504b;
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else {
                        c[] cVarArr = d.f74506a;
                        if (kotlin.jvm.internal.l.c(cVarArr[iIntValue].f74504b, c6719i)) {
                            length = length2;
                        } else if (kotlin.jvm.internal.l.c(cVarArr[length2].f74504b, c6719i)) {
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
                    int length3 = this.f74519e.length;
                    for (int i12 = this.f74520f + 1; i12 < length3; i12++) {
                        c cVar2 = this.f74519e[i12];
                        kotlin.jvm.internal.l.d(cVar2);
                        if (kotlin.jvm.internal.l.c(cVar2.f74503a, c6719iZ)) {
                            c cVar3 = this.f74519e[i12];
                            kotlin.jvm.internal.l.d(cVar3);
                            if (kotlin.jvm.internal.l.c(cVar3.f74504b, c6719i)) {
                                length2 = d.f74506a.length + (i12 - this.f74520f);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.f74520f) + d.f74506a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    e(length2, 127, 128);
                } else if (length == -1) {
                    this.f74515a.o0(64);
                    c(c6719iZ);
                    c(c6719i);
                    b(cVar);
                } else {
                    C6719i prefix = c.f74497d;
                    c6719iZ.getClass();
                    kotlin.jvm.internal.l.g(prefix, "prefix");
                    if (!c6719iZ.w(0, prefix, prefix.n()) || kotlin.jvm.internal.l.c(c.f74502i, c6719iZ)) {
                        e(length, 63, 64);
                        c(c6719i);
                        b(cVar);
                    } else {
                        e(length, 15, 0);
                        c(c6719i);
                    }
                }
            }
        }

        public final void e(int i10, int i11, int i12) {
            C6716f c6716f = this.f74515a;
            if (i10 < i11) {
                c6716f.o0(i10 | i12);
                return;
            }
            c6716f.o0(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                c6716f.o0(128 | (i13 & 127));
                i13 >>>= 7;
            }
            c6716f.o0(i13);
        }
    }

    static {
        c cVar = new c(c.f74502i, "");
        C6719i c6719i = c.f74499f;
        c cVar2 = new c(c6719i, "GET");
        c cVar3 = new c(c6719i, "POST");
        C6719i c6719i2 = c.f74500g;
        c cVar4 = new c(c6719i2, "/");
        c cVar5 = new c(c6719i2, "/index.html");
        C6719i c6719i3 = c.f74501h;
        c cVar6 = new c(c6719i3, "http");
        c cVar7 = new c(c6719i3, "https");
        C6719i c6719i4 = c.f74498e;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, new c(c6719i4, "200"), new c(c6719i4, "204"), new c(c6719i4, "206"), new c(c6719i4, "304"), new c(c6719i4, "400"), new c(c6719i4, "404"), new c(c6719i4, "500"), new c("accept-charset", ""), new c(AppleHeaderName.AcceptEncoding, "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c(AppleHeaderName.ContentEncoding, ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c(AppleHeaderName.ContentType, ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c(Constants.MessagePayloadKeys.FROM, ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c(OfferKt.LINK_OFFER, ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c(AppleHeaderName.Vary, ""), new c("via", ""), new c("www-authenticate", "")};
        f74506a = cVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i10 = 0; i10 < 61; i10++) {
            if (!linkedHashMap.containsKey(cVarArr[i10].f74503a)) {
                linkedHashMap.put(cVarArr[i10].f74503a, Integer.valueOf(i10));
            }
        }
        Map<C6719i, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.l.f(mapUnmodifiableMap, "unmodifiableMap(result)");
        f74507b = mapUnmodifiableMap;
    }

    public static void a(C6719i name) throws IOException {
        kotlin.jvm.internal.l.g(name, "name");
        int iN = name.n();
        for (int i10 = 0; i10 < iN; i10++) {
            byte bS = name.s(i10);
            if (65 <= bS && bS < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(name.A()));
            }
        }
    }
}
