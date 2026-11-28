package p449w3;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f80202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f80203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f80204c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        int i10 = this.f80204c;
        String str = this.f80202a;
        int i11 = this.f80203b;
        if (i11 < 0 || cVar.f80203b < 0) {
            return TextUtils.equals(str, cVar.f80202a) && i10 == cVar.f80204c;
        }
        return TextUtils.equals(str, cVar.f80202a) && i11 == cVar.f80203b && i10 == cVar.f80204c;
    }

    public final int hashCode() {
        return Objects.hash(this.f80202a, Integer.valueOf(this.f80204c));
    }
}
