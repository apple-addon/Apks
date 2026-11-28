package be;

import ge.C18731a;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: be.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10003m0 {

    /* JADX INFO: renamed from: a */
    public final String f36598a;

    /* JADX INFO: renamed from: b */
    public final List f36599b;

    public /* synthetic */ C10003m0(String str, List list) {
        this.f36598a = str;
        this.f36599b = list;
    }

    /* JADX INFO: renamed from: a */
    public final String m14247a() {
        StringBuilder sb2 = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = this.f36598a;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                throw new IllegalArgumentException("Invalid application ID: ".concat(str));
            }
            sb2.append("/");
            sb2.append(upperCase);
        }
        boolean z10 = false;
        List<String> list = this.f36599b;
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
                C18731a.m24852c(string);
                if (!z12) {
                    sb2.append(",");
                }
                if (!C18731a.f60326a.matcher(string).matches()) {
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
