package p423U4;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: U4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1", m24904f = "LazyPagingItems.kt", m24905l = {C13449BR.isCollaborative, C13449BR.isDarkBG}, m24906m = "invokeSuspend")
public final class C6612f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f22353a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC18310e f22354b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6611e<Object> f22355c;

    /* JADX INFO: renamed from: U4.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1$1", m24904f = "LazyPagingItems.kt", m24905l = {C13449BR.isDarkBackground}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f22356a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6611e<Object> f22357b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6611e<Object> c6611e, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22357b = c6611e;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22357b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f22356a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f22356a = 1;
                C6611e<Object> c6611e = this.f22357b;
                c6611e.getClass();
                Object objM16681k = C12947Q0.m16681k(c6611e.f22347a, new C6610d(c6611e, null), this);
                if (objM16681k != obj2) {
                    objM16681k = Unit.f64582a;
                }
                if (objM16681k == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6612f(InterfaceC18310e interfaceC18310e, C6611e<Object> c6611e, Continuation<? super C6612f> continuation) {
        super(2, continuation);
        this.f22354b = interfaceC18310e;
        this.f22355c = c6611e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6612f(this.f22354b, this.f22355c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6612f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r6 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (p292Nj.C4101g.m6224f(r1, r7, r6) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        return r0;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f22353a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C18311f c18311f = C18311f.f58862a;
            InterfaceC18310e interfaceC18310e = this.f22354b;
            boolean zM26521c = C19981l.m26521c(interfaceC18310e, c18311f);
            C6611e<Object> c6611e = this.f22355c;
            if (zM26521c) {
                this.f22353a = 1;
                c6611e.getClass();
                Object objM16681k = C12947Q0.m16681k(c6611e.f22347a, new C6610d(c6611e, null), this);
                if (objM16681k != obj2) {
                    objM16681k = Unit.f64582a;
                }
            } else {
                a aVar = new a(c6611e, null);
                this.f22353a = 2;
            }
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
