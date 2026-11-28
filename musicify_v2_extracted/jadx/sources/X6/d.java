package X6;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.account.AccountCoordinator", f = "AccountCoordinator.kt", l = {BR.horizontalMargin, BR.indicatorColor}, m = "signOut")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f25861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25862c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, p150gi.c cVar) {
        super(cVar);
        this.f25861b = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f25860a = obj;
        this.f25862c |= Integer.MIN_VALUE;
        return this.f25861b.d(this);
    }
}
