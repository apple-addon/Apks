package T4;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements InterfaceC1832g<androidx.paging.C<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f21010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.i0 f21011b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f21012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.i0 f21013b;

        /* JADX INFO: renamed from: T4.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2", f = "Separators.kt", l = {224, BR.isExplicit}, m = "emit")
        public static final class C0213a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f21014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f21015b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public InterfaceC1833h f21016c;

            public C0213a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f21014a = obj;
                this.f21015b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h, androidx.paging.i0 i0Var) {
            this.f21012a = interfaceC1833h;
            this.f21013b = i0Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
        
            if (r6.emit(r8, r0) == r1) goto L22;
         */
        @Override // Qj.InterfaceC1833h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof T4.l0.a.C0213a
                if (r0 == 0) goto L13
                r0 = r8
                T4.l0$a$a r0 = (T4.l0.a.C0213a) r0
                int r1 = r0.f21015b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f21015b = r1
                goto L18
            L13:
                T4.l0$a$a r0 = new T4.l0$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f21014a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f21015b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r8)
                goto L5b
            L2a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L32:
                Qj.h r6 = r0.f21016c
                p020ai.r.b(r8)
                goto L4f
            L38:
                p020ai.r.b(r8)
                androidx.paging.C r7 = (androidx.paging.C) r7
                Qj.h r8 = r6.f21012a
                r0.f21016c = r8
                r0.f21015b = r4
                androidx.paging.i0 r6 = r6.f21013b
                java.lang.Object r6 = r6.a(r7, r0)
                if (r6 != r1) goto L4c
                goto L5a
            L4c:
                r5 = r8
                r8 = r6
                r6 = r5
            L4f:
                r7 = 0
                r0.f21016c = r7
                r0.f21015b = r3
                java.lang.Object r6 = r6.emit(r8, r0)
                if (r6 != r1) goto L5b
            L5a:
                return r1
            L5b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: T4.l0.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public l0(InterfaceC1832g interfaceC1832g, androidx.paging.i0 i0Var) {
        this.f21010a = interfaceC1832g;
        this.f21011b = i0Var;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super androidx.paging.C<Object>> interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f21010a.collect(new a(interfaceC1833h, this.f21011b), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
