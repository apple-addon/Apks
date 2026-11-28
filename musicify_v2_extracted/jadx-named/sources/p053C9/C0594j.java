package p053C9;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25927m;
import p129G.C1477b;
import p280N6.C3921i;
import p280N6.InterfaceC3919g;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p993z9.C25772j;
import p993z9.EnumC25767e;

/* JADX INFO: renamed from: C9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2", m24904f = "MediaLibraryUtils.kt", m24905l = {C13449BR.isTableTopPosture}, m24906m = "invokeSuspend")
public final class C0594j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public int f2002a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f2003b;

    /* JADX INFO: renamed from: C9.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$1", m24904f = "MediaLibraryUtils.kt", m24905l = {C13449BR.isSelected}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2004a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC25927m<AbstractC10525l> f2005b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC25927m<AbstractC10525l> abstractC25927m, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f2005b = abstractC25927m;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f2005b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Recommendation> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2004a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f2004a = 1;
                obj = C25772j.m32194b(this.f2005b, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            return C0589e.m1165a((AbstractC10525l) obj, EnumC25767e.ALBUMS);
        }
    }

    /* JADX INFO: renamed from: C9.j$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$2", m24904f = "MediaLibraryUtils.kt", m24905l = {C13449BR.isShowOffYourPlaylistMode}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2006a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC25927m<AbstractC10525l> f2007b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC25927m<AbstractC10525l> abstractC25927m, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f2007b = abstractC25927m;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f2007b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Recommendation> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2006a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f2006a = 1;
                obj = C25772j.m32194b(this.f2007b, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            return C0589e.m1165a((AbstractC10525l) obj, EnumC25767e.PLAYLISTS);
        }
    }

    /* JADX INFO: renamed from: C9.j$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$3", m24904f = "MediaLibraryUtils.kt", m24905l = {255}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2008a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC25927m<AbstractC10525l> f2009b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC25927m<AbstractC10525l> abstractC25927m, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f2009b = abstractC25927m;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f2009b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Recommendation> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2008a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f2008a = 1;
                obj = C25772j.m32194b(this.f2009b, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            return C0589e.m1165a((AbstractC10525l) obj, EnumC25767e.HIGH_QUALITY_ALBUMS);
        }
    }

    /* JADX INFO: renamed from: C9.j$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$4", m24904f = "MediaLibraryUtils.kt", m24905l = {256}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2010a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC25927m<AbstractC10525l> f2011b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC25927m<AbstractC10525l> abstractC25927m, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f2011b = abstractC25927m;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f2011b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Recommendation> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2010a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f2010a = 1;
                obj = C25772j.m32194b(this.f2011b, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            return C0589e.m1165a((AbstractC10525l) obj, EnumC25767e.DOLBY_ATMOS_ALBUMS);
        }
    }

    /* JADX INFO: renamed from: C9.j$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$5", m24904f = "MediaLibraryUtils.kt", m24905l = {C13449BR.isSwipingActionSupported}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a */
        public int f2012a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC25927m<AbstractC10525l> f2013b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC25927m<AbstractC10525l> abstractC25927m, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f2013b = abstractC25927m;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f2013b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Recommendation> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f2012a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f2012a = 1;
                obj = C25772j.m32194b(this.f2013b, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            return C0589e.m1165a((AbstractC10525l) obj, EnumC25767e.SONGS);
        }
    }

    public C0594j() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C0594j c0594j = new C0594j(2, continuation);
        c0594j.f2003b = obj;
        return c0594j;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((C0594j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        Object th2;
        InterfaceC4052G interfaceC4052G2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f2002a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            interfaceC4052G = (InterfaceC4052G) this.f2003b;
            try {
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.mo15094r()) {
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g = c10503a.mo15084g(C0589e.m1166b());
                        c10503a.mo15084g(C0589e.m1167c());
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15098v = c10503a.mo15098v(C0589e.m1169e(AudioCapability.Undefined.getValue()));
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15098v2 = c10503a.mo15098v(C0589e.m1169e(AudioCapability.Lossless.getValue() | AudioCapability.HiResLossless.getValue()));
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15098v3 = c10503a.mo15098v(C0589e.m1169e(AudioCapability.DolbyAtmos.getValue()));
                        C3921i.a aVar = new C3921i.a();
                        aVar.f13344c = InterfaceC3919g.a.Downloaded;
                        aVar.f13347f = true;
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R = c10503a.mo15076R(aVar.mo5990a());
                        C3921i.a aVar2 = new C3921i.a();
                        aVar2.m6013b(C3921i.b.PERSONALIZED_PLAYLISTS);
                        aVar2.f13344c = InterfaceC3919g.a.None;
                        aVar2.f13347f = true;
                        c10503a.mo15076R(aVar2.mo5990a());
                        try {
                            List listM14390t = C10076o.m14390t(C4101g.m6219a(interfaceC4052G, null, null, new a(abstractC25927mMo15098v, null), 3), C4101g.m6219a(interfaceC4052G, null, null, new b(abstractC25927mMo15076R, null), 3), C4101g.m6219a(interfaceC4052G, null, null, new c(abstractC25927mMo15098v2, null), 3), C4101g.m6219a(interfaceC4052G, null, null, new d(abstractC25927mMo15098v3, null), 3), C4101g.m6219a(interfaceC4052G, null, null, new e(abstractC25927mMo15084g, null), 3));
                            this.f2003b = interfaceC4052G;
                            this.f2002a = 1;
                            Object objM2530d = C1477b.m2530d(listM14390t, this);
                            if (objM2530d == enumC18475a) {
                                return enumC18475a;
                            }
                            obj = objM2530d;
                            interfaceC4052G2 = interfaceC4052G;
                        } catch (Throwable th3) {
                            th2 = th3;
                            interfaceC4052G2 = interfaceC4052G;
                            C4130u0.m6265i(interfaceC4052G2.getCoroutineContext());
                            th2.toString();
                            return null;
                        }
                    }
                }
            } catch (Exception unused) {
                C4130u0.m6265i(interfaceC4052G.getCoroutineContext());
            }
            return null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC4052G2 = (InterfaceC4052G) this.f2003b;
        try {
            C8541r.m11034b(obj);
        } catch (Throwable th4) {
            th2 = th4;
            try {
                C4130u0.m6265i(interfaceC4052G2.getCoroutineContext());
                th2.toString();
            } catch (Exception unused2) {
                interfaceC4052G = interfaceC4052G2;
                C4130u0.m6265i(interfaceC4052G.getCoroutineContext());
            }
            return null;
        }
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        mediaApiResponse.setData((MediaEntity[]) ((List) obj).toArray(new MediaEntity[0]));
        return mediaApiResponse;
    }
}
