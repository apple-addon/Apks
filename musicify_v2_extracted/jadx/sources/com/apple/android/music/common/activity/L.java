package com.apple.android.music.common.activity;

import android.net.Uri;
import android.view.View;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.utils.c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Button f41227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f41228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlayerActivity f41229c;

    public L(PlayerActivity playerActivity, Button button, String str) {
        this.f41229c = playerActivity;
        this.f41227a = button;
        this.f41228b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Button button = this.f41227a;
        String string = button.getMetrics() != null ? button.getMetrics().toString() : null;
        if (string != null) {
            Event event = new Event(string);
            if (event.getEventData() != null && !event.getEventData().isEmpty()) {
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                N8.j.c().d(event);
            }
        }
        String str = this.f41228b;
        if (str != null) {
            Uri uri = Uri.parse(str);
            PlayerActivity playerActivity = this.f41229c;
            M9.s.a aVarA = c1.a(playerActivity, uri, false);
            if (M9.s.a(playerActivity, aVarA)) {
                return;
            }
            playerActivity.s0(aVarA.f12368b, 1001);
        }
    }
}
