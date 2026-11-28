package com.apple.android.music.library2;

import android.util.Pair;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.library2.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryMediaEntityViewController$playRepresentativeAlbumContent$1", f = "LibraryMediaEntityViewController.kt", l = {113}, m = "invokeSuspend")
public final class C3656n extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3655m f44279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Album f44280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3654l f44281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f44282e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3656n(C3655m c3655m, Album album, C3654l c3654l, BaseActivity baseActivity, Continuation continuation) {
        super(2, continuation);
        this.f44279b = c3655m;
        this.f44280c = album;
        this.f44281d = c3654l;
        this.f44282e = baseActivity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3656n(this.f44279b, this.f44280c, this.f44281d, this.f44282e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3656n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f44278a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            LibraryViewModel libraryViewModel = this.f44279b.f44271a0;
            this.f44278a = 1;
            obj = libraryViewModel.queryRepresentativeAlbumContent$app_fuseRelease(this.f44280c, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        C3654l c3654l = this.f44281d;
        if (collectionItemView == null) {
            c3654l.invoke(Boolean.FALSE);
        } else {
            com.apple.android.music.common.r.h0(collectionItemView);
            L0.t(collectionItemView, this.f44282e, false, null, new Pair[0]);
            c3654l.invoke(Boolean.TRUE);
        }
        return Unit.f62964a;
    }
}
