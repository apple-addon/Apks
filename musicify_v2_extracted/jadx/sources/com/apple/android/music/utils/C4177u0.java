package com.apple.android.music.utils;

import K.C1552p;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.XmlResourceParser;
import android.util.Base64;
import com.apple.android.music.R;
import com.apple.android.music.player.MediaPlaybackService;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.apple.android.music.utils.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4177u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PackageManager f51440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f51441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f51443d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f51444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f51445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f51446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f51447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Set<String> f51448e;

        public a(String str, String str2, int i10, String str3, Set<String> set) {
            this.f51444a = str;
            this.f51445b = str2;
            this.f51446c = i10;
            this.f51447d = str3;
            this.f51448e = set;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f51444a, aVar.f51444a) && kotlin.jvm.internal.l.c(this.f51445b, aVar.f51445b) && this.f51446c == aVar.f51446c && kotlin.jvm.internal.l.c(this.f51447d, aVar.f51447d) && kotlin.jvm.internal.l.c(this.f51448e, aVar.f51448e);
        }

        public final int hashCode() {
            int iA = I.W.a(this.f51446c, J3.C.a(this.f51444a.hashCode() * 31, 31, this.f51445b), 31);
            String str = this.f51447d;
            return this.f51448e.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return "CallerPackageInfo(name=" + this.f51444a + ", packageName=" + this.f51445b + ", uid=" + this.f51446c + ", signature=" + this.f51447d + ", permissions=" + this.f51448e + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f51449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f51450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Set<c> f51451c;

        public b(String str, String str2, Set<c> set) {
            this.f51449a = str;
            this.f51450b = str2;
            this.f51451c = set;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f51449a, bVar.f51449a) && kotlin.jvm.internal.l.c(this.f51450b, bVar.f51450b) && kotlin.jvm.internal.l.c(this.f51451c, bVar.f51451c);
        }

        public final int hashCode() {
            return this.f51451c.hashCode() + J3.C.a(this.f51449a.hashCode() * 31, 31, this.f51450b);
        }

        public final String toString() {
            return "KnownCallerInfo(name=" + this.f51449a + ", packageName=" + this.f51450b + ", signatures=" + this.f51451c + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f51452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f51453b;

        public c(String signature, boolean z10) {
            kotlin.jvm.internal.l.g(signature, "signature");
            this.f51452a = signature;
            this.f51453b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.l.c(this.f51452a, cVar.f51452a) && this.f51453b == cVar.f51453b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f51453b) + (this.f51452a.hashCode() * 31);
        }

        public final String toString() {
            return "KnownSignature(signature=" + this.f51452a + ", release=" + this.f51453b + ")";
        }
    }

    public C4177u0(MediaPlaybackService mediaPlaybackService) throws PackageManager.NameNotFoundException {
        String strB;
        XmlResourceParser xml = mediaPlaybackService.getResources().getXml(R.xml.allowed_media_browser_callers);
        kotlin.jvm.internal.l.f(xml, "getXml(...)");
        this.f51440a = mediaPlaybackService.getApplicationContext().getPackageManager();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (int next = xml.next(); next != 1; next = xml.next()) {
                if (next == 2) {
                    String name = xml.getName();
                    b bVarE = kotlin.jvm.internal.l.c(name, "signing_certificate") ? e(xml) : kotlin.jvm.internal.l.c(name, "signature") ? f(xml) : null;
                    if (bVarE != null) {
                        String str = bVarE.f51450b;
                        b bVar = (b) linkedHashMap.get(str);
                        if (bVar != null) {
                            p042bi.s.D(bVarE.f51451c, bVar.f51451c);
                        } else {
                            linkedHashMap.put(str, bVarE);
                        }
                    }
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
        this.f51441b = linkedHashMap;
        PackageInfo packageInfo = this.f51440a.getPackageInfo("android", 64);
        if (packageInfo == null || (strB = b(packageInfo)) == null) {
            throw new IllegalStateException("Platform signature not found");
        }
        this.f51442c = strB;
    }

    public static String b(PackageInfo packageInfo) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        kotlin.jvm.internal.l.d(signatureArr);
        byte[] byteArray = signatureArr[0].toByteArray();
        kotlin.jvm.internal.l.d(byteArray);
        return c(byteArray);
    }

    public static String c(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            kotlin.jvm.internal.l.f(bArrDigest, "digest(...)");
            return p042bi.n.a0(bArrDigest, ":", new C1552p(2), 30);
        } catch (NoSuchAlgorithmException e10) {
            e10.toString();
            throw new RuntimeException("Could not find SHA256 hash algorithm", e10);
        }
    }

    public static b e(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        String attributeValue = xmlResourceParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlResourceParser.getAttributeValue(null, "package");
        boolean attributeBooleanValue = xmlResourceParser.getAttributeBooleanValue(null, "release", false);
        String strNextText = xmlResourceParser.nextText();
        kotlin.jvm.internal.l.f(strNextText, "nextText(...)");
        byte[] bArrDecode = Base64.decode(C4179v0.f51457a.f(strNextText, ""), 0);
        kotlin.jvm.internal.l.f(bArrDecode, "decode(...)");
        c cVar = new c(c(bArrDecode), attributeBooleanValue);
        kotlin.jvm.internal.l.d(attributeValue);
        kotlin.jvm.internal.l.d(attributeValue2);
        return new b(attributeValue, attributeValue2, p042bi.L.t(cVar));
    }

    public static b f(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        String attributeValue = xmlResourceParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlResourceParser.getAttributeValue(null, "package");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int next = xmlResourceParser.next();
        while (next != 3) {
            boolean attributeBooleanValue = xmlResourceParser.getAttributeBooleanValue(null, "release", false);
            String strNextText = xmlResourceParser.nextText();
            kotlin.jvm.internal.l.f(strNextText, "nextText(...)");
            String lowerCase = C4179v0.f51457a.f(strNextText, "").toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
            linkedHashSet.add(new c(lowerCase, attributeBooleanValue));
            next = xmlResourceParser.next();
        }
        kotlin.jvm.internal.l.d(attributeValue);
        kotlin.jvm.internal.l.d(attributeValue2);
        return new b(attributeValue, attributeValue2, linkedHashSet);
    }

    public final a a(String str) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = this.f51440a;
        PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        String strValueOf = String.valueOf(applicationInfo != null ? applicationInfo.loadLabel(packageManager) : null);
        ApplicationInfo applicationInfo2 = packageInfo.applicationInfo;
        Integer numValueOf = applicationInfo2 != null ? Integer.valueOf(applicationInfo2.uid) : null;
        String strB = b(packageInfo);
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
        kotlin.jvm.internal.l.d(numValueOf);
        return new a(strValueOf, str, numValueOf.intValue(), strB, p042bi.v.R0(linkedHashSet));
    }

    public final boolean d(int i10, String str) throws PackageManager.NameNotFoundException {
        a aVarA = a(str);
        if (aVarA == null) {
            throw new IllegalStateException("Caller wasn't found in the system?");
        }
        if (aVarA.f51446c != i10) {
            throw new IllegalStateException("Caller's package UID doesn't match caller's actual UID?");
        }
        return kotlin.jvm.internal.l.c(aVarA.f51447d, this.f51442c);
    }
}
