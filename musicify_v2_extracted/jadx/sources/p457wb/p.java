package p457wb;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.OpenCommerceUrlAction", f = "OpenCommerceUrlAction.kt", l = {63}, m = "execute")
public final class p extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f82275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f82276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f82277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f82278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, c cVar) {
        super(cVar);
        this.f82277c = rVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f82276b = obj;
        this.f82278d |= Integer.MIN_VALUE;
        return this.f82277c.a(null, this);
    }
}
