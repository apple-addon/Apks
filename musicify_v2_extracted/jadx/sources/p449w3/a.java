package p449w3;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f80201a;

    public a(String str, int i10, int i11) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        b bVar = new b();
        bVar.f80202a = str;
        bVar.f80203b = i10;
        bVar.f80204c = i11;
        new MediaSessionManager.RemoteUserInfo(str, i10, i11);
        this.f80201a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f80201a.equals(((a) obj).f80201a);
    }

    public final int hashCode() {
        return this.f80201a.hashCode();
    }
}
