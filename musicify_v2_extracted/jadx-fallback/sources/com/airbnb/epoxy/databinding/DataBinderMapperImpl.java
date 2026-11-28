package com.airbnb.epoxy.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.util.SparseIntArray f37471a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final android.util.SparseArray<java.lang.String> f37472a = null;

        static {
                android.util.SparseArray r0 = new android.util.SparseArray
                r1 = 1
                r0.<init>(r1)
                com.airbnb.epoxy.databinding.DataBinderMapperImpl.a.f37472a = r0
                r1 = 0
                java.lang.String r2 = "_all"
                r0.put(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.util.HashMap<java.lang.String, java.lang.Integer> f37473a = null;

        static {
                java.util.HashMap r0 = new java.util.HashMap
                r1 = 0
                r0.<init>(r1)
                com.airbnb.epoxy.databinding.DataBinderMapperImpl.b.f37473a = r0
                return
        }
    }

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r1 = 0
            r0.<init>(r1)
            com.airbnb.epoxy.databinding.DataBinderMapperImpl.f37471a = r0
            return
    }

    public DataBinderMapperImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.databinding.e
    public final java.util.List<androidx.databinding.e> collectDependencies() {
            r1 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r0 = 1
            r1.<init>(r0)
            androidx.databinding.library.baseAdapters.DataBinderMapperImpl r0 = new androidx.databinding.library.baseAdapters.DataBinderMapperImpl
            r0.<init>()
            r1.add(r0)
            return r1
    }

    @Override // androidx.databinding.e
    public final java.lang.String convertBrIdToString(int r1) {
            r0 = this;
            android.util.SparseArray<java.lang.String> r0 = com.airbnb.epoxy.databinding.DataBinderMapperImpl.a.f37472a
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // androidx.databinding.e
    public final androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.f r1, android.view.View r2, int r3) {
            r0 = this;
            android.util.SparseIntArray r0 = com.airbnb.epoxy.databinding.DataBinderMapperImpl.f37471a
            int r0 = r0.get(r3)
            if (r0 <= 0) goto L17
            java.lang.Object r0 = r2.getTag()
            if (r0 == 0) goto Lf
            goto L17
        Lf:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "view must have a tag"
            r0.<init>(r1)
            throw r0
        L17:
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.e
    public final androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.f r1, android.view.View[] r2, int r3) {
            r0 = this;
            r0 = 0
            if (r2 == 0) goto L21
            int r1 = r2.length
            if (r1 != 0) goto L7
            goto L21
        L7:
            android.util.SparseIntArray r1 = com.airbnb.epoxy.databinding.DataBinderMapperImpl.f37471a
            int r1 = r1.get(r3)
            if (r1 <= 0) goto L21
            r1 = 0
            r1 = r2[r1]
            java.lang.Object r1 = r1.getTag()
            if (r1 == 0) goto L19
            goto L21
        L19:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "view must have a tag"
            r0.<init>(r1)
            throw r0
        L21:
            return r0
    }

    @Override // androidx.databinding.e
    public final int getLayoutId(java.lang.String r2) {
            r1 = this;
            r1 = 0
            if (r2 != 0) goto L4
            return r1
        L4:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = com.airbnb.epoxy.databinding.DataBinderMapperImpl.b.f37473a
            java.lang.Object r2 = r0.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto Lf
            return r1
        Lf:
            int r1 = r2.intValue()
            return r1
    }
}
