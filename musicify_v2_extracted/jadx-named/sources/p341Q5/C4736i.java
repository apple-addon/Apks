package p341Q5;

import ai.C8541r;
import android.content.Context;
import android.net.ConnectivityManager;
import bi.C10075n;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p362R5.C5024d;
import p362R5.C5025e;
import p362R5.C5027g;
import p362R5.C5028h;
import p362R5.C5029i;
import p362R5.C5030j;
import p362R5.C5031k;
import p362R5.InterfaceC5026f;
import p376Rj.C5499n;
import p383S5.AbstractC5742i;
import p383S5.C5749p;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Q5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4736i {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC5026f> f15878a;

    /* JADX INFO: renamed from: Q5.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC4864g<AbstractC4729b> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4864g[] f15879a;

        /* JADX INFO: renamed from: Q5.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26004a implements InterfaceC21222a<AbstractC4729b[]> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4864g[] f15880a;

            public C26004a(InterfaceC4864g[] interfaceC4864gArr) {
                this.f15880a = interfaceC4864gArr;
            }

            @Override // p803oi.InterfaceC21222a
            public final AbstractC4729b[] invoke() {
                return new AbstractC4729b[this.f15880a.length];
            }
        }

        /* JADX INFO: renamed from: Q5.i$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", m24904f = "WorkConstraintsTracker.kt", m24905l = {C13449BR.menuAction}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AbstractC4729b>, AbstractC4729b[], Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f15881a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ InterfaceC4866h f15882b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object[] f15883c;

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super AbstractC4729b> interfaceC4866h, AbstractC4729b[] abstractC4729bArr, Continuation<? super Unit> continuation) {
                b bVar = new b(3, continuation);
                bVar.f15882b = interfaceC4866h;
                bVar.f15883c = abstractC4729bArr;
                return bVar.invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                AbstractC4729b abstractC4729b;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f15881a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4866h interfaceC4866h = this.f15882b;
                    AbstractC4729b[] abstractC4729bArr = (AbstractC4729b[]) this.f15883c;
                    int length = abstractC4729bArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            abstractC4729b = null;
                            break;
                        }
                        abstractC4729b = abstractC4729bArr[i11];
                        if (!C19981l.m26521c(abstractC4729b, AbstractC4729b.a.f15854a)) {
                            break;
                        }
                        i11++;
                    }
                    if (abstractC4729b == null) {
                        abstractC4729b = AbstractC4729b.a.f15854a;
                    }
                    this.f15881a = 1;
                    if (interfaceC4866h.emit(abstractC4729b, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        public a(InterfaceC4864g[] interfaceC4864gArr) {
            this.f15879a = interfaceC4864gArr;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super AbstractC4729b> interfaceC4866h, Continuation continuation) {
            InterfaceC4864g[] interfaceC4864gArr = this.f15879a;
            Object objM8118a = C5499n.m8118a(interfaceC4866h, continuation, new C26004a(interfaceC4864gArr), new b(3, null), interfaceC4864gArr);
            return objM8118a == EnumC18475a.COROUTINE_SUSPENDED ? objM8118a : Unit.f64582a;
        }
    }

    public C4736i(C5749p trackers) {
        C19981l.m26525g(trackers, "trackers");
        C5024d c5024d = new C5024d(trackers.f19387b);
        C5025e c5025e = new C5025e(trackers.f19388c);
        C5031k c5031k = new C5031k(trackers.f19390e);
        AbstractC5742i<C4733f> abstractC5742i = trackers.f19389d;
        C5027g c5027g = new C5027g(abstractC5742i);
        C5030j c5030j = new C5030j(abstractC5742i);
        C5029i c5029i = new C5029i(abstractC5742i);
        C5028h c5028h = new C5028h(abstractC5742i);
        int i10 = C4738k.f15890a;
        Context context = trackers.f19386a;
        C19981l.m26525g(context, "context");
        Object systemService = context.getSystemService("connectivity");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f15878a = C10075n.m14356P(new InterfaceC5026f[]{c5024d, c5025e, c5031k, c5027g, c5030j, c5029i, c5028h, new C4732e((ConnectivityManager) systemService)});
    }
}
