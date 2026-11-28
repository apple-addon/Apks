package p095E7;

import ai.C8541r;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: E7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.CollectionArtworkResolver$populateLibraryArtwork$urls$1", m24904f = "CollectionArtworkResolver.kt", m24905l = {C13449BR.showBottomMargin}, m24906m = "invokeSuspend")
public final class C1008e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String[]>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3220a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MutableLiveData<String[]> f3221b;

    /* JADX INFO: renamed from: E7.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.CollectionArtworkResolver$populateLibraryArtwork$urls$1$1", m24904f = "CollectionArtworkResolver.kt", m24905l = {C13449BR.showButton}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String[]>, Object> {

        /* JADX INFO: renamed from: a */
        public int f3222a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MutableLiveData<String[]> f3223b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MutableLiveData<String[]> mutableLiveData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3223b = mutableLiveData;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f3223b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String[]> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f3222a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            InterfaceC4864g interfaceC4864gM12818a = C9180n.m12818a(this.f3223b);
            this.f3222a = 1;
            Object objM16692v = C12947Q0.m16692v(interfaceC4864gM12818a, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1008e(MutableLiveData<String[]> mutableLiveData, Continuation<? super C1008e> continuation) {
        super(2, continuation);
        this.f3221b = mutableLiveData;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1008e(this.f3221b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String[]> continuation) {
        return ((C1008e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3220a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        a aVar = new a(this.f3221b, null);
        this.f3220a = 1;
        Object objM6185d = C4076S0.m6185d(10000L, aVar, this);
        return objM6185d == enumC18475a ? enumC18475a : objM6185d;
    }
}
