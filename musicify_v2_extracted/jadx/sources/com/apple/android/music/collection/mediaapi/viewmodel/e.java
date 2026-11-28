package com.apple.android.music.collection.mediaapi.viewmodel;

import Nj.G;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.P0;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$loadDataFromRepo$4$1$1", f = "AlbumViewModel.kt", l = {BR.queueItem}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlbumViewModel f39619c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(List<? extends MediaEntity> list, AlbumViewModel albumViewModel, Continuation<? super e> continuation) {
        super(2, continuation);
        this.f39618b = list;
        this.f39619c = albumViewModel;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.f39618b, this.f39619c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f39617a;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                String unused = AlbumViewModel.TAG;
                this.f39618b.size();
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    return Unit.f62964a;
                }
                Album data = this.f39619c.getData();
                p522zh.m<SVMediaError> mVarU0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).u0(M6.d.a(data != null ? MediaEntity.toCollectionItemView$default(data, null, 1, null) : null));
                this.f39617a = 1;
                obj = P0.a(mVarU0, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.d(obj);
        } catch (Exception e10) {
            String unused2 = AlbumViewModel.TAG;
            e10.getMessage();
        }
        return Unit.f62964a;
    }
}
