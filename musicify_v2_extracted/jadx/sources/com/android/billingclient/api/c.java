package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.A;
import com.google.android.gms.internal.play_billing.D;
import com.google.android.gms.internal.play_billing.J;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0457c f37658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D f37659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f37660d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f37661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C0457c.a f37662b;

        public final c a() {
            D dY;
            boolean z10 = true;
            ArrayList arrayList = this.f37661a;
            if (arrayList == null || arrayList.isEmpty()) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            ArrayList arrayList2 = this.f37661a;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (((b) it.next()) == null) {
                        throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                    }
                }
            }
            c cVar = new c();
            cVar.f37657a = !((b) this.f37661a.get(0)).f37663a.f37679b.optString("packageName").isEmpty();
            C0457c.a aVar = this.f37662b;
            if (TextUtils.isEmpty(aVar.f37669a) && TextUtils.isEmpty(null)) {
                z10 = false;
            }
            boolean zIsEmpty = TextUtils.isEmpty(null);
            if (z10 && !zIsEmpty) {
                throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
            }
            if (!aVar.f37670b && !z10 && zIsEmpty) {
                throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
            }
            C0457c c0457c = new C0457c();
            c0457c.f37667a = aVar.f37669a;
            c0457c.f37668b = aVar.f37671c;
            cVar.f37658b = c0457c;
            cVar.f37660d = new ArrayList();
            ArrayList arrayList3 = this.f37661a;
            if (arrayList3 != null) {
                dY = D.y(arrayList3);
            } else {
                A a10 = D.f53943b;
                dY = J.f53966e;
            }
            cVar.f37659c = dY;
            return cVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f37663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f37664b;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public e f37665a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f37666b;
        }

        public /* synthetic */ b(a aVar) {
            this.f37663a = aVar.f37665a;
            this.f37664b = aVar.f37666b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0457c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f37667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37668b;

        /* JADX INFO: renamed from: com.android.billingclient.api.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f37669a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f37670b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f37671c;
        }
    }
}
