package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p295O1.C4305s;
import p663h1.InterfaceC18861a;

/* JADX INFO: renamed from: O.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4185V0 implements InterfaceC18861a {

    /* JADX INFO: renamed from: a */
    public final C4232m1 f14077a;

    /* JADX INFO: renamed from: b */
    public boolean f14078b;

    /* JADX INFO: renamed from: O.V0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", m24904f = "Scrollable.kt", m24905l = {977}, m24906m = "onPostFling-RZ2iAVY", m24907v = 1)
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public long f14079a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f14080b;

        /* JADX INFO: renamed from: d */
        public int f14082d;

        public a(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f14080b = obj;
            this.f14082d |= Integer.MIN_VALUE;
            return C4185V0.this.mo6357z(0L, 0L, this);
        }
    }

    public C4185V0(C4232m1 c4232m1, boolean z10) {
        this.f14077a = c4232m1;
        this.f14078b = z10;
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: w0 */
    public final long mo6356w0(int i10, long j10, long j11) {
        if (!this.f14078b) {
            return 0L;
        }
        C4232m1 c4232m1 = this.f14077a;
        if (c4232m1.f14268a.mo4864b()) {
            return 0L;
        }
        return c4232m1.m6393h(c4232m1.m6389d(c4232m1.f14268a.mo4867e(c4232m1.m6389d(c4232m1.m6392g(j11)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: z */
    public final Object mo6357z(long j10, long j11, Continuation<? super C4305s> continuation) throws Throwable {
        a aVar;
        long jM6528d;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f14082d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f14082d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((AbstractC18775c) continuation);
            }
        } else {
            aVar = new a((AbstractC18775c) continuation);
        }
        Object objM6386a = aVar.f14080b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f14082d;
        if (i11 == 0) {
            C8541r.m11034b(objM6386a);
            jM6528d = 0;
            if (this.f14078b) {
                C4232m1 c4232m1 = this.f14077a;
                if (!c4232m1.f14276i) {
                    aVar.f14079a = j11;
                    aVar.f14082d = 1;
                    objM6386a = c4232m1.m6386a(j11, aVar);
                    if (objM6386a == enumC18475a) {
                        return enumC18475a;
                    }
                }
                jM6528d = C4305s.m6528d(j11, jM6528d);
            }
            return new C4305s(jM6528d);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j11 = aVar.f14079a;
        C8541r.m11034b(objM6386a);
        jM6528d = ((C4305s) objM6386a).f14596a;
        jM6528d = C4305s.m6528d(j11, jM6528d);
        return new C4305s(jM6528d);
    }
}
