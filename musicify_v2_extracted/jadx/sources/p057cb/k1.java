package p057cb;

import Qj.j0;
import android.graphics.drawable.Icon;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction;
import kotlin.Unit;
import p132g0.B;
import p308oi.l;
import p308oi.p;
import p456wa.C6703v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k1 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37047c;

    public /* synthetic */ k1(int i10, int i11, Object obj, Object obj2) {
        this.f37045a = i11;
        this.f37046b = obj;
        this.f37047c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37045a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(1);
                l1.c((String) this.f37046b, (String) this.f37047c, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
            case 1:
                return PlayStoreBuyAction.Companion.makeFactory$lambda$1((AMSKit) this.f37046b, (j0) this.f37047c, (AMSAnyMap) obj, (WebClientContext) obj2);
            case 2:
                ((Integer) obj2).getClass();
                int iM2 = o.m(49);
                ((B) this.f37046b).b((Icon) this.f37047c, (InterfaceC6988n) obj, iM2);
                return Unit.f62964a;
            default:
                ((Integer) obj2).getClass();
                int iM3 = o.m(7);
                C6703v.f((MusicSummaries) this.f37046b, (l) this.f37047c, (InterfaceC6988n) obj, iM3);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ k1(AMSKit aMSKit, j0 j0Var) {
        this.f37045a = 1;
        this.f37046b = aMSKit;
        this.f37047c = j0Var;
    }
}
