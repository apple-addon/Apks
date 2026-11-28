package p312p1;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: p1.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", f = "PlatformTextInputModifierNode.kt", l = {BR.isHidden}, m = "startInputMethod", v = 1)
public final class C5655e0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5661h0.a f67904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67905c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5655e0(C5661h0.a aVar, c cVar) {
        super(cVar);
        this.f67904b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67903a = obj;
        this.f67905c |= Integer.MIN_VALUE;
        return this.f67904b.a(null, this);
    }
}
