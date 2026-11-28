package com.apple.android.music.player;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p089E1.C0951K;
import p196J4.C2767q2;
import p259M6.C3651d;
import p292Nj.InterfaceC4052G;
import p313Oj.C4537d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$addCurrentItemToLibrary$1", m24904f = "MediaSessionCallbacks.kt", m24905l = {758, 760}, m24906m = "invokeSuspend")
public final class C13642a0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47596a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlayerMediaItem f47597b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13654e0 f47598c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaLibrary f47599d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3651d f47600e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2767q2 f47601f;

    /* JADX INFO: renamed from: com.apple.android.music.player.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$addCurrentItemToLibrary$1$2", m24904f = "MediaSessionCallbacks.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13654e0 f47602a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2767q2 f47603b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C13654e0 c13654e0, C2767q2 c2767q2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47602a = c13654e0;
            this.f47603b = c2767q2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47602a, this.f47603b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            this.f47602a.m17289t(this.f47603b, new C0951K(6));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13642a0(C2767q2 c2767q2, C3651d c3651d, MediaLibrary mediaLibrary, PlayerMediaItem playerMediaItem, C13654e0 c13654e0, Continuation continuation) {
        super(2, continuation);
        this.f47597b = playerMediaItem;
        this.f47598c = c13654e0;
        this.f47599d = mediaLibrary;
        this.f47600e = c3651d;
        this.f47601f = c2767q2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3651d c3651d = this.f47600e;
        return new C13642a0(this.f47601f, c3651d, this.f47599d, this.f47597b, this.f47598c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13642a0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (p292Nj.C4101g.m6224f(r1, r3, r6) == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47596a;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            MediaLibrary mediaLibrary = this.f47599d;
            C3651d c3651d = this.f47600e;
            this.f47596a = 1;
            if (C15515P0.m19376a(mediaLibrary.mo15078a(C10076o.m14386p(c3651d)), this) == enumC18475a) {
            }
            return enumC18475a;
            this.f47597b.getTitle();
            C13654e0 c13654e0 = this.f47598c;
            C4537d c4537d = c13654e0.f47645a.f48284y;
            a aVar = new a(c13654e0, this.f47601f, null);
            this.f47596a = 2;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
