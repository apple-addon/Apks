package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p201J9.InterfaceC2854a;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.B1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$1", m24904f = "PlaylistEditFragment.kt", m24905l = {1086, 1094}, m24906m = "invokeSuspend")
public final class C10787B1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f39845a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f39846b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4059J0 f39847c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ PlaylistEditFragment f39848d;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.B1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$1$1", m24904f = "PlaylistEditFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f39849a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaylistEditFragment f39850b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f39851c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, PlaylistEditFragment playlistEditFragment, long j10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39849a = interfaceC21233l;
            this.f39850b = playlistEditFragment;
            this.f39851c = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39849a, this.f39850b, this.f39851c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            this.f39849a.invoke(Boolean.FALSE);
            PlaylistEditFragment playlistEditFragment = this.f39850b;
            playlistEditFragment.onBackPressed();
            playlistEditFragment.m15519E1(this.f39851c);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10787B1(InterfaceC21233l interfaceC21233l, C4059J0 c4059j0, PlaylistEditFragment playlistEditFragment, Continuation continuation) {
        super(2, continuation);
        this.f39846b = interfaceC21233l;
        this.f39847c = c4059j0;
        this.f39848d = playlistEditFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10787B1(this.f39846b, this.f39847c, this.f39848d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10787B1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r13.mo6130L(r12) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (p292Nj.C4101g.m6224f(r13, r6, r12) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        return r1;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f39845a;
        InterfaceC21233l<Boolean, Unit> interfaceC21233l = this.f39846b;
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
            interfaceC21233l.invoke(Boolean.TRUE);
            C4059J0 c4059j0 = this.f39847c;
            this.f39845a = 1;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            interfaceC21233l.invoke(Boolean.FALSE);
        }
        HashMap<String, String> map = PlaylistEditFragment.f40032e;
        PlaylistEditFragment playlistEditFragment = this.f39848d;
        InterfaceC2854a playlistEditSession = playlistEditFragment.m15517A1().getPlaylistEditSession();
        long jPlaylistPersistentID = playlistEditSession != null ? playlistEditSession.playlistPersistentID() : 0L;
        playlistEditFragment.m15517A1().endSession();
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e abstractC4538e = C6890q.f23247a;
        a aVar = new a(this.f39846b, this.f39848d, jPlaylistPersistentID, null);
        this.f39845a = 2;
    }
}
