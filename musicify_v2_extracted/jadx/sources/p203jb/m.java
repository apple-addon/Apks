package p203jb;

import Nj.r;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.BagKey;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.BagOperationCoordinator", f = "BagOperationCoordinator.kt", l = {BR.hideEndMargin, BR.hideSchedule}, m = "waitForNetworkBagRequest")
public final class m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f61067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f61068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BagKey f61069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f61070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f61071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61072f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(j jVar, c cVar) {
        super(cVar);
        this.f61071e = jVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61070d = obj;
        this.f61072f |= Integer.MIN_VALUE;
        return this.f61071e.c(null, null, null, null, this);
    }
}
