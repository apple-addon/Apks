package com.apple.android.music.common.activity;

import android.net.Uri;
import android.view.View;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.utils.c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class v implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Button f41332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f41333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f41334c;

    public v(BaseActivity baseActivity, Button button, String str) {
        this.f41334c = baseActivity;
        this.f41332a = button;
        this.f41333b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Button button = this.f41332a;
        String string = button.getMetrics() != null ? button.getMetrics().toString() : null;
        if (string != null) {
            Event event = new Event(string);
            if (event.getEventData() != null && !event.getEventData().isEmpty()) {
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                N8.j.c().d(event);
            }
        }
        String str = this.f41333b;
        if (str != null) {
            Uri uri = Uri.parse(str);
            BaseActivity baseActivity = this.f41334c;
            M9.s.a aVarA = c1.a(baseActivity, uri, false);
            if (M9.s.a(baseActivity, aVarA)) {
                return;
            }
            baseActivity.s0(aVarA.f12368b, 1001);
        }
    }
}
