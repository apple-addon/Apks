package com.apple.android.music.commerce.activities;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.storeapi.model.Error;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11272j implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41185a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41186b;

    public /* synthetic */ C11272j(Object obj, int i10) {
        this.f41185a = i10;
        this.f41186b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f41186b;
        switch (this.f41185a) {
            case 0:
                Error error = (Error) obj;
                int i10 = StoreBaseActivity.f41152n0;
                StoreBaseActivity storeBaseActivity = (StoreBaseActivity) obj2;
                storeBaseActivity.toString();
                if (error != Error.Success) {
                    storeBaseActivity.mo15641f0();
                } else {
                    storeBaseActivity.mo15642g0(error);
                }
                break;
            default:
                Throwable throwable = (Throwable) obj;
                int i11 = GenericProfileFragment.f48895y;
                C19981l.m26525g(throwable, "throwable");
                ((GenericProfileFragment) obj2).onResponseError(throwable);
                break;
        }
    }
}
