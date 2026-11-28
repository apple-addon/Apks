package p116F7;

import ai.C8541r;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21237p;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: renamed from: F7.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$downloadStateEvents$1", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {C13449BR.hasProfile}, m24906m = "invokeSuspend")
public final class C1307A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Pair<? extends C23301b, ? extends EnumC23303d>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3964a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3965b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1341x f3966c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307A(C1341x c1341x, Continuation<? super C1307A> continuation) {
        super(2, continuation);
        this.f3966c = c1341x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1307A c1307a = new C1307A(this.f3966c, continuation);
        c1307a.f3965b = obj;
        return c1307a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super Pair<? extends C23301b, ? extends EnumC23303d>> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C1307A) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3964a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.f3965b;
            a aVar = new a(interfaceC4694t);
            C12357a.m16321q(aVar);
            C1341x c1341x = this.f3966c;
            c1341x.f4049k.add(aVar);
            C1343z c1343z = new C1343z(c1341x, 0, aVar);
            this.f3964a = 1;
            if (C4692r.m6982a(interfaceC4694t, c1343z, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: F7.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC23302c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4694t<Pair<? extends C23301b, ? extends EnumC23303d>> f3967a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4694t<? super Pair<? extends C23301b, ? extends EnumC23303d>> interfaceC4694t) {
            this.f3967a = interfaceC4694t;
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return null;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
            C19981l.m26525g(newState, "newState");
            Objects.toString(c23301b);
            newState.toString();
            this.f3967a.mo6950e(new Pair<>(c23301b, newState));
        }

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            return false;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
        }
    }
}
