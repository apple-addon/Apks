package p033b9;

import Qj.C1822a0;
import Qj.InterfaceC1833h;
import Qj.x0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.P;
import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1", f = "FamilyInfoFragment.kt", l = {106}, m = "invokeSuspend")
public final class G extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FamilyInfoFragment f35413b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1$1", f = "FamilyInfoFragment.kt", l = {107}, m = "invokeSuspend")
    public static final class a extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyInfoFragment f35415b;

        /* JADX INFO: renamed from: b9.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0419a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyInfoFragment f35416a;

            /* JADX INFO: renamed from: b9.G$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1$1$1", f = "FamilyInfoFragment.kt", l = {108, 108}, m = "emit")
            public static final class C0420a extends c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public FamilyInfoFragment f35417a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f35418b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C0419a<T> f35419c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f35420d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0420a(C0419a<? super T> c0419a, Continuation<? super C0420a> continuation) {
                    super(continuation);
                    this.f35419c = c0419a;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f35418b = obj;
                    this.f35420d |= Integer.MIN_VALUE;
                    return this.f35419c.emit(null, this);
                }
            }

            public C0419a(FamilyInfoFragment familyInfoFragment) {
                this.f35416a = familyInfoFragment;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
            
                if (com.apple.android.music.icloud2.fragment.FamilyInfoFragment.x1(r5, (com.apple.android.music.icloud2.model.FamilyInfoViewModel.b) r7, r0) == r1) goto L21;
             */
            @Override // Qj.InterfaceC1833h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof b9.G.a.C0419a.C0420a
                    if (r0 == 0) goto L13
                    r0 = r7
                    b9.G$a$a$a r0 = (b9.G.a.C0419a.C0420a) r0
                    int r1 = r0.f35420d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f35420d = r1
                    goto L18
                L13:
                    b9.G$a$a$a r0 = new b9.G$a$a$a
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.f35418b
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f35420d
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L38
                    if (r2 == r4) goto L32
                    if (r2 != r3) goto L2a
                    p020ai.r.b(r7)
                    goto L60
                L2a:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L32:
                    com.apple.android.music.icloud2.fragment.FamilyInfoFragment r5 = r0.f35417a
                    p020ai.r.b(r7)
                    goto L52
                L38:
                    p020ai.r.b(r7)
                    int r7 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
                    com.apple.android.music.icloud2.fragment.FamilyInfoFragment r5 = r5.f35416a
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel r7 = r5.z1()
                    com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r5.t1()
                    r0.f35417a = r5
                    r0.f35420d = r4
                    java.lang.Object r7 = r7.onFamilyMemberDetails(r2, r6, r0)
                    if (r7 != r1) goto L52
                    goto L5f
                L52:
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel$b r7 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.b) r7
                    r6 = 0
                    r0.f35417a = r6
                    r0.f35420d = r3
                    java.lang.Object r5 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.x1(r5, r7, r0)
                    if (r5 != r1) goto L60
                L5f:
                    return r1
                L60:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: b9.G.a.C0419a.emit(com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FamilyInfoFragment familyInfoFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35415b = familyInfoFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f35415b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f35414a;
            if (i10 == 0) {
                r.b(obj);
                FamilyInfoFragment familyInfoFragment = this.f35415b;
                x0<FamilyMemberDetailsResponse> familyMemberDetailsFlow = familyInfoFragment.t1().getFamilyMemberDetailsFlow();
                C0419a c0419a = new C0419a(familyInfoFragment);
                this.f35414a = 1;
                Object objCollect = familyMemberDetailsFlow.collect(new C1822a0.a(c0419a), this);
                if (objCollect != obj2) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(FamilyInfoFragment familyInfoFragment, Continuation<? super G> continuation) {
        super(2, continuation);
        this.f35413b = familyInfoFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new G(this.f35413b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((G) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35412a;
        if (i10 == 0) {
            r.b(obj);
            FamilyInfoFragment familyInfoFragment = this.f35413b;
            C viewLifecycleOwner = familyInfoFragment.getViewLifecycleOwner();
            l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            a aVar2 = new a(familyInfoFragment, null);
            this.f35412a = 1;
            if (P.b(viewLifecycleOwner, bVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
