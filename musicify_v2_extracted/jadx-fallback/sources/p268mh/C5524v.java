package p268mh;

/* JADX INFO: renamed from: mh.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "dev.chrisbanes.haze.HazeSourceNode_androidKt$clearHazeAreaLayerOnStop$1", f = "HazeSourceNode.android.kt", l = {18}, m = "invokeSuspend")
public final class C5524v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p089e.i f65607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5523u f65608c;

    /* JADX INFO: renamed from: mh.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p268mh.C5523u f65609a;

        public a(p268mh.C5523u r1) {
                r0 = this;
                r0.<init>()
                r0.f65609a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                androidx.lifecycle.u$b r2 = (androidx.lifecycle.AbstractC2922u.b) r2
                androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.CREATED
                int r2 = r2.compareTo(r3)
                if (r2 > 0) goto L2a
                mh.u r1 = r1.f65609a
                mh.g r2 = r1.f65602L
                java.lang.String r3 = "<this>"
                kotlin.jvm.internal.l.g(r2, r3)
                Y0.e r3 = r2.a()
                if (r3 == 0) goto L24
                z0.E1 r0 = p312p1.C5675o0.f67965g
                java.lang.Object r1 = p291o1.C5567i.a(r1, r0)
                V0.I r1 = (V0.I) r1
                r1.a(r3)
            L24:
                z0.C0 r1 = r2.f65559f
                r2 = 0
                r1.setValue(r2)
            L2a:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C5524v(p089e.i r1, p268mh.C5523u r2, kotlin.coroutines.Continuation<? super p268mh.C5524v> r3) {
            r0 = this;
            r0.f65607b = r1
            r0.f65608c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            mh.v r2 = new mh.v
            e.i r0 = r1.f65607b
            mh.u r1 = r1.f65608c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mh.v r0 = (p268mh.C5524v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f65606a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L11:
            p020ai.r.b(r5)
            goto L34
        L15:
            p020ai.r.b(r5)
            e.i r5 = r4.f65607b
            androidx.lifecycle.D r5 = r5.f61764a
            Qj.y0 r5 = r5.f31437j
            Qj.l0 r5 = com.apple.android.music.library3.Q0.f(r5)
            mh.v$a r1 = new mh.v$a
            mh.u r3 = r4.f65608c
            r1.<init>(r3)
            r4.f65606a = r2
            Qj.j0 r5 = r5.f16135a
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L34
            return r0
        L34:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }
}
