package com.apple.android.music.player;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p509z3.C7059w;

/* JADX INFO: renamed from: com.apple.android.music.player.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onAddMediaItems$2", f = "MediaSessionCallbacks.kt", l = {383}, m = "invokeSuspend")
public final class C3887c0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super List<C7059w>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f46347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3891e0 f46348d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3887c0(String str, Bundle bundle, C3891e0 c3891e0, Continuation<? super C3887c0> continuation) {
        super(2, continuation);
        this.f46346b = str;
        this.f46347c = bundle;
        this.f46348d = c3891e0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3887c0(this.f46346b, this.f46347c, this.f46348d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super List<C7059w>> continuation) {
        return ((C3887c0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        String strA;
        MediaEntity[] data;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46345a;
        MediaEntity mediaEntity = null;
        String str = "";
        Bundle bundle = this.f46347c;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                if (bundle != null) {
                    bundle.getString("android.intent.extra.focus");
                }
                String str2 = this.f46346b;
                this.f46345a = 1;
                Ea.b bVar = Ea.b.f3295a;
                bVar.getClass();
                if (bundle != null) {
                    Ea.b.l(bundle);
                    Ea.b.c.a aVar2 = Ea.b.c.Companion;
                    String strJ = Ea.b.j(bundle);
                    if (strJ == null) {
                        strJ = "";
                    }
                    aVar2.getClass();
                    strA = Ea.b.c.a.a(strJ);
                } else {
                    strA = null;
                }
                obj = bVar.m(Ea.b.g(str2, strA, bundle), strA, false, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                mediaEntity = (MediaEntity) p042bi.n.S(data);
            }
            if (mediaEntity == null) {
                return new ArrayList();
            }
            int contentType = mediaEntity.getContentType();
            String id2 = mediaEntity.getId();
            if (id2 != null) {
                str = id2;
            }
            mediaEntity.getTitle();
            this.f46348d.f46374a.f46992h.prepare(contentType == 9 ? new RadioPlaybackQueueItemProvider.Builder().sourceItem(mediaEntity.toCollectionItemView(bundle)).build() : new StorePlaybackQueueItemProvider.Builder(str).build(), 1, true);
            P.f46089a.getClass();
            return p042bi.o.v(P.d(mediaEntity));
        } catch (Exception e10) {
            e10.getMessage();
            return new ArrayList();
        }
    }
}
