package com.apple.android.music.library2;

import ai.C8541r;
import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9177k0;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.C9191y;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10521h;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C11021s0;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p064Ck.C0720v;
import p075D9.C0834k;
import p087E.C0911a;
import p118F9.C1369o;
import p195J3.C2460I;
import p195J3.C2495e;
import p196J4.C2742m1;
import p201J9.InterfaceC2854a;
import p292Nj.C4059J0;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p292Nj.InterfaceC4124r0;
import p313Oj.AbstractC4538e;
import p347Qb.C4777a;
import p355Qj.C4855b0;
import p355Qj.C4894v;
import p361R4.C5017n;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p603dc.C18088c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p969y6.C25288b;
import p969y6.C25289c;

/* JADX INFO: renamed from: com.apple.android.music.library2.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12784J {

    /* JADX INFO: renamed from: t */
    public static final a f45292t = a.f45293a;

    /* JADX INFO: renamed from: com.apple.android.music.library2.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f45293a = new a();

        /* JADX INFO: renamed from: b */
        public static final String f45294b = InterfaceC12784J.class.getName().concat(".BUNDLE_IS_FOLD_CHANGE");

        /* JADX INFO: renamed from: c */
        public static final String f45295c = InterfaceC12784J.class.getName().concat(".BUNDLE_IS_DOWNLOADED_MODE_ON_FOLD_CHANGE");
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45296a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f45297b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f45298c;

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
            f45296a = iArr;
            int[] iArr2 = new int[C10521h.a.values().length];
            try {
                iArr2[C10521h.a.InitialLoadItemsFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[C10521h.a.ValidationFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            f45297b = iArr2;
            int[] iArr3 = new int[SVMediaError.EnumC10513a.values().length];
            try {
                iArr3[SVMediaError.EnumC10513a.CloudServiceServerError.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            f45298c = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.J$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {737, 756, 756, 756}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f45299a;

        /* JADX INFO: renamed from: b */
        public Object f45300b;

        /* JADX INFO: renamed from: c */
        public int f45301c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f45302d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BaseActivityFragment f45303e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f45304f;

        /* JADX INFO: renamed from: com.apple.android.music.library2.J$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$librarySections$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {752}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends LibrarySections>>, Object> {

            /* JADX INFO: renamed from: a */
            public int f45305a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BaseActivityFragment f45306b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ List<LibrarySections> f45307c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ boolean f45308d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC12784J interfaceC12784J, List<? extends LibrarySections> list, boolean z10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f45306b = (BaseActivityFragment) interfaceC12784J;
                this.f45307c = list;
                this.f45308d = z10;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f45306b, this.f45307c, this.f45308d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends LibrarySections>> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Exception {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f45305a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                LibraryViewModel libraryViewModel = this.f45306b.getLibraryViewModel();
                this.f45305a = 1;
                Object sectionHeaderList$app_fuseRelease = libraryViewModel.getSectionHeaderList$app_fuseRelease(this.f45307c, this.f45308d, this);
                return sectionHeaderList$app_fuseRelease == enumC18475a ? enumC18475a : sectionHeaderList$app_fuseRelease;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.library2.J$c$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$pinsQueryResults$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {755}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC10525l>, Object> {

            /* JADX INFO: renamed from: a */
            public int f45309a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BaseActivityFragment f45310b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC12784J interfaceC12784J, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f45310b = (BaseActivityFragment) interfaceC12784J;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f45310b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC10525l> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Exception {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f45309a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                LibraryViewModel libraryViewModel = this.f45310b.getLibraryViewModel();
                this.f45309a = 1;
                Object libraryPins$app_fuseRelease = libraryViewModel.getLibraryPins$app_fuseRelease(this);
                return libraryPins$app_fuseRelease == enumC18475a ? enumC18475a : libraryPins$app_fuseRelease;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.library2.J$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$recentsQueryResults$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {753}, m24906m = "invokeSuspend")
        public static final class C26170c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC10525l>, Object> {

            /* JADX INFO: renamed from: a */
            public int f45311a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BaseActivityFragment f45312b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26170c(InterfaceC12784J interfaceC12784J, Continuation<? super C26170c> continuation) {
                super(2, continuation);
                this.f45312b = (BaseActivityFragment) interfaceC12784J;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26170c(this.f45312b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC10525l> continuation) {
                return ((C26170c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Exception {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f45311a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                LibraryViewModel libraryViewModel = this.f45312b.getLibraryViewModel();
                this.f45311a = 1;
                Object libraryRecents$app_fuseRelease = libraryViewModel.getLibraryRecents$app_fuseRelease(this);
                return libraryRecents$app_fuseRelease == enumC18475a ? enumC18475a : libraryRecents$app_fuseRelease;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC12784J interfaceC12784J, boolean z10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f45303e = (BaseActivityFragment) interfaceC12784J;
            this.f45304f = z10;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f45303e, this.f45304f, continuation);
            cVar.f45302d = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:38:0x0112  */
        /* JADX WARN: Type inference failed for: r2v0, types: [com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.library2.J, java.lang.Object] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4052G interfaceC4052G;
            InterfaceC4066N interfaceC4066NM6219a;
            InterfaceC4066N interfaceC4066N;
            LibraryViewModel libraryViewModel;
            AbstractC10525l abstractC10525l;
            Object objMo6171l;
            AbstractC10525l abstractC10525l2;
            List<? extends LibrarySections> list;
            Object objMo6171l2;
            List<? extends LibrarySections> list2;
            LibraryViewModel libraryViewModel2;
            AbstractC10525l abstractC10525l3;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45301c;
            ?? r10 = this.f45303e;
            boolean z10 = this.f45304f;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f45302d;
                LibraryViewModel libraryViewModel3 = r10.getLibraryViewModel();
                this.f45302d = interfaceC4052G;
                this.f45301c = 1;
                obj = libraryViewModel3.isLibraryEmpty(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4052G = (InterfaceC4052G) this.f45302d;
                C8541r.m11034b(obj);
            } else {
                if (i10 == 2) {
                    libraryViewModel = (LibraryViewModel) this.f45300b;
                    interfaceC4066N = (InterfaceC4066N) this.f45299a;
                    interfaceC4066NM6219a = (InterfaceC4066N) this.f45302d;
                    C8541r.m11034b(obj);
                    abstractC10525l = (AbstractC10525l) obj;
                    this.f45302d = interfaceC4066N;
                    this.f45299a = libraryViewModel;
                    this.f45300b = abstractC10525l;
                    this.f45301c = 3;
                    objMo6171l = interfaceC4066NM6219a.mo6171l(this);
                    if (objMo6171l != enumC18475a) {
                        abstractC10525l2 = abstractC10525l;
                        obj = objMo6171l;
                        list = (List) obj;
                        this.f45302d = libraryViewModel;
                        this.f45299a = abstractC10525l2;
                        this.f45300b = list;
                        this.f45301c = 4;
                        objMo6171l2 = interfaceC4066N.mo6171l(this);
                        if (objMo6171l2 != enumC18475a) {
                            list2 = list;
                            obj = objMo6171l2;
                            libraryViewModel2 = libraryViewModel;
                            abstractC10525l3 = abstractC10525l2;
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    AbstractC10525l abstractC10525l4 = (AbstractC10525l) this.f45300b;
                    LibraryViewModel libraryViewModel4 = (LibraryViewModel) this.f45299a;
                    interfaceC4066N = (InterfaceC4066N) this.f45302d;
                    C8541r.m11034b(obj);
                    abstractC10525l2 = abstractC10525l4;
                    libraryViewModel = libraryViewModel4;
                    list = (List) obj;
                    this.f45302d = libraryViewModel;
                    this.f45299a = abstractC10525l2;
                    this.f45300b = list;
                    this.f45301c = 4;
                    objMo6171l2 = interfaceC4066N.mo6171l(this);
                    if (objMo6171l2 != enumC18475a) {
                        list2 = list;
                        obj = objMo6171l2;
                        libraryViewModel2 = libraryViewModel;
                        abstractC10525l3 = abstractC10525l2;
                    }
                    return enumC18475a;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) this.f45300b;
                abstractC10525l3 = (AbstractC10525l) this.f45299a;
                libraryViewModel2 = (LibraryViewModel) this.f45302d;
                C8541r.m11034b(obj);
            }
            libraryViewModel2.loadEntirePageContents(abstractC10525l3, list2, (AbstractC10525l) obj, z10);
            r10.mo16579g0();
            return Unit.f64582a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            r10.getClass();
            r10.getLibraryViewModel().isDownloadedMusicMode();
            r10.getLibraryViewModel().hasDownloadedContent();
            if (z10 || !r10.getLibraryViewModel().isDownloadedMusicMode() || r10.getLibraryViewModel().hasDownloadedContent()) {
                List<LibrarySections> userSelectedSectionHeaders = r10.getLibraryViewModel().getUserSelectedSectionHeaders(zBooleanValue, z10);
                Objects.toString(userSelectedSectionHeaders);
                if (!zBooleanValue) {
                    interfaceC4066NM6219a = C4101g.m6219a(interfaceC4052G, null, null, new a(r10, userSelectedSectionHeaders, z10, null), 3);
                    C4068O c4068oM6219a = C4101g.m6219a(interfaceC4052G, null, null, new C26170c(r10, null), 3);
                    C4068O c4068oM6219a2 = C4101g.m6219a(interfaceC4052G, null, null, new b(r10, null), 3);
                    LibraryViewModel libraryViewModel5 = r10.getLibraryViewModel();
                    this.f45302d = interfaceC4066NM6219a;
                    this.f45299a = c4068oM6219a;
                    this.f45300b = libraryViewModel5;
                    this.f45301c = 2;
                    Object objM6278O = c4068oM6219a2.m6278O(this);
                    if (objM6278O != enumC18475a) {
                        interfaceC4066N = c4068oM6219a;
                        obj = objM6278O;
                        libraryViewModel = libraryViewModel5;
                        abstractC10525l = (AbstractC10525l) obj;
                        this.f45302d = interfaceC4066N;
                        this.f45299a = libraryViewModel;
                        this.f45300b = abstractC10525l;
                        this.f45301c = 3;
                        objMo6171l = interfaceC4066NM6219a.mo6171l(this);
                        if (objMo6171l != enumC18475a) {
                            abstractC10525l2 = abstractC10525l;
                            obj = objMo6171l;
                            list = (List) obj;
                            this.f45302d = libraryViewModel;
                            this.f45299a = abstractC10525l2;
                            this.f45300b = list;
                            this.f45301c = 4;
                            objMo6171l2 = interfaceC4066N.mo6171l(this);
                            if (objMo6171l2 != enumC18475a) {
                                list2 = list;
                                obj = objMo6171l2;
                                libraryViewModel2 = libraryViewModel;
                                abstractC10525l3 = abstractC10525l2;
                                libraryViewModel2.loadEntirePageContents(abstractC10525l3, list2, (AbstractC10525l) obj, z10);
                            }
                        }
                    }
                    return enumC18475a;
                }
                r10.getLibraryViewModel().initializeEmptyLibraryPage(userSelectedSectionHeaders, z10);
            } else {
                r10.finish();
            }
            r10.mo16579g0();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.J$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$showLibraryLoadingError$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {1604}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45313a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C11021s0 f45315c;

        /* JADX INFO: renamed from: com.apple.android.music.library2.J$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC21222a<Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C11021s0 f45316a;

            public a(C11021s0 c11021s0) {
                this.f45316a = c11021s0;
            }

            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                this.f45316a.invoke();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C11021s0 c11021s0, Continuation continuation) {
            super(2, continuation);
            this.f45315c = c11021s0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterfaceC12784J.this.new d(this.f45315c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0057  */
        /* JADX WARN: Code duplicated, block: B:19:0x0065 A[RETURN] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45313a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC9187u lifecycle = InterfaceC12784J.this.getViewLifecycleOwner().getLifecycle();
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                C7858c c7858c = C4087Y.f13770a;
                AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
                boolean zMo6126o0 = abstractC4538eMo6852z0.mo6126o0(getContext());
                C11021s0 c11021s0 = this.f45315c;
                if (zMo6126o0) {
                    aVar = new a(c11021s0);
                    this.f45313a = 1;
                    if (C9177k0.m12817a(lifecycle, bVar, zMo6126o0, abstractC4538eMo6852z0, aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (lifecycle.mo12770b() == AbstractC9187u.b.DESTROYED) {
                        throw new C9191y(null);
                    }
                    if (lifecycle.mo12770b().compareTo(bVar) >= 0) {
                        c11021s0.invoke();
                        Unit unit = Unit.f64582a;
                    } else {
                        aVar = new a(c11021s0);
                        this.f45313a = 1;
                        if (C9177k0.m12817a(lifecycle, bVar, zMo6126o0, abstractC4538eMo6852z0, aVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: t0 */
    static boolean m16538t0(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f38354a;
        return i10 == 5 || i10 == 10 || i10 == 11 || i10 == 19 || i10 == 20;
    }

    /* JADX INFO: renamed from: B */
    default void m16539B(UpdateLibraryEvent event) {
        C19981l.m26525g(event, "event");
        m16550M0(m16541C(event));
    }

    /* JADX INFO: renamed from: B0 */
    default void m16540B0() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            C18088c.m24077d(mo16572b0(), "recoverLibraryFromStateError/ " + ((C10503a) mediaLibraryM15114d0).mo2670E(), true);
        } else {
            C18088c.m24077d(mo16572b0(), "recoverLibraryFromStateError/ MediaLibrary instance is still NULL", true);
        }
        if (!canLoadContent()) {
            mo16556Q0();
            if (!C1369o.m2323t()) {
                m16548K(true);
            }
            m16591r();
            return;
        }
        if (mediaLibraryM15114d0 == null) {
            m16580i0();
            return;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        if (c10503a.m15135q0() > 0) {
            m16580i0();
            return;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = c10503a.f38372h;
        C10521h c10521h = c10503a.f38386v;
        if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || c10521h == null) {
            m16580i0();
            return;
        }
        if (c10503a.mo2670E()) {
            m16590q0();
            return;
        }
        C10521h.a aVar = C10521h.a.ResourcesFailed;
        C10521h.a aVar2 = c10521h.f38417a;
        if (aVar2 == aVar) {
            m16590q0();
        } else if (aVar2 == C10521h.a.InitialLoadItemsFailed) {
            m16543G0();
        } else {
            m16580i0();
        }
    }

    /* JADX INFO: renamed from: C */
    default C12851a m16541C(UpdateLibraryEvent updateLibraryEvent) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null;
        m16538t0(updateLibraryEvent);
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState != MediaLibrary.MediaLibraryState.INITIALIZED) {
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS && m16538t0(updateLibraryEvent)) {
                Context context = getContext();
                if (context != null) {
                    context.getString(R.string.library_loading_songs);
                }
                String string = requireContext().getString(R.string.library_loading_songs);
                C19981l.m26524f(string, "getString(...)");
                return new C12851a(string, Float.valueOf(-1.0f), null);
            }
            int i10 = updateLibraryEvent.f38354a;
            if (i10 == -1) {
                String string2 = requireContext().getString(R.string.library_banner_update_not_connection);
                C19981l.m26524f(string2, "getString(...)");
                return new C12851a(string2, null, null);
            }
            if (i10 == 4) {
                String string3 = requireContext().getString(R.string.library_loading_validation_message);
                C19981l.m26524f(string3, "getString(...)");
                return new C12851a(string3, Float.valueOf(-1.0f), null);
            }
            if (i10 == 50) {
                String string4 = requireContext().getString(R.string.library_banner_update_sync_error);
                C19981l.m26524f(string4, "getString(...)");
                return new C12851a(string4, null, requireContext().getString(R.string.library_error_common_desc));
            }
            if (i10 != 11 && i10 != 12) {
                if (i10 == 21 || i10 == 22) {
                    C25289c c25289c = updateLibraryEvent instanceof C25289c ? (C25289c) updateLibraryEvent : null;
                    if (c25289c != null) {
                        float f10 = c25289c.f86767d;
                        float f11 = c25289c.f86768e;
                        float f12 = f11 > 0.0f ? (f10 * 100) / f11 : 0.0f;
                        String string5 = requireContext().getString(R.string.library_banner_update_downloading_playlist);
                        C19981l.m26524f(string5, "getString(...)");
                        return new C12851a(string5, Float.valueOf(f12), null);
                    }
                } else if (i10 != 30 && i10 != 31) {
                    switch (i10) {
                        case 60:
                            break;
                        case 61:
                        case 62:
                        case 63:
                            String string6 = requireContext().getString(R.string.library_banner_update_almost_done);
                            C19981l.m26524f(string6, "getString(...)");
                            return new C12851a(string6, Float.valueOf(-1.0f), null);
                        default:
                            String string7 = requireContext().getString(R.string.library_banner_update_downloading_playlist);
                            C19981l.m26524f(string7, "getString(...)");
                            return new C12851a(string7, Float.valueOf(-1.0f), null);
                    }
                }
            }
            String string8 = requireContext().getString(R.string.library_banner_update_downloading_playlist);
            C19981l.m26524f(string8, "getString(...)");
            return new C12851a(string8, Float.valueOf(-1.0f), null);
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    void mo16542F();

    /* JADX INFO: renamed from: G0 */
    default void m16543G0() {
        m16595x0();
        removeErrorPage();
        showLoader(false);
        InterfaceC4124r0 f45374a = getF45374a();
        if (f45374a != null) {
            C2460I.m3873a(f45374a, "recreating MediaLibrary instance in LibraryViewModel.refreshMediaLibraryInstance()");
        }
        mo16555Q(null);
        InterfaceC4124r0 f45375b = getF45375b();
        if (f45375b != null) {
            C2460I.m3873a(f45375b, "recreating MediaLibrary instance in LibraryViewModel.refreshMediaLibraryInstance()");
        }
        mo16554P0(null);
        InterfaceC4124r0 f45376c = getF45376c();
        if (f45376c != null) {
            C2460I.m3873a(f45376c, "recreating MediaLibrary instance in LibraryViewModel.refreshMediaLibraryInstance()");
        }
        mo16565W(null);
        C4101g.m6221c(C0911a.m1575g(getViewLifecycleOwner()), null, null, new C12845Q(this, null), 3);
    }

    /* JADX INFO: renamed from: H */
    default void m16544H(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f38354a;
        Objects.toString(updateLibraryEvent.f38355b);
        C12851a c12851aM16541C = m16541C(updateLibraryEvent);
        if (c12851aM16541C == null || !m16575d0(updateLibraryEvent)) {
            m16550M0(c12851aM16541C);
        }
    }

    /* JADX INFO: renamed from: H0 */
    InterfaceC4124r0 getF45376c();

    /* JADX INFO: renamed from: I */
    UpdateLibraryEvent getF45377d();

    /* JADX INFO: renamed from: I0 */
    default boolean m16547I0(MediaLibrary.MediaLibraryState state) {
        C19981l.m26525g(state, "state");
        switch (b.f45296a[state.ordinal()]) {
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

    /* JADX INFO: renamed from: K */
    default void m16548K(boolean z10) {
        m16568X0(SVMediaError.EnumC10513a.NoError, z10);
    }

    /* JADX INFO: renamed from: K0 */
    default void mo16549K0(int i10, String str, boolean z10) {
        Loader loaderMo16576e0 = mo16576e0();
        if (loaderMo16576e0 != null) {
            loaderMo16576e0.setVisibility(0);
        }
        Loader loaderMo16576e1 = mo16576e0();
        if (loaderMo16576e1 != null) {
            loaderMo16576e1.setIsIndeterminate(z10);
        }
        Loader loaderMo16576e2 = mo16576e0();
        if (loaderMo16576e2 != null) {
            loaderMo16576e2.setLoaderText(str);
        }
        Loader loaderMo16576e3 = mo16576e0();
        if (loaderMo16576e3 != null) {
            loaderMo16576e3.setProgress(i10);
        }
    }

    /* JADX INFO: renamed from: M0 */
    default void m16550M0(C12851a c12851a) {
        if (c12851a != null && !mo16563V()) {
            mo16542F();
        }
        getLibraryViewModel().notifyProgressBannerChanged(c12851a);
    }

    /* JADX INFO: renamed from: N */
    default C4059J0 m16551N(C9190x c9190x, C5017n c5017n) {
        return C12947Q0.m16664B(new C4894v(new C4855b0(getLibraryViewModel().getMediaLibraryInitializedFlow(), new C12785K(this, c5017n, null)), new C12786L(this, c5017n, null)), c9190x);
    }

    /* JADX INFO: renamed from: N0 */
    default boolean m16552N0() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return (mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).m15135q0() : -1L) <= 0;
    }

    /* JADX INFO: renamed from: O0 */
    default boolean m16553O0() {
        if (getPlaylistSession() == null) {
            return false;
        }
        m16566W0(false);
        return true;
    }

    /* JADX INFO: renamed from: P0 */
    void mo16554P0(InterfaceC4124r0 interfaceC4124r0);

    /* JADX INFO: renamed from: Q */
    void mo16555Q(InterfaceC4124r0 interfaceC4124r0);

    /* JADX INFO: renamed from: Q0 */
    void mo16556Q0();

    /* JADX INFO: renamed from: R0 */
    void mo16557R0(C4059J0 c4059j0);

    /* JADX INFO: renamed from: S */
    void mo16558S(UpdateLibraryEvent updateLibraryEvent);

    /* JADX INFO: renamed from: S0 */
    default String m16559S0(MediaLibrary.MediaLibraryState mediaLibraryState) {
        int i10 = b.f45296a[mediaLibraryState.ordinal()];
        if (i10 != 1 && i10 != 2) {
            switch (i10) {
                case 8:
                    String string = requireContext().getString(R.string.library_loading_validation_message);
                    C19981l.m26522d(string);
                    return string;
                case 9:
                    break;
                case 10:
                    mo16582k(null, null, null, true);
                    String string2 = requireContext().getString(R.string.library_loading_validation_message);
                    C19981l.m26522d(string2);
                    return string2;
                default:
                    String string3 = requireContext().getString(R.string.library_loading_validation_message);
                    C19981l.m26522d(string3);
                    return string3;
            }
        }
        String string4 = requireContext().getString(R.string.library_loading_songs);
        C19981l.m26522d(string4);
        return string4;
    }

    /* JADX INFO: renamed from: T */
    default String m16560T(boolean z10, boolean z11) {
        if (z10) {
            String string = requireContext().getString(R.string.playlist_edit_add_music);
            C19981l.m26522d(string);
            return string;
        }
        if (z11) {
            String string2 = requireContext().getString(R.string.downloaded_music);
            C19981l.m26522d(string2);
            return string2;
        }
        C4777a.f15977a.getClass();
        if (!C4777a.m7054h()) {
            return "";
        }
        String string3 = requireContext().getString(R.string.setting_library);
        C19981l.m26522d(string3);
        return string3;
    }

    /* JADX INFO: renamed from: T0 */
    default String m16561T0() {
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            context = AppleMusicApplication.C10541a.m15193a();
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        SVMediaError sVMediaError = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38375k : null;
        int i10 = R.string.library_error_dialog_confirmation;
        if (mediaLibraryM15114d0 == null || sVMediaError == null) {
            String string = context.getString(R.string.library_error_dialog_confirmation);
            C19981l.m26522d(string);
            return string;
        }
        Objects.toString(sVMediaError.code());
        SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
        if ((enumC10513aCode == null ? -1 : b.f45298c[enumC10513aCode.ordinal()]) == 1) {
            String string2 = context.getString(R.string.library_error_fresh_cloud_sync_title);
            C19981l.m26522d(string2);
            return string2;
        }
        if (m16552N0()) {
            i10 = R.string.library_error_description_check_internet_connectivy;
        }
        String string3 = context.getString(i10);
        C19981l.m26522d(string3);
        return string3;
    }

    /* JADX INFO: renamed from: U */
    default void m16562U() {
        m16539B(new UpdateLibraryEvent(50));
    }

    /* JADX INFO: renamed from: V */
    boolean mo16563V();

    /* JADX INFO: renamed from: V0 */
    default C12846S m16564V0() {
        return new C12846S(this);
    }

    /* JADX INFO: renamed from: W */
    void mo16565W(InterfaceC4124r0 interfaceC4124r0);

    /* JADX INFO: renamed from: W0 */
    default void m16566W0(boolean z10) {
        if (C10503a.m15114d0() == null || getPlaylistSession() == null) {
            return;
        }
        if (z10) {
            notifyActivityOfEvent(61);
        } else {
            notifyActivityOfEvent(62);
        }
    }

    /* JADX INFO: renamed from: X */
    default C4059J0 m16567X(C9190x c9190x, C0720v c0720v) {
        return C12947Q0.m16664B(new C4894v(new C4855b0(getLibraryViewModel().getMediaLibraryUpdateFlow(), new C12841M(this, c0720v, null)), new C12842N(this, null)), c9190x);
    }

    /* JADX INFO: renamed from: X0 */
    default void m16568X0(SVMediaError.EnumC10513a enumC10513a, boolean z10) {
        m16569Z(enumC10513a, z10);
    }

    /* JADX INFO: renamed from: Z */
    default void m16569Z(SVMediaError.EnumC10513a enumC10513a, boolean z10) {
        String strM3980a;
        String string;
        String string2;
        String string3;
        Objects.toString(enumC10513a);
        boolean z11 = false;
        setDisplayOfflineBanner(false);
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            context = AppleMusicApplication.C10541a.m15193a();
        }
        String str = null;
        if (enumC10513a == SVMediaError.EnumC10513a.DeviceOutOfMemory || enumC10513a == SVMediaError.EnumC10513a.ImportFileError) {
            strM3980a = C2495e.m3980a(context.getString(R.string.library_out_of_storage_message), " ", context.getString(R.string.download_out_of_storage_message_device));
            string = context.getString(R.string.library_not_initialized_button);
        } else {
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            int i10 = R.string.library_not_initialized_desc;
            if ((mediaLibraryM15114d0 != null && enumC10513a != SVMediaError.EnumC10513a.CloudServiceSessionNotInitialized && enumC10513a != SVMediaError.EnumC10513a.Unknown) || z10) {
                if (z10) {
                    if (canLoadContent()) {
                        string2 = context.getString(R.string.empty_downloads_error_title);
                        string3 = context.getString(R.string.empty_downloads_error_desc);
                    } else {
                        string2 = context.getString(R.string.library_error_title_no_connection);
                        string3 = context.getString(R.string.library_error_description_no_connection);
                    }
                } else if (enumC10513a == SVMediaError.EnumC10513a.CloudServiceSagaAddComputerError) {
                    MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                    Objects.toString(mediaLibraryM15114d1 != null ? ((C10503a) mediaLibraryM15114d1).f38372h : null);
                    string2 = context.getString(R.string.device_locked_title);
                    string3 = context.getString(R.string.device_locked_desc);
                } else {
                    strM3980a = m16552N0() ? C2495e.m3980a(context.getString(R.string.library_error_description_check_internet_connectivy), " ", context.getString(R.string.subscription_drm_error_body, Integer.valueOf(enumC10513a.m15147a()))) : C2495e.m3980a(context.getString(R.string.library_not_initialized_desc), " ", context.getString(R.string.subscription_drm_error_body, Integer.valueOf(enumC10513a.m15147a())));
                    string = context.getString(R.string.library_not_loaded_button);
                }
                str = string2;
                strM3980a = string3;
                string = null;
                mo16582k(str, strM3980a, string, z11);
            }
            if (m16552N0()) {
                i10 = R.string.library_error_description_check_internet_connectivy;
            }
            strM3980a = context.getString(i10);
            string = context.getString(R.string.library_not_loaded_button);
        }
        z11 = true;
        mo16582k(str, strM3980a, string, z11);
    }

    /* JADX INFO: renamed from: Z0 */
    default void m16570Z0() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if ((mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null) == MediaLibrary.MediaLibraryState.ERROR) {
            m16548K(false);
            return;
        }
        if (getF45375b() == null) {
            mo16554P0(m16551N(C0911a.m1575g(getViewLifecycleOwner()), new C5017n(this, 6)));
            return;
        }
        InterfaceC4124r0 f45375b = getF45375b();
        if (f45375b != null) {
            f45375b.mo6136z();
        }
    }

    /* JADX INFO: renamed from: a1 */
    default void m16571a1(SVMediaError.EnumC10513a errorCode) {
        C19981l.m26525g(errorCode, "errorCode");
        errorCode.toString();
        m16568X0(errorCode, false);
    }

    /* JADX INFO: renamed from: b0 */
    String mo16572b0();

    /* JADX INFO: renamed from: b1 */
    default void m16573b1(InterfaceC21222a<Unit> interfaceC21222a) {
        if (getF45374a() == null) {
            mo16555Q(m16589q(C0911a.m1575g(getViewLifecycleOwner()), interfaceC21222a));
        }
    }

    /* JADX INFO: renamed from: c */
    default String m16574c() {
        String string;
        UpdateLibraryEvent f45377d = getF45377d();
        if (f45377d != null) {
            StringBuilder sb2 = new StringBuilder("Error: ");
            int i10 = f45377d.f38354a;
            sb2.append(i10);
            C18088c.m24077d("LF_LoadingErr", sb2.toString(), true);
            Context context = getContext();
            if (context == null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                context = AppleMusicApplication.C10541a.m15193a();
            }
            if (i10 == 2) {
                string = context.getString(R.string.library_error_fresh_cloud_sync_title);
            } else if (i10 == 3) {
                string = context.getString(R.string.library_error_cloud_sync_title);
            } else if (i10 == 50) {
                string = m16561T0();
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
                                string = m16561T0();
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
        return m16561T0();
    }

    boolean canLoadContent();

    /* JADX INFO: renamed from: d0 */
    default boolean m16575d0(UpdateLibraryEvent updateLibraryEvent) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if ((mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null) != MediaLibrary.MediaLibraryState.INITIALIZED && getLibraryViewModel().getCurrentLibraryState() != LibraryState.DOWNLOADED_MUSIC) {
            if (getLibraryViewModel().getIgnoreAllLibraryImportUpdates()) {
                int i10 = updateLibraryEvent.f38354a;
                if (i10 == 50 || i10 == 51) {
                    return false;
                }
            } else {
                int i11 = updateLibraryEvent.f38354a;
                if (i11 != 0 && i11 != 1 && i11 != 2 && i11 != 3 && i11 != 10 && i11 != 60 && i11 != 101 && i11 != 19 && i11 != 20) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e0 */
    Loader mo16576e0();

    /* JADX INFO: renamed from: f */
    default void m16577f() {
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(LibraryState.NORMAL);
        C19981l.m26524f(stateGenerateState, "generateState(...)");
        libraryViewModel.notifyModeChanged(stateGenerateState);
    }

    /* JADX INFO: renamed from: f0 */
    default void m16578f0(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f38354a;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            mo16549K0(0, requireContext().getString(R.string.library_loading_validation_message), true);
            return;
        }
        if (i10 != 12) {
            if (i10 == 19) {
                C25288b c25288b = updateLibraryEvent instanceof C25288b ? (C25288b) updateLibraryEvent : null;
                if (c25288b != null) {
                    mo16549K0((int) c25288b.f86766d, requireContext().getString(R.string.library_organizing), false);
                    return;
                }
                return;
            }
            if (i10 == 50 || i10 == 51) {
                mo16582k(null, null, null, true);
                return;
            }
            switch (i10) {
                case 22:
                case 23:
                case 24:
                    break;
                default:
                    Objects.toString(updateLibraryEvent.f38355b);
                    break;
            }
            return;
        }
        mo16549K0(0, requireContext().getString(R.string.library_loading_import_message), true);
    }

    void finish();

    /* JADX INFO: renamed from: g0 */
    default void mo16579g0() {
        Loader loaderMo16576e0 = mo16576e0();
        if (loaderMo16576e0 != null) {
            loaderMo16576e0.setVisibility(8);
        }
    }

    Activity getActivity();

    Context getContext();

    LibraryViewModel getLibraryViewModel();

    InterfaceC2854a getPlaylistSession();

    InterfaceC9131C getViewLifecycleOwner();

    AbstractC9138H<InterfaceC9131C> getViewLifecycleOwnerLiveData();

    /* JADX INFO: renamed from: i0 */
    default void m16580i0() {
        m16595x0();
        removeErrorPage();
        showLoader(true);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        int i10 = 3;
        AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, new C0834k(this, i10), new C2742m1(this, i10));
    }

    /* JADX INFO: renamed from: j */
    default boolean m16581j() {
        Context context = getContext();
        BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
        if (baseActivity != null) {
            return baseActivity.m15639d0();
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    default void mo16582k(String str, String str2, String str3, boolean z10) {
        String str4;
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                Context context = getContext();
                if (context == null) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    context = AppleMusicApplication.C10541a.m15193a();
                }
                if (str == null) {
                    str = m16594u0();
                }
                String str5 = str;
                if (str2 == null) {
                    str2 = context.getString(R.string.empty_library_empty_desc);
                    C19981l.m26524f(str2, "getString(...)");
                }
                String str6 = str2;
                if (z10) {
                    if (str3 == null) {
                        str3 = context.getString(R.string.library_not_initialized_button);
                        C19981l.m26524f(str3, "getString(...)");
                    }
                    str4 = str3;
                } else {
                    str4 = null;
                }
                mo16579g0();
                setDisplayOfflineBanner(false);
                C11021s0 c11021s0 = new C11021s0(this, str5, str6, str4, 1);
                if (getViewLifecycleOwner().getLifecycle().mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
                    c11021s0.invoke();
                } else {
                    C4101g.m6221c(C0911a.m1575g(getViewLifecycleOwner()), null, null, new d(c11021s0, null), 3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    default void m16583l(boolean z10) {
        InterfaceC4124r0 interfaceC4124r0Mo16596y;
        getLibraryViewModel().isDownloadedMusicMode();
        getLibraryViewModel().isCommitingEditPinChanges();
        if (getLibraryViewModel().isCommitingEditPinChanges()) {
            return;
        }
        InterfaceC4124r0 interfaceC4124r0Mo16596y2 = mo16596y();
        if (interfaceC4124r0Mo16596y2 != null && interfaceC4124r0Mo16596y2.isActive() && (interfaceC4124r0Mo16596y = mo16596y()) != null) {
            interfaceC4124r0Mo16596y.mo6132a(null);
        }
        mo16557R0(C4101g.m6221c(C0911a.m1575g(getViewLifecycleOwner()), m16564V0(), null, new c(this, z10, null), 2));
    }

    /* JADX INFO: renamed from: m */
    InterfaceC4124r0 getF45375b();

    /* JADX INFO: renamed from: n */
    void mo16585n(UpdateLibraryEvent updateLibraryEvent);

    /* JADX INFO: renamed from: n0 */
    default boolean m16586n0(MenuItem menuItem, InterfaceC21233l<? super MenuItem, Boolean> interfaceC21233l) {
        if (m16581j()) {
            return interfaceC21233l.invoke(menuItem).booleanValue();
        }
        int itemId = menuItem.getItemId();
        if (itemId != 16908332) {
            if (itemId == R.id.menu_item_positive_option) {
                m16566W0(true);
                return true;
            }
            if (itemId != R.id.new_playlist) {
                return interfaceC21233l.invoke(menuItem).booleanValue();
            }
            Context context = getContext();
            if (context != null) {
                getLibraryViewModel().createNewPlaylist(context, -1L);
                return true;
            }
        } else if (!m16553O0()) {
            return interfaceC21233l.invoke(menuItem).booleanValue();
        }
        return true;
    }

    void notifyActivityOfEvent(int i10);

    /* JADX INFO: renamed from: o0 */
    default boolean m16587o0(InterfaceC21222a<Boolean> interfaceC21222a) {
        LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(getLibraryViewModel().getCurrentLibraryState());
        if (stateGenerateState.isLibrarySectionEditMode()) {
            LibraryViewModel.commitChangesToLibrarySections$default(getLibraryViewModel(), null, 1, null);
            m16577f();
            return true;
        }
        if (stateGenerateState.isLibraryPinsEditMode()) {
            getLibraryViewModel().updatePinItemNewPositions();
            m16577f();
            return true;
        }
        if (stateGenerateState.isAddMusicMode() && m16553O0()) {
            return true;
        }
        return interfaceC21222a.invoke().booleanValue();
    }

    /* JADX INFO: renamed from: p0 */
    InterfaceC4124r0 getF45374a();

    /* JADX INFO: renamed from: q */
    default C4059J0 m16589q(C9190x c9190x, InterfaceC21222a interfaceC21222a) {
        return C12947Q0.m16664B(new C4894v(getLibraryViewModel().getMediaLibraryCreationFlow(), new C12843O(interfaceC21222a, this, null)), c9190x);
    }

    /* JADX INFO: renamed from: q0 */
    default void m16590q0() {
        removeErrorPage();
        C4101g.m6221c(C0911a.m1575g(getViewLifecycleOwner()), null, null, new C12844P(this, null), 3);
    }

    /* JADX INFO: renamed from: r */
    default void m16591r() {
        m16539B(new UpdateLibraryEvent(-1));
    }

    void removeErrorPage();

    Context requireContext();

    void setDisplayOfflineBanner(boolean z10);

    void showLoader(boolean z10);

    void showResponseErrorPage(String str, String str2, String str3, InterfaceC21222a<Unit> interfaceC21222a);

    /* JADX INFO: renamed from: t */
    default String m16592t(C10521h c10521h) {
        Objects.toString(c10521h != null ? c10521h.f38417a : null);
        if (c10521h == null) {
            return "";
        }
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            context = AppleMusicApplication.C10541a.m15193a();
        }
        if (m16552N0()) {
            String string = context.getString(R.string.library_error_title_error_loading_library);
            C19981l.m26524f(string, "getString(...)");
            return string;
        }
        C10521h.a aVar = c10521h.f38417a;
        Objects.toString(aVar);
        int i10 = aVar == null ? -1 : b.f45297b[aVar.ordinal()];
        if (i10 == 1) {
            String string2 = context.getString(R.string.generic_error_message);
            C19981l.m26522d(string2);
            return string2;
        }
        if (i10 != 2) {
            return "";
        }
        String string3 = context.getString(R.string.generic_error_message);
        C19981l.m26522d(string3);
        return string3;
    }

    /* JADX INFO: renamed from: u */
    default void m16593u() {
        if ((canLoadContent() || !C1369o.m2323t()) && getF45376c() == null) {
            mo16565W(m16567X(C0911a.m1575g(getViewLifecycleOwner()), new C0720v(this, 3)));
        }
    }

    /* JADX INFO: renamed from: u0 */
    default String m16594u0() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        m16552N0();
        Objects.toString(mediaLibraryM15114d0);
        if (mediaLibraryM15114d0 != null) {
            return m16552N0() ? m16592t(((C10503a) mediaLibraryM15114d0).f38386v) : m16574c();
        }
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            context = AppleMusicApplication.C10541a.m15193a();
        }
        String string = context.getString(m16552N0() ? R.string.library_error_title_error_loading_library : R.string.library_error_cloud_sync_title);
        C19981l.m26522d(string);
        return string;
    }

    /* JADX INFO: renamed from: x0 */
    default void m16595x0() {
        m16539B(new UpdateLibraryEvent(31));
    }

    /* JADX INFO: renamed from: y */
    InterfaceC4124r0 mo16596y();
}
