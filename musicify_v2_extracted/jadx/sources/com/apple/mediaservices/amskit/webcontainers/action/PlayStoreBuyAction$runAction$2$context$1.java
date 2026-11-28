package com.apple.mediaservices.amskit.webcontainers.action;

import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import android.content.Context;
import com.apple.android.music.library3.Q0;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Landroid/content/Context;", "<anonymous>", "(LNj/G;)Landroid/content/Context;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1", f = "AndroidBuyAction.kt", l = {79}, m = "invokeSuspend")
public final class PlayStoreBuyAction$runAction$2$context$1 extends i implements p<G, Continuation<? super Context>, Object> {
    int label;
    final /* synthetic */ PlayStoreBuyAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStoreBuyAction$runAction$2$context$1(PlayStoreBuyAction playStoreBuyAction, Continuation<? super PlayStoreBuyAction$runAction$2$context$1> continuation) {
        super(2, continuation);
        this.this$0 = playStoreBuyAction;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStoreBuyAction$runAction$2$context$1(this.this$0, continuation);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        final j0<WeakReference<Context>> activityContextHint = this.this$0.getActivityContextHint();
        InterfaceC1832g<Context> interfaceC1832g = new InterfaceC1832g<Context>() { // from class: com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1$invokeSuspend$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: MusicApp */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements InterfaceC1833h {
                final /* synthetic */ InterfaceC1833h $this_unsafeFlow;

                /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @e(c = "com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "AndroidBuyAction.kt", l = {52}, m = "emit")
                public static final class AnonymousClass1 extends c {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC1833h interfaceC1833h) {
                    this.$this_unsafeFlow = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i10 = anonymousClass1.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    a aVar = a.COROUTINE_SUSPENDED;
                    int i11 = anonymousClass1.label;
                    if (i11 == 0) {
                        r.b(obj2);
                        InterfaceC1833h interfaceC1833h = this.$this_unsafeFlow;
                        Object obj3 = ((WeakReference) obj).get();
                        if (obj3 != null) {
                            anonymousClass1.label = 1;
                            if (interfaceC1833h.emit(obj3, anonymousClass1) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            @Override // Qj.InterfaceC1832g
            public Object collect(InterfaceC1833h<? super Context> interfaceC1833h, Continuation continuation) {
                Object objCollect = activityContextHint.collect(new AnonymousClass2(interfaceC1833h), continuation);
                return objCollect == a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        };
        this.label = 1;
        Object objV = Q0.v(interfaceC1832g, this);
        return objV == aVar ? aVar : objV;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Context> continuation) {
        return ((PlayStoreBuyAction$runAction$2$context$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
