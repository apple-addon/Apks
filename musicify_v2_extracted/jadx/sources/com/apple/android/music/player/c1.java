package com.apple.android.music.player;

import android.content.DialogInterface;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f46349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f46350b;

    public c1(e1 e1Var, String str) {
        this.f46350b = e1Var;
        this.f46349a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        e1 e1Var = this.f46350b;
        if (e1Var.K() != null) {
            M9.p.a(e1Var.K(), R.id.settings_audio_quality);
        }
        HashMap map = new HashMap();
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        map.put("actionType", clickActionType.getActionName());
        map.put("targetId", "AudioQualitySettings");
        String targetName = ClickEvent.ClickTargetType.button.getTargetName();
        String actionName = clickActionType.getActionName();
        com.apple.android.music.metrics.b.y(e1Var.K(), "QualityDisclosureModal", "Audio Quality Disclosure", null, this.f46349a, new String[]{"AudioQualitySettings", "cancel"}, "AudioQualitySettings", targetName, actionName, map);
    }
}
