package com.apple.mediaservices.amskit.device;

import ai.C8535l;
import ai.InterfaceC8534k;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import bi.AbstractC10064c;
import bi.C10056H;
import bi.C10076o;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p149Gj.C1713d;
import p149Gj.C1714e;
import p212K.C2983V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016JI\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\fH\u0002J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J/\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u001fJ9\u0010 \u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010!¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier;", "Landroid/content/ContentProvider;", "<init>", "()V", "onCreate", "", "query", "Landroid/database/Cursor;", "uri", "Landroid/net/Uri;", "projection", "", "", "selection", "selectionArgs", "sortOrder", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "isSignatureAuthorized", "context", "Landroid/content/Context;", "packageName", "createSuccessCursor", AMSStableIdentifier.COLUMN_IDENTIFIER, "createErrorCursor", "errorMessage", "getType", "insert", "values", "Landroid/content/ContentValues;", "delete", "", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSStableIdentifier extends ContentProvider {
    private static final String BNI_DEBUG_CERT = "A9:44:4C:DA:E1:F4:2C:11:B7:68:EF:3F:A8:B1:C5:77:5F:23:E6:7F:DE:ED:66:DB:33:17:ED:E8:9E:1E:00:1B";
    private static final String BNI_RELEASE_CERT = "77:1D:86:74:D3:D9:83:7C:9E:DF:11:B1:18:73:44:39:98:F1:91:05:AB:CE:CA:B4:25:ED:9B:8E:6F:EF:FF:9B";
    private static final String COLUMN_ERROR = "error";
    public static final String COLUMN_IDENTIFIER = "identifier";
    private static final String DEBUG_CERT = "66:CF:4F:E8:43:BE:88:8B:C0:D3:2A:DD:46:3D:68:D9:A6:00:F1:1C:A9:8B:DA:65:F3:F3:2D:9B:F4:35:FC:9C";
    public static final String KEY_STABLE_ID = "stable_identifier";
    public static final String PREFS_NAME = "ams_stable_identifier_prefs";
    public static final String TAG = "AMSStableIdentifier";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC8534k<Map<String, List<String>>> KNOWN_APPLE_APPS$delegate = C8535l.m11031b(new C2983V0(5));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u000f\u0010\u0010R3\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u00118FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0019¨\u0006!"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier$Companion;", "", "<init>", "()V", "Landroid/content/pm/Signature;", "signature", "", "getSignatureHash", "(Landroid/content/pm/Signature;)Ljava/lang/String;", "Landroid/content/Context;", "context", "packageName", "", "expectedHashes", "", "verifyPackageSignature", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Z", "", "KNOWN_APPLE_APPS$delegate", "Lai/k;", "getKNOWN_APPLE_APPS", "()Ljava/util/Map;", "getKNOWN_APPLE_APPS$annotations", "KNOWN_APPLE_APPS", "TAG", "Ljava/lang/String;", "PREFS_NAME", "KEY_STABLE_ID", "COLUMN_IDENTIFIER", "COLUMN_ERROR", "DEBUG_CERT", "BNI_DEBUG_CERT", "BNI_RELEASE_CERT", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:49:0x0150  */
        /* JADX WARN: Code duplicated, block: B:63:0x0154 A[SYNTHETIC] */
        private final String getSignatureHash(Signature signature) throws NoSuchAlgorithmException {
            String str;
            boolean z10 = C1714e.f5578d.f5579a;
            C1714e.a aVar = C1714e.a.f5582i;
            int i10 = aVar.f5583a;
            int i11 = 1;
            String str2 = aVar.f5586d;
            String str3 = aVar.f5587e;
            String str4 = aVar.f5588f;
            C1714e.a aVar2 = new C1714e.a(i10, 1, ":", str2, str3, str4);
            new C1714e(true, aVar2, C1714e.b.f5591b);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(signature.toByteArray());
            byte[] bArrDigest = messageDigest.digest();
            C19981l.m26522d(bArrDigest);
            int[] iArr = C1713d.f5575a;
            int length = bArrDigest.length;
            AbstractC10064c.a.m14340a(0, length, bArrDigest.length);
            if (length == 0) {
                return "";
            }
            int[] iArr2 = C1713d.f5576b;
            if (aVar2.f5589g) {
                if (!aVar2.f5590h) {
                    int length2 = str2.length();
                    int length3 = str3.length();
                    int length4 = str4.length();
                    if (length <= 0) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    long j10 = length2;
                    char[] cArr = new char[C1713d.m2910a((((long) length) * (((((long) length3) + 2) + ((long) length4)) + j10)) - j10)];
                    int iM2915f = C1713d.m2915f(str4, cArr, C1713d.m2912c(bArrDigest, 0, iArr2, cArr, C1713d.m2915f(str3, cArr, 0)));
                    while (i11 < length) {
                        iM2915f = C1713d.m2915f(str4, cArr, C1713d.m2912c(bArrDigest, i11, iArr2, cArr, C1713d.m2915f(str3, cArr, C1713d.m2915f(str2, cArr, iM2915f))));
                        i11++;
                    }
                    return new String(cArr);
                }
                int length5 = str2.length();
                if (length5 > 1) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (length5 == 0) {
                    char[] cArr2 = new char[C1713d.m2910a(((long) length) * 2)];
                    int iM2912c = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        iM2912c = C1713d.m2912c(bArrDigest, i12, iArr2, cArr2, iM2912c);
                    }
                    return new String(cArr2);
                }
                char[] cArr3 = new char[C1713d.m2910a((((long) length) * 3) - 1)];
                char cCharAt = str2.charAt(0);
                int iM2912c2 = C1713d.m2912c(bArrDigest, 0, iArr2, cArr3, 0);
                while (i11 < length) {
                    cArr3[iM2912c2] = cCharAt;
                    iM2912c2 = C1713d.m2912c(bArrDigest, i11, iArr2, cArr3, iM2912c2 + 1);
                    i11++;
                }
                return new String(cArr3);
            }
            int length6 = ":".length();
            int length7 = str2.length();
            int length8 = str3.length();
            int length9 = str4.length();
            if (length <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i13 = length - 1;
            int i14 = i13 / i10;
            int i15 = (i10 - 1) / 1;
            int i16 = length % i10;
            if (i16 == 0) {
                i16 = i10;
            }
            int i17 = (i15 * i14) + ((i16 - 1) / 1);
            String str5 = ":";
            int iM2910a = C1713d.m2910a(((((long) length8) + 2 + ((long) length9)) * ((long) length)) + (((long) length7) * ((long) ((i13 - i14) - i17))) + (((long) i17) * ((long) length6)) + ((long) i14));
            char[] cArr4 = new char[iM2910a];
            int i18 = 0;
            int iM2915f2 = 0;
            int i19 = 0;
            int i20 = 0;
            while (i18 < length) {
                if (i19 == i10) {
                    cArr4[iM2915f2] = '\n';
                    iM2915f2++;
                    str = str5;
                    i19 = 0;
                } else {
                    if (i20 == 1) {
                        str = str5;
                        iM2915f2 = C1713d.m2915f(str, cArr4, iM2915f2);
                    } else {
                        str = str5;
                    }
                    if (i20 != 0) {
                        iM2915f2 = C1713d.m2915f(str2, cArr4, iM2915f2);
                    }
                    iM2915f2 = C1713d.m2915f(str4, cArr4, C1713d.m2912c(bArrDigest, i18, iArr2, cArr4, C1713d.m2915f(str3, cArr4, iM2915f2)));
                    i20++;
                    i19++;
                    i18++;
                    str5 = str;
                }
                i20 = 0;
                if (i20 != 0) {
                    iM2915f2 = C1713d.m2915f(str2, cArr4, iM2915f2);
                }
                iM2915f2 = C1713d.m2915f(str4, cArr4, C1713d.m2912c(bArrDigest, i18, iArr2, cArr4, C1713d.m2915f(str3, cArr4, iM2915f2)));
                i20++;
                i19++;
                i18++;
                str5 = str;
            }
            if (iM2915f2 == iM2910a) {
                return new String(cArr4);
            }
            throw new IllegalStateException("Check failed.");
        }

        public final Map<String, List<String>> getKNOWN_APPLE_APPS() {
            return (Map) AMSStableIdentifier.KNOWN_APPLE_APPS$delegate.getValue();
        }

        public final boolean verifyPackageSignature(Context context, String packageName, List<String> expectedHashes) {
            Signature[] apkContentsSigners;
            C19981l.m26525g(context, "context");
            C19981l.m26525g(packageName, "packageName");
            C19981l.m26525g(expectedHashes, "expectedHashes");
            try {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(packageName, 134217728).signingInfo;
                if (signingInfo != null) {
                    apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                } else {
                    apkContentsSigners = null;
                }
                if (apkContentsSigners != null && apkContentsSigners.length != 0) {
                    C19971b c19971bM1378s = C0748c.m1378s(apkContentsSigners);
                    while (c19971bM1378s.hasNext()) {
                        Signature signature = (Signature) c19971bM1378s.next();
                        C19981l.m26522d(signature);
                        if (expectedHashes.contains(getSignatureHash(signature))) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            } catch (PackageManager.NameNotFoundException | Exception unused) {
                return false;
            }
        }

        private Companion() {
        }

        public static /* synthetic */ void getKNOWN_APPLE_APPS$annotations() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map KNOWN_APPLE_APPS_delegate$lambda$0() {
        return C10056H.m14324s(new Pair("com.shazam.android", C10076o.m14390t("BF:FE:B1:49:03:FB:C9:2F:FF:E6:40:4A:36:54:09:8A:3F:85:C8:1A:35:13:AF:D5:DC:EA:C1:21:CD:67:8D:1C", DEBUG_CERT, BNI_DEBUG_CERT)), new Pair("com.apple.atve.androidtv.appletv", C10076o.m14390t(BNI_RELEASE_CERT, DEBUG_CERT, BNI_DEBUG_CERT)), new Pair(AppPermissionsTypeAdapter.VOICE_SEARCH_APP, C10076o.m14390t(BNI_RELEASE_CERT, "88:BA:59:0E:C2:E1:EA:33:C4:45:8D:AF:59:48:9F:AE:E2:CE:F2:97:A9:B4:07:1E:18:CF:82:EF:53:11:00:AA", DEBUG_CERT, BNI_DEBUG_CERT)), new Pair("com.apple.mediaservices.androidtestapp", C10076o.m14390t(DEBUG_CERT, BNI_DEBUG_CERT)));
    }

    private final Cursor createErrorCursor(String errorMessage) {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"error"});
        matrixCursor.addRow(new String[]{errorMessage});
        return matrixCursor;
    }

    private final Cursor createSuccessCursor(String identifier) {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{COLUMN_IDENTIFIER});
        matrixCursor.addRow(new String[]{identifier});
        return matrixCursor;
    }

    private final boolean isSignatureAuthorized(Context context, String packageName) {
        Companion companion = INSTANCE;
        List<String> list = companion.getKNOWN_APPLE_APPS().get(packageName);
        if (list == null || list.isEmpty()) {
            return false;
        }
        return companion.verifyPackageSignature(context, packageName, list);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        C19981l.m26525g(uri, "uri");
        throw new UnsupportedOperationException("Delete operation is not supported");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        C19981l.m26525g(uri, "uri");
        return "vnd.android.cursor.item/vnd.com.apple.mediaservices.stable_identifier";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        C19981l.m26525g(uri, "uri");
        throw new UnsupportedOperationException("Insert operation is not supported");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        C19981l.m26525g(uri, "uri");
        Context context = getContext();
        if (context == null) {
            return createErrorCursor("Context not available");
        }
        String callingPackage = getCallingPackage();
        if (callingPackage == null || callingPackage.length() == 0) {
            return createErrorCursor("Unauthorized access");
        }
        return !isSignatureAuthorized(context, callingPackage) ? createErrorCursor("Unauthorized: Invalid signature") : createSuccessCursor(context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_STABLE_ID, null));
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        C19981l.m26525g(uri, "uri");
        throw new UnsupportedOperationException("Update operation is not supported");
    }
}
