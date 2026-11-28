package p060Cg;

import p999zg.C25914a;

/* JADX INFO: renamed from: Cg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0639b {

    /* JADX INFO: renamed from: b */
    public static final C25914a f2144b = new C25914a();

    /* JADX INFO: renamed from: c */
    public static final String f2145c = m1209a("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: d */
    public static final String f2146d = m1209a("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: e */
    public static final C0638a f2147e = new C0638a(0);

    /* JADX INFO: renamed from: a */
    public final C0642e f2148a;

    public C0639b(C0642e c0642e) {
        this.f2148a = c0642e;
    }

    /* JADX INFO: renamed from: a */
    public static String m1209a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            sb2.append(str.charAt(i10));
            if (str2.length() > i10) {
                sb2.append(str2.charAt(i10));
            }
        }
        return sb2.toString();
    }
}
