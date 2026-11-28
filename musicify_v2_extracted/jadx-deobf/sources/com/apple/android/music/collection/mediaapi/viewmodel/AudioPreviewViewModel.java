package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Preview;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.queue.LookupType;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p048C4.C0558f;
import p118F9.C1358d;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p566b8.C9848c;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R*\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "progress", "", "updatePreviewPlayProgress", "(F)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", LookupType.ITEM, "playPreviewForEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "resetPreviewState", "onCleared", "Lz0/t0;", "itemPreviewed", "Lz0/t0;", "getItemPreviewed", "()Lz0/t0;", "setItemPreviewed", "(Lz0/t0;)V", "Lb8/c;", "previewPlayer", "Lb8/c;", "getPreviewPlayer", "()Lb8/c;", "setPreviewPlayer", "(Lb8/c;)V", "LQj/j0;", "_previewProgressStateFlow", "LQj/j0;", "getPreviewProgressStateFlow", "()LQj/j0;", "previewProgressStateFlow", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioPreviewViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private C9848c previewPlayer;
    private InterfaceC25623t0<MediaEntity> itemPreviewed = C0558f.m1093h(null);
    private InterfaceC4871j0<Float> _previewProgressStateFlow = C4903z0.m7132a(Float.valueOf(0.0f));

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$playPreviewForEntity$1", m24904f = "AudioPreviewViewModel.kt", m24905l = {52, 64}, m24906m = "invokeSuspend")
    public static final class C11065a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40569a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f40570b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AudioPreviewViewModel f40571c;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$playPreviewForEntity$1$1", m24904f = "AudioPreviewViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AudioPreviewViewModel f40572a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f40573b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AudioPreviewViewModel audioPreviewViewModel, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40572a = audioPreviewViewModel;
                this.f40573b = str;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40572a, this.f40573b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C9848c previewPlayer = this.f40572a.getPreviewPlayer();
                if (previewPlayer != null) {
                    previewPlayer.m14165a(this.f40573b);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11065a(MediaEntity mediaEntity, AudioPreviewViewModel audioPreviewViewModel, Continuation<? super C11065a> continuation) {
            super(2, continuation);
            this.f40570b = mediaEntity;
            this.f40571c = audioPreviewViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11065a(this.f40570b, this.f40571c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11065a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0074  */
        /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
        
            if (r10 == r0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00da, code lost:
        
            if (p292Nj.C4101g.m6224f(r1, r4, r9) == r0) goto L52;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List<Preview> previews;
            Preview preview;
            String url;
            List<Preview> previews2;
            Preview preview2;
            MediaEntity[] data;
            MediaEntity mediaEntity;
            Attributes attributes;
            List<Preview> previews3;
            Preview preview3;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40569a;
            AudioPreviewViewModel audioPreviewViewModel = this.f40571c;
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
            MediaEntity mediaEntity2 = this.f40570b;
            Attributes attributes2 = mediaEntity2.getAttributes();
            if (attributes2 != null) {
                attributes2.setPreviewPlaying(Boolean.TRUE);
            }
            audioPreviewViewModel.getItemPreviewed().setValue(mediaEntity2);
            Attributes attributes3 = mediaEntity2.getAttributes();
            String url2 = (attributes3 == null || (previews2 = attributes3.getPreviews()) == null || (preview2 = (Preview) C10083v.m14448d0(previews2)) == null) ? null : preview2.getUrl();
            if (url2 != null && url2.length() != 0) {
                Attributes attributes4 = mediaEntity2.getAttributes();
                if (attributes4 == null || (previews = attributes4.getPreviews()) == null || (preview = (Preview) C10083v.m14448d0(previews)) == null) {
                    url = null;
                } else {
                    url = preview.getUrl();
                }
                if (url != null) {
                    C7858c c7858c = C4087Y.f13770a;
                    AbstractC4538e abstractC4538e = C6890q.f23247a;
                    a aVar = new a(audioPreviewViewModel, url, null);
                    this.f40569a = 2;
                }
                return Unit.f64582a;
            }
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            String type = mediaEntity2.getType();
            C19981l.m26522d(type);
            String id2 = mediaEntity2.getId();
            C19981l.m26522d(id2);
            List<String> listM568l = C0354c.m568l(id2);
            Map<String, String> mapM2285a = C1358d.m2285a("extend[songs]", "preview");
            this.f40569a = 1;
            obj = companion.getEntitiesWithIds(type, listM568l, mapM2285a, this);
            return enumC18475a;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null || (attributes = mediaEntity.getAttributes()) == null || (previews3 = attributes.getPreviews()) == null || (preview3 = (Preview) C10083v.m14448d0(previews3)) == null) {
                url = null;
            } else {
                url = preview3.getUrl();
            }
            if (url != null) {
                C7858c c7858c2 = C4087Y.f13770a;
                AbstractC4538e abstractC4538e2 = C6890q.f23247a;
                a aVar2 = new a(audioPreviewViewModel, url, null);
                this.f40569a = 2;
            }
            return Unit.f64582a;
        }
    }

    public final InterfaceC25623t0<MediaEntity> getItemPreviewed() {
        return this.itemPreviewed;
    }

    public final C9848c getPreviewPlayer() {
        return this.previewPlayer;
    }

    public final InterfaceC4871j0<Float> getPreviewProgressStateFlow() {
        return this._previewProgressStateFlow;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        this.itemPreviewed.setValue(null);
        C9848c c9848c = this.previewPlayer;
        if (c9848c != null) {
            c9848c.f35937b.stop();
            c9848c.m14167c();
        }
        C9848c c9848c2 = this.previewPlayer;
        if (c9848c2 != null) {
            c9848c2.m14166b();
        }
        this.previewPlayer = null;
    }

    public final void playPreviewForEntity(MediaEntity item) {
        C19981l.m26525g(item, "item");
        Objects.toString(this.previewPlayer);
        if (item != this.itemPreviewed.getValue()) {
            this._previewProgressStateFlow.setValue(Float.valueOf(0.01f));
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11065a(item, this, null), 2);
            return;
        }
        this.itemPreviewed.setValue(null);
        getPreviewProgressStateFlow().setValue(Float.valueOf(0.0f));
        C9848c c9848c = this.previewPlayer;
        if (c9848c != null) {
            c9848c.f35937b.pause();
            c9848c.m14167c();
        }
    }

    public final void resetPreviewState() {
        Attributes attributes;
        MediaEntity value = this.itemPreviewed.getValue();
        if (value != null && (attributes = value.getAttributes()) != null) {
            attributes.setPreviewPlaying(Boolean.FALSE);
        }
        this.itemPreviewed.setValue(null);
        C9848c c9848c = this.previewPlayer;
        if (c9848c != null) {
            c9848c.f35937b.stop();
            c9848c.m14167c();
        }
    }

    public final void setItemPreviewed(InterfaceC25623t0<MediaEntity> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.itemPreviewed = interfaceC25623t0;
    }

    public final void setPreviewPlayer(C9848c c9848c) {
        this.previewPlayer = c9848c;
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
