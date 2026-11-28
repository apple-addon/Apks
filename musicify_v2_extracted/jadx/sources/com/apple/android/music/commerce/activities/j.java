package com.apple.android.music.commerce.activities;

import androidx.lifecycle.K;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.storeapi.model.Error;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40006b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f40005a = i10;
        this.f40006b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40006b;
        switch (this.f40005a) {
            case 0:
                Error error = (Error) obj;
                int i10 = StoreBaseActivity.f39972n0;
                StoreBaseActivity storeBaseActivity = (StoreBaseActivity) obj2;
                storeBaseActivity.toString();
                if (error != Error.Success) {
                    storeBaseActivity.f0();
                } else {
                    storeBaseActivity.g0(error);
                }
                break;
            default:
                Throwable throwable = (Throwable) obj;
                int i11 = GenericProfileFragment.f47608y;
                kotlin.jvm.internal.l.g(throwable, "throwable");
                ((GenericProfileFragment) obj2).onResponseError(throwable);
                break;
        }
    }
}
