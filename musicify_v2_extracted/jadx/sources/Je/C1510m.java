package Je;

import com.apple.android.music.library3.Q0;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: Je.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1510m implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9356a;

    public C1510m(Object obj) {
        this.f9356a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1510m) {
            return Q0.J(this.f9356a, ((C1510m) obj).f9356a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9356a});
    }

    public final String toString() {
        return F9.j.c("Suppliers.ofInstance(", this.f9356a.toString(), ")");
    }
}
