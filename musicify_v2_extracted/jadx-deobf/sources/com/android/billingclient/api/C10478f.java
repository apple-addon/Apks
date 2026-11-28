package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.AbstractC17311D;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10478f {

    /* JADX INFO: renamed from: a */
    public final AbstractC17311D f38299a;

    /* JADX INFO: renamed from: com.android.billingclient.api.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public AbstractC17311D f38300a;

        /* JADX INFO: renamed from: a */
        public final C10478f m15040a() {
            if (this.f38300a != null) {
                return new C10478f(this);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        /* JADX INFO: renamed from: b */
        public final void m15041b(List list) {
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (!"play_pass_subs".equals(bVar.f38302b)) {
                    hashSet.add(bVar.f38302b);
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f38300a = AbstractC17311D.m21801y(list);
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f38301a;

        /* JADX INFO: renamed from: b */
        public final String f38302b;

        /* JADX INFO: renamed from: com.android.billingclient.api.f$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a */
            public String f38303a;

            /* JADX INFO: renamed from: b */
            public String f38304b;

            /* JADX INFO: renamed from: a */
            public final b m15042a() {
                String str = this.f38304b;
                if ("first_party".equals(str)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f38303a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (str != null) {
                    return new b(this);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }
        }

        public /* synthetic */ b(a aVar) {
            this.f38301a = aVar.f38303a;
            this.f38302b = aVar.f38304b;
        }
    }

    public /* synthetic */ C10478f(a aVar) {
        this.f38299a = aVar.f38300a;
    }
}
