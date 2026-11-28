package C9;

import Nj.C1699g;
import Nj.C1727u0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2", f = "MediaLibraryUtils.kt", l = {BR.isTableTopPosture}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2006b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$1", f = "MediaLibraryUtils.kt", l = {BR.isSelected}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2008b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p522zh.m<com.apple.android.medialibrary.results.l> mVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f2008b = mVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f2008b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Recommendation> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2007a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f2007a = 1;
                obj = p515z9.j.b(this.f2008b, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            return C1012e.a((com.apple.android.medialibrary.results.l) obj, p515z9.e.ALBUMS);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$2", f = "MediaLibraryUtils.kt", l = {BR.isShowOffYourPlaylistMode}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2010b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p522zh.m<com.apple.android.medialibrary.results.l> mVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f2010b = mVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f2010b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Recommendation> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2009a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f2009a = 1;
                obj = p515z9.j.b(this.f2010b, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            return C1012e.a((com.apple.android.medialibrary.results.l) obj, p515z9.e.PLAYLISTS);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$3", f = "MediaLibraryUtils.kt", l = {255}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2012b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p522zh.m<com.apple.android.medialibrary.results.l> mVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f2012b = mVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f2012b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Recommendation> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2011a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f2011a = 1;
                obj = p515z9.j.b(this.f2012b, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            return C1012e.a((com.apple.android.medialibrary.results.l) obj, p515z9.e.HIGH_QUALITY_ALBUMS);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$4", f = "MediaLibraryUtils.kt", l = {256}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2014b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p522zh.m<com.apple.android.medialibrary.results.l> mVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f2014b = mVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f2014b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Recommendation> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2013a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f2013a = 1;
                obj = p515z9.j.b(this.f2014b, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            return C1012e.a((com.apple.android.medialibrary.results.l) obj, p515z9.e.DOLBY_ATMOS_ALBUMS);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2$mediaApiResponse$result$5", f = "MediaLibraryUtils.kt", l = {BR.isSwipingActionSupported}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Recommendation>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f2016b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p522zh.m<com.apple.android.medialibrary.results.l> mVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f2016b = mVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f2016b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Recommendation> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f2015a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f2015a = 1;
                obj = p515z9.j.b(this.f2016b, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            return C1012e.a((com.apple.android.medialibrary.results.l) obj, p515z9.e.SONGS);
        }
    }

    public j() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        j jVar = new j(2, continuation);
        jVar.f2006b = obj;
        return jVar;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.G g10;
        Object th2;
        Nj.G g11;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f2005a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            g10 = (Nj.G) this.f2006b;
            try {
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (aVar2.r()) {
                        p522zh.m<com.apple.android.medialibrary.results.l> mVarG = aVar2.g(C1012e.b());
                        aVar2.g(C1012e.c());
                        p522zh.m<com.apple.android.medialibrary.results.l> mVarV = aVar2.v(C1012e.e(AudioCapability.Undefined.getValue()));
                        p522zh.m<com.apple.android.medialibrary.results.l> mVarV2 = aVar2.v(C1012e.e(AudioCapability.Lossless.getValue() | AudioCapability.HiResLossless.getValue()));
                        p522zh.m<com.apple.android.medialibrary.results.l> mVarV3 = aVar2.v(C1012e.e(AudioCapability.DolbyAtmos.getValue()));
                        N6.i.a aVar3 = new N6.i.a();
                        aVar3.f13178c = N6.g.a.Downloaded;
                        aVar3.f13181f = true;
                        p522zh.m<com.apple.android.medialibrary.results.l> mVarR = aVar2.R(aVar3.a());
                        N6.i.a aVar4 = new N6.i.a();
                        aVar4.b(N6.i.b.PERSONALIZED_PLAYLISTS);
                        aVar4.f13178c = N6.g.a.None;
                        aVar4.f13181f = true;
                        aVar2.R(aVar4.a());
                        try {
                            List listT = p042bi.o.t(C1699g.a(g10, null, null, new a(mVarV, null), 3), C1699g.a(g10, null, null, new b(mVarR, null), 3), C1699g.a(g10, null, null, new c(mVarV2, null), 3), C1699g.a(g10, null, null, new d(mVarV3, null), 3), C1699g.a(g10, null, null, new e(mVarG, null), 3));
                            this.f2006b = g10;
                            this.f2005a = 1;
                            Object objD = G.b.d(listT, this);
                            if (objD == aVar) {
                                return aVar;
                            }
                            obj = objD;
                            g11 = g10;
                        } catch (Throwable th3) {
                            th2 = th3;
                            g11 = g10;
                            C1727u0.i(g11.getCoroutineContext());
                            th2.toString();
                            return null;
                        }
                    }
                }
            } catch (Exception unused) {
                C1727u0.i(g10.getCoroutineContext());
            }
            return null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g11 = (Nj.G) this.f2006b;
        try {
            p020ai.r.b(obj);
        } catch (Throwable th4) {
            th2 = th4;
            try {
                C1727u0.i(g11.getCoroutineContext());
                th2.toString();
            } catch (Exception unused2) {
                g10 = g11;
                C1727u0.i(g10.getCoroutineContext());
            }
            return null;
        }
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        mediaApiResponse.setData((MediaEntity[]) ((List) obj).toArray(new MediaEntity[0]));
        return mediaApiResponse;
    }
}
