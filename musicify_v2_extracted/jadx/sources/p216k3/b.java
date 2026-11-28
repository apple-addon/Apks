package p216k3;

import android.content.Context;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", l = {BR.hideTitle}, m = "deleteStore", v = 1)
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f61839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f61840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f61841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Zj.c f61842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f61843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f61844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61845g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, c cVar) {
        super(cVar);
        this.f61844f = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61843e = obj;
        this.f61845g |= Integer.MIN_VALUE;
        return this.f61844f.b(null, null, null, this);
    }
}
