package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.D;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f37708a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D f37709a;

        public final f a() {
            if (this.f37709a != null) {
                return new f(this);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        public final void b(List list) {
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (!"play_pass_subs".equals(bVar.f37711b)) {
                    hashSet.add(bVar.f37711b);
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f37709a = D.y(list);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f37711b;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f37712a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f37713b;

            public final b a() {
                String str = this.f37713b;
                if ("first_party".equals(str)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f37712a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (str != null) {
                    return new b(this);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }
        }

        public /* synthetic */ b(a aVar) {
            this.f37710a = aVar.f37712a;
            this.f37711b = aVar.f37713b;
        }
    }

    public /* synthetic */ f(a aVar) {
        this.f37708a = aVar.f37709a;
    }
}
