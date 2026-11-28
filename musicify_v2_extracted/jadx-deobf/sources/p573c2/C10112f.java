package p573c2;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p439V1.C7022d;
import p439V1.C7025g;
import p593d2.AbstractC18047p;
import p593d2.C18033b;
import p593d2.C18034c;
import p593d2.C18036e;
import p593d2.C18039h;
import p593d2.C18040i;
import p593d2.C18041j;
import p593d2.C18043l;
import p593d2.C18045n;
import p593d2.C18046o;

/* JADX INFO: renamed from: c2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10112f extends C10120n {

    /* JADX INFO: renamed from: C0 */
    public int f37042C0;

    /* JADX INFO: renamed from: D0 */
    public int f37043D0;

    /* JADX INFO: renamed from: y0 */
    public int f37059y0;

    /* JADX INFO: renamed from: w0 */
    public C18033b f37057w0 = new C18033b(this);

    /* JADX INFO: renamed from: x0 */
    public C18036e f37058x0 = new C18036e(this);

    /* JADX INFO: renamed from: z0 */
    public C18033b.b f37060z0 = null;

    /* JADX INFO: renamed from: A0 */
    public boolean f37040A0 = false;

    /* JADX INFO: renamed from: B0 */
    public C7022d f37041B0 = new C7022d();

    /* JADX INFO: renamed from: E0 */
    public int f37044E0 = 0;

    /* JADX INFO: renamed from: F0 */
    public int f37045F0 = 0;

    /* JADX INFO: renamed from: G0 */
    public C10109c[] f37046G0 = new C10109c[4];

    /* JADX INFO: renamed from: H0 */
    public C10109c[] f37047H0 = new C10109c[4];

    /* JADX INFO: renamed from: I0 */
    public int f37048I0 = C13449BR.isSwipingActionSupported;

    /* JADX INFO: renamed from: J0 */
    public boolean f37049J0 = false;

    /* JADX INFO: renamed from: K0 */
    public boolean f37050K0 = false;

    /* JADX INFO: renamed from: L0 */
    public WeakReference<C10110d> f37051L0 = null;

    /* JADX INFO: renamed from: M0 */
    public WeakReference<C10110d> f37052M0 = null;

    /* JADX INFO: renamed from: N0 */
    public WeakReference<C10110d> f37053N0 = null;

    /* JADX INFO: renamed from: O0 */
    public WeakReference<C10110d> f37054O0 = null;

    /* JADX INFO: renamed from: P0 */
    public HashSet<C10111e> f37055P0 = new HashSet<>();

    /* JADX INFO: renamed from: Q0 */
    public C18033b.a f37056Q0 = new C18033b.a();

    /* JADX INFO: renamed from: e0 */
    public static void m14556e0(C10111e c10111e, C18033b.b bVar, C18033b.a aVar) {
        int i10;
        int i11;
        if (bVar == null) {
            return;
        }
        if (c10111e.f37011j0 == 8 || (c10111e instanceof C10114h) || (c10111e instanceof C10107a)) {
            aVar.f58016e = 0;
            aVar.f58017f = 0;
            return;
        }
        C10111e.b[] bVarArr = c10111e.f36987V;
        aVar.f58012a = bVarArr[0];
        aVar.f58013b = bVarArr[1];
        aVar.f58014c = c10111e.m14551v();
        aVar.f58015d = c10111e.m14547p();
        aVar.f58020i = false;
        aVar.f58021j = 0;
        C10111e.b bVar2 = aVar.f58012a;
        C10111e.b bVar3 = C10111e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar2 == bVar3;
        boolean z11 = aVar.f58013b == bVar3;
        boolean z12 = z10 && c10111e.f36991Z > 0.0f;
        boolean z13 = z11 && c10111e.f36991Z > 0.0f;
        if (z10 && c10111e.m14554y(0) && c10111e.f37028s == 0 && !z12) {
            aVar.f58012a = C10111e.b.WRAP_CONTENT;
            if (z11 && c10111e.f37030t == 0) {
                aVar.f58012a = C10111e.b.FIXED;
            }
            z10 = false;
        }
        if (z11 && c10111e.m14554y(1) && c10111e.f37030t == 0 && !z13) {
            aVar.f58013b = C10111e.b.WRAP_CONTENT;
            if (z10 && c10111e.f37028s == 0) {
                aVar.f58013b = C10111e.b.FIXED;
            }
            z11 = false;
        }
        if (c10111e.mo14494F()) {
            aVar.f58012a = C10111e.b.FIXED;
            z10 = false;
        }
        if (c10111e.mo14495G()) {
            aVar.f58013b = C10111e.b.FIXED;
            z11 = false;
        }
        int[] iArr = c10111e.f37032u;
        if (z12) {
            if (iArr[0] == 4) {
                aVar.f58012a = C10111e.b.FIXED;
            } else if (!z11) {
                C10111e.b bVar4 = aVar.f58013b;
                C10111e.b bVar5 = C10111e.b.FIXED;
                if (bVar4 == bVar5) {
                    i11 = aVar.f58015d;
                } else {
                    aVar.f58012a = C10111e.b.WRAP_CONTENT;
                    bVar.mo8843b(c10111e, aVar);
                    i11 = aVar.f58017f;
                }
                aVar.f58012a = bVar5;
                aVar.f58014c = (int) (c10111e.f36991Z * i11);
            }
        }
        if (z13) {
            if (iArr[1] == 4) {
                aVar.f58013b = C10111e.b.FIXED;
            } else if (!z10) {
                C10111e.b bVar6 = aVar.f58012a;
                C10111e.b bVar7 = C10111e.b.FIXED;
                if (bVar6 == bVar7) {
                    i10 = aVar.f58014c;
                } else {
                    aVar.f58013b = C10111e.b.WRAP_CONTENT;
                    bVar.mo8843b(c10111e, aVar);
                    i10 = aVar.f58016e;
                }
                aVar.f58013b = bVar7;
                if (c10111e.f36993a0 == -1) {
                    aVar.f58015d = (int) (i10 / c10111e.f36991Z);
                } else {
                    aVar.f58015d = (int) (c10111e.f36991Z * i10);
                }
            }
        }
        bVar.mo8843b(c10111e, aVar);
        c10111e.m14535W(aVar.f58016e);
        c10111e.m14530R(aVar.f58017f);
        c10111e.f36971F = aVar.f58019h;
        c10111e.m14526N(aVar.f58018g);
        aVar.f58021j = 0;
    }

    @Override // p573c2.C10120n, p573c2.C10111e
    /* JADX INFO: renamed from: H */
    public final void mo14522H() {
        this.f37041B0.m9518t();
        this.f37042C0 = 0;
        this.f37043D0 = 0;
        super.mo14522H();
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: X */
    public final void mo14536X(boolean z10, boolean z11) {
        super.mo14536X(z10, z11);
        int size = this.f37125v0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37125v0.get(i10).mo14536X(z10, z11);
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
    @Override // p573c2.C10120n
    /* JADX INFO: renamed from: Z */
    public final void mo14557Z() {
        C10110d c10110d;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        char c10;
        C10111e.b bVar;
        C10111e.b bVar2;
        boolean z12;
        int i12;
        boolean zM14562f0;
        boolean z13;
        int i13;
        ?? r14;
        boolean z14;
        int i14;
        C10110d c10110d2;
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
        C10111e.b bVar3;
        C10111e.b bVar4;
        boolean zM14562f1;
        int size;
        int i18;
        boolean z18;
        C10111e c10111e;
        ?? r18;
        int i19;
        WeakReference<C10110d> weakReference;
        WeakReference<C10110d> weakReference2;
        WeakReference<C10110d> weakReference3;
        WeakReference<C10110d> weakReference4;
        C10111e c10111e2;
        C10111e.b bVar5;
        C18046o c18046o;
        C18046o c18046o2;
        int iM24057b;
        int iM24057b2;
        int i20;
        ArrayList<C10111e> arrayList;
        C18046o c18046o3;
        C18046o c18046o4;
        ArrayList arrayList2;
        int i21;
        int i22;
        this.f36995b0 = 0;
        this.f36997c0 = 0;
        this.f37049J0 = false;
        this.f37050K0 = false;
        int size2 = this.f37125v0.size();
        int iMax3 = Math.max(0, m14551v());
        int iMax4 = Math.max(0, m14547p());
        C10111e.b[] bVarArr = this.f36987V;
        C10111e.b bVar6 = bVarArr[1];
        C10111e.b bVar7 = bVarArr[0];
        int i23 = this.f37059y0;
        C10110d c10110d3 = this.f36977L;
        C10110d c10110d4 = this.f36976K;
        if (i23 == 0 && C10117k.m14578b(this.f37048I0, 1)) {
            C18033b.b bVar8 = this.f37060z0;
            C10111e.b[] bVarArr2 = this.f36987V;
            C10111e.b bVar9 = bVarArr2[0];
            C10111e.b bVar10 = bVarArr2[1];
            m14524J();
            ArrayList<C10111e> arrayList3 = this.f37125v0;
            int size3 = arrayList3.size();
            for (int i24 = 0; i24 < size3; i24++) {
                arrayList3.get(i24).m14524J();
            }
            boolean z19 = this.f37040A0;
            if (bVar9 == C10111e.b.FIXED) {
                m14528P(0, m14551v());
            } else {
                c10110d4.m14512l(0);
                this.f36995b0 = 0;
            }
            boolean z20 = false;
            int i25 = 0;
            boolean z21 = false;
            while (i25 < size3) {
                C10111e c10111e3 = arrayList3.get(i25);
                boolean z22 = z20;
                if (c10111e3 instanceof C10114h) {
                    C10114h c10114h = (C10114h) c10111e3;
                    i22 = i25;
                    if (c10114h.f37109z0 == 1) {
                        int i26 = c10114h.f37106w0;
                        if (i26 != -1) {
                            c10114h.m14571Z(i26);
                        } else if (c10114h.f37107x0 != -1 && mo14494F()) {
                            c10114h.m14571Z(m14551v() - c10114h.f37107x0);
                        } else if (mo14494F()) {
                            c10114h.m14571Z((int) ((c10114h.f37105v0 * m14551v()) + 0.5f));
                        }
                        z22 = true;
                    }
                } else {
                    i22 = i25;
                    if ((c10111e3 instanceof C10107a) && ((C10107a) c10111e3).m14497b0() == 0) {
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
                    C10111e c10111e4 = arrayList3.get(i27);
                    if (c10111e4 instanceof C10114h) {
                        C10114h c10114h2 = (C10114h) c10111e4;
                        i21 = i27;
                        if (c10114h2.f37109z0 == 1) {
                            C18039h.m24041b(0, c10114h2, bVar8, z19);
                        }
                    } else {
                        i21 = i27;
                    }
                }
            }
            C18039h.m24041b(0, this, bVar8, z19);
            if (z21) {
                for (int i28 = 0; i28 < size3; i28++) {
                    C10111e c10111e5 = arrayList3.get(i28);
                    if (c10111e5 instanceof C10107a) {
                        C10107a c10107a = (C10107a) c10111e5;
                        if (c10107a.m14497b0() == 0 && c10107a.m14496a0()) {
                            C18039h.m24041b(1, c10107a, bVar8, z19);
                        }
                    }
                }
            }
            if (bVar10 == C10111e.b.FIXED) {
                m14529Q(0, m14547p());
            } else {
                c10110d3.m14512l(0);
                this.f36997c0 = 0;
            }
            int i29 = 0;
            boolean z23 = false;
            boolean z24 = false;
            while (i29 < size3) {
                C10111e c10111e6 = arrayList3.get(i29);
                int i30 = i29;
                if (c10111e6 instanceof C10114h) {
                    C10114h c10114h3 = (C10114h) c10111e6;
                    if (c10114h3.f37109z0 == 0) {
                        int i31 = c10114h3.f37106w0;
                        if (i31 != -1) {
                            c10114h3.m14571Z(i31);
                        } else if (c10114h3.f37107x0 != -1 && mo14495G()) {
                            c10114h3.m14571Z(m14547p() - c10114h3.f37107x0);
                        } else if (mo14495G()) {
                            c10114h3.m14571Z((int) ((c10114h3.f37105v0 * m14547p()) + 0.5f));
                        }
                        z23 = true;
                    }
                } else if ((c10111e6 instanceof C10107a) && ((C10107a) c10111e6).m14497b0() == 1) {
                    z24 = true;
                }
                i29 = i30 + 1;
            }
            if (z23) {
                for (int i32 = 0; i32 < size3; i32++) {
                    C10111e c10111e7 = arrayList3.get(i32);
                    if (c10111e7 instanceof C10114h) {
                        C10114h c10114h4 = (C10114h) c10111e7;
                        if (c10114h4.f37109z0 == 0) {
                            C18039h.m24046g(1, c10114h4, bVar8);
                        }
                    }
                }
            }
            C18039h.m24046g(0, this, bVar8);
            if (z24) {
                for (int i33 = 0; i33 < size3; i33++) {
                    C10111e c10111e8 = arrayList3.get(i33);
                    if (c10111e8 instanceof C10107a) {
                        C10107a c10107a2 = (C10107a) c10111e8;
                        if (c10107a2.m14497b0() == 1 && c10107a2.m14496a0()) {
                            C18039h.m24046g(1, c10107a2, bVar8);
                        }
                    }
                }
            }
            for (int i34 = 0; i34 < size3; i34++) {
                C10111e c10111e9 = arrayList3.get(i34);
                if (c10111e9.m14521E() && C18039h.m24040a(c10111e9)) {
                    m14556e0(c10111e9, bVar8, C18039h.f58045a);
                    if (!(c10111e9 instanceof C10114h)) {
                        C18039h.m24041b(0, c10111e9, bVar8, z19);
                        C18039h.m24046g(0, c10111e9, bVar8);
                    } else if (((C10114h) c10111e9).f37109z0 == 0) {
                        C18039h.m24046g(0, c10111e9, bVar8);
                    } else {
                        C18039h.m24041b(0, c10111e9, bVar8, z19);
                    }
                }
            }
            for (int i35 = 0; i35 < size2; i35++) {
                C10111e c10111e10 = this.f37125v0.get(i35);
                if (c10111e10.m14521E() && !(c10111e10 instanceof C10114h) && !(c10111e10 instanceof C10107a) && !(c10111e10 instanceof C10119m) && !c10111e10.f36973H) {
                    C10111e.b bVarM14546o = c10111e10.m14546o(0);
                    C10111e.b bVarM14546o2 = c10111e10.m14546o(1);
                    C10111e.b bVar11 = C10111e.b.MATCH_CONSTRAINT;
                    if (bVarM14546o != bVar11 || c10111e10.f37028s == 1 || bVarM14546o2 != bVar11 || c10111e10.f37030t == 1) {
                        m14556e0(c10111e10, this.f37060z0, new C18033b.a());
                    }
                }
            }
        }
        C7022d c7022d = this.f37041B0;
        if (size2 > 2 && ((bVar7 == (bVar5 = C10111e.b.WRAP_CONTENT) || bVar6 == bVar5) && C10117k.m14578b(this.f37048I0, 1024))) {
            C18033b.b bVar12 = this.f37060z0;
            ArrayList<C10111e> arrayList4 = this.f37125v0;
            int size4 = arrayList4.size();
            int i36 = 0;
            while (true) {
                if (i36 >= size4) {
                    c10110d = c10110d4;
                    int i37 = 0;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    ArrayList arrayList10 = null;
                    while (i37 < size4) {
                        int i38 = i37;
                        C10111e c10111e11 = arrayList4.get(i37);
                        ArrayList arrayList11 = arrayList5;
                        C10111e.b[] bVarArr3 = this.f36987V;
                        C10111e.b bVar13 = bVarArr3[0];
                        ArrayList arrayList12 = arrayList6;
                        C10111e.b bVar14 = bVarArr3[1];
                        ArrayList arrayList13 = arrayList7;
                        C10111e.b[] bVarArr4 = c10111e11.f36987V;
                        ArrayList arrayList14 = arrayList8;
                        if (!C18040i.m24048b(bVar13, bVar14, bVarArr4[0], bVarArr4[1])) {
                            m14556e0(c10111e11, bVar12, this.f37056Q0);
                        }
                        boolean z25 = c10111e11 instanceof C10114h;
                        if (z25) {
                            C10114h c10114h5 = (C10114h) c10111e11;
                            if (c10114h5.f37109z0 == 0) {
                                ArrayList arrayList15 = arrayList12 == null ? new ArrayList() : arrayList12;
                                arrayList15.add(c10114h5);
                                arrayList12 = arrayList15;
                            }
                            if (c10114h5.f37109z0 == 1) {
                                ArrayList arrayList16 = arrayList10 == null ? new ArrayList() : arrayList10;
                                arrayList16.add(c10114h5);
                                arrayList10 = arrayList16;
                            }
                        }
                        ArrayList arrayList17 = arrayList12;
                        if (!(c10111e11 instanceof C10116j)) {
                            arrayList5 = arrayList11;
                            arrayList7 = arrayList13;
                        } else if (c10111e11 instanceof C10107a) {
                            C10107a c10107a3 = (C10107a) c10111e11;
                            if (c10107a3.m14497b0() == 0) {
                                arrayList2 = arrayList11 == null ? new ArrayList() : arrayList11;
                                arrayList2.add(c10107a3);
                            } else {
                                arrayList2 = arrayList11;
                            }
                            if (c10107a3.m14497b0() == 1) {
                                ArrayList arrayList18 = arrayList13 == null ? new ArrayList() : arrayList13;
                                arrayList18.add(c10107a3);
                                arrayList7 = arrayList18;
                            } else {
                                arrayList7 = arrayList13;
                            }
                            arrayList5 = arrayList2;
                        } else {
                            C10116j c10116j = (C10116j) c10111e11;
                            ArrayList arrayList19 = arrayList11 == null ? new ArrayList() : arrayList11;
                            arrayList19.add(c10116j);
                            arrayList7 = arrayList13 == null ? new ArrayList() : arrayList13;
                            arrayList7.add(c10116j);
                            arrayList5 = arrayList19;
                        }
                        if (c10111e11.f36976K.f36962f != null || c10111e11.f36978M.f36962f != null || z25 || (c10111e11 instanceof C10107a)) {
                            arrayList8 = arrayList14;
                        } else {
                            arrayList8 = arrayList14 == null ? new ArrayList() : arrayList14;
                            arrayList8.add(c10111e11);
                        }
                        if (c10111e11.f36977L.f36962f == null && c10111e11.f36979N.f36962f == null && c10111e11.f36980O.f36962f == null && z25 == 0 && !(c10111e11 instanceof C10107a)) {
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            ArrayList arrayList20 = arrayList9;
                            arrayList20.add(c10111e11);
                            arrayList9 = arrayList20;
                        }
                        i37 = i38 + 1;
                        arrayList6 = arrayList17;
                    }
                    ArrayList<C10116j> arrayList21 = arrayList5;
                    ArrayList arrayList22 = arrayList6;
                    ArrayList<C10116j> arrayList23 = arrayList7;
                    ArrayList arrayList24 = arrayList8;
                    ArrayList<C18046o> arrayList25 = new ArrayList<>();
                    if (arrayList10 != null) {
                        Iterator it = arrayList10.iterator();
                        while (it.hasNext()) {
                            C18040i.m24047a((C10114h) it.next(), 0, arrayList25, null);
                        }
                    }
                    int i39 = 0;
                    C18046o c18046o5 = null;
                    if (arrayList21 != null) {
                        for (C10116j c10116j2 : arrayList21) {
                            C18046o c18046oM24047a = C18040i.m24047a(c10116j2, i39, arrayList25, c18046o5);
                            c10116j2.m14576Z(i39, c18046oM24047a, arrayList25);
                            c18046oM24047a.m24056a(arrayList25);
                            i39 = 0;
                            c18046o5 = null;
                        }
                    }
                    HashSet<C10110d> hashSet = mo14545n(C10110d.a.LEFT).f36957a;
                    if (hashSet != null) {
                        Iterator<C10110d> it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            C18040i.m24047a(it2.next().f36960d, 0, arrayList25, null);
                        }
                    }
                    HashSet<C10110d> hashSet2 = mo14545n(C10110d.a.RIGHT).f36957a;
                    if (hashSet2 != null) {
                        Iterator<C10110d> it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            C18040i.m24047a(it3.next().f36960d, 0, arrayList25, null);
                        }
                    }
                    HashSet<C10110d> hashSet3 = mo14545n(C10110d.a.CENTER).f36957a;
                    if (hashSet3 != null) {
                        Iterator<C10110d> it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            C18040i.m24047a(it4.next().f36960d, 0, arrayList25, null);
                        }
                    }
                    C18046o c18046o6 = null;
                    if (arrayList24 != null) {
                        Iterator it5 = arrayList24.iterator();
                        while (it5.hasNext()) {
                            C18040i.m24047a((C10111e) it5.next(), 0, arrayList25, null);
                        }
                    }
                    if (arrayList22 != null) {
                        Iterator it6 = arrayList22.iterator();
                        while (it6.hasNext()) {
                            C18040i.m24047a((C10114h) it6.next(), 1, arrayList25, null);
                        }
                    }
                    int i40 = 1;
                    if (arrayList23 != null) {
                        for (C10116j c10116j3 : arrayList23) {
                            C18046o c18046oM24047a2 = C18040i.m24047a(c10116j3, i40, arrayList25, c18046o6);
                            c10116j3.m14576Z(i40, c18046oM24047a2, arrayList25);
                            c18046oM24047a2.m24056a(arrayList25);
                            c18046o6 = null;
                            i40 = 1;
                        }
                    }
                    HashSet<C10110d> hashSet4 = mo14545n(C10110d.a.TOP).f36957a;
                    if (hashSet4 != null) {
                        Iterator<C10110d> it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            C18040i.m24047a(it7.next().f36960d, 1, arrayList25, null);
                        }
                    }
                    HashSet<C10110d> hashSet5 = mo14545n(C10110d.a.BASELINE).f36957a;
                    if (hashSet5 != null) {
                        Iterator<C10110d> it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            C18040i.m24047a(it8.next().f36960d, 1, arrayList25, null);
                        }
                    }
                    HashSet<C10110d> hashSet6 = mo14545n(C10110d.a.BOTTOM).f36957a;
                    if (hashSet6 != null) {
                        Iterator<C10110d> it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            C18040i.m24047a(it9.next().f36960d, 1, arrayList25, null);
                        }
                    }
                    HashSet<C10110d> hashSet7 = mo14545n(C10110d.a.CENTER).f36957a;
                    if (hashSet7 != null) {
                        Iterator<C10110d> it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            C18040i.m24047a(it10.next().f36960d, 1, arrayList25, null);
                        }
                    }
                    if (arrayList9 != null) {
                        Iterator it11 = arrayList9.iterator();
                        while (it11.hasNext()) {
                            C18040i.m24047a((C10111e) it11.next(), 1, arrayList25, null);
                        }
                    }
                    int i41 = 0;
                    while (i41 < size4) {
                        C10111e c10111e12 = arrayList4.get(i41);
                        C10111e.b[] bVarArr5 = c10111e12.f36987V;
                        C10111e.b bVar15 = bVarArr5[0];
                        C10111e.b bVar16 = C10111e.b.MATCH_CONSTRAINT;
                        if (bVar15 == bVar16 && bVarArr5[1] == bVar16) {
                            int i42 = c10111e12.f37031t0;
                            int size5 = arrayList25.size();
                            int i43 = 0;
                            while (true) {
                                if (i43 >= size5) {
                                    i20 = i41;
                                    arrayList = arrayList4;
                                    c18046o3 = null;
                                    break;
                                }
                                i20 = i41;
                                c18046o3 = arrayList25.get(i43);
                                arrayList = arrayList4;
                                if (i42 == c18046o3.f58055b) {
                                    break;
                                }
                                i43++;
                                arrayList4 = arrayList;
                                i41 = i20;
                            }
                            int i44 = c10111e12.f37033u0;
                            int size6 = arrayList25.size();
                            int i45 = 0;
                            while (true) {
                                if (i45 >= size6) {
                                    c18046o4 = null;
                                    break;
                                }
                                c18046o4 = arrayList25.get(i45);
                                if (i44 == c18046o4.f58055b) {
                                    break;
                                } else {
                                    i45++;
                                }
                            }
                            if (c18046o3 != null && c18046o4 != null) {
                                c18046o3.m24058c(0, c18046o4);
                                c18046o4.f58056c = 2;
                                arrayList25.remove(c18046o3);
                            }
                        } else {
                            i20 = i41;
                            arrayList = arrayList4;
                        }
                        i41 = i20 + 1;
                        arrayList4 = arrayList;
                    }
                    if (arrayList25.size() > 1) {
                        if (this.f36987V[0] == C10111e.b.WRAP_CONTENT) {
                            c18046o = null;
                            int i46 = 0;
                            for (C18046o c18046o7 : arrayList25) {
                                if (c18046o7.f58056c != 1 && (iM24057b2 = c18046o7.m24057b(c7022d, 0)) > i46) {
                                    c18046o = c18046o7;
                                    i46 = iM24057b2;
                                }
                            }
                            if (c18046o != null) {
                                m14531S(C10111e.b.FIXED);
                                m14535W(i46);
                            } else {
                                c18046o = null;
                            }
                        } else {
                            c18046o = null;
                        }
                        if (this.f36987V[1] == C10111e.b.WRAP_CONTENT) {
                            c18046o2 = null;
                            int i47 = 0;
                            for (C18046o c18046o8 : arrayList25) {
                                if (c18046o8.f58056c != 0 && (iM24057b = c18046o8.m24057b(c7022d, 1)) > i47) {
                                    c18046o2 = c18046o8;
                                    i47 = iM24057b;
                                }
                            }
                            if (c18046o2 != null) {
                                m14533U(C10111e.b.FIXED);
                                m14530R(i47);
                            } else {
                                c18046o2 = null;
                            }
                        } else {
                            c18046o2 = null;
                        }
                        if (c18046o != null || c18046o2 != null) {
                            C10111e.b bVar17 = C10111e.b.WRAP_CONTENT;
                            if (bVar7 == bVar17) {
                                if (iMax3 >= m14551v() || iMax3 <= 0) {
                                    iMax3 = m14551v();
                                } else {
                                    m14535W(iMax3);
                                    this.f37049J0 = true;
                                }
                            }
                            if (bVar6 == bVar17) {
                                if (iMax4 >= m14547p() || iMax4 <= 0) {
                                    iMax4 = m14547p();
                                } else {
                                    m14530R(iMax4);
                                    this.f37050K0 = true;
                                }
                            }
                            i10 = iMax4;
                            i11 = iMax3;
                            z10 = true;
                            break;
                        }
                    }
                } else {
                    C10111e c10111e13 = arrayList4.get(i36);
                    C10111e.b[] bVarArr6 = this.f36987V;
                    C10111e.b bVar18 = bVarArr6[0];
                    C10111e.b bVar19 = bVarArr6[1];
                    int i48 = i36;
                    C10111e.b[] bVarArr7 = c10111e13.f36987V;
                    c10110d = c10110d4;
                    if (C18040i.m24048b(bVar18, bVar19, bVarArr7[0], bVarArr7[1]) && !(c10111e13 instanceof C10113g)) {
                        i36 = i48 + 1;
                        c10110d4 = c10110d;
                    }
                }
            }
            if (!m14562f0(64) || m14562f0(128)) {
                z11 = true;
            } else {
                z11 = false;
            }
            c7022d.getClass();
            c7022d.f23642h = false;
            if (this.f37048I0 == 0 && z11) {
                c10 = 1;
                c7022d.f23642h = true;
            } else {
                c10 = 1;
            }
            ArrayList<C10111e> arrayList26 = this.f37125v0;
            C10111e.b[] bVarArr8 = this.f36987V;
            bVar = bVarArr8[0];
            bVar2 = C10111e.b.WRAP_CONTENT;
            if (bVar != bVar2 || bVarArr8[c10] == bVar2) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f37044E0 = 0;
            this.f37045F0 = 0;
            for (i12 = 0; i12 < size2; i12++) {
                c10111e2 = this.f37125v0.get(i12);
                if (c10111e2 instanceof C10120n) {
                    ((C10120n) c10111e2).mo14557Z();
                }
            }
            zM14562f0 = m14562f0(64);
            z13 = z10;
            i13 = 0;
            r14 = 1;
            while (r14 != 0) {
                i14 = i13 + 1;
                try {
                    c7022d.m9518t();
                    this.f37044E0 = 0;
                    this.f37045F0 = 0;
                    m14543l(c7022d);
                    for (i19 = 0; i19 < size2; i19++) {
                        this.f37125v0.get(i19).m14543l(c7022d);
                    }
                    m14559b0(c7022d);
                    try {
                        weakReference = this.f37051L0;
                        if (weakReference != null || weakReference.get() == null) {
                            c10110d2 = c10110d3;
                            z15 = z13;
                        } else {
                            C10110d c10110d5 = this.f37051L0.get();
                            C7025g c7025gM9510k = c7022d.m9510k(c10110d3);
                            C7022d c7022d2 = this.f37041B0;
                            c10110d2 = c10110d3;
                            z15 = z13;
                            try {
                                c7022d2.m9505f(c7022d2.m9510k(c10110d5), c7025gM9510k, 0, 5);
                                this.f37051L0 = null;
                            } catch (Exception e10) {
                                e = e10;
                                r18 = 1;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                r15 = r18;
                                zArr = C10117k.f37113a;
                                if (r15 != 0) {
                                    zArr[2] = false;
                                    zM14562f1 = m14562f0(64);
                                    mo14537Y(c7022d, zM14562f1);
                                    size = this.f37125v0.size();
                                    i18 = 0;
                                    z18 = false;
                                    while (i18 < size) {
                                        boolean[] zArr3 = zArr;
                                        c10111e = this.f37125v0.get(i18);
                                        c10111e.mo14537Y(c7022d, zM14562f1);
                                        int i49 = i18;
                                        boolean z26 = zM14562f1;
                                        if (c10111e.f37006h == -1) {
                                            z18 = true;
                                        } else {
                                            z18 = true;
                                        }
                                        i18 = i49 + 1;
                                        zArr = zArr3;
                                        zM14562f1 = z26;
                                        z18 = z18;
                                    }
                                    zArr2 = zArr;
                                    z16 = z18;
                                } else {
                                    zArr2 = zArr;
                                    mo14537Y(c7022d, zM14562f0);
                                    for (i15 = 0; i15 < size2; i15++) {
                                        this.f37125v0.get(i15).mo14537Y(c7022d, zM14562f0);
                                    }
                                    z16 = false;
                                }
                                if (z12) {
                                    i16 = size2;
                                } else {
                                    i16 = size2;
                                }
                                iMax = Math.max(this.f37001e0, m14551v());
                                z17 = z16;
                                if (iMax > m14551v()) {
                                    m14535W(iMax);
                                    this.f36987V[0] = C10111e.b.FIXED;
                                    z17 = true;
                                    z15 = true;
                                }
                                iMax2 = Math.max(this.f37003f0, m14547p());
                                if (iMax2 > m14547p()) {
                                    m14530R(iMax2);
                                    r10 = 1;
                                    this.f36987V[1] = C10111e.b.FIXED;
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
                                    bVar3 = this.f36987V[0];
                                    bVar4 = C10111e.b.WRAP_CONTENT;
                                    r16 = r16;
                                    r16 = r16;
                                    if (bVar3 == bVar4) {
                                        r16 = r16;
                                        if (m14551v() > i11) {
                                            this.f37049J0 = r10;
                                            this.f36987V[0] = C10111e.b.FIXED;
                                            m14535W(i11);
                                            ?? r19 = r10;
                                            z15 = r19 == true ? 1 : 0;
                                            r16 = r19;
                                        }
                                    }
                                    if (this.f36987V[r10] == bVar4) {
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
                                c10110d3 = c10110d2;
                                size2 = i16;
                                r14 = r17;
                            }
                        }
                        weakReference2 = this.f37053N0;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            C10110d c10110d6 = this.f37053N0.get();
                            C7025g c7025gM9510k2 = c7022d.m9510k(this.f36979N);
                            C7022d c7022d3 = this.f37041B0;
                            c7022d3.m9505f(c7025gM9510k2, c7022d3.m9510k(c10110d6), 0, 5);
                            this.f37053N0 = null;
                        }
                        weakReference3 = this.f37052M0;
                        if (weakReference3 != null || weakReference3.get() == null) {
                            weakReference4 = this.f37054O0;
                            if (weakReference4 == null && weakReference4.get() != null) {
                                C10110d c10110d7 = this.f37054O0.get();
                                C7025g c7025gM9510k3 = c7022d.m9510k(this.f36978M);
                                try {
                                    C7022d c7022d4 = this.f37041B0;
                                    c7022d4.m9505f(c7025gM9510k3, c7022d4.m9510k(c10110d7), 0, 5);
                                    try {
                                        this.f37054O0 = null;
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
                                    zArr = C10117k.f37113a;
                                    if (r15 != 0) {
                                        zArr[2] = false;
                                        zM14562f1 = m14562f0(64);
                                        mo14537Y(c7022d, zM14562f1);
                                        size = this.f37125v0.size();
                                        i18 = 0;
                                        z18 = false;
                                        while (i18 < size) {
                                            boolean[] zArr4 = zArr;
                                            c10111e = this.f37125v0.get(i18);
                                            c10111e.mo14537Y(c7022d, zM14562f1);
                                            int i410 = i18;
                                            boolean z27 = zM14562f1;
                                            if (c10111e.f37006h == -1) {
                                                z18 = true;
                                            } else {
                                                z18 = true;
                                            }
                                            i18 = i410 + 1;
                                            zArr = zArr4;
                                            zM14562f1 = z27;
                                            z18 = z18;
                                        }
                                        zArr2 = zArr;
                                        z16 = z18;
                                    } else {
                                        zArr2 = zArr;
                                        mo14537Y(c7022d, zM14562f0);
                                        while (i15 < size2) {
                                            this.f37125v0.get(i15).mo14537Y(c7022d, zM14562f0);
                                        }
                                        z16 = false;
                                    }
                                    if (z12) {
                                        i16 = size2;
                                    } else {
                                        i16 = size2;
                                    }
                                    iMax = Math.max(this.f37001e0, m14551v());
                                    z17 = z16;
                                    if (iMax > m14551v()) {
                                        m14535W(iMax);
                                        this.f36987V[0] = C10111e.b.FIXED;
                                        z17 = true;
                                        z15 = true;
                                    }
                                    iMax2 = Math.max(this.f37003f0, m14547p());
                                    if (iMax2 > m14547p()) {
                                        m14530R(iMax2);
                                        r10 = 1;
                                        this.f36987V[1] = C10111e.b.FIXED;
                                        r16 = 1;
                                        z15 = true;
                                    } else {
                                        r10 = 1;
                                        r16 = z17;
                                    }
                                    if (z15) {
                                        bVar3 = this.f36987V[0];
                                        bVar4 = C10111e.b.WRAP_CONTENT;
                                        r16 = r16;
                                        r16 = r16;
                                        if (bVar3 == bVar4) {
                                            r16 = r16;
                                            if (m14551v() > i11) {
                                                this.f37049J0 = r10;
                                                this.f36987V[0] = C10111e.b.FIXED;
                                                m14535W(i11);
                                                ?? r110 = r10;
                                                z15 = r110 == true ? 1 : 0;
                                                r16 = r110;
                                            }
                                        }
                                        if (this.f36987V[r10] == bVar4) {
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
                                    c10110d3 = c10110d2;
                                    size2 = i16;
                                    r14 = r17;
                                }
                            }
                            c7022d.m9514p();
                            r15 = 1;
                        } else {
                            C10110d c10110d8 = this.f37052M0.get();
                            C10110d c10110d9 = c10110d;
                            try {
                                C7025g c7025gM9510k4 = c7022d.m9510k(c10110d9);
                                C7022d c7022d5 = this.f37041B0;
                                c10110d = c10110d9;
                                c7022d5.m9505f(c7022d5.m9510k(c10110d8), c7025gM9510k4, 0, 5);
                                this.f37052M0 = null;
                                weakReference4 = this.f37054O0;
                                if (weakReference4 == null) {
                                }
                                c7022d.m9514p();
                                r15 = 1;
                            } catch (Exception e13) {
                                e = e13;
                                c10110d = c10110d9;
                                r18 = 1;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                r15 = r18;
                                zArr = C10117k.f37113a;
                                if (r15 != 0) {
                                    zArr[2] = false;
                                    zM14562f1 = m14562f0(64);
                                    mo14537Y(c7022d, zM14562f1);
                                    size = this.f37125v0.size();
                                    i18 = 0;
                                    z18 = false;
                                    while (i18 < size) {
                                        boolean[] zArr5 = zArr;
                                        c10111e = this.f37125v0.get(i18);
                                        c10111e.mo14537Y(c7022d, zM14562f1);
                                        int i411 = i18;
                                        boolean z28 = zM14562f1;
                                        if (c10111e.f37006h == -1) {
                                            z18 = true;
                                        } else {
                                            z18 = true;
                                        }
                                        i18 = i411 + 1;
                                        zArr = zArr5;
                                        zM14562f1 = z28;
                                        z18 = z18;
                                    }
                                    zArr2 = zArr;
                                    z16 = z18;
                                } else {
                                    zArr2 = zArr;
                                    mo14537Y(c7022d, zM14562f0);
                                    while (i15 < size2) {
                                        this.f37125v0.get(i15).mo14537Y(c7022d, zM14562f0);
                                    }
                                    z16 = false;
                                }
                                if (z12) {
                                    i16 = size2;
                                } else {
                                    i16 = size2;
                                }
                                iMax = Math.max(this.f37001e0, m14551v());
                                z17 = z16;
                                if (iMax > m14551v()) {
                                    m14535W(iMax);
                                    this.f36987V[0] = C10111e.b.FIXED;
                                    z17 = true;
                                    z15 = true;
                                }
                                iMax2 = Math.max(this.f37003f0, m14547p());
                                if (iMax2 > m14547p()) {
                                    m14530R(iMax2);
                                    r10 = 1;
                                    this.f36987V[1] = C10111e.b.FIXED;
                                    r16 = 1;
                                    z15 = true;
                                } else {
                                    r10 = 1;
                                    r16 = z17;
                                }
                                if (z15) {
                                    bVar3 = this.f36987V[0];
                                    bVar4 = C10111e.b.WRAP_CONTENT;
                                    r16 = r16;
                                    r16 = r16;
                                    if (bVar3 == bVar4) {
                                        r16 = r16;
                                        if (m14551v() > i11) {
                                            this.f37049J0 = r10;
                                            this.f36987V[0] = C10111e.b.FIXED;
                                            m14535W(i11);
                                            ?? r111 = r10;
                                            z15 = r111 == true ? 1 : 0;
                                            r16 = r111;
                                        }
                                    }
                                    if (this.f36987V[r10] == bVar4) {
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
                                c10110d3 = c10110d2;
                                size2 = i16;
                                r14 = r17;
                            }
                        }
                    } catch (Exception e14) {
                        e = e14;
                        c10110d2 = c10110d3;
                        z15 = z13;
                    }
                } catch (Exception e15) {
                    e = e15;
                    c10110d2 = c10110d3;
                    z15 = z13;
                    r18 = r14;
                }
                zArr = C10117k.f37113a;
                if (r15 != 0) {
                    zArr[2] = false;
                    zM14562f1 = m14562f0(64);
                    mo14537Y(c7022d, zM14562f1);
                    size = this.f37125v0.size();
                    i18 = 0;
                    z18 = false;
                    while (i18 < size) {
                        boolean[] zArr6 = zArr;
                        c10111e = this.f37125v0.get(i18);
                        c10111e.mo14537Y(c7022d, zM14562f1);
                        int i412 = i18;
                        boolean z29 = zM14562f1;
                        if (c10111e.f37006h == -1 || c10111e.f37008i != -1) {
                            z18 = true;
                        }
                        i18 = i412 + 1;
                        zArr = zArr6;
                        zM14562f1 = z29;
                        z18 = z18;
                    }
                    zArr2 = zArr;
                    z16 = z18;
                } else {
                    zArr2 = zArr;
                    mo14537Y(c7022d, zM14562f0);
                    while (i15 < size2) {
                        this.f37125v0.get(i15).mo14537Y(c7022d, zM14562f0);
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
                        C10111e c10111e14 = this.f37125v0.get(i50);
                        iMax6 = Math.max(iMax6, c10111e14.m14551v() + c10111e14.f36995b0);
                        iMax5 = Math.max(iMax5, c10111e14.m14547p() + c10111e14.f36997c0);
                        i50++;
                        size2 = size2;
                    }
                    i16 = size2;
                    int iMax7 = Math.max(this.f37001e0, iMax6);
                    int iMax8 = Math.max(this.f37003f0, iMax5);
                    C10111e.b bVar20 = C10111e.b.WRAP_CONTENT;
                    z16 = z16;
                    if (bVar7 == bVar20) {
                        z16 = z16;
                        if (m14551v() < iMax7) {
                            m14535W(iMax7);
                            this.f36987V[0] = bVar20;
                            z16 = true;
                            z15 = true;
                        }
                    }
                    if (bVar6 == bVar20 && m14547p() < iMax8) {
                        m14530R(iMax8);
                        this.f36987V[1] = bVar20;
                        z16 = true;
                        z15 = true;
                    }
                }
                iMax = Math.max(this.f37001e0, m14551v());
                z17 = z16;
                if (iMax > m14551v()) {
                    m14535W(iMax);
                    this.f36987V[0] = C10111e.b.FIXED;
                    z17 = true;
                    z15 = true;
                }
                iMax2 = Math.max(this.f37003f0, m14547p());
                if (iMax2 > m14547p()) {
                    m14530R(iMax2);
                    r10 = 1;
                    this.f36987V[1] = C10111e.b.FIXED;
                    r16 = 1;
                    z15 = true;
                } else {
                    r10 = 1;
                    r16 = z17;
                }
                if (z15) {
                    bVar3 = this.f36987V[0];
                    bVar4 = C10111e.b.WRAP_CONTENT;
                    r16 = r16;
                    r16 = r16;
                    if (bVar3 == bVar4 && i11 > 0) {
                        r16 = r16;
                        if (m14551v() > i11) {
                            this.f37049J0 = r10;
                            this.f36987V[0] = C10111e.b.FIXED;
                            m14535W(i11);
                            ?? r112 = r10;
                            z15 = r112 == true ? 1 : 0;
                            r16 = r112;
                        }
                    }
                    if (this.f36987V[r10] == bVar4 || i10 <= 0 || m14547p() <= i10) {
                        z13 = z15;
                        i17 = 8;
                        r17 = r16;
                    } else {
                        this.f37050K0 = r10;
                        this.f36987V[r10] = C10111e.b.FIXED;
                        m14530R(i10);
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
                c10110d3 = c10110d2;
                size2 = i16;
                r14 = r17;
            }
            z14 = z13;
            this.f37125v0 = arrayList26;
            if (z14) {
                C10111e.b[] bVarArr9 = this.f36987V;
                bVarArr9[0] = bVar7;
                bVarArr9[1] = bVar6;
            }
            mo14525K(c7022d.f23647m);
        }
        c10110d = c10110d4;
        i10 = iMax4;
        i11 = iMax3;
        z10 = false;
        if (m14562f0(64)) {
            z11 = true;
        } else {
            z11 = true;
        }
        c7022d.getClass();
        c7022d.f23642h = false;
        if (this.f37048I0 == 0) {
            c10 = 1;
        } else {
            c10 = 1;
        }
        ArrayList<C10111e> arrayList27 = this.f37125v0;
        C10111e.b[] bVarArr10 = this.f36987V;
        bVar = bVarArr10[0];
        bVar2 = C10111e.b.WRAP_CONTENT;
        if (bVar != bVar2) {
            z12 = true;
        } else {
            z12 = true;
        }
        this.f37044E0 = 0;
        this.f37045F0 = 0;
        while (i12 < size2) {
            c10111e2 = this.f37125v0.get(i12);
            if (c10111e2 instanceof C10120n) {
                ((C10120n) c10111e2).mo14557Z();
            }
        }
        zM14562f0 = m14562f0(64);
        z13 = z10;
        i13 = 0;
        r14 = 1;
        while (r14 != 0) {
            i14 = i13 + 1;
            c7022d.m9518t();
            this.f37044E0 = 0;
            this.f37045F0 = 0;
            m14543l(c7022d);
            while (i19 < size2) {
                this.f37125v0.get(i19).m14543l(c7022d);
            }
            m14559b0(c7022d);
            weakReference = this.f37051L0;
            if (weakReference != null) {
                c10110d2 = c10110d3;
                z15 = z13;
                weakReference2 = this.f37053N0;
                if (weakReference2 != null) {
                    C10110d c10110d10 = this.f37053N0.get();
                    C7025g c7025gM9510k5 = c7022d.m9510k(this.f36979N);
                    C7022d c7022d6 = this.f37041B0;
                    c7022d6.m9505f(c7025gM9510k5, c7022d6.m9510k(c10110d10), 0, 5);
                    this.f37053N0 = null;
                }
                weakReference3 = this.f37052M0;
                if (weakReference3 != null) {
                    weakReference4 = this.f37054O0;
                    if (weakReference4 == null) {
                    }
                    c7022d.m9514p();
                    r15 = 1;
                } else {
                    weakReference4 = this.f37054O0;
                    if (weakReference4 == null) {
                    }
                    c7022d.m9514p();
                    r15 = 1;
                }
            } else {
                c10110d2 = c10110d3;
                z15 = z13;
                weakReference2 = this.f37053N0;
                if (weakReference2 != null) {
                    C10110d c10110d11 = this.f37053N0.get();
                    C7025g c7025gM9510k6 = c7022d.m9510k(this.f36979N);
                    C7022d c7022d7 = this.f37041B0;
                    c7022d7.m9505f(c7025gM9510k6, c7022d7.m9510k(c10110d11), 0, 5);
                    this.f37053N0 = null;
                }
                weakReference3 = this.f37052M0;
                if (weakReference3 != null) {
                    weakReference4 = this.f37054O0;
                    if (weakReference4 == null) {
                    }
                    c7022d.m9514p();
                    r15 = 1;
                } else {
                    weakReference4 = this.f37054O0;
                    if (weakReference4 == null) {
                    }
                    c7022d.m9514p();
                    r15 = 1;
                }
            }
            zArr = C10117k.f37113a;
            if (r15 != 0) {
                zArr[2] = false;
                zM14562f1 = m14562f0(64);
                mo14537Y(c7022d, zM14562f1);
                size = this.f37125v0.size();
                i18 = 0;
                z18 = false;
                while (i18 < size) {
                    boolean[] zArr7 = zArr;
                    c10111e = this.f37125v0.get(i18);
                    c10111e.mo14537Y(c7022d, zM14562f1);
                    int i413 = i18;
                    boolean z210 = zM14562f1;
                    if (c10111e.f37006h == -1) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    i18 = i413 + 1;
                    zArr = zArr7;
                    zM14562f1 = z210;
                    z18 = z18;
                }
                zArr2 = zArr;
                z16 = z18;
            } else {
                zArr2 = zArr;
                mo14537Y(c7022d, zM14562f0);
                while (i15 < size2) {
                    this.f37125v0.get(i15).mo14537Y(c7022d, zM14562f0);
                }
                z16 = false;
            }
            if (z12) {
                i16 = size2;
            } else {
                i16 = size2;
            }
            iMax = Math.max(this.f37001e0, m14551v());
            z17 = z16;
            if (iMax > m14551v()) {
                m14535W(iMax);
                this.f36987V[0] = C10111e.b.FIXED;
                z17 = true;
                z15 = true;
            }
            iMax2 = Math.max(this.f37003f0, m14547p());
            if (iMax2 > m14547p()) {
                m14530R(iMax2);
                r10 = 1;
                this.f36987V[1] = C10111e.b.FIXED;
                r16 = 1;
                z15 = true;
            } else {
                r10 = 1;
                r16 = z17;
            }
            if (z15) {
                bVar3 = this.f36987V[0];
                bVar4 = C10111e.b.WRAP_CONTENT;
                r16 = r16;
                r16 = r16;
                if (bVar3 == bVar4) {
                    r16 = r16;
                    if (m14551v() > i11) {
                        this.f37049J0 = r10;
                        this.f36987V[0] = C10111e.b.FIXED;
                        m14535W(i11);
                        ?? r113 = r10;
                        z15 = r113 == true ? 1 : 0;
                        r16 = r113;
                    }
                }
                if (this.f36987V[r10] == bVar4) {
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
            c10110d3 = c10110d2;
            size2 = i16;
            r14 = r17;
        }
        z14 = z13;
        this.f37125v0 = arrayList27;
        if (z14) {
            C10111e.b[] bVarArr11 = this.f36987V;
            bVarArr11[0] = bVar7;
            bVarArr11[1] = bVar6;
        }
        mo14525K(c7022d.f23647m);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m14558a0(C10111e c10111e, int i10) {
        if (i10 == 0) {
            int i11 = this.f37044E0 + 1;
            C10109c[] c10109cArr = this.f37047H0;
            if (i11 >= c10109cArr.length) {
                this.f37047H0 = (C10109c[]) Arrays.copyOf(c10109cArr, c10109cArr.length * 2);
            }
            C10109c[] c10109cArr2 = this.f37047H0;
            int i12 = this.f37044E0;
            c10109cArr2[i12] = new C10109c(c10111e, 0, this.f37040A0);
            this.f37044E0 = i12 + 1;
            return;
        }
        if (i10 == 1) {
            int i13 = this.f37045F0 + 1;
            C10109c[] c10109cArr3 = this.f37046G0;
            if (i13 >= c10109cArr3.length) {
                this.f37046G0 = (C10109c[]) Arrays.copyOf(c10109cArr3, c10109cArr3.length * 2);
            }
            C10109c[] c10109cArr4 = this.f37046G0;
            int i14 = this.f37045F0;
            c10109cArr4[i14] = new C10109c(c10111e, 1, this.f37040A0);
            this.f37045F0 = i14 + 1;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m14559b0(C7022d c7022d) {
        C10112f c10112f;
        C7022d c7022d2;
        boolean zM14562f0 = m14562f0(64);
        mo14072f(c7022d, zM14562f0);
        int size = this.f37125v0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C10111e c10111e = this.f37125v0.get(i10);
            boolean[] zArr = c10111e.f36986U;
            zArr[0] = false;
            zArr[1] = false;
            if (c10111e instanceof C10107a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                C10111e c10111e2 = this.f37125v0.get(i11);
                if (c10111e2 instanceof C10107a) {
                    C10107a c10107a = (C10107a) c10111e2;
                    for (int i12 = 0; i12 < c10107a.f37112w0; i12++) {
                        C10111e c10111e3 = c10107a.f37111v0[i12];
                        if (c10107a.f36938y0 || c10111e3.mo14498g()) {
                            int i13 = c10107a.f36937x0;
                            if (i13 == 0 || i13 == 1) {
                                c10111e3.f36986U[0] = true;
                            } else if (i13 == 2 || i13 == 3) {
                                c10111e3.f36986U[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet<C10111e> hashSet = this.f37055P0;
        hashSet.clear();
        for (int i14 = 0; i14 < size; i14++) {
            C10111e c10111e4 = this.f37125v0.get(i14);
            c10111e4.getClass();
            boolean z11 = c10111e4 instanceof C10119m;
            if (z11 || (c10111e4 instanceof C10114h)) {
                if (z11) {
                    hashSet.add(c10111e4);
                } else {
                    c10111e4.mo14072f(c7022d, zM14562f0);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator<C10111e> it = hashSet.iterator();
            while (it.hasNext()) {
                C10119m c10119m = (C10119m) it.next();
                for (int i15 = 0; i15 < c10119m.f37112w0; i15++) {
                    if (hashSet.contains(c10119m.f37111v0[i15])) {
                        c10119m.mo14072f(c7022d, zM14562f0);
                        hashSet.remove(c10119m);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator<C10111e> it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    it2.next().mo14072f(c7022d, zM14562f0);
                }
                hashSet.clear();
            }
        }
        if (C7022d.f23634q) {
            HashSet<C10111e> hashSet2 = new HashSet<>();
            for (int i16 = 0; i16 < size; i16++) {
                C10111e c10111e5 = this.f37125v0.get(i16);
                c10111e5.getClass();
                if (!(c10111e5 instanceof C10119m) && !(c10111e5 instanceof C10114h)) {
                    hashSet2.add(c10111e5);
                }
            }
            c10112f = this;
            c7022d2 = c7022d;
            c10112f.m14539e(this, c7022d2, hashSet2, this.f36987V[0] == C10111e.b.WRAP_CONTENT ? 0 : 1, false);
            for (C10111e c10111e6 : hashSet2) {
                C10117k.m14577a(c10112f, c7022d2, c10111e6);
                c10111e6.mo14072f(c7022d2, zM14562f0);
            }
        } else {
            c10112f = this;
            c7022d2 = c7022d;
            for (int i17 = 0; i17 < size; i17++) {
                C10111e c10111e7 = c10112f.f37125v0.get(i17);
                if (c10111e7 instanceof C10112f) {
                    C10111e.b[] bVarArr = c10111e7.f36987V;
                    C10111e.b bVar = bVarArr[0];
                    C10111e.b bVar2 = bVarArr[1];
                    C10111e.b bVar3 = C10111e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        c10111e7.m14531S(C10111e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        c10111e7.m14533U(C10111e.b.FIXED);
                    }
                    c10111e7.mo14072f(c7022d2, zM14562f0);
                    if (bVar == bVar3) {
                        c10111e7.m14531S(bVar);
                    }
                    if (bVar2 == bVar3) {
                        c10111e7.m14533U(bVar2);
                    }
                } else {
                    C10117k.m14577a(c10112f, c7022d2, c10111e7);
                    if (!(c10111e7 instanceof C10119m) && !(c10111e7 instanceof C10114h)) {
                        c10111e7.mo14072f(c7022d2, zM14562f0);
                    }
                }
            }
        }
        if (c10112f.f37044E0 > 0) {
            C10108b.m14500a(c10112f, c7022d2, null, 0);
        }
        if (c10112f.f37045F0 > 0) {
            C10108b.m14500a(c10112f, c7022d2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX INFO: renamed from: c0 */
    public final boolean m14560c0(int i10, boolean z10) {
        boolean z11;
        C10111e.b bVar;
        C18036e c18036e = this.f37058x0;
        C10112f c10112f = c18036e.f58024a;
        boolean z12 = false;
        C10111e.b bVarM14546o = c10112f.m14546o(0);
        C10111e.b bVarM14546o2 = c10112f.m14546o(1);
        int iM14552w = c10112f.m14552w();
        int iM14553x = c10112f.m14553x();
        ArrayList<AbstractC18047p> arrayList = c18036e.f58028e;
        if (z10 && (bVarM14546o == (bVar = C10111e.b.WRAP_CONTENT) || bVarM14546o2 == bVar)) {
            for (AbstractC18047p abstractC18047p : arrayList) {
                if (abstractC18047p.f58064f == i10 && !abstractC18047p.mo24027k()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarM14546o == C10111e.b.WRAP_CONTENT) {
                    c10112f.m14531S(C10111e.b.FIXED);
                    c10112f.m14535W(c18036e.m24033d(c10112f, 0));
                    c10112f.f36998d.f58063e.mo24039d(c10112f.m14551v());
                }
            } else if (z10 && bVarM14546o2 == C10111e.b.WRAP_CONTENT) {
                c10112f.m14533U(C10111e.b.FIXED);
                c10112f.m14530R(c18036e.m24033d(c10112f, 1));
                c10112f.f37000e.f58063e.mo24039d(c10112f.m14547p());
            }
        }
        if (i10 == 0) {
            C10111e.b bVar2 = c10112f.f36987V[0];
            if (bVar2 == C10111e.b.FIXED || bVar2 == C10111e.b.MATCH_PARENT) {
                int iM14551v = c10112f.m14551v() + iM14552w;
                c10112f.f36998d.f58067i.mo24039d(iM14551v);
                c10112f.f36998d.f58063e.mo24039d(iM14551v - iM14552w);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            C10111e.b bVar3 = c10112f.f36987V[1];
            if (bVar3 == C10111e.b.FIXED || bVar3 == C10111e.b.MATCH_PARENT) {
                int iM14547p = c10112f.m14547p() + iM14553x;
                c10112f.f37000e.f58067i.mo24039d(iM14547p);
                c10112f.f37000e.f58063e.mo24039d(iM14547p - iM14553x);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        c18036e.m24036g();
        for (AbstractC18047p abstractC18047p2 : arrayList) {
            if (abstractC18047p2.f58064f == i10 && (abstractC18047p2.f58060b != c10112f || abstractC18047p2.f58065g)) {
                abstractC18047p2.mo24024e();
            }
        }
        for (AbstractC18047p abstractC18047p3 : arrayList) {
            if (abstractC18047p3.f58064f == i10 && (z11 || abstractC18047p3.f58060b != c10112f)) {
                if (!abstractC18047p3.f58066h.f58041j || !abstractC18047p3.f58067i.f58041j || (!(abstractC18047p3 instanceof C18034c) && !abstractC18047p3.f58063e.f58041j)) {
                    c10112f.m14531S(bVarM14546o);
                    c10112f.m14533U(bVarM14546o2);
                    return z12;
                }
            }
        }
        z12 = true;
        c10112f.m14531S(bVarM14546o);
        c10112f.m14533U(bVarM14546o2);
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
    /* JADX INFO: renamed from: d0 */
    public final void m14561d0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        char c10;
        float f10;
        int i17;
        int i18;
        int i19;
        boolean zM14560c0;
        ArrayList<C10111e> arrayList;
        int i20;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        C18043l c18043l;
        C18045n c18045n;
        int i21;
        int i22;
        boolean zM14560c1;
        ?? r10;
        boolean z15;
        boolean z16;
        this.f37042C0 = i15;
        this.f37043D0 = i16;
        C18033b c18033b = this.f37057w0;
        c18033b.getClass();
        C18033b.b bVar = this.f37060z0;
        int size = this.f37125v0.size();
        int iM14551v = m14551v();
        int iM14547p = m14547p();
        boolean zM14578b = C10117k.m14578b(i10, 128);
        char c11 = 0;
        char c12 = (zM14578b || C10117k.m14578b(i10, 64)) ? (char) 1 : (char) 0;
        if (c12 != 0) {
            int i23 = 0;
            while (true) {
                if (i23 < size) {
                    C10111e c10111e = this.f37125v0.get(i23);
                    f10 = 0.0f;
                    C10111e.b[] bVarArr = c10111e.f36987V;
                    C10111e.b bVar2 = bVarArr[c11];
                    c10 = c11;
                    C10111e.b bVar3 = C10111e.b.MATCH_CONSTRAINT;
                    char c13 = ((bVar2 == bVar3 ? (char) 1 : c10) == 0 || (bVarArr[1] == bVar3 ? (char) 1 : c10) == 0 || c10111e.f36991Z <= 0.0f) ? c10 : (char) 1;
                    if ((!c10111e.m14519C() || c13 == 0) && !((c10111e.m14520D() && c13 != 0) || (c10111e instanceof C10119m) || c10111e.m14519C() || c10111e.m14520D())) {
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
        int i24 = c12 & (((i11 == 1073741824 && i13 == 1073741824) || zM14578b) ? (char) 1 : c10);
        if (i24 != 0) {
            int iMin = Math.min(this.f36969D[c10], i12);
            int iMin2 = Math.min(this.f36969D[1], i14);
            if (i11 == 1073741824 && m14551v() != iMin) {
                m14535W(iMin);
                this.f37058x0.f58025b = true;
            }
            if (i13 == 1073741824 && m14547p() != iMin2) {
                m14530R(iMin2);
                this.f37058x0.f58025b = true;
            }
            ?? r13 = this.f37058x0;
            if (i11 == 1073741824 && i13 == 1073741824) {
                boolean z17 = r13.f58025b;
                ?? r15 = r13.f58024a;
                if (z17 || r13.f58026c) {
                    for (C10111e c10111e2 : r15.f37125v0) {
                        c10111e2.m14544m();
                        c10111e2.f36992a = c10;
                        c10111e2.f36998d.m24052n();
                        c10111e2.f37000e.m24055m();
                    }
                    ?? r11 = c10;
                    r15.m14544m();
                    r15.f36992a = r11;
                    r15.f36998d.m24052n();
                    r15.f37000e.m24055m();
                    r13.f58026c = r11;
                    r10 = r11;
                } else {
                    r10 = c10;
                }
                r13.m24031b(r13.f58027d);
                r15.f36995b0 = r10;
                r15.f36997c0 = r10;
                C10111e.b bVarM14546o = r15.m14546o(r10);
                C10111e.b bVarM14546o2 = r15.m14546o(1);
                if (r13.f58025b) {
                    r13.m24032c();
                }
                int iM14552w = r15.m14552w();
                int iM14553x = r15.m14553x();
                i17 = i24;
                r15.f36998d.f58066h.mo24039d(iM14552w);
                r15.f37000e.f58066h.mo24039d(iM14553x);
                r13.m24036g();
                C10111e.b bVar4 = C10111e.b.WRAP_CONTENT;
                i18 = size;
                ArrayList<AbstractC18047p> arrayList2 = r13.f58028e;
                if (bVarM14546o == bVar4 || bVarM14546o2 == bVar4) {
                    if (zM14578b) {
                        Iterator<AbstractC18047p> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            if (!it.next().mo24027k()) {
                                zM14578b = false;
                                break;
                            }
                        }
                    }
                    if (zM14578b && bVarM14546o == C10111e.b.WRAP_CONTENT) {
                        r15.m14531S(C10111e.b.FIXED);
                        r15.m14535W(r13.m24033d(r15, 0));
                        r15.f36998d.f58063e.mo24039d(r15.m14551v());
                    }
                    if (zM14578b && bVarM14546o2 == C10111e.b.WRAP_CONTENT) {
                        r15.m14533U(C10111e.b.FIXED);
                        r15.m14530R(r13.m24033d(r15, 1));
                        r15.f37000e.f58063e.mo24039d(r15.m14547p());
                    }
                } else {
                    arrayList2 = arrayList2;
                }
                C10111e.b bVar5 = r15.f36987V[0];
                C10111e.b bVar6 = C10111e.b.FIXED;
                if (bVar5 == bVar6 || bVar5 == C10111e.b.MATCH_PARENT) {
                    int iM14551v2 = r15.m14551v() + iM14552w;
                    r15.f36998d.f58067i.mo24039d(iM14551v2);
                    r15.f36998d.f58063e.mo24039d(iM14551v2 - iM14552w);
                    r13.m24036g();
                    C10111e.b bVar7 = r15.f36987V[1];
                    if (bVar7 == bVar6 || bVar7 == C10111e.b.MATCH_PARENT) {
                        int iM14547p2 = r15.m14547p() + iM14553x;
                        r15.f37000e.f58067i.mo24039d(iM14547p2);
                        r15.f37000e.f58063e.mo24039d(iM14547p2 - iM14553x);
                    }
                    r13.m24036g();
                    z15 = true;
                } else {
                    z15 = false;
                }
                for (AbstractC18047p abstractC18047p : arrayList2) {
                    if (abstractC18047p.f58060b != r15 || abstractC18047p.f58065g) {
                        abstractC18047p.mo24024e();
                    }
                }
                Iterator<AbstractC18047p> it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z16 = true;
                        break;
                    }
                    AbstractC18047p next = it2.next();
                    if (z15 || next.f58060b != r15) {
                        if (!next.f58066h.f58041j || ((!next.f58067i.f58041j && !(next instanceof C18041j)) || (!next.f58063e.f58041j && !(next instanceof C18034c) && !(next instanceof C18041j)))) {
                            z16 = false;
                            break;
                        }
                    }
                }
                r15.m14531S(bVarM14546o);
                r15.m14533U(bVarM14546o2);
                zM14560c0 = z16;
                i22 = C16311C.BUFFER_FLAG_ENCRYPTED;
                i19 = 2;
            } else {
                i17 = i24;
                i18 = size;
                boolean z18 = r13.f58025b;
                C10112f c10112f = r13.f58024a;
                if (z18) {
                    for (C10111e c10111e3 : c10112f.f37125v0) {
                        c10111e3.m14544m();
                        c10111e3.f36992a = false;
                        C18043l c18043l2 = c10111e3.f36998d;
                        c18043l2.f58063e.f58041j = false;
                        c18043l2.f58065g = false;
                        c18043l2.m24052n();
                        C18045n c18045n2 = c10111e3.f37000e;
                        c18045n2.f58063e.f58041j = false;
                        c18045n2.f58065g = false;
                        c18045n2.m24055m();
                    }
                    i21 = 0;
                    c10112f.m14544m();
                    c10112f.f36992a = false;
                    C18043l c18043l3 = c10112f.f36998d;
                    c18043l3.f58063e.f58041j = false;
                    c18043l3.f58065g = false;
                    c18043l3.m24052n();
                    C18045n c18045n3 = c10112f.f37000e;
                    c18045n3.f58063e.f58041j = false;
                    c18045n3.f58065g = false;
                    c18045n3.m24055m();
                    r13.m24032c();
                } else {
                    i21 = 0;
                }
                r13.m24031b(r13.f58027d);
                c10112f.f36995b0 = i21;
                c10112f.f36997c0 = i21;
                c10112f.f36998d.f58066h.mo24039d(i21);
                c10112f.f37000e.f58066h.mo24039d(i21);
                i22 = C16311C.BUFFER_FLAG_ENCRYPTED;
                if (i11 == 1073741824) {
                    zM14560c1 = m14560c0(i21, zM14578b);
                    i19 = 1;
                } else {
                    i19 = 0;
                    zM14560c1 = true;
                }
                if (i13 == 1073741824) {
                    zM14560c0 = m14560c0(1, zM14578b) & zM14560c1;
                    i19++;
                } else {
                    zM14560c0 = zM14560c1;
                }
            }
            if (zM14560c0) {
                mo14536X(i11 == i22, i13 == i22);
            }
        } else {
            i17 = i24;
            i18 = size;
            i19 = 0;
            zM14560c0 = false;
        }
        if (zM14560c0 && i19 == 2) {
            return;
        }
        int i25 = this.f37048I0;
        if (i18 > 0) {
            int size2 = this.f37125v0.size();
            boolean zM14562f0 = m14562f0(64);
            C18033b.b bVar8 = this.f37060z0;
            for (int i26 = 0; i26 < size2; i26++) {
                C10111e c10111e4 = this.f37125v0.get(i26);
                if (!(c10111e4 instanceof C10114h) && !(c10111e4 instanceof C10107a) && !c10111e4.f36973H && (!zM14562f0 || (c18043l = c10111e4.f36998d) == null || (c18045n = c10111e4.f37000e) == null || !c18043l.f58063e.f58041j || !c18045n.f58063e.f58041j)) {
                    C10111e.b bVarM14546o3 = c10111e4.m14546o(0);
                    C10111e.b bVarM14546o4 = c10111e4.m14546o(1);
                    C10111e.b bVar9 = C10111e.b.MATCH_CONSTRAINT;
                    boolean z19 = bVarM14546o3 == bVar9 && c10111e4.f37028s != 1 && bVarM14546o4 == bVar9 && c10111e4.f37030t != 1;
                    if (!z19 && m14562f0(1) && !(c10111e4 instanceof C10119m)) {
                        if (bVarM14546o3 == bVar9 && c10111e4.f37028s == 0 && bVarM14546o4 != bVar9 && !c10111e4.m14519C()) {
                            z19 = true;
                        }
                        if (bVarM14546o4 == bVar9 && c10111e4.f37030t == 0 && bVarM14546o3 != bVar9 && !c10111e4.m14519C()) {
                            z19 = true;
                        }
                        if ((bVarM14546o3 == bVar9 || bVarM14546o4 == bVar9) && c10111e4.f36991Z > f10) {
                            z19 = true;
                        }
                    }
                    if (!z19) {
                        c18033b.m24019a(0, c10111e4, bVar8);
                    }
                }
            }
            bVar8.mo8842a();
        }
        c18033b.m24021c(this);
        ArrayList<C10111e> arrayList3 = c18033b.f58009a;
        int size3 = arrayList3.size();
        if (i18 > 0) {
            c18033b.m24020b(this, 0, iM14551v, iM14547p);
        }
        if (size3 > 0) {
            C10111e.b[] bVarArr2 = this.f36987V;
            C10111e.b bVar10 = bVarArr2[0];
            C10111e.b bVar11 = C10111e.b.WRAP_CONTENT;
            boolean z20 = bVar10 == bVar11;
            boolean z21 = bVarArr2[1] == bVar11;
            int iM14551v3 = m14551v();
            C10112f c10112f2 = c18033b.f58011c;
            int iMax = Math.max(iM14551v3, c10112f2.f37001e0);
            boolean z22 = false;
            int iMax2 = Math.max(m14547p(), c10112f2.f37003f0);
            int i27 = 0;
            while (i27 < size3) {
                C10111e c10111e5 = arrayList3.get(i27);
                if (c10111e5 instanceof C10119m) {
                    int iM14551v4 = c10111e5.m14551v();
                    z11 = z20;
                    int iM14547p3 = c10111e5.m14547p();
                    z12 = z21;
                    boolean zM24019a = z22 | c18033b.m24019a(1, c10111e5, bVar);
                    int iM14551v5 = c10111e5.m14551v();
                    int iM14547p4 = c10111e5.m14547p();
                    if (iM14551v5 != iM14551v4) {
                        c10111e5.m14535W(iM14551v5);
                        if (z11 && c10111e5.m14552w() + c10111e5.f36989X > iMax) {
                            iMax = Math.max(iMax, c10111e5.mo14545n(C10110d.a.RIGHT).m14505e() + c10111e5.m14552w() + c10111e5.f36989X);
                        }
                        z13 = true;
                    } else {
                        z13 = zM24019a;
                    }
                    if (iM14547p4 != iM14547p3) {
                        c10111e5.m14530R(iM14547p4);
                        if (z12 && c10111e5.m14553x() + c10111e5.f36990Y > iMax2) {
                            iMax2 = Math.max(iMax2, c10111e5.mo14545n(C10110d.a.BOTTOM).m14505e() + c10111e5.m14553x() + c10111e5.f36990Y);
                        }
                        z14 = true;
                    } else {
                        z14 = z13;
                    }
                    z22 = ((C10119m) c10111e5).f37117D0 | z14;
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
                    C10111e c10111e6 = arrayList3.get(i29);
                    if (((c10111e6 instanceof InterfaceC10115i) && !(c10111e6 instanceof C10119m)) || (c10111e6 instanceof C10114h) || c10111e6.f37011j0 == 8 || ((i17 != 0 && c10111e6.f36998d.f58063e.f58041j && c10111e6.f37000e.f58063e.f58041j) || (c10111e6 instanceof C10119m))) {
                        arrayList = arrayList3;
                        i20 = size3;
                    } else {
                        int iM14551v6 = c10111e6.m14551v();
                        int iM14547p5 = c10111e6.m14547p();
                        arrayList = arrayList3;
                        int i30 = c10111e6.f36999d0;
                        i20 = size3;
                        boolean zM24019a2 = c18033b.m24019a(i28 == 1 ? 2 : 1, c10111e6, bVar) | z22;
                        int iM14551v7 = c10111e6.m14551v();
                        int iM14547p6 = c10111e6.m14547p();
                        if (iM14551v7 != iM14551v6) {
                            c10111e6.m14535W(iM14551v7);
                            if (z23 && c10111e6.m14552w() + c10111e6.f36989X > iMax) {
                                iMax = Math.max(iMax, c10111e6.mo14545n(C10110d.a.RIGHT).m14505e() + c10111e6.m14552w() + c10111e6.f36989X);
                            }
                            z10 = true;
                        } else {
                            z10 = zM24019a2;
                        }
                        if (iM14547p6 != iM14547p5) {
                            c10111e6.m14530R(iM14547p6);
                            if (z24 && c10111e6.m14553x() + c10111e6.f36990Y > iMax2) {
                                iMax2 = Math.max(iMax2, c10111e6.mo14545n(C10110d.a.BOTTOM).m14505e() + c10111e6.m14553x() + c10111e6.f36990Y);
                            }
                            z10 = true;
                        }
                        z22 = (!c10111e6.f36971F || i30 == c10111e6.f36999d0) ? z10 : true;
                    }
                    i29++;
                    size3 = i20;
                    arrayList3 = arrayList;
                }
                ArrayList<C10111e> arrayList4 = arrayList3;
                int i31 = size3;
                if (!z22) {
                    break;
                }
                i28++;
                c18033b.m24020b(this, i28, iM14551v, iM14547p);
                size3 = i31;
                arrayList3 = arrayList4;
                z22 = false;
            }
        }
        this.f37048I0 = i25;
        C7022d.f23634q = m14562f0(512);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m14562f0(int i10) {
        return (this.f37048I0 & i10) == i10;
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: s */
    public final void mo14550s(StringBuilder sb2) {
        sb2.append(this.f37012k + ":{\n");
        StringBuilder sb3 = new StringBuilder("  actualWidth:");
        sb3.append(this.f36989X);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f36990Y);
        sb2.append("\n");
        Iterator<C10111e> it = this.f37125v0.iterator();
        while (it.hasNext()) {
            it.next().mo14550s(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }
}
