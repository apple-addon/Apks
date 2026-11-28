package ng;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.RadioStation;
import p315P0.C4569o;
import p350Qe.C4788a;
import p371Re.C5130D1;
import p434Uf.AbstractC6772L;

/* JADX INFO: renamed from: ng.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20872b implements C4788a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20873c f67716a;

    public C20872b(C20873c c20873c) {
        this.f67716a = c20873c;
    }

    @Override // p371Re.InterfaceC5150H1
    /* JADX INFO: renamed from: a */
    public final void mo7455a(long j10, Bundle bundle, String str, String str2) {
        C20873c c20873c = this.f67716a;
        if (c20873c.f67717a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            AbstractC6772L<String> abstractC6772L = C20871a.f67712a;
            String strM6876q = C4569o.m6876q(str2, C5130D1.f17441d, C5130D1.f17439b);
            if (strM6876q != null) {
                str2 = strM6876q;
            }
            bundle2.putString(RadioStation.Relationship.EVENTS, str2);
            c20873c.f67718b.m439e(bundle2);
        }
    }
}
