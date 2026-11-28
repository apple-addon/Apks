package p031b7;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.horizontalPadding}, m = "fetchStation")
public final class S extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y f35201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35202c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(Y y10, c cVar) {
        super(cVar);
        this.f35201b = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35200a = obj;
        this.f35202c |= Integer.MIN_VALUE;
        return this.f35201b.j(null, this);
    }
}
