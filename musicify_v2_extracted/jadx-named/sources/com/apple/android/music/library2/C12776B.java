package com.apple.android.music.library2;

import ai.C8531h;
import ai.C8541r;
import android.util.Log;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.viewmodel.EnumC15620g;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p324P9.C4593e;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library2.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTabbedContentFragment$setupListeners$4", m24904f = "LibraryTabbedContentFragment.kt", m24905l = {C13449BR.navBarHeight}, m24906m = "invokeSuspend")
public final class C12776B extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f45277a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryTabbedContentFragment f45278b;

    /* JADX INFO: renamed from: com.apple.android.music.library2.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ LibraryTabbedContentFragment f45279a;

        /* JADX INFO: renamed from: com.apple.android.music.library2.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26169a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f45280a;

            static {
                int[] iArr = new int[EnumC15620g.values().length];
                try {
                    iArr[EnumC15620g.LIBRARY_EDIT_CATEGORIES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC15620g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f45280a = iArr;
            }
        }

        public a(LibraryTabbedContentFragment libraryTabbedContentFragment) {
            this.f45279a = libraryTabbedContentFragment;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            List<? extends LibrarySections> list;
            C4593e c4593e = (C4593e) obj;
            int i10 = LibraryTabbedContentFragment.f45366W;
            Objects.toString(c4593e.f15521a);
            int i11 = C26169a.f45280a[c4593e.f15521a.ordinal()];
            LibraryTabbedContentFragment libraryTabbedContentFragment = this.f45279a;
            if (i11 == 1) {
                LibraryViewModel.notifyModeChanged$default(libraryTabbedContentFragment.getLibraryViewModel(), true, false, false, false, 8, null);
            } else if (i11 != 2) {
                C4060K.m6151c(Log.d("LibraryTabbedContentFragment", "No handling event"));
            } else {
                int i12 = libraryTabbedContentFragment.f45372U;
                if (i12 != -1) {
                    C12782H c12782h = libraryTabbedContentFragment.f45380g;
                    LibrarySections librarySections = (c12782h == null || (list = c12782h.f45285l) == null) ? null : list.get(i12);
                    Objects.toString(librarySections);
                    if (librarySections == LibrarySections.PINS) {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        ((C11950t0) libraryTabbedContentFragment.f45373V.getValue()).mo15846s(0, null, new C12778D(AppleMusicApplication.C10541a.m15193a().getString(R.string.menu_new_playlist)));
                    } else {
                        LibraryViewModel.notifyModeChanged$default(libraryTabbedContentFragment.getLibraryViewModel(), true, false, false, false, 8, null);
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12776B(LibraryTabbedContentFragment libraryTabbedContentFragment, Continuation<? super C12776B> continuation) {
        super(2, continuation);
        this.f45278b = libraryTabbedContentFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12776B(this.f45278b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12776B) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f45277a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4594f.f15522a.getClass();
            C4873k0 c4873k0 = C4594f.f15530i;
            a aVar = new a(this.f45278b);
            this.f45277a = 1;
            if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
