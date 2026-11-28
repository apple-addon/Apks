package p875t2;

import android.util.Base64;
import java.util.List;

/* JADX INFO: renamed from: t2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23253f {

    /* JADX INFO: renamed from: a */
    public final String f77572a;

    /* JADX INFO: renamed from: b */
    public final String f77573b;

    /* JADX INFO: renamed from: c */
    public final String f77574c;

    /* JADX INFO: renamed from: d */
    public final List<List<byte[]>> f77575d;

    /* JADX INFO: renamed from: e */
    public final String f77576e;

    public C23253f(String str, String str2, List list, String str3) {
        str.getClass();
        this.f77572a = str;
        str2.getClass();
        this.f77573b = str2;
        this.f77574c = str3;
        list.getClass();
        this.f77575d = list;
        this.f77576e = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f77572a + ", mProviderPackage: " + this.f77573b + ", mQuery: " + this.f77574c + ", mCertificates:");
        int i10 = 0;
        while (true) {
            List<List<byte[]>> list = this.f77575d;
            if (i10 >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List<byte[]> list2 = list.get(i10);
            for (int i11 = 0; i11 < list2.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list2.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i10++;
        }
    }
}
