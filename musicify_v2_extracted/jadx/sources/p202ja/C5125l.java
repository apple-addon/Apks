package p202ja;

import O2.e;
import O2.h;
import Qj.C1824b0;
import Qj.C1828d0;
import Qj.InterfaceC1832g;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5125l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e.a<String> f60868a = h.d("key_close_caption_language");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f60869b = "disabled";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<String> f60870c = h.d("key_previous_close_caption_language");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Integer> f60871d = h.b("key_closed_caption_track_type");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Integer> f60872e = h.b("key_closed_caption_role_flags");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<Integer> f60873f = h.b("key_previous_closed_caption_track_type");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<Integer> f60874g = h.b("key_previous_closed_caption_role_flags");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReference<a> f60875h = new AtomicReference<>(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReference<Boolean> f60876i = new AtomicReference<>(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReference<a> f60877j = new AtomicReference<>(null);

    /* JADX INFO: renamed from: ja.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaPlayerTrackInfo f60878a;

        public a(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
            this.f60878a = mediaPlayerTrackInfo;
        }
    }

    /* JADX INFO: renamed from: ja.l$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$setCcLanguage$1", f = "ClosedCaptionPreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60879a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f60879a = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((b) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            O2.a aVar2 = (O2.a) this.f60879a;
            aVar2.h(C5125l.f60868a, "disabled");
            aVar2.h(C5125l.f60871d, new Integer(-1));
            aVar2.h(C5125l.f60872e, new Integer(0));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: ja.l$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$setCcLanguage$2", f = "ClosedCaptionPreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f60881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaPlayerTrackInfo f60882c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, MediaPlayerTrackInfo mediaPlayerTrackInfo, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f60881b = str;
            this.f60882c = mediaPlayerTrackInfo;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f60881b, this.f60882c, continuation);
            cVar.f60880a = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((c) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            O2.a aVar2 = (O2.a) this.f60880a;
            String str = this.f60881b;
            if (str != null) {
                aVar2.h(C5125l.f60868a, str);
                aVar2.h(C5125l.f60870c, str);
            } else {
                aVar2.g(C5125l.f60868a);
                aVar2.g(C5125l.f60870c);
            }
            e.a<Integer> aVar3 = C5125l.f60871d;
            MediaPlayerTrackInfo mediaPlayerTrackInfo = this.f60882c;
            aVar2.h(aVar3, new Integer(mediaPlayerTrackInfo.getType()));
            aVar2.h(C5125l.f60872e, new Integer(mediaPlayerTrackInfo.getRoleFlags()));
            aVar2.h(C5125l.f60873f, new Integer(mediaPlayerTrackInfo.getType()));
            aVar2.h(C5125l.f60874g, new Integer(mediaPlayerTrackInfo.getRoleFlags()));
            return Unit.f62964a;
        }
    }

    public static C1824b0 a() {
        return new C1824b0(Q0.o(new C1828d0(new InterfaceC1832g[]{b().c(f60868a, f60869b), b().c(f60871d, 4), b().c(f60872e, 0)}, new C5129n(4, null))), new C5131o(2, null));
    }

    public static E0 b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static final void c(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        String languageTag = mediaPlayerTrackInfo != null ? mediaPlayerTrackInfo.getLanguageTag() : null;
        MediaPlayerTrackInfo mediaPlayerTrackInfo2 = (mediaPlayerTrackInfo == null || languageTag == null) ? null : mediaPlayerTrackInfo;
        f60875h.set(new a(mediaPlayerTrackInfo2));
        f60876i.set(Boolean.valueOf(mediaPlayerTrackInfo == null));
        if (mediaPlayerTrackInfo == null) {
            b().b(new b(2, null));
        } else {
            f60877j.set(new a(mediaPlayerTrackInfo2));
            b().b(new c(languageTag, mediaPlayerTrackInfo, null));
        }
    }
}
