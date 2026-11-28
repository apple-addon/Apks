package com.airbnb.epoxy;

import android.os.Handler;
import androidx.recyclerview.widget.C9444m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10418e {

    /* JADX INFO: renamed from: a */
    public final ExecutorC10397O f38062a;

    /* JADX INFO: renamed from: b */
    public final C10451s f38063b;

    /* JADX INFO: renamed from: c */
    public final C10451s.a f38064c;

    /* JADX INFO: renamed from: e */
    public volatile ArrayList f38066e;

    /* JADX INFO: renamed from: d */
    public final b f38065d = new b();

    /* JADX INFO: renamed from: f */
    public volatile List<? extends AbstractC10469w<?>> f38067f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: com.airbnb.epoxy.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C9444m.b {

        /* JADX INFO: renamed from: a */
        public final ArrayList f38068a;

        /* JADX INFO: renamed from: b */
        public final C10430k f38069b;

        /* JADX INFO: renamed from: c */
        public final C10451s.a f38070c;

        public a(ArrayList arrayList, C10430k c10430k, C10451s.a aVar) {
            this.f38068a = arrayList;
            this.f38069b = c10430k;
            this.f38070c = aVar;
        }

        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: a */
        public final boolean mo8634a(int i10, int i11) {
            AbstractC10469w abstractC10469w = (AbstractC10469w) this.f38068a.get(i10);
            AbstractC10469w<?> abstractC10469w2 = this.f38069b.get(i11);
            this.f38070c.getClass();
            return abstractC10469w.equals(abstractC10469w2);
        }

        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: b */
        public final boolean mo8635b(int i10, int i11) {
            return this.f38070c.mo13736b((AbstractC10469w) this.f38068a.get(i10), this.f38069b.get(i11));
        }

        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: c */
        public final Object mo8636c(int i10, int i11) {
            AbstractC10469w abstractC10469w = (AbstractC10469w) this.f38068a.get(i10);
            this.f38069b.get(i11);
            this.f38070c.getClass();
            return new C10436n(abstractC10469w);
        }

        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: d */
        public final int mo8637d() {
            return this.f38069b.size();
        }

        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: e */
        public final int mo8638e() {
            return this.f38068a.size();
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public volatile int f38071a;

        /* JADX INFO: renamed from: b */
        public volatile int f38072b;
    }

    public C10418e(Handler handler, C10451s c10451s, C10451s.a aVar) {
        this.f38062a = new ExecutorC10397O(handler);
        this.f38063b = c10451s;
        this.f38064c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final synchronized boolean m14941a(ArrayList arrayList) {
        boolean z10;
        b bVar;
        b bVar2 = this.f38065d;
        synchronized (bVar2) {
            synchronized (bVar2) {
                z10 = bVar2.f38071a > bVar2.f38072b;
            }
            bVar = this.f38065d;
            synchronized (bVar) {
                int i10 = bVar.f38071a + 1;
                bVar.f38071a = i10;
            }
            m14942b(i10, arrayList);
        }
        bVar2.f38072b = bVar2.f38071a;
        bVar = this.f38065d;
        synchronized (bVar) {
            int i11 = bVar.f38071a + 1;
            bVar.f38071a = i11;
            m14942b(i11, arrayList);
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m14942b(int i10, ArrayList arrayList) {
        boolean z10;
        try {
            b bVar = this.f38065d;
            synchronized (bVar) {
                try {
                    z10 = bVar.f38071a == i10 && i10 > bVar.f38072b;
                    if (z10) {
                        bVar.f38072b = i10;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z10) {
                return false;
            }
            this.f38066e = arrayList;
            if (arrayList == null) {
                this.f38067f = Collections.EMPTY_LIST;
            } else {
                this.f38067f = Collections.unmodifiableList(arrayList);
            }
            return true;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
