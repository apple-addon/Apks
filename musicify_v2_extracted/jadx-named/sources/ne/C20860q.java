package ne;

import java.util.Arrays;
import ke.C19920a;

/* JADX INFO: renamed from: ne.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20860q implements C19920a.d {

    /* JADX INFO: renamed from: b */
    public static final C20860q f67702b = new C20860q(null);

    /* JADX INFO: renamed from: a */
    public final String f67703a;

    public /* synthetic */ C20860q(String str) {
        this.f67703a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C20860q) {
            return C20854l.m27418a(this.f67703a, ((C20860q) obj).f67703a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f67703a});
    }
}
