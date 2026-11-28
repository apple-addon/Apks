package p038be;

import java.util.List;
import java.util.Locale;
import p146ge.C4992a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f36040b;

    public /* synthetic */ m0(String str, List list) {
        this.f36039a = str;
        this.f36040b = list;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = this.f36039a;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                throw new IllegalArgumentException("Invalid application ID: ".concat(str));
            }
            sb2.append("/");
            sb2.append(upperCase);
        }
        boolean z10 = false;
        List<String> list = this.f36040b;
        if (list != null) {
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Must specify at least one namespace");
            }
            boolean z11 = str != null;
            if (str == null) {
                sb2.append("/");
            }
            sb2.append("/");
            boolean z12 = true;
            for (String string : list) {
                C4992a.c(string);
                if (!z12) {
                    sb2.append(",");
                }
                if (!C4992a.f58768a.matcher(string).matches()) {
                    StringBuilder sb3 = new StringBuilder(string.length());
                    for (int i10 = 0; i10 < string.length(); i10++) {
                        char cCharAt = string.charAt(i10);
                        if ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '_' || cCharAt == '-' || cCharAt == '.' || cCharAt == ':'))) {
                            sb3.append(String.format("%%%04x", Integer.valueOf(cCharAt)));
                        } else {
                            sb3.append(cCharAt);
                        }
                    }
                    string = sb3.toString();
                }
                sb2.append(string);
                z12 = false;
            }
            z10 = z11;
        } else if (str != null) {
            z10 = true;
        }
        if (true != z10 && list == null) {
            sb2.append("/");
        }
        if (list == null) {
            sb2.append("/");
        }
        sb2.append("//ALLOW_IPV6");
        return sb2.toString();
    }
}
