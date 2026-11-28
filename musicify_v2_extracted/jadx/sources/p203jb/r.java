package p203jb;

import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.TokenProvider", f = "TokenProvider.kt", l = {28, 29}, m = "mut")
public final class r extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f61088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61089c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Continuation<? super r> continuation) {
        super(continuation);
        this.f61088b = sVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61087a = obj;
        this.f61089c |= Integer.MIN_VALUE;
        return this.f61088b.d(this);
    }
}
