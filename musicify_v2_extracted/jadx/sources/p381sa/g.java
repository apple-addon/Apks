package p381sa;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.transport.ProtoSession", f = "ProtoSession.kt", l = {97, 109}, m = "negotiateSession")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f75516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f75517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f75518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, c cVar) {
        super(cVar);
        this.f75518c = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f75517b = obj;
        this.f75519d |= Integer.MIN_VALUE;
        return f.a(this.f75518c, null, null, null, this);
    }
}
