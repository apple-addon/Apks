package com.google.android.gms.internal.cast;

import android.text.TextUtils;
import com.apple.android.music.playback.C13449BR;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ne.C20856m;
import p582ce.C10312e;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.G6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16546G6 {

    /* JADX INFO: renamed from: a */
    public final C16889v1 f54350a;

    /* JADX INFO: renamed from: b */
    public final BinderC16531F f54351b;

    /* JADX INFO: renamed from: c */
    public final String f54352c;

    /* JADX INFO: renamed from: d */
    public C16707b f54353d;

    /* JADX INFO: renamed from: e */
    public final C16821n5 f54354e = new C16821n5(this);

    public C16546G6(C16889v1 c16889v1, BinderC16531F binderC16531F, String str) {
        this.f54350a = c16889v1;
        this.f54351b = binderC16531F;
        this.f54352c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m20390a(C16807m0 c16807m0) {
        int i10 = c16807m0.f54643e;
        if (i10 == 2 && this.f54353d != null) {
            m20392c();
        }
        if (i10 == 2) {
            this.f54353d = new C16707b(this.f54350a, this.f54352c);
        } else {
            this.f54353d = m20391b();
        }
        C16707b c16707b = this.f54353d;
        C20856m.m27427h(c16707b);
        c16807m0.f54642d = c16707b.f54510h;
        c16707b.f54504b.add(c16807m0);
    }

    /* JADX INFO: renamed from: b */
    public final C16707b m20391b() {
        if (this.f54353d == null) {
            C16707b c16707b = new C16707b(this.f54350a, this.f54352c);
            this.f54353d = c16707b;
            c16707b.m20490b(1);
        }
        return this.f54353d;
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
    /* JADX INFO: renamed from: c */
    public final void m20392c() {
        int i10;
        long jLongValue;
        int i11;
        byte b10;
        int i12;
        C16707b c16707b = this.f54353d;
        if (c16707b != null) {
            C10312e c10312e = c16707b.f54512j;
            if (c10312e != null) {
                c10312e.f37849m = null;
                c16707b.f54512j = null;
            }
            C16783j3 c16783j3M20577q = C16792k3.m20577q();
            c16783j3M20577q.m20396e();
            ((C16792k3) c16783j3M20577q.f54358b).m20584s(c16707b.f54511i);
            String str = c16707b.f54514l;
            if (str != null) {
                c16783j3M20577q.m20396e();
                ((C16792k3) c16783j3M20577q.f54358b).m20589x(str);
            }
            C16740e5 c16740e5M20543p = C16749f5.m20543p();
            if (!TextUtils.isEmpty(c16707b.f54516n)) {
                String str2 = c16707b.f54516n;
                c16783j3M20577q.m20396e();
                ((C16792k3) c16783j3M20577q.f54358b).m20585t(str2);
                String str3 = c16707b.f54516n;
                c16740e5M20543p.m20396e();
                ((C16749f5) c16740e5M20543p.f54358b).m20544q(str3);
            }
            if (!TextUtils.isEmpty(c16707b.f54517o)) {
                String str4 = c16707b.f54517o;
                c16740e5M20543p.m20396e();
                ((C16749f5) c16740e5M20543p.f54358b).m20545r(str4);
            }
            if (!TextUtils.isEmpty(c16707b.f54518p)) {
                String str5 = c16707b.f54518p;
                c16740e5M20543p.m20396e();
                ((C16749f5) c16740e5M20543p.f54358b).m20546s(str5);
            }
            if (!TextUtils.isEmpty(c16707b.f54519q)) {
                String str6 = c16707b.f54519q;
                c16740e5M20543p.m20396e();
                ((C16749f5) c16740e5M20543p.f54358b).m20547t(str6);
            }
            if (!TextUtils.isEmpty(c16707b.f54520r)) {
                String str7 = c16707b.f54520r;
                c16740e5M20543p.m20396e();
                ((C16749f5) c16740e5M20543p.f54358b).m20548u(str7);
            }
            if (!TextUtils.isEmpty(c16707b.f54521s)) {
                String str8 = c16707b.f54521s;
                c16740e5M20543p.m20396e();
                ((C16749f5) c16740e5M20543p.f54358b).m20549v(str8);
            }
            int i13 = c16707b.f54522t;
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
            c16740e5M20543p.m20396e();
            ((C16749f5) c16740e5M20543p.f54358b).m20550w(i10);
            C16749f5 c16749f5 = (C16749f5) c16740e5M20543p.m20398g();
            c16783j3M20577q.m20396e();
            ((C16792k3) c16783j3M20577q.f54358b).m20582D(c16749f5);
            C16685Y2 c16685y2M20478p = C16693Z2.m20478p();
            String str9 = C16707b.f54501w;
            c16685y2M20478p.m20396e();
            ((C16693Z2) c16685y2M20478p.f54358b).m20480r(str9);
            c16685y2M20478p.m20396e();
            ((C16693Z2) c16685y2M20478p.f54358b).m20479q(c16707b.f54509g);
            C16693Z2 c16693z2 = (C16693Z2) c16685y2M20478p.m20398g();
            c16783j3M20577q.m20396e();
            ((C16792k3) c16783j3M20577q.f54358b).m20580B(c16693z2);
            C16855r3 c16855r3M20650p = C16864s3.m20650p();
            String str10 = (String) c16707b.f54503a.mo20369a();
            if (str10 != null) {
                C16543G3 c16543g3M20394p = C16551H3.m20394p();
                c16543g3M20394p.m20396e();
                ((C16551H3) c16543g3M20394p.f54358b).m20395q(str10);
                C16551H3 c16551h3 = (C16551H3) c16543g3M20394p.m20398g();
                c16855r3M20650p.m20396e();
                ((C16864s3) c16855r3M20650p.f54358b).m20651q(c16551h3);
            }
            String str11 = c16707b.f54513k;
            if (str11 != null) {
                try {
                    String strReplace = str11.replace("-", "");
                    jLongValue = new BigInteger(strReplace.substring(0, Math.min(16, strReplace.length())), 16).longValue();
                } catch (NumberFormatException unused) {
                    C16707b.f54500v.m24858c("receiverSessionId %s is not valid for hash", str11);
                    jLongValue = 0;
                }
                c16855r3M20650p.m20396e();
                ((C16864s3) c16855r3M20650p.f54358b).m20652r(jLongValue);
            }
            List<C16807m0> list = c16707b.f54504b;
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (C16807m0 c16807m0 : list) {
                    c16807m0.getClass();
                    C16837p3 c16837p3M20637p = C16846q3.m20637p();
                    c16837p3M20637p.m20396e();
                    ((C16846q3) c16837p3M20637p.f54358b).m20642u(c16807m0.f54643e);
                    int i14 = (int) (c16807m0.f54640b - c16807m0.f54642d);
                    c16837p3M20637p.m20396e();
                    ((C16846q3) c16837p3M20637p.f54358b).m20641t(i14);
                    c16837p3M20637p.m20396e();
                    ((C16846q3) c16837p3M20637p.f54358b).m20638q(i14);
                    Integer num = c16807m0.f54639a;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        c16837p3M20637p.m20396e();
                        ((C16846q3) c16837p3M20637p.f54358b).m20639r(iIntValue);
                    }
                    Boolean bool = c16807m0.f54641c;
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        c16837p3M20637p.m20396e();
                        ((C16846q3) c16837p3M20637p.f54358b).m20640s(zBooleanValue);
                    }
                    arrayList.add((C16846q3) c16837p3M20637p.m20398g());
                }
                c16855r3M20650p.m20396e();
                ((C16864s3) c16855r3M20650p.f54358b).m20653s(arrayList);
            }
            List<C16507C> list2 = c16707b.f54505c;
            if (!list2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (C16507C c16507c : list2) {
                    c16507c.getClass();
                    C16900w3 c16900w3M20717p = C16909x3.m20717p();
                    int i15 = (int) (c16507c.f54309b - c16507c.f54310c);
                    c16900w3M20717p.m20396e();
                    ((C16909x3) c16900w3M20717p.f54358b).m20718q(i15);
                    int i16 = c16507c.f54308a;
                    if (i16 == 1) {
                        i12 = 2;
                    } else if (i16 != 2) {
                        i12 = i16 != 3 ? 1 : 4;
                    } else {
                        i12 = 3;
                    }
                    c16900w3M20717p.m20396e();
                    ((C16909x3) c16900w3M20717p.f54358b).m20719r(i12);
                    arrayList2.add((C16909x3) c16900w3M20717p.m20398g());
                }
                c16855r3M20650p.m20396e();
                ((C16864s3) c16855r3M20650p.f54358b).m20655u(arrayList2);
            }
            List<C16789k0> list3 = c16707b.f54506d;
            if (!list3.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (C16789k0 c16789k0 : list3) {
                    c16789k0.getClass();
                    C16810m3.m20620p();
                    int i17 = 11;
                    int i18 = 20;
                    switch (c16789k0.f54613a) {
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
                c16855r3M20650p.m20396e();
                ((C16864s3) c16855r3M20650p.f54358b).m20654t(arrayList3);
            }
            if (c16707b.f54515m != null) {
                ArrayList arrayList4 = new ArrayList();
                C16829o4 c16829o4 = c16707b.f54515m;
                c16829o4.getClass();
                C16819n3 c16819n3M20629p = C16828o3.m20629p();
                int i19 = c16829o4.f54667a;
                if (i19 == 1) {
                    i11 = 2;
                } else if (i19 == 2) {
                    i11 = 3;
                } else if (i19 != 3) {
                    i11 = i19 != 4 ? 1 : 5;
                } else {
                    i11 = 4;
                }
                c16819n3M20629p.m20396e();
                ((C16828o3) c16819n3M20629p.f54358b).m20631r(i11);
                int i20 = (int) (c16829o4.f54668b - c16829o4.f54669c);
                c16819n3M20629p.m20396e();
                ((C16828o3) c16819n3M20629p.f54358b).m20630q(i20);
                arrayList4.add((C16828o3) c16819n3M20629p.m20398g());
                c16855r3M20650p.m20396e();
                ((C16864s3) c16855r3M20650p.f54358b).m20657w(arrayList4);
            }
            Map map = c16707b.f54507e;
            if (!map.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                for (C16515D c16515d : map.values()) {
                    c16515d.getClass();
                    C16882u3 c16882u3M20707p = C16891v3.m20707p();
                    c16882u3M20707p.m20396e();
                    ((C16891v3) c16882u3M20707p.f54358b).m20711t(c16515d.f54321e);
                    int i21 = c16515d.f54320d.get();
                    c16882u3M20707p.m20396e();
                    ((C16891v3) c16882u3M20707p.f54358b).m20708q(i21);
                    int i22 = (int) (c16515d.f54317a - c16515d.f54319c);
                    c16882u3M20707p.m20396e();
                    ((C16891v3) c16882u3M20707p.f54358b).m20709r(i22);
                    int i23 = (int) (c16515d.f54318b - c16515d.f54319c);
                    c16882u3M20707p.m20396e();
                    ((C16891v3) c16882u3M20707p.f54358b).m20710s(i23);
                    arrayList5.add((C16891v3) c16882u3M20707p.m20398g());
                }
                c16855r3M20650p.m20396e();
                ((C16864s3) c16855r3M20650p.f54358b).m20656v(arrayList5);
            }
            int i24 = c16707b.f54523u;
            c16855r3M20650p.m20396e();
            ((C16864s3) c16855r3M20650p.f54358b).m20658x(i24);
            C16864s3 c16864s3 = (C16864s3) c16855r3M20650p.m20398g();
            c16783j3M20577q.m20396e();
            ((C16792k3) c16783j3M20577q.f54358b).m20579A(c16864s3);
            c16707b.f54508f.m20706a((C16792k3) c16783j3M20577q.m20398g(), C13449BR.isItemSelected);
            this.f54353d = null;
        }
    }
}
