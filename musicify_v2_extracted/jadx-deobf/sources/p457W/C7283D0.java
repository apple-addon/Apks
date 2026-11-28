package p457W;

import ai.C8531h;
import android.os.Trace;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p013Ad.C0117c;
import p108F.C1184K;
import p169Hj.C2035a;
import p169Hj.C2038d;
import p169Hj.C2039e;
import p169Hj.EnumC2037c;
import p195J3.C2501h;
import p295O1.C4287a;
import p356R.C4907d;
import p361R4.C5017n;
import p457W.C7325f0.a;
import p757m1.C20483M0;
import p757m1.C20488P;
import p757m1.C20497U;
import p757m1.C20499V;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25591i1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7283D0 {

    /* JADX INFO: renamed from: a */
    public final C7290H f24688a;

    /* JADX INFO: renamed from: b */
    public final C20483M0 f24689b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7289G0 f24690c;

    /* JADX INFO: renamed from: d */
    public boolean f24691d = true;

    /* JADX INFO: renamed from: W.D0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements C7325f0.b, InterfaceC7285E0, C7325f0.c {

        /* JADX INFO: renamed from: a */
        public final int f24692a;

        /* JADX INFO: renamed from: b */
        public final C0117c f24693b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC7293I0 f24694c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC21233l<C7325f0.c, Unit> f24695d;

        /* JADX INFO: renamed from: e */
        public C4287a f24696e;

        /* JADX INFO: renamed from: f */
        public C20483M0.b f24697f;

        /* JADX INFO: renamed from: g */
        public C20483M0.a f24698g;

        /* JADX INFO: renamed from: h */
        public boolean f24699h;

        /* JADX INFO: renamed from: i */
        public boolean f24700i;

        /* JADX INFO: renamed from: j */
        public boolean f24701j;

        /* JADX INFO: renamed from: k */
        public Object f24702k;

        /* JADX INFO: renamed from: l */
        public boolean f24703l;

        /* JADX INFO: renamed from: m */
        public C26053a f24704m;

        /* JADX INFO: renamed from: n */
        public boolean f24705n;

        /* JADX INFO: renamed from: o */
        public long f24706o;

        /* JADX INFO: renamed from: p */
        public long f24707p;

        /* JADX INFO: renamed from: q */
        public long f24708q;

        /* JADX INFO: renamed from: r */
        public boolean f24709r;

        /* JADX INFO: renamed from: W.D0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C26053a {

            /* JADX INFO: renamed from: a */
            public final List<C7325f0> f24711a;

            /* JADX INFO: renamed from: b */
            public final List<InterfaceC7285E0>[] f24712b;

            /* JADX INFO: renamed from: c */
            public int f24713c;

            /* JADX INFO: renamed from: d */
            public int f24714d;

            /* JADX INFO: renamed from: e */
            public boolean f24715e;

            public C26053a(List<C7325f0> list) {
                this.f24711a = list;
                this.f24712b = new List[list.size()];
                if (list.isEmpty()) {
                    C4907d.m7139a("NestedPrefetchController shouldn't be created with no states");
                }
            }
        }

        public a() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i10, C0117c c0117c, InterfaceC7293I0 interfaceC7293I0, InterfaceC21233l<? super C7325f0.c, Unit> interfaceC21233l) {
            this.f24692a = i10;
            this.f24693b = c0117c;
            this.f24694c = interfaceC7293I0;
            this.f24695d = interfaceC21233l;
            this.f24708q = C2039e.m3387a();
        }

        @Override // p457W.C7325f0.c
        /* JADX INFO: renamed from: a */
        public final long mo9741a(int i10) {
            C20483M0.b bVar = this.f24697f;
            if (bVar != null) {
                return bVar.mo27032a(i10);
            }
            return 0L;
        }

        @Override // p457W.C7325f0.c
        /* JADX INFO: renamed from: b */
        public final int mo9742b() {
            C20483M0.b bVar = this.f24697f;
            if (bVar != null) {
                return bVar.mo27033b();
            }
            return 0;
        }

        @Override // p457W.C7325f0.b
        /* JADX INFO: renamed from: c */
        public final void mo9743c() {
            this.f24705n = true;
        }

        @Override // p457W.C7325f0.b
        public final void cancel() {
            if (this.f24700i) {
                return;
            }
            this.f24700i = true;
            m9745e();
        }

        @Override // p457W.InterfaceC7285E0
        /* JADX INFO: renamed from: d */
        public final boolean mo9744d(InterfaceC7287F0 interfaceC7287F0) {
            boolean zM9746f;
            if (!C7283D0.this.f24691d) {
                return false;
            }
            if (this.f24705n) {
                Trace.beginSection("compose:lazy:prefetch:execute:urgent");
                try {
                    zM9746f = m9746f(interfaceC7287F0);
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            } else {
                zM9746f = m9746f(interfaceC7287F0);
            }
            Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
            return zM9746f;
        }

        /* JADX INFO: renamed from: e */
        public final void m9745e() {
            C20483M0.a aVar = this.f24698g;
            if (aVar != null) {
                aVar.cancel();
            }
            this.f24698g = null;
            C20483M0.b bVar = this.f24697f;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f24697f = null;
            this.f24704m = null;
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
        /* JADX INFO: renamed from: f */
        public final boolean m9746f(InterfaceC7287F0 interfaceC7287F0) {
            C26053a c26053a;
            C26053a c26053a2;
            C26053a c26053a3;
            List<C7325f0> list;
            int size;
            int iMin;
            int i10;
            int i11;
            int i12;
            int size2;
            int iMin2;
            int i13;
            C4287a c4287a;
            InterfaceC21233l<C7325f0.c, Unit> interfaceC21233l;
            C26053a c26053a4;
            int i14;
            boolean z10;
            List<InterfaceC7285E0>[] listArr;
            int i15;
            List<C7325f0> list2;
            int size3;
            int i16;
            List<InterfaceC7285E0> list3;
            InterfaceC7285E0 interfaceC7285E0;
            a aVar;
            C7325f0 c7325f0;
            InterfaceC21233l<? super InterfaceC7277A0, Unit> interfaceC21233l2;
            List<InterfaceC7285E0> list4;
            int i17 = this.f24692a;
            long j10 = i17;
            Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
            InterfaceC7298L interfaceC7298L = (InterfaceC7298L) C7283D0.this.f24688a.f24723b.invoke();
            if (!this.f24700i) {
                int itemCount = interfaceC7298L.getItemCount();
                if (i17 >= 0 && i17 < itemCount) {
                    Object objMo8790f = interfaceC7298L.mo8790f(i17);
                    Object obj = this.f24702k;
                    if (obj != null && !objMo8790f.equals(obj)) {
                        m9745e();
                        return false;
                    }
                    Object objMo8789d = interfaceC7298L.mo8789d(i17);
                    C0117c c0117c = this.f24693b;
                    C7316b c7316b = (C7316b) c0117c.f394d;
                    if (c0117c.f393c != objMo8789d || c7316b == null) {
                        C1184K c1184k = (C1184K) c0117c.f392b;
                        Object objM2072d = c1184k.m2072d(objMo8789d);
                        if (objM2072d == null) {
                            objM2072d = new C7316b();
                            c1184k.m2046m(objMo8789d, objM2072d);
                        }
                        c7316b = (C7316b) objM2072d;
                        c0117c.f393c = objMo8789d;
                        c0117c.f394d = c7316b;
                    }
                    m9747g();
                    long jMo9753a = interfaceC7287F0.mo9753a();
                    this.f24706o = jMo9753a;
                    this.f24708q = C2039e.m3387a();
                    this.f24707p = 0L;
                    Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jMo9753a);
                    if (!m9747g()) {
                        if (m9751k(this.f24706o, c7316b.f24783a + c7316b.f24784b)) {
                            Trace.beginSection("compose:lazy:prefetch:compose");
                            try {
                                m9749i(objMo8790f, objMo8789d, c7316b);
                                Unit unit = Unit.f64582a;
                                Trace.endSection();
                            } catch (Throwable th2) {
                                Trace.endSection();
                                throw th2;
                            }
                        }
                        if (m9747g()) {
                        }
                        return true;
                    }
                    if (this.f24698g == null) {
                        if (this.f24703l) {
                            c26053a = this.f24704m;
                            if (c26053a != null) {
                                i14 = c7316b.f24787e;
                                z10 = this.f24705n;
                                listArr = c26053a.f24712b;
                                i15 = c26053a.f24713c;
                                list2 = c26053a.f24711a;
                                if (i15 < list2.size()) {
                                    if (a.this.f24700i) {
                                        C4907d.m7141c("Should not execute nested prefetch on canceled request");
                                    }
                                    Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                                    try {
                                        size3 = list2.size();
                                        for (i16 = 0; i16 < size3; i16++) {
                                            list2.get(i16).f24817e = i14;
                                        }
                                        Unit unit2 = Unit.f64582a;
                                        Trace.endSection();
                                        Trace.beginSection("compose:lazy:prefetch:nested");
                                        while (c26053a.f24713c < list2.size()) {
                                            try {
                                                if (listArr[c26053a.f24713c] == null) {
                                                    if (interfaceC7287F0.mo9753a() <= r12) {
                                                        Trace.endSection();
                                                        return true;
                                                    }
                                                    int i18 = c26053a.f24713c;
                                                    c7325f0 = list2.get(i18);
                                                    interfaceC21233l2 = c7325f0.f24814b;
                                                    if (interfaceC21233l2 == null) {
                                                        list4 = C10085x.f36819a;
                                                    } else {
                                                        C7325f0.a aVar2 = c7325f0.new a(c7325f0.f24817e);
                                                        interfaceC21233l2.invoke(aVar2);
                                                        ArrayList arrayList = aVar2.f24821b;
                                                        c7325f0.f24819g = arrayList.size();
                                                        list4 = arrayList;
                                                    }
                                                    listArr[i18] = list4;
                                                }
                                                list3 = listArr[c26053a.f24713c];
                                                C19981l.m26522d(list3);
                                                while (c26053a.f24714d < list3.size()) {
                                                    interfaceC7285E0 = list3.get(c26053a.f24714d);
                                                    if (z10) {
                                                        if (interfaceC7285E0 instanceof a) {
                                                            aVar = (a) interfaceC7285E0;
                                                        } else {
                                                            aVar = null;
                                                        }
                                                        if (aVar != null) {
                                                            aVar.f24705n = true;
                                                        }
                                                    }
                                                    c26053a.f24715e = true;
                                                    if (interfaceC7285E0.mo9744d(interfaceC7287F0)) {
                                                        Trace.endSection();
                                                        return true;
                                                    }
                                                    c26053a.f24714d++;
                                                }
                                                c26053a.f24714d = 0;
                                                c26053a.f24713c++;
                                            } catch (Throwable th3) {
                                                Trace.endSection();
                                                throw th3;
                                            }
                                        }
                                        Unit unit3 = Unit.f64582a;
                                        Trace.endSection();
                                    } catch (Throwable th4) {
                                        Trace.endSection();
                                        throw th4;
                                    }
                                }
                            }
                            c26053a2 = this.f24704m;
                            if (c26053a2 != null && c26053a2.f24715e) {
                                m9752l();
                                Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
                                c26053a4 = this.f24704m;
                                if (c26053a4 != null) {
                                    c26053a4.f24715e = false;
                                }
                            }
                            if (!this.f24699h && (c4287a = this.f24696e) != null) {
                                if (m9751k(this.f24706o, c7316b.f24786d)) {
                                    Trace.beginSection("compose:lazy:prefetch:measure");
                                    try {
                                        m9748h(c4287a.f14574a);
                                        Unit unit4 = Unit.f64582a;
                                        Trace.endSection();
                                        m9752l();
                                        c7316b.f24786d = C7316b.m9777a(this.f24707p, c7316b.f24786d);
                                        interfaceC21233l = this.f24695d;
                                        if (interfaceC21233l != null) {
                                            interfaceC21233l.invoke(this);
                                        }
                                    } catch (Throwable th5) {
                                        Trace.endSection();
                                        throw th5;
                                    }
                                }
                            }
                            c26053a3 = this.f24704m;
                            if (this.f24699h && this.f24703l && c26053a3 != null) {
                                list = c26053a3.f24711a;
                                List<C7325f0> list5 = list;
                                size = list5.size();
                                iMin = Integer.MAX_VALUE;
                                for (i10 = 0; i10 < size; i10++) {
                                    iMin = Math.min(iMin, list.get(i10).f24818f);
                                }
                                if (iMin == Integer.MAX_VALUE) {
                                    iMin = 0;
                                }
                                i11 = c7316b.f24787e;
                                if (i11 == -1) {
                                    i12 = iMin;
                                } else {
                                    i12 = ((i11 * 3) + iMin) / 4;
                                }
                                c7316b.f24787e = i12;
                                size2 = list5.size();
                                iMin2 = Integer.MAX_VALUE;
                                for (i13 = 0; i13 < size2; i13++) {
                                    iMin2 = Math.min(iMin2, list.get(i13).f24819g);
                                }
                                if (iMin2 == Integer.MAX_VALUE) {
                                    iMin2 = 0;
                                }
                                if (iMin2 < iMin) {
                                    c7316b.f24786d = 0L;
                                }
                            }
                            return false;
                        }
                        if (this.f24706o > r12) {
                            Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                            try {
                                this.f24704m = m9750j();
                                this.f24703l = true;
                                Unit unit5 = Unit.f64582a;
                                Trace.endSection();
                                c26053a = this.f24704m;
                                if (c26053a != null) {
                                    i14 = c7316b.f24787e;
                                    z10 = this.f24705n;
                                    listArr = c26053a.f24712b;
                                    i15 = c26053a.f24713c;
                                    list2 = c26053a.f24711a;
                                    if (i15 < list2.size()) {
                                        if (a.this.f24700i) {
                                            C4907d.m7141c("Should not execute nested prefetch on canceled request");
                                        }
                                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                                        size3 = list2.size();
                                        while (i16 < size3) {
                                            list2.get(i16).f24817e = i14;
                                        }
                                        Unit unit6 = Unit.f64582a;
                                        Trace.endSection();
                                        Trace.beginSection("compose:lazy:prefetch:nested");
                                        while (c26053a.f24713c < list2.size()) {
                                            if (listArr[c26053a.f24713c] == null) {
                                                if (interfaceC7287F0.mo9753a() <= r12) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                int i19 = c26053a.f24713c;
                                                c7325f0 = list2.get(i19);
                                                interfaceC21233l2 = c7325f0.f24814b;
                                                if (interfaceC21233l2 == null) {
                                                    list4 = C10085x.f36819a;
                                                } else {
                                                    C7325f0.a aVar3 = c7325f0.new a(c7325f0.f24817e);
                                                    interfaceC21233l2.invoke(aVar3);
                                                    ArrayList arrayList2 = aVar3.f24821b;
                                                    c7325f0.f24819g = arrayList2.size();
                                                    list4 = arrayList2;
                                                }
                                                listArr[i19] = list4;
                                            }
                                            list3 = listArr[c26053a.f24713c];
                                            C19981l.m26522d(list3);
                                            while (c26053a.f24714d < list3.size()) {
                                                interfaceC7285E0 = list3.get(c26053a.f24714d);
                                                if (z10) {
                                                    if (interfaceC7285E0 instanceof a) {
                                                        aVar = (a) interfaceC7285E0;
                                                    } else {
                                                        aVar = null;
                                                    }
                                                    if (aVar != null) {
                                                        aVar.f24705n = true;
                                                    }
                                                }
                                                c26053a.f24715e = true;
                                                if (interfaceC7285E0.mo9744d(interfaceC7287F0)) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                c26053a.f24714d++;
                                            }
                                            c26053a.f24714d = 0;
                                            c26053a.f24713c++;
                                        }
                                        Unit unit7 = Unit.f64582a;
                                        Trace.endSection();
                                    }
                                }
                                c26053a2 = this.f24704m;
                                if (c26053a2 != null) {
                                    m9752l();
                                    Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
                                    c26053a4 = this.f24704m;
                                    if (c26053a4 != null) {
                                        c26053a4.f24715e = false;
                                    }
                                }
                                if (!this.f24699h) {
                                    if (m9751k(this.f24706o, c7316b.f24786d)) {
                                        Trace.beginSection("compose:lazy:prefetch:measure");
                                        m9748h(c4287a.f14574a);
                                        Unit unit8 = Unit.f64582a;
                                        Trace.endSection();
                                        m9752l();
                                        c7316b.f24786d = C7316b.m9777a(this.f24707p, c7316b.f24786d);
                                        interfaceC21233l = this.f24695d;
                                        if (interfaceC21233l != null) {
                                            interfaceC21233l.invoke(this);
                                        }
                                    }
                                }
                                c26053a3 = this.f24704m;
                                if (this.f24699h) {
                                    list = c26053a3.f24711a;
                                    List<C7325f0> list6 = list;
                                    size = list6.size();
                                    iMin = Integer.MAX_VALUE;
                                    while (i10 < size) {
                                        iMin = Math.min(iMin, list.get(i10).f24818f);
                                    }
                                    if (iMin == Integer.MAX_VALUE) {
                                        iMin = 0;
                                    }
                                    i11 = c7316b.f24787e;
                                    if (i11 == -1) {
                                        i12 = iMin;
                                    } else {
                                        i12 = ((i11 * 3) + iMin) / 4;
                                    }
                                    c7316b.f24787e = i12;
                                    size2 = list6.size();
                                    iMin2 = Integer.MAX_VALUE;
                                    while (i13 < size2) {
                                        iMin2 = Math.min(iMin2, list.get(i13).f24819g);
                                    }
                                    if (iMin2 == Integer.MAX_VALUE) {
                                        iMin2 = 0;
                                    }
                                    if (iMin2 < iMin) {
                                        c7316b.f24786d = 0L;
                                    }
                                }
                                return false;
                            } catch (Throwable th6) {
                                Trace.endSection();
                                throw th6;
                            }
                        }
                    } else if (m9751k(this.f24706o, c7316b.f24785c)) {
                        Trace.beginSection("compose:lazy:prefetch:apply");
                        try {
                            C20483M0.a aVar4 = this.f24698g;
                            if (aVar4 == null) {
                                throw new IllegalArgumentException("Nothing to apply!");
                            }
                            this.f24697f = aVar4.apply();
                            this.f24698g = null;
                            this.f24701j = true;
                            Unit unit9 = Unit.f64582a;
                            Trace.endSection();
                            m9752l();
                            c7316b.f24785c = C7316b.m9777a(this.f24707p, c7316b.f24785c);
                            if (this.f24703l) {
                                c26053a = this.f24704m;
                                if (c26053a != null) {
                                    i14 = c7316b.f24787e;
                                    z10 = this.f24705n;
                                    listArr = c26053a.f24712b;
                                    i15 = c26053a.f24713c;
                                    list2 = c26053a.f24711a;
                                    if (i15 < list2.size()) {
                                        if (a.this.f24700i) {
                                            C4907d.m7141c("Should not execute nested prefetch on canceled request");
                                        }
                                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                                        size3 = list2.size();
                                        while (i16 < size3) {
                                            list2.get(i16).f24817e = i14;
                                        }
                                        Unit unit10 = Unit.f64582a;
                                        Trace.endSection();
                                        Trace.beginSection("compose:lazy:prefetch:nested");
                                        while (c26053a.f24713c < list2.size()) {
                                            if (listArr[c26053a.f24713c] == null) {
                                                if (interfaceC7287F0.mo9753a() <= r12) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                int i110 = c26053a.f24713c;
                                                c7325f0 = list2.get(i110);
                                                interfaceC21233l2 = c7325f0.f24814b;
                                                if (interfaceC21233l2 == null) {
                                                    list4 = C10085x.f36819a;
                                                } else {
                                                    C7325f0.a aVar5 = c7325f0.new a(c7325f0.f24817e);
                                                    interfaceC21233l2.invoke(aVar5);
                                                    ArrayList arrayList3 = aVar5.f24821b;
                                                    c7325f0.f24819g = arrayList3.size();
                                                    list4 = arrayList3;
                                                }
                                                listArr[i110] = list4;
                                            }
                                            list3 = listArr[c26053a.f24713c];
                                            C19981l.m26522d(list3);
                                            while (c26053a.f24714d < list3.size()) {
                                                interfaceC7285E0 = list3.get(c26053a.f24714d);
                                                if (z10) {
                                                    if (interfaceC7285E0 instanceof a) {
                                                        aVar = (a) interfaceC7285E0;
                                                    } else {
                                                        aVar = null;
                                                    }
                                                    if (aVar != null) {
                                                        aVar.f24705n = true;
                                                    }
                                                }
                                                c26053a.f24715e = true;
                                                if (interfaceC7285E0.mo9744d(interfaceC7287F0)) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                c26053a.f24714d++;
                                            }
                                            c26053a.f24714d = 0;
                                            c26053a.f24713c++;
                                        }
                                        Unit unit11 = Unit.f64582a;
                                        Trace.endSection();
                                    }
                                }
                                c26053a2 = this.f24704m;
                                if (c26053a2 != null) {
                                    m9752l();
                                    Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
                                    c26053a4 = this.f24704m;
                                    if (c26053a4 != null) {
                                        c26053a4.f24715e = false;
                                    }
                                }
                                if (!this.f24699h) {
                                    if (m9751k(this.f24706o, c7316b.f24786d)) {
                                        Trace.beginSection("compose:lazy:prefetch:measure");
                                        m9748h(c4287a.f14574a);
                                        Unit unit12 = Unit.f64582a;
                                        Trace.endSection();
                                        m9752l();
                                        c7316b.f24786d = C7316b.m9777a(this.f24707p, c7316b.f24786d);
                                        interfaceC21233l = this.f24695d;
                                        if (interfaceC21233l != null) {
                                            interfaceC21233l.invoke(this);
                                        }
                                    }
                                }
                                c26053a3 = this.f24704m;
                                if (this.f24699h) {
                                    list = c26053a3.f24711a;
                                    List<C7325f0> list7 = list;
                                    size = list7.size();
                                    iMin = Integer.MAX_VALUE;
                                    while (i10 < size) {
                                        iMin = Math.min(iMin, list.get(i10).f24818f);
                                    }
                                    if (iMin == Integer.MAX_VALUE) {
                                        iMin = 0;
                                    }
                                    i11 = c7316b.f24787e;
                                    if (i11 == -1) {
                                        i12 = iMin;
                                    } else {
                                        i12 = ((i11 * 3) + iMin) / 4;
                                    }
                                    c7316b.f24787e = i12;
                                    size2 = list7.size();
                                    iMin2 = Integer.MAX_VALUE;
                                    while (i13 < size2) {
                                        iMin2 = Math.min(iMin2, list.get(i13).f24819g);
                                    }
                                    if (iMin2 == Integer.MAX_VALUE) {
                                        iMin2 = 0;
                                    }
                                    if (iMin2 < iMin) {
                                        c7316b.f24786d = 0L;
                                    }
                                }
                                return false;
                            }
                            if (this.f24706o > r12) {
                                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                                this.f24704m = m9750j();
                                this.f24703l = true;
                                Unit unit13 = Unit.f64582a;
                                Trace.endSection();
                                c26053a = this.f24704m;
                                if (c26053a != null) {
                                    i14 = c7316b.f24787e;
                                    z10 = this.f24705n;
                                    listArr = c26053a.f24712b;
                                    i15 = c26053a.f24713c;
                                    list2 = c26053a.f24711a;
                                    if (i15 < list2.size()) {
                                        if (a.this.f24700i) {
                                            C4907d.m7141c("Should not execute nested prefetch on canceled request");
                                        }
                                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                                        size3 = list2.size();
                                        while (i16 < size3) {
                                            list2.get(i16).f24817e = i14;
                                        }
                                        Unit unit14 = Unit.f64582a;
                                        Trace.endSection();
                                        Trace.beginSection("compose:lazy:prefetch:nested");
                                        while (c26053a.f24713c < list2.size()) {
                                            if (listArr[c26053a.f24713c] == null) {
                                                if (interfaceC7287F0.mo9753a() <= r12) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                int i111 = c26053a.f24713c;
                                                c7325f0 = list2.get(i111);
                                                interfaceC21233l2 = c7325f0.f24814b;
                                                if (interfaceC21233l2 == null) {
                                                    list4 = C10085x.f36819a;
                                                } else {
                                                    C7325f0.a aVar6 = c7325f0.new a(c7325f0.f24817e);
                                                    interfaceC21233l2.invoke(aVar6);
                                                    ArrayList arrayList4 = aVar6.f24821b;
                                                    c7325f0.f24819g = arrayList4.size();
                                                    list4 = arrayList4;
                                                }
                                                listArr[i111] = list4;
                                            }
                                            list3 = listArr[c26053a.f24713c];
                                            C19981l.m26522d(list3);
                                            while (c26053a.f24714d < list3.size()) {
                                                interfaceC7285E0 = list3.get(c26053a.f24714d);
                                                if (z10) {
                                                    if (interfaceC7285E0 instanceof a) {
                                                        aVar = (a) interfaceC7285E0;
                                                    } else {
                                                        aVar = null;
                                                    }
                                                    if (aVar != null) {
                                                        aVar.f24705n = true;
                                                    }
                                                }
                                                c26053a.f24715e = true;
                                                if (interfaceC7285E0.mo9744d(interfaceC7287F0)) {
                                                    Trace.endSection();
                                                    return true;
                                                }
                                                c26053a.f24714d++;
                                            }
                                            c26053a.f24714d = 0;
                                            c26053a.f24713c++;
                                        }
                                        Unit unit15 = Unit.f64582a;
                                        Trace.endSection();
                                    }
                                }
                                c26053a2 = this.f24704m;
                                if (c26053a2 != null) {
                                    m9752l();
                                    Trace.setCounter("compose:lazy:prefetch:execute:item", j10);
                                    c26053a4 = this.f24704m;
                                    if (c26053a4 != null) {
                                        c26053a4.f24715e = false;
                                    }
                                }
                                if (!this.f24699h) {
                                    if (m9751k(this.f24706o, c7316b.f24786d)) {
                                        Trace.beginSection("compose:lazy:prefetch:measure");
                                        m9748h(c4287a.f14574a);
                                        Unit unit16 = Unit.f64582a;
                                        Trace.endSection();
                                        m9752l();
                                        c7316b.f24786d = C7316b.m9777a(this.f24707p, c7316b.f24786d);
                                        interfaceC21233l = this.f24695d;
                                        if (interfaceC21233l != null) {
                                            interfaceC21233l.invoke(this);
                                        }
                                    }
                                }
                                c26053a3 = this.f24704m;
                                if (this.f24699h) {
                                    list = c26053a3.f24711a;
                                    List<C7325f0> list8 = list;
                                    size = list8.size();
                                    iMin = Integer.MAX_VALUE;
                                    while (i10 < size) {
                                        iMin = Math.min(iMin, list.get(i10).f24818f);
                                    }
                                    if (iMin == Integer.MAX_VALUE) {
                                        iMin = 0;
                                    }
                                    i11 = c7316b.f24787e;
                                    if (i11 == -1) {
                                        i12 = iMin;
                                    } else {
                                        i12 = ((i11 * 3) + iMin) / 4;
                                    }
                                    c7316b.f24787e = i12;
                                    size2 = list8.size();
                                    iMin2 = Integer.MAX_VALUE;
                                    while (i13 < size2) {
                                        iMin2 = Math.min(iMin2, list.get(i13).f24819g);
                                    }
                                    if (iMin2 == Integer.MAX_VALUE) {
                                        iMin2 = 0;
                                    }
                                    if (iMin2 < iMin) {
                                        c7316b.f24786d = 0L;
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
            m9745e();
            return false;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m9747g() {
            C20483M0.a aVar;
            return this.f24701j || ((aVar = this.f24698g) != null && aVar.mo27030a());
        }

        /* JADX INFO: renamed from: h */
        public final void m9748h(long j10) {
            if (this.f24700i) {
                C4907d.m7139a("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.f24699h) {
                C4907d.m7139a("Request was already measured!");
            }
            this.f24699h = true;
            C20483M0.b bVar = this.f24697f;
            if (bVar == null) {
                C4907d.m7140b("performComposition() must be called before performMeasure()");
                throw new C8531h();
            }
            int iMo27033b = bVar.mo27033b();
            for (int i10 = 0; i10 < iMo27033b; i10++) {
                bVar.mo27035d(i10, j10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v5, types: [W.C0] */
        /* JADX INFO: renamed from: i */
        public final void m9749i(Object obj, Object obj2, final C7316b c7316b) {
            C20483M0.a c20499v;
            C20483M0.a aVar = this.f24698g;
            C20483M0.a aVar2 = aVar;
            if (aVar == null) {
                C7283D0 c7283d0 = C7283D0.this;
                InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237pM9755a = c7283d0.f24688a.m9755a(obj, this.f24692a, obj2);
                C20488P c20488pM27029a = c7283d0.f24689b.m27029a();
                if (c20488pM27029a.f66516a.mo27013b()) {
                    c20488pM27029a.m27046l(obj, interfaceC21237pM9755a, true);
                    c20499v = new C20499V(c20488pM27029a, obj);
                } else {
                    c20499v = new C20497U(c20488pM27029a, obj);
                }
                C20483M0.a aVar3 = c20499v;
                this.f24698g = aVar3;
                this.f24702k = obj;
                aVar2 = aVar3;
            }
            this.f24709r = false;
            while (!aVar2.mo27030a() && !this.f24709r) {
                aVar2.mo27031b(new InterfaceC25591i1() { // from class: W.C0
                    @Override // p984z0.InterfaceC25591i1
                    /* JADX INFO: renamed from: c */
                    public final boolean mo33c() {
                        C7283D0.a aVar4 = this.f24685a;
                        if (!aVar4.f24709r) {
                            aVar4.m9752l();
                            long j10 = aVar4.f24707p;
                            C7316b c7316b2 = c7316b;
                            long jM9777a = C7316b.m9777a(j10, c7316b2.f24783a);
                            c7316b2.f24783a = jM9777a;
                            aVar4.f24709r = !aVar4.m9751k(aVar4.f24706o, jM9777a + c7316b2.f24784b);
                        }
                        return aVar4.f24709r;
                    }
                });
            }
            m9752l();
            if (this.f24709r) {
                c7316b.f24784b = C7316b.m9777a(this.f24707p, c7316b.f24784b);
            } else {
                c7316b.f24783a = C7316b.m9777a(this.f24707p, c7316b.f24783a);
            }
        }

        /* JADX INFO: renamed from: j */
        public final C26053a m9750j() {
            C20483M0.b bVar = this.f24697f;
            if (bVar == null) {
                C4907d.m7140b("Should precompose before resolving nested prefetch states");
                throw new C8531h();
            }
            C19964F c19964f = new C19964F();
            bVar.mo27034c(new C5017n(c19964f, 1));
            List list = (List) c19964f.f64587a;
            if (list != null) {
                return new C26053a(list);
            }
            return null;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m9751k(long j10, long j11) {
            if (this.f24705n) {
                j11 = 0;
            }
            return j10 > j11;
        }

        /* JADX INFO: renamed from: l */
        public final void m9752l() {
            long jM3385d;
            long jM3387a = C2039e.m3387a();
            long j10 = this.f24708q;
            EnumC2037c unit = EnumC2037c.NANOSECONDS;
            C19981l.m26525g(unit, "unit");
            long j11 = Long.MAX_VALUE;
            if (((j10 - 1) | 1) != Long.MAX_VALUE) {
                jM3385d = (1 | (jM3387a - 1)) == Long.MAX_VALUE ? C2038d.m3385d(jM3387a) : C2038d.m3386e(jM3387a, j10, unit);
            } else if (jM3387a == j10) {
                int i10 = C2035a.f6615d;
                jM3385d = 0;
            } else {
                jM3385d = C2035a.m3381v(C2038d.m3385d(j10));
            }
            long j12 = jM3385d >> 1;
            int i11 = C2035a.f6615d;
            if ((((int) jM3385d) & 1) == 0) {
                j11 = j12;
            } else if (j12 <= 9223372036854L) {
                j11 = j12 < -9223372036854L ? Long.MIN_VALUE : j12 * ((long) 1000000);
            }
            this.f24707p = j11;
            long j13 = this.f24706o - j11;
            this.f24706o = j13;
            this.f24708q = jM3387a;
            Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j13);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HandleAndRequestImpl { index = ");
            sb2.append(this.f24692a);
            sb2.append(", constraints = ");
            sb2.append(this.f24696e);
            sb2.append(", isComposed = ");
            sb2.append(m9747g());
            sb2.append(", isMeasured = ");
            sb2.append(this.f24699h);
            sb2.append(", isCanceled = ");
            return C2501h.m3991b(sb2, this.f24700i, " }");
        }
    }

    public C7283D0(C7290H c7290h, C20483M0 c20483m0, InterfaceC7289G0 interfaceC7289G0) {
        this.f24688a = c7290h;
        this.f24689b = c20483m0;
        this.f24690c = interfaceC7289G0;
    }
}
