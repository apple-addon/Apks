package p482xh;

/* JADX INFO: renamed from: xh.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", l = {694}, m = "invokeSuspend")
public final class C6861f extends p150gi.i implements p308oi.r<p482xh.InterfaceC6857b, p482xh.Y<java.lang.Object>, java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ p482xh.InterfaceC6857b f84010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ p482xh.Y f84011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f84012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f84014f;

    /* JADX INFO: renamed from: xh.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<java.lang.Float, java.lang.Float, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p482xh.InterfaceC6857b f84015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.C f84016b;

        public a(p482xh.InterfaceC6857b r1, kotlin.jvm.internal.C r2) {
                r0 = this;
                r0.f84015a = r1
                r0.f84016b = r2
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(java.lang.Float r2, java.lang.Float r3) {
                r1 = this;
                java.lang.Number r2 = (java.lang.Number) r2
                float r2 = r2.floatValue()
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                xh.b r0 = r1.f84015a
                r0.a(r2, r3)
                kotlin.jvm.internal.C r1 = r1.f84016b
                r1.f62966a = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C6861f(p482xh.C6870o<java.lang.Object> r1, float r2, kotlin.coroutines.Continuation<? super p482xh.C6861f> r3) {
            r0 = this;
            r0.f84013e = r1
            r0.f84014f = r2
            r1 = 4
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(p482xh.InterfaceC6857b r3, p482xh.Y<java.lang.Object> r4, java.lang.Object r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r2 = this;
            xh.b r3 = (p482xh.InterfaceC6857b) r3
            xh.Y r4 = (p482xh.Y) r4
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            xh.f r0 = new xh.f
            xh.o<java.lang.Object> r1 = r2.f84013e
            float r2 = r2.f84014f
            r0.<init>(r1, r2, r6)
            r0.f84010b = r3
            r0.f84011c = r4
            r0.f84012d = r5
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r0.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f84009a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r11)
            goto L5d
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L15:
            p020ai.r.b(r11)
            xh.b r11 = r10.f84010b
            xh.Y r1 = r10.f84011c
            java.lang.Object r3 = r10.f84012d
            float r5 = r1.c(r3)
            boolean r1 = java.lang.Float.isNaN(r5)
            if (r1 != 0) goto L5d
            kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
            r1.<init>()
            xh.o<java.lang.Object> r3 = r10.f84013e
            z0.z0 r4 = r3.f84075j
            float r4 = r4.a()
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L3d
            r4 = 0
            goto L43
        L3d:
            z0.z0 r4 = r3.f84075j
            float r4 = r4.a()
        L43:
            r1.f62966a = r4
            I.l<java.lang.Float> r7 = r3.f84068c
            xh.f$a r8 = new xh.f$a
            r8.<init>(r11, r1)
            r11 = 0
            r10.f84010b = r11
            r10.f84011c = r11
            r10.f84009a = r2
            float r6 = r10.f84014f
            r9 = r10
            java.lang.Object r10 = I.C1269v0.a(r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L5d
            return r0
        L5d:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
