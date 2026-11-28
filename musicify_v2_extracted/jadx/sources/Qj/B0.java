package Qj;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {BR.subText, BR.subtitleResId}, m = "onSubscription")
public final class B0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0 f15927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rj.w f15928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f15929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0<Object> f15930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15931e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(C0 c10, p150gi.c cVar) {
        super(cVar);
        this.f15930d = c10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f15929c = obj;
        this.f15931e |= Integer.MIN_VALUE;
        return this.f15930d.c(this);
    }
}
