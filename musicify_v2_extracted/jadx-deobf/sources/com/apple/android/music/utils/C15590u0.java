package com.apple.android.music.utils;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.XmlResourceParser;
import android.util.Base64;
import bi.C10060L;
import bi.C10075n;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.player.MediaPlaybackService;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import org.xmlpull.v1.XmlPullParserException;
import p170I.C2084W;
import p195J3.C2448C;
import p212K.C3037p;

/* JADX INFO: renamed from: com.apple.android.music.utils.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15590u0 {

    /* JADX INFO: renamed from: a */
    public final PackageManager f52823a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f52824b;

    /* JADX INFO: renamed from: c */
    public final String f52825c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f52826d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f52827a;

        /* JADX INFO: renamed from: b */
        public final String f52828b;

        /* JADX INFO: renamed from: c */
        public final int f52829c;

        /* JADX INFO: renamed from: d */
        public final String f52830d;

        /* JADX INFO: renamed from: e */
        public final Set<String> f52831e;

        public a(String str, String str2, int i10, String str3, Set<String> set) {
            this.f52827a = str;
            this.f52828b = str2;
            this.f52829c = i10;
            this.f52830d = str3;
            this.f52831e = set;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f52827a, aVar.f52827a) && C19981l.m26521c(this.f52828b, aVar.f52828b) && this.f52829c == aVar.f52829c && C19981l.m26521c(this.f52830d, aVar.f52830d) && C19981l.m26521c(this.f52831e, aVar.f52831e);
        }

        public final int hashCode() {
            int iM3470a = C2084W.m3470a(this.f52829c, C2448C.m3853a(this.f52827a.hashCode() * 31, 31, this.f52828b), 31);
            String str = this.f52830d;
            return this.f52831e.hashCode() + ((iM3470a + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return "CallerPackageInfo(name=" + this.f52827a + ", packageName=" + this.f52828b + ", uid=" + this.f52829c + ", signature=" + this.f52830d + ", permissions=" + this.f52831e + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f52832a;

        /* JADX INFO: renamed from: b */
        public final String f52833b;

        /* JADX INFO: renamed from: c */
        public final Set<c> f52834c;

        public b(String str, String str2, Set<c> set) {
            this.f52832a = str;
            this.f52833b = str2;
            this.f52834c = set;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f52832a, bVar.f52832a) && C19981l.m26521c(this.f52833b, bVar.f52833b) && C19981l.m26521c(this.f52834c, bVar.f52834c);
        }

        public final int hashCode() {
            return this.f52834c.hashCode() + C2448C.m3853a(this.f52832a.hashCode() * 31, 31, this.f52833b);
        }

        public final String toString() {
            return "KnownCallerInfo(name=" + this.f52832a + ", packageName=" + this.f52833b + ", signatures=" + this.f52834c + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f52835a;

        /* JADX INFO: renamed from: b */
        public final boolean f52836b;

        public c(String signature, boolean z10) {
            C19981l.m26525g(signature, "signature");
            this.f52835a = signature;
            this.f52836b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f52835a, cVar.f52835a) && this.f52836b == cVar.f52836b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f52836b) + (this.f52835a.hashCode() * 31);
        }

        public final String toString() {
            return "KnownSignature(signature=" + this.f52835a + ", release=" + this.f52836b + ")";
        }
    }

    public C15590u0(MediaPlaybackService mediaPlaybackService) throws PackageManager.NameNotFoundException {
        String strM19477b;
        XmlResourceParser xml = mediaPlaybackService.getResources().getXml(R.xml.allowed_media_browser_callers);
        C19981l.m26524f(xml, "getXml(...)");
        this.f52823a = mediaPlaybackService.getApplicationContext().getPackageManager();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (int next = xml.next(); next != 1; next = xml.next()) {
                if (next == 2) {
                    String name = xml.getName();
                    b bVarM19479e = C19981l.m26521c(name, "signing_certificate") ? m19479e(xml) : C19981l.m26521c(name, "signature") ? m19480f(xml) : null;
                    if (bVarM19479e != null) {
                        String str = bVarM19479e.f52833b;
                        b bVar = (b) linkedHashMap.get(str);
                        if (bVar != null) {
                            C10080s.m14400D(bVarM19479e.f52834c, bVar.f52834c);
                        } else {
                            linkedHashMap.put(str, bVarM19479e);
                        }
                    }
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
        this.f52824b = linkedHashMap;
        PackageInfo packageInfo = this.f52823a.getPackageInfo("android", 64);
        if (packageInfo == null || (strM19477b = m19477b(packageInfo)) == null) {
            throw new IllegalStateException("Platform signature not found");
        }
        this.f52825c = strM19477b;
    }

    /* JADX INFO: renamed from: b */
    public static String m19477b(PackageInfo packageInfo) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        C19981l.m26522d(signatureArr);
        byte[] byteArray = signatureArr[0].toByteArray();
        C19981l.m26522d(byteArray);
        return m19478c(byteArray);
    }

    /* JADX INFO: renamed from: c */
    public static String m19478c(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            C19981l.m26524f(bArrDigest, "digest(...)");
            return C10075n.m14367a0(bArrDigest, ":", new C3037p(2), 30);
        } catch (NoSuchAlgorithmException e10) {
            e10.toString();
            throw new RuntimeException("Could not find SHA256 hash algorithm", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static b m19479e(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        String attributeValue = xmlResourceParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlResourceParser.getAttributeValue(null, "package");
        boolean attributeBooleanValue = xmlResourceParser.getAttributeBooleanValue(null, "release", false);
        String strNextText = xmlResourceParser.nextText();
        C19981l.m26524f(strNextText, "nextText(...)");
        byte[] bArrDecode = Base64.decode(C15592v0.f52840a.m2939f(strNextText, ""), 0);
        C19981l.m26524f(bArrDecode, "decode(...)");
        c cVar = new c(m19478c(bArrDecode), attributeBooleanValue);
        C19981l.m26522d(attributeValue);
        C19981l.m26522d(attributeValue2);
        return new b(attributeValue, attributeValue2, C10060L.m14337t(cVar));
    }

    /* JADX INFO: renamed from: f */
    public static b m19480f(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        String attributeValue = xmlResourceParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlResourceParser.getAttributeValue(null, "package");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int next = xmlResourceParser.next();
        while (next != 3) {
            boolean attributeBooleanValue = xmlResourceParser.getAttributeBooleanValue(null, "release", false);
            String strNextText = xmlResourceParser.nextText();
            C19981l.m26524f(strNextText, "nextText(...)");
            String lowerCase = C15592v0.f52840a.m2939f(strNextText, "").toLowerCase(Locale.ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            linkedHashSet.add(new c(lowerCase, attributeBooleanValue));
            next = xmlResourceParser.next();
        }
        C19981l.m26522d(attributeValue);
        C19981l.m26522d(attributeValue2);
        return new b(attributeValue, attributeValue2, linkedHashSet);
    }

    /* JADX INFO: renamed from: a */
    public final a m19481a(String str) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = this.f52823a;
        PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        String strValueOf = String.valueOf(applicationInfo != null ? applicationInfo.loadLabel(packageManager) : null);
        ApplicationInfo applicationInfo2 = packageInfo.applicationInfo;
        Integer numValueOf = applicationInfo2 != null ? Integer.valueOf(applicationInfo2.uid) : null;
        String strM19477b = m19477b(packageInfo);
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (strArr != null) {
            int length = strArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                String str2 = strArr[i10];
                int i12 = i11 + 1;
                if (iArr == null || (iArr[i11] & 2) != 0) {
                    linkedHashSet.add(str2);
                }
                i10++;
                i11 = i12;
            }
        }
        C19981l.m26522d(numValueOf);
        return new a(strValueOf, str, numValueOf.intValue(), strM19477b, C10083v.m14433R0(linkedHashSet));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m19482d(int i10, String str) throws PackageManager.NameNotFoundException {
        a aVarM19481a = m19481a(str);
        if (aVarM19481a == null) {
            throw new IllegalStateException("Caller wasn't found in the system?");
        }
        if (aVarM19481a.f52829c != i10) {
            throw new IllegalStateException("Caller's package UID doesn't match caller's actual UID?");
        }
        return C19981l.m26521c(aVarM19481a.f52830d, this.f52825c);
    }
}
