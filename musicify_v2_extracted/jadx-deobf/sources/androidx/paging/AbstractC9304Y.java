package androidx.paging;

import ai.C8541r;
import android.os.Build;
import android.util.Log;
import bi.C10080s;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1728s;
import p334Pj.EnumC4675a;
import p355Qj.C4875l0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p402T4.C6283B;
import p402T4.C6314d0;
import p402T4.C6342r0;
import p402T4.InterfaceC6357z;
import p402T4.InterfaceC6358z0;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.paging.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9304Y<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f33154a;

    /* JADX INFO: renamed from: b */
    public C9284F.b f33155b;

    /* JADX INFO: renamed from: c */
    public InterfaceC6358z0 f33156c;

    /* JADX INFO: renamed from: d */
    public C9298S<T> f33157d;

    /* JADX INFO: renamed from: e */
    public final C9279A f33158e;

    /* JADX INFO: renamed from: f */
    public final CopyOnWriteArrayList<InterfaceC21222a<Unit>> f33159f;

    /* JADX INFO: renamed from: g */
    public final C6342r0 f33160g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f33161h;

    /* JADX INFO: renamed from: i */
    public volatile int f33162i;

    /* JADX INFO: renamed from: j */
    public final C4901y0 f33163j;

    /* JADX INFO: renamed from: k */
    public final C4875l0 f33164k;

    /* JADX INFO: renamed from: l */
    public final C4881o0 f33165l;

    /* JADX INFO: renamed from: androidx.paging.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9304Y<T> f33166a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC9304Y<T> abstractC9304Y) {
            super(0);
            this.f33166a = abstractC9304Y;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C4881o0 c4881o0 = this.f33166a.f33165l;
            Unit unit = Unit.f64582a;
            c4881o0.mo7104a(unit);
            return unit;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.Y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC6358z0 {
    }

    public AbstractC9304Y(InterfaceC18310e mainContext, C9302W<T> c9302w) {
        C9298S<T> c9298s;
        AbstractC9281C.b<T> bVarInvoke;
        C19981l.m26525g(mainContext, "mainContext");
        this.f33154a = mainContext;
        this.f33156c = new b();
        C9298S<Object> c9298s2 = C9298S.f33094e;
        AbstractC9281C.b<T> bVarInvoke2 = c9302w != null ? c9302w.f33137d.invoke() : null;
        if (bVarInvoke2 != null) {
            c9298s = new C9298S<>(bVarInvoke2);
        } else {
            c9298s = (C9298S<T>) C9298S.f33094e;
            C19981l.m26523e(c9298s, "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>");
        }
        this.f33157d = c9298s;
        C9279A c9279a = new C9279A();
        if (c9302w != null && (bVarInvoke = c9302w.f33137d.invoke()) != null) {
            c9279a.m13119d(bVarInvoke.f32956e, bVarInvoke.f32957f);
        }
        this.f33158e = c9279a;
        CopyOnWriteArrayList<InterfaceC21222a<Unit>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f33159f = copyOnWriteArrayList;
        this.f33160g = new C6342r0(0);
        this.f33163j = C4903z0.m7132a(Boolean.FALSE);
        this.f33164k = c9279a.f32938c;
        this.f33165l = C4885q0.m7124a(0, 64, EnumC4675a.DROP_OLDEST);
        copyOnWriteArrayList.add(new a(this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m13186a(AbstractC9304Y abstractC9304Y, List list, int i10, int i11, boolean z10, C9346y c9346y, C9346y c9346y2, C9284F.b bVar, AbstractC18775c abstractC18775c) {
        C6314d0 c6314d0;
        C9298S<T> c9298s;
        InterfaceC6357z interfaceC6357z;
        C9284F.b bVar2;
        List<T> list2;
        List<T> list3;
        abstractC9304Y.getClass();
        if (abstractC18775c instanceof C6314d0) {
            c6314d0 = (C6314d0) abstractC18775c;
            int i12 = c6314d0.f21233x;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c6314d0.f21233x = i12 - Integer.MIN_VALUE;
            } else {
                c6314d0 = new C6314d0(abstractC9304Y, abstractC18775c);
            }
        } else {
            c6314d0 = new C6314d0(abstractC9304Y, abstractC18775c);
        }
        Object obj = c6314d0.f21231k;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c6314d0.f21233x;
        if (i13 == 0) {
            C8541r.m11034b(obj);
            if (z10 && c9346y == null) {
                throw new IllegalArgumentException("Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set.");
            }
            abstractC9304Y.f33161h = false;
            c9298s = new C9298S<>(list, i10, i11);
            C9298S<T> c9298s2 = abstractC9304Y.f33157d;
            C19981l.m26523e(c9298s2, "null cannot be cast to non-null type androidx.paging.PlaceholderPaddedList<T of androidx.paging.PagingDataPresenter>");
            abstractC9304Y.f33157d = c9298s;
            abstractC9304Y.f33155b = bVar;
            new AbstractC9303X.e(c9298s, c9298s2);
            c6314d0.f21222a = abstractC9304Y;
            c6314d0.f21223b = list;
            c6314d0.f21224c = c9346y;
            c6314d0.f21225d = c9346y2;
            c6314d0.f21226e = bVar;
            c6314d0.f21227f = c9298s;
            c6314d0.f21228g = i10;
            c6314d0.f21229h = i11;
            c6314d0.f21230j = z10;
            c6314d0.f21233x = 1;
            interfaceC6357z = bVar;
            if (abstractC9304Y.mo8961b() == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c6314d0.f21230j;
            i11 = c6314d0.f21229h;
            i10 = c6314d0.f21228g;
            C9298S<T> c9298s3 = c6314d0.f21227f;
            InterfaceC6357z interfaceC6357z2 = c6314d0.f21226e;
            c9346y2 = c6314d0.f21225d;
            c9346y = c6314d0.f21224c;
            list = c6314d0.f21223b;
            AbstractC9304Y abstractC9304Y2 = c6314d0.f21222a;
            C8541r.m11034b(obj);
            c9298s = c9298s3;
            abstractC9304Y = abstractC9304Y2;
            interfaceC6357z = interfaceC6357z2;
        }
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            StringBuilder sb2 = new StringBuilder("Presenting data (\n                            |   first item: ");
            C9333n0 c9333n0 = (C9333n0) C10083v.m14448d0(list);
            Object objM14457m0 = null;
            sb2.append((c9333n0 == null || (list3 = c9333n0.f33327b) == null) ? null : C10083v.m14448d0(list3));
            sb2.append("\n                            |   last item: ");
            C9333n0 c9333n1 = (C9333n0) C10083v.m14457m0(list);
            if (c9333n1 != null && (list2 = c9333n1.f33327b) != null) {
                objM14457m0 = C10083v.m14457m0(list2);
            }
            sb2.append(objM14457m0);
            sb2.append("\n                            |   placeholdersBefore: ");
            sb2.append(i10);
            sb2.append("\n                            |   placeholdersAfter: ");
            sb2.append(i11);
            sb2.append("\n                            |   hintReceiver: ");
            sb2.append(interfaceC6357z);
            sb2.append("\n                            |   sourceLoadStates: ");
            sb2.append(c9346y);
            sb2.append("\n                        ");
            String string = sb2.toString();
            if (c9346y2 != null) {
                string = string + "|   mediatorLoadStates: " + c9346y2 + '\n';
            }
            String message = C1728s.m2963m(string + "|)");
            C19981l.m26525g(message, "message");
        }
        if (z10) {
            C9279A c9279a = abstractC9304Y.f33158e;
            C19981l.m26522d(c9346y);
            c9279a.m13119d(c9346y, c9346y2);
        }
        if (c9298s.getSize() == 0 && (bVar2 = abstractC9304Y.f33155b) != null) {
            int i14 = c9298s.f33096b / 2;
            bVar2.m13127a(new AbstractC9335o0.b(i14, i14, c9298s.m13155b(), c9298s.m13156c()));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public abstract Unit mo8961b();

    /* JADX INFO: renamed from: c */
    public final C6283B<T> m13187c() {
        C9298S<T> c9298s = this.f33157d;
        int i10 = c9298s.f33097c;
        int i11 = c9298s.f33098d;
        ArrayList arrayList = c9298s.f33095a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(((C9333n0) it.next()).f33327b, arrayList2);
        }
        return new C6283B<>(arrayList2, i10, i11);
    }
}
