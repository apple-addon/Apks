package androidx.lifecycle;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p170I.C2147s0;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4090a0;
import p292Nj.InterfaceC4124r0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00122\u0010\r\u001a.\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0015\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0080@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001b\u0010\u001aR\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m26487d2 = {"Landroidx/lifecycle/CoroutineLiveData;", "T", "Landroidx/lifecycle/MediatorLiveData;", "Lei/e;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/I;", "Lkotlin/coroutines/Continuation;", "", "", "Landroidx/lifecycle/Block;", "block", "<init>", "(Lei/e;JLoi/p;)V", "Landroidx/lifecycle/H;", "source", "LNj/a0;", "emitSource$lifecycle_livedata", "(Landroidx/lifecycle/H;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitSource", "clearSource$lifecycle_livedata", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSource", "onActive", "()V", "onInactive", "Landroidx/lifecycle/c;", "blockRunner", "Landroidx/lifecycle/c;", "Landroidx/lifecycle/j;", "emittedSource", "Landroidx/lifecycle/j;", "lifecycle-livedata"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class CoroutineLiveData<T> extends MediatorLiveData<T> {
    private C9160c<T> blockRunner;
    private C9174j emittedSource;

    /* JADX INFO: renamed from: androidx.lifecycle.CoroutineLiveData$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.lifecycle.CoroutineLiveData", m24904f = "CoroutineLiveData.kt", m24905l = {C13449BR.isGreyedOut}, m24906m = "clearSource$lifecycle_livedata", m24907v = 1)
    public static final class C9132a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f31887a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CoroutineLiveData<T> f31888b;

        /* JADX INFO: renamed from: c */
        public int f31889c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9132a(CoroutineLiveData<T> coroutineLiveData, Continuation<? super C9132a> continuation) {
            super(continuation);
            this.f31888b = coroutineLiveData;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f31887a = obj;
            this.f31889c |= Integer.MIN_VALUE;
            return this.f31888b.clearSource$lifecycle_livedata(this);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.CoroutineLiveData$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.lifecycle.CoroutineLiveData", m24904f = "CoroutineLiveData.kt", m24905l = {C13449BR.isExpanded, C13449BR.isExplanationVisible}, m24906m = "emitSource$lifecycle_livedata", m24907v = 1)
    public static final class C9133b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public AbstractC9138H f31890a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f31891b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CoroutineLiveData<T> f31892c;

        /* JADX INFO: renamed from: d */
        public int f31893d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9133b(CoroutineLiveData<T> coroutineLiveData, Continuation<? super C9133b> continuation) {
            super(continuation);
            this.f31892c = coroutineLiveData;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f31891b = obj;
            this.f31893d |= Integer.MIN_VALUE;
            return this.f31892c.emitSource$lifecycle_livedata(null, this);
        }
    }

    public CoroutineLiveData(InterfaceC18310e context, long j10, InterfaceC21237p<? super InterfaceC9139I<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(block, "block");
        C4063L0 c4063l0 = new C4063L0((InterfaceC4124r0) context.get(InterfaceC4124r0.a.f13827a));
        C7858c c7858c = C4087Y.f13770a;
        this.blockRunner = new C9160c<>(this, block, j10, C4054H.m6142a(C6890q.f23247a.mo6852z0().plus(context).plus(c4063l0)), new C2147s0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(CoroutineLiveData coroutineLiveData) {
        coroutineLiveData.blockRunner = null;
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object clearSource$lifecycle_livedata(Continuation<? super Unit> continuation) throws Throwable {
        C9132a c9132a;
        if (continuation instanceof C9132a) {
            c9132a = (C9132a) continuation;
            int i10 = c9132a.f31889c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9132a.f31889c = i10 - Integer.MIN_VALUE;
            } else {
                c9132a = new C9132a(this, continuation);
            }
        } else {
            c9132a = new C9132a(this, continuation);
        }
        Object obj = c9132a.f31887a;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9132a.f31889c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C9174j c9174j = this.emittedSource;
            if (c9174j != null) {
                c9132a.f31889c = 1;
                C7858c c7858c = C4087Y.f13770a;
                Object objM6224f = C4101g.m6224f(C6890q.f23247a.mo6852z0(), new C9176k(c9174j, null), c9132a);
                if (objM6224f != obj2) {
                    objM6224f = Unit.f64582a;
                }
                if (objM6224f == obj2) {
                    return obj2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.emittedSource = null;
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r7 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emitSource$lifecycle_livedata(AbstractC9138H<T> abstractC9138H, Continuation<? super InterfaceC4090a0> continuation) throws Throwable {
        C9133b c9133b;
        if (continuation instanceof C9133b) {
            c9133b = (C9133b) continuation;
            int i10 = c9133b.f31893d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9133b.f31893d = i10 - Integer.MIN_VALUE;
            } else {
                c9133b = new C9133b(this, continuation);
            }
        } else {
            c9133b = new C9133b(this, continuation);
        }
        Object objM6224f = c9133b.f31891b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9133b.f31893d;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            c9133b.f31890a = abstractC9138H;
            c9133b.f31893d = 1;
            if (clearSource$lifecycle_livedata(c9133b) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            abstractC9138H = c9133b.f31890a;
            C8541r.m11034b(objM6224f);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6224f);
        }
        C9174j c9174j = (C9174j) objM6224f;
        this.emittedSource = c9174j;
        return c9174j;
        c9133b.f31890a = null;
        c9133b.f31893d = 2;
        C7858c c7858c = C4087Y.f13770a;
        objM6224f = C4101g.m6224f(C6890q.f23247a.mo6852z0(), new C9168g(this, abstractC9138H, null), c9133b);
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.AbstractC9138H
    public void onActive() {
        super.onActive();
        C9160c<T> c9160c = this.blockRunner;
        if (c9160c != null) {
            C4059J0 c4059j0 = c9160c.f32000g;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            c9160c.f32000g = null;
            if (c9160c.f31999f != null) {
                return;
            }
            c9160c.f31999f = C4101g.m6221c(c9160c.f31997d, null, null, new C9158b(c9160c, null), 3);
        }
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.AbstractC9138H
    public void onInactive() {
        super.onInactive();
        C9160c<T> c9160c = this.blockRunner;
        if (c9160c != null) {
            if (c9160c.f32000g != null) {
                throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
            }
            C7858c c7858c = C4087Y.f13770a;
            c9160c.f32000g = C4101g.m6221c(c9160c.f31997d, C6890q.f23247a.mo6852z0(), null, new C9156a(c9160c, null), 2);
        }
    }

    public /* synthetic */ CoroutineLiveData(InterfaceC18310e interfaceC18310e, long j10, InterfaceC21237p interfaceC21237p, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? C18311f.f58862a : interfaceC18310e, (i10 & 2) != 0 ? 5000L : j10, interfaceC21237p);
    }
}
