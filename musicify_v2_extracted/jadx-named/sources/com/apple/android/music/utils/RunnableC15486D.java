package com.apple.android.music.utils;

import android.net.Network;
import com.apple.android.music.common.C11497D0;
import java.util.Objects;
import p138G8.C1602w;
import p158H7.C1905b;
import p184Id.C2378j;
import p198J6.RunnableC2837g;
import p270Mh.C3747a;

/* JADX INFO: renamed from: com.apple.android.music.utils.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC15486D implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15597y f52446a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f52447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Network f52448c;

    public RunnableC15486D(C15597y c15597y, String str, Network network) {
        this.f52446a = c15597y;
        this.f52447b = str;
        this.f52448c = network;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15597y c15597y = this.f52446a;
        c15597y.f52851f.removeCallbacks(this);
        Network network = this.f52448c;
        Objects.toString(network);
        String str = this.f52447b;
        if (network != null) {
            new Thread(new RunnableC2837g(network, str, c15597y, 1)).start();
            return;
        }
        if (str == null) {
            str = "";
        }
        String str2 = c15597y.f52862q;
        C3747a c3747a = new C3747a(new C1905b(str, str2 != null ? str2 : ""));
        C2378j c2378j = new C2378j(c15597y);
        C11497D0 c11497d0 = new C11497D0();
        c11497d0.f41620a = new C1602w(c15597y, 8);
        c3747a.m32295j(c2378j, c11497d0.m15767a());
    }
}
