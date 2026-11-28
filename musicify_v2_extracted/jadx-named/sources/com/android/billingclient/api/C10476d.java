package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.EnumC17462m;
import p196J4.C2802w1;

/* JADX INFO: renamed from: com.android.billingclient.api.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10476d {

    /* JADX INFO: renamed from: a */
    public int f38263a;

    /* JADX INFO: renamed from: b */
    public int f38264b;

    /* JADX INFO: renamed from: c */
    public String f38265c;

    /* JADX INFO: renamed from: com.android.billingclient.api.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f38266a;

        /* JADX INFO: renamed from: b */
        public int f38267b;

        /* JADX INFO: renamed from: c */
        public String f38268c;

        /* JADX INFO: renamed from: a */
        public final C10476d m15038a() {
            C10476d c10476d = new C10476d();
            c10476d.f38263a = this.f38266a;
            c10476d.f38264b = this.f38267b;
            c10476d.f38265c = this.f38268c;
            return c10476d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m15037a() {
        a aVar = new a();
        aVar.f38267b = 0;
        aVar.f38268c = "";
        return aVar;
    }

    public final String toString() {
        int i10 = this.f38263a;
        int i11 = C17307C.f55387a;
        return C2802w1.m4655d("Response Code: ", EnumC17462m.m22115a(i10).toString(), ", Debug Message: ", this.f38265c);
    }
}
