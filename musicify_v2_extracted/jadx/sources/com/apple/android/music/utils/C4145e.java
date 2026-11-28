package com.apple.android.music.utils;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppIntegrityManager$requestIntegrityToken$2", f = "AppIntegrityManager.kt", l = {42, 45}, m = "invokeSuspend")
public final class C4145e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super p020ai.q<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f51247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<String> f51248c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4145e(kotlin.jvm.internal.F<String> f10, Continuation<? super C4145e> continuation) {
        super(2, continuation);
        this.f51248c = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4145e c4145e = new C4145e(this.f51248c, continuation);
        c4145e.f51247b = obj;
        return c4145e;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super p020ai.q<? extends Unit>> continuation) {
        return ((C4145e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r8v16, types: [T, java.lang.String] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        Throwable thA;
        kotlin.jvm.internal.F<String> f10;
        Mf.c cVar;
        Object objE;
        kotlin.jvm.internal.F<String> f11;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51246a;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.jvm.internal.F<String> f12 = (kotlin.jvm.internal.F) this.f51247b;
                    p020ai.r.b(obj);
                    objE = obj;
                    f10 = f12;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f11 = (kotlin.jvm.internal.F) this.f51247b;
                    p020ai.r.b(obj);
                }
                f11.f62969a = ((Mf.b.AbstractC0119b) obj).a();
                objA = Unit.f62964a;
                thA = p020ai.q.a(objA);
                if (thA == null && (thA instanceof CancellationException)) {
                    throw thA;
                }
                return new p020ai.q(objA);
            }
            p020ai.r.b(obj);
            f10 = this.f51248c;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            synchronized (Mf.e.class) {
                try {
                    if (Mf.e.f12487b == null) {
                        Context applicationContext = contextA.getApplicationContext();
                        if (applicationContext != null) {
                            contextA = applicationContext;
                        }
                        Mf.e.f12487b = new Mf.c(contextA);
                    }
                    cVar = Mf.e.f12487b;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Mf.b bVar = (Mf.b) ((Rf.p) cVar.f12486a).o();
            kotlin.jvm.internal.l.f(bVar, "createStandard(...)");
            String str = G.f51104a;
            byte b10 = (byte) (((byte) 2) | 1);
            if (b10 != 3) {
                StringBuilder sb2 = new StringBuilder();
                if ((b10 & 1) == 0) {
                    sb2.append(" cloudProjectNumber");
                }
                if ((b10 & 2) == 0) {
                    sb2.append(" webViewRequestMode");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
            }
            Ve.k kVarA = bVar.a(new Mf.u());
            kotlin.jvm.internal.l.f(kVarA, "prepareIntegrityToken(...)");
            this.f51247b = f10;
            this.f51246a = 1;
            objE = Ji.e.e(kVarA, this);
            if (objE == aVar) {
            }
            return aVar;
            Mf.b.c cVar2 = (Mf.b.c) objE;
            int i11 = Rf.m.f18281c;
            Rf.o oVar = Rf.o.f18286g;
            if (oVar == null) {
                throw new NullPointerException("Null verdictOptOut");
            }
            Ve.F fA = cVar2.a(new Mf.v(oVar));
            kotlin.jvm.internal.l.f(fA, "request(...)");
            this.f51247b = f10;
            this.f51246a = 2;
            Object objE2 = Ji.e.e(fA, this);
            if (objE2 != aVar) {
                kotlin.jvm.internal.F<String> f13 = f10;
                obj = objE2;
                f11 = f13;
                f11.f62969a = ((Mf.b.AbstractC0119b) obj).a();
                objA = Unit.f62964a;
                thA = p020ai.q.a(objA);
                if (thA == null) {
                }
                return new p020ai.q(objA);
            }
            return aVar;
        } catch (Throwable th3) {
            objA = p020ai.r.a(th3);
        }
    }
}
