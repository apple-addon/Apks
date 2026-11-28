package p154h1;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", l = {BR.invitee_first_name}, m = "dispatchPreFling-QWom1Mo", v = 1)
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f59016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59017c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, c cVar) {
        super(cVar);
        this.f59016b = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f59015a = obj;
        this.f59017c |= Integer.MIN_VALUE;
        return this.f59016b.b(0L, this);
    }
}
