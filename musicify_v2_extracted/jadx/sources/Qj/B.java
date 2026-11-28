package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h<T> f15921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<Throwable> f15922b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {BR.hasArtistLink}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public B f15923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f15924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ B<T> f15925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15926d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(B<? super T> b10, Continuation<? super a> continuation) {
            super(continuation);
            this.f15925c = b10;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15924b = obj;
            this.f15926d |= Integer.MIN_VALUE;
            return this.f15925c.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B(InterfaceC1833h<? super T> interfaceC1833h, kotlin.jvm.internal.F<Throwable> f10) {
        this.f15921a = interfaceC1833h;
        this.f15922b = f10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Throwable] */
    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15926d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15926d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f15924b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f15926d;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h<T> interfaceC1833h = this.f15921a;
                aVar.f15923a = this;
                aVar.f15926d = 1;
                if (interfaceC1833h.emit(t9, aVar) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                B b10 = aVar.f15923a;
                p020ai.r.b(obj);
            }
            this = (B<T>) Unit.f62964a;
            return this;
        } catch (Throwable 
        /*  JADX ERROR: Method code generation error
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
            	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            boolean r0 = r6 instanceof Qj.B.a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.B$a r0 = (Qj.B.a) r0
            int r1 = r0.f15926d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15926d = r1
            goto L18
        L13:
            Qj.B$a r0 = new Qj.B$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f15924b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15926d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            Qj.B r4 = r0.f15923a
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L29
            goto L43
        L29:
            r5 = move-exception
            goto L46
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            Qj.h<T> r6 = r4.f15921a     // Catch: java.lang.Throwable -> L29
            r0.f15923a = r4     // Catch: java.lang.Throwable -> L29
            r0.f15926d = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L46:
            kotlin.jvm.internal.F<java.lang.Throwable> r4 = r4.f15922b
            r4.f62969a = r5
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.B.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
