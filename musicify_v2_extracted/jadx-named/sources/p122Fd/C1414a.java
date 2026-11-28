package p122Fd;

import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p101Ed.C1061c;

/* JADX INFO: renamed from: Fd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1414a {

    /* JADX INFO: renamed from: c */
    public static final String f4393c;

    /* JADX INFO: renamed from: d */
    public static final Set<C1061c> f4394d;

    /* JADX INFO: renamed from: e */
    public static final C1414a f4395e;

    /* JADX INFO: renamed from: f */
    public static final C1414a f4396f;

    /* JADX INFO: renamed from: a */
    public final String f4397a;

    /* JADX INFO: renamed from: b */
    public final String f4398b;

    static {
        String strM2448m = C1417d.m2448m("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f4393c = strM2448m;
        String strM2448m2 = C1417d.m2448m("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strM2448m3 = C1417d.m2448m("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f4394d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C1061c("proto"), new C1061c("json"))));
        f4395e = new C1414a(strM2448m, null);
        f4396f = new C1414a(strM2448m2, strM2448m3);
    }

    public C1414a(String str, String str2) {
        this.f4397a = str;
        this.f4398b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C1414a m2430a(byte[] bArr) {
        String str = new String(bArr, Charset.forName(C16311C.UTF8_NAME));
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
        return new C1414a(str2, str3);
    }
}
