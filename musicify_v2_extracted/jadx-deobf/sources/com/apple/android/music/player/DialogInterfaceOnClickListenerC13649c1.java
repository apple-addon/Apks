package com.apple.android.music.player;

import android.content.DialogInterface;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import java.util.HashMap;
import p262M9.C3671p;

/* JADX INFO: renamed from: com.apple.android.music.player.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC13649c1 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f47620a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13655e1 f47621b;

    public DialogInterfaceOnClickListenerC13649c1(C13655e1 c13655e1, String str) {
        this.f47621b = c13655e1;
        this.f47620a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        C13655e1 c13655e1 = this.f47621b;
        if (c13655e1.m16067K() != null) {
            C3671p.m5684a(c13655e1.m16067K(), R.id.settings_audio_quality);
        }
        HashMap map = new HashMap();
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        map.put("actionType", clickActionType.getActionName());
        map.put("targetId", "AudioQualitySettings");
        String targetName = ClickEvent.ClickTargetType.button.getTargetName();
        String actionName = clickActionType.getActionName();
        EnumC13331b.m16926y(c13655e1.m16067K(), "QualityDisclosureModal", "Audio Quality Disclosure", null, this.f47620a, new String[]{"AudioQualitySettings", "cancel"}, "AudioQualitySettings", targetName, actionName, map);
    }
}
