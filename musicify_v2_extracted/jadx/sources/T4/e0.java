package T4;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements InterfaceC1832g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f20973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E7.n f20974b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f20975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E7.n f20976b;

        /* JADX INFO: renamed from: T4.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$map$$inlined$transform$1$2", f = "PagingDataTransforms.kt", l = {BR.isFirst, BR.isExplicit}, m = "emit")
        public static final class C0212a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f20977a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f20978b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public InterfaceC1833h f20979c;

            public C0212a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f20977a = obj;
                this.f20978b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h, E7.n nVar) {
            this.f20975a = interfaceC1833h;
            this.f20976b = nVar;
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
                boolean r0 = r8 instanceof T4.e0.a.C0212a
                if (r0 == 0) goto L13
                r0 = r8
                T4.e0$a$a r0 = (T4.e0.a.C0212a) r0
                int r1 = r0.f20978b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f20978b = r1
                goto L18
            L13:
                T4.e0$a$a r0 = new T4.e0$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f20977a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f20978b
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
                Qj.h r6 = r0.f20979c
                p020ai.r.b(r8)
                goto L4f
            L38:
                p020ai.r.b(r8)
                androidx.paging.C r7 = (androidx.paging.C) r7
                Qj.h r8 = r6.f20975a
                r0.f20979c = r8
                r0.f20978b = r4
                E7.n r6 = r6.f20976b
                java.lang.Object r6 = r7.a(r6, r0)
                if (r6 != r1) goto L4c
                goto L5a
            L4c:
                r5 = r8
                r8 = r6
                r6 = r5
            L4f:
                r7 = 0
                r0.f20979c = r7
                r0.f20978b = r3
                java.lang.Object r6 = r6.emit(r8, r0)
                if (r6 != r1) goto L5b
            L5a:
                return r1
            L5b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: T4.e0.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public e0(InterfaceC1832g interfaceC1832g, E7.n nVar) {
        this.f20973a = interfaceC1832g;
        this.f20974b = nVar;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f20973a.collect(new a(interfaceC1833h, this.f20974b), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
