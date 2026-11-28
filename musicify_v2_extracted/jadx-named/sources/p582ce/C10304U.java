package p582ce;

import be.C10006p;
import com.google.android.gms.internal.cast.C16630R3;
import com.google.android.gms.internal.cast.C16707b;
import com.google.android.gms.internal.cast.C16780j0;
import com.google.android.gms.internal.cast.C16789k0;
import com.google.android.gms.internal.cast.C16821n5;
import com.google.android.gms.internal.cast.C16829o4;
import de.C18127h;
import java.util.Objects;

/* JADX INFO: renamed from: ce.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10304U extends C18127h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10312e f37794a;

    public C10304U(C10312e c10312e) {
        Objects.requireNonNull(c10312e);
        this.f37794a = c10312e;
    }

    @Override // de.C18127h.a
    public final void onStatusUpdated() {
        C10312e c10312e = this.f37794a;
        C18127h c18127h = c10312e.f37846j;
        C10006p c10006pM24132g = c18127h != null ? c18127h.m24132g() : null;
        C16821n5 c16821n5 = c10312e.f37849m;
        if (c16821n5 == null || c10006pM24132g == null) {
            return;
        }
        C16707b c16707bM20391b = c16821n5.f54654a.m20391b();
        C16829o4 c16829o4 = new C16829o4(new C16630R3(c10006pM24132g));
        C16829o4 c16829o5 = c16707bM20391b.f54515m;
        if (c16829o5 == null || c16829o5.f54667a != 2) {
            c16829o4.f54669c = c16707bM20391b.f54510h;
            c16707bM20391b.f54515m = c16829o4;
        }
    }

    @Override // de.C18127h.a
    public final void zza(String str, long j10, int i10, long j11, long j12) {
        C16821n5 c16821n5 = this.f37794a.f37849m;
        if (c16821n5 != null) {
            C16707b c16707bM20391b = c16821n5.f54654a.m20391b();
            C16780j0 c16780j0 = new C16780j0(str);
            c16780j0.f54604b = j10;
            c16780j0.f54605c = i10;
            c16780j0.f54606d = j11;
            c16780j0.f54607e = j12;
            C16789k0 c16789k0 = new C16789k0(c16780j0);
            c16789k0.f54618f = c16707bM20391b.f54510h;
            c16707bM20391b.f54506d.add(c16789k0);
        }
    }
}
