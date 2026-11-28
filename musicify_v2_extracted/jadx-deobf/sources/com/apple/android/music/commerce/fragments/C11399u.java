package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.StoreLoc;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.OffersFragment$onFamilySharingClicked$1", m24904f = "OffersFragment.kt", m24905l = {C13449BR.negativeOptionDrawable}, m24906m = "invokeSuspend")
public final class C11399u extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41466a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OffersFragment f41467b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11399u(OffersFragment offersFragment, Continuation<? super C11399u> continuation) {
        super(2, continuation);
        this.f41467b = offersFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11399u(this.f41467b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11399u) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41466a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f41466a = 1;
            obj = C15500I0.m19347l(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        StoreLoc storeLoc = (StoreLoc) obj;
        String valueByKey = storeLoc != null ? storeLoc.getValueByKey("FUSE.Subscription.FamilySharing.FamilySharingLink.Url") : null;
        OffersFragment offersFragment = this.f41467b;
        String str = offersFragment.f41282f;
        if (valueByKey != null && valueByKey.length() != 0) {
            offersFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(valueByKey)));
        }
        return Unit.f64582a;
    }
}
