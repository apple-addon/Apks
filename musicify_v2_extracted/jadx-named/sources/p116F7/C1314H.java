package p116F7;

import ai.C8541r;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21237p;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: renamed from: F7.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$trackProgressFlow$1", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {C13449BR.horizontalMarginOverride}, m24906m = "invokeSuspend")
public final class C1314H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Float>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3990a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3991b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1341x f3992c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f3993d;

    /* JADX INFO: renamed from: F7.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC23302c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f3994a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4694t<Float> f3995b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j10, InterfaceC4694t<? super Float> interfaceC4694t) {
            this.f3994a = j10;
            this.f3995b = interfaceC4694t;
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f3994a);
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
            this.f3995b.mo6950e(Float.valueOf(f10));
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
            C19981l.m26525g(newState, "newState");
            Objects.toString(c23301b);
            newState.toString();
        }

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1314H(C1341x c1341x, long j10, Continuation<? super C1314H> continuation) {
        super(2, continuation);
        this.f3992c = c1341x;
        this.f3993d = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1314H c1314h = new C1314H(this.f3992c, this.f3993d, continuation);
        c1314h.f3991b = obj;
        return c1314h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super Float> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C1314H) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3990a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.f3991b;
            a aVar = new a(this.f3993d, interfaceC4694t);
            C12357a.m16321q(aVar);
            C1341x c1341x = this.f3992c;
            c1341x.f4049k.add(aVar);
            C1313G c1313g = new C1313G(c1341x, 0, aVar);
            this.f3990a = 1;
            if (C4692r.m6982a(interfaceC4694t, c1313g, this) == enumC18475a) {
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
