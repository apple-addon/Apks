package com.apple.android.music.settings2.model;

import Ck.C1031p;
import D1.v;
import F9.j;
import G4.I;
import H.C1151a;
import I.W;
import J3.C1340h;
import J3.C1358q;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import O.z1;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.g0;
import Qj.h0;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Rj.n;
import S.P0;
import Sa.Q;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4153i;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p042bi.x;
import p202ja.E0;
import p202ja.L0;
import p202ja.T0;
import p202ja.U;
import p202ja.a1;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 :2\u00020\u0001:\u0003;<=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010$J9\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00150&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0015H\u0014¢\u0006\u0004\b+\u0010$R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lkotlin/Function0;", "", "", "", "load", "", "LSa/Q;", "ratingOptions", "(Loi/a;)Ljava/util/List;", "options", "rating", "selectedRatingLabel", "(Ljava/util/List;I)Ljava/lang/String;", "", "enabled", "", "onAgeVerificationRequired", "setRestrictionsEnabled", "(ZLoi/a;)V", "isAgeVerificationRequired", "()Z", "allowed", "setExplicitContentAllowed", "(Z)V", "setMusicVideosAllowed", "setMoviesRating", "(I)V", "setShowsRating", "setProfilesAndPostsAllowed", "resetToDefaults", "()V", "updateVideoRestrictionCookie", "Lkotlin/Function1;", "onExplicitSettingUpdated", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/l;)Ljava/util/List;", "onCleared", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Companion", "e", "d", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RestrictionsSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "RestrictionsSettingsViewModel";
    private final j0<e> _state;
    private final E0 settingsManager;
    private final x0<e> state;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1", f = "RestrictionsSettingsViewModel.kt", l = {91}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49821a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1$1", f = "RestrictionsSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C0594a extends p150gi.i implements q<Boolean, Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f49823a;

            @Override // p308oi.q
            public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
                boolean zBooleanValue = bool.booleanValue();
                bool2.booleanValue();
                C0594a c0594a = new C0594a(3, continuation);
                c0594a.f49823a = zBooleanValue;
                return c0594a.invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                return Boolean.valueOf(this.f49823a);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ RestrictionsSettingsViewModel f49824a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1$2", f = "RestrictionsSettingsViewModel.kt", l = {93}, m = "emit")
            public static final class C0595a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public b f49825a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public boolean f49826b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public /* synthetic */ Object f49827c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ b<T> f49828d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public int f49829e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0595a(b<? super T> bVar, Continuation<? super C0595a> continuation) {
                    super(continuation);
                    this.f49828d = bVar;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f49827c = obj;
                    this.f49829e |= Integer.MIN_VALUE;
                    return this.f49828d.c(false, this);
                }
            }

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1$2$isExplicitAllowed$1", f = "RestrictionsSettingsViewModel.kt", l = {}, m = "invokeSuspend")
            public static final class C0596b extends p150gi.i implements p<G, Continuation<? super Boolean>, Object> {
                public C0596b() {
                    throw null;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0596b(2, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
                    return ((C0596b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    r.b(obj);
                    return Boolean.valueOf(U.c());
                }
            }

            public b(RestrictionsSettingsViewModel restrictionsSettingsViewModel) {
                this.f49824a = restrictionsSettingsViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            public final Object c(boolean z10, Continuation<? super Unit> continuation) throws Throwable {
                C0595a c0595a;
                Object value;
                if (continuation instanceof C0595a) {
                    c0595a = (C0595a) continuation;
                    int i10 = c0595a.f49829e;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0595a.f49829e = i10 - Integer.MIN_VALUE;
                    } else {
                        c0595a = new C0595a(this, continuation);
                    }
                } else {
                    c0595a = new C0595a(this, continuation);
                }
                Object objF = c0595a.f49827c;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0595a.f49829e;
                if (i11 == 0) {
                    r.b(objF);
                    Xj.c cVar = Y.f13596a;
                    Xj.b bVar = Xj.b.f26480b;
                    C0596b c0596b = new C0596b(2, null);
                    c0595a.f49825a = this;
                    c0595a.f49826b = z10;
                    c0595a.f49829e = 1;
                    objF = C1699g.f(bVar, c0596b, c0595a);
                    if (objF == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = c0595a.f49826b;
                    this = c0595a.f49825a;
                    r.b(objF);
                }
                boolean z11 = z10;
                boolean zBooleanValue = ((Boolean) objF).booleanValue();
                j0 j0Var = this.f49824a._state;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, e.a((e) value, z11, zBooleanValue, false, false, false, 0, 0, null, null, 508)));
                return Unit.f62964a;
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Boolean) obj).booleanValue(), continuation);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RestrictionsSettingsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49821a;
            if (i10 == 0) {
                r.b(obj);
                x0 x0Var = (x0) L0.f60523r.getValue();
                x0 x0Var2 = (x0) L0.f60520o.getValue();
                C0594a c0594a = new C0594a(3, null);
                b bVar = new b(RestrictionsSettingsViewModel.this);
                this.f49821a = 1;
                Object objA = n.a(bVar, this, h0.f16116a, new g0(c0594a, null), new InterfaceC1832g[]{x0Var, x0Var2});
                if (objA != p129fi.a.COROUTINE_SUSPENDED) {
                    objA = Unit.f62964a;
                }
                if (objA == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$2", f = "RestrictionsSettingsViewModel.kt", l = {109}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49830a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Application f49832c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$2$loaded$1", f = "RestrictionsSettingsViewModel.kt", l = {113, 114}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super d>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public List f49833a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public List f49834b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f49835c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f49836d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ RestrictionsSettingsViewModel f49837e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ Application f49838f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RestrictionsSettingsViewModel restrictionsSettingsViewModel, Application application, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f49837e = restrictionsSettingsViewModel;
                this.f49838f = application;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49837e, this.f49838f, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super d> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                List listRatingOptions;
                List listRatingOptions2;
                Object objB;
                List list;
                int i10;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = this.f49836d;
                if (i11 == 0) {
                    r.b(obj);
                    Application application = this.f49838f;
                    G5.e eVar = new G5.e(application, 2);
                    RestrictionsSettingsViewModel restrictionsSettingsViewModel = this.f49837e;
                    listRatingOptions = restrictionsSettingsViewModel.ratingOptions(eVar);
                    listRatingOptions2 = restrictionsSettingsViewModel.ratingOptions(new G5.f(application, 2));
                    L0 l10 = L0.f60507a;
                    this.f49833a = listRatingOptions;
                    this.f49834b = listRatingOptions2;
                    this.f49836d = 1;
                    objB = l10.b(this);
                    if (objB != aVar) {
                    }
                    return aVar;
                }
                if (i11 == 1) {
                    listRatingOptions2 = this.f49834b;
                    List list2 = this.f49833a;
                    r.b(obj);
                    objB = obj;
                    listRatingOptions = list2;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i12 = this.f49835c;
                    listRatingOptions2 = this.f49834b;
                    List list3 = this.f49833a;
                    r.b(obj);
                    list = list3;
                    i10 = i12;
                }
                return new d(list, listRatingOptions2, i10, ((Number) obj).intValue(), a1.k());
                int iIntValue = ((Number) objB).intValue();
                L0 l11 = L0.f60507a;
                this.f49833a = listRatingOptions;
                this.f49834b = listRatingOptions2;
                this.f49835c = iIntValue;
                this.f49836d = 2;
                Object objC = l11.c(this);
                if (objC != aVar) {
                    list = listRatingOptions;
                    i10 = iIntValue;
                    obj = objC;
                    return new d(list, listRatingOptions2, i10, ((Number) obj).intValue(), a1.k());
                }
                return aVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Application application, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f49832c = application;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RestrictionsSettingsViewModel.this.new b(this.f49832c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49830a;
            RestrictionsSettingsViewModel restrictionsSettingsViewModel = RestrictionsSettingsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                Xj.c cVar = Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                a aVar2 = new a(restrictionsSettingsViewModel, this.f49832c, null);
                this.f49830a = 1;
                obj = C1699g.f(bVar, aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            d dVar = (d) obj;
            j0 j0Var = restrictionsSettingsViewModel._state;
            do {
                value = j0Var.getValue();
            } while (!j0Var.compareAndSet(value, e.a((e) value, false, false, false, false, dVar.f49843e, dVar.f49841c, dVar.f49842d, dVar.f49839a, dVar.f49840b, 15)));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Q> f49839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<Q> f49840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49843e;

        public d(List<Q> movieOptions, List<Q> showOptions, int i10, int i11, boolean z10) {
            l.g(movieOptions, "movieOptions");
            l.g(showOptions, "showOptions");
            this.f49839a = movieOptions;
            this.f49840b = showOptions;
            this.f49841c = i10;
            this.f49842d = i11;
            this.f49843e = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return l.c(this.f49839a, dVar.f49839a) && l.c(this.f49840b, dVar.f49840b) && this.f49841c == dVar.f49841c && this.f49842d == dVar.f49842d && this.f49843e == dVar.f49843e;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f49843e) + W.a(this.f49842d, W.a(this.f49841c, F9.i.d(this.f49839a.hashCode() * 31, 31, this.f49840b), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("InitialLoad(movieOptions=");
            sb2.append(this.f49839a);
            sb2.append(", showOptions=");
            sb2.append(this.f49840b);
            sb2.append(", moviesRating=");
            sb2.append(this.f49841c);
            sb2.append(", showsRating=");
            sb2.append(this.f49842d);
            sb2.append(", isMinor=");
            return C1340h.b(sb2, this.f49843e, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f49849f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f49850g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List<Q> f49851h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final List<Q> f49852i;

        public e(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, int i11, List<Q> movieRatingOptions, List<Q> showRatingOptions) {
            l.g(movieRatingOptions, "movieRatingOptions");
            l.g(showRatingOptions, "showRatingOptions");
            this.f49844a = z10;
            this.f49845b = z11;
            this.f49846c = z12;
            this.f49847d = z13;
            this.f49848e = z14;
            this.f49849f = i10;
            this.f49850g = i11;
            this.f49851h = movieRatingOptions;
            this.f49852i = showRatingOptions;
        }

        public static e a(e eVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, int i11, List list, List list2, int i12) {
            if ((i12 & 1) != 0) {
                z10 = eVar.f49844a;
            }
            boolean z15 = z10;
            if ((i12 & 2) != 0) {
                z11 = eVar.f49845b;
            }
            boolean z16 = z11;
            if ((i12 & 4) != 0) {
                z12 = eVar.f49846c;
            }
            boolean z17 = z12;
            if ((i12 & 8) != 0) {
                z13 = eVar.f49847d;
            }
            boolean z18 = z13;
            if ((i12 & 16) != 0) {
                z14 = eVar.f49848e;
            }
            boolean z19 = z14;
            int i13 = (i12 & 32) != 0 ? eVar.f49849f : i10;
            int i14 = (i12 & 64) != 0 ? eVar.f49850g : i11;
            List movieRatingOptions = (i12 & 128) != 0 ? eVar.f49851h : list;
            List showRatingOptions = (i12 & 256) != 0 ? eVar.f49852i : list2;
            eVar.getClass();
            l.g(movieRatingOptions, "movieRatingOptions");
            l.g(showRatingOptions, "showRatingOptions");
            return new e(z15, z16, z17, z18, z19, i13, i14, movieRatingOptions, showRatingOptions);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f49844a == eVar.f49844a && this.f49845b == eVar.f49845b && this.f49846c == eVar.f49846c && this.f49847d == eVar.f49847d && this.f49848e == eVar.f49848e && this.f49849f == eVar.f49849f && this.f49850g == eVar.f49850g && l.c(this.f49851h, eVar.f49851h) && l.c(this.f49852i, eVar.f49852i);
        }

        public final int hashCode() {
            return this.f49852i.hashCode() + F9.i.d(W.a(this.f49850g, W.a(this.f49849f, j.b(j.b(j.b(j.b(Boolean.hashCode(this.f49844a) * 31, 31, this.f49845b), 31, this.f49846c), 31, this.f49847d), 31, this.f49848e), 31), 31), 31, this.f49851h);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RestrictionsState(isRestrictionsEnabled=");
            sb2.append(this.f49844a);
            sb2.append(", isExplicitContentAllowed=");
            sb2.append(this.f49845b);
            sb2.append(", areMusicVideosAllowed=");
            sb2.append(this.f49846c);
            sb2.append(", isProfilesAndPostsAllowed=");
            sb2.append(this.f49847d);
            sb2.append(", isMinor=");
            sb2.append(this.f49848e);
            sb2.append(", moviesRating=");
            sb2.append(this.f49849f);
            sb2.append(", showsRating=");
            sb2.append(this.f49850g);
            sb2.append(", movieRatingOptions=");
            sb2.append(this.f49851h);
            sb2.append(", showRatingOptions=");
            return I.b(sb2, this.f49852i, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f extends C5267k implements p308oi.l<Integer, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Integer num) {
            ((RestrictionsSettingsViewModel) this.receiver).setMoviesRating(num.intValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g extends C5267k implements p308oi.l<Integer, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Integer num) {
            ((RestrictionsSettingsViewModel) this.receiver).setShowsRating(num.intValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class h extends C5267k implements p308oi.l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((RestrictionsSettingsViewModel) this.receiver).setProfilesAndPostsAllowed(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class i extends C5267k implements p308oi.l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((RestrictionsSettingsViewModel) this.receiver).setMusicVideosAllowed(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestrictionsSettingsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        boolean zBooleanValue = ((Boolean) ((x0) L0.f60523r.getValue()).getValue()).booleanValue();
        boolean zA = U.a();
        boolean zAreMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
        boolean zA2 = T0.a();
        boolean zF = a1.f();
        x xVar = x.f36258a;
        y0 y0VarA = z0.a(new e(zBooleanValue, zA, zAreMusicVideosAllowed, zA2, zF, 900, 900, xVar, xVar));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        C1699g.c(c0.a(this), null, null, new a(null), 3);
        C1699g.c(c0.a(this), null, null, new b(application, null), 3);
        updateVideoRestrictionCookie();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getPreferenceItems$default(RestrictionsSettingsViewModel restrictionsSettingsViewModel, p308oi.a aVar, p308oi.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = new C1031p(2);
        }
        if ((i10 & 2) != 0) {
            lVar = new I.a1(3);
        }
        return restrictionsSettingsViewModel.getPreferenceItems(aVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$2(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$3(RestrictionsSettingsViewModel restrictionsSettingsViewModel, p308oi.a aVar, boolean z10) {
        restrictionsSettingsViewModel.setRestrictionsEnabled(z10, aVar);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$4(p308oi.l lVar, RestrictionsSettingsViewModel restrictionsSettingsViewModel, boolean z10) {
        lVar.invoke(Boolean.valueOf(z10));
        restrictionsSettingsViewModel.setExplicitContentAllowed(z10);
        return Unit.f62964a;
    }

    private final boolean isAgeVerificationRequired() {
        if (C4153i.i() != 2) {
            return false;
        }
        getApplication().getApplicationContext();
        return !C4153i.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Q> ratingOptions(p308oi.a<? extends Map<Integer, String>> load) {
        try {
            Map<Integer, String> mapInvoke = load.invoke();
            ArrayList arrayList = new ArrayList(mapInvoke.size());
            for (Map.Entry<Integer, String> entry : mapInvoke.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                arrayList.add(new Q(Integer.valueOf(iIntValue), entry.getValue(), null));
            }
            return arrayList;
        } catch (Exception unused) {
            return x.f36258a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    private final void resetToDefaults() {
        boolean z10;
        e value;
        if (U.a()) {
            z10 = true;
        } else {
            if (C4153i.i() == 2) {
                getApplication().getApplicationContext();
                if (C4153i.z()) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        E0 e0A = L0.a();
        Boolean bool = Boolean.TRUE;
        e0A.h(L0.f60510d, bool);
        C4153i.A(getApplication().getApplicationContext(), z10);
        MediaPlaybackPreferences.getInstance().setMovieMaxRatingAllowed(900);
        MediaPlaybackPreferences.getInstance().setTvShowMaxRatingAllowed(900);
        MediaPlaybackPreferences.getInstance().setMusicVideosAllowed(true);
        L0.a().h(L0.f60512f, String.valueOf(900));
        L0.a().h(L0.f60513g, String.valueOf(900));
        L0.a().h(L0.f60517k, bool);
        T0.j(true);
        updateVideoRestrictionCookie();
        j0<e> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, e.a(value, false, z10, true, true, false, 900, 900, null, null, 401)));
    }

    private final String selectedRatingLabel(List<Q> options, int rating) {
        Object next;
        Iterator<T> it = options.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!l.c(((Q) next).f19232a, Integer.valueOf(rating)));
        Q q2 = (Q) next;
        if (q2 != null) {
            return q2.f19233b;
        }
        return null;
    }

    private final void setExplicitContentAllowed(boolean allowed) {
        L0.a().h(L0.f60510d, Boolean.TRUE);
        C4153i.A(getApplication().getApplicationContext(), allowed);
        if (C4153i.i() == 1) {
            U.d(allowed);
        }
        j0<e> j0Var = this._state;
        while (true) {
            e value = j0Var.getValue();
            boolean z10 = allowed;
            if (j0Var.compareAndSet(value, e.a(value, false, z10, false, false, false, 0, 0, null, null, 509))) {
                return;
            } else {
                allowed = z10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMoviesRating(int rating) {
        MediaPlaybackPreferences.getInstance().setMovieMaxRatingAllowed(rating);
        L0.a().h(L0.f60512f, String.valueOf(rating));
        j0<e> j0Var = this._state;
        while (true) {
            e value = j0Var.getValue();
            int i10 = rating;
            if (j0Var.compareAndSet(value, e.a(value, false, false, false, false, false, i10, 0, null, null, 479))) {
                return;
            } else {
                rating = i10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMusicVideosAllowed(boolean allowed) {
        MediaPlaybackPreferences.getInstance().setMusicVideosAllowed(allowed);
        L0.a().h(L0.f60517k, Boolean.valueOf(allowed));
        updateVideoRestrictionCookie();
        j0<e> j0Var = this._state;
        while (true) {
            e value = j0Var.getValue();
            boolean z10 = allowed;
            if (j0Var.compareAndSet(value, e.a(value, false, false, z10, false, false, 0, 0, null, null, 507))) {
                return;
            } else {
                allowed = z10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProfilesAndPostsAllowed(boolean allowed) {
        T0.j(allowed);
        j0<e> j0Var = this._state;
        while (true) {
            e value = j0Var.getValue();
            boolean z10 = allowed;
            if (j0Var.compareAndSet(value, e.a(value, false, false, false, z10, false, 0, 0, null, null, 503))) {
                return;
            } else {
                allowed = z10;
            }
        }
    }

    private final void setRestrictionsEnabled(boolean enabled, p308oi.a<Unit> onAgeVerificationRequired) {
        boolean z10;
        if (enabled && isAgeVerificationRequired()) {
            onAgeVerificationRequired.invoke();
            return;
        }
        L0 l10 = L0.f60507a;
        L0.a().h(L0.f60515i, Boolean.valueOf(enabled));
        j0<e> j0Var = this._state;
        while (true) {
            e value = j0Var.getValue();
            z10 = enabled;
            if (j0Var.compareAndSet(value, e.a(value, z10, false, false, false, false, 0, 0, null, null, 510))) {
                break;
            } else {
                enabled = z10;
            }
        }
        if (z10) {
            return;
        }
        resetToDefaults();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowsRating(int rating) {
        MediaPlaybackPreferences.getInstance().setTvShowMaxRatingAllowed(rating);
        L0.a().h(L0.f60513g, String.valueOf(rating));
        j0<e> j0Var = this._state;
        while (true) {
            e value = j0Var.getValue();
            int i10 = rating;
            if (j0Var.compareAndSet(value, e.a(value, false, false, false, false, false, 0, i10, null, null, BR.topTitle))) {
                return;
            } else {
                rating = i10;
            }
        }
    }

    private final void updateVideoRestrictionCookie() {
        v.e().e().setCookieFromHeaderValue(C1358q.d(!MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() ? 1 : 0, "itrv=", ";path=/;domain=.apple.com"), v.e().a().dsid());
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(p308oi.a<Unit> onAgeVerificationRequired, p308oi.l<? super Boolean, Unit> onExplicitSettingUpdated) {
        RestrictionsSettingsViewModel restrictionsSettingsViewModel;
        int i10 = 1;
        l.g(onAgeVerificationRequired, "onAgeVerificationRequired");
        l.g(onExplicitSettingUpdated, "onExplicitSettingUpdated");
        e value = this._state.getValue();
        BagConfig bagConfigB = C1151a.b();
        boolean z10 = value.f49844a;
        String string = getApplication().getApplicationContext().getString(R.string.settings_content_restrictions_general_switch);
        l.f(string, "getString(...)");
        com.apple.android.music.settings2.model.b.AbstractC0601b.e eVar = new com.apple.android.music.settings2.model.b.AbstractC0601b.e(z10, string, null, false, new z1(this, i10, onAgeVerificationRequired), 12);
        String string2 = getApplication().getApplicationContext().getString(R.string.content_restriction_music_title);
        l.f(string2, "getString(...)");
        com.apple.android.music.settings2.model.b.AbstractC0601b.e eVar2 = new com.apple.android.music.settings2.model.b.AbstractC0601b.e(value.f49845b, string2, getApplication().getApplicationContext().getString(R.string.allow_explicit_content), z10, new P0(onExplicitSettingUpdated, i10, this));
        String string3 = getApplication().getApplicationContext().getString(R.string.content_restriction_music_videos_title);
        l.f(string3, "getString(...)");
        ArrayList arrayListV = o.v(eVar, eVar2, new com.apple.android.music.settings2.model.b.AbstractC0601b.e(value.f49846c, string3, getApplication().getApplicationContext().getString(value.f49846c ? R.string.content_restrictions_allow_music_videos : R.string.content_restrictions_block_music_videos), z10, new i(1, this, RestrictionsSettingsViewModel.class, "setMusicVideosAllowed", "setMusicVideosAllowed(Z)V", 0)));
        if (bagConfigB != null && bagConfigB.getIsVideoSupported()) {
            List<Q> list = value.f49851h;
            if (list.isEmpty()) {
                restrictionsSettingsViewModel = this;
            } else {
                String string4 = getApplication().getApplicationContext().getString(R.string.show_settings_movies_title);
                l.f(string4, "getString(...)");
                restrictionsSettingsViewModel = this;
                arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.d(value.f49849f, string4, selectedRatingLabel(list, value.f49849f), z10, value.f49851h, new f(1, this, RestrictionsSettingsViewModel.class, "setMoviesRating", "setMoviesRating(I)V", 0)));
            }
            List<Q> list2 = value.f49852i;
            if (!list2.isEmpty()) {
                String string5 = restrictionsSettingsViewModel.getApplication().getApplicationContext().getString(R.string.show_tv_shows_title_long);
                l.f(string5, "getString(...)");
                arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.d(value.f49850g, string5, restrictionsSettingsViewModel.selectedRatingLabel(list2, value.f49850g), z10, value.f49852i, new g(1, restrictionsSettingsViewModel, RestrictionsSettingsViewModel.class, "setShowsRating", "setShowsRating(I)V", 0)));
            }
        }
        if ((bagConfigB == null || bagConfigB.getIsConnectEnabled() || bagConfigB.getIsAMFEnabled()) && !value.f49848e) {
            String string6 = getApplication().getApplicationContext().getString(R.string.settings_profiles);
            l.f(string6, "getString(...)");
            arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(value.f49847d, string6, null, z10, new h(1, this, RestrictionsSettingsViewModel.class, "setProfilesAndPostsAllowed", "setProfilesAndPostsAllowed(Z)V", 0), 4));
        }
        return Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, arrayListV, null, 59));
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<e> getState() {
        return this.state;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        if (this._state.getValue().f49844a) {
            return;
        }
        L0.a().h(L0.f60511e, "-1");
    }
}
