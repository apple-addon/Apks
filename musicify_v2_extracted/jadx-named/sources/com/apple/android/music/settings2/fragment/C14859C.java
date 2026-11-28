package com.apple.android.music.settings2.fragment;

import ai.C8541r;
import com.apple.android.music.settings2.model.SettingsViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p712ja.C19374E0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.ListPreferenceFragment$PageContent$1$1$1$1$1$1$1$1", m24904f = "ListPreferenceFragment.kt", m24905l = {110}, m24906m = "invokeSuspend")
public final class C14859C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f50705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ListPreferenceFragment f50706b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f50707c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14859C(ListPreferenceFragment listPreferenceFragment, int i10, Continuation<? super C14859C> continuation) {
        super(2, continuation);
        this.f50706b = listPreferenceFragment;
        this.f50707c = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C14859C(this.f50706b, this.f50707c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C14859C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f50705a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ListPreferenceFragment listPreferenceFragment = this.f50706b;
            C19374E0 settingsManager = ((SettingsViewModel) listPreferenceFragment.f50805a.getValue()).getSettingsManager();
            AbstractC4310e.a<Integer> aVarM6543b = C4313h.m6543b(listPreferenceFragment.f50809e);
            Integer num = new Integer(this.f50707c);
            this.f50705a = 1;
            if (settingsManager.m25682g(aVarM6543b, num, this) == enumC18475a) {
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
