package W;

import J3.C1340h;
import W.C2640f0.a;
import android.os.Trace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6979i1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f24369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p252m1.M0 f24370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G0 f24371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24372d = true;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements C2640f0.b, E0, C2640f0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ad.c f24374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I0 f24375c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p308oi.l<C2640f0.c, Unit> f24376d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public O1.a f24377e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public m1.M0.b f24378f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public m1.M0.a f24379g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f24380h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f24381i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f24382j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Object f24383k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public C0254a f24384m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f24385n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f24386o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f24387p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f24388q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f24389r;

        /* JADX INFO: renamed from: W.D0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0254a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List<C2640f0> f24391a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List<E0>[] f24392b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f24393c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f24394d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f24395e;

            public C0254a(List<C2640f0> list) {
                this.f24391a = list;
                this.f24392b = new List[list.size()];
                if (list.isEmpty()) {
                    R.d.a("NestedPrefetchController shouldn't be created with no states");
                }
            }
        }

        public a() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i10, Ad.c cVar, I0 i11, p308oi.l<? super C2640f0.c, Unit> lVar) {
            this.f24373a = i10;
            this.f24374b = cVar;
            this.f24375c = i11;
            this.f24376d = lVar;
            this.f24388q = Hj.e.a();
        }

        @Override // W.C2640f0.c
        public final long a(int i10) {
            m1.M0.b bVar = this.f24378f;
            if (bVar != null) {
                return bVar.a(i10);
            }
            return 0L;
        }

        @Override // W.C2640f0.c
        public final int b() {
            m1.M0.b bVar = this.f24378f;
            if (bVar != null) {
                return bVar.b();
            }
            return 0;
        }

        @Override // W.C2640f0.b
        public final void c() {
            this.f24385n = true;
        }

        @Override // W.C2640f0.b
        public final void cancel() {
            if (this.f24381i) {
                return;
            }
            this.f24381i = true;
            e();
        }

        @Override // W.E0
        public final boolean d(F0 f10) {
            boolean zF;
            if (!D0.this.f24372d) {
                return false;
            }
            if (this.f24385n) {
                Trace.beginSection("compose:lazy:prefetch:execute:urgent");
                try {
                    zF = f(f10);
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            } else {
                zF = f(f10);
            }
            Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
            return zF;
        }

        public final void e() {
            m1.M0.a aVar = this.f24379g;
            if (aVar != null) {
                aVar.cancel();
            }
            this.f24379g = null;
            m1.M0.b bVar = this.f24378f;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f24378f = null;
            this.f24384m = null;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x01c5 A[Catch: all -> 0x01dd, LOOP:2: B:89:0x0198->B:103:0x01c5, LOOP_END, TRY_ENTER, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:115:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:119:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:122:0x01ff  */
        /* JADX WARN: Code duplicated, block: B:126:0x020d  */
        /* JADX WARN: Code duplicated, block: B:130:0x022d  */
        /* JADX WARN: Code duplicated, block: B:137:0x023d  */
        /* JADX WARN: Code duplicated, block: B:142:0x0253 A[LOOP:3: B:141:0x0251->B:142:0x0253, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:144:0x0263  */
        /* JADX WARN: Code duplicated, block: B:147:0x0269  */
        /* JADX WARN: Code duplicated, block: B:148:0x026b  */
        /* JADX WARN: Code duplicated, block: B:151:0x027a A[LOOP:4: B:150:0x0278->B:151:0x027a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:153:0x028a  */
        /* JADX WARN: Code duplicated, block: B:155:0x028d  */
        /* JADX WARN: Code duplicated, block: B:172:0x0169 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:173:0x01c1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:60:0x010f  */
        /* JADX WARN: Code duplicated, block: B:62:0x0113  */
        /* JADX WARN: Code duplicated, block: B:65:0x0125  */
        /* JADX WARN: Code duplicated, block: B:67:0x012b  */
        /* JADX WARN: Code duplicated, block: B:71:0x013f A[Catch: all -> 0x01e2, LOOP:0: B:70:0x013d->B:71:0x013f, LOOP_END, TryCatch #1 {all -> 0x01e2, blocks: (B:69:0x0135, B:71:0x013f, B:72:0x0149), top: B:161:0x0135 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x015b A[Catch: all -> 0x01dd, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0161 A[Catch: all -> 0x01dd, TRY_LEAVE, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x016d A[Catch: all -> 0x01dd, TRY_ENTER, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0179 A[Catch: all -> 0x01dd, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x017c A[Catch: all -> 0x01dd, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x01a0 A[Catch: all -> 0x01dd, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x01aa A[Catch: all -> 0x01dd, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x01ae A[Catch: all -> 0x01dd, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:98:0x01b5 A[Catch: all -> 0x01dd, TryCatch #4 {all -> 0x01dd, blocks: (B:74:0x0153, B:76:0x015b, B:78:0x0161, B:83:0x016d, B:85:0x0179, B:87:0x018f, B:86:0x017c, B:88:0x0191, B:89:0x0198, B:91:0x01a0, B:93:0x01aa, B:95:0x01ae, B:98:0x01b5, B:99:0x01b7, B:103:0x01c5, B:104:0x01cb, B:105:0x01d7), top: B:167:0x0153 }] */
        public final boolean f(F0 f10) {
            C0254a c0254a;
            C0254a c0254a2;
            C0254a c0254a3;
            List<C2640f0> list;
            int size;
            int iMin;
            int i10;
            int i11;
            int i12;
            int size2;
            int iMin2;
            int i13;
            O1.a aVar;
            p308oi.l<C2640f0.c, Unit> lVar;
            C0254a c0254a4;
            int i14;
            boolean z10;
            List<E0>[] listArr;
            int i15;
            List<C2640f0> list2;
            int size3;
            int i16;
            List<E0> list3;
            E0 e10;
            a aVar2;
            C2640f0 c2640f0;
            p308oi.l<? super A0, Unit> lVar2;
            List<E0> list4;
            int i17 = this.f24373a;
            long j10 = i17;
            Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
            L l = (L) D0.this.f24369a.f24403b.invoke();
            if (!this.f24381i) {
                int itemCount = l.getItemCount();
                if (i17 >= 0 && i17 < itemCount) {
                    Object objF = l.f(i17);
                    Object obj = this.f24383k;
                    if (obj != null && !objF.equals(obj)) {
                        e();
                        return false;
                    }
                    Object objD = l.d(i17);
                    Ad.c cVar = this.f24374b;
                    C2631b c2631b = (C2631b) cVar.f429d;
                    if (cVar.f428c != objD || c2631b == null) {
                        F.K k10 = (F.K) cVar.f427b;
                        Object objD2 = k10.d(objD);
                        if (objD2 == null) {
                            objD2 = new C2631b();
                            k10.m(objD, objD2);
                        }
                        c2631b = (C2631b) objD2;
                        cVar.f428c = objD;
                        cVar.f429d = c2631b;
                    }
                    g();
                    long jA = f10.a();
                    this.f24386o = jA;
                    this.f24388q = Hj.e.a();
                    this.f24387p = 0L;
                    Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
                    if (!g()) {
                        if (k(this.f24386o, c2631b.f24463a + c2631b.f24464b)) {
                            Trace.beginSection("compose:lazy:prefetch:compose");
                            try {
                                i(objF, objD, c2631b);
                                Unit unit = Unit.f62964a;
                                Trace.endSection();
                            } catch (Throwable th2) {
                                Trace.endSection();
                                throw th2;
                            }
                        }
                        if (g()) {
                        }
                        return true;
                    }
                    if (this.f24379g == null) {
                        if (this.l) {
                            c0254a = this.f24384m;
                            if (c0254a != null) {
                                i14 = c2631b.f24467e;
                                z10 = this.f24385n;
                                listArr = c0254a.f24392b;
                                i15 = c0254a.f24393c;
                                list2 = c0254a.f24391a;
                                if (i15 < list2.size()) {
                                    if (a.this.f24381i) {
                                        R.d.c("Should not execute nested prefetch on canceled request");
                                    }
                                    Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                                    try {
                                        size3 = list2.size();
                                        for (i16 = 0; i16 < size3; i16++) {
                                            list2.get(i16).f24497e = i14;
                                        }
                                        Unit unit2 = Unit.f62964a;
                                        Trace.endSection();
                                        Trace.beginSection("compose:lazy:prefetch:nested");
                                        while (c0254a.f24393c < list2.size()) {
                                            try {
                                                if (listArr[c0254a.f24393c] == null) {
                                                    if (f10.a() <= r12) {
                                                        Trace.endSection();
                                                        return true;
                                                    }
                                                    int i18 = c0254a.f24393c;
                                                    c2640f0 = list2.get(i18);
                                                    lVar2 = c2640f0.f24494b;
                                                    if (lVar2 == null) {
                                                        list4 = p042bi.x.f36258a;
                                                    } else {
                                                        C2640f0.a aVar3 = c2640f0.new a(c2640f0.f24497e);
                                                        lVar2.invoke(aVar3);
                                                        ArrayList arrayList = aVar3.f24501b;
                                                        c2640f0.f24499g = arrayList.size();
                                                        list4 = arrayList;
                                                    }
                                                    listArr[i18] = list4;
                                                }
                                                list3 = listArr[c0254a.f24393c];
                                                kotlin.jvm.internal.l.d(list3);
                                                while (c0254a.f24394d < list3.size()) {
                                                    e10 = list3.get(c0254a.f24394d);
                                                    if (z10) {
                                                        if (e10 instanceof a) {
                                                            aVar2 = (a) e10;
                                                        } else {
                                                            aVar2 = null;
                                                        }
                                                        if (aVar2 != null) {
                                                            aVar2.f24385n = true;
                                                        }
                                                    }
                                                    c0254a.f24395e = true;
                                                    if (e10.d(f10)) {
                                                        Trace.endSection();
                                                        return true;
                                                    }
                                                    c0254a.f24394d++;
                                                }
                                                c0254a.f24394d = 0;
                                                c0254a.f24393c++;
                                            } catch (Throwable th3) {
                                                Trace.endSection();
                                                throw th3;
                                            }
                                        }
                                        Unit unit3 = Unit.f62964a;
                                        Trace.endSection();
                                    } catch (Throwable th4) {
                                        Trace.endSection();
                                        throw th4;
                                    }
                                }
                            }
                            c0254a2 = this.f24384m;
                            if (c0254a2 != null && c0254a2.f24395e) {
                                l();
                                Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
                                c0254a4 = this.f24384m;
                                if (c0254a4 != null) {
                                    c0254a4.f24395e = false;
                                }
                            }
                            if (!this.f24380h && (aVar = this.f24377e) != null) {
                                if (k(this.f24386o, c2631b.f24466d)) {
                                    Trace.beginSection("compose:lazy:prefetch:measure");
                                    try {
                                        h(aVar.f14391a);
                                        Unit unit4 = Unit.f62964a;
                                        Trace.endSection();
                                        l();
                                        c2631b.f24466d = C2631b.a(this.f24387p, c2631b.f24466d);
                                        lVar = this.f24376d;
                                        if (lVar != null) {
                                            lVar.invoke(this);
                                        }
                                    } catch (Throwable th5) {
                                        Trace.endSection();
                                        throw th5;
                                    }
                                }
                            }
                            c0254a3 = this.f24384m;
                            if (this.f24380h && this.l && c0254a3 != null) {
                                list = c0254a3.f24391a;
                                List<C2640f0> list5 = list;
                                size = list5.size();
                                iMin = Integer.MAX_VALUE;
                                for (i10 = 0; i10 < size; i10++) {
                                    iMin = Math.min(iMin, list.get(i10).f24498f);
                                }
                                if (iMin == Integer.MAX_VALUE) {
                                    iMin = 0;
                                }
                                i11 = c2631b.f24467e;
                                if (i11 == -1) {
                                    i12 = iMin;
                                } else {
                                    i12 = ((i11 * 3) + iMin) / 4;
                                }
                                c2631b.f24467e = i12;
                                size2 = list5.size();
                                iMin2 = Integer.MAX_VALUE;
                                for (i13 = 0; i13 < size2; i13++) {
                                    iMin2 = Math.min(iMin2, list.get(i13).f24499g);
                                }
                                if (iMin2 == Integer.MAX_VALUE) {
                                    iMin2 = 0;
                                }
                                if (iMin2 < iMin) {
                                    c2631b.f24466d = 0L;
                                }
                            }
                            return false;
                        }
                        if (this.f24386o > r12) {
                            Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                            try {
                                this.f24384m = j();
                                this.l = true;
                                Unit unit5 = Unit.f62964a;
                                Trace.endSection();
                                c0254a = this.f24384m;
                                if (c0254a != null) {
                                    i14 = c2631b.f24467e;
                                    z10 = this.f24385n;
                                    listArr = c0254a.f24392b;
                                    i15 = c0254a.f24393c;
                                    list2 = c0254a.f24391a;
                                    if (i15 < list2.size()) {
                                        if (a.this.f24381i) {
                                            R.d.c("Should not execute nested prefetch on canceled request");
                                        }
                                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                                        size3 = list2.size();
                                        while (i16 < size3) {
                                            list2.get(i16).f24497e = i14;
                                        }
                                        Unit unit6 = Unit.f62964a;
                                        Trace.endSection();
                                        Trace.beginSection("compose:lazy:prefetch:nested");
                                        while (c0254a.f24393c < list2.size()) {
                                            if (listArr[c0254a.f24393c] == null) {
                                                if (f10.a() <= r12) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                int i19 = c0254a.f24393c;
                                                c2640f0 = list2.get(i19);
                                                lVar2 = c2640f0.f24494b;
                                                if (lVar2 == null) {
                                                    list4 = p042bi.x.f36258a;
                                                } else {
                                                    C2640f0.a aVar4 = c2640f0.new a(c2640f0.f24497e);
                                                    lVar2.invoke(aVar4);
                                                    ArrayList arrayList2 = aVar4.f24501b;
                                                    c2640f0.f24499g = arrayList2.size();
                                                    list4 = arrayList2;
                                                }
                                                listArr[i19] = list4;
                                            }
                                            list3 = listArr[c0254a.f24393c];
                                            kotlin.jvm.internal.l.d(list3);
                                            while (c0254a.f24394d < list3.size()) {
                                                e10 = list3.get(c0254a.f24394d);
                                                if (z10) {
                                                    if (e10 instanceof a) {
                                                        aVar2 = (a) e10;
                                                    } else {
                                                        aVar2 = null;
                                                    }
                                                    if (aVar2 != null) {
                                                        aVar2.f24385n = true;
                                                    }
                                                }
                                                c0254a.f24395e = true;
                                                if (e10.d(f10)) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                c0254a.f24394d++;
                                            }
                                            c0254a.f24394d = 0;
                                            c0254a.f24393c++;
                                        }
                                        Unit unit7 = Unit.f62964a;
                                        Trace.endSection();
                                    }
                                }
                                c0254a2 = this.f24384m;
                                if (c0254a2 != null) {
                                    l();
                                    Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
                                    c0254a4 = this.f24384m;
                                    if (c0254a4 != null) {
                                        c0254a4.f24395e = false;
                                    }
                                }
                                if (!this.f24380h) {
                                    if (k(this.f24386o, c2631b.f24466d)) {
                                        Trace.beginSection("compose:lazy:prefetch:measure");
                                        h(aVar.f14391a);
                                        Unit unit8 = Unit.f62964a;
                                        Trace.endSection();
                                        l();
                                        c2631b.f24466d = C2631b.a(this.f24387p, c2631b.f24466d);
                                        lVar = this.f24376d;
                                        if (lVar != null) {
                                            lVar.invoke(this);
                                        }
                                    }
                                }
                                c0254a3 = this.f24384m;
                                if (this.f24380h) {
                                    list = c0254a3.f24391a;
                                    List<C2640f0> list6 = list;
                                    size = list6.size();
                                    iMin = Integer.MAX_VALUE;
                                    while (i10 < size) {
                                        iMin = Math.min(iMin, list.get(i10).f24498f);
                                    }
                                    if (iMin == Integer.MAX_VALUE) {
                                        iMin = 0;
                                    }
                                    i11 = c2631b.f24467e;
                                    if (i11 == -1) {
                                        i12 = iMin;
                                    } else {
                                        i12 = ((i11 * 3) + iMin) / 4;
                                    }
                                    c2631b.f24467e = i12;
                                    size2 = list6.size();
                                    iMin2 = Integer.MAX_VALUE;
                                    while (i13 < size2) {
                                        iMin2 = Math.min(iMin2, list.get(i13).f24499g);
                                    }
                                    if (iMin2 == Integer.MAX_VALUE) {
                                        iMin2 = 0;
                                    }
                                    if (iMin2 < iMin) {
                                        c2631b.f24466d = 0L;
                                    }
                                }
                                return false;
                            } catch (Throwable th6) {
                                Trace.endSection();
                                throw th6;
                            }
                        }
                    } else if (k(this.f24386o, c2631b.f24465c)) {
                        Trace.beginSection("compose:lazy:prefetch:apply");
                        try {
                            m1.M0.a aVar5 = this.f24379g;
                            if (aVar5 == null) {
                                throw new IllegalArgumentException("Nothing to apply!");
                            }
                            this.f24378f = aVar5.apply();
                            this.f24379g = null;
                            this.f24382j = true;
                            Unit unit9 = Unit.f62964a;
                            Trace.endSection();
                            l();
                            c2631b.f24465c = C2631b.a(this.f24387p, c2631b.f24465c);
                            if (this.l) {
                                c0254a = this.f24384m;
                                if (c0254a != null) {
                                    i14 = c2631b.f24467e;
                                    z10 = this.f24385n;
                                    listArr = c0254a.f24392b;
                                    i15 = c0254a.f24393c;
                                    list2 = c0254a.f24391a;
                                    if (i15 < list2.size()) {
                                        if (a.this.f24381i) {
                                            R.d.c("Should not execute nested prefetch on canceled request");
                                        }
                                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                                        size3 = list2.size();
                                        while (i16 < size3) {
                                            list2.get(i16).f24497e = i14;
                                        }
                                        Unit unit10 = Unit.f62964a;
                                        Trace.endSection();
                                        Trace.beginSection("compose:lazy:prefetch:nested");
                                        while (c0254a.f24393c < list2.size()) {
                                            if (listArr[c0254a.f24393c] == null) {
                                                if (f10.a() <= r12) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                int i110 = c0254a.f24393c;
                                                c2640f0 = list2.get(i110);
                                                lVar2 = c2640f0.f24494b;
                                                if (lVar2 == null) {
                                                    list4 = p042bi.x.f36258a;
                                                } else {
                                                    C2640f0.a aVar6 = c2640f0.new a(c2640f0.f24497e);
                                                    lVar2.invoke(aVar6);
                                                    ArrayList arrayList3 = aVar6.f24501b;
                                                    c2640f0.f24499g = arrayList3.size();
                                                    list4 = arrayList3;
                                                }
                                                listArr[i110] = list4;
                                            }
                                            list3 = listArr[c0254a.f24393c];
                                            kotlin.jvm.internal.l.d(list3);
                                            while (c0254a.f24394d < list3.size()) {
                                                e10 = list3.get(c0254a.f24394d);
                                                if (z10) {
                                                    if (e10 instanceof a) {
                                                        aVar2 = (a) e10;
                                                    } else {
                                                        aVar2 = null;
                                                    }
                                                    if (aVar2 != null) {
                                                        aVar2.f24385n = true;
                                                    }
                                                }
                                                c0254a.f24395e = true;
                                                if (e10.d(f10)) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                c0254a.f24394d++;
                                            }
                                            c0254a.f24394d = 0;
                                            c0254a.f24393c++;
                                        }
                                        Unit unit11 = Unit.f62964a;
                                        Trace.endSection();
                                    }
                                }
                                c0254a2 = this.f24384m;
                                if (c0254a2 != null) {
                                    l();
                                    Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
                                    c0254a4 = this.f24384m;
                                    if (c0254a4 != null) {
                                        c0254a4.f24395e = false;
                                    }
                                }
                                if (!this.f24380h) {
                                    if (k(this.f24386o, c2631b.f24466d)) {
                                        Trace.beginSection("compose:lazy:prefetch:measure");
                                        h(aVar.f14391a);
                                        Unit unit12 = Unit.f62964a;
                                        Trace.endSection();
                                        l();
                                        c2631b.f24466d = C2631b.a(this.f24387p, c2631b.f24466d);
                                        lVar = this.f24376d;
                                        if (lVar != null) {
                                            lVar.invoke(this);
                                        }
                                    }
                                }
                                c0254a3 = this.f24384m;
                                if (this.f24380h) {
                                    list = c0254a3.f24391a;
                                    List<C2640f0> list7 = list;
                                    size = list7.size();
                                    iMin = Integer.MAX_VALUE;
                                    while (i10 < size) {
                                        iMin = Math.min(iMin, list.get(i10).f24498f);
                                    }
                                    if (iMin == Integer.MAX_VALUE) {
                                        iMin = 0;
                                    }
                                    i11 = c2631b.f24467e;
                                    if (i11 == -1) {
                                        i12 = iMin;
                                    } else {
                                        i12 = ((i11 * 3) + iMin) / 4;
                                    }
                                    c2631b.f24467e = i12;
                                    size2 = list7.size();
                                    iMin2 = Integer.MAX_VALUE;
                                    while (i13 < size2) {
                                        iMin2 = Math.min(iMin2, list.get(i13).f24499g);
                                    }
                                    if (iMin2 == Integer.MAX_VALUE) {
                                        iMin2 = 0;
                                    }
                                    if (iMin2 < iMin) {
                                        c2631b.f24466d = 0L;
                                    }
                                }
                                return false;
                            }
                            if (this.f24386o > r12) {
                                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                                this.f24384m = j();
                                this.l = true;
                                Unit unit13 = Unit.f62964a;
                                Trace.endSection();
                                c0254a = this.f24384m;
                                if (c0254a != null) {
                                    i14 = c2631b.f24467e;
                                    z10 = this.f24385n;
                                    listArr = c0254a.f24392b;
                                    i15 = c0254a.f24393c;
                                    list2 = c0254a.f24391a;
                                    if (i15 < list2.size()) {
                                        if (a.this.f24381i) {
                                            R.d.c("Should not execute nested prefetch on canceled request");
                                        }
                                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                                        size3 = list2.size();
                                        while (i16 < size3) {
                                            list2.get(i16).f24497e = i14;
                                        }
                                        Unit unit14 = Unit.f62964a;
                                        Trace.endSection();
                                        Trace.beginSection("compose:lazy:prefetch:nested");
                                        while (c0254a.f24393c < list2.size()) {
                                            if (listArr[c0254a.f24393c] == null) {
                                                if (f10.a() <= r12) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                int i111 = c0254a.f24393c;
                                                c2640f0 = list2.get(i111);
                                                lVar2 = c2640f0.f24494b;
                                                if (lVar2 == null) {
                                                    list4 = p042bi.x.f36258a;
                                                } else {
                                                    C2640f0.a aVar7 = c2640f0.new a(c2640f0.f24497e);
                                                    lVar2.invoke(aVar7);
                                                    ArrayList arrayList4 = aVar7.f24501b;
                                                    c2640f0.f24499g = arrayList4.size();
                                                    list4 = arrayList4;
                                                }
                                                listArr[i111] = list4;
                                            }
                                            list3 = listArr[c0254a.f24393c];
                                            kotlin.jvm.internal.l.d(list3);
                                            while (c0254a.f24394d < list3.size()) {
                                                e10 = list3.get(c0254a.f24394d);
                                                if (z10) {
                                                    if (e10 instanceof a) {
                                                        aVar2 = (a) e10;
                                                    } else {
                                                        aVar2 = null;
                                                    }
                                                    if (aVar2 != null) {
                                                        aVar2.f24385n = true;
                                                    }
                                                }
                                                c0254a.f24395e = true;
                                                if (e10.d(f10)) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                c0254a.f24394d++;
                                            }
                                            c0254a.f24394d = 0;
                                            c0254a.f24393c++;
                                        }
                                        Unit unit15 = Unit.f62964a;
                                        Trace.endSection();
                                    }
                                }
                                c0254a2 = this.f24384m;
                                if (c0254a2 != null) {
                                    l();
                                    Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
                                    c0254a4 = this.f24384m;
                                    if (c0254a4 != null) {
                                        c0254a4.f24395e = false;
                                    }
                                }
                                if (!this.f24380h) {
                                    if (k(this.f24386o, c2631b.f24466d)) {
                                        Trace.beginSection("compose:lazy:prefetch:measure");
                                        h(aVar.f14391a);
                                        Unit unit16 = Unit.f62964a;
                                        Trace.endSection();
                                        l();
                                        c2631b.f24466d = C2631b.a(this.f24387p, c2631b.f24466d);
                                        lVar = this.f24376d;
                                        if (lVar != null) {
                                            lVar.invoke(this);
                                        }
                                    }
                                }
                                c0254a3 = this.f24384m;
                                if (this.f24380h) {
                                    list = c0254a3.f24391a;
                                    List<C2640f0> list8 = list;
                                    size = list8.size();
                                    iMin = Integer.MAX_VALUE;
                                    while (i10 < size) {
                                        iMin = Math.min(iMin, list.get(i10).f24498f);
                                    }
                                    if (iMin == Integer.MAX_VALUE) {
                                        iMin = 0;
                                    }
                                    i11 = c2631b.f24467e;
                                    if (i11 == -1) {
                                        i12 = iMin;
                                    } else {
                                        i12 = ((i11 * 3) + iMin) / 4;
                                    }
                                    c2631b.f24467e = i12;
                                    size2 = list8.size();
                                    iMin2 = Integer.MAX_VALUE;
                                    while (i13 < size2) {
                                        iMin2 = Math.min(iMin2, list.get(i13).f24499g);
                                    }
                                    if (iMin2 == Integer.MAX_VALUE) {
                                        iMin2 = 0;
                                    }
                                    if (iMin2 < iMin) {
                                        c2631b.f24466d = 0L;
                                    }
                                }
                                return false;
                            }
                        } catch (Throwable th7) {
                            Trace.endSection();
                            throw th7;
                        }
                    }
                    return true;
                }
            }
            e();
            return false;
        }

        public final boolean g() {
            m1.M0.a aVar;
            return this.f24382j || ((aVar = this.f24379g) != null && aVar.a());
        }

        public final void h(long j10) {
            if (this.f24381i) {
                R.d.a("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.f24380h) {
                R.d.a("Request was already measured!");
            }
            this.f24380h = true;
            m1.M0.b bVar = this.f24378f;
            if (bVar == null) {
                R.d.b("performComposition() must be called before performMeasure()");
                throw new p020ai.h();
            }
            int iB = bVar.b();
            for (int i10 = 0; i10 < iB; i10++) {
                bVar.d(i10, j10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v5, types: [W.C0] */
        public final void i(Object obj, Object obj2, final C2631b c2631b) {
            m1.M0.a v9;
            m1.M0.a aVar = this.f24379g;
            m1.M0.a aVar2 = aVar;
            if (aVar == null) {
                D0 d10 = D0.this;
                p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVarA = d10.f24369a.a(obj, this.f24373a, obj2);
                p252m1.P pA = d10.f24370b.a();
                if (pA.f64866a.b()) {
                    pA.l(obj, pVarA, true);
                    v9 = new p252m1.V(pA, obj);
                } else {
                    v9 = new p252m1.U(pA, obj);
                }
                m1.M0.a aVar3 = v9;
                this.f24379g = aVar3;
                this.f24383k = obj;
                aVar2 = aVar3;
            }
            this.f24389r = false;
            while (!aVar2.a() && !this.f24389r) {
                aVar2.b(new InterfaceC6979i1() { // from class: W.C0
                    @Override // p506z0.InterfaceC6979i1
                    public final boolean c() {
                        D0.a aVar4 = this.f24366a;
                        if (!aVar4.f24389r) {
                            aVar4.l();
                            long j10 = aVar4.f24387p;
                            C2631b c2631b2 = c2631b;
                            long jA = C2631b.a(j10, c2631b2.f24463a);
                            c2631b2.f24463a = jA;
                            aVar4.f24389r = !aVar4.k(aVar4.f24386o, jA + c2631b2.f24464b);
                        }
                        return aVar4.f24389r;
                    }
                });
            }
            l();
            if (this.f24389r) {
                c2631b.f24464b = C2631b.a(this.f24387p, c2631b.f24464b);
            } else {
                c2631b.f24463a = C2631b.a(this.f24387p, c2631b.f24463a);
            }
        }

        public final C0254a j() {
            m1.M0.b bVar = this.f24378f;
            if (bVar == null) {
                R.d.b("Should precompose before resolving nested prefetch states");
                throw new p020ai.h();
            }
            kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
            bVar.c(new R4.n(f10, 1));
            List list = (List) f10.f62969a;
            if (list != null) {
                return new C0254a(list);
            }
            return null;
        }

        public final boolean k(long j10, long j11) {
            if (this.f24385n) {
                j11 = 0;
            }
            return j10 > j11;
        }

        public final void l() {
            long jD;
            long jA = Hj.e.a();
            long j10 = this.f24388q;
            Hj.c unit = Hj.c.NANOSECONDS;
            kotlin.jvm.internal.l.g(unit, "unit");
            long j11 = Long.MAX_VALUE;
            if (((j10 - 1) | 1) != Long.MAX_VALUE) {
                jD = (1 | (jA - 1)) == Long.MAX_VALUE ? Hj.d.d(jA) : Hj.d.e(jA, j10, unit);
            } else if (jA == j10) {
                int i10 = Hj.a.f6551d;
                jD = 0;
            } else {
                jD = Hj.a.v(Hj.d.d(j10));
            }
            long j12 = jD >> 1;
            int i11 = Hj.a.f6551d;
            if ((((int) jD) & 1) == 0) {
                j11 = j12;
            } else if (j12 <= 9223372036854L) {
                j11 = j12 < -9223372036854L ? Long.MIN_VALUE : j12 * ((long) 1000000);
            }
            this.f24387p = j11;
            long j13 = this.f24386o - j11;
            this.f24386o = j13;
            this.f24388q = jA;
            Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j13);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HandleAndRequestImpl { index = ");
            sb2.append(this.f24373a);
            sb2.append(", constraints = ");
            sb2.append(this.f24377e);
            sb2.append(", isComposed = ");
            sb2.append(g());
            sb2.append(", isMeasured = ");
            sb2.append(this.f24380h);
            sb2.append(", isCanceled = ");
            return C1340h.b(sb2, this.f24381i, " }");
        }
    }

    public D0(H h3, p252m1.M0 m10, G0 g10) {
        this.f24369a = h3;
        this.f24370b = m10;
        this.f24371c = g10;
    }
}
