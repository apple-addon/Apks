package p154h1;

import com.apple.android.music.playback.BR;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", l = {BR.isExplanationVisible, 224}, m = "dispatchPostFling-RZ2iAVY", v = 1)
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f59013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59014c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f59013b = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f59012a = obj;
        this.f59014c |= Integer.MIN_VALUE;
        return this.f59013b.a(0L, 0L, this);
    }
}
