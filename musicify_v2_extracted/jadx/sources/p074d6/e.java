package p074d6;

import X5.b;
import com.apple.android.music.playback.BR;
import p052c6.h;
import p150gi.c;
import p178i6.g;
import p178i6.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {BR.hideDivider}, m = "fetch")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f56617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f56618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f56619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f56620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f56621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public X5.c f56622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f56623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f56624h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56625j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a f56626k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, c cVar) {
        super(cVar);
        this.f56626k = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f56625j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.f56626k.d(null, null, null, null, null, this);
    }
}
