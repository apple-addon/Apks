package com.apple.android.music.library2;

import Ck.C1036v;
import J3.C1334e;
import J4.C1431m1;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.Y;
import Qj.C1824b0;
import Qj.C1846v;
import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C2925x;
import androidx.lifecycle.C2926y;
import androidx.lifecycle.k0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3318s0;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library3.Q0;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface J {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f44065t = a.f44066a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f44066a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f44067b = J.class.getName().concat(".BUNDLE_IS_FOLD_CHANGE");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f44068c = J.class.getName().concat(".BUNDLE_IS_DOWNLOADED_MODE_ON_FOLD_CHANGE");
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f44071c;

        static {
            int[] iArr = new int[MediaLibrary.MediaLibraryState.values().length];
            try {
                iArr[MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.TASTES_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.VALIDATING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MediaLibrary.MediaLibraryState.ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f44069a = iArr;
            int[] iArr2 = new int[com.apple.android.medialibrary.results.h.a.values().length];
            try {
                iArr2[com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[com.apple.android.medialibrary.results.h.a.ValidationFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            f44070b = iArr2;
            int[] iArr3 = new int[SVMediaError.a.values().length];
            try {
                iArr3[SVMediaError.a.CloudServiceServerError.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            f44071c = iArr3;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1", f = "LibraryTopNavigationFragment.kt", l = {737, 756, 756, 756}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f44072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f44073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f44075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ BaseActivityFragment f44076e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f44077f;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$librarySections$1", f = "LibraryTopNavigationFragment.kt", l = {752}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super List<? extends LibrarySections>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f44078a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BaseActivityFragment f44079b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ List<LibrarySections> f44080c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f44081d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(J j10, List<? extends LibrarySections> list, boolean z10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44079b = (BaseActivityFragment) j10;
                this.f44080c = list;
                this.f44081d = z10;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f44079b, this.f44080c, this.f44081d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super List<? extends LibrarySections>> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Exception {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f44078a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                LibraryViewModel libraryViewModel = this.f44079b.getLibraryViewModel();
                this.f44078a = 1;
                Object sectionHeaderList$app_fuseRelease = libraryViewModel.getSectionHeaderList$app_fuseRelease(this.f44080c, this.f44081d, this);
                return sectionHeaderList$app_fuseRelease == aVar ? aVar : sectionHeaderList$app_fuseRelease;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$pinsQueryResults$1", f = "LibraryTopNavigationFragment.kt", l = {755}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super com.apple.android.medialibrary.results.l>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f44082a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BaseActivityFragment f44083b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(J j10, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f44083b = (BaseActivityFragment) j10;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f44083b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super com.apple.android.medialibrary.results.l> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Exception {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f44082a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                LibraryViewModel libraryViewModel = this.f44083b.getLibraryViewModel();
                this.f44082a = 1;
                Object libraryPins$app_fuseRelease = libraryViewModel.getLibraryPins$app_fuseRelease(this);
                return libraryPins$app_fuseRelease == aVar ? aVar : libraryPins$app_fuseRelease;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.library2.J$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$recentsQueryResults$1", f = "LibraryTopNavigationFragment.kt", l = {753}, m = "invokeSuspend")
        public static final class C0530c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super com.apple.android.medialibrary.results.l>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f44084a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BaseActivityFragment f44085b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0530c(J j10, Continuation<? super C0530c> continuation) {
                super(2, continuation);
                this.f44085b = (BaseActivityFragment) j10;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0530c(this.f44085b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super com.apple.android.medialibrary.results.l> continuation) {
                return ((C0530c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Exception {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f44084a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                LibraryViewModel libraryViewModel = this.f44085b.getLibraryViewModel();
                this.f44084a = 1;
                Object libraryRecents$app_fuseRelease = libraryViewModel.getLibraryRecents$app_fuseRelease(this);
                return libraryRecents$app_fuseRelease == aVar ? aVar : libraryRecents$app_fuseRelease;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(J j10, boolean z10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f44076e = (BaseActivityFragment) j10;
            this.f44077f = z10;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f44076e, this.f44077f, continuation);
            cVar.f44075d = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:38:0x0112  */
        /* JADX WARN: Type inference failed for: r2v0, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J, java.lang.Object] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            Nj.G g10;
            Nj.N nA;
            Nj.N n10;
            LibraryViewModel libraryViewModel;
            com.apple.android.medialibrary.results.l lVar;
            Object objL;
            com.apple.android.medialibrary.results.l lVar2;
            List<? extends LibrarySections> list;
            Object objL2;
            List<? extends LibrarySections> list2;
            LibraryViewModel libraryViewModel2;
            com.apple.android.medialibrary.results.l lVar3;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44074c;
            ?? r10 = this.f44076e;
            boolean z10 = this.f44077f;
            if (i10 == 0) {
                p020ai.r.b(obj);
                g10 = (Nj.G) this.f44075d;
                LibraryViewModel libraryViewModel3 = r10.getLibraryViewModel();
                this.f44075d = g10;
                this.f44074c = 1;
                obj = libraryViewModel3.isLibraryEmpty(this);
                if (obj != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                g10 = (Nj.G) this.f44075d;
                p020ai.r.b(obj);
            } else {
                if (i10 == 2) {
                    libraryViewModel = (LibraryViewModel) this.f44073b;
                    n10 = (Nj.N) this.f44072a;
                    nA = (Nj.N) this.f44075d;
                    p020ai.r.b(obj);
                    lVar = (com.apple.android.medialibrary.results.l) obj;
                    this.f44075d = n10;
                    this.f44072a = libraryViewModel;
                    this.f44073b = lVar;
                    this.f44074c = 3;
                    objL = nA.l(this);
                    if (objL != aVar) {
                        lVar2 = lVar;
                        obj = objL;
                        list = (List) obj;
                        this.f44075d = libraryViewModel;
                        this.f44072a = lVar2;
                        this.f44073b = list;
                        this.f44074c = 4;
                        objL2 = n10.l(this);
                        if (objL2 != aVar) {
                            list2 = list;
                            obj = objL2;
                            libraryViewModel2 = libraryViewModel;
                            lVar3 = lVar2;
                        }
                    }
                    return aVar;
                }
                if (i10 == 3) {
                    com.apple.android.medialibrary.results.l lVar4 = (com.apple.android.medialibrary.results.l) this.f44073b;
                    LibraryViewModel libraryViewModel4 = (LibraryViewModel) this.f44072a;
                    n10 = (Nj.N) this.f44075d;
                    p020ai.r.b(obj);
                    lVar2 = lVar4;
                    libraryViewModel = libraryViewModel4;
                    list = (List) obj;
                    this.f44075d = libraryViewModel;
                    this.f44072a = lVar2;
                    this.f44073b = list;
                    this.f44074c = 4;
                    objL2 = n10.l(this);
                    if (objL2 != aVar) {
                        list2 = list;
                        obj = objL2;
                        libraryViewModel2 = libraryViewModel;
                        lVar3 = lVar2;
                    }
                    return aVar;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) this.f44073b;
                lVar3 = (com.apple.android.medialibrary.results.l) this.f44072a;
                libraryViewModel2 = (LibraryViewModel) this.f44075d;
                p020ai.r.b(obj);
            }
            libraryViewModel2.loadEntirePageContents(lVar3, list2, (com.apple.android.medialibrary.results.l) obj, z10);
            r10.g0();
            return Unit.f62964a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            r10.getClass();
            r10.getLibraryViewModel().isDownloadedMusicMode();
            r10.getLibraryViewModel().hasDownloadedContent();
            if (z10 || !r10.getLibraryViewModel().isDownloadedMusicMode() || r10.getLibraryViewModel().hasDownloadedContent()) {
                List<LibrarySections> userSelectedSectionHeaders = r10.getLibraryViewModel().getUserSelectedSectionHeaders(zBooleanValue, z10);
                Objects.toString(userSelectedSectionHeaders);
                if (!zBooleanValue) {
                    nA = C1699g.a(g10, null, null, new a(r10, userSelectedSectionHeaders, z10, null), 3);
                    Nj.O oA = C1699g.a(g10, null, null, new C0530c(r10, null), 3);
                    Nj.O oA2 = C1699g.a(g10, null, null, new b(r10, null), 3);
                    LibraryViewModel libraryViewModel5 = r10.getLibraryViewModel();
                    this.f44075d = nA;
                    this.f44072a = oA;
                    this.f44073b = libraryViewModel5;
                    this.f44074c = 2;
                    Object objO = oA2.O(this);
                    if (objO != aVar) {
                        n10 = oA;
                        obj = objO;
                        libraryViewModel = libraryViewModel5;
                        lVar = (com.apple.android.medialibrary.results.l) obj;
                        this.f44075d = n10;
                        this.f44072a = libraryViewModel;
                        this.f44073b = lVar;
                        this.f44074c = 3;
                        objL = nA.l(this);
                        if (objL != aVar) {
                            lVar2 = lVar;
                            obj = objL;
                            list = (List) obj;
                            this.f44075d = libraryViewModel;
                            this.f44072a = lVar2;
                            this.f44073b = list;
                            this.f44074c = 4;
                            objL2 = n10.l(this);
                            if (objL2 != aVar) {
                                list2 = list;
                                obj = objL2;
                                libraryViewModel2 = libraryViewModel;
                                lVar3 = lVar2;
                                libraryViewModel2.loadEntirePageContents(lVar3, list2, (com.apple.android.medialibrary.results.l) obj, z10);
                            }
                        }
                    }
                    return aVar;
                }
                r10.getLibraryViewModel().initializeEmptyLibraryPage(userSelectedSectionHeaders, z10);
            } else {
                r10.finish();
            }
            r10.g0();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$showLibraryLoadingError$1", f = "LibraryTopNavigationFragment.kt", l = {1604}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44086a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C3318s0 f44088c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p308oi.a<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C3318s0 f44089a;

            public a(C3318s0 c3318s0) {
                this.f44089a = c3318s0;
            }

            @Override // p308oi.a
            public final Unit invoke() {
                this.f44089a.invoke();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3318s0 c3318s0, Continuation continuation) {
            super(2, continuation);
            this.f44088c = c3318s0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return J.this.new d(this.f44088c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0057  */
        /* JADX WARN: Code duplicated, block: B:19:0x0065 A[RETURN] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44086a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                AbstractC2922u lifecycle = J.this.getViewLifecycleOwner().getLifecycle();
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                Xj.c cVar = Y.f13596a;
                Oj.e eVarZ0 = Uj.q.f22955a.z0();
                boolean zO0 = eVarZ0.o0(getContext());
                C3318s0 c3318s0 = this.f44088c;
                if (zO0) {
                    aVar = new a(c3318s0);
                    this.f44086a = 1;
                    if (k0.a(lifecycle, bVar, zO0, eVarZ0, aVar, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (lifecycle.b() == AbstractC2922u.b.DESTROYED) {
                        throw new C2926y(null);
                    }
                    if (lifecycle.b().compareTo(bVar) >= 0) {
                        c3318s0.invoke();
                        Unit unit = Unit.f62964a;
                    } else {
                        aVar = new a(c3318s0);
                        this.f44086a = 1;
                        if (k0.a(lifecycle, bVar, zO0, eVarZ0, aVar, this) == aVar2) {
                            return aVar2;
                        }
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    static boolean t0(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f37761a;
        return i10 == 5 || i10 == 10 || i10 == 11 || i10 == 19 || i10 == 20;
    }

    default void B(UpdateLibraryEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        M0(C(event));
    }

    default void B0() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            p080dc.c.d(b0(), "recoverLibraryFromStateError/ " + ((com.apple.android.medialibrary.library.a) mediaLibraryD0).E(), true);
        } else {
            p080dc.c.d(b0(), "recoverLibraryFromStateError/ MediaLibrary instance is still NULL", true);
        }
        if (!canLoadContent()) {
            Q0();
            if (!F9.o.t()) {
                K(true);
            }
            r();
            return;
        }
        if (mediaLibraryD0 == null) {
            i0();
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        if (aVar.q0() > 0) {
            i0();
            return;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = aVar.f37779h;
        com.apple.android.medialibrary.results.h hVar = aVar.f37792v;
        if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || hVar == null) {
            i0();
            return;
        }
        if (aVar.E()) {
            q0();
            return;
        }
        com.apple.android.medialibrary.results.h.a aVar2 = com.apple.android.medialibrary.results.h.a.ResourcesFailed;
        com.apple.android.medialibrary.results.h.a aVar3 = hVar.f37822a;
        if (aVar3 == aVar2) {
            q0();
        } else if (aVar3 == com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed) {
            G0();
        } else {
            i0();
        }
    }

    default C3643a C(UpdateLibraryEvent updateLibraryEvent) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null;
        t0(updateLibraryEvent);
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState != MediaLibrary.MediaLibraryState.INITIALIZED) {
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS && t0(updateLibraryEvent)) {
                Context context = getContext();
                if (context != null) {
                    context.getString(R.string.library_loading_songs);
                }
                String string = requireContext().getString(R.string.library_loading_songs);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                return new C3643a(string, Float.valueOf(-1.0f), null);
            }
            int i10 = updateLibraryEvent.f37761a;
            if (i10 == -1) {
                String string2 = requireContext().getString(R.string.library_banner_update_not_connection);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
                return new C3643a(string2, null, null);
            }
            if (i10 == 4) {
                String string3 = requireContext().getString(R.string.library_loading_validation_message);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                return new C3643a(string3, Float.valueOf(-1.0f), null);
            }
            if (i10 == 50) {
                String string4 = requireContext().getString(R.string.library_banner_update_sync_error);
                kotlin.jvm.internal.l.f(string4, "getString(...)");
                return new C3643a(string4, null, requireContext().getString(R.string.library_error_common_desc));
            }
            if (i10 != 11 && i10 != 12) {
                if (i10 == 21 || i10 == 22) {
                    p492y6.c cVar = updateLibraryEvent instanceof p492y6.c ? (p492y6.c) updateLibraryEvent : null;
                    if (cVar != null) {
                        float f10 = cVar.f84881d;
                        float f11 = cVar.f84882e;
                        float f12 = f11 > 0.0f ? (f10 * 100) / f11 : 0.0f;
                        String string5 = requireContext().getString(R.string.library_banner_update_downloading_playlist);
                        kotlin.jvm.internal.l.f(string5, "getString(...)");
                        return new C3643a(string5, Float.valueOf(f12), null);
                    }
                } else if (i10 != 30 && i10 != 31) {
                    switch (i10) {
                        case 60:
                            break;
                        case 61:
                        case 62:
                        case 63:
                            String string6 = requireContext().getString(R.string.library_banner_update_almost_done);
                            kotlin.jvm.internal.l.f(string6, "getString(...)");
                            return new C3643a(string6, Float.valueOf(-1.0f), null);
                        default:
                            String string7 = requireContext().getString(R.string.library_banner_update_downloading_playlist);
                            kotlin.jvm.internal.l.f(string7, "getString(...)");
                            return new C3643a(string7, Float.valueOf(-1.0f), null);
                    }
                }
            }
            String string8 = requireContext().getString(R.string.library_banner_update_downloading_playlist);
            kotlin.jvm.internal.l.f(string8, "getString(...)");
            return new C3643a(string8, Float.valueOf(-1.0f), null);
        }
        return null;
    }

    void F();

    default void G0() {
        x0();
        removeErrorPage();
        showLoader(false);
        InterfaceC1721r0 f44146a = getF44146a();
        if (f44146a != null) {
            J3.I.a(f44146a, "recreating MediaLibrary instance in LibraryViewModel.refreshMediaLibraryInstance()");
        }
        Q(null);
        InterfaceC1721r0 f44147b = getF44147b();
        if (f44147b != null) {
            J3.I.a(f44147b, "recreating MediaLibrary instance in LibraryViewModel.refreshMediaLibraryInstance()");
        }
        P0(null);
        InterfaceC1721r0 f44148c = getF44148c();
        if (f44148c != null) {
            J3.I.a(f44148c, "recreating MediaLibrary instance in LibraryViewModel.refreshMediaLibraryInstance()");
        }
        W(null);
        C1699g.c(E.a.g(getViewLifecycleOwner()), null, null, new Q(this, null), 3);
    }

    default void H(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f37761a;
        Objects.toString(updateLibraryEvent.f37762b);
        C3643a c3643aC = C(updateLibraryEvent);
        if (c3643aC == null || !d0(updateLibraryEvent)) {
            M0(c3643aC);
        }
    }

    /* JADX INFO: renamed from: H0 */
    InterfaceC1721r0 getF44148c();

    /* JADX INFO: renamed from: I */
    UpdateLibraryEvent getF44149d();

    default boolean I0(MediaLibrary.MediaLibraryState state) {
        kotlin.jvm.internal.l.g(state, "state");
        switch (b.f44069a[state.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return false;
            default:
                return true;
        }
    }

    default void K(boolean z10) {
        X0(SVMediaError.a.NoError, z10);
    }

    default void K0(int i10, String str, boolean z10) {
        Loader loaderE0 = e0();
        if (loaderE0 != null) {
            loaderE0.setVisibility(0);
        }
        Loader loaderE1 = e0();
        if (loaderE1 != null) {
            loaderE1.setIsIndeterminate(z10);
        }
        Loader loaderE2 = e0();
        if (loaderE2 != null) {
            loaderE2.setLoaderText(str);
        }
        Loader loaderE3 = e0();
        if (loaderE3 != null) {
            loaderE3.setProgress(i10);
        }
    }

    default void M0(C3643a c3643a) {
        if (c3643a != null && !V()) {
            F();
        }
        getLibraryViewModel().notifyProgressBannerChanged(c3643a);
    }

    default J0 N(C2925x c2925x, R4.n nVar) {
        return Q0.B(new C1846v(new C1824b0(getLibraryViewModel().getMediaLibraryInitializedFlow(), new K(this, nVar, null)), new L(this, nVar, null)), c2925x);
    }

    default boolean N0() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return (mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).q0() : -1L) <= 0;
    }

    default boolean O0() {
        if (getPlaylistSession() == null) {
            return false;
        }
        W0(false);
        return true;
    }

    void P0(InterfaceC1721r0 interfaceC1721r0);

    void Q(InterfaceC1721r0 interfaceC1721r0);

    void Q0();

    void R0(J0 j10);

    void S(UpdateLibraryEvent updateLibraryEvent);

    default String S0(MediaLibrary.MediaLibraryState mediaLibraryState) {
        int i10 = b.f44069a[mediaLibraryState.ordinal()];
        if (i10 != 1 && i10 != 2) {
            switch (i10) {
                case 8:
                    String string = requireContext().getString(R.string.library_loading_validation_message);
                    kotlin.jvm.internal.l.d(string);
                    return string;
                case 9:
                    break;
                case 10:
                    k(null, null, null, true);
                    String string2 = requireContext().getString(R.string.library_loading_validation_message);
                    kotlin.jvm.internal.l.d(string2);
                    return string2;
                default:
                    String string3 = requireContext().getString(R.string.library_loading_validation_message);
                    kotlin.jvm.internal.l.d(string3);
                    return string3;
            }
        }
        String string4 = requireContext().getString(R.string.library_loading_songs);
        kotlin.jvm.internal.l.d(string4);
        return string4;
    }

    default String T(boolean z10, boolean z11) {
        if (z10) {
            String string = requireContext().getString(R.string.playlist_edit_add_music);
            kotlin.jvm.internal.l.d(string);
            return string;
        }
        if (z11) {
            String string2 = requireContext().getString(R.string.downloaded_music);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }
        Qb.a.f15781a.getClass();
        if (!Qb.a.h()) {
            return "";
        }
        String string3 = requireContext().getString(R.string.setting_library);
        kotlin.jvm.internal.l.d(string3);
        return string3;
    }

    default String T0() {
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            context = AppleMusicApplication.a.a();
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        SVMediaError sVMediaError = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37782k : null;
        int i10 = R.string.library_error_dialog_confirmation;
        if (mediaLibraryD0 == null || sVMediaError == null) {
            String string = context.getString(R.string.library_error_dialog_confirmation);
            kotlin.jvm.internal.l.d(string);
            return string;
        }
        Objects.toString(sVMediaError.code());
        SVMediaError.a aVarCode = sVMediaError.code();
        if ((aVarCode == null ? -1 : b.f44071c[aVarCode.ordinal()]) == 1) {
            String string2 = context.getString(R.string.library_error_fresh_cloud_sync_title);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }
        if (N0()) {
            i10 = R.string.library_error_description_check_internet_connectivy;
        }
        String string3 = context.getString(i10);
        kotlin.jvm.internal.l.d(string3);
        return string3;
    }

    default void U() {
        B(new UpdateLibraryEvent(50));
    }

    boolean V();

    default S V0() {
        return new S(this);
    }

    void W(InterfaceC1721r0 interfaceC1721r0);

    default void W0(boolean z10) {
        if (com.apple.android.medialibrary.library.a.d0() == null || getPlaylistSession() == null) {
            return;
        }
        if (z10) {
            notifyActivityOfEvent(61);
        } else {
            notifyActivityOfEvent(62);
        }
    }

    default J0 X(C2925x c2925x, C1036v c1036v) {
        return Q0.B(new C1846v(new C1824b0(getLibraryViewModel().getMediaLibraryUpdateFlow(), new M(this, c1036v, null)), new N(this, null)), c2925x);
    }

    default void X0(SVMediaError.a aVar, boolean z10) {
        Z(aVar, z10);
    }

    default void Z(SVMediaError.a aVar, boolean z10) {
        String strA;
        String string;
        String string2;
        String string3;
        Objects.toString(aVar);
        boolean z11 = false;
        setDisplayOfflineBanner(false);
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            context = AppleMusicApplication.a.a();
        }
        String str = null;
        if (aVar == SVMediaError.a.DeviceOutOfMemory || aVar == SVMediaError.a.ImportFileError) {
            strA = C1334e.a(context.getString(R.string.library_out_of_storage_message), " ", context.getString(R.string.download_out_of_storage_message_device));
            string = context.getString(R.string.library_not_initialized_button);
        } else {
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            int i10 = R.string.library_not_initialized_desc;
            if ((mediaLibraryD0 != null && aVar != SVMediaError.a.CloudServiceSessionNotInitialized && aVar != SVMediaError.a.Unknown) || z10) {
                if (z10) {
                    if (canLoadContent()) {
                        string2 = context.getString(R.string.empty_downloads_error_title);
                        string3 = context.getString(R.string.empty_downloads_error_desc);
                    } else {
                        string2 = context.getString(R.string.library_error_title_no_connection);
                        string3 = context.getString(R.string.library_error_description_no_connection);
                    }
                } else if (aVar == SVMediaError.a.CloudServiceSagaAddComputerError) {
                    MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                    Objects.toString(mediaLibraryD1 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD1).f37779h : null);
                    string2 = context.getString(R.string.device_locked_title);
                    string3 = context.getString(R.string.device_locked_desc);
                } else {
                    strA = N0() ? C1334e.a(context.getString(R.string.library_error_description_check_internet_connectivy), " ", context.getString(R.string.subscription_drm_error_body, Integer.valueOf(aVar.a()))) : C1334e.a(context.getString(R.string.library_not_initialized_desc), " ", context.getString(R.string.subscription_drm_error_body, Integer.valueOf(aVar.a())));
                    string = context.getString(R.string.library_not_loaded_button);
                }
                str = string2;
                strA = string3;
                string = null;
                k(str, strA, string, z11);
            }
            if (N0()) {
                i10 = R.string.library_error_description_check_internet_connectivy;
            }
            strA = context.getString(i10);
            string = context.getString(R.string.library_not_loaded_button);
        }
        z11 = true;
        k(str, strA, string, z11);
    }

    default void Z0() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if ((mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null) == MediaLibrary.MediaLibraryState.ERROR) {
            K(false);
            return;
        }
        if (getF44147b() == null) {
            P0(N(E.a.g(getViewLifecycleOwner()), new R4.n(this, 6)));
            return;
        }
        InterfaceC1721r0 f44147b = getF44147b();
        if (f44147b != null) {
            f44147b.z();
        }
    }

    default void a1(SVMediaError.a errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        errorCode.toString();
        X0(errorCode, false);
    }

    String b0();

    default void b1(p308oi.a<Unit> aVar) {
        if (getF44146a() == null) {
            Q(q(E.a.g(getViewLifecycleOwner()), aVar));
        }
    }

    default String c() {
        String string;
        UpdateLibraryEvent f44149d = getF44149d();
        if (f44149d != null) {
            StringBuilder sb2 = new StringBuilder("Error: ");
            int i10 = f44149d.f37761a;
            sb2.append(i10);
            p080dc.c.d("LF_LoadingErr", sb2.toString(), true);
            Context context = getContext();
            if (context == null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                context = AppleMusicApplication.a.a();
            }
            if (i10 == 2) {
                string = context.getString(R.string.library_error_fresh_cloud_sync_title);
            } else if (i10 == 3) {
                string = context.getString(R.string.library_error_cloud_sync_title);
            } else if (i10 == 50) {
                string = T0();
            } else if (i10 != 51) {
                switch (i10) {
                    case 10:
                        string = context.getString(R.string.library_error_download_tracks_title);
                        break;
                    case 11:
                        string = context.getString(R.string.library_error_download_playlists_title);
                        break;
                    case 12:
                        string = context.getString(R.string.library_error_download_subscribed_playlists_title);
                        break;
                    default:
                        switch (i10) {
                            case 20:
                                string = context.getString(R.string.library_error_import_tracks_title);
                                break;
                            case 21:
                                string = context.getString(R.string.library_error_import_playlists_title);
                                break;
                            case 22:
                                string = context.getString(R.string.library_error_import_subscribed_playlist_tracks_title);
                                break;
                            case 23:
                                string = context.getString(R.string.library_error_import_subscribed_playlist_title);
                                break;
                            default:
                                string = T0();
                                break;
                        }
                        break;
                }
            } else {
                string = context.getString(R.string.library_error_dialog_confirmation);
            }
            if (string != null) {
                return string;
            }
        }
        return T0();
    }

    boolean canLoadContent();

    default boolean d0(UpdateLibraryEvent updateLibraryEvent) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if ((mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null) != MediaLibrary.MediaLibraryState.INITIALIZED && getLibraryViewModel().getCurrentLibraryState() != LibraryState.DOWNLOADED_MUSIC) {
            if (getLibraryViewModel().getIgnoreAllLibraryImportUpdates()) {
                int i10 = updateLibraryEvent.f37761a;
                if (i10 == 50 || i10 == 51) {
                    return false;
                }
            } else {
                int i11 = updateLibraryEvent.f37761a;
                if (i11 != 0 && i11 != 1 && i11 != 2 && i11 != 3 && i11 != 10 && i11 != 60 && i11 != 101 && i11 != 19 && i11 != 20) {
                    return false;
                }
            }
        }
        return true;
    }

    Loader e0();

    default void f() {
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(LibraryState.NORMAL);
        kotlin.jvm.internal.l.f(stateGenerateState, "generateState(...)");
        libraryViewModel.notifyModeChanged(stateGenerateState);
    }

    default void f0(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f37761a;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            K0(0, requireContext().getString(R.string.library_loading_validation_message), true);
            return;
        }
        if (i10 != 12) {
            if (i10 == 19) {
                p492y6.b bVar = updateLibraryEvent instanceof p492y6.b ? (p492y6.b) updateLibraryEvent : null;
                if (bVar != null) {
                    K0((int) bVar.f84880d, requireContext().getString(R.string.library_organizing), false);
                    return;
                }
                return;
            }
            if (i10 == 50 || i10 == 51) {
                k(null, null, null, true);
                return;
            }
            switch (i10) {
                case 22:
                case 23:
                case 24:
                    break;
                default:
                    Objects.toString(updateLibraryEvent.f37762b);
                    break;
            }
            return;
        }
        K0(0, requireContext().getString(R.string.library_loading_import_message), true);
    }

    void finish();

    default void g0() {
        Loader loaderE0 = e0();
        if (loaderE0 != null) {
            loaderE0.setVisibility(8);
        }
    }

    Activity getActivity();

    Context getContext();

    LibraryViewModel getLibraryViewModel();

    J9.a getPlaylistSession();

    androidx.lifecycle.C getViewLifecycleOwner();

    androidx.lifecycle.H<androidx.lifecycle.C> getViewLifecycleOwnerLiveData();

    default void i0() {
        x0();
        removeErrorPage();
        showLoader(true);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        int i10 = 3;
        AppleMusicApplication.a.c().l(MediaLibrary.g.UserInitiatedPoll, new D9.k(this, i10), new C1431m1(this, i10));
    }

    default boolean j() {
        Context context = getContext();
        BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
        if (baseActivity != null) {
            return baseActivity.d0();
        }
        return false;
    }

    default void k(String str, String str2, String str3, boolean z10) {
        String str4;
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                Context context = getContext();
                if (context == null) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    context = AppleMusicApplication.a.a();
                }
                if (str == null) {
                    str = u0();
                }
                String str5 = str;
                if (str2 == null) {
                    str2 = context.getString(R.string.empty_library_empty_desc);
                    kotlin.jvm.internal.l.f(str2, "getString(...)");
                }
                String str6 = str2;
                if (z10) {
                    if (str3 == null) {
                        str3 = context.getString(R.string.library_not_initialized_button);
                        kotlin.jvm.internal.l.f(str3, "getString(...)");
                    }
                    str4 = str3;
                } else {
                    str4 = null;
                }
                g0();
                setDisplayOfflineBanner(false);
                C3318s0 c3318s0 = new C3318s0(this, str5, str6, str4, 1);
                if (getViewLifecycleOwner().getLifecycle().b().a(AbstractC2922u.b.STARTED)) {
                    c3318s0.invoke();
                } else {
                    C1699g.c(E.a.g(getViewLifecycleOwner()), null, null, new d(c3318s0, null), 3);
                }
            }
        }
    }

    default void l(boolean z10) {
        InterfaceC1721r0 interfaceC1721r0Y;
        getLibraryViewModel().isDownloadedMusicMode();
        getLibraryViewModel().isCommitingEditPinChanges();
        if (getLibraryViewModel().isCommitingEditPinChanges()) {
            return;
        }
        InterfaceC1721r0 interfaceC1721r0Y2 = y();
        if (interfaceC1721r0Y2 != null && interfaceC1721r0Y2.isActive() && (interfaceC1721r0Y = y()) != null) {
            interfaceC1721r0Y.a(null);
        }
        R0(C1699g.c(E.a.g(getViewLifecycleOwner()), V0(), null, new c(this, z10, null), 2));
    }

    /* JADX INFO: renamed from: m */
    InterfaceC1721r0 getF44147b();

    void n(UpdateLibraryEvent updateLibraryEvent);

    default boolean n0(MenuItem menuItem, p308oi.l<? super MenuItem, Boolean> lVar) {
        if (j()) {
            return lVar.invoke(menuItem).booleanValue();
        }
        int itemId = menuItem.getItemId();
        if (itemId != 16908332) {
            if (itemId == R.id.menu_item_positive_option) {
                W0(true);
                return true;
            }
            if (itemId != R.id.new_playlist) {
                return lVar.invoke(menuItem).booleanValue();
            }
            Context context = getContext();
            if (context != null) {
                getLibraryViewModel().createNewPlaylist(context, -1L);
                return true;
            }
        } else if (!O0()) {
            return lVar.invoke(menuItem).booleanValue();
        }
        return true;
    }

    void notifyActivityOfEvent(int i10);

    default boolean o0(p308oi.a<Boolean> aVar) {
        LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(getLibraryViewModel().getCurrentLibraryState());
        if (stateGenerateState.isLibrarySectionEditMode()) {
            LibraryViewModel.commitChangesToLibrarySections$default(getLibraryViewModel(), null, 1, null);
            f();
            return true;
        }
        if (stateGenerateState.isLibraryPinsEditMode()) {
            getLibraryViewModel().updatePinItemNewPositions();
            f();
            return true;
        }
        if (stateGenerateState.isAddMusicMode() && O0()) {
            return true;
        }
        return aVar.invoke().booleanValue();
    }

    /* JADX INFO: renamed from: p0 */
    InterfaceC1721r0 getF44146a();

    default J0 q(C2925x c2925x, p308oi.a aVar) {
        return Q0.B(new C1846v(getLibraryViewModel().getMediaLibraryCreationFlow(), new O(aVar, this, null)), c2925x);
    }

    default void q0() {
        removeErrorPage();
        C1699g.c(E.a.g(getViewLifecycleOwner()), null, null, new P(this, null), 3);
    }

    default void r() {
        B(new UpdateLibraryEvent(-1));
    }

    void removeErrorPage();

    Context requireContext();

    void setDisplayOfflineBanner(boolean z10);

    void showLoader(boolean z10);

    void showResponseErrorPage(String str, String str2, String str3, p308oi.a<Unit> aVar);

    default String t(com.apple.android.medialibrary.results.h hVar) {
        Objects.toString(hVar != null ? hVar.f37822a : null);
        if (hVar == null) {
            return "";
        }
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            context = AppleMusicApplication.a.a();
        }
        if (N0()) {
            String string = context.getString(R.string.library_error_title_error_loading_library);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            return string;
        }
        com.apple.android.medialibrary.results.h.a aVar = hVar.f37822a;
        Objects.toString(aVar);
        int i10 = aVar == null ? -1 : b.f44070b[aVar.ordinal()];
        if (i10 == 1) {
            String string2 = context.getString(R.string.generic_error_message);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }
        if (i10 != 2) {
            return "";
        }
        String string3 = context.getString(R.string.generic_error_message);
        kotlin.jvm.internal.l.d(string3);
        return string3;
    }

    default void u() {
        if ((canLoadContent() || !F9.o.t()) && getF44148c() == null) {
            W(X(E.a.g(getViewLifecycleOwner()), new C1036v(this, 3)));
        }
    }

    default String u0() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        N0();
        Objects.toString(mediaLibraryD0);
        if (mediaLibraryD0 != null) {
            return N0() ? t(((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37792v) : c();
        }
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            context = AppleMusicApplication.a.a();
        }
        String string = context.getString(N0() ? R.string.library_error_title_error_loading_library : R.string.library_error_cloud_sync_title);
        kotlin.jvm.internal.l.d(string);
        return string;
    }

    default void x0() {
        B(new UpdateLibraryEvent(31));
    }

    InterfaceC1721r0 y();
}
