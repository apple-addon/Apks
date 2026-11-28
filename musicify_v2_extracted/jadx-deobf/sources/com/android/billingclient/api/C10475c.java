package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.AbstractC17311D;
import com.google.android.gms.internal.play_billing.C17299A;
import com.google.android.gms.internal.play_billing.C17335J;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.android.billingclient.api.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10475c {

    /* JADX INFO: renamed from: a */
    public boolean f38248a;

    /* JADX INFO: renamed from: b */
    public c f38249b;

    /* JADX INFO: renamed from: c */
    public AbstractC17311D f38250c;

    /* JADX INFO: renamed from: d */
    public ArrayList f38251d;

    /* JADX INFO: renamed from: com.android.billingclient.api.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public ArrayList f38252a;

        /* JADX INFO: renamed from: b */
        public c.a f38253b;

        /* JADX INFO: renamed from: a */
        public final C10475c m15036a() {
            AbstractC17311D abstractC17311DM21801y;
            boolean z10 = true;
            ArrayList arrayList = this.f38252a;
            if (arrayList == null || arrayList.isEmpty()) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            ArrayList arrayList2 = this.f38252a;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (((b) it.next()) == null) {
                        throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                    }
                }
            }
            C10475c c10475c = new C10475c();
            c10475c.f38248a = !((b) this.f38252a.get(0)).f38254a.f38270b.optString("packageName").isEmpty();
            c.a aVar = this.f38253b;
            if (TextUtils.isEmpty(aVar.f38260a) && TextUtils.isEmpty(null)) {
                z10 = false;
            }
            boolean zIsEmpty = TextUtils.isEmpty(null);
            if (z10 && !zIsEmpty) {
                throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
            }
            if (!aVar.f38261b && !z10 && zIsEmpty) {
                throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
            }
            c cVar = new c();
            cVar.f38258a = aVar.f38260a;
            cVar.f38259b = aVar.f38262c;
            c10475c.f38249b = cVar;
            c10475c.f38251d = new ArrayList();
            ArrayList arrayList3 = this.f38252a;
            if (arrayList3 != null) {
                abstractC17311DM21801y = AbstractC17311D.m21801y(arrayList3);
            } else {
                C17299A c17299a = AbstractC17311D.f55388b;
                abstractC17311DM21801y = C17335J.f55411e;
            }
            c10475c.f38250c = abstractC17311DM21801y;
            return c10475c;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C10477e f38254a;

        /* JADX INFO: renamed from: b */
        public final String f38255b;

        /* JADX INFO: renamed from: com.android.billingclient.api.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a */
            public C10477e f38256a;

            /* JADX INFO: renamed from: b */
            public String f38257b;
        }

        public /* synthetic */ b(a aVar) {
            this.f38254a = aVar.f38256a;
            this.f38255b = aVar.f38257b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f38258a;

        /* JADX INFO: renamed from: b */
        public int f38259b;

        /* JADX INFO: renamed from: com.android.billingclient.api.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a */
            public String f38260a;

            /* JADX INFO: renamed from: b */
            public boolean f38261b;

            /* JADX INFO: renamed from: c */
            public int f38262c;
        }
    }
}
