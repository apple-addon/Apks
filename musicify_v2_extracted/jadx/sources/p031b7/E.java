package p031b7;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.MediaItemGenerator", f = "MediaItemGenerator.kt", l = {BR.lyricsButtonOnClickListener}, m = "fetchPageData")
public final class E extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H f35130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H f35132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35133d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(H h3, c cVar) {
        super(cVar);
        this.f35132c = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35131b = obj;
        this.f35133d |= Integer.MIN_VALUE;
        return this.f35132c.g(null, this);
    }
}
