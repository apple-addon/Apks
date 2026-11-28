package p923w3;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* JADX INFO: renamed from: w3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24291a {

    /* JADX INFO: renamed from: a */
    public final C24292b f82028a;

    public C24291a(String str, int i10, int i11) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        C24292b c24292b = new C24292b();
        c24292b.f82029a = str;
        c24292b.f82030b = i10;
        c24292b.f82031c = i11;
        new MediaSessionManager.RemoteUserInfo(str, i10, i11);
        this.f82028a = c24292b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24291a)) {
            return false;
        }
        return this.f82028a.equals(((C24291a) obj).f82028a);
    }

    public final int hashCode() {
        return this.f82028a.hashCode();
    }
}
