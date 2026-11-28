package p116f5;

import I.e1;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import androidx.room.w;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f57932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f57933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e1 f57934c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f57935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ w f57936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e1 f57937c;

        /* JADX INFO: renamed from: f5.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", f = "FlowBuilder.kt", l = {224, BR.isExplicit}, m = "emit")
        public static final class C0681a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f57938a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f57939b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public InterfaceC1833h f57940c;

            public C0681a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f57938a = obj;
                this.f57939b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h, w wVar, e1 e1Var) {
            this.f57935a = interfaceC1833h;
            this.f57936b = wVar;
            this.f57937c = e1Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
        
            if (r5.emit(r7, r0) == r1) goto L22;
         */
        @Override // Qj.InterfaceC1833h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof f5.f.a.C0681a
                if (r0 == 0) goto L13
                r0 = r7
                f5.f$a$a r0 = (f5.f.a.C0681a) r0
                int r1 = r0.f57939b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f57939b = r1
                goto L18
            L13:
                f5.f$a$a r0 = new f5.f$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f57938a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f57939b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r7)
                goto L5c
            L2a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L32:
                Qj.h r5 = r0.f57940c
                p020ai.r.b(r7)
                goto L50
            L38:
                p020ai.r.b(r7)
                java.util.Set r6 = (java.util.Set) r6
                Qj.h r6 = r5.f57935a
                r0.f57940c = r6
                r0.f57939b = r4
                androidx.room.w r7 = r5.f57936b
                I.e1 r5 = r5.f57937c
                r2 = 0
                java.lang.Object r7 = p423ue.a.k(r7, r0, r5, r4, r2)
                if (r7 != r1) goto L4f
                goto L5b
            L4f:
                r5 = r6
            L50:
                r6 = 0
                r0.f57940c = r6
                r0.f57939b = r3
                java.lang.Object r5 = r5.emit(r7, r0)
                if (r5 != r1) goto L5c
            L5b:
                return r1
            L5c:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: f5.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public f(InterfaceC1832g interfaceC1832g, w wVar, e1 e1Var) {
        this.f57932a = interfaceC1832g;
        this.f57933b = wVar;
        this.f57934c = e1Var;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f57932a.collect(new a(interfaceC1833h, this.f57933b, this.f57934c), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
