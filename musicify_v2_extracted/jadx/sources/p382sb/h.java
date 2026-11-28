package p382sb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.Request;
import jk.A;
import kotlin.jvm.internal.F;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.networking.client.NetClientImpl_OkHttp", f = "NetClientImpl_OkHttp.kt", l = {BR.rootPaddingTop}, m = "sendRequest")
public final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f75580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Request f75581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f75582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F f75583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F f75584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f75585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f75586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f75587h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar, c cVar) {
        super(cVar);
        this.f75586g = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f75585f = obj;
        this.f75587h |= Integer.MIN_VALUE;
        return this.f75586g.a(null, this);
    }
}
