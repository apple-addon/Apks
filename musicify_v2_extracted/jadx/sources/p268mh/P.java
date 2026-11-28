package p268mh;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "dev.chrisbanes.haze.RenderScriptBlurEffect", f = "RenderScriptBlurEffect.kt", l = {BR.iconDrawable, BR.imageWidth}, m = "updateSurface")
public final class P extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public M f65521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f65522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f65523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f65524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f65525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f65526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f65527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f65528h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ M f65529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f65530k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(M m10, c cVar) {
        super(cVar);
        this.f65529j = m10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65528h = obj;
        this.f65530k |= Integer.MIN_VALUE;
        return M.c(this.f65529j, null, 0.0f, this);
    }
}
