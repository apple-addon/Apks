package p423U4;

import ai.C8541r;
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

/* JADX INFO: renamed from: U4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1", m24904f = "LazyPagingItems.kt", m24905l = {C13449BR.isEnabled, C13449BR.isExplanationVisible}, m24906m = "invokeSuspend")
public final class C6613g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f22358a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC18310e f22359b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6611e<Object> f22360c;

    /* JADX INFO: renamed from: U4.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1$1", m24904f = "LazyPagingItems.kt", m24905l = {C13449BR.isExplicit}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f22361a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6611e<Object> f22362b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6611e<Object> c6611e, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22362b = c6611e;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22362b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f22361a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f22361a = 1;
                if (this.f22362b.m8960a(this) == enumC18475a) {
                    return enumC18475a;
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
    public C6613g(InterfaceC18310e interfaceC18310e, C6611e<Object> c6611e, Continuation<? super C6613g> continuation) {
        super(2, continuation);
        this.f22359b = interfaceC18310e;
        this.f22360c = c6611e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6613g(this.f22359b, this.f22360c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6613g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (r4.m8960a(r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (p292Nj.C4101g.m6224f(r1, r6, r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return r0;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f22358a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C18311f c18311f = C18311f.f58862a;
            InterfaceC18310e interfaceC18310e = this.f22359b;
            boolean zM26521c = C19981l.m26521c(interfaceC18310e, c18311f);
            C6611e<Object> c6611e = this.f22360c;
            if (zM26521c) {
                this.f22358a = 1;
            } else {
                a aVar = new a(c6611e, null);
                this.f22358a = 2;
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
