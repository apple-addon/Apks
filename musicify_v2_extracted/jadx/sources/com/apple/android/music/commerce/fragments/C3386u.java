package com.apple.android.music.commerce.fragments;

import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.I0;
import com.apple.android.music.utils.StoreLoc;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.OffersFragment$onFamilySharingClicked$1", f = "OffersFragment.kt", l = {BR.negativeOptionDrawable}, m = "invokeSuspend")
public final class C3386u extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OffersFragment f40284b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3386u(OffersFragment offersFragment, Continuation<? super C3386u> continuation) {
        super(2, continuation);
        this.f40284b = offersFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3386u(this.f40284b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3386u) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40283a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f40283a = 1;
            obj = I0.l(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        StoreLoc storeLoc = (StoreLoc) obj;
        String valueByKey = storeLoc != null ? storeLoc.getValueByKey("FUSE.Subscription.FamilySharing.FamilySharingLink.Url") : null;
        OffersFragment offersFragment = this.f40284b;
        String str = offersFragment.f40102f;
        if (valueByKey != null && valueByKey.length() != 0) {
            offersFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(valueByKey)));
        }
        return Unit.f62964a;
    }
}
