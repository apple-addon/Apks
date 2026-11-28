package com.apple.android.music.utils;

import android.net.Network;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4184y f51068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f51069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Network f51070c;

    public D(C4184y c4184y, String str, Network network) {
        this.f51068a = c4184y;
        this.f51069b = str;
        this.f51070c = network;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4184y c4184y = this.f51068a;
        c4184y.f51468f.removeCallbacks(this);
        Network network = this.f51070c;
        Objects.toString(network);
        String str = this.f51069b;
        if (network != null) {
            new Thread(new J6.g(network, str, c4184y, 1)).start();
            return;
        }
        if (str == null) {
            str = "";
        }
        String str2 = c4184y.f51478q;
        Mh.a aVar = new Mh.a(new H7.b(str, str2 != null ? str2 : ""));
        Id.j jVar = new Id.j(c4184y);
        com.apple.android.music.common.D0 d10 = new com.apple.android.music.common.D0();
        d10.f40435a = new G8.w(c4184y, 8);
        aVar.j(jVar, d10.a());
    }
}
