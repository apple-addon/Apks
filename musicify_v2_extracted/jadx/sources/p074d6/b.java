package p074d6;

import Z5.i;
import com.apple.android.music.playback.BR;
import p052c6.m;
import p150gi.c;
import p150gi.e;
import p178i6.g;
import p178i6.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {BR.isActionModeActive}, m = "decode")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f56588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f56589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X5.b f56590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f56591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f56592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f56593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public X5.c f56594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f56595h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f56596j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f56597k;
    public final /* synthetic */ a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f56598x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, c cVar) {
        super(cVar);
        this.l = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f56597k = obj;
        this.f56598x |= Integer.MIN_VALUE;
        return a.b(this.l, null, null, null, null, null, null, this);
    }
}
