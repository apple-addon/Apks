package p203jb;

import com.apple.android.music.storeapi.model.ErrorCode;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.AuthenticationCoordinator", f = "AuthenticationCoordinator.kt", l = {64, 80}, m = "performAuthentication")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f61027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorCode f61028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f61030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61031e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, p150gi.c cVar) {
        super(cVar);
        this.f61030d = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61029c = obj;
        this.f61031e |= Integer.MIN_VALUE;
        return this.f61030d.b(false, this);
    }
}
