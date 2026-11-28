package p515z9;

import Nj.C1709l;
import Qj.C1823b;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.library3.W;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p024b0.C3041s1;
import p150gi.c;
import p150gi.e;
import p308oi.l;
import p522zh.i;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.mediaapi.others.SuspendableUtilsKt", f = "SuspendableUtils.kt", l = {39}, m = "toSuspendableOrElse")
    public static final class a<T> extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f87313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f87314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f87315c;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f87314b = obj;
            this.f87315c |= Integer.MIN_VALUE;
            return j.c(null, null, this);
        }
    }

    public static final C1823b a(i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return Q0.h(new h(iVar, null));
    }

    public static final Object b(m mVar, c cVar) {
        int i10 = 1;
        C1709l c1709l = new C1709l(1, W.c(cVar));
        c1709l.s();
        if (mVar == null) {
            c1709l.resumeWith(r.a(new IllegalStateException("toSuspendable() received a null Single; nothing to await")));
        } else {
            i iVar = new i(c1709l);
            c1709l.u(new C3041s1(iVar, i10));
            mVar.i(Wh.a.f25062c).b(iVar);
        }
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object c(m<T> mVar, l<? super Throwable, ? extends T> lVar, Continuation<? super T> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f87315c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f87315c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f87314b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f87315c;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l lVar2 = aVar.f87313a;
                r.b(obj);
                return obj;
            }
            r.b(obj);
            aVar.f87313a = lVar;
            aVar.f87315c = 1;
            Object objB = b(mVar, aVar);
            return objB == aVar2 ? aVar2 : objB;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            return lVar.invoke(e10);
        }
    }
}
