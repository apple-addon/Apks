package T4;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SeparatorState", f = "Separators.kt", l = {BR.isDescriptionEnabled, BR.isDigitalMaster, BR.isDividerVisible}, m = "onEvent")
public final class k0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.i0 f21001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.i0<Object, Object> f21003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(androidx.paging.i0 i0Var, p150gi.c cVar) {
        super(cVar);
        this.f21003c = i0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21002b = obj;
        this.f21004d |= Integer.MIN_VALUE;
        return this.f21003c.a(null, this);
    }
}
