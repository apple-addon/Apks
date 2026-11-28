package Oc;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f14951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f14952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f14955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile byte[] f14956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14957h;

    public j(URL url) {
        m mVar = k.f14958a;
        P0.o.h(url, "Argument must not be null");
        this.f14952c = url;
        this.f14953d = null;
        P0.o.h(mVar, "Argument must not be null");
        this.f14951b = mVar;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        if (this.f14956g == null) {
            this.f14956g = c().getBytes(Ic.f.f7587a);
        }
        messageDigest.update(this.f14956g);
    }

    public final String c() {
        String str = this.f14953d;
        if (str != null) {
            return str;
        }
        URL url = this.f14952c;
        P0.o.h(url, "Argument must not be null");
        return url.toString();
    }

    public final String d() {
        if (TextUtils.isEmpty(this.f14954e)) {
            String string = this.f14953d;
            if (TextUtils.isEmpty(string)) {
                URL url = this.f14952c;
                P0.o.h(url, "Argument must not be null");
                string = url.toString();
            }
            this.f14954e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f14954e;
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return c().equals(jVar.c()) && this.f14951b.equals(jVar.f14951b);
    }

    @Override // Ic.f
    public final int hashCode() {
        if (this.f14957h == 0) {
            int iHashCode = c().hashCode();
            this.f14957h = iHashCode;
            this.f14957h = this.f14951b.f14959b.hashCode() + (iHashCode * 31);
        }
        return this.f14957h;
    }

    public final String toString() {
        return c();
    }

    public j(String str) {
        this(str, k.f14958a);
    }

    public j(String str, m mVar) {
        this.f14952c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f14953d = str;
            P0.o.h(mVar, "Argument must not be null");
            this.f14951b = mVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
