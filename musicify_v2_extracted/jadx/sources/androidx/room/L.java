package androidx.room;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {BR.spotlightTitle}, m = "notifyInvalidation")
public final class L extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f33653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p095e5.a f33654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I f33656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33657e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(I i10, p150gi.c cVar) {
        super(cVar);
        this.f33656d = i10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f33655c = obj;
        this.f33657e |= Integer.MIN_VALUE;
        return I.b(this.f33656d, this);
    }
}
