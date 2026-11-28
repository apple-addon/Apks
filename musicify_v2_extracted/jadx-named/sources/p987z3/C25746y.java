package p987z3;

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
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: z3.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25746y {

    /* JADX INFO: renamed from: L */
    public static final C25746y f89063L = new C25746y(new a());

    /* JADX INFO: renamed from: M */
    public static final String f89064M;

    /* JADX INFO: renamed from: N */
    public static final String f89065N;

    /* JADX INFO: renamed from: O */
    public static final String f89066O;

    /* JADX INFO: renamed from: P */
    public static final String f89067P;

    /* JADX INFO: renamed from: Q */
    public static final String f89068Q;

    /* JADX INFO: renamed from: R */
    public static final String f89069R;

    /* JADX INFO: renamed from: S */
    public static final String f89070S;

    /* JADX INFO: renamed from: T */
    public static final String f89071T;

    /* JADX INFO: renamed from: U */
    public static final String f89072U;

    /* JADX INFO: renamed from: V */
    public static final String f89073V;

    /* JADX INFO: renamed from: W */
    public static final String f89074W;

    /* JADX INFO: renamed from: X */
    public static final String f89075X;

    /* JADX INFO: renamed from: Y */
    public static final String f89076Y;

    /* JADX INFO: renamed from: Z */
    public static final String f89077Z;

    /* JADX INFO: renamed from: a0 */
    public static final String f89078a0;

    /* JADX INFO: renamed from: b0 */
    public static final String f89079b0;

    /* JADX INFO: renamed from: c0 */
    public static final String f89080c0;

    /* JADX INFO: renamed from: d0 */
    public static final String f89081d0;

    /* JADX INFO: renamed from: e0 */
    public static final String f89082e0;

    /* JADX INFO: renamed from: f0 */
    public static final String f89083f0;

    /* JADX INFO: renamed from: g0 */
    public static final String f89084g0;

    /* JADX INFO: renamed from: h0 */
    public static final String f89085h0;

    /* JADX INFO: renamed from: i0 */
    public static final String f89086i0;

    /* JADX INFO: renamed from: j0 */
    public static final String f89087j0;

    /* JADX INFO: renamed from: k0 */
    public static final String f89088k0;

    /* JADX INFO: renamed from: l0 */
    public static final String f89089l0;

    /* JADX INFO: renamed from: m0 */
    public static final String f89090m0;

    /* JADX INFO: renamed from: n0 */
    public static final String f89091n0;

    /* JADX INFO: renamed from: o0 */
    public static final String f89092o0;

    /* JADX INFO: renamed from: p0 */
    public static final String f89093p0;

    /* JADX INFO: renamed from: q0 */
    public static final String f89094q0;

    /* JADX INFO: renamed from: r0 */
    public static final String f89095r0;

    /* JADX INFO: renamed from: s0 */
    public static final String f89096s0;

    /* JADX INFO: renamed from: t0 */
    public static final String f89097t0;

    /* JADX INFO: renamed from: u0 */
    public static final String f89098u0;

    /* JADX INFO: renamed from: A */
    public final CharSequence f89099A;

    /* JADX INFO: renamed from: B */
    public final CharSequence f89100B;

    /* JADX INFO: renamed from: C */
    public final CharSequence f89101C;

    /* JADX INFO: renamed from: D */
    public final Integer f89102D;

    /* JADX INFO: renamed from: E */
    public final Integer f89103E;

    /* JADX INFO: renamed from: F */
    public final CharSequence f89104F;

    /* JADX INFO: renamed from: G */
    public final CharSequence f89105G;

    /* JADX INFO: renamed from: H */
    public final CharSequence f89106H;

    /* JADX INFO: renamed from: I */
    public final Integer f89107I;

    /* JADX INFO: renamed from: J */
    public final Bundle f89108J;

    /* JADX INFO: renamed from: K */
    public final AbstractC6765E<String> f89109K;

    /* JADX INFO: renamed from: a */
    public final CharSequence f89110a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f89111b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f89112c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f89113d;

    /* JADX INFO: renamed from: e */
    public final CharSequence f89114e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f89115f;

    /* JADX INFO: renamed from: g */
    public final CharSequence f89116g;

    /* JADX INFO: renamed from: h */
    public final Long f89117h;

    /* JADX INFO: renamed from: i */
    public final AbstractC25706G f89118i;

    /* JADX INFO: renamed from: j */
    public final AbstractC25706G f89119j;

    /* JADX INFO: renamed from: k */
    public final byte[] f89120k;

    /* JADX INFO: renamed from: l */
    public C25731j f89121l;

    /* JADX INFO: renamed from: m */
    public final Integer f89122m;

    /* JADX INFO: renamed from: n */
    public final Uri f89123n;

    /* JADX INFO: renamed from: o */
    public final Integer f89124o;

    /* JADX INFO: renamed from: p */
    public final Integer f89125p;

    /* JADX INFO: renamed from: q */
    @Deprecated
    public final Integer f89126q;

    /* JADX INFO: renamed from: r */
    public final Boolean f89127r;

    /* JADX INFO: renamed from: s */
    public final Boolean f89128s;

    /* JADX INFO: renamed from: t */
    @Deprecated
    public final Integer f89129t;

    /* JADX INFO: renamed from: u */
    public final Integer f89130u;

    /* JADX INFO: renamed from: v */
    public final Integer f89131v;

    /* JADX INFO: renamed from: w */
    public final Integer f89132w;

    /* JADX INFO: renamed from: x */
    public final Integer f89133x;

    /* JADX INFO: renamed from: y */
    public final Integer f89134y;

    /* JADX INFO: renamed from: z */
    public final Integer f89135z;

    /* JADX INFO: renamed from: z3.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: A */
        public CharSequence f89136A;

        /* JADX INFO: renamed from: B */
        public CharSequence f89137B;

        /* JADX INFO: renamed from: C */
        public Integer f89138C;

        /* JADX INFO: renamed from: D */
        public Integer f89139D;

        /* JADX INFO: renamed from: E */
        public CharSequence f89140E;

        /* JADX INFO: renamed from: F */
        public CharSequence f89141F;

        /* JADX INFO: renamed from: G */
        public CharSequence f89142G;

        /* JADX INFO: renamed from: H */
        public Integer f89143H;

        /* JADX INFO: renamed from: I */
        public Bundle f89144I;

        /* JADX INFO: renamed from: J */
        public AbstractC6765E<String> f89145J;

        /* JADX INFO: renamed from: a */
        public CharSequence f89146a;

        /* JADX INFO: renamed from: b */
        public CharSequence f89147b;

        /* JADX INFO: renamed from: c */
        public CharSequence f89148c;

        /* JADX INFO: renamed from: d */
        public CharSequence f89149d;

        /* JADX INFO: renamed from: e */
        public CharSequence f89150e;

        /* JADX INFO: renamed from: f */
        public CharSequence f89151f;

        /* JADX INFO: renamed from: g */
        public CharSequence f89152g;

        /* JADX INFO: renamed from: h */
        public Long f89153h;

        /* JADX INFO: renamed from: i */
        public AbstractC25706G f89154i;

        /* JADX INFO: renamed from: j */
        public AbstractC25706G f89155j;

        /* JADX INFO: renamed from: k */
        public byte[] f89156k;

        /* JADX INFO: renamed from: l */
        public C25731j f89157l;

        /* JADX INFO: renamed from: m */
        public Integer f89158m;

        /* JADX INFO: renamed from: n */
        public Uri f89159n;

        /* JADX INFO: renamed from: o */
        public Integer f89160o;

        /* JADX INFO: renamed from: p */
        public Integer f89161p;

        /* JADX INFO: renamed from: q */
        public Integer f89162q;

        /* JADX INFO: renamed from: r */
        public Boolean f89163r;

        /* JADX INFO: renamed from: s */
        public Boolean f89164s;

        /* JADX INFO: renamed from: t */
        public Integer f89165t;

        /* JADX INFO: renamed from: u */
        public Integer f89166u;

        /* JADX INFO: renamed from: v */
        public Integer f89167v;

        /* JADX INFO: renamed from: w */
        public Integer f89168w;

        /* JADX INFO: renamed from: x */
        public Integer f89169x;

        /* JADX INFO: renamed from: y */
        public Integer f89170y;

        /* JADX INFO: renamed from: z */
        public CharSequence f89171z;

        public a() {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            this.f89145J = C6809l0.f23112e;
        }

        /* JADX INFO: renamed from: a */
        public final void m32173a(int i10, byte[] bArr) {
            if (this.f89156k == null || i10 == 3 || !Objects.equals(this.f89158m, 3)) {
                this.f89156k = (byte[]) bArr.clone();
                this.f89157l = null;
                this.f89158m = Integer.valueOf(i10);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m32174b(byte[] bArr, Integer num) {
            this.f89156k = bArr == null ? null : (byte[]) bArr.clone();
            this.f89157l = null;
            this.f89158m = num;
        }

        /* JADX INFO: renamed from: c */
        public final void m32175c(Long l) {
            C1255m.m2200n(l == null || l.longValue() >= 0);
            this.f89153h = l;
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f89064M = Integer.toString(0, 36);
        f89065N = Integer.toString(1, 36);
        f89066O = Integer.toString(2, 36);
        f89067P = Integer.toString(3, 36);
        f89068Q = Integer.toString(4, 36);
        f89069R = Integer.toString(5, 36);
        f89070S = Integer.toString(6, 36);
        f89071T = Integer.toString(8, 36);
        f89072U = Integer.toString(9, 36);
        f89073V = Integer.toString(10, 36);
        f89074W = Integer.toString(11, 36);
        f89075X = Integer.toString(12, 36);
        f89076Y = Integer.toString(13, 36);
        f89077Z = Integer.toString(14, 36);
        f89078a0 = Integer.toString(15, 36);
        f89079b0 = Integer.toString(16, 36);
        f89080c0 = Integer.toString(17, 36);
        f89081d0 = Integer.toString(18, 36);
        f89082e0 = Integer.toString(19, 36);
        f89083f0 = Integer.toString(20, 36);
        f89084g0 = Integer.toString(21, 36);
        f89085h0 = Integer.toString(22, 36);
        f89086i0 = Integer.toString(23, 36);
        f89087j0 = Integer.toString(24, 36);
        f89088k0 = Integer.toString(25, 36);
        f89089l0 = Integer.toString(26, 36);
        f89090m0 = Integer.toString(27, 36);
        f89091n0 = Integer.toString(28, 36);
        f89092o0 = Integer.toString(29, 36);
        f89093p0 = Integer.toString(30, 36);
        f89094q0 = Integer.toString(31, 36);
        f89095r0 = Integer.toString(32, 36);
        f89096s0 = Integer.toString(33, 36);
        f89097t0 = Integer.toString(34, 36);
        f89098u0 = Integer.toString(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 36);
    }

    public C25746y(a aVar) {
        Boolean boolValueOf = aVar.f89163r;
        Integer numValueOf = aVar.f89162q;
        Integer numValueOf2 = aVar.f89143H;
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
        this.f89110a = aVar.f89146a;
        this.f89111b = aVar.f89147b;
        this.f89112c = aVar.f89148c;
        this.f89113d = aVar.f89149d;
        this.f89114e = aVar.f89150e;
        this.f89115f = aVar.f89151f;
        this.f89116g = aVar.f89152g;
        this.f89117h = aVar.f89153h;
        this.f89118i = aVar.f89154i;
        this.f89119j = aVar.f89155j;
        this.f89120k = aVar.f89156k;
        this.f89121l = aVar.f89157l;
        this.f89122m = aVar.f89158m;
        this.f89123n = aVar.f89159n;
        this.f89124o = aVar.f89160o;
        this.f89125p = aVar.f89161p;
        this.f89126q = numValueOf;
        this.f89127r = boolValueOf;
        this.f89128s = aVar.f89164s;
        Integer num = aVar.f89165t;
        this.f89129t = num;
        this.f89130u = num;
        this.f89131v = aVar.f89166u;
        this.f89132w = aVar.f89167v;
        this.f89133x = aVar.f89168w;
        this.f89134y = aVar.f89169x;
        this.f89135z = aVar.f89170y;
        this.f89099A = aVar.f89171z;
        this.f89100B = aVar.f89136A;
        this.f89101C = aVar.f89137B;
        this.f89102D = aVar.f89138C;
        this.f89103E = aVar.f89139D;
        this.f89104F = aVar.f89140E;
        this.f89105G = aVar.f89141F;
        this.f89106H = aVar.f89142G;
        this.f89107I = numValueOf2;
        this.f89109K = aVar.f89145J;
        this.f89108J = aVar.f89144I;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX INFO: renamed from: b */
    public static C25746y m32170b(int i10, Bundle bundle) throws Throwable {
        Bundle bundle2;
        Bundle bundle3;
        ByteBuffer byteBufferMapReadOnly;
        a aVar = new a();
        aVar.f89146a = bundle.getCharSequence(f89064M);
        aVar.f89147b = bundle.getCharSequence(f89065N);
        aVar.f89148c = bundle.getCharSequence(f89066O);
        aVar.f89149d = bundle.getCharSequence(f89067P);
        aVar.f89150e = bundle.getCharSequence(f89068Q);
        aVar.f89151f = bundle.getCharSequence(f89069R);
        aVar.f89152g = bundle.getCharSequence(f89070S);
        aVar.f89159n = (Uri) bundle.getParcelable(f89074W);
        aVar.f89171z = bundle.getCharSequence(f89085h0);
        aVar.f89136A = bundle.getCharSequence(f89086i0);
        aVar.f89137B = bundle.getCharSequence(f89087j0);
        aVar.f89140E = bundle.getCharSequence(f89090m0);
        aVar.f89141F = bundle.getCharSequence(f89091n0);
        aVar.f89142G = bundle.getCharSequence(f89093p0);
        aVar.f89144I = C0519d0.m1000n(bundle.getBundle(f89098u0));
        String str = f89073V;
        if (bundle.containsKey(str)) {
            String str2 = f89092o0;
            byte[] bArrM32137a = null;
            bArrM32137a = null;
            ByteBuffer byteBuffer = null;
            bArrM32137a = null;
            Integer numValueOf = bundle.containsKey(str2) ? Integer.valueOf(bundle.getInt(str2)) : null;
            if (i10 >= 9) {
                Bundle bundle4 = bundle.getBundle(str);
                if (bundle4 != null) {
                    IBinder binder = bundle4.getBinder(C25731j.f88682e);
                    if (binder != null) {
                        if (binder instanceof C25731j.a) {
                            bArrM32137a = C25731j.this.f88685a;
                        } else {
                            SharedMemory sharedMemory = (SharedMemory) bundle4.getParcelable(C25731j.f88683f);
                            if (sharedMemory != null) {
                                try {
                                    byteBufferMapReadOnly = sharedMemory.mapReadOnly();
                                    try {
                                        try {
                                            byte[] bArr = new byte[sharedMemory.getSize()];
                                            byteBufferMapReadOnly.get(bArr);
                                            SharedMemory.unmap(byteBufferMapReadOnly);
                                            sharedMemory.close();
                                            bArrM32137a = bArr;
                                        } catch (Exception e10) {
                                            e = e10;
                                            C0550x.m1063h("Failed to read byte array from shared memory", e);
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
                            if (bArrM32137a == null) {
                                bArrM32137a = C25731j.c.m32137a(bundle4);
                            }
                        }
                    }
                    aVar.m32174b(bArrM32137a, numValueOf);
                }
            } else {
                aVar.m32174b(bundle.getByteArray(str), numValueOf);
            }
        }
        String str3 = f89071T;
        if (bundle.containsKey(str3) && (bundle3 = bundle.getBundle(str3)) != null) {
            aVar.f89154i = AbstractC25706G.m32086a(bundle3);
        }
        String str4 = f89072U;
        if (bundle.containsKey(str4) && (bundle2 = bundle.getBundle(str4)) != null) {
            aVar.f89155j = AbstractC25706G.m32086a(bundle2);
        }
        String str5 = f89096s0;
        if (bundle.containsKey(str5)) {
            aVar.m32175c(Long.valueOf(bundle.getLong(str5)));
        }
        String str6 = f89075X;
        if (bundle.containsKey(str6)) {
            aVar.f89160o = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = f89076Y;
        if (bundle.containsKey(str7)) {
            aVar.f89161p = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = f89077Z;
        if (bundle.containsKey(str8)) {
            aVar.f89162q = Integer.valueOf(bundle.getInt(str8));
        }
        String str9 = f89095r0;
        if (bundle.containsKey(str9)) {
            aVar.f89163r = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = f89078a0;
        if (bundle.containsKey(str10)) {
            aVar.f89164s = Boolean.valueOf(bundle.getBoolean(str10));
        }
        String str11 = f89079b0;
        if (bundle.containsKey(str11)) {
            aVar.f89165t = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = f89080c0;
        if (bundle.containsKey(str12)) {
            aVar.f89166u = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = f89081d0;
        if (bundle.containsKey(str13)) {
            aVar.f89167v = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = f89082e0;
        if (bundle.containsKey(str14)) {
            aVar.f89168w = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = f89083f0;
        if (bundle.containsKey(str15)) {
            aVar.f89169x = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = f89084g0;
        if (bundle.containsKey(str16)) {
            aVar.f89170y = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = f89088k0;
        if (bundle.containsKey(str17)) {
            aVar.f89138C = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = f89089l0;
        if (bundle.containsKey(str18)) {
            aVar.f89139D = Integer.valueOf(bundle.getInt(str18));
        }
        String str19 = f89094q0;
        if (bundle.containsKey(str19)) {
            aVar.f89143H = Integer.valueOf(bundle.getInt(str19));
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f89097t0);
        if (stringArrayList != null) {
            aVar.f89145J = AbstractC6765E.m9125y(stringArrayList);
        }
        return new C25746y(aVar);
    }

    /* JADX INFO: renamed from: a */
    public final a m32171a() {
        a aVar = new a();
        aVar.f89146a = this.f89110a;
        aVar.f89147b = this.f89111b;
        aVar.f89148c = this.f89112c;
        aVar.f89149d = this.f89113d;
        aVar.f89150e = this.f89114e;
        aVar.f89151f = this.f89115f;
        aVar.f89152g = this.f89116g;
        aVar.f89153h = this.f89117h;
        aVar.f89154i = this.f89118i;
        aVar.f89155j = this.f89119j;
        aVar.f89156k = this.f89120k;
        aVar.f89157l = this.f89121l;
        aVar.f89158m = this.f89122m;
        aVar.f89159n = this.f89123n;
        aVar.f89160o = this.f89124o;
        aVar.f89161p = this.f89125p;
        aVar.f89162q = this.f89126q;
        aVar.f89163r = this.f89127r;
        aVar.f89164s = this.f89128s;
        aVar.f89165t = this.f89130u;
        aVar.f89166u = this.f89131v;
        aVar.f89167v = this.f89132w;
        aVar.f89168w = this.f89133x;
        aVar.f89169x = this.f89134y;
        aVar.f89170y = this.f89135z;
        aVar.f89171z = this.f89099A;
        aVar.f89136A = this.f89100B;
        aVar.f89137B = this.f89101C;
        aVar.f89138C = this.f89102D;
        aVar.f89139D = this.f89103E;
        aVar.f89140E = this.f89104F;
        aVar.f89141F = this.f89105G;
        aVar.f89142G = this.f89106H;
        aVar.f89143H = this.f89107I;
        aVar.f89145J = this.f89109K;
        aVar.f89144I = this.f89108J;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX INFO: renamed from: c */
    public final Bundle m32172c(int i10) {
        SharedMemory sharedMemoryCreate;
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f89110a;
        if (charSequence != null) {
            bundle.putCharSequence(f89064M, charSequence);
        }
        CharSequence charSequence2 = this.f89111b;
        if (charSequence2 != null) {
            bundle.putCharSequence(f89065N, charSequence2);
        }
        CharSequence charSequence3 = this.f89112c;
        if (charSequence3 != null) {
            bundle.putCharSequence(f89066O, charSequence3);
        }
        CharSequence charSequence4 = this.f89113d;
        if (charSequence4 != null) {
            bundle.putCharSequence(f89067P, charSequence4);
        }
        CharSequence charSequence5 = this.f89114e;
        if (charSequence5 != null) {
            bundle.putCharSequence(f89068Q, charSequence5);
        }
        CharSequence charSequence6 = this.f89115f;
        if (charSequence6 != null) {
            bundle.putCharSequence(f89069R, charSequence6);
        }
        CharSequence charSequence7 = this.f89116g;
        if (charSequence7 != null) {
            bundle.putCharSequence(f89070S, charSequence7);
        }
        Long l = this.f89117h;
        if (l != null) {
            bundle.putLong(f89096s0, l.longValue());
        }
        byte[] bArr = this.f89120k;
        if (bArr != null) {
            String str = f89073V;
            if (i10 >= 9) {
                if (this.f89121l == null) {
                    this.f89121l = new C25731j(bArr);
                }
                C25731j c25731j = this.f89121l;
                c25731j.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putBinder(C25731j.f88682e, c25731j.f88686b);
                byte[] bArr2 = c25731j.f88685a;
                if (bArr2.length <= 0) {
                    if (c25731j.f88688d == null) {
                        c25731j.f88688d = new C25731j.c(bArr2);
                    }
                    C25731j.c cVar = c25731j.f88688d;
                    int i11 = C25731j.c.f88691b;
                    cVar.getClass();
                    bundle2.putBinder(C25731j.f88684g, cVar.f88692a);
                } else {
                    if (c25731j.f88687c == null) {
                        C25731j.b bVar = null;
                        try {
                            sharedMemoryCreate = SharedMemory.create("BundleableByteArray", bArr2.length);
                            try {
                                ByteBuffer byteBufferMapReadWrite = sharedMemoryCreate.mapReadWrite();
                                byteBufferMapReadWrite.put(bArr2);
                                SharedMemory.unmap(byteBufferMapReadWrite);
                                sharedMemoryCreate.setProtect(OsConstants.PROT_READ);
                                bVar = new C25731j.b(sharedMemoryCreate);
                            } catch (Exception e10) {
                                e = e10;
                                C0550x.m1063h("Failed to allocate shared memory for byte array, size=" + bArr2.length, e);
                                if (sharedMemoryCreate != null) {
                                    sharedMemoryCreate.close();
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            sharedMemoryCreate = null;
                        }
                        c25731j.f88687c = bVar;
                    }
                    C25731j.b bVar2 = c25731j.f88687c;
                    if (bVar2 != null) {
                        bundle2.putParcelable(C25731j.f88683f, bVar2.f88690a);
                    } else {
                        if (c25731j.f88688d == null) {
                            c25731j.f88688d = new C25731j.c(bArr2);
                        }
                        C25731j.c cVar2 = c25731j.f88688d;
                        int i12 = C25731j.c.f88691b;
                        cVar2.getClass();
                        bundle2.putBinder(C25731j.f88684g, cVar2.f88692a);
                    }
                }
                bundle.putBundle(str, bundle2);
            } else if (bArr.length <= 500000) {
                bundle.putByteArray(str, bArr);
            }
        }
        Uri uri = this.f89123n;
        if (uri != null) {
            bundle.putParcelable(f89074W, uri);
        }
        CharSequence charSequence8 = this.f89099A;
        if (charSequence8 != null) {
            bundle.putCharSequence(f89085h0, charSequence8);
        }
        CharSequence charSequence9 = this.f89100B;
        if (charSequence9 != null) {
            bundle.putCharSequence(f89086i0, charSequence9);
        }
        CharSequence charSequence10 = this.f89101C;
        if (charSequence10 != null) {
            bundle.putCharSequence(f89087j0, charSequence10);
        }
        CharSequence charSequence11 = this.f89104F;
        if (charSequence11 != null) {
            bundle.putCharSequence(f89090m0, charSequence11);
        }
        CharSequence charSequence12 = this.f89105G;
        if (charSequence12 != null) {
            bundle.putCharSequence(f89091n0, charSequence12);
        }
        CharSequence charSequence13 = this.f89106H;
        if (charSequence13 != null) {
            bundle.putCharSequence(f89093p0, charSequence13);
        }
        AbstractC25706G abstractC25706G = this.f89118i;
        if (abstractC25706G != null) {
            bundle.putBundle(f89071T, abstractC25706G.mo32075c());
        }
        AbstractC25706G abstractC25706G2 = this.f89119j;
        if (abstractC25706G2 != null) {
            bundle.putBundle(f89072U, abstractC25706G2.mo32075c());
        }
        Integer num = this.f89124o;
        if (num != null) {
            bundle.putInt(f89075X, num.intValue());
        }
        Integer num2 = this.f89125p;
        if (num2 != null) {
            bundle.putInt(f89076Y, num2.intValue());
        }
        Integer num3 = this.f89126q;
        if (num3 != null) {
            bundle.putInt(f89077Z, num3.intValue());
        }
        Boolean bool = this.f89127r;
        if (bool != null) {
            bundle.putBoolean(f89095r0, bool.booleanValue());
        }
        Boolean bool2 = this.f89128s;
        if (bool2 != null) {
            bundle.putBoolean(f89078a0, bool2.booleanValue());
        }
        Integer num4 = this.f89130u;
        if (num4 != null) {
            bundle.putInt(f89079b0, num4.intValue());
        }
        Integer num5 = this.f89131v;
        if (num5 != null) {
            bundle.putInt(f89080c0, num5.intValue());
        }
        Integer num6 = this.f89132w;
        if (num6 != null) {
            bundle.putInt(f89081d0, num6.intValue());
        }
        Integer num7 = this.f89133x;
        if (num7 != null) {
            bundle.putInt(f89082e0, num7.intValue());
        }
        Integer num8 = this.f89134y;
        if (num8 != null) {
            bundle.putInt(f89083f0, num8.intValue());
        }
        Integer num9 = this.f89135z;
        if (num9 != null) {
            bundle.putInt(f89084g0, num9.intValue());
        }
        Integer num10 = this.f89102D;
        if (num10 != null) {
            bundle.putInt(f89088k0, num10.intValue());
        }
        Integer num11 = this.f89103E;
        if (num11 != null) {
            bundle.putInt(f89089l0, num11.intValue());
        }
        Integer num12 = this.f89122m;
        if (num12 != null) {
            bundle.putInt(f89092o0, num12.intValue());
        }
        Integer num13 = this.f89107I;
        if (num13 != null) {
            bundle.putInt(f89094q0, num13.intValue());
        }
        AbstractC6765E<String> abstractC6765E = this.f89109K;
        if (!abstractC6765E.isEmpty()) {
            bundle.putStringArrayList(f89097t0, new ArrayList<>(abstractC6765E));
        }
        Bundle bundle3 = this.f89108J;
        if (bundle3 != null) {
            bundle.putBundle(f89098u0, bundle3);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25746y.class == obj.getClass()) {
            C25746y c25746y = (C25746y) obj;
            if (TextUtils.equals(this.f89110a, c25746y.f89110a) && TextUtils.equals(this.f89111b, c25746y.f89111b) && TextUtils.equals(this.f89112c, c25746y.f89112c) && TextUtils.equals(this.f89113d, c25746y.f89113d) && TextUtils.equals(this.f89114e, c25746y.f89114e) && TextUtils.equals(this.f89115f, c25746y.f89115f) && TextUtils.equals(this.f89116g, c25746y.f89116g) && Objects.equals(this.f89117h, c25746y.f89117h) && Objects.equals(this.f89118i, c25746y.f89118i) && Objects.equals(this.f89119j, c25746y.f89119j) && Arrays.equals(this.f89120k, c25746y.f89120k) && Objects.equals(this.f89122m, c25746y.f89122m) && Objects.equals(this.f89123n, c25746y.f89123n) && Objects.equals(this.f89124o, c25746y.f89124o) && Objects.equals(this.f89125p, c25746y.f89125p) && Objects.equals(this.f89126q, c25746y.f89126q) && Objects.equals(this.f89127r, c25746y.f89127r) && Objects.equals(this.f89128s, c25746y.f89128s) && Objects.equals(this.f89130u, c25746y.f89130u) && Objects.equals(this.f89131v, c25746y.f89131v) && Objects.equals(this.f89132w, c25746y.f89132w) && Objects.equals(this.f89133x, c25746y.f89133x) && Objects.equals(this.f89134y, c25746y.f89134y) && Objects.equals(this.f89135z, c25746y.f89135z) && TextUtils.equals(this.f89099A, c25746y.f89099A) && TextUtils.equals(this.f89100B, c25746y.f89100B) && TextUtils.equals(this.f89101C, c25746y.f89101C) && Objects.equals(this.f89102D, c25746y.f89102D) && Objects.equals(this.f89103E, c25746y.f89103E) && TextUtils.equals(this.f89104F, c25746y.f89104F) && TextUtils.equals(this.f89105G, c25746y.f89105G) && TextUtils.equals(this.f89106H, c25746y.f89106H) && Objects.equals(this.f89107I, c25746y.f89107I) && Objects.equals(this.f89109K, c25746y.f89109K)) {
                if ((this.f89108J == null) == (c25746y.f89108J == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f89110a, this.f89111b, this.f89112c, this.f89113d, this.f89114e, this.f89115f, this.f89116g, this.f89117h, this.f89118i, this.f89119j, Integer.valueOf(Arrays.hashCode(this.f89120k)), this.f89122m, this.f89123n, this.f89124o, this.f89125p, this.f89126q, this.f89127r, this.f89128s, this.f89130u, this.f89131v, this.f89132w, this.f89133x, this.f89134y, this.f89135z, this.f89099A, this.f89100B, this.f89101C, this.f89102D, this.f89103E, this.f89104F, this.f89105G, this.f89106H, this.f89107I, Boolean.valueOf(this.f89108J == null), this.f89109K);
    }
}
