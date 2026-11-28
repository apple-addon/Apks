package com.apple.android.music.commerce.events;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ShowStorePageEvent {

    /* JADX INFO: renamed from: a */
    public final String f41222a;

    /* JADX INFO: renamed from: b */
    public final String f41223b;

    /* JADX INFO: renamed from: c */
    public final HashMap<String, String> f41224c;

    public ShowStorePageEvent() {
        this.f41222a = "welcome-carrier";
        this.f41223b = "banner";
    }

    public ShowStorePageEvent(HashMap map) {
        this.f41222a = "studentreverification";
        this.f41224c = map;
    }
}
