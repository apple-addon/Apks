package com.apple.android.music.player;

import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$joinMediaRemoteSession$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3958o0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f47039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f47041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f47043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f47044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f47045g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3958o0(String str, String str2, String str3, String str4, String str5, C3946m0 c3946m0, String str6, Continuation<? super C3958o0> continuation) {
        super(2, continuation);
        this.f47039a = str;
        this.f47040b = str2;
        this.f47041c = str3;
        this.f47042d = str4;
        this.f47043e = str5;
        this.f47044f = c3946m0;
        this.f47045g = str6;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3958o0(this.f47039a, this.f47040b, this.f47041c, this.f47042d, this.f47043e, this.f47044f, this.f47045g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3958o0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        C3946m0 c3946m0 = this.f47044f;
        Y9.f fVar = c3946m0.f46993i;
        if (fVar != null) {
            fVar.release();
        }
        c3946m0.f46993i = null;
        Y9.f fVar2 = new Y9.f(c3946m0.f46985a);
        Iterator<C3946m0.c> it = c3946m0.f46996m.iterator();
        while (it.hasNext()) {
            it.next().g(fVar2);
        }
        c3946m0.f46993i = fVar2;
        String strD = Oc.c.h().d();
        String strC = Oc.c.h().c();
        String str = this.f47042d;
        String str2 = str == null ? "" : str;
        String str3 = this.f47041c;
        String str4 = str3 == null ? "" : str3;
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlin.jvm.internal.l.f(uuidRandomUUID, "randomUUID(...)");
        String str5 = strD == null ? "" : strD;
        String str6 = this.f47043e;
        String str7 = str6 == null ? "" : str6;
        String str8 = this.f47045g;
        p320pa.a aVar2 = new p320pa.a(this.f47039a, this.f47040b, str2, str4, uuidRandomUUID, str5, strC, str7, str8 == null ? "" : str8);
        Y9.f fVar3 = c3946m0.f46993i;
        if (fVar3 != null) {
            aVar2.toString();
            fVar3.f26828j = false;
            p320pa.e eVar = fVar3.f26825f;
            if (eVar != null) {
                aVar2.toString();
                eVar.f68229e.b(aVar2);
            }
        }
        return Unit.f62964a;
    }
}
