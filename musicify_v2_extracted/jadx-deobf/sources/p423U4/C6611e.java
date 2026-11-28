package p423U4;

import androidx.paging.AbstractC9304Y;
import androidx.paging.C9302W;
import androidx.paging.C9346y;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4879n0;
import p402T4.C6333n;
import p625ei.InterfaceC18310e;
import p808p1.C21414T;
import p984z0.C25512C0;

/* JADX INFO: renamed from: U4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6611e<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4864g<C9302W<T>> f22347a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f22348b;

    /* JADX INFO: renamed from: c */
    public final a f22349c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f22350d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f22351e;

    /* JADX INFO: renamed from: U4.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9304Y<T> {

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C6611e<T> f22352m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6611e<T> c6611e, InterfaceC18310e interfaceC18310e, C9302W<T> c9302w) {
            super(interfaceC18310e, c9302w);
            this.f22352m = c6611e;
        }

        @Override // androidx.paging.AbstractC9304Y
        /* JADX INFO: renamed from: b */
        public final Unit mo8961b() {
            C6611e<T> c6611e = this.f22352m;
            c6611e.f22350d.setValue(c6611e.f22349c.m13187c());
            return Unit.f64582a;
        }
    }

    public C6611e(InterfaceC4864g<C9302W<T>> flow) {
        C19981l.m26525g(flow, "flow");
        this.f22347a = flow;
        InterfaceC18310e interfaceC18310e = (InterfaceC18310e) C21414T.f69521x.getValue();
        this.f22348b = interfaceC18310e;
        a aVar = new a(this, interfaceC18310e, flow instanceof InterfaceC4879n0 ? (C9302W) C10083v.m14448d0(((InterfaceC4879n0) flow).mo7097d()) : null);
        this.f22349c = aVar;
        this.f22350d = C0558f.m1093h(aVar.m13187c());
        C6333n c6333n = (C6333n) aVar.f33164k.f16334a.getValue();
        if (c6333n == null) {
            C9346y c9346y = C6614h.f22363a;
            c6333n = new C6333n(c9346y.f33379a, c9346y.f33380b, c9346y.f33381c, c9346y, null);
        }
        this.f22351e = C0558f.m1093h(c6333n);
    }

    /* JADX INFO: renamed from: a */
    public final Object m8960a(AbstractC18781i abstractC18781i) {
        Object objCollect = this.f22349c.f33164k.f16334a.collect(new C4853a0.a(new C6609c(this)), abstractC18781i);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objCollect != enumC18475a) {
            objCollect = Unit.f64582a;
        }
        return objCollect == enumC18475a ? objCollect : Unit.f64582a;
    }
}
