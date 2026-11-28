package p392t2;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f75836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f75838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75839e;

    public f(String str, String str2, List list, String str3) {
        str.getClass();
        this.f75835a = str;
        str2.getClass();
        this.f75836b = str2;
        this.f75837c = str3;
        list.getClass();
        this.f75838d = list;
        this.f75839e = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f75835a + ", mProviderPackage: " + this.f75836b + ", mQuery: " + this.f75837c + ", mCertificates:");
        int i10 = 0;
        while (true) {
            List<List<byte[]>> list = this.f75838d;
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
