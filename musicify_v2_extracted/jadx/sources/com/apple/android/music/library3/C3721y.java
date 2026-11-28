package com.apple.android.music.library3;

import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.library3.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$observeLibraryContent$2$1$2", f = "LibraryComposeContentFragment.kt", l = {1989}, m = "invokeSuspend")
public final class C3721y extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44813b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3721y(LibraryComposeContentFragment libraryComposeContentFragment, Continuation<? super C3721y> continuation) {
        super(2, continuation);
        this.f44813b = libraryComposeContentFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3721y(this.f44813b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3721y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f44812a;
        LibraryComposeContentFragment libraryComposeContentFragment = this.f44813b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            if (libraryComposeContentFragment.getContext() != null && libraryComposeContentFragment.isAdded()) {
                libraryComposeContentFragment.getLibraryViewModel().notifyLibraryLoaderDataChanged(new G(false, 14));
                List<MediaEntity> value = libraryComposeContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue();
                if (value != null && value.isEmpty()) {
                    LibraryViewModel libraryViewModel = libraryComposeContentFragment.getLibraryViewModel();
                    this.f44812a = 1;
                    obj = libraryViewModel.isLibraryEmpty(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            libraryComposeContentFragment.a1(SVMediaError.a.Unknown);
        }
        return Unit.f62964a;
    }
}
