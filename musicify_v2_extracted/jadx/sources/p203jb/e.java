package p203jb;

import p150gi.c;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.AuthenticationCoordinator", f = "AuthenticationCoordinator.kt", l = {383}, m = "promptForHSA2VerificationCode")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f61036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f61037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f61039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61040e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, c cVar) {
        super(cVar);
        this.f61039d = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61038c = obj;
        this.f61040e |= Integer.MIN_VALUE;
        return this.f61039d.d(null, this);
    }
}
