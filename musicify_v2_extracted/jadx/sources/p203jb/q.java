package p203jb;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.TokenProvider", f = "TokenProvider.kt", l = {88}, m = "jwt")
public final class q extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f61082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f61083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f61085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, c cVar) {
        super(cVar);
        this.f61085d = sVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61084c = obj;
        this.f61086e |= Integer.MIN_VALUE;
        return this.f61085d.c(this);
    }
}
