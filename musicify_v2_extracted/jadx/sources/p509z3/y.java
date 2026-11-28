package p509z3;

import C3.C1005x;
import C3.d0;
import F3.m;
import Uf.E;
import Uf.l0;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SharedMemory;
import android.system.OsConstants;
import android.text.TextUtils;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final y f87122L = new y(new a());

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final String f87123M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final String f87124N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final String f87125O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final String f87126P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final String f87127Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final String f87128R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final String f87129S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final String f87130T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final String f87131U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final String f87132V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final String f87133W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final String f87134X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final String f87135Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final String f87136Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final String f87137a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String f87138b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final String f87139c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final String f87140d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String f87141e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String f87142f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f87143g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String f87144h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final String f87145i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final String f87146j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final String f87147k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final String f87148l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final String f87149m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final String f87150n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final String f87151o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final String f87152p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final String f87153q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final String f87154r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final String f87155s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String f87156t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final String f87157u0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final CharSequence f87158A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final CharSequence f87159B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final CharSequence f87160C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Integer f87161D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Integer f87162E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final CharSequence f87163F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final CharSequence f87164G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final CharSequence f87165H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Integer f87166I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Bundle f87167J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final E<String> f87168K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f87169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f87170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f87171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f87172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f87173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f87174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f87175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f87176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G f87177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final G f87178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f87179k;
    public C7047j l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f87180m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Uri f87181n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f87182o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f87183p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Deprecated
    public final Integer f87184q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Boolean f87185r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Boolean f87186s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Deprecated
    public final Integer f87187t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Integer f87188u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Integer f87189v;
    public final Integer w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Integer f87190x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Integer f87191y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Integer f87192z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public CharSequence f87193A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public CharSequence f87194B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public Integer f87195C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public Integer f87196D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public CharSequence f87197E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public CharSequence f87198F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public CharSequence f87199G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public Integer f87200H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public Bundle f87201I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public E<String> f87202J;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f87203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f87204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f87205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f87206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence f87207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f87208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f87209g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Long f87210h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public G f87211i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public G f87212j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f87213k;
        public C7047j l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Integer f87214m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Uri f87215n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Integer f87216o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Integer f87217p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Integer f87218q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Boolean f87219r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public Boolean f87220s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Integer f87221t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Integer f87222u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Integer f87223v;
        public Integer w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Integer f87224x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Integer f87225y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public CharSequence f87226z;

        public a() {
            E.b bVar = E.f22670b;
            this.f87202J = l0.f22820e;
        }

        public final void a(int i10, byte[] bArr) {
            if (this.f87213k == null || i10 == 3 || !Objects.equals(this.f87214m, 3)) {
                this.f87213k = (byte[]) bArr.clone();
                this.l = null;
                this.f87214m = Integer.valueOf(i10);
            }
        }

        public final void b(byte[] bArr, Integer num) {
            this.f87213k = bArr == null ? null : (byte[]) bArr.clone();
            this.l = null;
            this.f87214m = num;
        }

        public final void c(Long l) {
            m.n(l == null || l.longValue() >= 0);
            this.f87210h = l;
        }
    }

    static {
        int i10 = d0.f1720a;
        f87123M = Integer.toString(0, 36);
        f87124N = Integer.toString(1, 36);
        f87125O = Integer.toString(2, 36);
        f87126P = Integer.toString(3, 36);
        f87127Q = Integer.toString(4, 36);
        f87128R = Integer.toString(5, 36);
        f87129S = Integer.toString(6, 36);
        f87130T = Integer.toString(8, 36);
        f87131U = Integer.toString(9, 36);
        f87132V = Integer.toString(10, 36);
        f87133W = Integer.toString(11, 36);
        f87134X = Integer.toString(12, 36);
        f87135Y = Integer.toString(13, 36);
        f87136Z = Integer.toString(14, 36);
        f87137a0 = Integer.toString(15, 36);
        f87138b0 = Integer.toString(16, 36);
        f87139c0 = Integer.toString(17, 36);
        f87140d0 = Integer.toString(18, 36);
        f87141e0 = Integer.toString(19, 36);
        f87142f0 = Integer.toString(20, 36);
        f87143g0 = Integer.toString(21, 36);
        f87144h0 = Integer.toString(22, 36);
        f87145i0 = Integer.toString(23, 36);
        f87146j0 = Integer.toString(24, 36);
        f87147k0 = Integer.toString(25, 36);
        f87148l0 = Integer.toString(26, 36);
        f87149m0 = Integer.toString(27, 36);
        f87150n0 = Integer.toString(28, 36);
        f87151o0 = Integer.toString(29, 36);
        f87152p0 = Integer.toString(30, 36);
        f87153q0 = Integer.toString(31, 36);
        f87154r0 = Integer.toString(32, 36);
        f87155s0 = Integer.toString(33, 36);
        f87156t0 = Integer.toString(34, 36);
        f87157u0 = Integer.toString(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 36);
    }

    public y(a aVar) {
        Boolean boolValueOf = aVar.f87219r;
        Integer numValueOf = aVar.f87218q;
        Integer numValueOf2 = aVar.f87200H;
        int i10 = 1;
        int i11 = 0;
        int i12 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i10 = 0;
                            break;
                        case 21:
                            i10 = 2;
                            break;
                        case 22:
                            i10 = 3;
                            break;
                        case 23:
                            i10 = 4;
                            break;
                        case 24:
                            i10 = 5;
                            break;
                        case 25:
                            i10 = 6;
                            break;
                    }
                    i12 = i10;
                }
                numValueOf = Integer.valueOf(i12);
            }
        } else if (numValueOf != null) {
            boolean z10 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z10);
            if (z10 && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i11 = 21;
                        break;
                    case 3:
                        i11 = 22;
                        break;
                    case 4:
                        i11 = 23;
                        break;
                    case 5:
                        i11 = 24;
                        break;
                    case 6:
                        i11 = 25;
                        break;
                    default:
                        i11 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i11);
            }
        }
        this.f87169a = aVar.f87203a;
        this.f87170b = aVar.f87204b;
        this.f87171c = aVar.f87205c;
        this.f87172d = aVar.f87206d;
        this.f87173e = aVar.f87207e;
        this.f87174f = aVar.f87208f;
        this.f87175g = aVar.f87209g;
        this.f87176h = aVar.f87210h;
        this.f87177i = aVar.f87211i;
        this.f87178j = aVar.f87212j;
        this.f87179k = aVar.f87213k;
        this.l = aVar.l;
        this.f87180m = aVar.f87214m;
        this.f87181n = aVar.f87215n;
        this.f87182o = aVar.f87216o;
        this.f87183p = aVar.f87217p;
        this.f87184q = numValueOf;
        this.f87185r = boolValueOf;
        this.f87186s = aVar.f87220s;
        Integer num = aVar.f87221t;
        this.f87187t = num;
        this.f87188u = num;
        this.f87189v = aVar.f87222u;
        this.w = aVar.f87223v;
        this.f87190x = aVar.w;
        this.f87191y = aVar.f87224x;
        this.f87192z = aVar.f87225y;
        this.f87158A = aVar.f87226z;
        this.f87159B = aVar.f87193A;
        this.f87160C = aVar.f87194B;
        this.f87161D = aVar.f87195C;
        this.f87162E = aVar.f87196D;
        this.f87163F = aVar.f87197E;
        this.f87164G = aVar.f87198F;
        this.f87165H = aVar.f87199G;
        this.f87166I = numValueOf2;
        this.f87168K = aVar.f87202J;
        this.f87167J = aVar.f87201I;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    public static y b(int i10, Bundle bundle) throws Throwable {
        Bundle bundle2;
        Bundle bundle3;
        ByteBuffer byteBufferMapReadOnly;
        a aVar = new a();
        aVar.f87203a = bundle.getCharSequence(f87123M);
        aVar.f87204b = bundle.getCharSequence(f87124N);
        aVar.f87205c = bundle.getCharSequence(f87125O);
        aVar.f87206d = bundle.getCharSequence(f87126P);
        aVar.f87207e = bundle.getCharSequence(f87127Q);
        aVar.f87208f = bundle.getCharSequence(f87128R);
        aVar.f87209g = bundle.getCharSequence(f87129S);
        aVar.f87215n = (Uri) bundle.getParcelable(f87133W);
        aVar.f87226z = bundle.getCharSequence(f87144h0);
        aVar.f87193A = bundle.getCharSequence(f87145i0);
        aVar.f87194B = bundle.getCharSequence(f87146j0);
        aVar.f87197E = bundle.getCharSequence(f87149m0);
        aVar.f87198F = bundle.getCharSequence(f87150n0);
        aVar.f87199G = bundle.getCharSequence(f87152p0);
        aVar.f87201I = d0.n(bundle.getBundle(f87157u0));
        String str = f87132V;
        if (bundle.containsKey(str)) {
            String str2 = f87151o0;
            byte[] bArrA = null;
            bArrA = null;
            ByteBuffer byteBuffer = null;
            bArrA = null;
            Integer numValueOf = bundle.containsKey(str2) ? Integer.valueOf(bundle.getInt(str2)) : null;
            if (i10 >= 9) {
                Bundle bundle4 = bundle.getBundle(str);
                if (bundle4 != null) {
                    IBinder binder = bundle4.getBinder(C7047j.f86753e);
                    if (binder != null) {
                        if (binder instanceof C7047j.a) {
                            bArrA = C7047j.this.f86756a;
                        } else {
                            SharedMemory sharedMemory = (SharedMemory) bundle4.getParcelable(C7047j.f86754f);
                            if (sharedMemory != null) {
                                try {
                                    byteBufferMapReadOnly = sharedMemory.mapReadOnly();
                                    try {
                                        try {
                                            byte[] bArr = new byte[sharedMemory.getSize()];
                                            byteBufferMapReadOnly.get(bArr);
                                            SharedMemory.unmap(byteBufferMapReadOnly);
                                            sharedMemory.close();
                                            bArrA = bArr;
                                        } catch (Exception e10) {
                                            e = e10;
                                            C1005x.h("Failed to read byte array from shared memory", e);
                                            if (byteBufferMapReadOnly != null) {
                                                SharedMemory.unmap(byteBufferMapReadOnly);
                                            }
                                            sharedMemory.close();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        byteBuffer = byteBufferMapReadOnly;
                                        if (byteBuffer != null) {
                                            SharedMemory.unmap(byteBuffer);
                                        }
                                        sharedMemory.close();
                                        throw th;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    byteBufferMapReadOnly = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (byteBuffer != null) {
                                        SharedMemory.unmap(byteBuffer);
                                    }
                                    sharedMemory.close();
                                    throw th;
                                }
                            }
                            if (bArrA == null) {
                                bArrA = C7047j.c.a(bundle4);
                            }
                        }
                    }
                    aVar.b(bArrA, numValueOf);
                }
            } else {
                aVar.b(bundle.getByteArray(str), numValueOf);
            }
        }
        String str3 = f87130T;
        if (bundle.containsKey(str3) && (bundle3 = bundle.getBundle(str3)) != null) {
            aVar.f87211i = G.a(bundle3);
        }
        String str4 = f87131U;
        if (bundle.containsKey(str4) && (bundle2 = bundle.getBundle(str4)) != null) {
            aVar.f87212j = G.a(bundle2);
        }
        String str5 = f87155s0;
        if (bundle.containsKey(str5)) {
            aVar.c(Long.valueOf(bundle.getLong(str5)));
        }
        String str6 = f87134X;
        if (bundle.containsKey(str6)) {
            aVar.f87216o = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = f87135Y;
        if (bundle.containsKey(str7)) {
            aVar.f87217p = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = f87136Z;
        if (bundle.containsKey(str8)) {
            aVar.f87218q = Integer.valueOf(bundle.getInt(str8));
        }
        String str9 = f87154r0;
        if (bundle.containsKey(str9)) {
            aVar.f87219r = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = f87137a0;
        if (bundle.containsKey(str10)) {
            aVar.f87220s = Boolean.valueOf(bundle.getBoolean(str10));
        }
        String str11 = f87138b0;
        if (bundle.containsKey(str11)) {
            aVar.f87221t = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = f87139c0;
        if (bundle.containsKey(str12)) {
            aVar.f87222u = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = f87140d0;
        if (bundle.containsKey(str13)) {
            aVar.f87223v = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = f87141e0;
        if (bundle.containsKey(str14)) {
            aVar.w = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = f87142f0;
        if (bundle.containsKey(str15)) {
            aVar.f87224x = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = f87143g0;
        if (bundle.containsKey(str16)) {
            aVar.f87225y = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = f87147k0;
        if (bundle.containsKey(str17)) {
            aVar.f87195C = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = f87148l0;
        if (bundle.containsKey(str18)) {
            aVar.f87196D = Integer.valueOf(bundle.getInt(str18));
        }
        String str19 = f87153q0;
        if (bundle.containsKey(str19)) {
            aVar.f87200H = Integer.valueOf(bundle.getInt(str19));
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f87156t0);
        if (stringArrayList != null) {
            aVar.f87202J = E.y(stringArrayList);
        }
        return new y(aVar);
    }

    public final a a() {
        a aVar = new a();
        aVar.f87203a = this.f87169a;
        aVar.f87204b = this.f87170b;
        aVar.f87205c = this.f87171c;
        aVar.f87206d = this.f87172d;
        aVar.f87207e = this.f87173e;
        aVar.f87208f = this.f87174f;
        aVar.f87209g = this.f87175g;
        aVar.f87210h = this.f87176h;
        aVar.f87211i = this.f87177i;
        aVar.f87212j = this.f87178j;
        aVar.f87213k = this.f87179k;
        aVar.l = this.l;
        aVar.f87214m = this.f87180m;
        aVar.f87215n = this.f87181n;
        aVar.f87216o = this.f87182o;
        aVar.f87217p = this.f87183p;
        aVar.f87218q = this.f87184q;
        aVar.f87219r = this.f87185r;
        aVar.f87220s = this.f87186s;
        aVar.f87221t = this.f87188u;
        aVar.f87222u = this.f87189v;
        aVar.f87223v = this.w;
        aVar.w = this.f87190x;
        aVar.f87224x = this.f87191y;
        aVar.f87225y = this.f87192z;
        aVar.f87226z = this.f87158A;
        aVar.f87193A = this.f87159B;
        aVar.f87194B = this.f87160C;
        aVar.f87195C = this.f87161D;
        aVar.f87196D = this.f87162E;
        aVar.f87197E = this.f87163F;
        aVar.f87198F = this.f87164G;
        aVar.f87199G = this.f87165H;
        aVar.f87200H = this.f87166I;
        aVar.f87202J = this.f87168K;
        aVar.f87201I = this.f87167J;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    public final Bundle c(int i10) {
        SharedMemory sharedMemoryCreate;
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f87169a;
        if (charSequence != null) {
            bundle.putCharSequence(f87123M, charSequence);
        }
        CharSequence charSequence2 = this.f87170b;
        if (charSequence2 != null) {
            bundle.putCharSequence(f87124N, charSequence2);
        }
        CharSequence charSequence3 = this.f87171c;
        if (charSequence3 != null) {
            bundle.putCharSequence(f87125O, charSequence3);
        }
        CharSequence charSequence4 = this.f87172d;
        if (charSequence4 != null) {
            bundle.putCharSequence(f87126P, charSequence4);
        }
        CharSequence charSequence5 = this.f87173e;
        if (charSequence5 != null) {
            bundle.putCharSequence(f87127Q, charSequence5);
        }
        CharSequence charSequence6 = this.f87174f;
        if (charSequence6 != null) {
            bundle.putCharSequence(f87128R, charSequence6);
        }
        CharSequence charSequence7 = this.f87175g;
        if (charSequence7 != null) {
            bundle.putCharSequence(f87129S, charSequence7);
        }
        Long l = this.f87176h;
        if (l != null) {
            bundle.putLong(f87155s0, l.longValue());
        }
        byte[] bArr = this.f87179k;
        if (bArr != null) {
            String str = f87132V;
            if (i10 >= 9) {
                if (this.l == null) {
                    this.l = new C7047j(bArr);
                }
                C7047j c7047j = this.l;
                c7047j.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putBinder(C7047j.f86753e, c7047j.f86757b);
                byte[] bArr2 = c7047j.f86756a;
                if (bArr2.length <= 0) {
                    if (c7047j.f86759d == null) {
                        c7047j.f86759d = new C7047j.c(bArr2);
                    }
                    C7047j.c cVar = c7047j.f86759d;
                    int i11 = C7047j.c.f86762b;
                    cVar.getClass();
                    bundle2.putBinder(C7047j.f86755g, cVar.f86763a);
                } else {
                    if (c7047j.f86758c == null) {
                        C7047j.b bVar = null;
                        try {
                            sharedMemoryCreate = SharedMemory.create("BundleableByteArray", bArr2.length);
                            try {
                                ByteBuffer byteBufferMapReadWrite = sharedMemoryCreate.mapReadWrite();
                                byteBufferMapReadWrite.put(bArr2);
                                SharedMemory.unmap(byteBufferMapReadWrite);
                                sharedMemoryCreate.setProtect(OsConstants.PROT_READ);
                                bVar = new C7047j.b(sharedMemoryCreate);
                            } catch (Exception e10) {
                                e = e10;
                                C1005x.h("Failed to allocate shared memory for byte array, size=" + bArr2.length, e);
                                if (sharedMemoryCreate != null) {
                                    sharedMemoryCreate.close();
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            sharedMemoryCreate = null;
                        }
                        c7047j.f86758c = bVar;
                    }
                    C7047j.b bVar2 = c7047j.f86758c;
                    if (bVar2 != null) {
                        bundle2.putParcelable(C7047j.f86754f, bVar2.f86761a);
                    } else {
                        if (c7047j.f86759d == null) {
                            c7047j.f86759d = new C7047j.c(bArr2);
                        }
                        C7047j.c cVar2 = c7047j.f86759d;
                        int i12 = C7047j.c.f86762b;
                        cVar2.getClass();
                        bundle2.putBinder(C7047j.f86755g, cVar2.f86763a);
                    }
                }
                bundle.putBundle(str, bundle2);
            } else if (bArr.length <= 500000) {
                bundle.putByteArray(str, bArr);
            }
        }
        Uri uri = this.f87181n;
        if (uri != null) {
            bundle.putParcelable(f87133W, uri);
        }
        CharSequence charSequence8 = this.f87158A;
        if (charSequence8 != null) {
            bundle.putCharSequence(f87144h0, charSequence8);
        }
        CharSequence charSequence9 = this.f87159B;
        if (charSequence9 != null) {
            bundle.putCharSequence(f87145i0, charSequence9);
        }
        CharSequence charSequence10 = this.f87160C;
        if (charSequence10 != null) {
            bundle.putCharSequence(f87146j0, charSequence10);
        }
        CharSequence charSequence11 = this.f87163F;
        if (charSequence11 != null) {
            bundle.putCharSequence(f87149m0, charSequence11);
        }
        CharSequence charSequence12 = this.f87164G;
        if (charSequence12 != null) {
            bundle.putCharSequence(f87150n0, charSequence12);
        }
        CharSequence charSequence13 = this.f87165H;
        if (charSequence13 != null) {
            bundle.putCharSequence(f87152p0, charSequence13);
        }
        G g10 = this.f87177i;
        if (g10 != null) {
            bundle.putBundle(f87130T, g10.c());
        }
        G g11 = this.f87178j;
        if (g11 != null) {
            bundle.putBundle(f87131U, g11.c());
        }
        Integer num = this.f87182o;
        if (num != null) {
            bundle.putInt(f87134X, num.intValue());
        }
        Integer num2 = this.f87183p;
        if (num2 != null) {
            bundle.putInt(f87135Y, num2.intValue());
        }
        Integer num3 = this.f87184q;
        if (num3 != null) {
            bundle.putInt(f87136Z, num3.intValue());
        }
        Boolean bool = this.f87185r;
        if (bool != null) {
            bundle.putBoolean(f87154r0, bool.booleanValue());
        }
        Boolean bool2 = this.f87186s;
        if (bool2 != null) {
            bundle.putBoolean(f87137a0, bool2.booleanValue());
        }
        Integer num4 = this.f87188u;
        if (num4 != null) {
            bundle.putInt(f87138b0, num4.intValue());
        }
        Integer num5 = this.f87189v;
        if (num5 != null) {
            bundle.putInt(f87139c0, num5.intValue());
        }
        Integer num6 = this.w;
        if (num6 != null) {
            bundle.putInt(f87140d0, num6.intValue());
        }
        Integer num7 = this.f87190x;
        if (num7 != null) {
            bundle.putInt(f87141e0, num7.intValue());
        }
        Integer num8 = this.f87191y;
        if (num8 != null) {
            bundle.putInt(f87142f0, num8.intValue());
        }
        Integer num9 = this.f87192z;
        if (num9 != null) {
            bundle.putInt(f87143g0, num9.intValue());
        }
        Integer num10 = this.f87161D;
        if (num10 != null) {
            bundle.putInt(f87147k0, num10.intValue());
        }
        Integer num11 = this.f87162E;
        if (num11 != null) {
            bundle.putInt(f87148l0, num11.intValue());
        }
        Integer num12 = this.f87180m;
        if (num12 != null) {
            bundle.putInt(f87151o0, num12.intValue());
        }
        Integer num13 = this.f87166I;
        if (num13 != null) {
            bundle.putInt(f87153q0, num13.intValue());
        }
        E<String> e12 = this.f87168K;
        if (!e12.isEmpty()) {
            bundle.putStringArrayList(f87156t0, new ArrayList<>(e12));
        }
        Bundle bundle3 = this.f87167J;
        if (bundle3 != null) {
            bundle.putBundle(f87157u0, bundle3);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y.class == obj.getClass()) {
            y yVar = (y) obj;
            if (TextUtils.equals(this.f87169a, yVar.f87169a) && TextUtils.equals(this.f87170b, yVar.f87170b) && TextUtils.equals(this.f87171c, yVar.f87171c) && TextUtils.equals(this.f87172d, yVar.f87172d) && TextUtils.equals(this.f87173e, yVar.f87173e) && TextUtils.equals(this.f87174f, yVar.f87174f) && TextUtils.equals(this.f87175g, yVar.f87175g) && Objects.equals(this.f87176h, yVar.f87176h) && Objects.equals(this.f87177i, yVar.f87177i) && Objects.equals(this.f87178j, yVar.f87178j) && Arrays.equals(this.f87179k, yVar.f87179k) && Objects.equals(this.f87180m, yVar.f87180m) && Objects.equals(this.f87181n, yVar.f87181n) && Objects.equals(this.f87182o, yVar.f87182o) && Objects.equals(this.f87183p, yVar.f87183p) && Objects.equals(this.f87184q, yVar.f87184q) && Objects.equals(this.f87185r, yVar.f87185r) && Objects.equals(this.f87186s, yVar.f87186s) && Objects.equals(this.f87188u, yVar.f87188u) && Objects.equals(this.f87189v, yVar.f87189v) && Objects.equals(this.w, yVar.w) && Objects.equals(this.f87190x, yVar.f87190x) && Objects.equals(this.f87191y, yVar.f87191y) && Objects.equals(this.f87192z, yVar.f87192z) && TextUtils.equals(this.f87158A, yVar.f87158A) && TextUtils.equals(this.f87159B, yVar.f87159B) && TextUtils.equals(this.f87160C, yVar.f87160C) && Objects.equals(this.f87161D, yVar.f87161D) && Objects.equals(this.f87162E, yVar.f87162E) && TextUtils.equals(this.f87163F, yVar.f87163F) && TextUtils.equals(this.f87164G, yVar.f87164G) && TextUtils.equals(this.f87165H, yVar.f87165H) && Objects.equals(this.f87166I, yVar.f87166I) && Objects.equals(this.f87168K, yVar.f87168K)) {
                if ((this.f87167J == null) == (yVar.f87167J == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f87169a, this.f87170b, this.f87171c, this.f87172d, this.f87173e, this.f87174f, this.f87175g, this.f87176h, this.f87177i, this.f87178j, Integer.valueOf(Arrays.hashCode(this.f87179k)), this.f87180m, this.f87181n, this.f87182o, this.f87183p, this.f87184q, this.f87185r, this.f87186s, this.f87188u, this.f87189v, this.w, this.f87190x, this.f87191y, this.f87192z, this.f87158A, this.f87159B, this.f87160C, this.f87161D, this.f87162E, this.f87163F, this.f87164G, this.f87165H, this.f87166I, Boolean.valueOf(this.f87167J == null), this.f87168K);
    }
}
