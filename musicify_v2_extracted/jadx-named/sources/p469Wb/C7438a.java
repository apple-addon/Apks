package p469Wb;

import com.apple.android.music.player.C13827j;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p151H0.C1852h;
import p438V0.C7017y;

/* JADX INFO: renamed from: Wb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7438a {

    /* JADX INFO: renamed from: a */
    public final long f25194a;

    /* JADX INFO: renamed from: b */
    public final C1852h f25195b;

    /* JADX INFO: renamed from: c */
    public final C13827j f25196c;

    public C7438a() {
        throw null;
    }

    public C7438a(long j10, C1852h c1852h, C13827j c13827j) {
        this.f25194a = j10;
        this.f25195b = c1852h;
        this.f25196c = c13827j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7438a)) {
            return false;
        }
        C7438a c7438a = (C7438a) obj;
        return C7017y.m9470c(this.f25194a, c7438a.f25194a) && C19981l.m26521c(this.f25195b, c7438a.f25195b) && C19981l.m26521c(this.f25196c, c7438a.f25196c);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return this.f25196c.hashCode() + ((this.f25195b.hashCode() + (Long.hashCode(this.f25194a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM3022h = C1787a.m3022h("SwipeAction(background=", C7017y.m9476i(this.f25194a), ", icon=");
        sbM3022h.append(this.f25195b);
        sbM3022h.append(", onClick=");
        sbM3022h.append(this.f25196c);
        sbM3022h.append(")");
        return sbM3022h.toString();
    }
}
