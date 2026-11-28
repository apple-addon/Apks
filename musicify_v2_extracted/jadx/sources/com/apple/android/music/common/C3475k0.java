package com.apple.android.music.common;

import O4.C1812w;
import android.os.Bundle;
import androidx.navigation.fragment.FragmentNavigator;
import com.apple.android.music.figarometrics.events.ClickEvent;

/* JADX INFO: renamed from: com.apple.android.music.common.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3475k0 implements C1812w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f41651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainContentActivity f41652b;

    public C3475k0(String str, MainContentActivity mainContentActivity) {
        this.f41651a = str;
        this.f41652b = mainContentActivity;
    }

    @Override // O4.C1812w.b
    public final void a(C1812w controller, O4.G destination, Bundle bundle) {
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(destination, "destination");
        controller.h(this);
        if (destination instanceof FragmentNavigator.a) {
            String strU = ((FragmentNavigator.a) destination).u();
            String str = this.f41651a;
            if (str == null || !str.equals("search")) {
                return;
            }
            if (Gj.A.F(strU, "SearchActivityBaseFragment", false) || Gj.A.F(strU, "Search2ResultsPagerFragment", false)) {
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.b.t(this.f41652b, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BACK, "search", null, null, ClickEvent.ClickActionDetail.BACK.getActionDetail());
            }
        }
    }
}
