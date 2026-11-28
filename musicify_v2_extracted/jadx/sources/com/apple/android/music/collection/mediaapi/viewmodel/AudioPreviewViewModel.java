package com.apple.android.music.collection.mediaapi.viewmodel;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.j0;
import Qj.z0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.queue.LookupType;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R*\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "progress", "", "updatePreviewPlayProgress", "(F)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", LookupType.ITEM, "playPreviewForEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "resetPreviewState", "onCleared", "Lz0/t0;", "itemPreviewed", "Lz0/t0;", "getItemPreviewed", "()Lz0/t0;", "setItemPreviewed", "(Lz0/t0;)V", "Lb8/c;", "previewPlayer", "Lb8/c;", "getPreviewPlayer", "()Lb8/c;", "setPreviewPlayer", "(Lb8/c;)V", "LQj/j0;", "_previewProgressStateFlow", "LQj/j0;", "getPreviewProgressStateFlow", "()LQj/j0;", "previewProgressStateFlow", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioPreviewViewModel extends b0 {
    public static final int $stable = 8;
    private p032b8.c previewPlayer;
    private InterfaceC7000t0<MediaEntity> itemPreviewed = C4.f.h(null);
    private j0<Float> _previewProgressStateFlow = z0.a(Float.valueOf(0.0f));

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$playPreviewForEntity$1", f = "AudioPreviewViewModel.kt", l = {52, 64}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f39392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AudioPreviewViewModel f39393c;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$playPreviewForEntity$1$1", f = "AudioPreviewViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C0466a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AudioPreviewViewModel f39394a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f39395b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0466a(AudioPreviewViewModel audioPreviewViewModel, String str, Continuation<? super C0466a> continuation) {
                super(2, continuation);
                this.f39394a = audioPreviewViewModel;
                this.f39395b = str;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0466a(this.f39394a, this.f39395b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0466a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                p032b8.c previewPlayer = this.f39394a.getPreviewPlayer();
                if (previewPlayer != null) {
                    previewPlayer.a(this.f39395b);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, AudioPreviewViewModel audioPreviewViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39392b = mediaEntity;
            this.f39393c = audioPreviewViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39392b, this.f39393c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0074  */
        /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
        
            if (r10 == r0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00da, code lost:
        
            if (Nj.C1699g.f(r1, r4, r9) == r0) goto L52;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 224
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final InterfaceC7000t0<MediaEntity> getItemPreviewed() {
        return this.itemPreviewed;
    }

    public final p032b8.c getPreviewPlayer() {
        return this.previewPlayer;
    }

    public final j0<Float> getPreviewProgressStateFlow() {
        return this._previewProgressStateFlow;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        this.itemPreviewed.setValue(null);
        p032b8.c cVar = this.previewPlayer;
        if (cVar != null) {
            cVar.f35390b.stop();
            cVar.c();
        }
        p032b8.c cVar2 = this.previewPlayer;
        if (cVar2 != null) {
            cVar2.b();
        }
        this.previewPlayer = null;
    }

    public final void playPreviewForEntity(MediaEntity item) {
        kotlin.jvm.internal.l.g(item, "item");
        Objects.toString(this.previewPlayer);
        if (item != this.itemPreviewed.getValue()) {
            this._previewProgressStateFlow.setValue(Float.valueOf(0.01f));
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b, null, new a(item, this, null), 2);
            return;
        }
        this.itemPreviewed.setValue(null);
        getPreviewProgressStateFlow().setValue(Float.valueOf(0.0f));
        p032b8.c cVar2 = this.previewPlayer;
        if (cVar2 != null) {
            cVar2.f35390b.pause();
            cVar2.c();
        }
    }

    public final void resetPreviewState() {
        Attributes attributes;
        MediaEntity value = this.itemPreviewed.getValue();
        if (value != null && (attributes = value.getAttributes()) != null) {
            attributes.setPreviewPlaying(Boolean.FALSE);
        }
        this.itemPreviewed.setValue(null);
        p032b8.c cVar = this.previewPlayer;
        if (cVar != null) {
            cVar.f35390b.stop();
            cVar.c();
        }
    }

    public final void setItemPreviewed(InterfaceC7000t0<MediaEntity> interfaceC7000t0) {
        kotlin.jvm.internal.l.g(interfaceC7000t0, "<set-?>");
        this.itemPreviewed = interfaceC7000t0;
    }

    public final void setPreviewPlayer(p032b8.c cVar) {
        this.previewPlayer = cVar;
    }

    public final void updatePreviewPlayProgress(float progress) {
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        MediaEntity value = this.itemPreviewed.getValue();
        if (value != null && (attributes3 = value.getAttributes()) != null) {
            attributes3.setPreviewProgress(Float.valueOf(progress / 100));
        }
        if (progress > 0.0f) {
            this._previewProgressStateFlow.setValue(Float.valueOf(progress / 100));
        }
        if (progress >= 100.0f) {
            MediaEntity value2 = this.itemPreviewed.getValue();
            if (value2 != null && (attributes2 = value2.getAttributes()) != null) {
                attributes2.setPreviewPlaying(Boolean.FALSE);
            }
            MediaEntity value3 = this.itemPreviewed.getValue();
            if (value3 == null || (attributes = value3.getAttributes()) == null) {
                return;
            }
            attributes.setPreviewProgress(Float.valueOf(0.0f));
        }
    }
}
