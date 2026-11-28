package p060ce;

import com.google.android.gms.internal.cast.C4360b;
import com.google.android.gms.internal.cast.C4425j0;
import com.google.android.gms.internal.cast.C4433k0;
import com.google.android.gms.internal.cast.C4462n5;
import com.google.android.gms.internal.cast.C4469o4;
import com.google.android.gms.internal.cast.R3;
import java.util.Objects;
import p038be.C3127p;
import p082de.C4929h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends C4929h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3205e f37215a;

    public U(C3205e c3205e) {
        Objects.requireNonNull(c3205e);
        this.f37215a = c3205e;
    }

    @Override // p082de.C4929h.a
    public final void onStatusUpdated() {
        C3205e c3205e = this.f37215a;
        C4929h c4929h = c3205e.f37265j;
        C3127p c3127pG = c4929h != null ? c4929h.g() : null;
        C4462n5 c4462n5 = c3205e.f37267m;
        if (c4462n5 == null || c3127pG == null) {
            return;
        }
        C4360b c4360bB = c4462n5.f53215a.b();
        C4469o4 c4469o4 = new C4469o4(new R3(c3127pG));
        C4469o4 c4469o5 = c4360bB.f53076m;
        if (c4469o5 == null || c4469o5.f53228a != 2) {
            c4469o4.f53230c = c4360bB.f53072h;
            c4360bB.f53076m = c4469o4;
        }
    }

    @Override // p082de.C4929h.a
    public final void zza(String str, long j10, int i10, long j11, long j12) {
        C4462n5 c4462n5 = this.f37215a.f37267m;
        if (c4462n5 != null) {
            C4360b c4360bB = c4462n5.f53215a.b();
            C4425j0 c4425j0 = new C4425j0(str);
            c4425j0.f53165b = j10;
            c4425j0.f53166c = i10;
            c4425j0.f53167d = j11;
            c4425j0.f53168e = j12;
            C4433k0 c4433k0 = new C4433k0(c4425j0);
            c4433k0.f53179f = c4360bB.f53072h;
            c4360bB.f53068d.add(c4433k0);
        }
    }
}
