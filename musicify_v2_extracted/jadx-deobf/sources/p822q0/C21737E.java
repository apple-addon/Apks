package p822q0;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p335Q.C4702d;
import p335Q.C4703e;
import p335Q.C4705g;
import p335Q.C4706h;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q0.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1", m24904f = "FloatingActionButton.kt", m24905l = {C13449BR.maskCornerRadiusBottom}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21737E extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70638a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f70639b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4709k f70640c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21774X f70641d;

    /* JADX INFO: renamed from: q0.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f70642a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4052G f70643b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21774X f70644c;

        public a(ArrayList arrayList, InterfaceC4052G interfaceC4052G, C21774X c21774x) {
            this.f70642a = arrayList;
            this.f70643b = interfaceC4052G;
            this.f70644c = c21774x;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
            boolean z10 = interfaceC4708j instanceof C4705g;
            ArrayList arrayList = this.f70642a;
            if (z10) {
                arrayList.add(interfaceC4708j);
            } else if (interfaceC4708j instanceof C4706h) {
                arrayList.remove(((C4706h) interfaceC4708j).f15763a);
            } else if (interfaceC4708j instanceof C4702d) {
                arrayList.add(interfaceC4708j);
            } else if (interfaceC4708j instanceof C4703e) {
                arrayList.remove(((C4703e) interfaceC4708j).f15757a);
            } else if (interfaceC4708j instanceof InterfaceC4711m.b) {
                arrayList.add(interfaceC4708j);
            } else if (interfaceC4708j instanceof InterfaceC4711m.c) {
                arrayList.remove(((InterfaceC4711m.c) interfaceC4708j).f15772a);
            } else if (interfaceC4708j instanceof InterfaceC4711m.a) {
                arrayList.remove(((InterfaceC4711m.a) interfaceC4708j).f15770a);
            }
            C4101g.m6221c(this.f70643b, null, null, new C21735D(this.f70644c, (InterfaceC4708j) C10083v.m14457m0(arrayList), null), 3);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21737E(InterfaceC4709k interfaceC4709k, C21774X c21774x, Continuation continuation) {
        super(2, continuation);
        this.f70640c = interfaceC4709k;
        this.f70641d = c21774x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21737E c21737e = new C21737E(this.f70640c, this.f70641d, continuation);
        c21737e.f70639b = obj;
        return c21737e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21737E) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70638a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f70639b;
            ArrayList arrayList = new ArrayList();
            C4881o0 c4881o0Mo6987c = this.f70640c.mo6987c();
            a aVar = new a(arrayList, interfaceC4052G, this.f70641d);
            this.f70638a = 1;
            c4881o0Mo6987c.getClass();
            if (C4881o0.m7109l(c4881o0Mo6987c, aVar, this) == enumC18475a) {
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
