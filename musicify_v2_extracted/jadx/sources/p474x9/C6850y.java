package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiCatalogImpl", f = "MediaApiCatalogImpl.kt", l = {BR.explanation, BR.fullName, BR.hasArtistLink, BR.hasArtistLink}, m = "getEntity")
public final class C6850y extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f83663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83664f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6850y(D d10, c cVar) {
        super(cVar);
        this.f83663e = d10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83662d = obj;
        this.f83664f |= Integer.MIN_VALUE;
        return this.f83663e.d(null, null, null, null, null, null, null, null, this);
    }
}
