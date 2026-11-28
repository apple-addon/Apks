package com.apple.android.music.common.activity;

import ai.C8541r;
import ai.InterfaceC8527d;
import com.apple.android.music.common.C11954v0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p093E5.C1001c;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p324P9.C4591c;
import p324P9.C4594f;
import p355Qj.C4850Y;
import p355Qj.C4851Z;
import p355Qj.C4873k0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4891t0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p355Qj.InterfaceC4893u0;
import p436Uj.C6877d;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
public final class C11760F {

    /* JADX INFO: renamed from: a */
    public static final C4873k0 f42404a;

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4864g<C11954v0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4879n0 f42405a;

        /* JADX INFO: renamed from: com.apple.android.music.common.activity.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26161a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f42406a;

            /* JADX INFO: renamed from: com.apple.android.music.common.activity.F$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.common.activity.FavoritingHelper$special$$inlined$map$1$2", m24904f = "FavoritingHelper.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26162a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f42407a;

                /* JADX INFO: renamed from: b */
                public int f42408b;

                public C26162a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f42407a = obj;
                    this.f42408b |= Integer.MIN_VALUE;
                    return C26161a.this.emit(null, this);
                }
            }

            public C26161a(InterfaceC4866h interfaceC4866h) {
                this.f42406a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26162a c26162a;
                if (continuation instanceof C26162a) {
                    c26162a = (C26162a) continuation;
                    int i10 = c26162a.f42408b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26162a.f42408b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26162a = new C26162a(continuation);
                    }
                } else {
                    c26162a = new C26162a(continuation);
                }
                Object obj2 = c26162a.f42407a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26162a.f42408b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    C11954v0 c11954v0 = ((C4591c) obj).f15518a;
                    c26162a.f42408b = 1;
                    if (this.f42406a.emit(c11954v0, c26162a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public a(InterfaceC4879n0 interfaceC4879n0) {
            this.f42405a = interfaceC4879n0;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super C11954v0> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f42405a.collect(new C26161a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static {
        C6877d c6877dM6142a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), C4087Y.f13770a));
        C4594f.f15522a.getClass();
        a aVar = new a(C4594f.f15533l);
        C1001c c1001c = InterfaceC4893u0.a.f16418a;
        C4891t0 c4891t0M7098a = C4851Z.m7098a(aVar, 0);
        C4881o0 c4881o0M7124a = C4885q0.m7124a(0, c4891t0M7098a.f16412b, c4891t0M7098a.f16413c);
        C6898y c6898y = C4885q0.f16386a;
        f42404a = new C4873k0(c4881o0M7124a, C4101g.m6220b(c6877dM6142a, c4891t0M7098a.f16414d, c1001c.equals(c1001c) ? EnumC4056I.DEFAULT : EnumC4056I.UNDISPATCHED, new C4850Y(c1001c, c4891t0M7098a.f16411a, c4881o0M7124a, c6898y, null)));
    }
}
