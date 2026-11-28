package com.airbnb.epoxy;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3228e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f37474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3241s f37475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3241s.a f37476c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile ArrayList f37478e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f37477d = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile List<? extends AbstractC3245w<?>> f37479f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: com.airbnb.epoxy.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.recyclerview.widget.m.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f37480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C3234k f37481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C3241s.a f37482c;

        public a(ArrayList arrayList, C3234k c3234k, C3241s.a aVar) {
            this.f37480a = arrayList;
            this.f37481b = c3234k;
            this.f37482c = aVar;
        }

        @Override // androidx.recyclerview.widget.m.b
        public final boolean a(int i10, int i11) {
            AbstractC3245w abstractC3245w = (AbstractC3245w) this.f37480a.get(i10);
            AbstractC3245w<?> abstractC3245w2 = this.f37481b.get(i11);
            this.f37482c.getClass();
            return abstractC3245w.equals(abstractC3245w2);
        }

        @Override // androidx.recyclerview.widget.m.b
        public final boolean b(int i10, int i11) {
            return this.f37482c.b((AbstractC3245w) this.f37480a.get(i10), this.f37481b.get(i11));
        }

        @Override // androidx.recyclerview.widget.m.b
        public final Object c(int i10, int i11) {
            AbstractC3245w abstractC3245w = (AbstractC3245w) this.f37480a.get(i10);
            this.f37481b.get(i11);
            this.f37482c.getClass();
            return new C3237n(abstractC3245w);
        }

        @Override // androidx.recyclerview.widget.m.b
        public final int d() {
            return this.f37481b.size();
        }

        @Override // androidx.recyclerview.widget.m.b
        public final int e() {
            return this.f37480a.size();
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile int f37483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile int f37484b;
    }

    public C3228e(Handler handler, C3241s c3241s, C3241s.a aVar) {
        this.f37474a = new O(handler);
        this.f37475b = c3241s;
        this.f37476c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized boolean a(ArrayList arrayList) {
        boolean z10;
        b bVar;
        b bVar2 = this.f37477d;
        synchronized (bVar2) {
            synchronized (bVar2) {
                z10 = bVar2.f37483a > bVar2.f37484b;
            }
            bVar = this.f37477d;
            synchronized (bVar) {
                int i10 = bVar.f37483a + 1;
                bVar.f37483a = i10;
            }
            b(i10, arrayList);
        }
        bVar2.f37484b = bVar2.f37483a;
        bVar = this.f37477d;
        synchronized (bVar) {
            int i11 = bVar.f37483a + 1;
            bVar.f37483a = i11;
            b(i11, arrayList);
        }
        return z10;
    }

    public final synchronized boolean b(int i10, ArrayList arrayList) {
        boolean z10;
        try {
            b bVar = this.f37477d;
            synchronized (bVar) {
                try {
                    z10 = bVar.f37483a == i10 && i10 > bVar.f37484b;
                    if (z10) {
                        bVar.f37484b = i10;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z10) {
                return false;
            }
            this.f37478e = arrayList;
            if (arrayList == null) {
                this.f37479f = Collections.EMPTY_LIST;
            } else {
                this.f37479f = Collections.unmodifiableList(arrayList);
            }
            return true;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
