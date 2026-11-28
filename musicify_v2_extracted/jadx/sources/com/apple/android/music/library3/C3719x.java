package com.apple.android.music.library3;

import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.library3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$observeLibraryContent$2$1$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
public final class C3719x extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f44806b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3719x(LibraryComposeContentFragment libraryComposeContentFragment, Throwable th2, Continuation<? super C3719x> continuation) {
        super(2, continuation);
        this.f44805a = libraryComposeContentFragment;
        this.f44806b = th2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3719x(this.f44805a, this.f44806b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3719x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        LibraryComposeContentFragment libraryComposeContentFragment = this.f44805a;
        libraryComposeContentFragment.getClass();
        List<MediaEntity> value = libraryComposeContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue();
        if (value != null && value.isEmpty()) {
            libraryComposeContentFragment.a1(SVMediaError.a.Unknown);
        }
        return Unit.f62964a;
    }
}
