package com.apple.android.music.common.activity;

import android.net.Uri;
import android.view.View;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.utils.C15548c1;
import p262M9.C3674s;
import p282N8.C3938j;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11766L implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Button f42419a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f42420b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlayerActivity f42421c;

    public ViewOnClickListenerC11766L(PlayerActivity playerActivity, Button button, String str) {
        this.f42421c = playerActivity;
        this.f42419a = button;
        this.f42420b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Button button = this.f42419a;
        String string = button.getMetrics() != null ? button.getMetrics().toString() : null;
        if (string != null) {
            Event event = new Event(string);
            if (event.getEventData() != null && !event.getEventData().isEmpty()) {
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                C3938j.m6044c().m6046d(event);
            }
        }
        String str = this.f42420b;
        if (str != null) {
            Uri uri = Uri.parse(str);
            PlayerActivity playerActivity = this.f42421c;
            C3674s.a aVarM19391a = C15548c1.m19391a(playerActivity, uri, false);
            if (C3674s.m5701a(playerActivity, aVarM19391a)) {
                return;
            }
            playerActivity.m15653s0(aVarM19391a.f12520b, 1001);
        }
    }
}
