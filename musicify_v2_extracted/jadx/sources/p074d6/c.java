package p074d6;

import com.apple.android.music.playback.BR;
import kotlin.jvm.internal.F;
import p150gi.e;
import p178i6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {126, 130, BR.foregroundDrawable}, m = "execute")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f56599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f56600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f56601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f56602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F f56603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F f56604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F f56605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f56606h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56607j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a f56608k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, p150gi.c cVar) {
        super(cVar);
        this.f56608k = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f56607j = obj;
        this.l |= Integer.MIN_VALUE;
        return a.c(this.f56608k, null, null, null, null, this);
    }
}
