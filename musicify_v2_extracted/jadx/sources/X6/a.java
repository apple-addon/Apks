package X6;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.account.AccountCoordinator", f = "AccountCoordinator.kt", l = {135, BR.fullName}, m = "doSignIn")
public final class a extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f25845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f25846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25847e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, p150gi.c cVar) {
        super(cVar);
        this.f25846d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f25845c = obj;
        this.f25847e |= Integer.MIN_VALUE;
        e eVar = e.f25863a;
        return this.f25846d.a(null, null, this);
    }
}
