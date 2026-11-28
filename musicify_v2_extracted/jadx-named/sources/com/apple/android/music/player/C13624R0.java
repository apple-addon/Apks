package com.apple.android.music.player;

import ai.C8541r;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p118F9.C1355a;
import p196J4.C2775r4;
import p196J4.C2806x;
import p292Nj.InterfaceC4052G;
import p692ia.C19132a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.PlayerHelper$playNext$1", m24904f = "PlayerHelper.kt", m24905l = {700}, m24906m = "invokeSuspend")
public final class C13624R0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47472a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CollectionItemView f47473b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f47474c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f47475d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1355a f47476e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C13643a1 f47477f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13624R0(CollectionItemView collectionItemView, Context context, int i10, C1355a c1355a, C13643a1 c13643a1, Continuation continuation) {
        super(2, continuation);
        this.f47473b = collectionItemView;
        this.f47474c = context;
        this.f47475d = i10;
        this.f47476e = c1355a;
        this.f47477f = c13643a1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13624R0(this.f47473b, this.f47474c, this.f47475d, this.f47476e, this.f47477f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13624R0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C2806x c2806x;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47472a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            CollectionItemView collectionItemView = this.f47473b;
            Context context = this.f47474c;
            this.f47472a = 1;
            obj = C15564i.m19420b(collectionItemView, context, false, true, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            C13606L0 c13606l0 = C13606L0.f47246a;
            Context context2 = this.f47474c;
            CollectionItemView collectionItemView2 = this.f47473b;
            int i11 = this.f47475d;
            C1355a c1355a = this.f47476e;
            c13606l0.getClass();
            PlaybackQueueItemProvider playbackQueueItemProviderM17237l = C13606L0.m17237l(context2, collectionItemView2, null, -1, false, false, i11, c1355a, null);
            if (playbackQueueItemProviderM17237l != null && (c2806x = C19132a.f61314f) != null) {
                Bundle bundle = new Bundle(2);
                bundle.putParcelable(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER, playbackQueueItemProviderM17237l);
                bundle.putInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 3);
                c2806x.m4128q0(new C2775r4(MediaSessionConstants.COMMAND_ADD_QUEUE_ITEMS, bundle), bundle);
                C13643a1 c13643a1 = this.f47477f;
                if (c13643a1 != null) {
                    c13643a1.invoke(Boolean.TRUE);
                }
                return Unit.f64582a;
            }
        }
        C13643a1 c13643a2 = this.f47477f;
        if (c13643a2 != null) {
            c13643a2.invoke(Boolean.FALSE);
        }
        return Unit.f64582a;
    }
}
