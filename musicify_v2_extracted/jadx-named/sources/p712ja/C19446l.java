package p712ja;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4313h;
import p355Qj.C4855b0;
import p355Qj.C4859d0;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19446l {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4310e.a<String> f62452a = C4313h.m6545d("key_close_caption_language");

    /* JADX INFO: renamed from: b */
    public static final String f62453b = "disabled";

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<String> f62454c = C4313h.m6545d("key_previous_close_caption_language");

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Integer> f62455d = C4313h.m6543b("key_closed_caption_track_type");

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Integer> f62456e = C4313h.m6543b("key_closed_caption_role_flags");

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<Integer> f62457f = C4313h.m6543b("key_previous_closed_caption_track_type");

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Integer> f62458g = C4313h.m6543b("key_previous_closed_caption_role_flags");

    /* JADX INFO: renamed from: h */
    public static final AtomicReference<a> f62459h = new AtomicReference<>(null);

    /* JADX INFO: renamed from: i */
    public static final AtomicReference<Boolean> f62460i = new AtomicReference<>(null);

    /* JADX INFO: renamed from: j */
    public static final AtomicReference<a> f62461j = new AtomicReference<>(null);

    /* JADX INFO: renamed from: ja.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final MediaPlayerTrackInfo f62462a;

        public a(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
            this.f62462a = mediaPlayerTrackInfo;
        }
    }

    /* JADX INFO: renamed from: ja.l$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$setCcLanguage$1", m24904f = "ClosedCaptionPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62463a;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f62463a = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((b) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4306a c4306a = (C4306a) this.f62463a;
            c4306a.m6537h(C19446l.f62452a, "disabled");
            c4306a.m6537h(C19446l.f62455d, new Integer(-1));
            c4306a.m6537h(C19446l.f62456e, new Integer(0));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: ja.l$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$setCcLanguage$2", m24904f = "ClosedCaptionPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62464a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f62465b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaPlayerTrackInfo f62466c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, MediaPlayerTrackInfo mediaPlayerTrackInfo, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f62465b = str;
            this.f62466c = mediaPlayerTrackInfo;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f62465b, this.f62466c, continuation);
            cVar.f62464a = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((c) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4306a c4306a = (C4306a) this.f62464a;
            String str = this.f62465b;
            if (str != null) {
                c4306a.m6537h(C19446l.f62452a, str);
                c4306a.m6537h(C19446l.f62454c, str);
            } else {
                c4306a.m6536g(C19446l.f62452a);
                c4306a.m6536g(C19446l.f62454c);
            }
            AbstractC4310e.a<Integer> aVar = C19446l.f62455d;
            MediaPlayerTrackInfo mediaPlayerTrackInfo = this.f62466c;
            c4306a.m6537h(aVar, new Integer(mediaPlayerTrackInfo.getType()));
            c4306a.m6537h(C19446l.f62456e, new Integer(mediaPlayerTrackInfo.getRoleFlags()));
            c4306a.m6537h(C19446l.f62457f, new Integer(mediaPlayerTrackInfo.getType()));
            c4306a.m6537h(C19446l.f62458g, new Integer(mediaPlayerTrackInfo.getRoleFlags()));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4855b0 m25804a() {
        return new C4855b0(C12947Q0.m16685o(new C4859d0(new InterfaceC4864g[]{m25805b().m25678c(f62452a, f62453b), m25805b().m25678c(f62455d, 4), m25805b().m25678c(f62456e, 0)}, new C19450n(4, null))), new C19452o(2, null));
    }

    /* JADX INFO: renamed from: b */
    public static C19374E0 m25805b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: c */
    public static final void m25806c(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        String languageTag = mediaPlayerTrackInfo != null ? mediaPlayerTrackInfo.getLanguageTag() : null;
        MediaPlayerTrackInfo mediaPlayerTrackInfo2 = (mediaPlayerTrackInfo == null || languageTag == null) ? null : mediaPlayerTrackInfo;
        f62459h.set(new a(mediaPlayerTrackInfo2));
        f62460i.set(Boolean.valueOf(mediaPlayerTrackInfo == null));
        if (mediaPlayerTrackInfo == null) {
            m25805b().m25677b(new b(2, null));
        } else {
            f62461j.set(new a(mediaPlayerTrackInfo2));
            m25805b().m25677b(new c(languageTag, mediaPlayerTrackInfo, null));
        }
    }
}
