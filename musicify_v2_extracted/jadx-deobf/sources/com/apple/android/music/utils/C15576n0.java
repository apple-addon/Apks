package com.apple.android.music.utils;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.common.views.C12137i;
import com.apple.android.music.common.views.C12139j;
import com.apple.android.music.common.views.C12141k;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13653e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p292Nj.C4054H;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p368Rb.C5065k;
import p803oi.InterfaceC21237p;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: com.apple.android.music.utils.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackQueuedAndSkipTo$job$1", m24904f = "LyricsCoroutines.kt", m24905l = {C13449BR.maxLevelText}, m24906m = "invokeSuspend")
public final class C15576n0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52721a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f52722b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2806x f52723c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f52724d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f52725e;

    /* JADX INFO: renamed from: com.apple.android.music.utils.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackQueuedAndSkipTo$job$1$1", m24904f = "LyricsCoroutines.kt", m24905l = {C13449BR.memoryUsageString, C13449BR.needsInputCode}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52726a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2806x f52727b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f52728c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f52729d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2806x c2806x, String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52727b = c2806x;
            this.f52728c = str;
            this.f52729d = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f52727b, this.f52728c, this.f52729d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Object> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009a, code lost:
        
            if (r11 == r0) goto L29;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            C25744w c25744w;
            CharSequence charSequence;
            String string;
            CharSequence charSequence2;
            C25746y c25746y;
            CharSequence charSequence3;
            C25746y c25746y2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52726a;
            String str = this.f52728c;
            C2806x c2806x = this.f52727b;
            String str2 = this.f52729d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f52726a = 1;
                if (C12079G.m16146f(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, new C5065k(4), this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c25744w = (C25744w) obj;
            if (c25744w != null || (c25746y2 = c25744w.f88928d) == null) {
                charSequence = null;
            } else {
                charSequence = c25746y2.f89110a;
            }
            Objects.toString(charSequence);
            if (c25744w != null || (c25746y = c25744w.f88928d) == null || (charSequence3 = c25746y.f89110a) == null) {
                string = null;
            } else {
                string = charSequence3.toString();
            }
            if (str.equals(string)) {
                charSequence2 = c25744w.f88928d.f89111b;
                if (!C19981l.m26521c(str2, charSequence2 != null ? charSequence2.toString() : null) || str2 == null) {
                    c2806x.mo4137y();
                    return Unit.f64582a;
                }
            }
            return new Integer(Log.w("LyricsCoroutines", "awaitPlaybackQueuedAndSkipTo(): received queue item title and artist DON'T match desired song title and artist. Unable to skip and play desired song!"));
            c25744w = c2806x.getCurrentTimeline().mo3571m(1, c2806x.f8085a, 0L).f88455c;
            C19981l.m26524f(c25744w, "getMediaItemAt(...)");
            C25746y c25746y3 = c25744w.f88928d;
            CharSequence charSequence4 = c25746y3.f89110a;
            String string2 = charSequence4 != null ? charSequence4.toString() : null;
            CharSequence charSequence5 = c25746y3.f89111b;
            String string3 = charSequence5 != null ? charSequence5.toString() : null;
            if (!str.equals(string2) || (!C19981l.m26521c(str2, string3) && str2 != null)) {
                this.f52726a = 2;
                C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
                c4111l.m6245s();
                C12141k c12141k = new C12141k(c2806x, c4111l);
                C12139j c12139j = new C12139j(c12141k, c4111l);
                c4111l.m6247u(new C12137i(c12141k, c12139j));
                C13653e.m17282E(c12141k);
                C13653e.m17283F(c12139j);
                obj = c4111l.m6244r();
            }
            if (c25744w != null) {
                charSequence = null;
            } else {
                charSequence = null;
            }
            Objects.toString(charSequence);
            if (c25744w != null) {
                string = null;
            } else {
                string = null;
            }
            if (str.equals(string)) {
                charSequence2 = c25744w.f88928d.f89111b;
                if (!C19981l.m26521c(str2, charSequence2 != null ? charSequence2.toString() : null)) {
                }
                c2806x.mo4137y();
                return Unit.f64582a;
            }
            return new Integer(Log.w("LyricsCoroutines", "awaitPlaybackQueuedAndSkipTo(): received queue item title and artist DON'T match desired song title and artist. Unable to skip and play desired song!"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15576n0(C2806x c2806x, String str, String str2, Continuation<? super C15576n0> continuation) {
        super(2, continuation);
        this.f52723c = c2806x;
        this.f52724d = str;
        this.f52725e = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C15576n0 c15576n0 = new C15576n0(this.f52723c, this.f52724d, this.f52725e, continuation);
        c15576n0.f52722b = obj;
        return c15576n0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15576n0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C4073Q0 e10;
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52721a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f52722b;
            try {
                a aVar = new a(this.f52723c, this.f52724d, this.f52725e, null);
                this.f52722b = interfaceC4052G2;
                this.f52721a = 1;
                if (C4076S0.m6183b(5000L, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } catch (C4073Q0 e11) {
                e10 = e11;
                interfaceC4052G = interfaceC4052G2;
                C4054H.m6144c(interfaceC4052G, "awaitPlaybackQueuedAndSkipTo(): Awaiting for the next playback item to be queued did not complete within the timeout (5000 ms)", e10);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f52722b;
            try {
                C8541r.m11034b(obj);
            } catch (C4073Q0 e12) {
                e10 = e12;
                C4054H.m6144c(interfaceC4052G, "awaitPlaybackQueuedAndSkipTo(): Awaiting for the next playback item to be queued did not complete within the timeout (5000 ms)", e10);
            }
        }
        return Unit.f64582a;
    }
}
