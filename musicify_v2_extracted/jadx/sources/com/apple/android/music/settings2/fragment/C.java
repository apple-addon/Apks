package com.apple.android.music.settings2.fragment;

import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.settings2.fragment.ListPreferenceFragment$PageContent$1$1$1$1$1$1$1$1", f = "ListPreferenceFragment.kt", l = {110}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListPreferenceFragment f49337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f49338c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(ListPreferenceFragment listPreferenceFragment, int i10, Continuation<? super C> continuation) {
        super(2, continuation);
        this.f49337b = listPreferenceFragment;
        this.f49338c = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f49337b, this.f49338c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f49336a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            ListPreferenceFragment listPreferenceFragment = this.f49337b;
            E0 settingsManager = ((SettingsViewModel) listPreferenceFragment.f49435a.getValue()).getSettingsManager();
            O2.e.a<Integer> aVarB = O2.h.b(listPreferenceFragment.f49439e);
            Integer num = new Integer(this.f49338c);
            this.f49336a = 1;
            if (settingsManager.g(aVarB, num, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
