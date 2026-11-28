package com.apple.android.music.library3;

import ai.C8541r;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library3.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$observeLibraryContent$2$1$2", m24904f = "LibraryComposeContentFragment.kt", m24905l = {1989}, m24906m = "invokeSuspend")
public final class C13044y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f46043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryComposeContentFragment f46044b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13044y(LibraryComposeContentFragment libraryComposeContentFragment, Continuation<? super C13044y> continuation) {
        super(2, continuation);
        this.f46044b = libraryComposeContentFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13044y(this.f46044b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13044y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f46043a;
        LibraryComposeContentFragment libraryComposeContentFragment = this.f46044b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (libraryComposeContentFragment.getContext() != null && libraryComposeContentFragment.isAdded()) {
                libraryComposeContentFragment.getLibraryViewModel().notifyLibraryLoaderDataChanged(new C12889G(false, 14));
                List<MediaEntity> value = libraryComposeContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue();
                if (value != null && value.isEmpty()) {
                    LibraryViewModel libraryViewModel = libraryComposeContentFragment.getLibraryViewModel();
                    this.f46043a = 1;
                    obj = libraryViewModel.isLibraryEmpty(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        if (!((Boolean) obj).booleanValue()) {
            libraryComposeContentFragment.m16571a1(SVMediaError.EnumC10513a.Unknown);
        }
        return Unit.f64582a;
    }
}
