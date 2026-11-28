package com.apple.android.music.settings.activity;

import androidx.lifecycle.K;
import kotlin.Metadata;
import kotlin.jvm.internal.InterfaceC5264h;
import p020ai.InterfaceC2826f;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0 implements K, InterfaceC5264h {
    private final /* synthetic */ l function;

    public AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0(l function) {
        kotlin.jvm.internal.l.g(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof K) && (obj instanceof InterfaceC5264h)) {
            return kotlin.jvm.internal.l.c(getFunctionDelegate(), ((InterfaceC5264h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final InterfaceC2826f<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.K
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
