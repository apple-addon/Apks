package p457wb;

import p150gi.c;
import p150gi.e;
import p476xb.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.ReAuthOn403ProtocolAction", f = "ReAuthOn403ProtocolAction.kt", l = {51}, m = "execute")
public final class x extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f82291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f82292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f82293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f82294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(v vVar, c cVar) {
        super(cVar);
        this.f82293c = vVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f82292b = obj;
        this.f82294d |= Integer.MIN_VALUE;
        return this.f82293c.a(null, this);
    }
}
