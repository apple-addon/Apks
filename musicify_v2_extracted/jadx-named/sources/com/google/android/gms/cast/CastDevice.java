package com.google.android.gms.cast;

import android.net.Network;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import be.C10001l0;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18723D;
import ge.C18731a;
import ge.C18734d;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import p118F9.C1365k;
import p150H.C1787a;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CastDevice extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new C10001l0();

    /* JADX INFO: renamed from: H */
    public final String f54173H;

    /* JADX INFO: renamed from: L */
    public final byte[] f54174L;

    /* JADX INFO: renamed from: M */
    public final String f54175M;

    /* JADX INFO: renamed from: Q */
    public final boolean f54176Q;

    /* JADX INFO: renamed from: T */
    public final C18734d f54177T;

    /* JADX INFO: renamed from: U */
    public final Integer f54178U;

    /* JADX INFO: renamed from: V */
    public final Boolean f54179V;

    /* JADX INFO: renamed from: W */
    public final Network f54180W;

    /* JADX INFO: renamed from: a */
    public final String f54181a;

    /* JADX INFO: renamed from: b */
    public final String f54182b;

    /* JADX INFO: renamed from: c */
    public final InetAddress f54183c;

    /* JADX INFO: renamed from: d */
    public final String f54184d;

    /* JADX INFO: renamed from: e */
    public final String f54185e;

    /* JADX INFO: renamed from: f */
    public final String f54186f;

    /* JADX INFO: renamed from: g */
    public final int f54187g;

    /* JADX INFO: renamed from: h */
    public final List f54188h;

    /* JADX INFO: renamed from: j */
    public final C18723D f54189j;

    /* JADX INFO: renamed from: k */
    public final int f54190k;

    /* JADX INFO: renamed from: l */
    public final String f54191l;

    /* JADX INFO: renamed from: x */
    public final String f54192x;

    /* JADX INFO: renamed from: y */
    public final int f54193y;

    public CastDevice(String str, String str2, String str3, String str4, String str5, int i10, ArrayList arrayList, int i11, int i12, String str6, String str7, int i13, String str8, byte[] bArr, String str9, boolean z10, C18734d c18734d, Integer num, Boolean bool, Network network) {
        this.f54181a = str == null ? "" : str;
        str2 = str2 == null ? "" : str2;
        this.f54182b = str2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f54183c = InetAddress.getByName(str2);
            } catch (UnknownHostException e10) {
                new StringBuilder(String.valueOf(this.f54182b).length() + 48 + String.valueOf(e10.getMessage()).length());
            }
        }
        this.f54184d = str3 == null ? "" : str3;
        this.f54185e = str4 == null ? "" : str4;
        this.f54186f = str5 == null ? "" : str5;
        this.f54187g = i10;
        this.f54188h = arrayList == null ? new ArrayList() : arrayList;
        this.f54190k = i12;
        this.f54191l = str6 == null ? "" : str6;
        this.f54192x = str7;
        this.f54193y = i13;
        this.f54173H = str8;
        this.f54174L = bArr;
        this.f54175M = str9;
        this.f54176Q = z10;
        this.f54177T = c18734d;
        this.f54178U = num;
        this.f54179V = bool;
        this.f54180W = network;
        this.f54189j = new C18723D(i11);
    }

    /* JADX INFO: renamed from: a0 */
    public static CastDevice m20333a0(Bundle bundle) {
        ClassLoader classLoader;
        if (bundle == null || (classLoader = CastDevice.class.getClassLoader()) == null) {
            return null;
        }
        bundle.setClassLoader(classLoader);
        return (CastDevice) bundle.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    /* JADX INFO: renamed from: b0 */
    public final C18734d m20334b0() {
        C18734d c18734d = this.f54177T;
        return (c18734d == null && this.f54189j.m24843c()) ? new C18734d(1, false, false, null, null, null, null, null, false, false) : c18734d;
    }

    /* JADX INFO: renamed from: d0 */
    public final int m20335d0() {
        C18723D c18723d = this.f54189j;
        if (c18723d.m24841a(64)) {
            return 4;
        }
        if (c18723d.m24842b()) {
            return 3;
        }
        if (c18723d.m24843c()) {
            return 5;
        }
        return c18723d.m24841a(1) ? 2 : 1;
    }

    public final boolean equals(Object obj) {
        int i10;
        int i11;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CastDevice)) {
            return false;
        }
        CastDevice castDevice = (CastDevice) obj;
        String str = this.f54181a;
        if (str == null) {
            return castDevice.f54181a == null;
        }
        if (C18731a.m24853d(str, castDevice.f54181a) && C18731a.m24853d(this.f54183c, castDevice.f54183c) && C18731a.m24853d(this.f54185e, castDevice.f54185e) && C18731a.m24853d(this.f54184d, castDevice.f54184d)) {
            String str2 = this.f54186f;
            String str3 = castDevice.f54186f;
            if (C18731a.m24853d(str2, str3) && (i11 = this.f54187g) == (i10 = castDevice.f54187g) && C18731a.m24853d(this.f54188h, castDevice.f54188h) && this.f54189j.f60283a == castDevice.f54189j.f60283a && this.f54190k == castDevice.f54190k && C18731a.m24853d(this.f54191l, castDevice.f54191l) && C18731a.m24853d(Integer.valueOf(this.f54193y), Integer.valueOf(castDevice.f54193y)) && C18731a.m24853d(this.f54173H, castDevice.f54173H) && C18731a.m24853d(this.f54192x, castDevice.f54192x) && C18731a.m24853d(str2, str3) && i11 == i10) {
                byte[] bArr = castDevice.f54174L;
                byte[] bArr2 = this.f54174L;
                if (((bArr2 == null && bArr == null) || Arrays.equals(bArr2, bArr)) && C18731a.m24853d(this.f54175M, castDevice.f54175M) && this.f54176Q == castDevice.f54176Q && C18731a.m24853d(m20334b0(), castDevice.m20334b0())) {
                    if (C18731a.m24853d(Boolean.valueOf(m20336f0()), Boolean.valueOf(castDevice.m20336f0() && C18731a.m24853d(this.f54180W, castDevice.f54180W)))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m20336f0() {
        Boolean bool = this.f54179V;
        if (bool != null) {
            return bool.booleanValue();
        }
        int i10 = this.f54190k;
        return i10 != -1 && (i10 & 2) > 0;
    }

    public final int hashCode() {
        String str = this.f54181a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        String strConcat;
        C18723D c18723d = this.f54189j;
        if (c18723d.m24841a(64)) {
            strConcat = "[dynamic group]";
        } else if (c18723d.m24842b()) {
            strConcat = "[static group]";
        } else {
            strConcat = c18723d.m24843c() ? "[speaker pair]" : "";
        }
        if (c18723d.m24841a(262144)) {
            strConcat = strConcat.concat("[cast connect]");
        }
        Locale locale = Locale.ROOT;
        Pattern pattern = C18731a.f60326a;
        String str = this.f54184d;
        if (!TextUtils.isEmpty(str)) {
            int length = str.length();
            if (length <= 2) {
                str = length == 2 ? "xx" : "x";
            } else {
                str = String.format(locale, "%c%d%c", Character.valueOf(str.charAt(0)), Integer.valueOf(length - 2), Character.valueOf(str.charAt(length - 1)));
            }
        }
        return C1365k.m2299c(C1787a.m3022h("\"", str, "\" ("), this.f54181a, ") ", strConcat);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f54181a);
        C17167h0.m21491s(parcel, 3, this.f54182b);
        C17167h0.m21491s(parcel, 4, this.f54184d);
        C17167h0.m21491s(parcel, 5, this.f54185e);
        C17167h0.m21491s(parcel, 6, this.f54186f);
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeInt(this.f54187g);
        C17167h0.m21494v(parcel, 8, Collections.unmodifiableList(this.f54188h));
        int i11 = this.f54189j.f60283a;
        C17167h0.m21495w(parcel, 9, 4);
        parcel.writeInt(i11);
        C17167h0.m21495w(parcel, 10, 4);
        parcel.writeInt(this.f54190k);
        C17167h0.m21491s(parcel, 11, this.f54191l);
        C17167h0.m21491s(parcel, 12, this.f54192x);
        C17167h0.m21495w(parcel, 13, 4);
        parcel.writeInt(this.f54193y);
        C17167h0.m21491s(parcel, 14, this.f54173H);
        C17167h0.m21484l(parcel, 15, this.f54174L);
        C17167h0.m21491s(parcel, 16, this.f54175M);
        C17167h0.m21495w(parcel, 17, 4);
        parcel.writeInt(this.f54176Q ? 1 : 0);
        C17167h0.m21490r(parcel, 18, m20334b0(), i10);
        C17167h0.m21488p(parcel, 19, this.f54178U);
        C17167h0.m21482j(parcel, 20, Boolean.valueOf(m20336f0()));
        C17167h0.m21490r(parcel, 21, this.f54180W, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
