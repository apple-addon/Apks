package p057cb;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: cb.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.social.screens.ProfileEditContentKt$ProfileEditContent$1$1", f = "ProfileEditContent.kt", l = {}, m = "invokeSuspend")
public final class C3191v extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Boolean, Boolean, Unit> f37157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37159c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3191v(p<? super Boolean, ? super Boolean, Unit> pVar, String str, String str2, Continuation<? super C3191v> continuation) {
        super(2, continuation);
        this.f37157a = pVar;
        this.f37158b = str;
        this.f37159c = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3191v(this.f37157a, this.f37158b, this.f37159c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3191v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        this.f37157a.invoke(Boolean.valueOf(this.f37158b.length() > 0), Boolean.valueOf(this.f37159c.length() > 0));
        return Unit.f62964a;
    }
}
