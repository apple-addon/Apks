package O;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: O.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", l = {BR.menuAction, BR.querySummarizationLink}, m = "dispatchMouseWheelScroll", v = 1)
public final class C1772r0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m1 f14221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.C f14222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f14224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1767o0 f14225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14226f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1772r0(C1767o0 c1767o0, p150gi.c cVar) {
        super(cVar);
        this.f14225e = c1767o0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f14224d = obj;
        this.f14226f |= Integer.MIN_VALUE;
        return C1767o0.a(this.f14225e, null, null, 0.0f, 0.0f, this);
    }
}
