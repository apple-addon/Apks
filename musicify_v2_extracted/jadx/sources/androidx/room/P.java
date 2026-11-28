package androidx.room;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {BR.profileUserName}, m = "stopTrackingTable")
public final class P extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2984s f33683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f33685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f33688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ I f33689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33690h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(I i10, p150gi.c cVar) {
        super(cVar);
        this.f33689g = i10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f33688f = obj;
        this.f33690h |= Integer.MIN_VALUE;
        return I.d(this.f33689g, null, 0, this);
    }
}
