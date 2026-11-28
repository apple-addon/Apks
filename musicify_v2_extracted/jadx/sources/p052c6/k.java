package p052c6;

import jk.C5165d;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.fetch.HttpUriFetcher", f = "HttpUriFetcher.kt", l = {224}, m = "executeNetworkRequest")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f36595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36596c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar, c cVar) {
        super(cVar);
        this.f36595b = jVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f36594a = obj;
        this.f36596c |= Integer.MIN_VALUE;
        C5165d c5165d = j.f36578f;
        return this.f36595b.b(null, this);
    }
}
