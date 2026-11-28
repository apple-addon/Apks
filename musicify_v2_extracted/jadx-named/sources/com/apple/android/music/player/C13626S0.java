package com.apple.android.music.player;

import ai.C8541r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.PlayerHelper$playNext$4", m24904f = "PlayerHelper.kt", m24905l = {745}, m24906m = "invokeSuspend")
public final class C13626S0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47485a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f47486b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CollectionItemView f47487c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BaseActivity f47488d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ CollectionItemView f47489e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1355a f47490f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13626S0(CollectionItemView collectionItemView, BaseActivity baseActivity, CollectionItemView collectionItemView2, C1355a c1355a, Continuation continuation) {
        super(2, continuation);
        this.f47487c = collectionItemView;
        this.f47488d = baseActivity;
        this.f47489e = collectionItemView2;
        this.f47490f = c1355a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C13626S0 c13626s0 = new C13626S0(this.f47487c, this.f47488d, this.f47489e, this.f47490f, continuation);
        c13626s0.f47486b = obj;
        return c13626s0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13626S0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        PlaybackQueueItemProvider playbackQueueItemProviderBuild;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47485a;
        BaseActivity baseActivity = this.f47488d;
        CollectionItemView collectionItemView = this.f47487c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f47486b;
            this.f47486b = interfaceC4052G2;
            this.f47485a = 1;
            Object objM19420b = C15564i.m19420b(collectionItemView, baseActivity, false, true, this);
            if (objM19420b == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4052G = interfaceC4052G2;
            obj = objM19420b;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f47486b;
            C8541r.m11034b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            C19981l.m26525g(interfaceC4052G, "<this>");
            return Unit.f64582a;
        }
        if (this.f47489e.isInLibrary()) {
            LibraryItemPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName = new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView).playActivityFeatureName(C13606L0.m17240o(baseActivity));
            C1355a c1355a = this.f47490f;
            if (c1355a != null) {
                builderPlayActivityFeatureName.filterOfflineContent(c1355a.f4118a);
                builderPlayActivityFeatureName.filterByContentType(c1355a.f4119b);
                builderPlayActivityFeatureName.filterById(c1355a.f4121d);
            }
            C13606L0.f47246a.getClass();
            builderPlayActivityFeatureName.isMirroringRemoteQueue(C13606L0.m17241p());
            playbackQueueItemProviderBuild = builderPlayActivityFeatureName.build();
        } else {
            ItemListPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName2 = new ItemListPlaybackQueueItemProvider.Builder().item(collectionItemView instanceof PlaybackItem ? (PlaybackItem) collectionItemView : null).playActivityFeatureName(C13606L0.m17240o(baseActivity));
            C13606L0.f47246a.getClass();
            playbackQueueItemProviderBuild = builderPlayActivityFeatureName2.isMirroringRemoteQueue(C13606L0.m17241p()).build();
        }
        if (playbackQueueItemProviderBuild == null) {
            C19981l.m26525g(interfaceC4052G, "<this>");
            return Unit.f64582a;
        }
        C13606L0.m17226a(C13606L0.f47246a, playbackQueueItemProviderBuild, 3);
        return Unit.f64582a;
    }
}
