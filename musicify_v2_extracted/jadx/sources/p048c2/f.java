package p048c2;

import V1.d;
import V1.g;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p070d2.b;
import p070d2.c;
import p070d2.e;
import p070d2.h;
import p070d2.i;
import p070d2.j;
import p070d2.l;
import p070d2.n;
import p070d2.o;
import p070d2.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends n {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f36475C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f36476D0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f36492y0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public b f36490w0 = new b(this);

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public e f36491x0 = new e(this);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public b.InterfaceC0658b f36493z0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f36473A0 = false;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public d f36474B0 = new d();

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f36477E0 = 0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f36478F0 = 0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public c[] f36479G0 = new c[4];

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public c[] f36480H0 = new c[4];

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f36481I0 = BR.isSwipingActionSupported;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public boolean f36482J0 = false;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f36483K0 = false;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public WeakReference<d> f36484L0 = null;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public WeakReference<d> f36485M0 = null;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public WeakReference<d> f36486N0 = null;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public WeakReference<d> f36487O0 = null;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public HashSet<e> f36488P0 = new HashSet<>();

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public b.a f36489Q0 = new b.a();

    public static void e0(e eVar, b.InterfaceC0658b interfaceC0658b, b.a aVar) {
        int i10;
        int i11;
        if (interfaceC0658b == null) {
            return;
        }
        if (eVar.f36446j0 == 8 || (eVar instanceof h) || (eVar instanceof a)) {
            aVar.f56519e = 0;
            aVar.f56520f = 0;
            return;
        }
        e.b[] bVarArr = eVar.f36422V;
        aVar.f56515a = bVarArr[0];
        aVar.f56516b = bVarArr[1];
        aVar.f56517c = eVar.v();
        aVar.f56518d = eVar.p();
        aVar.f56523i = false;
        aVar.f56524j = 0;
        e.b bVar = aVar.f56515a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar == bVar2;
        boolean z11 = aVar.f56516b == bVar2;
        boolean z12 = z10 && eVar.f36426Z > 0.0f;
        boolean z13 = z11 && eVar.f36426Z > 0.0f;
        if (z10 && eVar.y(0) && eVar.f36462s == 0 && !z12) {
            aVar.f56515a = e.b.WRAP_CONTENT;
            if (z11 && eVar.f36464t == 0) {
                aVar.f56515a = e.b.FIXED;
            }
            z10 = false;
        }
        if (z11 && eVar.y(1) && eVar.f36464t == 0 && !z13) {
            aVar.f56516b = e.b.WRAP_CONTENT;
            if (z10 && eVar.f36462s == 0) {
                aVar.f56516b = e.b.FIXED;
            }
            z11 = false;
        }
        if (eVar.F()) {
            aVar.f56515a = e.b.FIXED;
            z10 = false;
        }
        if (eVar.G()) {
            aVar.f56516b = e.b.FIXED;
            z11 = false;
        }
        int[] iArr = eVar.f36466u;
        if (z12) {
            if (iArr[0] == 4) {
                aVar.f56515a = e.b.FIXED;
            } else if (!z11) {
                e.b bVar3 = aVar.f56516b;
                e.b bVar4 = e.b.FIXED;
                if (bVar3 == bVar4) {
                    i11 = aVar.f56518d;
                } else {
                    aVar.f56515a = e.b.WRAP_CONTENT;
                    interfaceC0658b.b(eVar, aVar);
                    i11 = aVar.f56520f;
                }
                aVar.f56515a = bVar4;
                aVar.f56517c = (int) (eVar.f36426Z * i11);
            }
        }
        if (z13) {
            if (iArr[1] == 4) {
                aVar.f56516b = e.b.FIXED;
            } else if (!z10) {
                e.b bVar5 = aVar.f56515a;
                e.b bVar6 = e.b.FIXED;
                if (bVar5 == bVar6) {
                    i10 = aVar.f56517c;
                } else {
                    aVar.f56516b = e.b.WRAP_CONTENT;
                    interfaceC0658b.b(eVar, aVar);
                    i10 = aVar.f56519e;
                }
                aVar.f56516b = bVar6;
                if (eVar.f36428a0 == -1) {
                    aVar.f56518d = (int) (i10 / eVar.f36426Z);
                } else {
                    aVar.f56518d = (int) (eVar.f36426Z * i10);
                }
            }
        }
        interfaceC0658b.b(eVar, aVar);
        eVar.W(aVar.f56519e);
        eVar.R(aVar.f56520f);
        eVar.f36406F = aVar.f56522h;
        eVar.N(aVar.f56521g);
        aVar.f56524j = 0;
    }

    @Override // p048c2.n, p048c2.e
    public final void H() {
        this.f36474B0.t();
        this.f36475C0 = 0;
        this.f36476D0 = 0;
        super.H();
    }

    @Override // p048c2.e
    public final void X(boolean z10, boolean z11) {
        super.X(z10, z11);
        int size = this.f36557v0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f36557v0.get(i10).X(z10, z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:358:0x0620  */
    /* JADX WARN: Code duplicated, block: B:372:0x0657  */
    /* JADX WARN: Code duplicated, block: B:396:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:401:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:408:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:411:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:413:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:417:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:420:0x06fc A[Catch: Exception -> 0x070a, LOOP:12: B:419:0x06fa->B:420:0x06fc, LOOP_END, TryCatch #3 {Exception -> 0x070a, blocks: (B:418:0x06ee, B:420:0x06fc, B:423:0x0712), top: B:538:0x06ee }] */
    /* JADX WARN: Code duplicated, block: B:436:0x0749  */
    /* JADX WARN: Code duplicated, block: B:439:0x0751 A[Catch: Exception -> 0x073e, TryCatch #0 {Exception -> 0x073e, blocks: (B:430:0x0737, B:437:0x074d, B:439:0x0751, B:441:0x0757, B:442:0x0773, B:444:0x0777, B:446:0x077d, B:450:0x0795, B:453:0x07a0, B:455:0x07a4, B:457:0x07aa), top: B:532:0x0737 }] */
    /* JADX WARN: Code duplicated, block: B:444:0x0777 A[Catch: Exception -> 0x073e, TryCatch #0 {Exception -> 0x073e, blocks: (B:430:0x0737, B:437:0x074d, B:439:0x0751, B:441:0x0757, B:442:0x0773, B:444:0x0777, B:446:0x077d, B:450:0x0795, B:453:0x07a0, B:455:0x07a4, B:457:0x07aa), top: B:532:0x0737 }] */
    /* JADX WARN: Code duplicated, block: B:453:0x07a0 A[Catch: Exception -> 0x073e, PHI: r22
      0x07a0: PHI (r22v7 c2.d) = (r22v2 c2.d), (r22v2 c2.d), (r22v9 c2.d) binds: [B:443:0x0775, B:445:0x077b, B:450:0x0795] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x073e, blocks: (B:430:0x0737, B:437:0x074d, B:439:0x0751, B:441:0x0757, B:442:0x0773, B:444:0x0777, B:446:0x077d, B:450:0x0795, B:453:0x07a0, B:455:0x07a4, B:457:0x07aa), top: B:532:0x0737 }] */
    /* JADX WARN: Code duplicated, block: B:455:0x07a4 A[Catch: Exception -> 0x073e, TryCatch #0 {Exception -> 0x073e, blocks: (B:430:0x0737, B:437:0x074d, B:439:0x0751, B:441:0x0757, B:442:0x0773, B:444:0x0777, B:446:0x077d, B:450:0x0795, B:453:0x07a0, B:455:0x07a4, B:457:0x07aa), top: B:532:0x0737 }] */
    /* JADX WARN: Code duplicated, block: B:465:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:471:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:473:0x0806  */
    /* JADX WARN: Code duplicated, block: B:475:0x081c  */
    /* JADX WARN: Code duplicated, block: B:477:0x0820  */
    /* JADX WARN: Code duplicated, block: B:480:0x082c  */
    /* JADX WARN: Code duplicated, block: B:482:0x0835 A[LOOP:15: B:481:0x0833->B:482:0x0835, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:486:0x0848 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:502:0x08b9 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:505:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:508:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:509:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:511:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:513:0x0906 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:516:0x090e  */
    /* JADX WARN: Code duplicated, block: B:519:0x0922 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:523:0x093a A[PHI: r14 r24
      0x093a: PHI (r14v9 ??) = (r14v8 ??), (r14v13 ??), (r14v13 ??), (r14v13 ??) binds: [B:510:0x08fa, B:518:0x0920, B:519:0x0922, B:521:0x0928] A[DONT_GENERATE, DONT_INLINE]
      0x093a: PHI (r24v6 boolean) = (r24v5 boolean), (r24v7 boolean), (r24v7 boolean), (r24v7 boolean) binds: [B:510:0x08fa, B:518:0x0920, B:519:0x0922, B:521:0x0928] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:525:0x0940  */
    /* JADX WARN: Code duplicated, block: B:529:0x0950  */
    /* JADX WARN: Code duplicated, block: B:590:0x06de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x0941 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v100 */
    /* JADX WARN: Type inference failed for: r14v101 */
    /* JADX WARN: Type inference failed for: r14v102 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v89 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r14v90 */
    /* JADX WARN: Type inference failed for: r14v91 */
    /* JADX WARN: Type inference failed for: r14v97 */
    /* JADX WARN: Type inference failed for: r14v98 */
    /* JADX WARN: Type inference failed for: r14v99 */
    /* JADX WARN: Type inference failed for: r29v0, types: [c2.e, c2.f, c2.n] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [boolean] */
    @Override // p048c2.n
    public final void Z() {
        d dVar;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        char c10;
        e.b bVar;
        e.b bVar2;
        boolean z12;
        int i12;
        boolean zF0;
        boolean z13;
        int i13;
        ?? r14;
        boolean z14;
        int i14;
        d dVar2;
        boolean z15;
        ?? r15;
        boolean[] zArr;
        boolean[] zArr2;
        int i15;
        boolean z16;
        int i16;
        int iMax;
        boolean z17;
        int iMax2;
        ?? r10;
        ?? r16;
        int i17;
        ?? r17;
        e.b bVar3;
        e.b bVar4;
        boolean zF1;
        int size;
        int i18;
        boolean z18;
        e eVar;
        ?? r18;
        int i19;
        WeakReference<d> weakReference;
        WeakReference<d> weakReference2;
        WeakReference<d> weakReference3;
        WeakReference<d> weakReference4;
        e eVar2;
        e.b bVar5;
        o oVar;
        o oVar2;
        int iB;
        int iB2;
        int i20;
        ArrayList<e> arrayList;
        o oVar3;
        o oVar4;
        ArrayList arrayList2;
        int i21;
        int i22;
        this.f36430b0 = 0;
        this.f36432c0 = 0;
        this.f36482J0 = false;
        this.f36483K0 = false;
        int size2 = this.f36557v0.size();
        int iMax3 = Math.max(0, v());
        int iMax4 = Math.max(0, p());
        e.b[] bVarArr = this.f36422V;
        e.b bVar6 = bVarArr[1];
        e.b bVar7 = bVarArr[0];
        int i23 = this.f36492y0;
        d dVar3 = this.f36412L;
        d dVar4 = this.f36411K;
        if (i23 == 0 && k.b(this.f36481I0, 1)) {
            b.InterfaceC0658b interfaceC0658b = this.f36493z0;
            e.b[] bVarArr2 = this.f36422V;
            e.b bVar8 = bVarArr2[0];
            e.b bVar9 = bVarArr2[1];
            J();
            ArrayList<e> arrayList3 = this.f36557v0;
            int size3 = arrayList3.size();
            for (int i24 = 0; i24 < size3; i24++) {
                arrayList3.get(i24).J();
            }
            boolean z19 = this.f36473A0;
            if (bVar8 == e.b.FIXED) {
                P(0, v());
            } else {
                dVar4.l(0);
                this.f36430b0 = 0;
            }
            boolean z20 = false;
            int i25 = 0;
            boolean z21 = false;
            while (i25 < size3) {
                e eVar3 = arrayList3.get(i25);
                boolean z22 = z20;
                if (eVar3 instanceof h) {
                    h hVar = (h) eVar3;
                    i22 = i25;
                    if (hVar.f36541z0 == 1) {
                        int i26 = hVar.f36538w0;
                        if (i26 != -1) {
                            hVar.Z(i26);
                        } else if (hVar.f36539x0 != -1 && F()) {
                            hVar.Z(v() - hVar.f36539x0);
                        } else if (F()) {
                            hVar.Z((int) ((hVar.f36537v0 * v()) + 0.5f));
                        }
                        z22 = true;
                    }
                } else {
                    i22 = i25;
                    if ((eVar3 instanceof a) && ((a) eVar3).b0() == 0) {
                        z20 = z22;
                        z21 = true;
                    }
                    i25 = i22 + 1;
                }
                z20 = z22;
                i25 = i22 + 1;
            }
            if (z20) {
                for (int i27 = 0; i27 < size3; i27 = i21 + 1) {
                    e eVar4 = arrayList3.get(i27);
                    if (eVar4 instanceof h) {
                        h hVar2 = (h) eVar4;
                        i21 = i27;
                        if (hVar2.f36541z0 == 1) {
                            h.b(0, hVar2, interfaceC0658b, z19);
                        }
                    } else {
                        i21 = i27;
                    }
                }
            }
            h.b(0, this, interfaceC0658b, z19);
            if (z21) {
                for (int i28 = 0; i28 < size3; i28++) {
                    e eVar5 = arrayList3.get(i28);
                    if (eVar5 instanceof a) {
                        a aVar = (a) eVar5;
                        if (aVar.b0() == 0 && aVar.a0()) {
                            h.b(1, aVar, interfaceC0658b, z19);
                        }
                    }
                }
            }
            if (bVar9 == e.b.FIXED) {
                Q(0, p());
            } else {
                dVar3.l(0);
                this.f36432c0 = 0;
            }
            int i29 = 0;
            boolean z23 = false;
            boolean z24 = false;
            while (i29 < size3) {
                e eVar6 = arrayList3.get(i29);
                int i30 = i29;
                if (eVar6 instanceof h) {
                    h hVar3 = (h) eVar6;
                    if (hVar3.f36541z0 == 0) {
                        int i31 = hVar3.f36538w0;
                        if (i31 != -1) {
                            hVar3.Z(i31);
                        } else if (hVar3.f36539x0 != -1 && G()) {
                            hVar3.Z(p() - hVar3.f36539x0);
                        } else if (G()) {
                            hVar3.Z((int) ((hVar3.f36537v0 * p()) + 0.5f));
                        }
                        z23 = true;
                    }
                } else if ((eVar6 instanceof a) && ((a) eVar6).b0() == 1) {
                    z24 = true;
                }
                i29 = i30 + 1;
            }
            if (z23) {
                for (int i32 = 0; i32 < size3; i32++) {
                    e eVar7 = arrayList3.get(i32);
                    if (eVar7 instanceof h) {
                        h hVar4 = (h) eVar7;
                        if (hVar4.f36541z0 == 0) {
                            h.g(1, hVar4, interfaceC0658b);
                        }
                    }
                }
            }
            h.g(0, this, interfaceC0658b);
            if (z24) {
                for (int i33 = 0; i33 < size3; i33++) {
                    e eVar8 = arrayList3.get(i33);
                    if (eVar8 instanceof a) {
                        a aVar2 = (a) eVar8;
                        if (aVar2.b0() == 1 && aVar2.a0()) {
                            h.g(1, aVar2, interfaceC0658b);
                        }
                    }
                }
            }
            for (int i34 = 0; i34 < size3; i34++) {
                e eVar9 = arrayList3.get(i34);
                if (eVar9.E() && h.a(eVar9)) {
                    e0(eVar9, interfaceC0658b, h.f56546a);
                    if (!(eVar9 instanceof h)) {
                        h.b(0, eVar9, interfaceC0658b, z19);
                        h.g(0, eVar9, interfaceC0658b);
                    } else if (((h) eVar9).f36541z0 == 0) {
                        h.g(0, eVar9, interfaceC0658b);
                    } else {
                        h.b(0, eVar9, interfaceC0658b, z19);
                    }
                }
            }
            for (int i35 = 0; i35 < size2; i35++) {
                e eVar10 = this.f36557v0.get(i35);
                if (eVar10.E() && !(eVar10 instanceof h) && !(eVar10 instanceof a) && !(eVar10 instanceof m) && !eVar10.f36408H) {
                    e.b bVarO = eVar10.o(0);
                    e.b bVarO2 = eVar10.o(1);
                    e.b bVar10 = e.b.MATCH_CONSTRAINT;
                    if (bVarO != bVar10 || eVar10.f36462s == 1 || bVarO2 != bVar10 || eVar10.f36464t == 1) {
                        e0(eVar10, this.f36493z0, new b.a());
                    }
                }
            }
        }
        d dVar5 = this.f36474B0;
        if (size2 > 2 && ((bVar7 == (bVar5 = e.b.WRAP_CONTENT) || bVar6 == bVar5) && k.b(this.f36481I0, 1024))) {
            b.InterfaceC0658b interfaceC0658b2 = this.f36493z0;
            ArrayList<e> arrayList4 = this.f36557v0;
            int size4 = arrayList4.size();
            int i36 = 0;
            while (true) {
                if (i36 >= size4) {
                    dVar = dVar4;
                    int i37 = 0;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    ArrayList arrayList10 = null;
                    while (i37 < size4) {
                        int i38 = i37;
                        e eVar11 = arrayList4.get(i37);
                        ArrayList arrayList11 = arrayList5;
                        e.b[] bVarArr3 = this.f36422V;
                        e.b bVar11 = bVarArr3[0];
                        ArrayList arrayList12 = arrayList6;
                        e.b bVar12 = bVarArr3[1];
                        ArrayList arrayList13 = arrayList7;
                        e.b[] bVarArr4 = eVar11.f36422V;
                        ArrayList arrayList14 = arrayList8;
                        if (!i.b(bVar11, bVar12, bVarArr4[0], bVarArr4[1])) {
                            e0(eVar11, interfaceC0658b2, this.f36489Q0);
                        }
                        boolean z25 = eVar11 instanceof h;
                        if (z25) {
                            h hVar5 = (h) eVar11;
                            if (hVar5.f36541z0 == 0) {
                                ArrayList arrayList15 = arrayList12 == null ? new ArrayList() : arrayList12;
                                arrayList15.add(hVar5);
                                arrayList12 = arrayList15;
                            }
                            if (hVar5.f36541z0 == 1) {
                                ArrayList arrayList16 = arrayList10 == null ? new ArrayList() : arrayList10;
                                arrayList16.add(hVar5);
                                arrayList10 = arrayList16;
                            }
                        }
                        ArrayList arrayList17 = arrayList12;
                        if (!(eVar11 instanceof j)) {
                            arrayList5 = arrayList11;
                            arrayList7 = arrayList13;
                        } else if (eVar11 instanceof a) {
                            a aVar3 = (a) eVar11;
                            if (aVar3.b0() == 0) {
                                arrayList2 = arrayList11 == null ? new ArrayList() : arrayList11;
                                arrayList2.add(aVar3);
                            } else {
                                arrayList2 = arrayList11;
                            }
                            if (aVar3.b0() == 1) {
                                ArrayList arrayList18 = arrayList13 == null ? new ArrayList() : arrayList13;
                                arrayList18.add(aVar3);
                                arrayList7 = arrayList18;
                            } else {
                                arrayList7 = arrayList13;
                            }
                            arrayList5 = arrayList2;
                        } else {
                            j jVar = (j) eVar11;
                            ArrayList arrayList19 = arrayList11 == null ? new ArrayList() : arrayList11;
                            arrayList19.add(jVar);
                            arrayList7 = arrayList13 == null ? new ArrayList() : arrayList13;
                            arrayList7.add(jVar);
                            arrayList5 = arrayList19;
                        }
                        if (eVar11.f36411K.f36397f != null || eVar11.f36413M.f36397f != null || z25 || (eVar11 instanceof a)) {
                            arrayList8 = arrayList14;
                        } else {
                            arrayList8 = arrayList14 == null ? new ArrayList() : arrayList14;
                            arrayList8.add(eVar11);
                        }
                        if (eVar11.f36412L.f36397f == null && eVar11.f36414N.f36397f == null && eVar11.f36415O.f36397f == null && z25 == 0 && !(eVar11 instanceof a)) {
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            ArrayList arrayList20 = arrayList9;
                            arrayList20.add(eVar11);
                            arrayList9 = arrayList20;
                        }
                        i37 = i38 + 1;
                        arrayList6 = arrayList17;
                    }
                    ArrayList<j> arrayList21 = arrayList5;
                    ArrayList arrayList22 = arrayList6;
                    ArrayList<j> arrayList23 = arrayList7;
                    ArrayList arrayList24 = arrayList8;
                    ArrayList<o> arrayList25 = new ArrayList<>();
                    if (arrayList10 != null) {
                        Iterator it = arrayList10.iterator();
                        while (it.hasNext()) {
                            i.a((h) it.next(), 0, arrayList25, null);
                        }
                    }
                    int i39 = 0;
                    o oVar5 = null;
                    if (arrayList21 != null) {
                        for (j jVar2 : arrayList21) {
                            o oVarA = i.a(jVar2, i39, arrayList25, oVar5);
                            jVar2.Z(i39, oVarA, arrayList25);
                            oVarA.a(arrayList25);
                            i39 = 0;
                            oVar5 = null;
                        }
                    }
                    HashSet<d> hashSet = n(d.a.LEFT).f36392a;
                    if (hashSet != null) {
                        Iterator<d> it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            i.a(it2.next().f36395d, 0, arrayList25, null);
                        }
                    }
                    HashSet<d> hashSet2 = n(d.a.RIGHT).f36392a;
                    if (hashSet2 != null) {
                        Iterator<d> it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            i.a(it3.next().f36395d, 0, arrayList25, null);
                        }
                    }
                    HashSet<d> hashSet3 = n(d.a.CENTER).f36392a;
                    if (hashSet3 != null) {
                        Iterator<d> it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            i.a(it4.next().f36395d, 0, arrayList25, null);
                        }
                    }
                    o oVar6 = null;
                    if (arrayList24 != null) {
                        Iterator it5 = arrayList24.iterator();
                        while (it5.hasNext()) {
                            i.a((e) it5.next(), 0, arrayList25, null);
                        }
                    }
                    if (arrayList22 != null) {
                        Iterator it6 = arrayList22.iterator();
                        while (it6.hasNext()) {
                            i.a((h) it6.next(), 1, arrayList25, null);
                        }
                    }
                    int i40 = 1;
                    if (arrayList23 != null) {
                        for (j jVar3 : arrayList23) {
                            o oVarA2 = i.a(jVar3, i40, arrayList25, oVar6);
                            jVar3.Z(i40, oVarA2, arrayList25);
                            oVarA2.a(arrayList25);
                            oVar6 = null;
                            i40 = 1;
                        }
                    }
                    HashSet<d> hashSet4 = n(d.a.TOP).f36392a;
                    if (hashSet4 != null) {
                        Iterator<d> it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            i.a(it7.next().f36395d, 1, arrayList25, null);
                        }
                    }
                    HashSet<d> hashSet5 = n(d.a.BASELINE).f36392a;
                    if (hashSet5 != null) {
                        Iterator<d> it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            i.a(it8.next().f36395d, 1, arrayList25, null);
                        }
                    }
                    HashSet<d> hashSet6 = n(d.a.BOTTOM).f36392a;
                    if (hashSet6 != null) {
                        Iterator<d> it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            i.a(it9.next().f36395d, 1, arrayList25, null);
                        }
                    }
                    HashSet<d> hashSet7 = n(d.a.CENTER).f36392a;
                    if (hashSet7 != null) {
                        Iterator<d> it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            i.a(it10.next().f36395d, 1, arrayList25, null);
                        }
                    }
                    if (arrayList9 != null) {
                        Iterator it11 = arrayList9.iterator();
                        while (it11.hasNext()) {
                            i.a((e) it11.next(), 1, arrayList25, null);
                        }
                    }
                    int i41 = 0;
                    while (i41 < size4) {
                        e eVar12 = arrayList4.get(i41);
                        e.b[] bVarArr5 = eVar12.f36422V;
                        e.b bVar13 = bVarArr5[0];
                        e.b bVar14 = e.b.MATCH_CONSTRAINT;
                        if (bVar13 == bVar14 && bVarArr5[1] == bVar14) {
                            int i42 = eVar12.f36465t0;
                            int size5 = arrayList25.size();
                            int i43 = 0;
                            while (true) {
                                if (i43 >= size5) {
                                    i20 = i41;
                                    arrayList = arrayList4;
                                    oVar3 = null;
                                    break;
                                }
                                i20 = i41;
                                oVar3 = arrayList25.get(i43);
                                arrayList = arrayList4;
                                if (i42 == oVar3.f56555b) {
                                    break;
                                }
                                i43++;
                                arrayList4 = arrayList;
                                i41 = i20;
                            }
                            int i44 = eVar12.f36467u0;
                            int size6 = arrayList25.size();
                            int i45 = 0;
                            while (true) {
                                if (i45 >= size6) {
                                    oVar4 = null;
                                    break;
                                }
                                oVar4 = arrayList25.get(i45);
                                if (i44 == oVar4.f56555b) {
                                    break;
                                } else {
                                    i45++;
                                }
                            }
                            if (oVar3 != null && oVar4 != null) {
                                oVar3.c(0, oVar4);
                                oVar4.f56556c = 2;
                                arrayList25.remove(oVar3);
                            }
                        } else {
                            i20 = i41;
                            arrayList = arrayList4;
                        }
                        i41 = i20 + 1;
                        arrayList4 = arrayList;
                    }
                    if (arrayList25.size() > 1) {
                        if (this.f36422V[0] == e.b.WRAP_CONTENT) {
                            oVar = null;
                            int i46 = 0;
                            for (o oVar7 : arrayList25) {
                                if (oVar7.f56556c != 1 && (iB2 = oVar7.b(dVar5, 0)) > i46) {
                                    oVar = oVar7;
                                    i46 = iB2;
                                }
                            }
                            if (oVar != null) {
                                S(e.b.FIXED);
                                W(i46);
                            } else {
                                oVar = null;
                            }
                        } else {
                            oVar = null;
                        }
                        if (this.f36422V[1] == e.b.WRAP_CONTENT) {
                            oVar2 = null;
                            int i47 = 0;
                            for (o oVar8 : arrayList25) {
                                if (oVar8.f56556c != 0 && (iB = oVar8.b(dVar5, 1)) > i47) {
                                    oVar2 = oVar8;
                                    i47 = iB;
                                }
                            }
                            if (oVar2 != null) {
                                U(e.b.FIXED);
                                R(i47);
                            } else {
                                oVar2 = null;
                            }
                        } else {
                            oVar2 = null;
                        }
                        if (oVar != null || oVar2 != null) {
                            e.b bVar15 = e.b.WRAP_CONTENT;
                            if (bVar7 == bVar15) {
                                if (iMax3 >= v() || iMax3 <= 0) {
                                    iMax3 = v();
                                } else {
                                    W(iMax3);
                                    this.f36482J0 = true;
                                }
                            }
                            if (bVar6 == bVar15) {
                                if (iMax4 >= p() || iMax4 <= 0) {
                                    iMax4 = p();
                                } else {
                                    R(iMax4);
                                    this.f36483K0 = true;
                                }
                            }
                            i10 = iMax4;
                            i11 = iMax3;
                            z10 = true;
                            break;
                        }
                    }
                } else {
                    e eVar13 = arrayList4.get(i36);
                    e.b[] bVarArr6 = this.f36422V;
                    e.b bVar16 = bVarArr6[0];
                    e.b bVar17 = bVarArr6[1];
                    int i48 = i36;
                    e.b[] bVarArr7 = eVar13.f36422V;
                    dVar = dVar4;
                    if (i.b(bVar16, bVar17, bVarArr7[0], bVarArr7[1]) && !(eVar13 instanceof g)) {
                        i36 = i48 + 1;
                        dVar4 = dVar;
                    }
                }
            }
            if (!f0(64) || f0(128)) {
                z11 = true;
            } else {
                z11 = false;
            }
            dVar5.getClass();
            dVar5.f23341h = false;
            if (this.f36481I0 == 0 && z11) {
                c10 = 1;
                dVar5.f23341h = true;
            } else {
                c10 = 1;
            }
            ArrayList<e> arrayList26 = this.f36557v0;
            e.b[] bVarArr8 = this.f36422V;
            bVar = bVarArr8[0];
            bVar2 = e.b.WRAP_CONTENT;
            if (bVar != bVar2 || bVarArr8[c10] == bVar2) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f36477E0 = 0;
            this.f36478F0 = 0;
            for (i12 = 0; i12 < size2; i12++) {
                eVar2 = this.f36557v0.get(i12);
                if (eVar2 instanceof n) {
                    ((n) eVar2).Z();
                }
            }
            zF0 = f0(64);
            z13 = z10;
            i13 = 0;
            r14 = 1;
            while (r14 != 0) {
                i14 = i13 + 1;
                try {
                    dVar5.t();
                    this.f36477E0 = 0;
                    this.f36478F0 = 0;
                    l(dVar5);
                    for (i19 = 0; i19 < size2; i19++) {
                        this.f36557v0.get(i19).l(dVar5);
                    }
                    b0(dVar5);
                    try {
                        weakReference = this.f36484L0;
                        if (weakReference != null || weakReference.get() == null) {
                            dVar2 = dVar3;
                            z15 = z13;
                        } else {
                            d dVar6 = this.f36484L0.get();
                            g gVarK = dVar5.k(dVar3);
                            d dVar7 = this.f36474B0;
                            dVar2 = dVar3;
                            z15 = z13;
                            try {
                                dVar7.f(dVar7.k(dVar6), gVarK, 0, 5);
                                this.f36484L0 = null;
                            } catch (Exception e10) {
                                e = e10;
                                r18 = 1;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                r15 = r18;
                                zArr = k.f36545a;
                                if (r15 != 0) {
                                    zArr[2] = false;
                                    zF1 = f0(64);
                                    Y(dVar5, zF1);
                                    size = this.f36557v0.size();
                                    i18 = 0;
                                    z18 = false;
                                    while (i18 < size) {
                                        boolean[] zArr3 = zArr;
                                        eVar = this.f36557v0.get(i18);
                                        eVar.Y(dVar5, zF1);
                                        int i49 = i18;
                                        boolean z26 = zF1;
                                        if (eVar.f36441h == -1) {
                                            z18 = true;
                                        } else {
                                            z18 = true;
                                        }
                                        i18 = i49 + 1;
                                        zArr = zArr3;
                                        zF1 = z26;
                                        z18 = z18;
                                    }
                                    zArr2 = zArr;
                                    z16 = z18;
                                } else {
                                    zArr2 = zArr;
                                    Y(dVar5, zF0);
                                    for (i15 = 0; i15 < size2; i15++) {
                                        this.f36557v0.get(i15).Y(dVar5, zF0);
                                    }
                                    z16 = false;
                                }
                                if (z12) {
                                    i16 = size2;
                                } else {
                                    i16 = size2;
                                }
                                iMax = Math.max(this.f36436e0, v());
                                z17 = z16;
                                if (iMax > v()) {
                                    W(iMax);
                                    this.f36422V[0] = e.b.FIXED;
                                    z17 = true;
                                    z15 = true;
                                }
                                iMax2 = Math.max(this.f36438f0, p());
                                if (iMax2 > p()) {
                                    R(iMax2);
                                    r10 = 1;
                                    this.f36422V[1] = e.b.FIXED;
                                    r16 = 1;
                                    z15 = true;
                                } else {
                                    r10 = 1;
                                    r16 = z17;
                                }
                                if (z15) {
                                    z13 = z15;
                                    i17 = 8;
                                    r17 = r16;
                                } else {
                                    bVar3 = this.f36422V[0];
                                    bVar4 = e.b.WRAP_CONTENT;
                                    r16 = r16;
                                    r16 = r16;
                                    if (bVar3 == bVar4) {
                                        r16 = r16;
                                        if (v() > i11) {
                                            this.f36482J0 = r10;
                                            this.f36422V[0] = e.b.FIXED;
                                            W(i11);
                                            ?? r19 = r10;
                                            z15 = r19 == true ? 1 : 0;
                                            r16 = r19;
                                        }
                                    }
                                    if (this.f36422V[r10] == bVar4) {
                                        z13 = z15;
                                        i17 = 8;
                                        r17 = r16;
                                    } else {
                                        z13 = z15;
                                        i17 = 8;
                                        r17 = r16;
                                    }
                                }
                                if (i14 > i17) {
                                    r17 = 0;
                                }
                                i13 = i14;
                                dVar3 = dVar2;
                                size2 = i16;
                                r14 = r17;
                            }
                        }
                        weakReference2 = this.f36486N0;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            d dVar8 = this.f36486N0.get();
                            g gVarK2 = dVar5.k(this.f36414N);
                            d dVar9 = this.f36474B0;
                            dVar9.f(gVarK2, dVar9.k(dVar8), 0, 5);
                            this.f36486N0 = null;
                        }
                        weakReference3 = this.f36485M0;
                        if (weakReference3 != null || weakReference3.get() == null) {
                            weakReference4 = this.f36487O0;
                            if (weakReference4 == null && weakReference4.get() != null) {
                                d dVar10 = this.f36487O0.get();
                                g gVarK3 = dVar5.k(this.f36413M);
                                try {
                                    d dVar11 = this.f36474B0;
                                    dVar11.f(gVarK3, dVar11.k(dVar10), 0, 5);
                                    try {
                                        this.f36487O0 = null;
                                    } catch (Exception e11) {
                                        e = e11;
                                        r18 = 1;
                                        e.printStackTrace();
                                        System.out.println("EXCEPTION : " + e);
                                        r15 = r18;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    r18 = 1;
                                    e.printStackTrace();
                                    System.out.println("EXCEPTION : " + e);
                                    r15 = r18;
                                    zArr = k.f36545a;
                                    if (r15 != 0) {
                                        zArr[2] = false;
                                        zF1 = f0(64);
                                        Y(dVar5, zF1);
                                        size = this.f36557v0.size();
                                        i18 = 0;
                                        z18 = false;
                                        while (i18 < size) {
                                            boolean[] zArr4 = zArr;
                                            eVar = this.f36557v0.get(i18);
                                            eVar.Y(dVar5, zF1);
                                            int i410 = i18;
                                            boolean z27 = zF1;
                                            if (eVar.f36441h == -1) {
                                                z18 = true;
                                            } else {
                                                z18 = true;
                                            }
                                            i18 = i410 + 1;
                                            zArr = zArr4;
                                            zF1 = z27;
                                            z18 = z18;
                                        }
                                        zArr2 = zArr;
                                        z16 = z18;
                                    } else {
                                        zArr2 = zArr;
                                        Y(dVar5, zF0);
                                        while (i15 < size2) {
                                            this.f36557v0.get(i15).Y(dVar5, zF0);
                                        }
                                        z16 = false;
                                    }
                                    if (z12) {
                                        i16 = size2;
                                    } else {
                                        i16 = size2;
                                    }
                                    iMax = Math.max(this.f36436e0, v());
                                    z17 = z16;
                                    if (iMax > v()) {
                                        W(iMax);
                                        this.f36422V[0] = e.b.FIXED;
                                        z17 = true;
                                        z15 = true;
                                    }
                                    iMax2 = Math.max(this.f36438f0, p());
                                    if (iMax2 > p()) {
                                        R(iMax2);
                                        r10 = 1;
                                        this.f36422V[1] = e.b.FIXED;
                                        r16 = 1;
                                        z15 = true;
                                    } else {
                                        r10 = 1;
                                        r16 = z17;
                                    }
                                    if (z15) {
                                        bVar3 = this.f36422V[0];
                                        bVar4 = e.b.WRAP_CONTENT;
                                        r16 = r16;
                                        r16 = r16;
                                        if (bVar3 == bVar4) {
                                            r16 = r16;
                                            if (v() > i11) {
                                                this.f36482J0 = r10;
                                                this.f36422V[0] = e.b.FIXED;
                                                W(i11);
                                                ?? r110 = r10;
                                                z15 = r110 == true ? 1 : 0;
                                                r16 = r110;
                                            }
                                        }
                                        if (this.f36422V[r10] == bVar4) {
                                            z13 = z15;
                                            i17 = 8;
                                            r17 = r16;
                                        } else {
                                            z13 = z15;
                                            i17 = 8;
                                            r17 = r16;
                                        }
                                    } else {
                                        z13 = z15;
                                        i17 = 8;
                                        r17 = r16;
                                    }
                                    if (i14 > i17) {
                                        r17 = 0;
                                    }
                                    i13 = i14;
                                    dVar3 = dVar2;
                                    size2 = i16;
                                    r14 = r17;
                                }
                            }
                            dVar5.p();
                            r15 = 1;
                        } else {
                            d dVar12 = this.f36485M0.get();
                            d dVar13 = dVar;
                            try {
                                g gVarK4 = dVar5.k(dVar13);
                                d dVar14 = this.f36474B0;
                                dVar = dVar13;
                                dVar14.f(dVar14.k(dVar12), gVarK4, 0, 5);
                                this.f36485M0 = null;
                                weakReference4 = this.f36487O0;
                                if (weakReference4 == null) {
                                }
                                dVar5.p();
                                r15 = 1;
                            } catch (Exception e13) {
                                e = e13;
                                dVar = dVar13;
                                r18 = 1;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                r15 = r18;
                                zArr = k.f36545a;
                                if (r15 != 0) {
                                    zArr[2] = false;
                                    zF1 = f0(64);
                                    Y(dVar5, zF1);
                                    size = this.f36557v0.size();
                                    i18 = 0;
                                    z18 = false;
                                    while (i18 < size) {
                                        boolean[] zArr5 = zArr;
                                        eVar = this.f36557v0.get(i18);
                                        eVar.Y(dVar5, zF1);
                                        int i411 = i18;
                                        boolean z28 = zF1;
                                        if (eVar.f36441h == -1) {
                                            z18 = true;
                                        } else {
                                            z18 = true;
                                        }
                                        i18 = i411 + 1;
                                        zArr = zArr5;
                                        zF1 = z28;
                                        z18 = z18;
                                    }
                                    zArr2 = zArr;
                                    z16 = z18;
                                } else {
                                    zArr2 = zArr;
                                    Y(dVar5, zF0);
                                    while (i15 < size2) {
                                        this.f36557v0.get(i15).Y(dVar5, zF0);
                                    }
                                    z16 = false;
                                }
                                if (z12) {
                                    i16 = size2;
                                } else {
                                    i16 = size2;
                                }
                                iMax = Math.max(this.f36436e0, v());
                                z17 = z16;
                                if (iMax > v()) {
                                    W(iMax);
                                    this.f36422V[0] = e.b.FIXED;
                                    z17 = true;
                                    z15 = true;
                                }
                                iMax2 = Math.max(this.f36438f0, p());
                                if (iMax2 > p()) {
                                    R(iMax2);
                                    r10 = 1;
                                    this.f36422V[1] = e.b.FIXED;
                                    r16 = 1;
                                    z15 = true;
                                } else {
                                    r10 = 1;
                                    r16 = z17;
                                }
                                if (z15) {
                                    bVar3 = this.f36422V[0];
                                    bVar4 = e.b.WRAP_CONTENT;
                                    r16 = r16;
                                    r16 = r16;
                                    if (bVar3 == bVar4) {
                                        r16 = r16;
                                        if (v() > i11) {
                                            this.f36482J0 = r10;
                                            this.f36422V[0] = e.b.FIXED;
                                            W(i11);
                                            ?? r111 = r10;
                                            z15 = r111 == true ? 1 : 0;
                                            r16 = r111;
                                        }
                                    }
                                    if (this.f36422V[r10] == bVar4) {
                                        z13 = z15;
                                        i17 = 8;
                                        r17 = r16;
                                    } else {
                                        z13 = z15;
                                        i17 = 8;
                                        r17 = r16;
                                    }
                                } else {
                                    z13 = z15;
                                    i17 = 8;
                                    r17 = r16;
                                }
                                if (i14 > i17) {
                                    r17 = 0;
                                }
                                i13 = i14;
                                dVar3 = dVar2;
                                size2 = i16;
                                r14 = r17;
                            }
                        }
                    } catch (Exception e14) {
                        e = e14;
                        dVar2 = dVar3;
                        z15 = z13;
                    }
                } catch (Exception e15) {
                    e = e15;
                    dVar2 = dVar3;
                    z15 = z13;
                    r18 = r14;
                }
                zArr = k.f36545a;
                if (r15 != 0) {
                    zArr[2] = false;
                    zF1 = f0(64);
                    Y(dVar5, zF1);
                    size = this.f36557v0.size();
                    i18 = 0;
                    z18 = false;
                    while (i18 < size) {
                        boolean[] zArr6 = zArr;
                        eVar = this.f36557v0.get(i18);
                        eVar.Y(dVar5, zF1);
                        int i412 = i18;
                        boolean z29 = zF1;
                        if (eVar.f36441h == -1 || eVar.f36443i != -1) {
                            z18 = true;
                        }
                        i18 = i412 + 1;
                        zArr = zArr6;
                        zF1 = z29;
                        z18 = z18;
                    }
                    zArr2 = zArr;
                    z16 = z18;
                } else {
                    zArr2 = zArr;
                    Y(dVar5, zF0);
                    while (i15 < size2) {
                        this.f36557v0.get(i15).Y(dVar5, zF0);
                    }
                    z16 = false;
                }
                if (z12 || i14 >= 8 || !zArr2[2]) {
                    i16 = size2;
                } else {
                    int i50 = 0;
                    int iMax5 = 0;
                    int iMax6 = 0;
                    while (i50 < size2) {
                        e eVar14 = this.f36557v0.get(i50);
                        iMax6 = Math.max(iMax6, eVar14.v() + eVar14.f36430b0);
                        iMax5 = Math.max(iMax5, eVar14.p() + eVar14.f36432c0);
                        i50++;
                        size2 = size2;
                    }
                    i16 = size2;
                    int iMax7 = Math.max(this.f36436e0, iMax6);
                    int iMax8 = Math.max(this.f36438f0, iMax5);
                    e.b bVar18 = e.b.WRAP_CONTENT;
                    z16 = z16;
                    if (bVar7 == bVar18) {
                        z16 = z16;
                        if (v() < iMax7) {
                            W(iMax7);
                            this.f36422V[0] = bVar18;
                            z16 = true;
                            z15 = true;
                        }
                    }
                    if (bVar6 == bVar18 && p() < iMax8) {
                        R(iMax8);
                        this.f36422V[1] = bVar18;
                        z16 = true;
                        z15 = true;
                    }
                }
                iMax = Math.max(this.f36436e0, v());
                z17 = z16;
                if (iMax > v()) {
                    W(iMax);
                    this.f36422V[0] = e.b.FIXED;
                    z17 = true;
                    z15 = true;
                }
                iMax2 = Math.max(this.f36438f0, p());
                if (iMax2 > p()) {
                    R(iMax2);
                    r10 = 1;
                    this.f36422V[1] = e.b.FIXED;
                    r16 = 1;
                    z15 = true;
                } else {
                    r10 = 1;
                    r16 = z17;
                }
                if (z15) {
                    bVar3 = this.f36422V[0];
                    bVar4 = e.b.WRAP_CONTENT;
                    r16 = r16;
                    r16 = r16;
                    if (bVar3 == bVar4 && i11 > 0) {
                        r16 = r16;
                        if (v() > i11) {
                            this.f36482J0 = r10;
                            this.f36422V[0] = e.b.FIXED;
                            W(i11);
                            ?? r112 = r10;
                            z15 = r112 == true ? 1 : 0;
                            r16 = r112;
                        }
                    }
                    if (this.f36422V[r10] == bVar4 || i10 <= 0 || p() <= i10) {
                        z13 = z15;
                        i17 = 8;
                        r17 = r16;
                    } else {
                        this.f36483K0 = r10;
                        this.f36422V[r10] = e.b.FIXED;
                        R(i10);
                        i17 = 8;
                        z13 = true;
                        r17 = 1;
                    }
                } else {
                    z13 = z15;
                    i17 = 8;
                    r17 = r16;
                }
                if (i14 > i17) {
                    r17 = 0;
                }
                i13 = i14;
                dVar3 = dVar2;
                size2 = i16;
                r14 = r17;
            }
            z14 = z13;
            this.f36557v0 = arrayList26;
            if (z14) {
                e.b[] bVarArr9 = this.f36422V;
                bVarArr9[0] = bVar7;
                bVarArr9[1] = bVar6;
            }
            K(dVar5.f23345m);
        }
        dVar = dVar4;
        i10 = iMax4;
        i11 = iMax3;
        z10 = false;
        if (f0(64)) {
            z11 = true;
        } else {
            z11 = true;
        }
        dVar5.getClass();
        dVar5.f23341h = false;
        if (this.f36481I0 == 0) {
            c10 = 1;
        } else {
            c10 = 1;
        }
        ArrayList<e> arrayList27 = this.f36557v0;
        e.b[] bVarArr10 = this.f36422V;
        bVar = bVarArr10[0];
        bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2) {
            z12 = true;
        } else {
            z12 = true;
        }
        this.f36477E0 = 0;
        this.f36478F0 = 0;
        while (i12 < size2) {
            eVar2 = this.f36557v0.get(i12);
            if (eVar2 instanceof n) {
                ((n) eVar2).Z();
            }
        }
        zF0 = f0(64);
        z13 = z10;
        i13 = 0;
        r14 = 1;
        while (r14 != 0) {
            i14 = i13 + 1;
            dVar5.t();
            this.f36477E0 = 0;
            this.f36478F0 = 0;
            l(dVar5);
            while (i19 < size2) {
                this.f36557v0.get(i19).l(dVar5);
            }
            b0(dVar5);
            weakReference = this.f36484L0;
            if (weakReference != null) {
                dVar2 = dVar3;
                z15 = z13;
                weakReference2 = this.f36486N0;
                if (weakReference2 != null) {
                    d dVar15 = this.f36486N0.get();
                    g gVarK5 = dVar5.k(this.f36414N);
                    d dVar16 = this.f36474B0;
                    dVar16.f(gVarK5, dVar16.k(dVar15), 0, 5);
                    this.f36486N0 = null;
                }
                weakReference3 = this.f36485M0;
                if (weakReference3 != null) {
                    weakReference4 = this.f36487O0;
                    if (weakReference4 == null) {
                    }
                    dVar5.p();
                    r15 = 1;
                } else {
                    weakReference4 = this.f36487O0;
                    if (weakReference4 == null) {
                    }
                    dVar5.p();
                    r15 = 1;
                }
            } else {
                dVar2 = dVar3;
                z15 = z13;
                weakReference2 = this.f36486N0;
                if (weakReference2 != null) {
                    d dVar17 = this.f36486N0.get();
                    g gVarK6 = dVar5.k(this.f36414N);
                    d dVar18 = this.f36474B0;
                    dVar18.f(gVarK6, dVar18.k(dVar17), 0, 5);
                    this.f36486N0 = null;
                }
                weakReference3 = this.f36485M0;
                if (weakReference3 != null) {
                    weakReference4 = this.f36487O0;
                    if (weakReference4 == null) {
                    }
                    dVar5.p();
                    r15 = 1;
                } else {
                    weakReference4 = this.f36487O0;
                    if (weakReference4 == null) {
                    }
                    dVar5.p();
                    r15 = 1;
                }
            }
            zArr = k.f36545a;
            if (r15 != 0) {
                zArr[2] = false;
                zF1 = f0(64);
                Y(dVar5, zF1);
                size = this.f36557v0.size();
                i18 = 0;
                z18 = false;
                while (i18 < size) {
                    boolean[] zArr7 = zArr;
                    eVar = this.f36557v0.get(i18);
                    eVar.Y(dVar5, zF1);
                    int i413 = i18;
                    boolean z210 = zF1;
                    if (eVar.f36441h == -1) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    i18 = i413 + 1;
                    zArr = zArr7;
                    zF1 = z210;
                    z18 = z18;
                }
                zArr2 = zArr;
                z16 = z18;
            } else {
                zArr2 = zArr;
                Y(dVar5, zF0);
                while (i15 < size2) {
                    this.f36557v0.get(i15).Y(dVar5, zF0);
                }
                z16 = false;
            }
            if (z12) {
                i16 = size2;
            } else {
                i16 = size2;
            }
            iMax = Math.max(this.f36436e0, v());
            z17 = z16;
            if (iMax > v()) {
                W(iMax);
                this.f36422V[0] = e.b.FIXED;
                z17 = true;
                z15 = true;
            }
            iMax2 = Math.max(this.f36438f0, p());
            if (iMax2 > p()) {
                R(iMax2);
                r10 = 1;
                this.f36422V[1] = e.b.FIXED;
                r16 = 1;
                z15 = true;
            } else {
                r10 = 1;
                r16 = z17;
            }
            if (z15) {
                bVar3 = this.f36422V[0];
                bVar4 = e.b.WRAP_CONTENT;
                r16 = r16;
                r16 = r16;
                if (bVar3 == bVar4) {
                    r16 = r16;
                    if (v() > i11) {
                        this.f36482J0 = r10;
                        this.f36422V[0] = e.b.FIXED;
                        W(i11);
                        ?? r113 = r10;
                        z15 = r113 == true ? 1 : 0;
                        r16 = r113;
                    }
                }
                if (this.f36422V[r10] == bVar4) {
                    z13 = z15;
                    i17 = 8;
                    r17 = r16;
                } else {
                    z13 = z15;
                    i17 = 8;
                    r17 = r16;
                }
            } else {
                z13 = z15;
                i17 = 8;
                r17 = r16;
            }
            if (i14 > i17) {
                r17 = 0;
            }
            i13 = i14;
            dVar3 = dVar2;
            size2 = i16;
            r14 = r17;
        }
        z14 = z13;
        this.f36557v0 = arrayList27;
        if (z14) {
            e.b[] bVarArr11 = this.f36422V;
            bVarArr11[0] = bVar7;
            bVarArr11[1] = bVar6;
        }
        K(dVar5.f23345m);
    }

    public final void a0(e eVar, int i10) {
        if (i10 == 0) {
            int i11 = this.f36477E0 + 1;
            c[] cVarArr = this.f36480H0;
            if (i11 >= cVarArr.length) {
                this.f36480H0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
            }
            c[] cVarArr2 = this.f36480H0;
            int i12 = this.f36477E0;
            cVarArr2[i12] = new c(eVar, 0, this.f36473A0);
            this.f36477E0 = i12 + 1;
            return;
        }
        if (i10 == 1) {
            int i13 = this.f36478F0 + 1;
            c[] cVarArr3 = this.f36479G0;
            if (i13 >= cVarArr3.length) {
                this.f36479G0 = (c[]) Arrays.copyOf(cVarArr3, cVarArr3.length * 2);
            }
            c[] cVarArr4 = this.f36479G0;
            int i14 = this.f36478F0;
            cVarArr4[i14] = new c(eVar, 1, this.f36473A0);
            this.f36478F0 = i14 + 1;
        }
    }

    public final void b0(d dVar) {
        f fVar;
        d dVar2;
        boolean zF0 = f0(64);
        f(dVar, zF0);
        int size = this.f36557v0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.f36557v0.get(i10);
            boolean[] zArr = eVar.f36421U;
            zArr[0] = false;
            zArr[1] = false;
            if (eVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                e eVar2 = this.f36557v0.get(i11);
                if (eVar2 instanceof a) {
                    a aVar = (a) eVar2;
                    for (int i12 = 0; i12 < aVar.f36544w0; i12++) {
                        e eVar3 = aVar.f36543v0[i12];
                        if (aVar.f36374y0 || eVar3.g()) {
                            int i13 = aVar.f36373x0;
                            if (i13 == 0 || i13 == 1) {
                                eVar3.f36421U[0] = true;
                            } else if (i13 == 2 || i13 == 3) {
                                eVar3.f36421U[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet<e> hashSet = this.f36488P0;
        hashSet.clear();
        for (int i14 = 0; i14 < size; i14++) {
            e eVar4 = this.f36557v0.get(i14);
            eVar4.getClass();
            boolean z11 = eVar4 instanceof m;
            if (z11 || (eVar4 instanceof h)) {
                if (z11) {
                    hashSet.add(eVar4);
                } else {
                    eVar4.f(dVar, zF0);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator<e> it = hashSet.iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                for (int i15 = 0; i15 < mVar.f36544w0; i15++) {
                    if (hashSet.contains(mVar.f36543v0[i15])) {
                        mVar.f(dVar, zF0);
                        hashSet.remove(mVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator<e> it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    it2.next().f(dVar, zF0);
                }
                hashSet.clear();
            }
        }
        if (d.f23333q) {
            HashSet<e> hashSet2 = new HashSet<>();
            for (int i16 = 0; i16 < size; i16++) {
                e eVar5 = this.f36557v0.get(i16);
                eVar5.getClass();
                if (!(eVar5 instanceof m) && !(eVar5 instanceof h)) {
                    hashSet2.add(eVar5);
                }
            }
            fVar = this;
            dVar2 = dVar;
            fVar.e(this, dVar2, hashSet2, this.f36422V[0] == e.b.WRAP_CONTENT ? 0 : 1, false);
            for (e eVar6 : hashSet2) {
                k.a(fVar, dVar2, eVar6);
                eVar6.f(dVar2, zF0);
            }
        } else {
            fVar = this;
            dVar2 = dVar;
            for (int i17 = 0; i17 < size; i17++) {
                e eVar7 = fVar.f36557v0.get(i17);
                if (eVar7 instanceof f) {
                    e.b[] bVarArr = eVar7.f36422V;
                    e.b bVar = bVarArr[0];
                    e.b bVar2 = bVarArr[1];
                    e.b bVar3 = e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        eVar7.S(e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        eVar7.U(e.b.FIXED);
                    }
                    eVar7.f(dVar2, zF0);
                    if (bVar == bVar3) {
                        eVar7.S(bVar);
                    }
                    if (bVar2 == bVar3) {
                        eVar7.U(bVar2);
                    }
                } else {
                    k.a(fVar, dVar2, eVar7);
                    if (!(eVar7 instanceof m) && !(eVar7 instanceof h)) {
                        eVar7.f(dVar2, zF0);
                    }
                }
            }
        }
        if (fVar.f36477E0 > 0) {
            b.a(fVar, dVar2, null, 0);
        }
        if (fVar.f36478F0 > 0) {
            b.a(fVar, dVar2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    public final boolean c0(int i10, boolean z10) {
        boolean z11;
        e.b bVar;
        e eVar = this.f36491x0;
        f fVar = eVar.f56526a;
        boolean z12 = false;
        e.b bVarO = fVar.o(0);
        e.b bVarO2 = fVar.o(1);
        int iW = fVar.w();
        int iX = fVar.x();
        ArrayList<p> arrayList = eVar.f56530e;
        if (z10 && (bVarO == (bVar = e.b.WRAP_CONTENT) || bVarO2 == bVar)) {
            for (p pVar : arrayList) {
                if (pVar.f56564f == i10 && !pVar.k()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarO == e.b.WRAP_CONTENT) {
                    fVar.S(e.b.FIXED);
                    fVar.W(eVar.d(fVar, 0));
                    fVar.f36433d.f56563e.d(fVar.v());
                }
            } else if (z10 && bVarO2 == e.b.WRAP_CONTENT) {
                fVar.U(e.b.FIXED);
                fVar.R(eVar.d(fVar, 1));
                fVar.f36435e.f56563e.d(fVar.p());
            }
        }
        if (i10 == 0) {
            e.b bVar2 = fVar.f36422V[0];
            if (bVar2 == e.b.FIXED || bVar2 == e.b.MATCH_PARENT) {
                int iV = fVar.v() + iW;
                fVar.f36433d.f56567i.d(iV);
                fVar.f36433d.f56563e.d(iV - iW);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            e.b bVar3 = fVar.f36422V[1];
            if (bVar3 == e.b.FIXED || bVar3 == e.b.MATCH_PARENT) {
                int iP = fVar.p() + iX;
                fVar.f36435e.f56567i.d(iP);
                fVar.f36435e.f56563e.d(iP - iX);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        eVar.g();
        for (p pVar2 : arrayList) {
            if (pVar2.f56564f == i10 && (pVar2.f56560b != fVar || pVar2.f56565g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : arrayList) {
            if (pVar3.f56564f == i10 && (z11 || pVar3.f56560b != fVar)) {
                if (!pVar3.f56566h.f56543j || !pVar3.f56567i.f56543j || (!(pVar3 instanceof c) && !pVar3.f56563e.f56543j)) {
                    fVar.S(bVarO);
                    fVar.U(bVarO2);
                    return z12;
                }
            }
        }
        z12 = true;
        fVar.S(bVarO);
        fVar.U(bVarO2);
        return z12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v59, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v60, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v62, types: [int] */
    /* JADX WARN: Type inference failed for: r10v77 */
    /* JADX WARN: Type inference failed for: r10v92 */
    /* JADX WARN: Type inference failed for: r13v30, types: [d2.e] */
    /* JADX WARN: Type inference failed for: r15v20, types: [c2.e, c2.f, c2.n] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        char c10;
        float f10;
        int i17;
        int i18;
        int i19;
        boolean zC0;
        ArrayList<e> arrayList;
        int i20;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        l lVar;
        n nVar;
        int i21;
        int i22;
        boolean zC1;
        ?? r10;
        boolean z15;
        boolean z16;
        this.f36475C0 = i15;
        this.f36476D0 = i16;
        b bVar = this.f36490w0;
        bVar.getClass();
        b.InterfaceC0658b interfaceC0658b = this.f36493z0;
        int size = this.f36557v0.size();
        int iV = v();
        int iP = p();
        boolean zB = k.b(i10, 128);
        char c11 = 0;
        char c12 = (zB || k.b(i10, 64)) ? (char) 1 : (char) 0;
        if (c12 != 0) {
            int i23 = 0;
            while (true) {
                if (i23 < size) {
                    e eVar = this.f36557v0.get(i23);
                    f10 = 0.0f;
                    e.b[] bVarArr = eVar.f36422V;
                    e.b bVar2 = bVarArr[c11];
                    c10 = c11;
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    char c13 = ((bVar2 == bVar3 ? (char) 1 : c10) == 0 || (bVarArr[1] == bVar3 ? (char) 1 : c10) == 0 || eVar.f36426Z <= 0.0f) ? c10 : (char) 1;
                    if ((!eVar.C() || c13 == 0) && !((eVar.D() && c13 != 0) || (eVar instanceof m) || eVar.C() || eVar.D())) {
                        i23++;
                        c11 = c10;
                    } else {
                        c12 = c10;
                    }
                } else {
                    c10 = c11;
                    f10 = 0.0f;
                }
            }
        } else {
            c10 = c11;
            f10 = 0.0f;
        }
        int i24 = c12 & (((i11 == 1073741824 && i13 == 1073741824) || zB) ? (char) 1 : c10);
        if (i24 != 0) {
            int iMin = Math.min(this.f36404D[c10], i12);
            int iMin2 = Math.min(this.f36404D[1], i14);
            if (i11 == 1073741824 && v() != iMin) {
                W(iMin);
                this.f36491x0.f56527b = true;
            }
            if (i13 == 1073741824 && p() != iMin2) {
                R(iMin2);
                this.f36491x0.f56527b = true;
            }
            ?? r13 = this.f36491x0;
            if (i11 == 1073741824 && i13 == 1073741824) {
                boolean z17 = r13.f56527b;
                ?? r15 = r13.f56526a;
                if (z17 || r13.f56528c) {
                    for (e eVar2 : r15.f36557v0) {
                        eVar2.m();
                        eVar2.f36427a = c10;
                        eVar2.f36433d.n();
                        eVar2.f36435e.m();
                    }
                    ?? r11 = c10;
                    r15.m();
                    r15.f36427a = r11;
                    r15.f36433d.n();
                    r15.f36435e.m();
                    r13.f56528c = r11;
                    r10 = r11;
                } else {
                    r10 = c10;
                }
                r13.b(r13.f56529d);
                r15.f36430b0 = r10;
                r15.f36432c0 = r10;
                e.b bVarO = r15.o(r10);
                e.b bVarO2 = r15.o(1);
                if (r13.f56527b) {
                    r13.c();
                }
                int iW = r15.w();
                int iX = r15.x();
                i17 = i24;
                r15.f36433d.f56566h.d(iW);
                r15.f36435e.f56566h.d(iX);
                r13.g();
                e.b bVar4 = e.b.WRAP_CONTENT;
                i18 = size;
                ArrayList<p> arrayList2 = r13.f56530e;
                if (bVarO == bVar4 || bVarO2 == bVar4) {
                    if (zB) {
                        Iterator<p> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            if (!it.next().k()) {
                                zB = false;
                                break;
                            }
                        }
                    }
                    if (zB && bVarO == e.b.WRAP_CONTENT) {
                        r15.S(e.b.FIXED);
                        r15.W(r13.d(r15, 0));
                        r15.f36433d.f56563e.d(r15.v());
                    }
                    if (zB && bVarO2 == e.b.WRAP_CONTENT) {
                        r15.U(e.b.FIXED);
                        r15.R(r13.d(r15, 1));
                        r15.f36435e.f56563e.d(r15.p());
                    }
                } else {
                    arrayList2 = arrayList2;
                }
                e.b bVar5 = r15.f36422V[0];
                e.b bVar6 = e.b.FIXED;
                if (bVar5 == bVar6 || bVar5 == e.b.MATCH_PARENT) {
                    int iV2 = r15.v() + iW;
                    r15.f36433d.f56567i.d(iV2);
                    r15.f36433d.f56563e.d(iV2 - iW);
                    r13.g();
                    e.b bVar7 = r15.f36422V[1];
                    if (bVar7 == bVar6 || bVar7 == e.b.MATCH_PARENT) {
                        int iP2 = r15.p() + iX;
                        r15.f36435e.f56567i.d(iP2);
                        r15.f36435e.f56563e.d(iP2 - iX);
                    }
                    r13.g();
                    z15 = true;
                } else {
                    z15 = false;
                }
                for (p pVar : arrayList2) {
                    if (pVar.f56560b != r15 || pVar.f56565g) {
                        pVar.e();
                    }
                }
                Iterator<p> it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z16 = true;
                        break;
                    }
                    p next = it2.next();
                    if (z15 || next.f56560b != r15) {
                        if (!next.f56566h.f56543j || ((!next.f56567i.f56543j && !(next instanceof j)) || (!next.f56563e.f56543j && !(next instanceof c) && !(next instanceof j)))) {
                            z16 = false;
                            break;
                        }
                    }
                }
                r15.S(bVarO);
                r15.U(bVarO2);
                zC0 = z16;
                i22 = C.BUFFER_FLAG_ENCRYPTED;
                i19 = 2;
            } else {
                i17 = i24;
                i18 = size;
                boolean z18 = r13.f56527b;
                f fVar = r13.f56526a;
                if (z18) {
                    for (e eVar3 : fVar.f36557v0) {
                        eVar3.m();
                        eVar3.f36427a = false;
                        l lVar2 = eVar3.f36433d;
                        lVar2.f56563e.f56543j = false;
                        lVar2.f56565g = false;
                        lVar2.n();
                        n nVar2 = eVar3.f36435e;
                        nVar2.f56563e.f56543j = false;
                        nVar2.f56565g = false;
                        nVar2.m();
                    }
                    i21 = 0;
                    fVar.m();
                    fVar.f36427a = false;
                    l lVar3 = fVar.f36433d;
                    lVar3.f56563e.f56543j = false;
                    lVar3.f56565g = false;
                    lVar3.n();
                    n nVar3 = fVar.f36435e;
                    nVar3.f56563e.f56543j = false;
                    nVar3.f56565g = false;
                    nVar3.m();
                    r13.c();
                } else {
                    i21 = 0;
                }
                r13.b(r13.f56529d);
                fVar.f36430b0 = i21;
                fVar.f36432c0 = i21;
                fVar.f36433d.f56566h.d(i21);
                fVar.f36435e.f56566h.d(i21);
                i22 = C.BUFFER_FLAG_ENCRYPTED;
                if (i11 == 1073741824) {
                    zC1 = c0(i21, zB);
                    i19 = 1;
                } else {
                    i19 = 0;
                    zC1 = true;
                }
                if (i13 == 1073741824) {
                    zC0 = c0(1, zB) & zC1;
                    i19++;
                } else {
                    zC0 = zC1;
                }
            }
            if (zC0) {
                X(i11 == i22, i13 == i22);
            }
        } else {
            i17 = i24;
            i18 = size;
            i19 = 0;
            zC0 = false;
        }
        if (zC0 && i19 == 2) {
            return;
        }
        int i25 = this.f36481I0;
        if (i18 > 0) {
            int size2 = this.f36557v0.size();
            boolean zF0 = f0(64);
            b.InterfaceC0658b interfaceC0658b2 = this.f36493z0;
            for (int i26 = 0; i26 < size2; i26++) {
                e eVar4 = this.f36557v0.get(i26);
                if (!(eVar4 instanceof h) && !(eVar4 instanceof a) && !eVar4.f36408H && (!zF0 || (lVar = eVar4.f36433d) == null || (nVar = eVar4.f36435e) == null || !lVar.f56563e.f56543j || !nVar.f56563e.f56543j)) {
                    e.b bVarO3 = eVar4.o(0);
                    e.b bVarO4 = eVar4.o(1);
                    e.b bVar8 = e.b.MATCH_CONSTRAINT;
                    boolean z19 = bVarO3 == bVar8 && eVar4.f36462s != 1 && bVarO4 == bVar8 && eVar4.f36464t != 1;
                    if (!z19 && f0(1) && !(eVar4 instanceof m)) {
                        if (bVarO3 == bVar8 && eVar4.f36462s == 0 && bVarO4 != bVar8 && !eVar4.C()) {
                            z19 = true;
                        }
                        if (bVarO4 == bVar8 && eVar4.f36464t == 0 && bVarO3 != bVar8 && !eVar4.C()) {
                            z19 = true;
                        }
                        if ((bVarO3 == bVar8 || bVarO4 == bVar8) && eVar4.f36426Z > f10) {
                            z19 = true;
                        }
                    }
                    if (!z19) {
                        bVar.a(0, eVar4, interfaceC0658b2);
                    }
                }
            }
            interfaceC0658b2.a();
        }
        bVar.c(this);
        ArrayList<e> arrayList3 = bVar.f56512a;
        int size3 = arrayList3.size();
        if (i18 > 0) {
            bVar.b(this, 0, iV, iP);
        }
        if (size3 > 0) {
            e.b[] bVarArr2 = this.f36422V;
            e.b bVar9 = bVarArr2[0];
            e.b bVar10 = e.b.WRAP_CONTENT;
            boolean z20 = bVar9 == bVar10;
            boolean z21 = bVarArr2[1] == bVar10;
            int iV3 = v();
            f fVar2 = bVar.f56514c;
            int iMax = Math.max(iV3, fVar2.f36436e0);
            boolean z22 = false;
            int iMax2 = Math.max(p(), fVar2.f36438f0);
            int i27 = 0;
            while (i27 < size3) {
                e eVar5 = arrayList3.get(i27);
                if (eVar5 instanceof m) {
                    int iV4 = eVar5.v();
                    z11 = z20;
                    int iP3 = eVar5.p();
                    z12 = z21;
                    boolean zA = z22 | bVar.a(1, eVar5, interfaceC0658b);
                    int iV5 = eVar5.v();
                    int iP4 = eVar5.p();
                    if (iV5 != iV4) {
                        eVar5.W(iV5);
                        if (z11 && eVar5.w() + eVar5.f36424X > iMax) {
                            iMax = Math.max(iMax, eVar5.n(d.a.RIGHT).e() + eVar5.w() + eVar5.f36424X);
                        }
                        z13 = true;
                    } else {
                        z13 = zA;
                    }
                    if (iP4 != iP3) {
                        eVar5.R(iP4);
                        if (z12 && eVar5.x() + eVar5.f36425Y > iMax2) {
                            iMax2 = Math.max(iMax2, eVar5.n(d.a.BOTTOM).e() + eVar5.x() + eVar5.f36425Y);
                        }
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    z22 = ((m) eVar5).f36549D0 | z14;
                } else {
                    z11 = z20;
                    z12 = z21;
                }
                i27++;
                z20 = z11;
                z21 = z12;
            }
            boolean z23 = z20;
            boolean z24 = z21;
            int i28 = 0;
            while (i28 < 2) {
                int i29 = 0;
                while (i29 < size3) {
                    e eVar6 = arrayList3.get(i29);
                    if (((eVar6 instanceof i) && !(eVar6 instanceof m)) || (eVar6 instanceof h) || eVar6.f36446j0 == 8 || ((i17 != 0 && eVar6.f36433d.f56563e.f56543j && eVar6.f36435e.f56563e.f56543j) || (eVar6 instanceof m))) {
                        arrayList = arrayList3;
                        i20 = size3;
                    } else {
                        int iV6 = eVar6.v();
                        int iP5 = eVar6.p();
                        arrayList = arrayList3;
                        int i30 = eVar6.f36434d0;
                        i20 = size3;
                        boolean zA2 = bVar.a(i28 == 1 ? 2 : 1, eVar6, interfaceC0658b) | z22;
                        int iV7 = eVar6.v();
                        int iP6 = eVar6.p();
                        if (iV7 != iV6) {
                            eVar6.W(iV7);
                            if (z23 && eVar6.w() + eVar6.f36424X > iMax) {
                                iMax = Math.max(iMax, eVar6.n(d.a.RIGHT).e() + eVar6.w() + eVar6.f36424X);
                            }
                            z10 = true;
                        } else {
                            z10 = zA2;
                        }
                        if (iP6 != iP5) {
                            eVar6.R(iP6);
                            if (z24 && eVar6.x() + eVar6.f36425Y > iMax2) {
                                iMax2 = Math.max(iMax2, eVar6.n(d.a.BOTTOM).e() + eVar6.x() + eVar6.f36425Y);
                            }
                            z10 = true;
                        }
                        z22 = (!eVar6.f36406F || i30 == eVar6.f36434d0) ? z10 : true;
                    }
                    i29++;
                    size3 = i20;
                    arrayList3 = arrayList;
                }
                ArrayList<e> arrayList4 = arrayList3;
                int i31 = size3;
                if (!z22) {
                    break;
                }
                i28++;
                bVar.b(this, i28, iV, iP);
                size3 = i31;
                arrayList3 = arrayList4;
                z22 = false;
            }
        }
        this.f36481I0 = i25;
        d.f23333q = f0(512);
    }

    public final boolean f0(int i10) {
        return (this.f36481I0 & i10) == i10;
    }

    @Override // p048c2.e
    public final void s(StringBuilder sb2) {
        sb2.append(this.f36447k + ":{\n");
        StringBuilder sb3 = new StringBuilder("  actualWidth:");
        sb3.append(this.f36424X);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f36425Y);
        sb2.append("\n");
        Iterator<e> it = this.f36557v0.iterator();
        while (it.hasNext()) {
            it.next().s(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }
}
