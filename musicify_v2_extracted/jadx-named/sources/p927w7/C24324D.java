package p927w7;

import ai.C8541r;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25620s0;

/* JADX INFO: renamed from: w7.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$PlaylistEditListItemHeader$7$1", m24904f = "PlaylistEditMainSheetView.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24324D extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f82187a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistEditViewModel f82188b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25620s0 f82189c;

    /* JADX INFO: renamed from: w7.D$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$PlaylistEditListItemHeader$7$1$1", m24904f = "PlaylistEditMainSheetView.kt", m24905l = {C13449BR.translation}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC25620s0 f82190a;

        /* JADX INFO: renamed from: b */
        public int f82191b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PlaylistEditViewModel f82192c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25620s0 f82193d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PlaylistEditViewModel playlistEditViewModel, InterfaceC25620s0 interfaceC25620s0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f82192c = playlistEditViewModel;
            this.f82193d = interfaceC25620s0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f82192c, this.f82193d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC25620s0 interfaceC25620s0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f82191b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC25620s0 interfaceC25620s1 = this.f82193d;
                this.f82190a = interfaceC25620s1;
                this.f82191b = 1;
                Object playlistDuration = this.f82192c.getPlaylistDuration(this);
                if (playlistDuration == enumC18475a) {
                    return enumC18475a;
                }
                obj = playlistDuration;
                interfaceC25620s0 = interfaceC25620s1;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC25620s0 = this.f82190a;
                C8541r.m11034b(obj);
            }
            interfaceC25620s0.mo31953r(((Number) obj).longValue());
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24324D(PlaylistEditViewModel playlistEditViewModel, InterfaceC25620s0 interfaceC25620s0, Continuation<? super C24324D> continuation) {
        super(2, continuation);
        this.f82188b = playlistEditViewModel;
        this.f82189c = interfaceC25620s0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C24324D c24324d = new C24324D(this.f82188b, this.f82189c, continuation);
        c24324d.f82187a = obj;
        return c24324d;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24324D) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4101g.m6221c((InterfaceC4052G) this.f82187a, C4087Y.f13770a, null, new a(this.f82188b, this.f82189c, null), 2);
        return Unit.f64582a;
    }
}
