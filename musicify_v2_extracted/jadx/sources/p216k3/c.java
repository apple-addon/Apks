package p216k3;

import com.apple.android.music.playback.BR;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", l = {BR.hideTitle, 140}, m = "getDataStore", v = 1)
public final class c<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f61846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f61847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f61848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Zj.c f61849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f61850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f61851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61852g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, p150gi.c cVar) {
        super(cVar);
        this.f61851f = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61850e = obj;
        this.f61852g |= Integer.MIN_VALUE;
        f fVar = f.f61860a;
        return this.f61851f.c(null, null, null, this);
    }
}
