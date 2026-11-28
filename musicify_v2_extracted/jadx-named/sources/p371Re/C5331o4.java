package p371Re;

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
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;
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
import je.C19516f;
import je.C19519i;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import p000A.C0002c;
import p002A1.C0022c;
import p002A1.C0023d;
import p025B3.C0236h;
import p118F9.C1360f;
import p118F9.C1361g;
import p195J3.C2505j;
import p195J3.C2519q;
import p482X4.C7660a;
import p482X4.C7661b;
import p522Z4.AbstractC8213a;
import p544a5.AbstractC8411c;
import p544a5.C8410b;
import p544a5.C8413e;
import p899ue.C23514c;

/* JADX INFO: renamed from: Re.o4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5331o4 extends AbstractC5382x1 {

    /* JADX INFO: renamed from: j */
    public static final String[] f18277j = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: k */
    public static final String[] f18278k = {"_err"};

    /* JADX INFO: renamed from: c */
    public SecureRandom f18279c;

    /* JADX INFO: renamed from: d */
    public final AtomicLong f18280d;

    /* JADX INFO: renamed from: e */
    public int f18281e;

    /* JADX INFO: renamed from: f */
    public AbstractC8213a.a f18282f;

    /* JADX INFO: renamed from: g */
    public Boolean f18283g;

    /* JADX INFO: renamed from: h */
    public Integer f18284h;

    public C5331o4(C5198R0 c5198r0) {
        super(c5198r0);
        this.f18284h = null;
        this.f18280d = new AtomicLong(0L);
    }

    /* JADX INFO: renamed from: A */
    public static void m7871A(InterfaceC5325n4 interfaceC5325n4, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        m7880d0(i10, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        interfaceC5325n4.mo2665p(str, "_err", bundle);
    }

    /* JADX INFO: renamed from: B */
    public static void m7872B(Bundle bundle, int i10, String str, Object obj) {
        if (m7880d0(i10, bundle)) {
            bundle.putString("_ev", m7890x(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public static boolean m7873R(Context context) {
        ActivityInfo receiverInfo;
        C20856m.m27427h(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: S */
    public static boolean m7874S(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    /* JADX INFO: renamed from: T */
    public static boolean m7875T(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    /* JADX INFO: renamed from: V */
    public static boolean m7876V(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            C20856m.m27427h(str);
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

    /* JADX INFO: renamed from: W */
    public static boolean m7877W(String str, String[] strArr) {
        C20856m.m27427h(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public static byte[] m7878Y(Parcelable parcelable) {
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

    /* JADX INFO: renamed from: c0 */
    public static ArrayList<Bundle> m7879c0(List<C5290i> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (C5290i c5290i : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", c5290i.f18097a);
            bundle.putString(TtmlNode.ATTR_TTS_ORIGIN, c5290i.f18098b);
            bundle.putLong("creation_timestamp", c5290i.f18100d);
            bundle.putString("name", c5290i.f18099c.f18122b);
            Object objM7736a = c5290i.f18099c.m7736a();
            C20856m.m27427h(objM7736a);
            C0236h.m499t(bundle, objM7736a);
            bundle.putBoolean("active", c5290i.f18101e);
            String str = c5290i.f18102f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C5143G c5143g = c5290i.f18103g;
            if (c5143g != null) {
                bundle.putString("timed_out_event_name", c5143g.f17479a);
                C5138F c5138f = c5143g.f17480b;
                if (c5138f != null) {
                    bundle.putBundle("timed_out_event_params", c5138f.m7426b0());
                }
            }
            bundle.putLong("trigger_timeout", c5290i.f18104h);
            C5143G c5143g2 = c5290i.f18105j;
            if (c5143g2 != null) {
                bundle.putString("triggered_event_name", c5143g2.f17479a);
                C5138F c5138f2 = c5143g2.f17480b;
                if (c5138f2 != null) {
                    bundle.putBundle("triggered_event_params", c5138f2.m7426b0());
                }
            }
            bundle.putLong("triggered_timestamp", c5290i.f18099c.f18123c);
            bundle.putLong("time_to_live", c5290i.f18106k);
            C5143G c5143g3 = c5290i.f18107l;
            if (c5143g3 != null) {
                bundle.putString("expired_event_name", c5143g3.f17479a);
                C5138F c5138f3 = c5143g3.f17480b;
                if (c5138f3 != null) {
                    bundle.putBundle("expired_event_params", c5138f3.m7426b0());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m7880d0(int i10, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m7881e0(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m7882j0(String str) {
        String strM7600a = C5153I.f17615p0.m7600a(null);
        return strM7600a.equals("*") || Arrays.asList(strM7600a.split(",")).contains(str);
    }

    /* JADX INFO: renamed from: m0 */
    public static boolean m7883m0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m7884o0(String str) {
        C20856m.m27424e(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* JADX INFO: renamed from: p */
    public static long m7885p(C5138F c5138f) {
        long length = 0;
        if (c5138f == null) {
            return 0L;
        }
        Bundle bundle = c5138f.f17460a;
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            Object obj = bundle.get(it.next());
            if (obj instanceof Parcelable[]) {
                length += (long) ((Parcelable[]) obj).length;
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: p0 */
    public static int m7886p0(String str) {
        if ("_ldl".equals(str)) {
            return C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return "_lgclid".equals(str) ? 100 : 36;
    }

    /* JADX INFO: renamed from: q */
    public static long m7887q(byte[] bArr) {
        C20856m.m27427h(bArr);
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

    /* JADX INFO: renamed from: u0 */
    public static MessageDigest m7888u0() {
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

    /* JADX INFO: renamed from: v */
    public static Bundle m7889v(List<C5295i4> list) {
        Bundle bundle = new Bundle();
        if (list != null) {
            for (C5295i4 c5295i4 : list) {
                String str = c5295i4.f18125e;
                String str2 = c5295i4.f18122b;
                if (str != null) {
                    bundle.putString(str2, str);
                } else {
                    Long l = c5295i4.f18124d;
                    if (l != null) {
                        bundle.putLong(str2, l.longValue());
                    } else {
                        Double d10 = c5295i4.f18127g;
                        if (d10 != null) {
                            bundle.putDouble(str2, d10.doubleValue());
                        }
                    }
                }
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: x */
    public static String m7890x(int i10, String str, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (z10) {
            return C0002c.m10d(str.substring(0, str.offsetByCodePoints(0, i10)), "...");
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static void m7891z(C5131D2 c5131d2, Bundle bundle, boolean z10) {
        if (bundle == null || c5131d2 == null || (bundle.containsKey("_sc") && !z10)) {
            if (bundle != null && c5131d2 == null && z10) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = c5131d2.f17444a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = c5131d2.f17445b;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", c5131d2.f17446c);
    }

    /* JADX INFO: renamed from: C */
    public final void m7892C(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18227j.m7867a(Long.valueOf(j11), "Params already contained engagement");
        }
        bundle.putLong("_et", j10 + j11);
    }

    /* JADX INFO: renamed from: D */
    public final void m7893D(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                m7965e().m7894E(bundle, str, bundle2.get(str));
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m7894E(Bundle bundle, String str, Object obj) {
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
            mo7589j().f18229l.m7869c("Not putting event parameter. Invalid value type. name, type", this.f18376a.f17832y.m7734f(str), simpleName);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m7895F(InterfaceC17223p0 interfaceC17223p0, int i10) {
        try {
            interfaceC17223p0.mo21572o(C1360f.m2287b(i10, "r"));
        } catch (RemoteException e10) {
            C5315m0 c5315m0 = this.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Error returning int value to wrapper");
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m7896G(InterfaceC17223p0 interfaceC17223p0, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            interfaceC17223p0.mo21572o(bundle);
        } catch (RemoteException e10) {
            C5315m0 c5315m0 = this.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Error returning long value to wrapper");
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m7897H(InterfaceC17223p0 interfaceC17223p0, Bundle bundle) {
        try {
            interfaceC17223p0.mo21572o(bundle);
        } catch (RemoteException e10) {
            C5315m0 c5315m0 = this.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Error returning bundle value to wrapper");
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m7898I(InterfaceC17223p0 interfaceC17223p0, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            interfaceC17223p0.mo21572o(bundle);
        } catch (RemoteException e10) {
            C5315m0 c5315m0 = this.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Error returning bundle list to wrapper");
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m7899J(InterfaceC17223p0 interfaceC17223p0, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z10);
        try {
            interfaceC17223p0.mo21572o(bundle);
        } catch (RemoteException e10) {
            C5315m0 c5315m0 = this.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Error returning boolean value to wrapper");
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m7900K(InterfaceC17223p0 interfaceC17223p0, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            interfaceC17223p0.mo21572o(bundle);
        } catch (RemoteException e10) {
            C5315m0 c5315m0 = this.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Error returning byte array to wrapper");
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m7901L(String str, double d10) {
        C5198R0 c5198r0 = this.f18376a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean zCommit = false;
        try {
            SharedPreferences.Editor editorEdit = c5198r0.f17811a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d10));
            zCommit = editorEdit.commit();
        } catch (RuntimeException e10) {
            mo7589j().f18224f.m7867a(e10, "Failed to persist Deferred Deep Link. exception");
        }
        if (zCommit) {
            Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
            Context context = c5198r0.f17811a;
            if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m7902M(String str, InterfaceC17223p0 interfaceC17223p0) {
        try {
            interfaceC17223p0.mo21572o(C1361g.m2291d("r", str));
        } catch (RemoteException e10) {
            C5315m0 c5315m0 = this.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Error returning string value to wrapper");
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX INFO: renamed from: N */
    public final void m7903N(String str, String str2, Bundle bundle, List list, boolean z10) {
        int i10;
        int i11;
        int iM7921o;
        if (bundle == null) {
            return;
        }
        C5198R0 c5198r0 = this.f18376a;
        int i12 = c5198r0.f17823g.m7965e().m7909Z(231100000) ? 35 : 0;
        int i13 = 0;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str3)) {
                i10 = 14;
                if (z10) {
                    i11 = 0;
                } else if (!m7915i0("event param", str3)) {
                    i11 = 3;
                } else if (!m7908X("event param", null, null, str3)) {
                    i11 = 14;
                } else if (m7906Q(40, "event param", str3)) {
                    i11 = 0;
                } else {
                    i11 = 3;
                }
                if (i11 != 0) {
                    i10 = i11;
                } else if (!m7912f0("event param", str3)) {
                    i10 = 3;
                } else if (m7908X("event param", null, null, str3)) {
                    if (m7906Q(40, "event param", str3)) {
                        i10 = 0;
                    } else {
                        i10 = 3;
                    }
                }
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                m7872B(bundle, i10, str3, i10 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (m7875T(bundle.get(str3))) {
                    mo7589j().f18229l.m7870d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    iM7921o = 22;
                } else {
                    iM7921o = m7921o(str, str3, bundle.get(str3), bundle, list, z10, false);
                }
                if (iM7921o != 0 && !"_ev".equals(str3)) {
                    m7872B(bundle, iM7921o, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (m7884o0(str3) && !m7877W(str3, C5120B1.f17407e)) {
                    i13++;
                    boolean zM7909Z = m7909Z(231100000);
                    C5273f0 c5273f0 = c5198r0.f17832y;
                    if (!zM7909Z) {
                        mo7589j().f18226h.m7869c("Item array not supported on client's version of Google Play Services (Android Only)", c5273f0.m7732c(str), c5273f0.m7731b(bundle));
                        m7880d0(23, bundle);
                        bundle.remove(str3);
                    } else if (i13 > i12) {
                        mo7589j().f18226h.m7869c(C2519q.m4021d(i12, "Item can't contain more than ", " item-scoped custom params"), c5273f0.m7732c(str), c5273f0.m7731b(bundle));
                        m7880d0(28, bundle);
                        bundle.remove(str3);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m7904O(Parcelable[] parcelableArr, int i10) {
        C20856m.m27427h(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i11 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (m7884o0(str) && !m7877W(str, C5120B1.f17407e) && (i11 = i11 + 1) > i10) {
                    C5315m0 c5315m0Mo7589j = mo7589j();
                    String strM4021d = C2519q.m4021d(i10, "Param can't contain more than ", " item-scoped custom parameters");
                    C5198R0 c5198r0 = this.f18376a;
                    c5315m0Mo7589j.f18226h.m7869c(strM4021d, c5198r0.f17832y.m7734f(str), c5198r0.f17832y.m7731b(bundle));
                    m7880d0(28, bundle);
                    bundle.remove(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m7905P(int i10, Object obj, String str, String str2) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        if (strValueOf.codePointCount(0, strValueOf.length()) > i10) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18229l.m7870d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m7906Q(int i10, String str, String str2) {
        if (str2 == null) {
            mo7589j().f18226h.m7867a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        C5315m0 c5315m0Mo7589j = mo7589j();
        c5315m0Mo7589j.f18226h.m7870d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m7907U(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        C5198R0 c5198r0 = this.f18376a;
        if (!zIsEmpty) {
            C20856m.m27427h(str);
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (TextUtils.isEmpty(c5198r0.f17813b)) {
                C5315m0 c5315m0Mo7589j = mo7589j();
                c5315m0Mo7589j.f18226h.m7867a(C5315m0.m7789m(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
                return false;
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                C20856m.m27427h(str2);
                if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                    return true;
                }
                C5315m0 c5315m0Mo7589j2 = mo7589j();
                c5315m0Mo7589j2.f18226h.m7867a(C5315m0.m7789m(str2), "Invalid admob_app_id. Analytics disabled.");
                return false;
            }
            if (TextUtils.isEmpty(c5198r0.f17813b)) {
                mo7589j().f18226h.m7868b("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m7908X(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            mo7589j().f18226h.m7867a(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr3 = f18277j;
        for (int i10 = 0; i10 < 3; i10++) {
            if (str2.startsWith(strArr3[i10])) {
                mo7589j().f18226h.m7869c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !m7877W(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && m7877W(str2, strArr2)) {
            return true;
        }
        mo7589j().f18226h.m7869c("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m7909Z(int i10) {
        Boolean bool = this.f18376a.m7598s().f17672e;
        if (m7920n0() < i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    public final int m7910a0(String str) {
        if (!m7912f0("user property", str)) {
            return 6;
        }
        if (m7908X("user property", C5140F1.f17463b, null, str)) {
            return !m7906Q(24, "user property", str) ? 6 : 0;
        }
        return 15;
    }

    /* JADX INFO: renamed from: b0 */
    public final Object m7911b0(Object obj, String str) {
        boolean zEquals = "_ev".equals(str);
        int iMax = 500;
        C5198R0 c5198r0 = this.f18376a;
        if (zEquals) {
            c5198r0.f17823g.getClass();
            return m7931w(Math.max(500, 256), obj, true, true);
        }
        if (m7883m0(str)) {
            c5198r0.f17823g.getClass();
            iMax = Math.max(500, 256);
        } else {
            c5198r0.f17823g.getClass();
        }
        return m7931w(iMax, obj, false, true);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m7912f0(String str, String str2) {
        if (str2 == null) {
            mo7589j().f18226h.m7867a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            mo7589j().f18226h.m7867a(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            mo7589j().f18226h.m7869c("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                mo7589j().f18226h.m7869c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: g0 */
    public final Object m7913g0(Object obj, String str) {
        return "_ldl".equals(str) ? m7931w(m7886p0(str), obj, true, false) : m7931w(m7886p0(str), obj, false, false);
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m7914h0(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoM29836b = C23514c.m29838a(context).m29836b(64, str);
            if (packageInfoM29836b == null || (signatureArr = packageInfoM29836b.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            mo7589j().f18224f.m7867a(e10, "Package name not found");
            return true;
        } catch (CertificateException e11) {
            mo7589j().f18224f.m7867a(e11, "Error obtaining certificate");
            return true;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m7915i0(String str, String str2) {
        if (str2 == null) {
            mo7589j().f18226h.m7867a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            mo7589j().f18226h.m7867a(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            mo7589j().f18226h.m7869c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                mo7589j().f18226h.m7869c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m7916k0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f18376a.f17823g.m7738i("debug.firebase.analytics.app").equals(str);
    }

    @Override // p371Re.AbstractC5382x1
    /* JADX INFO: renamed from: l */
    public final boolean mo7410l() {
        return true;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m7917l0(String str) {
        mo7517g();
        if (C23514c.m29838a(this.f18376a.f17811a).f78631a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        mo7589j().f18231y.m7867a(str, "Permission not granted");
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final int m7918m(Object obj, String str) {
        return "_ldl".equals(str) ? m7905P(m7886p0(str), obj, "user property referrer", str) : m7905P(m7886p0(str), obj, "user property", str) ? 0 : 7;
    }

    /* JADX INFO: renamed from: n */
    public final int m7919n(String str) {
        if (!m7912f0("event", str)) {
            return 2;
        }
        if (m7908X("event", C5130D1.f17439b, C5130D1.f17440c, str)) {
            return !m7906Q(40, "event", str) ? 2 : 0;
        }
        return 13;
    }

    /* JADX INFO: renamed from: n0 */
    public final int m7920n0() {
        if (this.f18284h == null) {
            C19516f c19516f = C19516f.f62744b;
            Context context = this.f18376a.f17811a;
            c19516f.getClass();
            AtomicBoolean atomicBoolean = C19519i.f62746a;
            int i10 = 0;
            try {
                i10 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            this.f18284h = Integer.valueOf(i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        }
        return this.f18284h.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX INFO: renamed from: o */
    public final int m7921o(String str, String str2, Object obj, Bundle bundle, List list, boolean z10, boolean z11) {
        int i10;
        int size;
        mo7517g();
        boolean zM7875T = m7875T(obj);
        C5198R0 c5198r0 = this.f18376a;
        int i11 = 0;
        if (!zM7875T) {
            i10 = 0;
        } else {
            if (!z11) {
                return 21;
            }
            if (!m7877W(str2, C5120B1.f17406d)) {
                return 20;
            }
            C5166K2 c5166k2M3998d = C2505j.m3998d(c5198r0);
            if (c5166k2M3998d.m7499y() && c5166k2M3998d.m7965e().m7920n0() < 200900) {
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
                mo7589j().f18229l.m7870d("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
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
        if (m7883m0(str) || m7883m0(str2)) {
            c5198r0.f17823g.getClass();
            iMax = Math.max(500, 256);
        } else {
            c5198r0.f17823g.getClass();
        }
        if (!m7905P(iMax, obj, "param", str2)) {
            if (!z11) {
                return 4;
            }
            if (obj instanceof Bundle) {
                m7903N(str, str2, (Bundle) obj, list, z10);
                return i10;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        mo7589j().f18229l.m7869c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
                        return 4;
                    }
                    m7903N(str, str2, (Bundle) parcelable, list, z10);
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
                        mo7589j().f18229l.m7869c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str2);
                        return 4;
                    }
                    m7903N(str, str2, (Bundle) obj2, list, z10);
                    i11 = i12;
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: q0 */
    public final long m7922q0() {
        long j10;
        Integer num;
        mo7517g();
        if (!m7882j0(this.f18376a.m7594o().m7642p())) {
            return 0L;
        }
        boolean zBooleanValue = false;
        Integer num2 = null;
        if (SdkExtensions.getExtensionVersion(30) < 4) {
            j10 = 8;
        } else {
            j10 = (SdkExtensions.getExtensionVersion(30) > 3 ? SdkExtensions.getExtensionVersion(1000000) : 0) < C5153I.f17597j0.m7600a(null).intValue() ? 16L : 0L;
        }
        if (!m7917l0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j10 |= 2;
        }
        if (j10 == 0) {
            if (this.f18283g != null) {
                zBooleanValue = this.f18283g.booleanValue();
            } else {
                AbstractC8213a abstractC8213aM7926s0 = m7926s0();
                if (abstractC8213aM7926s0 != null) {
                    try {
                        num = abstractC8213aM7926s0.mo10752a().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() == 1) {
                                    zBooleanValue = true;
                                }
                            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e10) {
                                e = e10;
                                num2 = num;
                                mo7589j().f18227j.m7867a(e, "Measurement manager api exception");
                                this.f18283g = Boolean.FALSE;
                                num = num2;
                            }
                        }
                        this.f18283g = Boolean.valueOf(zBooleanValue);
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e11) {
                        e = e11;
                    }
                    mo7589j().f18220H.m7867a(num, "Measurement manager api status result");
                    zBooleanValue = this.f18283g.booleanValue();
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

    /* JADX INFO: renamed from: r */
    public final C5143G m7923r(String str, Bundle bundle, String str2, long j10, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (m7919n(str) != 0) {
            mo7589j().f18224f.m7867a(this.f18376a.f17832y.m7735g(str), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleM7929u = m7929u(str, bundle2, Collections.singletonList("_o"), true);
        if (z10) {
            bundleM7929u = m7927t(bundleM7929u);
        }
        C20856m.m27427h(bundleM7929u);
        return new C5143G(str, new C5138F(bundleM7929u), str2, j10);
    }

    /* JADX INFO: renamed from: r0 */
    public final long m7924r0() {
        long andIncrement;
        long j10;
        if (this.f18280d.get() != 0) {
            synchronized (this.f18280d) {
                this.f18280d.compareAndSet(-1L, 1L);
                andIncrement = this.f18280d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.f18280d) {
            long jNanoTime = System.nanoTime();
            this.f18376a.f17800H.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i10 = this.f18281e + 1;
            this.f18281e = i10;
            j10 = jNextLong + ((long) i10);
        }
        return j10;
    }

    /* JADX INFO: renamed from: s */
    public final Bundle m7925s(Uri uri) {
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
            mo7589j().f18227j.m7867a(e10, "Install referrer url isn't a hierarchical URI");
            return null;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final AbstractC8213a m7926s0() {
        AbstractC8411c c8413e;
        Object objInvoke;
        if (this.f18282f == null) {
            Context context = this.f18376a.f17811a;
            C19981l.m26525g(context, "context");
            int i10 = Build.VERSION.SDK_INT;
            C7661b c7661b = C7661b.f26135a;
            if (i10 >= 33) {
                c7661b.m10199a();
            }
            if ((i10 >= 33 ? c7661b.m10199a() : 0) >= 5) {
                Object systemService = context.getSystemService((Class<Object>) C0022c.m80e());
                C19981l.m26524f(systemService, "context.getSystemService…ementManager::class.java)");
                c8413e = new C8413e(C0023d.m82b(systemService));
            } else {
                C7660a c7660a = C7660a.f26134a;
                if (((i10 == 31 || i10 == 32) ? c7660a.m10198a() : 0) >= 9) {
                    try {
                        objInvoke = new C8410b(context).invoke(context);
                    } catch (NoClassDefFoundError unused) {
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 == 31 || i11 == 32) {
                            c7660a.m10198a();
                        }
                        objInvoke = null;
                    }
                    c8413e = (AbstractC8411c) objInvoke;
                } else {
                    c8413e = null;
                }
            }
            this.f18282f = c8413e != null ? new AbstractC8213a.a(c8413e) : null;
        }
        return this.f18282f;
    }

    /* JADX INFO: renamed from: t */
    public final Bundle m7927t(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objM7911b0 = m7911b0(bundle.get(str), str);
                if (objM7911b0 == null) {
                    C5315m0 c5315m0Mo7589j = mo7589j();
                    c5315m0Mo7589j.f18229l.m7867a(this.f18376a.f17832y.m7734f(str), "Param value can't be null");
                } else {
                    m7894E(bundle2, str, objM7911b0);
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: t0 */
    public final String m7928t0() {
        byte[] bArr = new byte[16];
        m7930v0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX INFO: renamed from: u */
    public final Bundle m7929u(String str, Bundle bundle, List list, boolean z10) {
        int i10;
        int i11;
        C5331o4 c5331o4 = this;
        boolean zM7877W = m7877W(str, C5130D1.f17442e);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        C5198R0 c5198r0 = c5331o4.f18376a;
        int i12 = c5198r0.f17823g.m7965e().m7909Z(201500000) ? 100 : 25;
        int i13 = 0;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str2)) {
                int i14 = 14;
                if (z10) {
                    i10 = 0;
                } else if (!c5331o4.m7915i0("event param", str2)) {
                    i10 = 3;
                } else if (!c5331o4.m7908X("event param", null, null, str2)) {
                    i10 = 14;
                } else if (c5331o4.m7906Q(40, "event param", str2)) {
                    i10 = 0;
                } else {
                    i10 = 3;
                }
                if (i10 == 0) {
                    if (!c5331o4.m7912f0("event param", str2)) {
                        i14 = 3;
                    } else if (c5331o4.m7908X("event param", null, null, str2)) {
                        if (c5331o4.m7906Q(40, "event param", str2)) {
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
                m7872B(bundle2, i11, str2, i11 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int iM7921o = c5331o4.m7921o(str, str2, bundle.get(str2), bundle2, list, z10, zM7877W);
                if (iM7921o == 17) {
                    m7872B(bundle2, iM7921o, str2, Boolean.FALSE);
                } else if (iM7921o != 0 && !"_ev".equals(str2)) {
                    m7872B(bundle2, iM7921o, iM7921o == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (m7884o0(str2) && (i13 = i13 + 1) > i12) {
                    String strM4021d = C2519q.m4021d(i12, "Event can't contain more than ", " params");
                    C5315m0 c5315m0Mo7589j = mo7589j();
                    C5273f0 c5273f0 = c5198r0.f17832y;
                    c5315m0Mo7589j.f18226h.m7869c(strM4021d, c5273f0.m7732c(str), c5273f0.m7731b(bundle));
                    m7880d0(5, bundle2);
                    bundle2.remove(str2);
                }
            }
            c5331o4 = this;
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: v0 */
    public final SecureRandom m7930v0() {
        mo7517g();
        if (this.f18279c == null) {
            this.f18279c = new SecureRandom();
        }
        return this.f18279c;
    }

    /* JADX INFO: renamed from: w */
    public final Object m7931w(int i10, Object obj, boolean z10, boolean z11) {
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
            return m7890x(i10, String.valueOf(obj), z10);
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
                Bundle bundleM7927t = m7927t((Bundle) parcelable);
                if (!bundleM7927t.isEmpty()) {
                    arrayList.add(bundleM7927t);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: y */
    public final void m7932y(C5339q0 c5339q0, int i10) {
        int i11 = 0;
        for (String str : new TreeSet(c5339q0.f18302d.keySet())) {
            if (m7884o0(str) && (i11 = i11 + 1) > i10) {
                String strM4021d = C2519q.m4021d(i10, "Event can't contain more than ", " params");
                C5315m0 c5315m0Mo7589j = mo7589j();
                C5198R0 c5198r0 = this.f18376a;
                String strM7732c = c5198r0.f17832y.m7732c(c5339q0.f18299a);
                Bundle bundle = c5339q0.f18302d;
                c5315m0Mo7589j.f18226h.m7869c(strM4021d, strM7732c, c5198r0.f17832y.m7731b(bundle));
                m7880d0(5, bundle);
                bundle.remove(str);
            }
        }
    }
}
