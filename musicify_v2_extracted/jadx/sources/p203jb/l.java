package p203jb;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.BagOperationCoordinator", f = "BagOperationCoordinator.kt", l = {BR.extendGradientColor}, m = "waitForInFlightBagRequest")
public final class l extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f61062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f61063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f61065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61066e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar, c cVar) {
        super(cVar);
        this.f61065d = jVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61064c = obj;
        this.f61066e |= Integer.MIN_VALUE;
        return this.f61065d.b(null, this);
    }
}
