package p662h0;

import ai.C8531h;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import p234L0.C3408a;
import p292Nj.C4101g;
import p293O.C4219i0;
import p356R.C4907d;
import p419U0.C6543c;
import p419U0.C6544d;
import p610e0.C18218c;
import p629f0.C18353b;
import p682i0.C19038j;
import p682i0.InterfaceC19036h;
import p682i0.InterfaceC19037i;
import p683i1.C19051M;
import p683i1.InterfaceC19043E;
import p757m1.InterfaceC20458A;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C21004i;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21026t;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25629v0;

/* JADX INFO: renamed from: h0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18850g extends AbstractC21012m implements InterfaceC21002h, InterfaceC21026t {

    /* JADX INFO: renamed from: Q */
    public InterfaceC21237p<? super C6543c, ? super Continuation<? super Unit>, ? extends Object> f60540Q;

    /* JADX INFO: renamed from: T */
    public final C25512C0 f60541T = new C25512C0(null, C25629v0.f88111a);

    /* JADX INFO: renamed from: h0.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: h0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C26222a extends C19980k implements InterfaceC21233l<C6543c, Unit> {
            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(C6543c c6543c) {
                long j10 = c6543c.f22019a;
                C18850g c18850g = (C18850g) this.receiver;
                c18850g.getClass();
                InterfaceC19037i interfaceC19037i = (InterfaceC19037i) C21004i.m27763a(c18850g, C19038j.f60968a);
                if (interfaceC19037i != null) {
                    C4101g.m6221c(c18850g.m6437f2(), null, null, new C18851h(c18850g, j10, interfaceC19037i, c18850g.new b(j10), null), 3);
                }
                return Unit.f64582a;
            }
        }

        public a() {
        }

        @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
        public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
            Object objM6373b = C4219i0.m6373b(interfaceC19043E, new C18353b(new C26222a(1, C18850g.this, C18850g.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0), null), continuation);
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (objM6373b != enumC18475a) {
                objM6373b = Unit.f64582a;
            }
            return objM6373b == enumC18475a ? objM6373b : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: h0.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC19036h {

        /* JADX INFO: renamed from: a */
        public final long f60543a;

        public b(long j10) {
            this.f60543a = j10;
        }

        @Override // p682i0.InterfaceC19036h
        /* JADX INFO: renamed from: I */
        public final C6544d mo25088I(InterfaceC20458A interfaceC20458A) {
            return C3408a.m5300e(mo25089N(interfaceC20458A), 0L);
        }

        @Override // p682i0.InterfaceC19036h
        /* JADX INFO: renamed from: N */
        public final long mo25089N(InterfaceC20458A interfaceC20458A) {
            InterfaceC20458A interfaceC20458A2 = (InterfaceC20458A) C18850g.this.f60541T.getValue();
            if (interfaceC20458A2 != null) {
                return interfaceC20458A.mo27002q(interfaceC20458A2, this.f60543a);
            }
            C4907d.m7142d("Tried to open context menu before the anchor was placed.");
            throw new C8531h();
        }

        @Override // p682i0.InterfaceC19036h
        /* JADX INFO: renamed from: Y */
        public final C18218c mo25090Y() {
            return C18853j.m25092a(C18850g.this);
        }
    }

    public C18850g(InterfaceC21237p<? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        this.f60540Q = interfaceC21237p;
        m27774r2(C19051M.m25264a(new a()));
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        this.f60541T.setValue(abstractC20995d0);
    }
}
