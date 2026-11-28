package p206Je;

import com.apple.android.music.library3.C12947Q0;
import java.io.Serializable;
import java.util.Arrays;
import p118F9.C1364j;

/* JADX INFO: renamed from: Je.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2902m implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f9468a;

    public C2902m(Object obj) {
        this.f9468a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2902m) {
            return C12947Q0.m16672J(this.f9468a, ((C2902m) obj).f9468a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9468a});
    }

    public final String toString() {
        return C1364j.m2297c("Suppliers.ofInstance(", this.f9468a.toString(), ")");
    }
}
