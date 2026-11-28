package p791o6;

import bi.AbstractC10052D;
import com.airbnb.epoxy.AbstractC10469w;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p596d5.InterfaceC18051b;
import p803oi.InterfaceC21222a;
import p902ui.C23534e;
import p902ui.C23539j;

/* JADX INFO: renamed from: o6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21056d implements InterfaceC18051b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21057e<Object> f68522a;

    /* JADX INFO: renamed from: o6.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21057e<Object> f68523a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f68524b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f68525c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C21057e<Object> c21057e, int i10, int i11) {
            super(0);
            this.f68523a = c21057e;
            this.f68524b = i10;
            this.f68525c = i11;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C21057e<Object> c21057e = this.f68523a;
            C21057e.m27810a(c21057e);
            int i10 = this.f68525c;
            int i11 = this.f68524b;
            Iterator<Integer> it = C23539j.m29866n(i11, i10 + i11).iterator();
            while (((C23534e) it).f78737c) {
                c21057e.f68538d.set(((AbstractC10052D) it).mo2110a(), null);
            }
            c21057e.f68536b.invoke();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o6.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21057e<Object> f68526a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f68527b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f68528c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C21057e<Object> c21057e, int i10, int i11) {
            super(0);
            this.f68526a = c21057e;
            this.f68527b = i10;
            this.f68528c = i11;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C21057e<Object> c21057e = this.f68526a;
            C21057e.m27810a(c21057e);
            Iterator<Integer> it = C23539j.m29866n(0, this.f68527b).iterator();
            while (((C23534e) it).f78737c) {
                ((AbstractC10052D) it).mo2110a();
                c21057e.f68538d.add(this.f68528c, null);
            }
            c21057e.f68536b.invoke();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o6.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21057e<Object> f68529a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f68530b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f68531c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C21057e<Object> c21057e, int i10, int i11) {
            super(0);
            this.f68529a = c21057e;
            this.f68530b = i10;
            this.f68531c = i11;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C21057e<Object> c21057e = this.f68529a;
            C21057e.m27810a(c21057e);
            ArrayList<AbstractC10469w<?>> arrayList = c21057e.f68538d;
            arrayList.add(this.f68531c, arrayList.remove(this.f68530b));
            c21057e.f68536b.invoke();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o6.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21057e<Object> f68532a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f68533b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f68534c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C21057e<Object> c21057e, int i10, int i11) {
            super(0);
            this.f68532a = c21057e;
            this.f68533b = i10;
            this.f68534c = i11;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C21057e<Object> c21057e = this.f68532a;
            C21057e.m27810a(c21057e);
            Iterator<Integer> it = C23539j.m29866n(0, this.f68533b).iterator();
            while (((C23534e) it).f78737c) {
                ((AbstractC10052D) it).mo2110a();
                c21057e.f68538d.remove(this.f68534c);
            }
            c21057e.f68536b.invoke();
            return Unit.f64582a;
        }
    }

    public C21056d(C21057e<Object> c21057e) {
        this.f68522a = c21057e;
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: a */
    public final void mo8623a(int i10, int i11) {
        m27809c(new b(this.f68522a, i11, i10));
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: b */
    public final void mo8624b(int i10, int i11) {
        m27809c(new d(this.f68522a, i11, i10));
    }

    /* JADX INFO: renamed from: c */
    public final void m27809c(InterfaceC21222a<Unit> interfaceC21222a) {
        synchronized (this.f68522a) {
            interfaceC21222a.invoke();
            Unit unit = Unit.f64582a;
        }
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: d */
    public final void mo8625d(int i10, int i11, Object obj) {
        m27809c(new a(this.f68522a, i10, i11));
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: e */
    public final void mo8626e(int i10, int i11) {
        m27809c(new c(this.f68522a, i10, i11));
    }
}
