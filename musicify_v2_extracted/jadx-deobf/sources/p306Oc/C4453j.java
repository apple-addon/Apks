package p306Oc;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import p183Ic.InterfaceC2361f;
import p315P0.C4569o;

/* JADX INFO: renamed from: Oc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4453j implements InterfaceC2361f {

    /* JADX INFO: renamed from: b */
    public final C4456m f15140b;

    /* JADX INFO: renamed from: c */
    public final URL f15141c;

    /* JADX INFO: renamed from: d */
    public final String f15142d;

    /* JADX INFO: renamed from: e */
    public String f15143e;

    /* JADX INFO: renamed from: f */
    public URL f15144f;

    /* JADX INFO: renamed from: g */
    public volatile byte[] f15145g;

    /* JADX INFO: renamed from: h */
    public int f15146h;

    public C4453j(URL url) {
        C4456m c4456m = InterfaceC4454k.f15147a;
        C4569o.m6867h(url, "Argument must not be null");
        this.f15141c = url;
        this.f15142d = null;
        C4569o.m6867h(c4456m, "Argument must not be null");
        this.f15140b = c4456m;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        if (this.f15145g == null) {
            this.f15145g = m6783c().getBytes(InterfaceC2361f.f7667a);
        }
        messageDigest.update(this.f15145g);
    }

    /* JADX INFO: renamed from: c */
    public final String m6783c() {
        String str = this.f15142d;
        if (str != null) {
            return str;
        }
        URL url = this.f15141c;
        C4569o.m6867h(url, "Argument must not be null");
        return url.toString();
    }

    /* JADX INFO: renamed from: d */
    public final String m6784d() {
        if (TextUtils.isEmpty(this.f15143e)) {
            String string = this.f15142d;
            if (TextUtils.isEmpty(string)) {
                URL url = this.f15141c;
                C4569o.m6867h(url, "Argument must not be null");
                string = url.toString();
            }
            this.f15143e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f15143e;
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (!(obj instanceof C4453j)) {
            return false;
        }
        C4453j c4453j = (C4453j) obj;
        return m6783c().equals(c4453j.m6783c()) && this.f15140b.equals(c4453j.f15140b);
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        if (this.f15146h == 0) {
            int iHashCode = m6783c().hashCode();
            this.f15146h = iHashCode;
            this.f15146h = this.f15140b.f15148b.hashCode() + (iHashCode * 31);
        }
        return this.f15146h;
    }

    public final String toString() {
        return m6783c();
    }

    public C4453j(String str) {
        this(str, InterfaceC4454k.f15147a);
    }

    public C4453j(String str, C4456m c4456m) {
        this.f15141c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f15142d = str;
            C4569o.m6867h(c4456m, "Argument must not be null");
            this.f15140b = c4456m;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
