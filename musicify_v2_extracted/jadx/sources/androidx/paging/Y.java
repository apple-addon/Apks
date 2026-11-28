package androidx.paging;

import Qj.q0;
import Qj.y0;
import T4.InterfaceC2375z;
import T4.r0;
import T4.z0;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f32658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F.b f32659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f32660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S<T> f32661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f32662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList<p308oi.a<Unit>> f32663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r0 f32664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f32665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f32666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y0 f32667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Qj.l0 f32668k;
    public final Qj.o0 l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Y<T> f32669a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Y<T> y10) {
            super(0);
            this.f32669a = y10;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            Qj.o0 o0Var = this.f32669a.l;
            Unit unit = Unit.f62964a;
            o0Var.a(unit);
            return unit;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements z0 {
    }

    public Y(p108ei.e mainContext, W<T> w) {
        S<T> s10;
        C.b<T> bVarInvoke;
        kotlin.jvm.internal.l.g(mainContext, "mainContext");
        this.f32658a = mainContext;
        this.f32660c = new b();
        S<Object> s11 = S.f32598e;
        C.b<T> bVarInvoke2 = w != null ? w.f32641d.invoke() : null;
        if (bVarInvoke2 != null) {
            s10 = new S<>(bVarInvoke2);
        } else {
            s10 = (S<T>) S.f32598e;
            kotlin.jvm.internal.l.e(s10, "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>");
        }
        this.f32661d = s10;
        A a10 = new A();
        if (w != null && (bVarInvoke = w.f32641d.invoke()) != null) {
            a10.d(bVarInvoke.f32463e, bVarInvoke.f32464f);
        }
        this.f32662e = a10;
        CopyOnWriteArrayList<p308oi.a<Unit>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f32663f = copyOnWriteArrayList;
        this.f32664g = new r0(0);
        this.f32667j = Qj.z0.a(Boolean.FALSE);
        this.f32668k = a10.f32445c;
        this.l = q0.a(0, 64, Pj.a.DROP_OLDEST);
        copyOnWriteArrayList.add(new a(this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(Y y10, List list, int i10, int i11, boolean z10, C2951y c2951y, C2951y c2951y2, F.b bVar, p150gi.c cVar) {
        T4.d0 d0Var;
        S<T> s10;
        InterfaceC2375z interfaceC2375z;
        F.b bVar2;
        List<T> list2;
        List<T> list3;
        y10.getClass();
        if (cVar instanceof T4.d0) {
            d0Var = (T4.d0) cVar;
            int i12 = d0Var.f20968x;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                d0Var.f20968x = i12 - Integer.MIN_VALUE;
            } else {
                d0Var = new T4.d0(y10, cVar);
            }
        } else {
            d0Var = new T4.d0(y10, cVar);
        }
        Object obj = d0Var.f20967k;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i13 = d0Var.f20968x;
        if (i13 == 0) {
            p020ai.r.b(obj);
            if (z10 && c2951y == null) {
                throw new IllegalArgumentException("Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set.");
            }
            y10.f32665h = false;
            s10 = new S<>(list, i10, i11);
            S<T> s11 = y10.f32661d;
            kotlin.jvm.internal.l.e(s11, "null cannot be cast to non-null type androidx.paging.PlaceholderPaddedList<T of androidx.paging.PagingDataPresenter>");
            y10.f32661d = s10;
            y10.f32659b = bVar;
            new X.e(s10, s11);
            d0Var.f20958a = y10;
            d0Var.f20959b = list;
            d0Var.f20960c = c2951y;
            d0Var.f20961d = c2951y2;
            d0Var.f20962e = bVar;
            d0Var.f20963f = s10;
            d0Var.f20964g = i10;
            d0Var.f20965h = i11;
            d0Var.f20966j = z10;
            d0Var.f20968x = 1;
            interfaceC2375z = bVar;
            if (y10.b() == aVar) {
                return aVar;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = d0Var.f20966j;
            i11 = d0Var.f20965h;
            i10 = d0Var.f20964g;
            S<T> s12 = d0Var.f20963f;
            InterfaceC2375z interfaceC2375z2 = d0Var.f20962e;
            c2951y2 = d0Var.f20961d;
            c2951y = d0Var.f20960c;
            list = d0Var.f20959b;
            Y y11 = d0Var.f20958a;
            p020ai.r.b(obj);
            s10 = s12;
            y10 = y11;
            interfaceC2375z = interfaceC2375z2;
        }
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            StringBuilder sb2 = new StringBuilder("Presenting data (\n                            |   first item: ");
            n0 n0Var = (n0) p042bi.v.d0(list);
            Object objM0 = null;
            sb2.append((n0Var == null || (list3 = n0Var.f32827b) == null) ? null : p042bi.v.d0(list3));
            sb2.append("\n                            |   last item: ");
            n0 n0Var2 = (n0) p042bi.v.m0(list);
            if (n0Var2 != null && (list2 = n0Var2.f32827b) != null) {
                objM0 = p042bi.v.m0(list2);
            }
            sb2.append(objM0);
            sb2.append("\n                            |   placeholdersBefore: ");
            sb2.append(i10);
            sb2.append("\n                            |   placeholdersAfter: ");
            sb2.append(i11);
            sb2.append("\n                            |   hintReceiver: ");
            sb2.append(interfaceC2375z);
            sb2.append("\n                            |   sourceLoadStates: ");
            sb2.append(c2951y);
            sb2.append("\n                        ");
            String string = sb2.toString();
            if (c2951y2 != null) {
                string = string + "|   mediatorLoadStates: " + c2951y2 + '\n';
            }
            String message = Gj.s.m(string + "|)");
            kotlin.jvm.internal.l.g(message, "message");
        }
        if (z10) {
            A a10 = y10.f32662e;
            kotlin.jvm.internal.l.d(c2951y);
            a10.d(c2951y, c2951y2);
        }
        if (s10.getSize() == 0 && (bVar2 = y10.f32659b) != null) {
            int i14 = s10.f32600b / 2;
            bVar2.a(new o0.b(i14, i14, s10.b(), s10.c()));
        }
        return Unit.f62964a;
    }

    public abstract Unit b();

    public final T4.B<T> c() {
        S<T> s10 = this.f32661d;
        int i10 = s10.f32601c;
        int i11 = s10.f32602d;
        ArrayList arrayList = s10.f32599a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p042bi.s.D(((n0) it.next()).f32827b, arrayList2);
        }
        return new T4.B<>(arrayList2, i10, i11);
    }
}
