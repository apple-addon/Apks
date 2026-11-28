package com.apple.android.music.library2;

import Qj.InterfaceC1833h;
import Qj.k0;
import android.util.Log;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.playback.BR;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTabbedContentFragment$setupListeners$4", f = "LibraryTabbedContentFragment.kt", l = {BR.navBarHeight}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryTabbedContentFragment f44052b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LibraryTabbedContentFragment f44053a;

        /* JADX INFO: renamed from: com.apple.android.music.library2.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0529a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f44054a;

            static {
                int[] iArr = new int[com.apple.android.music.viewmodel.g.values().length];
                try {
                    iArr[com.apple.android.music.viewmodel.g.LIBRARY_EDIT_CATEGORIES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.apple.android.music.viewmodel.g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f44054a = iArr;
            }
        }

        public a(LibraryTabbedContentFragment libraryTabbedContentFragment) {
            this.f44053a = libraryTabbedContentFragment;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            List<? extends LibrarySections> list;
            P9.e eVar = (P9.e) obj;
            int i10 = LibraryTabbedContentFragment.f44138W;
            Objects.toString(eVar.f15332a);
            int i11 = C0529a.f44054a[eVar.f15332a.ordinal()];
            LibraryTabbedContentFragment libraryTabbedContentFragment = this.f44053a;
            if (i11 == 1) {
                LibraryViewModel.notifyModeChanged$default(libraryTabbedContentFragment.getLibraryViewModel(), true, false, false, false, 8, null);
            } else if (i11 != 2) {
                Nj.K.c(Log.d("LibraryTabbedContentFragment", "No handling event"));
            } else {
                int i12 = libraryTabbedContentFragment.f44144U;
                if (i12 != -1) {
                    H h3 = libraryTabbedContentFragment.f44152g;
                    LibrarySections librarySections = (h3 == null || (list = h3.l) == null) ? null : list.get(i12);
                    Objects.toString(librarySections);
                    if (librarySections == LibrarySections.PINS) {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        ((C3492t0) libraryTabbedContentFragment.f44145V.getValue()).s(0, null, new D(AppleMusicApplication.a.a().getString(R.string.menu_new_playlist)));
                    } else {
                        LibraryViewModel.notifyModeChanged$default(libraryTabbedContentFragment.getLibraryViewModel(), true, false, false, false, 8, null);
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(LibraryTabbedContentFragment libraryTabbedContentFragment, Continuation<? super B> continuation) {
        super(2, continuation);
        this.f44052b = libraryTabbedContentFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B(this.f44052b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((B) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f44051a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            P9.f.f15333a.getClass();
            k0 k0Var = P9.f.f15341i;
            a aVar2 = new a(this.f44052b);
            this.f44051a = 1;
            if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }
}
