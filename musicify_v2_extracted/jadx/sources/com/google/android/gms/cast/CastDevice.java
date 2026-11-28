package com.google.android.gms.cast;

import F9.k;
import H.C1151a;
import android.net.Network;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import p038be.l0;
import p146ge.C4992a;
import p146ge.C4995d;
import p146ge.D;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CastDevice extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new l0();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final String f52741H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final byte[] f52742L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final String f52743M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f52744Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C4995d f52745T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Integer f52746U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Boolean f52747V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Network f52748W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f52750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetAddress f52751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f52755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f52756h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final D f52757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f52758k;
    public final String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f52759x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f52760y;

    public CastDevice(String str, String str2, String str3, String str4, String str5, int i10, ArrayList arrayList, int i11, int i12, String str6, String str7, int i13, String str8, byte[] bArr, String str9, boolean z10, C4995d c4995d, Integer num, Boolean bool, Network network) {
        this.f52749a = str == null ? "" : str;
        str2 = str2 == null ? "" : str2;
        this.f52750b = str2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f52751c = InetAddress.getByName(str2);
            } catch (UnknownHostException e10) {
                new StringBuilder(String.valueOf(this.f52750b).length() + 48 + String.valueOf(e10.getMessage()).length());
            }
        }
        this.f52752d = str3 == null ? "" : str3;
        this.f52753e = str4 == null ? "" : str4;
        this.f52754f = str5 == null ? "" : str5;
        this.f52755g = i10;
        this.f52756h = arrayList == null ? new ArrayList() : arrayList;
        this.f52758k = i12;
        this.l = str6 == null ? "" : str6;
        this.f52759x = str7;
        this.f52760y = i13;
        this.f52741H = str8;
        this.f52742L = bArr;
        this.f52743M = str9;
        this.f52744Q = z10;
        this.f52745T = c4995d;
        this.f52746U = num;
        this.f52747V = bool;
        this.f52748W = network;
        this.f52757j = new D(i11);
    }

    public static CastDevice a0(Bundle bundle) {
        ClassLoader classLoader;
        if (bundle == null || (classLoader = CastDevice.class.getClassLoader()) == null) {
            return null;
        }
        bundle.setClassLoader(classLoader);
        return (CastDevice) bundle.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    public final C4995d b0() {
        C4995d c4995d = this.f52745T;
        return (c4995d == null && this.f52757j.c()) ? new C4995d(1, false, false, null, null, null, null, null, false, false) : c4995d;
    }

    public final int d0() {
        D d10 = this.f52757j;
        if (d10.a(64)) {
            return 4;
        }
        if (d10.b()) {
            return 3;
        }
        if (d10.c()) {
            return 5;
        }
        return d10.a(1) ? 2 : 1;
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
        String str = this.f52749a;
        if (str == null) {
            return castDevice.f52749a == null;
        }
        if (C4992a.d(str, castDevice.f52749a) && C4992a.d(this.f52751c, castDevice.f52751c) && C4992a.d(this.f52753e, castDevice.f52753e) && C4992a.d(this.f52752d, castDevice.f52752d)) {
            String str2 = this.f52754f;
            String str3 = castDevice.f52754f;
            if (C4992a.d(str2, str3) && (i11 = this.f52755g) == (i10 = castDevice.f52755g) && C4992a.d(this.f52756h, castDevice.f52756h) && this.f52757j.f58725a == castDevice.f52757j.f58725a && this.f52758k == castDevice.f52758k && C4992a.d(this.l, castDevice.l) && C4992a.d(Integer.valueOf(this.f52760y), Integer.valueOf(castDevice.f52760y)) && C4992a.d(this.f52741H, castDevice.f52741H) && C4992a.d(this.f52759x, castDevice.f52759x) && C4992a.d(str2, str3) && i11 == i10) {
                byte[] bArr = castDevice.f52742L;
                byte[] bArr2 = this.f52742L;
                if (((bArr2 == null && bArr == null) || Arrays.equals(bArr2, bArr)) && C4992a.d(this.f52743M, castDevice.f52743M) && this.f52744Q == castDevice.f52744Q && C4992a.d(b0(), castDevice.b0())) {
                    if (C4992a.d(Boolean.valueOf(f0()), Boolean.valueOf(castDevice.f0() && C4992a.d(this.f52748W, castDevice.f52748W)))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean f0() {
        Boolean bool = this.f52747V;
        if (bool != null) {
            return bool.booleanValue();
        }
        int i10 = this.f52758k;
        return i10 != -1 && (i10 & 2) > 0;
    }

    public final int hashCode() {
        String str = this.f52749a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        String strConcat;
        D d10 = this.f52757j;
        if (d10.a(64)) {
            strConcat = "[dynamic group]";
        } else if (d10.b()) {
            strConcat = "[static group]";
        } else {
            strConcat = d10.c() ? "[speaker pair]" : "";
        }
        if (d10.a(262144)) {
            strConcat = strConcat.concat("[cast connect]");
        }
        Locale locale = Locale.ROOT;
        Pattern pattern = C4992a.f58768a;
        String str = this.f52752d;
        if (!TextUtils.isEmpty(str)) {
            int length = str.length();
            if (length <= 2) {
                str = length == 2 ? "xx" : "x";
            } else {
                str = String.format(locale, "%c%d%c", Character.valueOf(str.charAt(0)), Integer.valueOf(length - 2), Character.valueOf(str.charAt(length - 1)));
            }
        }
        return k.c(C1151a.h("\"", str, "\" ("), this.f52749a, ") ", strConcat);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f52749a);
        C4609h0.s(parcel, 3, this.f52750b);
        C4609h0.s(parcel, 4, this.f52752d);
        C4609h0.s(parcel, 5, this.f52753e);
        C4609h0.s(parcel, 6, this.f52754f);
        C4609h0.w(parcel, 7, 4);
        parcel.writeInt(this.f52755g);
        C4609h0.v(parcel, 8, Collections.unmodifiableList(this.f52756h));
        int i11 = this.f52757j.f58725a;
        C4609h0.w(parcel, 9, 4);
        parcel.writeInt(i11);
        C4609h0.w(parcel, 10, 4);
        parcel.writeInt(this.f52758k);
        C4609h0.s(parcel, 11, this.l);
        C4609h0.s(parcel, 12, this.f52759x);
        C4609h0.w(parcel, 13, 4);
        parcel.writeInt(this.f52760y);
        C4609h0.s(parcel, 14, this.f52741H);
        C4609h0.l(parcel, 15, this.f52742L);
        C4609h0.s(parcel, 16, this.f52743M);
        C4609h0.w(parcel, 17, 4);
        parcel.writeInt(this.f52744Q ? 1 : 0);
        C4609h0.r(parcel, 18, b0(), i10);
        C4609h0.p(parcel, 19, this.f52746U);
        C4609h0.j(parcel, 20, Boolean.valueOf(f0()));
        C4609h0.r(parcel, 21, this.f52748W, i10);
        C4609h0.y(parcel, iX);
    }
}
