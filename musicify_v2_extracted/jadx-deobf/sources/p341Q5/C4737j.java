package p341Q5;

import ai.C8541r;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p362R5.InterfaceC5026f;
import p424U5.C6665z;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Q5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", m24904f = "WorkConstraintsTracker.kt", m24905l = {67}, m24906m = "invokeSuspend")
public final class C4737j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15884a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4736i f15885b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6665z f15886c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4734g f15887d;

    /* JADX INFO: renamed from: Q5.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4734g f15888a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6665z f15889b;

        public a(InterfaceC4734g interfaceC4734g, C6665z c6665z) {
            this.f15888a = interfaceC4734g;
            this.f15889b = c6665z;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C6665z c6665z = this.f15889b;
            this.f15888a.mo6726c(c6665z, (AbstractC4729b) obj);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4737j(C4736i c4736i, C6665z c6665z, InterfaceC4734g interfaceC4734g, Continuation<? super C4737j> continuation) {
        super(2, continuation);
        this.f15885b = c4736i;
        this.f15886c = c6665z;
        this.f15887d = interfaceC4734g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4737j(this.f15885b, this.f15886c, this.f15887d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4737j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15884a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C6665z spec = this.f15886c;
            C4736i c4736i = this.f15885b;
            c4736i.getClass();
            C19981l.m26525g(spec, "spec");
            List<InterfaceC5026f> list = c4736i.f15878a;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((InterfaceC5026f) obj2).mo7024a(spec)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InterfaceC5026f) it.next()).mo7025b(spec.f22461j));
            }
            InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new C4736i.a((InterfaceC4864g[]) C10083v.m14426M0(arrayList2).toArray(new InterfaceC4864g[0])));
            a aVar = new a(this.f15887d, spec);
            this.f15884a = 1;
            if (interfaceC4864gM16685o.collect(aVar, this) == enumC18475a) {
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
