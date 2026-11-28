package Fd;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f4373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<Ed.c> f4374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f4375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f4376f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4378b;

    static {
        String strM = d.m("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f4373c = strM;
        String strM2 = d.m("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strM3 = d.m("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f4374d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Ed.c("proto"), new Ed.c("json"))));
        f4375e = new a(strM, null);
        f4376f = new a(strM2, strM3);
    }

    public a(String str, String str2) {
        this.f4377a = str;
        this.f4378b = str2;
    }

    public static a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName(C.UTF8_NAME));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }
}
