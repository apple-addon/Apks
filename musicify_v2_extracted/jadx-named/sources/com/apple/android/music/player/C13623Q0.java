package com.apple.android.music.player;

import ai.C8541r;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p524Z6.InterfaceC8239f;
import p638f9.C18423b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p814p7.C21528a;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: com.apple.android.music.player.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.PlayerHelper$playItemCollectionWithShuffle$2", m24904f = "PlayerHelper.kt", m24905l = {C13449BR.isLive}, m24906m = "invokeSuspend")
public final class C13623Q0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47457a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CollectionItemView f47458b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f47459c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC8239f f47460d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f47461e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f47462f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f47463g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21222a<Unit> f47464h;

    /* JADX INFO: renamed from: com.apple.android.music.player.Q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC24286a<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8239f f47465a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f47466b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f47467c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ CollectionItemView f47468d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f47469e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f47470f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC21222a<Unit> f47471g;

        public a(InterfaceC8239f interfaceC8239f, boolean z10, boolean z11, CollectionItemView collectionItemView, Context context, String str, InterfaceC21222a<Unit> interfaceC21222a) {
            this.f47465a = interfaceC8239f;
            this.f47466b = z10;
            this.f47467c = z11;
            this.f47468d = collectionItemView;
            this.f47469e = context;
            this.f47470f = str;
            this.f47471g = interfaceC21222a;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0071  */
        /* JADX WARN: Code duplicated, block: B:27:0x0080  */
        @Override // p922w2.InterfaceC24286a
        public final void accept(Boolean bool) {
            PlaybackQueueItemProvider playbackQueueItemProviderBuild;
            boolean zBooleanValue = bool.booleanValue();
            InterfaceC8239f interfaceC8239f = this.f47465a;
            if (interfaceC8239f == null || interfaceC8239f.getItemCount() <= 0) {
                return;
            }
            int i10 = this.f47467c ? 0 : -1;
            boolean z10 = interfaceC8239f instanceof C18423b;
            Context context = this.f47469e;
            String str = this.f47470f;
            CollectionItemView collectionItemView = this.f47468d;
            boolean z11 = this.f47466b;
            if (z10) {
                LibraryItemListPlaybackQueueItemProvider.Builder builderGlobalShuffleMode = new LibraryItemListPlaybackQueueItemProvider.Builder().shuffleMode(z11 ? 1 : 0).globalShuffleMode(i10);
                if (z11) {
                    collectionItemView = null;
                }
                playbackQueueItemProviderBuild = builderGlobalShuffleMode.dataSource(interfaceC8239f, collectionItemView).playActivityFeatureName(C13606L0.m17240o(context)).recommendationId(str).build();
            } else {
                if (interfaceC8239f instanceof C21528a) {
                    Bundle bundle = ((C21528a) interfaceC8239f).f69803b;
                    if ((bundle != null ? bundle.getLong("medialibrary_pid", 0L) : 0L) != 0) {
                        LibraryItemListPlaybackQueueItemProvider.Builder builderGlobalShuffleMode2 = new LibraryItemListPlaybackQueueItemProvider.Builder().shuffleMode(z11 ? 1 : 0).globalShuffleMode(i10);
                        if (z11) {
                            collectionItemView = null;
                        }
                        playbackQueueItemProviderBuild = builderGlobalShuffleMode2.dataSource(interfaceC8239f, collectionItemView).playActivityFeatureName(C13606L0.m17240o(context)).recommendationId(str).build();
                    }
                }
                ItemListPlaybackQueueItemProvider.Builder builderGlobalShuffleMode3 = new ItemListPlaybackQueueItemProvider.Builder().shuffleMode(z11 ? 1 : 0).globalShuffleMode(i10);
                if (z11) {
                    collectionItemView = null;
                }
                ItemListPlaybackQueueItemProvider.Builder builderRecommendationId = builderGlobalShuffleMode3.dataSource(interfaceC8239f, collectionItemView).playActivityFeatureName(C13606L0.m17240o(context)).recommendationId(str);
                C13606L0.f47246a.getClass();
                playbackQueueItemProviderBuild = builderRecommendationId.isMirroringRemoteQueue(C13606L0.m17241p()).build();
            }
            this.f47471g.invoke();
            C13606L0.m17210E(0, 24, context, playbackQueueItemProviderBuild, zBooleanValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13623Q0(CollectionItemView collectionItemView, Context context, InterfaceC8239f interfaceC8239f, boolean z10, boolean z11, String str, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C13623Q0> continuation) {
        super(2, continuation);
        this.f47458b = collectionItemView;
        this.f47459c = context;
        this.f47460d = interfaceC8239f;
        this.f47461e = z10;
        this.f47462f = z11;
        this.f47463g = str;
        this.f47464h = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC21222a<Unit> interfaceC21222a = this.f47464h;
        return new C13623Q0(this.f47458b, this.f47459c, this.f47460d, this.f47461e, this.f47462f, this.f47463g, interfaceC21222a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13623Q0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47457a;
        CollectionItemView collectionItemView = this.f47458b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f47457a = 1;
            obj = C15564i.m19420b(collectionItemView, this.f47459c, false, true, this);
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
            C13606L0.f47246a.getClass();
            if (C13606L0.m17232g(collectionItemView)) {
                return Unit.f64582a;
            }
            if (!C13606L0.m17230e(null, collectionItemView)) {
                return Unit.f64582a;
            }
            InterfaceC21222a<Unit> interfaceC21222a = this.f47464h;
            InterfaceC8239f interfaceC8239f = this.f47460d;
            boolean z10 = this.f47461e;
            boolean z11 = this.f47462f;
            CollectionItemView collectionItemView2 = this.f47458b;
            Context context = this.f47459c;
            C13606L0.m17229d(collectionItemView2, context, new a(interfaceC8239f, z10, z11, collectionItemView2, context, this.f47463g, interfaceC21222a));
        }
        return Unit.f64582a;
    }
}
