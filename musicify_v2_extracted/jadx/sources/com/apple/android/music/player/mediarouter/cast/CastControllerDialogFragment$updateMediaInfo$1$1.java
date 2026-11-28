package com.apple.android.music.player.mediarouter.cast;

import Nj.G;
import android.net.Uri;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1", f = "CastControllerDialogFragment.kt", l = {}, m = "invokeSuspend")
public final class CastControllerDialogFragment$updateMediaInfo$1$1 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ ImageView $albumArtImageView;
    final /* synthetic */ y $metadata;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastControllerDialogFragment$updateMediaInfo$1$1(y yVar, ImageView imageView, Continuation<? super CastControllerDialogFragment$updateMediaInfo$1$1> continuation) {
        super(2, continuation);
        this.$metadata = yVar;
        this.$albumArtImageView = imageView;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CastControllerDialogFragment$updateMediaInfo$1$1(this.$metadata, this.$albumArtImageView, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((CastControllerDialogFragment$updateMediaInfo$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        Uri uri = this.$metadata.f87181n;
        if (uri != null) {
            p179i7.e.f(new i7.e.c(uri.toString(), this.$albumArtImageView, null));
        }
        return Unit.f62964a;
    }
}
