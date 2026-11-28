package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiCatalogImpl", f = "MediaApiCatalogImpl.kt", l = {138, BR.gradientColorOverride, BR.hasNext, BR.hasNext}, m = "getEditorialEntities")
public final class C6838u extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f83609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83610f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6838u(D d10, c cVar) {
        super(cVar);
        this.f83609e = d10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83608d = obj;
        this.f83610f |= Integer.MIN_VALUE;
        return this.f83609e.a(null, null, null, null, null, null, this);
    }
}
