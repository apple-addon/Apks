package p993z9;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25927m;
import p292Nj.C4111l;
import p355Qj.C4854b;
import p475Wh.C7482a;
import p558b0.C9718s1;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25772j {

    /* JADX INFO: renamed from: z9.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.others.SuspendableUtilsKt", m24904f = "SuspendableUtils.kt", m24905l = {39}, m24906m = "toSuspendableOrElse")
    public static final class a<T> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC21233l f89259a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f89260b;

        /* JADX INFO: renamed from: c */
        public int f89261c;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f89260b = obj;
            this.f89261c |= Integer.MIN_VALUE;
            return C25772j.m32195c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C4854b m32193a(AbstractC25923i abstractC25923i) {
        C19981l.m26525g(abstractC25923i, "<this>");
        return C12947Q0.m16678h(new C25770h(abstractC25923i, null));
    }

    /* JADX INFO: renamed from: b */
    public static final Object m32194b(AbstractC25927m abstractC25927m, AbstractC18775c abstractC18775c) {
        int i10 = 1;
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l.m6245s();
        if (abstractC25927m == null) {
            c4111l.resumeWith(C8541r.m11033a(new IllegalStateException("toSuspendable() received a null Single; nothing to await")));
        } else {
            C25771i c25771i = new C25771i(c4111l);
            c4111l.m6247u(new C9718s1(c25771i, i10));
            abstractC25927m.m32294i(C7482a.f25399c).mo32290b(c25771i);
        }
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final <T> Object m32195c(AbstractC25927m<T> abstractC25927m, InterfaceC21233l<? super Throwable, ? extends T> interfaceC21233l, Continuation<? super T> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f89261c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f89261c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f89260b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f89261c;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC21233l interfaceC21233l2 = aVar.f89259a;
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            aVar.f89259a = interfaceC21233l;
            aVar.f89261c = 1;
            Object objM32194b = m32194b(abstractC25927m, aVar);
            return objM32194b == enumC18475a ? enumC18475a : objM32194b;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            return interfaceC21233l.invoke(e10);
        }
    }
}
