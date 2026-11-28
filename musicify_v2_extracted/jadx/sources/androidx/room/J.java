package androidx.room;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {BR.timeCaption, BR.totalTime}, m = "checkInvalidatedTables")
public final class J extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f33633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I f33635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33636d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(I i10, p150gi.c cVar) {
        super(cVar);
        this.f33635c = i10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f33634b = obj;
        this.f33636d |= Integer.MIN_VALUE;
        return I.a(this.f33635c, null, this);
    }
}
