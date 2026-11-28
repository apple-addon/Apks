package p792o7;

import ai.C8541r;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Preview;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1358d;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p566b8.C9848c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: o7.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$playPreviewForEntity$1", m24904f = "CollectionAdapterCallbacksImpl.kt", m24905l = {C13449BR.isTitleVisible, C13449BR.lineText}, m24906m = "invokeSuspend")
public final class C21060C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f68559a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f68560b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21059B f68561c;

    /* JADX INFO: renamed from: o7.C$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$playPreviewForEntity$1$1", m24904f = "CollectionAdapterCallbacksImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21059B f68562a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f68563b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C21059B c21059b, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f68562a = c21059b;
            this.f68563b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f68562a, this.f68563b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C9848c c9848c = this.f68562a.f68547e;
            if (c9848c != null) {
                c9848c.m14165a(this.f68563b);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21060C(MediaEntity mediaEntity, C21059B c21059b, Continuation<? super C21060C> continuation) {
        super(2, continuation);
        this.f68560b = mediaEntity;
        this.f68561c = c21059b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21060C(this.f68560b, this.f68561c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21060C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        if (r9 == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cb, code lost:
    
        if (p292Nj.C4101g.m6224f(r1, r3, r8) == r0) goto L49;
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
        int i10 = this.f68559a;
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
        MediaEntity mediaEntity2 = this.f68560b;
        Attributes attributes2 = mediaEntity2.getAttributes();
        String url2 = (attributes2 == null || (previews2 = attributes2.getPreviews()) == null || (preview2 = (Preview) C10083v.m14448d0(previews2)) == null) ? null : preview2.getUrl();
        if (url2 != null && url2.length() != 0) {
            Attributes attributes3 = mediaEntity2.getAttributes();
            if (attributes3 == null || (previews = attributes3.getPreviews()) == null || (preview = (Preview) C10083v.m14448d0(previews)) == null) {
                url = null;
            } else {
                url = preview.getUrl();
            }
            if (url != null) {
                C7858c c7858c = C4087Y.f13770a;
                AbstractC4538e abstractC4538e = C6890q.f23247a;
                a aVar = new a(this.f68561c, url, null);
                this.f68559a = 2;
            }
            return Unit.f64582a;
        }
        mediaEntity2.getId();
        MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
        String type = mediaEntity2.getType();
        C19981l.m26522d(type);
        String id2 = mediaEntity2.getId();
        C19981l.m26522d(id2);
        List<String> listM568l = C0354c.m568l(id2);
        Map<String, String> mapM2285a = C1358d.m2285a("extend[songs]", "preview");
        this.f68559a = 1;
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
            a aVar2 = new a(this.f68561c, url, null);
            this.f68559a = 2;
        }
        return Unit.f64582a;
    }
}
