package com.android.billingclient.api;

import J4.C1480w1;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.EnumC4788m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37674c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f37677c;

        public final d a() {
            d dVar = new d();
            dVar.f37672a = this.f37675a;
            dVar.f37673b = this.f37676b;
            dVar.f37674c = this.f37677c;
            return dVar;
        }
    }

    public static a a() {
        a aVar = new a();
        aVar.f37676b = 0;
        aVar.f37677c = "";
        return aVar;
    }

    public final String toString() {
        int i10 = this.f37672a;
        int i11 = C.f53942a;
        return C1480w1.d("Response Code: ", EnumC4788m.a(i10).toString(), ", Debug Message: ", this.f37674c);
    }
}
