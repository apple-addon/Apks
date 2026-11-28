package com.apple.android.music.common;

import android.os.Bundle;
import androidx.navigation.fragment.FragmentNavigator;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p298O4.C4350G;
import p298O4.C4390w;

/* JADX INFO: renamed from: com.apple.android.music.common.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11918k0 implements C4390w.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f42844a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainContentActivity f42845b;

    public C11918k0(String str, MainContentActivity mainContentActivity) {
        this.f42844a = str;
        this.f42845b = mainContentActivity;
    }

    @Override // p298O4.C4390w.b
    /* JADX INFO: renamed from: a */
    public final void mo5659a(C4390w controller, C4350G destination, Bundle bundle) {
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(destination, "destination");
        controller.m6723h(this);
        if (destination instanceof FragmentNavigator.C9267a) {
            String strM13111u = ((FragmentNavigator.C9267a) destination).m13111u();
            String str = this.f42844a;
            if (str == null || !str.equals("search")) {
                return;
            }
            if (C1708A.m2849F(strM13111u, "SearchActivityBaseFragment", false) || C1708A.m2849F(strM13111u, "Search2ResultsPagerFragment", false)) {
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                EnumC13331b.m16921t(this.f42845b, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BACK, "search", null, null, ClickEvent.ClickActionDetail.BACK.getActionDetail());
            }
        }
    }
}
