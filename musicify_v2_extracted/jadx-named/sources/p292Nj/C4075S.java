package p292Nj;

import ai.C8531h;
import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4075S {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final EnumC18475a m6177a(AbstractC18775c abstractC18775c) {
        C4072Q c4072q;
        if (abstractC18775c instanceof C4072Q) {
            c4072q = (C4072Q) abstractC18775c;
            int i10 = c4072q.f13754b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4072q.f13754b = i10 - Integer.MIN_VALUE;
            } else {
                c4072q = new C4072Q(abstractC18775c);
            }
        } else {
            c4072q = new C4072Q(abstractC18775c);
        }
        Object obj = c4072q.f13753a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4072q.f13754b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c4072q.f13754b = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(c4072q));
            c4111l.m6245s();
            if (c4111l.m6244r() == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }

    /* JADX INFO: renamed from: b */
    public static final Object m6178b(long j10, Continuation<? super Unit> continuation) throws Throwable {
        if (j10 <= 0) {
            return Unit.f64582a;
        }
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        if (j10 < Long.MAX_VALUE) {
            m6180d(c4111l.f13815e).mo6173n(j10, c4111l);
        }
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m6179c(long j10, AbstractC18781i abstractC18781i) throws Throwable {
        Object objM6178b = m6178b(m6181e(j10), abstractC18781i);
        return objM6178b == EnumC18475a.COROUTINE_SUSPENDED ? objM6178b : Unit.f64582a;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4070P m6180d(InterfaceC18310e interfaceC18310e) {
        InterfaceC18310e.a aVar = interfaceC18310e.get(InterfaceC18309d.a.f58861a);
        InterfaceC4070P interfaceC4070P = aVar instanceof InterfaceC4070P ? (InterfaceC4070P) aVar : null;
        return interfaceC4070P == null ? C4064M.f13747a : interfaceC4070P;
    }

    /* JADX INFO: renamed from: e */
    public static final long m6181e(long j10) {
        int i10 = C2035a.f6615d;
        boolean z10 = j10 > 0;
        if (z10) {
            return C2035a.m3373n(C2035a.m3378s(j10, C1710a.m2908v(999999L, EnumC2037c.NANOSECONDS)));
        }
        if (z10) {
            throw new C8537n();
        }
        return 0L;
    }
}
