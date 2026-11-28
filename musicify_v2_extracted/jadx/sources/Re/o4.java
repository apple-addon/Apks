package Re;

import A1.C0939c;
import A1.C0940d;
import J3.C1344j;
import J3.C1358q;
import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;
import com.google.firebase.messaging.Constants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import p206je.C5159f;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o4 extends AbstractC2002x1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f18042j = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f18043k = {"_err"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SecureRandom f18044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f18045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z4.a.C0313a f18047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f18048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f18049h;

    public o4(R0 r10) {
        super(r10);
        this.f18049h = null;
        this.f18045d = new AtomicLong(0L);
    }

    public static void A(n4 n4Var, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        d0(i10, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        n4Var.p(str, "_err", bundle);
    }

    public static void B(Bundle bundle, int i10, String str, Object obj) {
        if (d0(i10, bundle)) {
            bundle.putString("_ev", x(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static boolean R(Context context) {
        ActivityInfo receiverInfo;
        C5538m.h(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean S(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static boolean T(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean V(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            C5538m.h(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty || !zIsEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static boolean W(String str, String[] strArr) {
        C5538m.h(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] Y(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList<Bundle> c0(List<C1926i> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (C1926i c1926i : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", c1926i.f17866a);
            bundle.putString(TtmlNode.ATTR_TTS_ORIGIN, c1926i.f17867b);
            bundle.putLong("creation_timestamp", c1926i.f17869d);
            bundle.putString("name", c1926i.f17868c.f17890b);
            Object objA = c1926i.f17868c.a();
            C5538m.h(objA);
            B3.h.t(bundle, objA);
            bundle.putBoolean("active", c1926i.f17870e);
            String str = c1926i.f17871f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            G g10 = c1926i.f17872g;
            if (g10 != null) {
                bundle.putString("timed_out_event_name", g10.f17259a);
                F f10 = g10.f17260b;
                if (f10 != null) {
                    bundle.putBundle("timed_out_event_params", f10.b0());
                }
            }
            bundle.putLong("trigger_timeout", c1926i.f17873h);
            G g11 = c1926i.f17874j;
            if (g11 != null) {
                bundle.putString("triggered_event_name", g11.f17259a);
                F f11 = g11.f17260b;
                if (f11 != null) {
                    bundle.putBundle("triggered_event_params", f11.b0());
                }
            }
            bundle.putLong("triggered_timestamp", c1926i.f17868c.f17891c);
            bundle.putLong("time_to_live", c1926i.f17875k);
            G g12 = c1926i.l;
            if (g12 != null) {
                bundle.putString("expired_event_name", g12.f17259a);
                F f12 = g12.f17260b;
                if (f12 != null) {
                    bundle.putBundle("expired_event_params", f12.b0());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean d0(int i10, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    public static boolean e0(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean j0(String str) {
        String strA = I.f17393p0.a(null);
        return strA.equals("*") || Arrays.asList(strA.split(",")).contains(str);
    }

    public static boolean m0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static boolean o0(String str) {
        C5538m.e(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static long p(F f10) {
        long length = 0;
        if (f10 == null) {
            return 0L;
        }
        Bundle bundle = f10.f17241a;
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            Object obj = bundle.get(it.next());
            if (obj instanceof Parcelable[]) {
                length += (long) ((Parcelable[]) obj).length;
            }
        }
        return length;
    }

    public static int p0(String str) {
        if ("_ldl".equals(str)) {
            return com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return "_lgclid".equals(str) ? 100 : 36;
    }

    public static long q(byte[] bArr) {
        C5538m.h(bArr);
        if (bArr.length <= 0) {
            throw new IllegalStateException();
        }
        int i10 = 0;
        long j10 = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j10 += (((long) bArr[length]) & 255) << i10;
            i10 += 8;
        }
        return j10;
    }

    public static MessageDigest u0() {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static Bundle v(List<i4> list) {
        Bundle bundle = new Bundle();
        if (list != null) {
            for (i4 i4Var : list) {
                String str = i4Var.f17893e;
                String str2 = i4Var.f17890b;
                if (str != null) {
                    bundle.putString(str2, str);
                } else {
                    Long l = i4Var.f17892d;
                    if (l != null) {
                        bundle.putLong(str2, l.longValue());
                    } else {
                        Double d10 = i4Var.f17895g;
                        if (d10 != null) {
                            bundle.putDouble(str2, d10.doubleValue());
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static String x(int i10, String str, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (z10) {
            return A.c.d(str.substring(0, str.offsetByCodePoints(0, i10)), "...");
        }
        return null;
    }

    public static void z(D2 d10, Bundle bundle, boolean z10) {
        if (bundle == null || d10 == null || (bundle.containsKey("_sc") && !z10)) {
            if (bundle != null && d10 == null && z10) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = d10.f17225a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = d10.f17226b;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", d10.f17227c);
    }

    public final void C(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17994j.a(Long.valueOf(j11), "Params already contained engagement");
        }
        bundle.putLong("_et", j10 + j11);
    }

    public final void D(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                e().E(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void E(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            j().l.c("Not putting event parameter. Invalid value type. name, type", this.f18141a.f17603y.f(str), simpleName);
        }
    }

    public final void F(InterfaceC4665p0 interfaceC4665p0, int i10) {
        try {
            interfaceC4665p0.o(F9.f.b(i10, "r"));
        } catch (RemoteException e10) {
            C1947m0 c1947m0 = this.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Error returning int value to wrapper");
        }
    }

    public final void G(InterfaceC4665p0 interfaceC4665p0, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            interfaceC4665p0.o(bundle);
        } catch (RemoteException e10) {
            C1947m0 c1947m0 = this.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Error returning long value to wrapper");
        }
    }

    public final void H(InterfaceC4665p0 interfaceC4665p0, Bundle bundle) {
        try {
            interfaceC4665p0.o(bundle);
        } catch (RemoteException e10) {
            C1947m0 c1947m0 = this.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Error returning bundle value to wrapper");
        }
    }

    public final void I(InterfaceC4665p0 interfaceC4665p0, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            interfaceC4665p0.o(bundle);
        } catch (RemoteException e10) {
            C1947m0 c1947m0 = this.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Error returning bundle list to wrapper");
        }
    }

    public final void J(InterfaceC4665p0 interfaceC4665p0, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z10);
        try {
            interfaceC4665p0.o(bundle);
        } catch (RemoteException e10) {
            C1947m0 c1947m0 = this.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Error returning boolean value to wrapper");
        }
    }

    public final void K(InterfaceC4665p0 interfaceC4665p0, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            interfaceC4665p0.o(bundle);
        } catch (RemoteException e10) {
            C1947m0 c1947m0 = this.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Error returning byte array to wrapper");
        }
    }

    public final void L(String str, double d10) {
        R0 r10 = this.f18141a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean zCommit = false;
        try {
            SharedPreferences.Editor editorEdit = r10.f17583a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d10));
            zCommit = editorEdit.commit();
        } catch (RuntimeException e10) {
            j().f17991f.a(e10, "Failed to persist Deferred Deep Link. exception");
        }
        if (zCommit) {
            Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
            Context context = r10.f17583a;
            if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        }
    }

    public final void M(String str, InterfaceC4665p0 interfaceC4665p0) {
        try {
            interfaceC4665p0.o(F9.g.d("r", str));
        } catch (RemoteException e10) {
            C1947m0 c1947m0 = this.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Error returning string value to wrapper");
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    public final void N(String str, String str2, Bundle bundle, List list, boolean z10) {
        int i10;
        int i11;
        int iO;
        if (bundle == null) {
            return;
        }
        R0 r10 = this.f18141a;
        int i12 = r10.f17595g.e().Z(231100000) ? 35 : 0;
        int i13 = 0;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str3)) {
                i10 = 14;
                if (z10) {
                    i11 = 0;
                } else if (!i0("event param", str3)) {
                    i11 = 3;
                } else if (!X("event param", null, null, str3)) {
                    i11 = 14;
                } else if (Q(40, "event param", str3)) {
                    i11 = 0;
                } else {
                    i11 = 3;
                }
                if (i11 != 0) {
                    i10 = i11;
                } else if (!f0("event param", str3)) {
                    i10 = 3;
                } else if (X("event param", null, null, str3)) {
                    if (Q(40, "event param", str3)) {
                        i10 = 0;
                    } else {
                        i10 = 3;
                    }
                }
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                B(bundle, i10, str3, i10 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (T(bundle.get(str3))) {
                    j().l.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    iO = 22;
                } else {
                    iO = o(str, str3, bundle.get(str3), bundle, list, z10, false);
                }
                if (iO != 0 && !"_ev".equals(str3)) {
                    B(bundle, iO, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (o0(str3) && !W(str3, B1.f17188e)) {
                    i13++;
                    boolean Z10 = Z(231100000);
                    C1912f0 c1912f0 = r10.f17603y;
                    if (!Z10) {
                        j().f17993h.c("Item array not supported on client's version of Google Play Services (Android Only)", c1912f0.c(str), c1912f0.b(bundle));
                        d0(23, bundle);
                        bundle.remove(str3);
                    } else if (i13 > i12) {
                        j().f17993h.c(C1358q.d(i12, "Item can't contain more than ", " item-scoped custom params"), c1912f0.c(str), c1912f0.b(bundle));
                        d0(28, bundle);
                        bundle.remove(str3);
                    }
                }
            }
        }
    }

    public final void O(Parcelable[] parcelableArr, int i10) {
        C5538m.h(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i11 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (o0(str) && !W(str, B1.f17188e) && (i11 = i11 + 1) > i10) {
                    C1947m0 c1947m0J = j();
                    String strD = C1358q.d(i10, "Param can't contain more than ", " item-scoped custom parameters");
                    R0 r10 = this.f18141a;
                    c1947m0J.f17993h.c(strD, r10.f17603y.f(str), r10.f17603y.b(bundle));
                    d0(28, bundle);
                    bundle.remove(str);
                }
            }
        }
    }

    public final boolean P(int i10, Object obj, String str, String str2) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        if (strValueOf.codePointCount(0, strValueOf.length()) > i10) {
            C1947m0 c1947m0J = j();
            c1947m0J.l.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
            return false;
        }
        return true;
    }

    public final boolean Q(int i10, String str, String str2) {
        if (str2 == null) {
            j().f17993h.a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        C1947m0 c1947m0J = j();
        c1947m0J.f17993h.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    public final boolean U(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        R0 r10 = this.f18141a;
        if (!zIsEmpty) {
            C5538m.h(str);
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (TextUtils.isEmpty(r10.f17585b)) {
                C1947m0 c1947m0J = j();
                c1947m0J.f17993h.a(C1947m0.m(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
                return false;
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                C5538m.h(str2);
                if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                    return true;
                }
                C1947m0 c1947m0J2 = j();
                c1947m0J2.f17993h.a(C1947m0.m(str2), "Invalid admob_app_id. Analytics disabled.");
                return false;
            }
            if (TextUtils.isEmpty(r10.f17585b)) {
                j().f17993h.b("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
        }
        return false;
    }

    public final boolean X(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            j().f17993h.a(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr3 = f18042j;
        for (int i10 = 0; i10 < 3; i10++) {
            if (str2.startsWith(strArr3[i10])) {
                j().f17993h.c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !W(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && W(str2, strArr2)) {
            return true;
        }
        j().f17993h.c("Name is reserved. Type, name", str, str2);
        return false;
    }

    public final boolean Z(int i10) {
        Boolean bool = this.f18141a.s().f17448e;
        if (n0() < i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int a0(String str) {
        if (!f0("user property", str)) {
            return 6;
        }
        if (X("user property", F1.f17244b, null, str)) {
            return !Q(24, "user property", str) ? 6 : 0;
        }
        return 15;
    }

    public final Object b0(Object obj, String str) {
        boolean zEquals = "_ev".equals(str);
        int iMax = 500;
        R0 r10 = this.f18141a;
        if (zEquals) {
            r10.f17595g.getClass();
            return w(Math.max(500, 256), obj, true, true);
        }
        if (m0(str)) {
            r10.f17595g.getClass();
            iMax = Math.max(500, 256);
        } else {
            r10.f17595g.getClass();
        }
        return w(iMax, obj, false, true);
    }

    public final boolean f0(String str, String str2) {
        if (str2 == null) {
            j().f17993h.a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            j().f17993h.a(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            j().f17993h.c("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                j().f17993h.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final Object g0(Object obj, String str) {
        return "_ldl".equals(str) ? w(p0(str), obj, true, false) : w(p0(str), obj, false, false);
    }

    public final boolean h0(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoB = p423ue.c.a(context).b(64, str);
            if (packageInfoB == null || (signatureArr = packageInfoB.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            j().f17991f.a(e10, "Package name not found");
            return true;
        } catch (CertificateException e11) {
            j().f17991f.a(e11, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean i0(String str, String str2) {
        if (str2 == null) {
            j().f17993h.a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            j().f17993h.a(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            j().f17993h.c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                j().f17993h.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean k0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f18141a.f17595g.i("debug.firebase.analytics.app").equals(str);
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
        return true;
    }

    public final boolean l0(String str) {
        g();
        if (p423ue.c.a(this.f18141a.f17583a).f76877a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        j().f17997y.a(str, "Permission not granted");
        return false;
    }

    public final int m(Object obj, String str) {
        return "_ldl".equals(str) ? P(p0(str), obj, "user property referrer", str) : P(p0(str), obj, "user property", str) ? 0 : 7;
    }

    public final int n(String str) {
        if (!f0("event", str)) {
            return 2;
        }
        if (X("event", D1.f17220b, D1.f17221c, str)) {
            return !Q(40, "event", str) ? 2 : 0;
        }
        return 13;
    }

    public final int n0() {
        if (this.f18049h == null) {
            C5159f c5159f = C5159f.f61155b;
            Context context = this.f18141a.f17583a;
            c5159f.getClass();
            AtomicBoolean atomicBoolean = p206je.i.f61157a;
            int i10 = 0;
            try {
                i10 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            this.f18049h = Integer.valueOf(i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        }
        return this.f18049h.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    public final int o(String str, String str2, Object obj, Bundle bundle, List list, boolean z10, boolean z11) {
        int i10;
        int size;
        g();
        boolean zT = T(obj);
        R0 r10 = this.f18141a;
        int i11 = 0;
        if (!zT) {
            i10 = 0;
        } else {
            if (!z11) {
                return 21;
            }
            if (!W(str2, B1.f17187d)) {
                return 20;
            }
            K2 k2D = C1344j.d(r10);
            if (k2D.y() && k2D.e().n0() < 200900) {
                return 25;
            }
            boolean z12 = obj instanceof Parcelable[];
            if (z12) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i10 = 0;
            }
            if (size > 200) {
                j().l.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                if (z12) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i10 = 17;
            } else {
                i10 = 0;
            }
        }
        int iMax = 500;
        if (m0(str) || m0(str2)) {
            r10.f17595g.getClass();
            iMax = Math.max(500, 256);
        } else {
            r10.f17595g.getClass();
        }
        if (!P(iMax, obj, "param", str2)) {
            if (!z11) {
                return 4;
            }
            if (obj instanceof Bundle) {
                N(str, str2, (Bundle) obj, list, z10);
                return i10;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        j().l.c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
                        return 4;
                    }
                    N(str, str2, (Bundle) parcelable, list, z10);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    int i12 = i11 + 1;
                    if (!(obj2 instanceof Bundle)) {
                        j().l.c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str2);
                        return 4;
                    }
                    N(str, str2, (Bundle) obj2, list, z10);
                    i11 = i12;
                }
            }
        }
        return i10;
    }

    public final long q0() {
        long j10;
        Integer num;
        g();
        if (!j0(this.f18141a.o().p())) {
            return 0L;
        }
        boolean zBooleanValue = false;
        Integer num2 = null;
        if (SdkExtensions.getExtensionVersion(30) < 4) {
            j10 = 8;
        } else {
            j10 = (SdkExtensions.getExtensionVersion(30) > 3 ? SdkExtensions.getExtensionVersion(1000000) : 0) < I.f17376j0.a(null).intValue() ? 16L : 0L;
        }
        if (!l0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j10 |= 2;
        }
        if (j10 == 0) {
            if (this.f18048g != null) {
                zBooleanValue = this.f18048g.booleanValue();
            } else {
                Z4.a aVarS0 = s0();
                if (aVarS0 != null) {
                    try {
                        num = aVarS0.a().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() == 1) {
                                    zBooleanValue = true;
                                }
                            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e10) {
                                e = e10;
                                num2 = num;
                                j().f17994j.a(e, "Measurement manager api exception");
                                this.f18048g = Boolean.FALSE;
                                num = num2;
                            }
                        }
                        this.f18048g = Boolean.valueOf(zBooleanValue);
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e11) {
                        e = e11;
                    }
                    j().f17987H.a(num, "Measurement manager api status result");
                    zBooleanValue = this.f18048g.booleanValue();
                }
            }
            if (!zBooleanValue) {
                j10 |= 64;
            }
        }
        if (j10 == 0) {
            return 1L;
        }
        return j10;
    }

    public final G r(String str, Bundle bundle, String str2, long j10, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (n(str) != 0) {
            j().f17991f.a(this.f18141a.f17603y.g(str), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleU = u(str, bundle2, Collections.singletonList("_o"), true);
        if (z10) {
            bundleU = t(bundleU);
        }
        C5538m.h(bundleU);
        return new G(str, new F(bundleU), str2, j10);
    }

    public final long r0() {
        long andIncrement;
        long j10;
        if (this.f18045d.get() != 0) {
            synchronized (this.f18045d) {
                this.f18045d.compareAndSet(-1L, 1L);
                andIncrement = this.f18045d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.f18045d) {
            long jNanoTime = System.nanoTime();
            this.f18141a.f17572H.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i10 = this.f18046e + 1;
            this.f18046e = i10;
            j10 = jNextLong + ((long) i10);
        }
        return j10;
    }

    public final Bundle s(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = uri.getQueryParameter("gbraid");
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString(Constants.ScionAnalytics.PARAM_CAMPAIGN, queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString(Constants.ScionAnalytics.PARAM_MEDIUM, queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("sfmc_id", queryParameter9);
            }
            return bundle;
        } catch (UnsupportedOperationException e10) {
            j().f17994j.a(e10, "Install referrer url isn't a hierarchical URI");
            return null;
        }
    }

    public final Z4.a s0() {
        p007a5.c eVar;
        Object objInvoke;
        if (this.f18047f == null) {
            Context context = this.f18141a.f17583a;
            kotlin.jvm.internal.l.g(context, "context");
            int i10 = Build.VERSION.SDK_INT;
            X4.b bVar = X4.b.f25786a;
            if (i10 >= 33) {
                bVar.a();
            }
            if ((i10 >= 33 ? bVar.a() : 0) >= 5) {
                Object systemService = context.getSystemService((Class<Object>) C0939c.e());
                kotlin.jvm.internal.l.f(systemService, "context.getSystemService…ementManager::class.java)");
                eVar = new p007a5.e(C0940d.b(systemService));
            } else {
                X4.a aVar = X4.a.f25785a;
                if (((i10 == 31 || i10 == 32) ? aVar.a() : 0) >= 9) {
                    try {
                        objInvoke = new p007a5.b(context).invoke(context);
                    } catch (NoClassDefFoundError unused) {
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 == 31 || i11 == 32) {
                            aVar.a();
                        }
                        objInvoke = null;
                    }
                    eVar = (p007a5.c) objInvoke;
                } else {
                    eVar = null;
                }
            }
            this.f18047f = eVar != null ? new Z4.a.C0313a(eVar) : null;
        }
        return this.f18047f;
    }

    public final Bundle t(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objB0 = b0(bundle.get(str), str);
                if (objB0 == null) {
                    C1947m0 c1947m0J = j();
                    c1947m0J.l.a(this.f18141a.f17603y.f(str), "Param value can't be null");
                } else {
                    E(bundle2, str, objB0);
                }
            }
        }
        return bundle2;
    }

    public final String t0() {
        byte[] bArr = new byte[16];
        v0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    public final Bundle u(String str, Bundle bundle, List list, boolean z10) {
        int i10;
        int i11;
        o4 o4Var = this;
        boolean zW = W(str, D1.f17223e);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        R0 r10 = o4Var.f18141a;
        int i12 = r10.f17595g.e().Z(201500000) ? 100 : 25;
        int i13 = 0;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str2)) {
                int i14 = 14;
                if (z10) {
                    i10 = 0;
                } else if (!o4Var.i0("event param", str2)) {
                    i10 = 3;
                } else if (!o4Var.X("event param", null, null, str2)) {
                    i10 = 14;
                } else if (o4Var.Q(40, "event param", str2)) {
                    i10 = 0;
                } else {
                    i10 = 3;
                }
                if (i10 == 0) {
                    if (!o4Var.f0("event param", str2)) {
                        i14 = 3;
                    } else if (o4Var.X("event param", null, null, str2)) {
                        if (o4Var.Q(40, "event param", str2)) {
                            i14 = 0;
                        } else {
                            i14 = 3;
                        }
                    }
                    i11 = i14;
                } else {
                    i11 = i10;
                }
            } else {
                i11 = 0;
            }
            if (i11 != 0) {
                B(bundle2, i11, str2, i11 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int iO = o4Var.o(str, str2, bundle.get(str2), bundle2, list, z10, zW);
                if (iO == 17) {
                    B(bundle2, iO, str2, Boolean.FALSE);
                } else if (iO != 0 && !"_ev".equals(str2)) {
                    B(bundle2, iO, iO == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (o0(str2) && (i13 = i13 + 1) > i12) {
                    String strD = C1358q.d(i12, "Event can't contain more than ", " params");
                    C1947m0 c1947m0J = j();
                    C1912f0 c1912f0 = r10.f17603y;
                    c1947m0J.f17993h.c(strD, c1912f0.c(str), c1912f0.b(bundle));
                    d0(5, bundle2);
                    bundle2.remove(str2);
                }
            }
            o4Var = this;
        }
        return bundle2;
    }

    public final SecureRandom v0() {
        g();
        if (this.f18044c == null) {
            this.f18044c = new SecureRandom();
        }
        return this.f18044c;
    }

    public final Object w(int i10, Object obj, boolean z10, boolean z11) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return x(i10, String.valueOf(obj), z10);
        }
        if (!z11) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleT = t((Bundle) parcelable);
                if (!bundleT.isEmpty()) {
                    arrayList.add(bundleT);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final void y(C1967q0 c1967q0, int i10) {
        int i11 = 0;
        for (String str : new TreeSet(c1967q0.f18067d.keySet())) {
            if (o0(str) && (i11 = i11 + 1) > i10) {
                String strD = C1358q.d(i10, "Event can't contain more than ", " params");
                C1947m0 c1947m0J = j();
                R0 r10 = this.f18141a;
                String strC = r10.f17603y.c(c1967q0.f18064a);
                Bundle bundle = c1967q0.f18067d;
                c1947m0J.f17993h.c(strD, strC, r10.f17603y.b(bundle));
                d0(5, bundle);
                bundle.remove(str);
            }
        }
    }
}
