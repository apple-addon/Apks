package com.apple.android.music.player;

import ai.C8541r;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2103d1;
import p196J4.C2767q2;
import p259M6.C3651d;
import p292Nj.InterfaceC4052G;
import p313Oj.C4537d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$removeCurrentItemFromLibrary$1", m24904f = "MediaSessionCallbacks.kt", m24905l = {796, 798}, m24906m = "invokeSuspend")
public final class C13822h0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f48216a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13654e0 f48217b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlayerMediaItem f48218c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaLibrary f48219d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3651d f48220e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2767q2 f48221f;

    /* JADX INFO: renamed from: com.apple.android.music.player.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$removeCurrentItemFromLibrary$1$2", m24904f = "MediaSessionCallbacks.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13654e0 f48222a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2767q2 f48223b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C13654e0 c13654e0, C2767q2 c2767q2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f48222a = c13654e0;
            this.f48223b = c2767q2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f48222a, this.f48223b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            this.f48222a.m17289t(this.f48223b, new C2103d1(6));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13822h0(C2767q2 c2767q2, C3651d c3651d, MediaLibrary mediaLibrary, PlayerMediaItem playerMediaItem, C13654e0 c13654e0, Continuation continuation) {
        super(2, continuation);
        this.f48217b = c13654e0;
        this.f48218c = playerMediaItem;
        this.f48219d = mediaLibrary;
        this.f48220e = c3651d;
        this.f48221f = c2767q2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3651d c3651d = this.f48220e;
        C2767q2 c2767q2 = this.f48221f;
        C13654e0 c13654e0 = this.f48217b;
        return new C13822h0(c2767q2, c3651d, this.f48219d, this.f48218c, c13654e0, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13822h0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (p292Nj.C4101g.m6224f(r7, r1, r6) == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f48216a;
        C13654e0 c13654e0 = this.f48217b;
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
            c13654e0.f47645a.m17469e(MediaSessionConstants.METADATA_KEY_LIKE_STATE);
            MediaLibrary mediaLibrary = this.f48219d;
            C3651d c3651d = this.f48220e;
            this.f48216a = 1;
            if (C15515P0.m19376a(mediaLibrary.mo15089m(c3651d, false), this) == enumC18475a) {
            }
            return enumC18475a;
            this.f48218c.getTitle();
            C4537d c4537d = c13654e0.f47645a.f48284y;
            a aVar = new a(c13654e0, this.f48221f, null);
            this.f48216a = 2;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
