package com.apple.android.music.utils;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25927m;
import p292Nj.C4111l;
import p394Sh.AbstractC6206b;
import p475Wh.C7482a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.utils.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15515P0 {

    /* JADX INFO: renamed from: com.apple.android.music.utils.P0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f52542a;

        public a(b bVar) {
            this.f52542a = bVar;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            this.f52542a.dispose();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.P0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC6206b {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4111l f52543c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4111l c4111l) {
            super(0);
            this.f52543c = c4111l;
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable e10) {
            C19981l.m26525g(e10, "e");
            e10.getMessage();
            C4111l c4111l = this.f52543c;
            if (c4111l.isActive()) {
                c4111l.resumeWith(C8541r.m11033a(e10));
            } else {
                e10.getMessage();
            }
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T result) {
            C19981l.m26525g(result, "result");
            C4111l c4111l = this.f52543c;
            if (c4111l.isActive()) {
                c4111l.resumeWith(result);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> Object m19376a(AbstractC25927m<T> abstractC25927m, Continuation<? super T> continuation) throws Exception {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        if (abstractC25927m == null) {
            c4111l.resumeWith(C8541r.m11033a(new IllegalStateException("toSuspendable() received a null Single; nothing to await")));
        } else {
            b bVar = new b(c4111l);
            c4111l.m6247u(new a(bVar));
            abstractC25927m.m32294i(C7482a.f25399c).mo32290b(bVar);
        }
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }
}
