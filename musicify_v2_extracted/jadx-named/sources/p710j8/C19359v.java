package p710j8;

import ai.C8541r;
import android.content.Context;
import bi.C10075n;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p195J3.C2446B;
import p282N8.C3931c;
import p282N8.InterfaceC3945q;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: j8.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertUtils$fetchAndPlayArtistRadio$1", m24904f = "ConcertUtils.kt", m24905l = {109, 111}, m24906m = "invokeSuspend")
public final class C19359v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61916a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f61917b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f61918c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC3945q f61919d;

    /* JADX INFO: renamed from: j8.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertUtils$fetchAndPlayArtistRadio$1$1", m24904f = "ConcertUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CollectionItemView f61920a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f61921b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3945q f61922c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollectionItemView collectionItemView, Context context, InterfaceC3945q interfaceC3945q, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f61920a = collectionItemView;
            this.f61921b = context;
            this.f61922c = interfaceC3945q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f61920a, this.f61921b, this.f61922c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Context context = this.f61921b;
            CollectionItemView collectionItemView = this.f61920a;
            C13606L0.m17212G(context, collectionItemView, false);
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.PLAY;
            String id2 = collectionItemView != null ? collectionItemView.getId() : null;
            HashMap map = new HashMap();
            C3931c.Companion.getClass();
            map.put("kind", C3931c.c.m6024a(9));
            HashMap map2 = new HashMap();
            map2.put("actionDetails", map);
            C13332c.m16936g(this.f61922c, clickTargetType, clickActionType, id2, null, null, map2, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, C2446B.m3848b(Event.PAGE_DATA_SET_ID, collectionItemView != null ? collectionItemView.getRecommendationId() : null));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19359v(String str, Context context, InterfaceC3945q interfaceC3945q, Continuation<? super C19359v> continuation) {
        super(2, continuation);
        this.f61917b = str;
        this.f61918c = context;
        this.f61919d = interfaceC3945q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19359v(this.f61917b, this.f61918c, this.f61919d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19359v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (p292Nj.C4101g.m6224f(r3, r4, r7) == r0) goto L26;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MediaEntity[] data;
        MediaEntity mediaEntity;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61916a;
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
            InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            String str = this.f61917b;
            this.f61916a = 1;
            obj = mediaApiWithHTTPCache.mo30610g(str, this);
            if (obj == enumC18475a) {
            }
            return enumC18475a;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            CollectionItemView collectionItemView$default = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null) ? null : MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538e = C6890q.f23247a;
            a aVar = new a(collectionItemView$default, this.f61918c, this.f61919d, null);
            this.f61916a = 2;
        } catch (Exception unused) {
            C19360w c19360w = C19360w.f61923a;
        }
    }
}
