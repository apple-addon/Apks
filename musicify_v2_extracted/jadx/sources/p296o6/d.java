package p296o6;

import com.airbnb.epoxy.AbstractC3245w;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p042bi.D;
import p425ui.e;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p073d5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e<Object> f66848a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e<Object> f66849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f66850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f66851c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e<Object> eVar, int i10, int i11) {
            super(0);
            this.f66849a = eVar;
            this.f66850b = i10;
            this.f66851c = i11;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            e<Object> eVar = this.f66849a;
            e.a(eVar);
            int i10 = this.f66851c;
            int i11 = this.f66850b;
            Iterator<Integer> it = j.n(i11, i10 + i11).iterator();
            while (((e) it).f76981c) {
                eVar.f66864d.set(((D) it).a(), null);
            }
            eVar.f66862b.invoke();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e<Object> f66852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f66853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f66854c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e<Object> eVar, int i10, int i11) {
            super(0);
            this.f66852a = eVar;
            this.f66853b = i10;
            this.f66854c = i11;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            e<Object> eVar = this.f66852a;
            e.a(eVar);
            Iterator<Integer> it = j.n(0, this.f66853b).iterator();
            while (((e) it).f76981c) {
                ((D) it).a();
                eVar.f66864d.add(this.f66854c, null);
            }
            eVar.f66862b.invoke();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e<Object> f66855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f66856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f66857c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(e<Object> eVar, int i10, int i11) {
            super(0);
            this.f66855a = eVar;
            this.f66856b = i10;
            this.f66857c = i11;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            e<Object> eVar = this.f66855a;
            e.a(eVar);
            ArrayList<AbstractC3245w<?>> arrayList = eVar.f66864d;
            arrayList.add(this.f66857c, arrayList.remove(this.f66856b));
            eVar.f66862b.invoke();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: o6.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0785d extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e<Object> f66858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f66859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f66860c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0785d(e<Object> eVar, int i10, int i11) {
            super(0);
            this.f66858a = eVar;
            this.f66859b = i10;
            this.f66860c = i11;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            e<Object> eVar = this.f66858a;
            e.a(eVar);
            Iterator<Integer> it = j.n(0, this.f66859b).iterator();
            while (((e) it).f76981c) {
                ((D) it).a();
                eVar.f66864d.remove(this.f66860c);
            }
            eVar.f66862b.invoke();
            return Unit.f62964a;
        }
    }

    public d(e<Object> eVar) {
        this.f66848a = eVar;
    }

    @Override // p073d5.b
    public final void a(int i10, int i11) {
        c(new b(this.f66848a, i11, i10));
    }

    @Override // p073d5.b
    public final void b(int i10, int i11) {
        c(new C0785d(this.f66848a, i11, i10));
    }

    public final void c(p308oi.a<Unit> aVar) {
        synchronized (this.f66848a) {
            aVar.invoke();
            Unit unit = Unit.f62964a;
        }
    }

    @Override // p073d5.b
    public final void d(int i10, int i11, Object obj) {
        c(new a(this.f66848a, i10, i11));
    }

    @Override // p073d5.b
    public final void e(int i10, int i11) {
        c(new c(this.f66848a, i10, i11));
    }
}
