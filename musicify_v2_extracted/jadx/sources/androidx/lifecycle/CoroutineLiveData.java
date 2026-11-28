package androidx.lifecycle;

import I.C1263s0;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.L0;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00122\u0010\r\u001a.\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0015\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0080@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001b\u0010\u001aR\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/lifecycle/CoroutineLiveData;", "T", "Landroidx/lifecycle/MediatorLiveData;", "Lei/e;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/I;", "Lkotlin/coroutines/Continuation;", "", "", "Landroidx/lifecycle/Block;", "block", "<init>", "(Lei/e;JLoi/p;)V", "Landroidx/lifecycle/H;", "source", "LNj/a0;", "emitSource$lifecycle_livedata", "(Landroidx/lifecycle/H;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitSource", "clearSource$lifecycle_livedata", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSource", "onActive", "()V", "onInactive", "Landroidx/lifecycle/c;", "blockRunner", "Landroidx/lifecycle/c;", "Landroidx/lifecycle/j;", "emittedSource", "Landroidx/lifecycle/j;", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoroutineLiveData<T> extends MediatorLiveData<T> {
    private C2905c<T> blockRunner;
    private C2912j emittedSource;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {BR.isGreyedOut}, m = "clearSource$lifecycle_livedata", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f31422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CoroutineLiveData<T> f31423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31424c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineLiveData<T> coroutineLiveData, Continuation<? super a> continuation) {
            super(continuation);
            this.f31423b = coroutineLiveData;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f31422a = obj;
            this.f31424c |= Integer.MIN_VALUE;
            return this.f31423b.clearSource$lifecycle_livedata(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {BR.isExpanded, BR.isExplanationVisible}, m = "emitSource$lifecycle_livedata", v = 1)
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public H f31425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CoroutineLiveData<T> f31427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31428d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineLiveData<T> coroutineLiveData, Continuation<? super b> continuation) {
            super(continuation);
            this.f31427c = coroutineLiveData;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f31426b = obj;
            this.f31428d |= Integer.MIN_VALUE;
            return this.f31427c.emitSource$lifecycle_livedata(null, this);
        }
    }

    public CoroutineLiveData(p108ei.e context, long j10, p308oi.p<? super I<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(block, "block");
        L0 l10 = new L0((InterfaceC1721r0) context.get(InterfaceC1721r0.a.f13653a));
        Xj.c cVar = Nj.Y.f13596a;
        this.blockRunner = new C2905c<>(this, block, j10, Nj.H.a(Uj.q.f22955a.z0().plus(context).plus(l10)), new C1263s0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(CoroutineLiveData coroutineLiveData) {
        coroutineLiveData.blockRunner = null;
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object clearSource$lifecycle_livedata(Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f31424c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f31424c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f31422a;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f31424c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            C2912j c2912j = this.emittedSource;
            if (c2912j != null) {
                aVar.f31424c = 1;
                Xj.c cVar = Nj.Y.f13596a;
                Object objF = C1699g.f(Uj.q.f22955a.z0(), new C2913k(c2912j, null), aVar);
                if (objF != obj2) {
                    objF = Unit.f62964a;
                }
                if (objF == obj2) {
                    return obj2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.emittedSource = null;
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r7 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emitSource$lifecycle_livedata(androidx.lifecycle.H<T> r6, kotlin.coroutines.Continuation<? super Nj.InterfaceC1688a0> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.lifecycle.CoroutineLiveData.b
            if (r0 == 0) goto L13
            r0 = r7
            androidx.lifecycle.CoroutineLiveData$b r0 = (androidx.lifecycle.CoroutineLiveData.b) r0
            int r1 = r0.f31428d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31428d = r1
            goto L18
        L13:
            androidx.lifecycle.CoroutineLiveData$b r0 = new androidx.lifecycle.CoroutineLiveData$b
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f31426b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f31428d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r7)
            goto L5f
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            androidx.lifecycle.H r6 = r0.f31425a
            p020ai.r.b(r7)
            goto L46
        L38:
            p020ai.r.b(r7)
            r0.f31425a = r6
            r0.f31428d = r4
            java.lang.Object r7 = r5.clearSource$lifecycle_livedata(r0)
            if (r7 != r1) goto L46
            goto L5e
        L46:
            r7 = 0
            r0.f31425a = r7
            r0.f31428d = r3
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            Oj.e r2 = r2.z0()
            androidx.lifecycle.g r3 = new androidx.lifecycle.g
            r3.<init>(r5, r6, r7)
            java.lang.Object r7 = Nj.C1699g.f(r2, r3, r0)
            if (r7 != r1) goto L5f
        L5e:
            return r1
        L5f:
            androidx.lifecycle.j r7 = (androidx.lifecycle.C2912j) r7
            r5.emittedSource = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.CoroutineLiveData.emitSource$lifecycle_livedata(androidx.lifecycle.H, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.H
    public void onActive() {
        super.onActive();
        C2905c<T> c2905c = this.blockRunner;
        if (c2905c != null) {
            J0 j10 = c2905c.f31535g;
            if (j10 != null) {
                j10.a(null);
            }
            c2905c.f31535g = null;
            if (c2905c.f31534f != null) {
                return;
            }
            c2905c.f31534f = C1699g.c(c2905c.f31532d, null, null, new C2904b(c2905c, null), 3);
        }
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.H
    public void onInactive() {
        super.onInactive();
        C2905c<T> c2905c = this.blockRunner;
        if (c2905c != null) {
            if (c2905c.f31535g != null) {
                throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
            }
            Xj.c cVar = Nj.Y.f13596a;
            c2905c.f31535g = C1699g.c(c2905c.f31532d, Uj.q.f22955a.z0(), null, new C2903a(c2905c, null), 2);
        }
    }

    public /* synthetic */ CoroutineLiveData(p108ei.e eVar, long j10, p308oi.p pVar, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? p108ei.f.f57341a : eVar, (i10 & 2) != 0 ? 5000L : j10, pVar);
    }
}
