package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p343Q7.C4755n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$addUpsellBanner$1", m24904f = "AlbumFragment.kt", m24905l = {752}, m24906m = "invokeSuspend")
public final class C10999l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f40390a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AlbumFragment f40391b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10999l(AlbumFragment albumFragment, Continuation<? super C10999l> continuation) {
        super(2, continuation);
        this.f40391b = albumFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10999l(this.f40391b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10999l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f40390a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4755n.a aVar = C4755n.f15926a;
            this.f40390a = 1;
            obj = aVar.m7040b(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        String str = (String) obj;
        AlbumFragment albumFragment = this.f40391b;
        if (str != null) {
            View view = albumFragment.getView();
            Toolbar toolbar = view != null ? (Toolbar) view.findViewById(R.id.toolbar_actionbar) : null;
            if (toolbar != null) {
                toolbar.setNavigationIcon(R.drawable.ic_dialog_close_dark);
            }
        }
        int i11 = AlbumFragment.f39787a0;
        albumFragment.m15451w1().setUpsellBannerTitle(str);
        AlbumPageController albumPageController = albumFragment.f39806h;
        if (albumPageController != null) {
            albumPageController.setUpsellBannerTitle(str);
            return Unit.f64582a;
        }
        C19981l.m26531m("albumPageController");
        throw null;
    }
}
