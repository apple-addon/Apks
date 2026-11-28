package com.apple.android.music.common.actionsheet.lyrics;

import ai.C8541r;
import android.animation.AnimatorSet;
import com.apple.android.music.common.views.C12079G;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$startLyricLineAnimations$1$2", m24904f = "ShareLyricsActionSheetFragment.kt", m24905l = {1150}, m24906m = "invokeSuspend")
public final class C11711l extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnimatorSet f42280b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11711l(AnimatorSet animatorSet, Continuation<? super C11711l> continuation) {
        super(1, continuation);
        this.f42280b = animatorSet;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C11711l(this.f42280b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C11711l) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42279a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f42279a = 1;
            if (C12079G.m16142b(this.f42280b, false, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
