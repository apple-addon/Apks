package com.apple.android.music.utils;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p196J4.C2806x;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p368Rb.C5065k;
import p803oi.InterfaceC21237p;
import p987z3.C25744w;

/* JADX INFO: renamed from: com.apple.android.music.utils.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackAndSeekTo$job$1", m24904f = "LyricsCoroutines.kt", m24905l = {C13449BR.isPlayerVisible, C13449BR.isSeeAllInvisible}, m24906m = "invokeSuspend")
public final class C15574m0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2806x f52716b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f52717c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f52718d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15574m0(C2806x c2806x, String str, int i10, Continuation<? super C15574m0> continuation) {
        super(2, continuation);
        this.f52716b = c2806x;
        this.f52717c = str;
        this.f52718d = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15574m0(this.f52716b, this.f52717c, this.f52718d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15574m0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r7 == r0) goto L22;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52715a;
        String str2 = this.f52717c;
        C2806x c2806x = this.f52716b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f52715a = 1;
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
        str = (String) obj;
        if (str2.equals(str)) {
            c2806x.seekTo(this.f52718d);
        } else {
            C4060K.m6151c(Log.w("LyricsCoroutines", "awaitPlaybackAndSeekTo(): received playbackId DOESN'T match shared lyrics song adamId. Unable to skip ahead to lyric snippet start point!"));
        }
        return Unit.f64582a;
        C25744w c25744wMo4100c = c2806x.mo4100c();
        str = c25744wMo4100c != null ? c25744wMo4100c.f88925a : null;
        if (!str2.equals(str)) {
            this.f52715a = 2;
            obj = C12079G.m16141a(c2806x, this);
        }
        if (str2.equals(str)) {
            c2806x.seekTo(this.f52718d);
        } else {
            C4060K.m6151c(Log.w("LyricsCoroutines", "awaitPlaybackAndSeekTo(): received playbackId DOESN'T match shared lyrics song adamId. Unable to skip ahead to lyric snippet start point!"));
        }
        return Unit.f64582a;
    }
}
