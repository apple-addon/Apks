package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.helpers.PinsHelper", f = "PinsHelper.kt", l = {84}, m = "submitPinsChanges")
public final class r extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f4138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4139c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q qVar, p150gi.c cVar) {
        super(cVar);
        this.f4138b = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4137a = obj;
        this.f4139c |= Integer.MIN_VALUE;
        return this.f4138b.b(null, null, this);
    }
}
