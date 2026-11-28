package p202ja;

import O2.a;
import android.util.Base64;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.EncryptedTokenStore$writeSuspending$3", f = "EncryptedTokenStore.kt", l = {}, m = "invokeSuspend")
public final class S extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f60553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f60554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(String str, byte[] bArr, byte[] bArr2, Continuation<? super S> continuation) {
        super(2, continuation);
        this.f60552b = str;
        this.f60553c = bArr;
        this.f60554d = bArr2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        S s10 = new S(this.f60552b, this.f60553c, this.f60554d, continuation);
        s10.f60551a = obj;
        return s10;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((S) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        a aVar2 = (a) this.f60551a;
        T.f60556a.getClass();
        String str = this.f60552b;
        O2.e.a<?> aVarA = T.a(str);
        String strEncodeToString = Base64.encodeToString(this.f60553c, 0);
        aVar2.getClass();
        aVar2.i(aVarA, strEncodeToString);
        aVar2.i(T.d(str), Base64.encodeToString(this.f60554d, 0));
        return Unit.f62964a;
    }
}
