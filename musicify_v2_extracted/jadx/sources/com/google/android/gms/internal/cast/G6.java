package com.google.android.gms.internal.cast;

import android.text.TextUtils;
import com.apple.android.music.playback.BR;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p060ce.C3205e;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4521v1 f52914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f52915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4360b f52917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4462n5 f52918e = new C4462n5(this);

    public G6(C4521v1 c4521v1, F f10, String str) {
        this.f52914a = c4521v1;
        this.f52915b = f10;
        this.f52916c = str;
    }

    public final void a(C4449m0 c4449m0) {
        int i10 = c4449m0.f53204e;
        if (i10 == 2 && this.f52917d != null) {
            c();
        }
        if (i10 == 2) {
            this.f52917d = new C4360b(this.f52914a, this.f52916c);
        } else {
            this.f52917d = b();
        }
        C4360b c4360b = this.f52917d;
        C5538m.h(c4360b);
        c4449m0.f53203d = c4360b.f53072h;
        c4360b.f53066b.add(c4449m0);
    }

    public final C4360b b() {
        if (this.f52917d == null) {
            C4360b c4360b = new C4360b(this.f52914a, this.f52916c);
            this.f52917d = c4360b;
            c4360b.b(1);
        }
        return this.f52917d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:154:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:155:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:157:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:158:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:159:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:160:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:162:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:163:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:165:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:166:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:167:0x03db  */
    /* JADX WARN: Code duplicated, block: B:168:0x03de  */
    /* JADX WARN: Code duplicated, block: B:169:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:170:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:171:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:173:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:214:0x03f0 A[SYNTHETIC] */
    public final void c() {
        int i10;
        long jLongValue;
        int i11;
        byte b10;
        int i12;
        C4360b c4360b = this.f52917d;
        if (c4360b != null) {
            C3205e c3205e = c4360b.f53074j;
            if (c3205e != null) {
                c3205e.f37267m = null;
                c4360b.f53074j = null;
            }
            C4428j3 c4428j3Q = C4436k3.q();
            c4428j3Q.e();
            ((C4436k3) c4428j3Q.f52922b).s(c4360b.f53073i);
            String str = c4360b.l;
            if (str != null) {
                c4428j3Q.e();
                ((C4436k3) c4428j3Q.f52922b).x(str);
            }
            C4390e5 c4390e5P = C4398f5.p();
            if (!TextUtils.isEmpty(c4360b.f53077n)) {
                String str2 = c4360b.f53077n;
                c4428j3Q.e();
                ((C4436k3) c4428j3Q.f52922b).t(str2);
                String str3 = c4360b.f53077n;
                c4390e5P.e();
                ((C4398f5) c4390e5P.f52922b).q(str3);
            }
            if (!TextUtils.isEmpty(c4360b.f53078o)) {
                String str4 = c4360b.f53078o;
                c4390e5P.e();
                ((C4398f5) c4390e5P.f52922b).r(str4);
            }
            if (!TextUtils.isEmpty(c4360b.f53079p)) {
                String str5 = c4360b.f53079p;
                c4390e5P.e();
                ((C4398f5) c4390e5P.f52922b).s(str5);
            }
            if (!TextUtils.isEmpty(c4360b.f53080q)) {
                String str6 = c4360b.f53080q;
                c4390e5P.e();
                ((C4398f5) c4390e5P.f52922b).t(str6);
            }
            if (!TextUtils.isEmpty(c4360b.f53081r)) {
                String str7 = c4360b.f53081r;
                c4390e5P.e();
                ((C4398f5) c4390e5P.f52922b).u(str7);
            }
            if (!TextUtils.isEmpty(c4360b.f53082s)) {
                String str8 = c4360b.f53082s;
                c4390e5P.e();
                ((C4398f5) c4390e5P.f52922b).v(str8);
            }
            int i13 = c4360b.f53083t;
            if (i13 == 1) {
                i10 = 2;
            } else if (i13 == 2) {
                i10 = 3;
            } else if (i13 == 3) {
                i10 = 4;
            } else if (i13 != 4) {
                i10 = i13 != 5 ? 1 : 6;
            } else {
                i10 = 5;
            }
            c4390e5P.e();
            ((C4398f5) c4390e5P.f52922b).w(i10);
            C4398f5 c4398f5 = (C4398f5) c4390e5P.g();
            c4428j3Q.e();
            ((C4436k3) c4428j3Q.f52922b).D(c4398f5);
            Y2 y2P = Z2.p();
            String str9 = C4360b.w;
            y2P.e();
            ((Z2) y2P.f52922b).r(str9);
            y2P.e();
            ((Z2) y2P.f52922b).q(c4360b.f53071g);
            Z2 z10 = (Z2) y2P.g();
            c4428j3Q.e();
            ((C4436k3) c4428j3Q.f52922b).B(z10);
            C4491r3 c4491r3P = C4499s3.p();
            String str10 = (String) c4360b.f53065a.a();
            if (str10 != null) {
                G3 g3P = H3.p();
                g3P.e();
                ((H3) g3P.f52922b).q(str10);
                H3 h3 = (H3) g3P.g();
                c4491r3P.e();
                ((C4499s3) c4491r3P.f52922b).q(h3);
            }
            String str11 = c4360b.f53075k;
            if (str11 != null) {
                try {
                    String strReplace = str11.replace("-", "");
                    jLongValue = new BigInteger(strReplace.substring(0, Math.min(16, strReplace.length())), 16).longValue();
                } catch (NumberFormatException unused) {
                    C4360b.f53063v.c("receiverSessionId %s is not valid for hash", str11);
                    jLongValue = 0;
                }
                c4491r3P.e();
                ((C4499s3) c4491r3P.f52922b).r(jLongValue);
            }
            List<C4449m0> list = c4360b.f53066b;
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (C4449m0 c4449m0 : list) {
                    c4449m0.getClass();
                    C4476p3 c4476p3P = C4484q3.p();
                    c4476p3P.e();
                    ((C4484q3) c4476p3P.f52922b).u(c4449m0.f53204e);
                    int i14 = (int) (c4449m0.f53201b - c4449m0.f53203d);
                    c4476p3P.e();
                    ((C4484q3) c4476p3P.f52922b).t(i14);
                    c4476p3P.e();
                    ((C4484q3) c4476p3P.f52922b).q(i14);
                    Integer num = c4449m0.f53200a;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        c4476p3P.e();
                        ((C4484q3) c4476p3P.f52922b).r(iIntValue);
                    }
                    Boolean bool = c4449m0.f53202c;
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        c4476p3P.e();
                        ((C4484q3) c4476p3P.f52922b).s(zBooleanValue);
                    }
                    arrayList.add((C4484q3) c4476p3P.g());
                }
                c4491r3P.e();
                ((C4499s3) c4491r3P.f52922b).s(arrayList);
            }
            List<C> list2 = c4360b.f53067c;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (C c10 : list2) {
                    c10.getClass();
                    C4531w3 c4531w3P = C4539x3.p();
                    int i15 = (int) (c10.f52873b - c10.f52874c);
                    c4531w3P.e();
                    ((C4539x3) c4531w3P.f52922b).q(i15);
                    int i16 = c10.f52872a;
                    if (i16 == 1) {
                        i12 = 2;
                    } else if (i16 != 2) {
                        i12 = i16 != 3 ? 1 : 4;
                    } else {
                        i12 = 3;
                    }
                    c4531w3P.e();
                    ((C4539x3) c4531w3P.f52922b).r(i12);
                    arrayList2.add((C4539x3) c4531w3P.g());
                }
                c4491r3P.e();
                ((C4499s3) c4491r3P.f52922b).u(arrayList2);
            }
            List<C4433k0> list3 = c4360b.f53068d;
            if (!list3.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (C4433k0 c4433k0 : list3) {
                    c4433k0.getClass();
                    C4452m3.p();
                    int i17 = 11;
                    int i18 = 20;
                    switch (c4433k0.f53174a) {
                        case "queueInsert":
                            b10 = 11;
                        case "launch":
                            b10 = 20;
                        case "queueRemove":
                            b10 = 13;
                        case "queueFetchItems":
                            b10 = 17;
                        case "setPlaybackDevices":
                            b10 = 21;
                        case "volume-mute":
                            b10 = 7;
                        case "skipAd":
                            b10 = 19;
                        case "status":
                            b10 = 8;
                        case "queueUpdate":
                            b10 = 12;
                        case "volume":
                            b10 = 5;
                        case "setPlaybackRate":
                            b10 = 18;
                        case "load":
                            b10 = 0;
                        case "mute":
                            b10 = 6;
                        case "play":
                            b10 = 1;
                        case "seek":
                            b10 = 4;
                        case "stop":
                            b10 = 3;
                        case "pause":
                            b10 = 2;
                        case "queueFetchItemRange":
                            b10 = 16;
                        case "queueReorder":
                            b10 = 14;
                        case "trackStyle":
                            b10 = 10;
                        case "activeTracks":
                            b10 = 9;
                        case "queueFetchItemIds":
                            b10 = 15;
                        default:
                            b10 = -1;
                    }
                }
                c4491r3P.e();
                ((C4499s3) c4491r3P.f52922b).t(arrayList3);
            }
            if (c4360b.f53076m != null) {
                ArrayList arrayList4 = new ArrayList();
                C4469o4 c4469o4 = c4360b.f53076m;
                c4469o4.getClass();
                C4460n3 c4460n3P = C4468o3.p();
                int i19 = c4469o4.f53228a;
                if (i19 == 1) {
                    i11 = 2;
                } else if (i19 == 2) {
                    i11 = 3;
                } else if (i19 != 3) {
                    i11 = i19 != 4 ? 1 : 5;
                } else {
                    i11 = 4;
                }
                c4460n3P.e();
                ((C4468o3) c4460n3P.f52922b).r(i11);
                int i20 = (int) (c4469o4.f53229b - c4469o4.f53230c);
                c4460n3P.e();
                ((C4468o3) c4460n3P.f52922b).q(i20);
                arrayList4.add((C4468o3) c4460n3P.g());
                c4491r3P.e();
                ((C4499s3) c4491r3P.f52922b).w(arrayList4);
            }
            Map map = c4360b.f53069e;
            if (!map.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                for (D d10 : map.values()) {
                    d10.getClass();
                    C4515u3 c4515u3P = C4523v3.p();
                    c4515u3P.e();
                    ((C4523v3) c4515u3P.f52922b).t(d10.f52885e);
                    int i21 = d10.f52884d.get();
                    c4515u3P.e();
                    ((C4523v3) c4515u3P.f52922b).q(i21);
                    int i22 = (int) (d10.f52881a - d10.f52883c);
                    c4515u3P.e();
                    ((C4523v3) c4515u3P.f52922b).r(i22);
                    int i23 = (int) (d10.f52882b - d10.f52883c);
                    c4515u3P.e();
                    ((C4523v3) c4515u3P.f52922b).s(i23);
                    arrayList5.add((C4523v3) c4515u3P.g());
                }
                c4491r3P.e();
                ((C4499s3) c4491r3P.f52922b).v(arrayList5);
            }
            int i24 = c4360b.f53084u;
            c4491r3P.e();
            ((C4499s3) c4491r3P.f52922b).x(i24);
            C4499s3 c4499s3 = (C4499s3) c4491r3P.g();
            c4428j3Q.e();
            ((C4436k3) c4428j3Q.f52922b).A(c4499s3);
            c4360b.f53070f.a((C4436k3) c4428j3Q.g(), BR.isItemSelected);
            this.f52917d = null;
        }
    }
}
