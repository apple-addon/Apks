package com.apple.android.music.player;

import android.content.DialogInterface;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import java.util.HashMap;

/* JADX INFO: renamed from: com.apple.android.music.player.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC13646b1 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f47610a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13655e1 f47611b;

    public DialogInterfaceOnClickListenerC13646b1(C13655e1 c13655e1, String str) {
        this.f47611b = c13655e1;
        this.f47610a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        HashMap map = new HashMap();
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        map.put("actionType", clickActionType.getActionName());
        map.put("targetId", "cancel");
        String targetName = ClickEvent.ClickTargetType.button.getTargetName();
        String actionName = clickActionType.getActionName();
        EnumC13331b.m16926y(this.f47611b.m16067K(), "QualityDisclosureModal", "Audio Quality Disclosure", null, this.f47610a, new String[]{"AudioQualitySettings", "cancel"}, "cancel", targetName, actionName, map);
    }
}
