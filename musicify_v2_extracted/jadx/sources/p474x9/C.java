package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiCatalogImpl", f = "MediaApiCatalogImpl.kt", l = {140, BR.hasCollab, BR.hasPrevious, BR.hasPrevious}, m = "getResourceTypedEntities")
public final class C extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f83049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83050f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d10, c cVar) {
        super(cVar);
        this.f83049e = d10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83048d = obj;
        this.f83050f |= Integer.MIN_VALUE;
        return this.f83049e.e(null, null, null, null, null, null, this);
    }
}
