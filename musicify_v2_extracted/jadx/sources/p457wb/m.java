package p457wb;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.GoToButtonAction", f = "GoToButtonAction.kt", l = {29}, m = "execute")
public final class m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f82268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f82269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f82270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f82271d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, c cVar) {
        super(cVar);
        this.f82270c = nVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f82269b = obj;
        this.f82271d |= Integer.MIN_VALUE;
        return this.f82270c.a(null, this);
    }
}
