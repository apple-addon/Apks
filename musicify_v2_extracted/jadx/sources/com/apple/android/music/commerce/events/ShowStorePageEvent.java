package com.apple.android.music.commerce.events;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ShowStorePageEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, String> f40044c;

    public ShowStorePageEvent() {
        this.f40042a = "welcome-carrier";
        this.f40043b = "banner";
    }

    public ShowStorePageEvent(HashMap map) {
        this.f40042a = "studentreverification";
        this.f40044c = map;
    }
}
