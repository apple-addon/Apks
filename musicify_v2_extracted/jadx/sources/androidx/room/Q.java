package androidx.room;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {BR.negativeOptionDrawable}, m = "syncTriggers$room_runtime_release")
public final class Q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p095e5.a f33691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I f33693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(I i10, p150gi.c cVar) {
        super(cVar);
        this.f33693c = i10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f33692b = obj;
        this.f33694d |= Integer.MIN_VALUE;
        return this.f33693c.f(this);
    }
}
