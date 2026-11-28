package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: Qj.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4824B<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h<T> f16120a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<Throwable> f16121b;

    /* JADX INFO: renamed from: Qj.B$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", m24904f = "Errors.kt", m24905l = {C13449BR.hasArtistLink}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C4824B f16122a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16123b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4824B<T> f16124c;

        /* JADX INFO: renamed from: d */
        public int f16125d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C4824B<? super T> c4824b, Continuation<? super a> continuation) {
            super(continuation);
            this.f16124c = c4824b;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16123b = obj;
            this.f16125d |= Integer.MIN_VALUE;
            return this.f16124c.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4824B(InterfaceC4866h<? super T> interfaceC4866h, C19964F<Throwable> c19964f) {
        this.f16120a = interfaceC4866h;
        this.f16121b = c19964f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Throwable] */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16125d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16125d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16123b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16125d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h<T> interfaceC4866h = this.f16120a;
                aVar.f16122a = this;
                aVar.f16125d = 1;
                if (interfaceC4866h.emit(t9, aVar) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C4824B c4824b = aVar.f16122a;
                C8541r.m11034b(obj);
            }
            this = (C4824B<T>) Unit.f64582a;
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
            boolean r0 = r6 instanceof p355Qj.C4824B.a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.B$a r0 = (p355Qj.C4824B.a) r0
            int r1 = r0.f16125d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16125d = r1
            goto L18
        L13:
            Qj.B$a r0 = new Qj.B$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f16123b
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f16125d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            Qj.B r4 = r0.f16122a
            ai.C8541r.m11034b(r6)     // Catch: java.lang.Throwable -> L29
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
            ai.C8541r.m11034b(r6)
            Qj.h<T> r6 = r4.f16120a     // Catch: java.lang.Throwable -> L29
            r0.f16122a = r4     // Catch: java.lang.Throwable -> L29
            r0.f16125d = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.f64582a
            return r4
        L46:
            kotlin.jvm.internal.F<java.lang.Throwable> r4 = r4.f16121b
            r4.f64587a = r5
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p355Qj.C4824B.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
