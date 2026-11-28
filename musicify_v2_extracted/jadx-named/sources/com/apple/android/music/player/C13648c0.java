package com.apple.android.music.player;

import ai.C8541r;
import android.os.Bundle;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p098Ea.C1043b;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p987z3.C25744w;

/* JADX INFO: renamed from: com.apple.android.music.player.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$onAddMediaItems$2", m24904f = "MediaSessionCallbacks.kt", m24905l = {383}, m24906m = "invokeSuspend")
public final class C13648c0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<C25744w>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47616a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f47617b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f47618c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C13654e0 f47619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13648c0(String str, Bundle bundle, C13654e0 c13654e0, Continuation<? super C13648c0> continuation) {
        super(2, continuation);
        this.f47617b = str;
        this.f47618c = bundle;
        this.f47619d = c13654e0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13648c0(this.f47617b, this.f47618c, this.f47619d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<C25744w>> continuation) {
        return ((C13648c0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        String strM1780a;
        MediaEntity[] data;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47616a;
        MediaEntity mediaEntity = null;
        String str = "";
        Bundle bundle = this.f47618c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (bundle != null) {
                    bundle.getString("android.intent.extra.focus");
                }
                String str2 = this.f47617b;
                this.f47616a = 1;
                C1043b c1043b = C1043b.f3301a;
                c1043b.getClass();
                if (bundle != null) {
                    C1043b.m1775l(bundle);
                    C1043b.c.a aVar = C1043b.c.Companion;
                    String strM1773j = C1043b.m1773j(bundle);
                    if (strM1773j == null) {
                        strM1773j = "";
                    }
                    aVar.getClass();
                    strM1780a = C1043b.c.a.m1780a(strM1773j);
                } else {
                    strM1780a = null;
                }
                obj = c1043b.m1776m(C1043b.m1770g(str2, strM1780a, bundle), strM1780a, false, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                mediaEntity = (MediaEntity) C10075n.m14359S(data);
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
            this.f47619d.f47645a.f48267h.prepare(contentType == 9 ? new RadioPlaybackQueueItemProvider.Builder().sourceItem(mediaEntity.toCollectionItemView(bundle)).build() : new StorePlaybackQueueItemProvider.Builder(str).build(), 1, true);
            C13616P.f47357a.getClass();
            return C10076o.m14392v(C13616P.m17261d(mediaEntity));
        } catch (Exception e10) {
            e10.getMessage();
            return new ArrayList();
        }
    }
}
