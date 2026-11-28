package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiCatalogImpl", f = "MediaApiCatalogImpl.kt", l = {BR.explanation, BR.fullName, BR.hasArtistLink, BR.hasArtistLink}, m = "getEntityByCustomPath")
public final class A extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f83022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83023f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(D d10, c cVar) {
        super(cVar);
        this.f83022e = d10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83021d = obj;
        this.f83023f |= Integer.MIN_VALUE;
        return this.f83022e.b(null, null, null, null, null, null, this);
    }
}
