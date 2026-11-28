package p712ja;

import ai.C8541r;
import android.util.Base64;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.EncryptedTokenStore$writeSuspending$3", m24904f = "EncryptedTokenStore.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19400S extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62126a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f62127b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte[] f62128c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ byte[] f62129d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19400S(String str, byte[] bArr, byte[] bArr2, Continuation<? super C19400S> continuation) {
        super(2, continuation);
        this.f62127b = str;
        this.f62128c = bArr;
        this.f62129d = bArr2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19400S c19400s = new C19400S(this.f62127b, this.f62128c, this.f62129d, continuation);
        c19400s.f62126a = obj;
        return c19400s;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C19400S) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306a = (C4306a) this.f62126a;
        C19402T.f62131a.getClass();
        String str = this.f62127b;
        AbstractC4310e.a<?> aVarM25706a = C19402T.m25706a(str);
        String strEncodeToString = Base64.encodeToString(this.f62128c, 0);
        c4306a.getClass();
        c4306a.m6538i(aVarM25706a, strEncodeToString);
        c4306a.m6538i(C19402T.m25708d(str), Base64.encodeToString(this.f62129d, 0));
        return Unit.f64582a;
    }
}
