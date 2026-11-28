package p453w7;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.InterfaceC6998s0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$PlaylistEditListItemHeader$7$1", f = "PlaylistEditMainSheetView.kt", l = {}, m = "invokeSuspend")
public final class D extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f80356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditViewModel f80357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6998s0 f80358c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$PlaylistEditListItemHeader$7$1$1", f = "PlaylistEditMainSheetView.kt", l = {BR.translation}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC6998s0 f80359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f80360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PlaylistEditViewModel f80361c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6998s0 f80362d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PlaylistEditViewModel playlistEditViewModel, InterfaceC6998s0 interfaceC6998s0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80361c = playlistEditViewModel;
            this.f80362d = interfaceC6998s0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80361c, this.f80362d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC6998s0 interfaceC6998s0;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f80360b;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6998s0 interfaceC6998s1 = this.f80362d;
                this.f80359a = interfaceC6998s1;
                this.f80360b = 1;
                Object playlistDuration = this.f80361c.getPlaylistDuration(this);
                if (playlistDuration == aVar) {
                    return aVar;
                }
                obj = playlistDuration;
                interfaceC6998s0 = interfaceC6998s1;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6998s0 = this.f80359a;
                r.b(obj);
            }
            interfaceC6998s0.r(((Number) obj).longValue());
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(PlaylistEditViewModel playlistEditViewModel, InterfaceC6998s0 interfaceC6998s0, Continuation<? super D> continuation) {
        super(2, continuation);
        this.f80357b = playlistEditViewModel;
        this.f80358c = interfaceC6998s0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        D d10 = new D(this.f80357b, this.f80358c, continuation);
        d10.f80356a = obj;
        return d10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((D) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        C1699g.c((G) this.f80356a, Y.f13596a, null, new a(this.f80357b, this.f80358c, null), 2);
        return Unit.f62964a;
    }
}
