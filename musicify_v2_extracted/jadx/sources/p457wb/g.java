package p457wb;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.AuthProtocolAction", f = "AuthProtocolAction.kt", l = {28}, m = "execute")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f82255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f82256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82257c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, c cVar) {
        super(cVar);
        this.f82256b = hVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f82255a = obj;
        this.f82257c |= Integer.MIN_VALUE;
        return this.f82256b.a(null, this);
    }
}
