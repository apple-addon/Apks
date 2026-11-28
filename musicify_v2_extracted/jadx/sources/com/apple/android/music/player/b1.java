package com.apple.android.music.player;

import android.content.DialogInterface;
import com.apple.android.music.figarometrics.events.ClickEvent;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f46339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f46340b;

    public b1(e1 e1Var, String str) {
        this.f46340b = e1Var;
        this.f46339a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        HashMap map = new HashMap();
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        map.put("actionType", clickActionType.getActionName());
        map.put("targetId", "cancel");
        String targetName = ClickEvent.ClickTargetType.button.getTargetName();
        String actionName = clickActionType.getActionName();
        com.apple.android.music.metrics.b.y(this.f46340b.K(), "QualityDisclosureModal", "Audio Quality Disclosure", null, this.f46339a, new String[]{"AudioQualitySettings", "cancel"}, "cancel", targetName, actionName, map);
    }
}
