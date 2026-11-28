package com.apple.android.music.commerce.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ShowStorePageEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f40042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f40043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.lang.String> f40044c;

    public ShowStorePageEvent() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "welcome-carrier"
            r1.f40042a = r0
            java.lang.String r0 = "banner"
            r1.f40043b = r0
            return
    }

    public ShowStorePageEvent(java.util.HashMap r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "studentreverification"
            r1.f40042a = r0
            r1.f40044c = r2
            return
    }
}
