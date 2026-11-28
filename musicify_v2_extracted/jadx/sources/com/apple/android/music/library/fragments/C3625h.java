package com.apple.android.music.library.fragments;

import I.B0;
import S.C2062f1;
import S.O0;
import S.T0;
import Sa.C2134h;
import V0.C2558y;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4132x0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p024b0.R1;
import p446w0.C6461n4;
import p446w0.N2;
import p446w0.S5;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3625h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3625h f44011a = new C3625h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0 f44012b = C4.f.h(null);

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.fragments.LibraryDetailsAppBarInitializer$LibraryDetailsBottomSheetContextMenu$dismissBottomSheet$1$1$1", f = "LibraryDetailsAppBarInitializer.kt", l = {BR.isPointerOnTop}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6461n4 f44014b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6461n4 c6461n4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44014b = c6461n4;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f44014b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44013a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f44013a = 1;
                if (this.f44014b.c(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(808162015);
        if ((i10 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Integer num = (Integer) f44012b.getValue();
            c6994q = c6994qI;
            S5.b(O1.q.s(c6994qI, (num != null && num.intValue() == R.id.action_filter) ? R.string.library_filter_actionsheet_title : R.string.playlist_sort_actionsheet_title), O0.h(C2062f1.e(O0.i.a.f14365a, 1.0f), 0.0f, com.apple.android.music.ui.modal.H.f50680a, 1), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35707j.d(c6994qI), c6994q, 48, 0, 130040);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new R1(i10, 1, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0117  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(final p308oi.l<? super Integer, Unit> lVar, final p308oi.l<? super Oa.d, Unit> lVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        S0 s0A0;
        int i11 = 1;
        C6994q c6994qI = interfaceC6988n.i(-1854113236);
        int i12 = (c6994qI.C(lVar) ? 4 : 2) | i10 | (c6994qI.C(lVar2) ? 32 : 16);
        if ((i12 & BR.forceLyricsButtonEnabled) != 146 || !c6994qI.j()) {
            C6461n4 c6461n4F = N2.f(false, c6994qI, 0, 3);
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            LibraryDetailsViewModel libraryDetailsViewModel = (LibraryDetailsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(LibraryDetailsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            if (((Integer) f44012b.getValue()) != null) {
                Object objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    p506z0.S s10 = p506z0.V.f85954a;
                    objA = B0.f(c6994qI.p(), c6994qI);
                }
                Nj.G g10 = (Nj.G) objA;
                c6994qI.P(-853949799);
                Object objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new com.apple.android.music.collection2.fragment.c(g10, i11, c6461n4F);
                    c6994qI.t(objA2);
                }
                p308oi.a aVar = (p308oi.a) objA2;
                c6994qI.Y(false);
                T0 t0A = O0.a(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 2);
                float f10 = C3632o.f44029a;
                long j10 = C2558y.f23310h;
                c6994qI.P(-853875925);
                Object objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new C2134h(i11);
                    c6994qI.t(objA3);
                }
                p308oi.a aVar2 = (p308oi.a) objA3;
                c6994qI.Y(false);
                c6994qI.P(-853922989);
                boolean zC = c6994qI.C(libraryDetailsViewModel) | ((i12 & 14) == 4) | ((i12 & 112) == 32);
                Object objA4 = c6994qI.A();
                if (zC || objA4 == c0912a) {
                    objA4 = new C3622e(libraryDetailsViewModel, lVar, aVar, lVar2);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                c6994q = c6994qI;
                C4132x0.a(null, t0A, f10, j10, 0L, 0.0f, c6461n4F, aVar2, null, (p308oi.l) objA4, C3618a.f43981c, c6994q, 12586368, BR.notes);
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(lVar, lVar2, i10) { // from class: com.apple.android.music.library.fragments.f

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ p308oi.l f44003b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ p308oi.l f44004c;

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(385);
                        p308oi.l<? super Integer, Unit> lVar3 = this.f44003b;
                        p308oi.l<? super Oa.d, Unit> lVar4 = this.f44004c;
                        this.f44002a.b(lVar3, lVar4, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(lVar, lVar2, i10) { // from class: com.apple.android.music.library.fragments.f

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f44003b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f44004c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(385);
                    p308oi.l<? super Integer, Unit> lVar3 = this.f44003b;
                    p308oi.l<? super Oa.d, Unit> lVar4 = this.f44004c;
                    this.f44002a.b(lVar3, lVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
