package com.apple.android.music.utils;

import Nj.C1709l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f51162a;

        public a(b bVar) {
            this.f51162a = bVar;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            this.f51162a.dispose();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1709l f51163c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1709l c1709l) {
            super(0);
            this.f51163c = c1709l;
        }

        @Override // p522zh.o
        public final void onError(Throwable e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            e10.getMessage();
            C1709l c1709l = this.f51163c;
            if (c1709l.isActive()) {
                c1709l.resumeWith(p020ai.r.a(e10));
            } else {
                e10.getMessage();
            }
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T result) {
            kotlin.jvm.internal.l.g(result, "result");
            C1709l c1709l = this.f51163c;
            if (c1709l.isActive()) {
                c1709l.resumeWith(result);
            }
        }
    }

    public static final <T> Object a(p522zh.m<T> mVar, Continuation<? super T> continuation) throws Exception {
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(continuation));
        c1709l.s();
        if (mVar == null) {
            c1709l.resumeWith(p020ai.r.a(new IllegalStateException("toSuspendable() received a null Single; nothing to await")));
        } else {
            b bVar = new b(c1709l);
            c1709l.u(new a(bVar));
            mVar.i(Wh.a.f25062c).b(bVar);
        }
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }
}
