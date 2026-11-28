package androidx.compose.ui.platform;

import D1.n;
import F.A;
import F.AbstractC1103k;
import F.B;
import F.C;
import F.C1094b;
import F.C1099g;
import F.C1102j;
import F.C1104l;
import F.C1106n;
import F.C1117z;
import F.G;
import F.O;
import F.c0;
import F3.m;
import Gj.C1149a;
import H1.p;
import J3.C1336f;
import U1.r;
import V0.C2545k;
import V0.C2558y;
import V0.U;
import V0.f0;
import Y5.t;
import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ClipDescription;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.AbstractC2922u;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p242la.C5335f0;
import p291o1.A0;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5571k;
import p291o1.E;
import p291o1.G0;
import p308oi.l;
import p308oi.q;
import p312p1.C5685u;
import p312p1.C5687v;
import p312p1.C5689w;
import p312p1.C5691x;
import p312p1.W0;
import p312p1.X0;
import p312p1.Y0;
import p447w1.C6546a;
import p447w1.C6552g;
import p447w1.C6554i;
import p447w1.C6556k;
import p447w1.C6557l;
import p447w1.C6559n;
import p447w1.C6561p;
import p447w1.C6562q;
import p447w1.D;
import p447w1.K;
import p447w1.P;
import p447w1.y;
import p468x2.C6757a;
import p488y2.k;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.C7017e;
import p507z1.L;
import p507z1.Q;
import p507z1.W;
import p507z1.Z;
import p507z1.a0;
import p507z1.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends C6757a implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final A f30106q0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p488y2.j f30107H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p488y2.j f30108L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f30109M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final B<C6559n> f30110Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final B<C6559n> f30111T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final c0<c0<CharSequence>> f30112U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final c0<G<CharSequence>> f30113V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f30114W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Integer f30115X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final C1094b<E> f30116Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Pj.c f30117Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f30118a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public d f30119b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public B f30120c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f30121d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final C f30122d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final C1117z f30124e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C1117z f30126f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AccessibilityManager f30127g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final String f30128g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f30129h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final String f30130h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p f30131i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<? extends AccessibilityServiceInfo> f30132j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final B<X0> f30133j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f30134k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public X0 f30135k0;
    public final c l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f30136l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final C1117z f30137m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final r f30138n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ArrayList f30139o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final h f30140p0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f30141x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f30142y;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30123e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f30125f = new g();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0349b {
        public static final void a(y yVar, p488y2.j jVar) {
            C6557l c6557l = (C6557l) p447w1.r.a(yVar.f80189d, D.f80088y);
            if (C5687v.a(yVar)) {
                if (c6557l != null && c6557l.f80145a == 8) {
                    return;
                }
                K<C6546a<p308oi.a<Boolean>>> k10 = C6561p.f80175y;
                C6562q c6562q = yVar.f80189d;
                C6546a c6546a = (C6546a) p447w1.r.a(c6562q, k10);
                if (c6546a != null) {
                    jVar.b(new y2.j.a(R.id.accessibilityActionPageUp, c6546a.f80127a));
                }
                C6546a c6546a2 = (C6546a) p447w1.r.a(c6562q, C6561p.f80150A);
                if (c6546a2 != null) {
                    jVar.b(new y2.j.a(R.id.accessibilityActionPageDown, c6546a2.f80127a));
                }
                C6546a c6546a3 = (C6546a) p447w1.r.a(c6562q, C6561p.f80176z);
                if (c6546a3 != null) {
                    jVar.b(new y2.j.a(R.id.accessibilityActionPageLeft, c6546a3.f80127a));
                }
                C6546a c6546a4 = (C6546a) p447w1.r.a(c6562q, C6561p.f80151B);
                if (c6546a4 != null) {
                    jVar.b(new y2.j.a(R.id.accessibilityActionPageRight, c6546a4.f80127a));
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends k {
        public c() {
        }

        @Override // p488y2.k
        public final void a(int i10, p488y2.j jVar, String str, Bundle bundle) {
            b.this.j(i10, jVar, str, bundle);
        }

        /* JADX WARN: Code duplicated, block: B:255:0x0573  */
        /* JADX WARN: Code duplicated, block: B:257:0x057d  */
        /* JADX WARN: Code duplicated, block: B:258:0x0584  */
        /* JADX WARN: Code duplicated, block: B:25:0x0073  */
        /* JADX WARN: Code duplicated, block: B:293:0x0649  */
        /* JADX WARN: Code duplicated, block: B:295:0x064d  */
        /* JADX WARN: Code duplicated, block: B:296:0x064f  */
        /* JADX WARN: Code duplicated, block: B:298:0x0652  */
        /* JADX WARN: Code duplicated, block: B:299:0x0654  */
        /* JADX WARN: Code duplicated, block: B:301:0x0657  */
        /* JADX WARN: Code duplicated, block: B:302:0x0659  */
        /* JADX WARN: Code duplicated, block: B:307:0x066f  */
        /* JADX WARN: Code duplicated, block: B:309:0x067d  */
        /* JADX WARN: Code duplicated, block: B:314:0x0687  */
        /* JADX WARN: Code duplicated, block: B:315:0x0689  */
        /* JADX WARN: Code duplicated, block: B:321:0x0694  */
        /* JADX WARN: Code duplicated, block: B:322:0x0696  */
        /* JADX WARN: Code duplicated, block: B:328:0x06a0  */
        /* JADX WARN: Code duplicated, block: B:337:0x06cc  */
        /* JADX WARN: Code duplicated, block: B:339:0x06d6  */
        /* JADX WARN: Code duplicated, block: B:343:0x06ee  */
        /* JADX WARN: Code duplicated, block: B:346:0x0702  */
        /* JADX WARN: Code duplicated, block: B:348:0x070c  */
        /* JADX WARN: Code duplicated, block: B:351:0x0724  */
        /* JADX WARN: Code duplicated, block: B:354:0x073d  */
        /* JADX WARN: Code duplicated, block: B:357:0x0755  */
        /* JADX WARN: Code duplicated, block: B:359:0x075b  */
        /* JADX WARN: Code duplicated, block: B:361:0x0767  */
        /* JADX WARN: Code duplicated, block: B:362:0x076e  */
        /* JADX WARN: Code duplicated, block: B:364:0x0771  */
        /* JADX WARN: Code duplicated, block: B:372:0x078f  */
        /* JADX WARN: Code duplicated, block: B:375:0x0794  */
        /* JADX WARN: Code duplicated, block: B:377:0x07ab  */
        /* JADX WARN: Code duplicated, block: B:378:0x07ae  */
        /* JADX WARN: Code duplicated, block: B:385:0x07db  */
        /* JADX WARN: Code duplicated, block: B:394:0x07fb  */
        /* JADX WARN: Code duplicated, block: B:396:0x0803  */
        /* JADX WARN: Code duplicated, block: B:398:0x0809  */
        /* JADX WARN: Code duplicated, block: B:399:0x0814  */
        /* JADX WARN: Code duplicated, block: B:401:0x0817  */
        /* JADX WARN: Code duplicated, block: B:404:0x081c  */
        /* JADX WARN: Code duplicated, block: B:411:0x083e  */
        /* JADX WARN: Code duplicated, block: B:418:0x085e  */
        /* JADX WARN: Code duplicated, block: B:421:0x086f  */
        /* JADX WARN: Code duplicated, block: B:424:0x089b  */
        /* JADX WARN: Code duplicated, block: B:426:0x08a7  */
        /* JADX WARN: Code duplicated, block: B:427:0x08ad  */
        /* JADX WARN: Code duplicated, block: B:430:0x08ba  */
        /* JADX WARN: Code duplicated, block: B:437:0x091d  */
        /* JADX WARN: Code duplicated, block: B:440:0x0922  */
        /* JADX WARN: Code duplicated, block: B:443:0x094b  */
        /* JADX WARN: Code duplicated, block: B:446:0x0950  */
        /* JADX WARN: Code duplicated, block: B:449:0x095b  */
        /* JADX WARN: Code duplicated, block: B:451:0x0967  */
        /* JADX WARN: Code duplicated, block: B:461:0x09b2  */
        /* JADX WARN: Code duplicated, block: B:463:0x09b5  */
        /* JADX WARN: Code duplicated, block: B:466:0x09ca  */
        /* JADX WARN: Code duplicated, block: B:469:0x09d4  */
        /* JADX WARN: Code duplicated, block: B:471:0x09da  */
        /* JADX WARN: Code duplicated, block: B:473:0x09e5  */
        /* JADX WARN: Code duplicated, block: B:474:0x09e7  */
        /* JADX WARN: Code duplicated, block: B:476:0x09ea  */
        /* JADX WARN: Code duplicated, block: B:477:0x09ed  */
        /* JADX WARN: Code duplicated, block: B:481:0x09f8  */
        /* JADX WARN: Code duplicated, block: B:483:0x0a03  */
        /* JADX WARN: Code duplicated, block: B:484:0x0a05  */
        /* JADX WARN: Code duplicated, block: B:486:0x0a08  */
        /* JADX WARN: Code duplicated, block: B:487:0x0a0b  */
        /* JADX WARN: Code duplicated, block: B:498:0x0a3b  */
        /* JADX WARN: Code duplicated, block: B:500:0x0a3e  */
        /* JADX WARN: Code duplicated, block: B:503:0x0a53  */
        /* JADX WARN: Code duplicated, block: B:506:0x0a5d  */
        /* JADX WARN: Code duplicated, block: B:508:0x0a63  */
        /* JADX WARN: Code duplicated, block: B:511:0x0a73  */
        /* JADX WARN: Code duplicated, block: B:514:0x0a95  */
        /* JADX WARN: Code duplicated, block: B:516:0x0aa3  */
        /* JADX WARN: Code duplicated, block: B:519:0x0abf  */
        /* JADX WARN: Code duplicated, block: B:522:0x0adb  */
        /* JADX WARN: Code duplicated, block: B:525:0x0af5  */
        /* JADX WARN: Code duplicated, block: B:527:0x0b09  */
        /* JADX WARN: Code duplicated, block: B:529:0x0b1b  */
        /* JADX WARN: Code duplicated, block: B:531:0x0b2d A[LOOP:8: B:530:0x0b2b->B:531:0x0b2d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:534:0x0b47  */
        /* JADX WARN: Code duplicated, block: B:536:0x0b5c  */
        /* JADX WARN: Code duplicated, block: B:537:0x0b5e  */
        /* JADX WARN: Code duplicated, block: B:539:0x0b61  */
        /* JADX WARN: Code duplicated, block: B:541:0x0b8d  */
        /* JADX WARN: Code duplicated, block: B:545:0x0ba1 A[LOOP:10: B:544:0x0b9f->B:545:0x0ba1, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:546:0x0bca  */
        /* JADX WARN: Code duplicated, block: B:548:0x0bd4 A[LOOP:11: B:547:0x0bd2->B:548:0x0bd4, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:550:0x0c06  */
        /* JADX WARN: Code duplicated, block: B:554:0x0c2b  */
        /* JADX WARN: Code duplicated, block: B:556:0x0c35  */
        /* JADX WARN: Code duplicated, block: B:557:0x0c3b  */
        /* JADX WARN: Code duplicated, block: B:559:0x0c47  */
        /* JADX WARN: Code duplicated, block: B:567:0x0c73  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v145 */
        /* JADX WARN: Type inference failed for: r5v118 */
        /* JADX WARN: Type inference failed for: r5v119, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v123, types: [java.util.ArrayList] */
        @Override // p488y2.k
        public final p488y2.j b(int i10) {
            boolean z10;
            C1117z c1117z;
            C1117z c1117z2;
            Resources resources;
            y yVar;
            C6557l c6557l;
            SpannableString spannableString;
            C6557l c6557l2;
            List list;
            String str;
            int i11;
            boolean z11;
            C6554i c6554i;
            C6546a c6546a;
            C6546a c6546a2;
            C6546a c6546a3;
            String strT;
            boolean z12;
            E e10;
            ArrayList arrayList;
            CharSequence charSequenceG;
            boolean z13;
            C6556k c6556k;
            C6559n c6559n;
            C6559n c6559n2;
            int iB;
            androidx.compose.ui.platform.a aVar;
            int iB2;
            String str2;
            p488y2.j jVar;
            R1.b bVarC;
            R1.b bVarC2;
            C6546a c6546a4;
            C6546a c6546a5;
            C6546a c6546a6;
            C6562q c6562qM;
            K<List<C6552g>> k10;
            List list2;
            int size;
            A a10;
            c0<CharSequence> c0Var;
            G<CharSequence> gA;
            c0<G<CharSequence>> c0Var2;
            int size2;
            int i12;
            G<CharSequence> gE;
            A a11;
            int[] iArr;
            int i13;
            int i14;
            ArrayList arrayList2;
            int size3;
            int i15;
            int size4;
            int i16;
            C6552g c6552g;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            y2.j.a aVar2;
            boolean z18;
            y2.j.a aVar3;
            C6546a c6546a7;
            C6562q c6562qM2;
            K<C6546a<l<Float, Boolean>>> k11;
            C6556k c6556k2;
            float f10;
            float fFloatValue;
            float fFloatValue2;
            float fFloatValue3;
            float fFloatValue4;
            C6546a c6546a8;
            String str3;
            List list3;
            boolean z19;
            E eC;
            C6562q c6562qU;
            boolean zC;
            boolean z20;
            C6546a c6546a9;
            C6546a c6546a10;
            C6546a c6546a11;
            C6546a c6546a12;
            ClipDescription primaryClipDescription;
            boolean zHasMimeType;
            boolean z21;
            boolean z22;
            boolean z23;
            boolean z24;
            int i17;
            boolean z25;
            boolean z26;
            boolean zBooleanValue;
            x xVar;
            List list4;
            ?? arrayList3;
            p pVar;
            List list5;
            int i18;
            int i19;
            int i20;
            int i21;
            int i22;
            y yVar2;
            AbstractC2922u lifecycle;
            b bVar = b.this;
            androidx.compose.ui.platform.a aVar4 = bVar.f30121d;
            androidx.compose.ui.platform.a.b viewTreeOwners = aVar4.getViewTreeOwners();
            AbstractC2922u.b bVarB = (viewTreeOwners == null || (lifecycle = viewTreeOwners.f30089a.getLifecycle()) == null) ? null : lifecycle.b();
            AbstractC2922u.b bVar2 = AbstractC2922u.b.DESTROYED;
            AccessibilityManager accessibilityManager = bVar.f30127g;
            if (bVarB != bVar2) {
                p447w1.A aB = bVar.s().b(i10);
                if (aB != null) {
                    y yVar3 = aB.f80043a;
                    boolean zC2 = kotlin.jvm.internal.l.c(p447w1.r.a(yVar3.k(), D.f80078n), Boolean.TRUE);
                    if (zC2) {
                        if (!(Build.VERSION.SDK_INT >= 34 ? p488y2.c.a(accessibilityManager) : true)) {
                            jVar = null;
                        }
                    }
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    p488y2.j jVar2 = new p488y2.j(accessibilityNodeInfoObtain);
                    AccessibilityNodeInfo accessibilityNodeInfo = jVar2.f84798a;
                    int i23 = Build.VERSION.SDK_INT;
                    if (i23 >= 34) {
                        y2.j.c.e(accessibilityNodeInfoObtain, zC2);
                        z10 = true;
                    } else {
                        z10 = true;
                        Bundle extras = accessibilityNodeInfoObtain.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65)) | (zC2 ? 64 : 0));
                        }
                    }
                    if (i10 == -1) {
                        Object parentForAccessibility = aVar4.getParentForAccessibility();
                        View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                        jVar2.f84799b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        y yVarL = yVar3.l();
                        Integer numValueOf = yVarL != null ? Integer.valueOf(yVarL.f80192g) : null;
                        if (numValueOf == null) {
                            p234l1.a.c("semanticsNode " + i10 + " has null parent");
                            throw new p020ai.h();
                        }
                        int iIntValue = numValueOf.intValue();
                        if (iIntValue == aVar4.getSemanticsOwner().a().f80192g) {
                            iIntValue = -1;
                        }
                        jVar2.f84799b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(aVar4, iIntValue);
                    }
                    jVar2.f84800c = i10;
                    accessibilityNodeInfoObtain.setSource(aVar4, i10);
                    accessibilityNodeInfoObtain.setBoundsInScreen(bVar.k(aB));
                    Resources resources2 = aVar4.getContext().getResources();
                    jVar2.h("android.view.View");
                    K<C7015c> k12 = D.f80055F;
                    C6562q c6562q = yVar3.f80189d;
                    F.K<K<?>, Object> k13 = c6562q.f80178a;
                    if (k13.b(k12)) {
                        jVar2.h("android.widget.EditText");
                    }
                    if (k13.b(D.f80051B)) {
                        jVar2.h("android.widget.TextView");
                    }
                    C6557l c6557l3 = (C6557l) p447w1.r.a(c6562q, D.f80088y);
                    if (c6557l3 != null) {
                        if (yVar3.f80190e || y.j(4, yVar3).isEmpty()) {
                            int i24 = c6557l3.f80145a;
                            if (i24 == 4) {
                                accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources2.getString(com.apple.android.music.R.string.tab));
                            } else if (i24 == 2) {
                                accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources2.getString(com.apple.android.music.R.string.switch_role));
                            } else {
                                String strD = Y0.d(i24);
                                if (i24 != 5 || yVar3.o() || c6562q.f80180c) {
                                    jVar2.h(strD);
                                }
                            }
                        }
                        Unit unit = Unit.f62964a;
                    }
                    accessibilityNodeInfoObtain.setPackageName(aVar4.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(p447w1.C.d(yVar3));
                    boolean zA = i23 >= 34 ? p488y2.c.a(accessibilityManager) : z10;
                    List listJ = y.j(4, yVar3);
                    int size5 = listJ.size();
                    boolean z27 = zA;
                    int i25 = 0;
                    int i26 = 0;
                    while (true) {
                        c1117z = bVar.f30137m0;
                        if (i25 >= size5) {
                            break;
                        }
                        int i27 = size5;
                        y yVar4 = (y) listJ.get(i25);
                        List list6 = listJ;
                        int i28 = i25;
                        if (bVar.s().a(yVar4.f80192g)) {
                            R1.b bVar3 = aVar4.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(yVar4.f80188c);
                            int i29 = yVar4.f80192g;
                            if (i29 != -1) {
                                if (bVar3 != null) {
                                    accessibilityNodeInfo.addChild(bVar3);
                                } else {
                                    p447w1.A aB2 = bVar.s().b(i29);
                                    boolean zC3 = (aB2 == null || (yVar2 = aB2.f80043a) == null) ? false : kotlin.jvm.internal.l.c(p447w1.r.a(yVar2.k(), D.f80078n), Boolean.TRUE);
                                    if (z27 || !zC3) {
                                        accessibilityNodeInfo.addChild(aVar4, i29);
                                    }
                                }
                                c1117z.f(i29, i26);
                                i26++;
                            }
                        }
                        i25 = i28 + 1;
                        listJ = list6;
                        size5 = i27;
                    }
                    if (i10 == bVar.f30141x) {
                        accessibilityNodeInfo.setAccessibilityFocused(z10);
                        jVar2.b(y2.j.a.f84805i);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        jVar2.b(y2.j.a.f84804h);
                    }
                    C7015c c7015cF = C5687v.f(yVar3);
                    if (c7015cF != null) {
                        androidx.compose.ui.platform.a aVar5 = bVar.f30121d;
                        aVar5.getFontFamilyResolver();
                        O1.c density = aVar5.getDensity();
                        String str4 = c7015cF.f86347b;
                        SpannableString spannableString2 = new SpannableString(str4);
                        ArrayList arrayList4 = c7015cF.f86348c;
                        if (arrayList4 != null) {
                            int size6 = arrayList4.size();
                            int i30 = 0;
                            while (i30 < size6) {
                                int i31 = size6;
                                C7015c.d dVar = (C7015c.d) arrayList4.get(i30);
                                int i32 = i30;
                                L l = (L) dVar.f86357a;
                                ArrayList arrayList5 = arrayList4;
                                C6557l c6557l4 = c6557l3;
                                long jA = l.f86281a.a();
                                C1117z c1117z3 = c1117z;
                                K1.k cVar = l.f86281a;
                                Resources resources3 = resources2;
                                y yVar5 = yVar3;
                                if (!C2558y.c(jA, cVar.a())) {
                                    cVar = jA != 16 ? new K1.c(jA) : K1.k.a.f9880a;
                                }
                                long jA2 = cVar.a();
                                int i33 = dVar.f86358b;
                                int i34 = dVar.f86359c;
                                I1.b.c(spannableString2, jA2, i33, i34);
                                SpannableString spannableString3 = spannableString2;
                                I1.b.d(spannableString3, l.f86282b, density, i33, i34);
                                D1.p pVar2 = l.f86283c;
                                n nVar = l.f86284d;
                                if (pVar2 == null && nVar == null) {
                                    i22 = 33;
                                } else {
                                    if (pVar2 == null) {
                                        pVar2 = D1.p.f2517d;
                                    }
                                    int i35 = nVar != null ? nVar.f2513a : 0;
                                    boolean z28 = kotlin.jvm.internal.l.h(pVar2.f2521a, D1.p.f2515b.f2521a) >= 0;
                                    boolean z29 = i35 == 1;
                                    if (z29 && z28) {
                                        i21 = 3;
                                    } else if (z28) {
                                        i21 = 1;
                                    } else {
                                        i21 = z29 ? 2 : 0;
                                    }
                                    StyleSpan styleSpan = new StyleSpan(i21);
                                    i22 = 33;
                                    spannableString3.setSpan(styleSpan, i33, i34, 33);
                                }
                                K1.i iVar = l.f86292m;
                                if (iVar != null) {
                                    int i36 = iVar.f9878a;
                                    if ((i36 | 1) == i36) {
                                        spannableString3.setSpan(new UnderlineSpan(), i33, i34, i22);
                                    }
                                    if ((i36 | 2) == i36) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i33, i34, i22);
                                    }
                                }
                                K1.l lVar = l.f86290j;
                                if (lVar != null) {
                                    spannableString3.setSpan(new ScaleXSpan(lVar.f9882a), i33, i34, i22);
                                }
                                I1.b.e(spannableString3, l.f86291k, i33, i34);
                                long j10 = l.l;
                                if (j10 != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(m.L(j10)), i33, i34, 33);
                                }
                                i30 = i32 + 1;
                                spannableString2 = spannableString3;
                                size6 = i31;
                                arrayList4 = arrayList5;
                                c6557l3 = c6557l4;
                                c1117z = c1117z3;
                                yVar3 = yVar5;
                                resources2 = resources3;
                            }
                        }
                        c1117z2 = c1117z;
                        SpannableString spannableString4 = spannableString2;
                        resources = resources2;
                        yVar = yVar3;
                        c6557l = c6557l3;
                        int length = str4.length();
                        x xVar2 = x.f36258a;
                        List<C7015c.d<? extends C7015c.a>> list7 = c7015cF.f86346a;
                        if (list7 != null) {
                            ArrayList arrayList6 = new ArrayList(list7.size());
                            int size7 = list7.size();
                            int i37 = 0;
                            while (i37 < size7) {
                                C7015c.d<? extends C7015c.a> dVar2 = list7.get(i37);
                                x xVar3 = xVar2;
                                C7015c.d<? extends C7015c.a> dVar3 = dVar2;
                                int i38 = size7;
                                if (dVar3.f86357a instanceof Z) {
                                    i20 = i37;
                                    if (C7017e.b(0, length, dVar3.f86358b, dVar3.f86359c)) {
                                        arrayList6.add(dVar2);
                                    }
                                } else {
                                    i20 = i37;
                                }
                                i37 = i20 + 1;
                                xVar2 = xVar3;
                                size7 = i38;
                            }
                            xVar = xVar2;
                            list4 = arrayList6;
                        } else {
                            xVar = xVar2;
                            list4 = xVar;
                        }
                        int i39 = 0;
                        for (int size8 = list4.size(); i39 < size8; size8 = size8) {
                            C7015c.d dVar4 = (C7015c.d) list4.get(i39);
                            Z z30 = (Z) dVar4.f86357a;
                            if (!(z30 instanceof b0)) {
                                throw new p020ai.n();
                            }
                            spannableString4.setSpan(new TtsSpan.VerbatimBuilder(((b0) z30).f86344a).build(), dVar4.f86358b, dVar4.f86359c, 33);
                            i39++;
                        }
                        int length2 = str4.length();
                        if (list7 != null) {
                            arrayList3 = new ArrayList(list7.size());
                            int size9 = list7.size();
                            int i40 = 0;
                            while (i40 < size9) {
                                C7015c.d<? extends C7015c.a> dVar5 = list7.get(i40);
                                C7015c.d<? extends C7015c.a> dVar6 = dVar5;
                                List<C7015c.d<? extends C7015c.a>> list8 = list7;
                                if (dVar6.f86357a instanceof a0) {
                                    i19 = size9;
                                    if (C7017e.b(0, length2, dVar6.f86358b, dVar6.f86359c)) {
                                        arrayList3.add(dVar5);
                                    }
                                } else {
                                    i19 = size9;
                                }
                                i40++;
                                size9 = i19;
                                list7 = list8;
                            }
                        } else {
                            arrayList3 = xVar;
                        }
                        int size10 = ((Collection) arrayList3).size();
                        int i41 = 0;
                        while (true) {
                            pVar = bVar.f30131i0;
                            if (i41 >= size10) {
                                break;
                            }
                            C7015c.d dVar7 = (C7015c.d) arrayList3.get(i41);
                            a0 a0Var = (a0) dVar7.f86357a;
                            WeakHashMap<a0, URLSpan> weakHashMap = pVar.f6010a;
                            URLSpan uRLSpan = weakHashMap.get(a0Var);
                            if (uRLSpan == null) {
                                uRLSpan = new URLSpan(a0Var.f86336a);
                                weakHashMap.put(a0Var, uRLSpan);
                            }
                            spannableString4.setSpan(uRLSpan, dVar7.f86358b, dVar7.f86359c, 33);
                            i41++;
                            size10 = size10;
                        }
                        List listB = c7015cF.b(str4.length());
                        int i42 = 0;
                        for (int size11 = listB.size(); i42 < size11; size11 = i18) {
                            C7015c.d<AbstractC7027o> dVar8 = (C7015c.d) listB.get(i42);
                            int i43 = dVar8.f86358b;
                            int i44 = dVar8.f86359c;
                            if (i43 != i44) {
                                AbstractC7027o abstractC7027o = dVar8.f86357a;
                                list5 = listB;
                                AbstractC7027o abstractC7027o2 = abstractC7027o;
                                i18 = size11;
                                if ((abstractC7027o2 instanceof AbstractC7027o.b) && ((AbstractC7027o.b) abstractC7027o2).f86389c == null) {
                                    kotlin.jvm.internal.l.e(abstractC7027o, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                                    AbstractC7027o.b bVar4 = (AbstractC7027o.b) abstractC7027o;
                                    C7015c.d<AbstractC7027o.b> dVar9 = new C7015c.d<>(i43, i44, bVar4);
                                    WeakHashMap<C7015c.d<AbstractC7027o.b>, URLSpan> weakHashMap2 = pVar.f6011b;
                                    URLSpan uRLSpan2 = weakHashMap2.get(dVar9);
                                    if (uRLSpan2 == null) {
                                        uRLSpan2 = new URLSpan(bVar4.f86387a);
                                        weakHashMap2.put(dVar9, uRLSpan2);
                                    }
                                    spannableString4.setSpan(uRLSpan2, i43, i44, 33);
                                } else {
                                    WeakHashMap<C7015c.d<AbstractC7027o>, H1.h> weakHashMap3 = pVar.f6012c;
                                    H1.h hVar = weakHashMap3.get(dVar8);
                                    if (hVar == null) {
                                        hVar = new H1.h(abstractC7027o2);
                                        weakHashMap3.put(dVar8, hVar);
                                    }
                                    spannableString4.setSpan(hVar, i43, i44, 33);
                                }
                            } else {
                                list5 = listB;
                                i18 = size11;
                            }
                            i42++;
                            listB = list5;
                        }
                        spannableString = (SpannableString) b.P(spannableString4);
                    } else {
                        c1117z2 = c1117z;
                        aVar4 = aVar4;
                        resources = resources2;
                        yVar = yVar3;
                        c6557l = c6557l3;
                        spannableString = null;
                    }
                    jVar2.l(spannableString);
                    K<String> k14 = D.f80061L;
                    if (k13.b(k14)) {
                        accessibilityNodeInfoObtain.setContentInvalid(true);
                        accessibilityNodeInfo.setError((CharSequence) p447w1.r.a(c6562q, k14));
                    }
                    y yVar6 = yVar;
                    Resources resources4 = resources;
                    accessibilityNodeInfo.setStateDescription(C5687v.e(yVar6, resources4));
                    accessibilityNodeInfo.setCheckable(C5687v.d(yVar6));
                    p487y1.a aVar6 = (p487y1.a) p447w1.r.a(c6562q, D.f80059J);
                    if (aVar6 != null) {
                        if (aVar6 == p487y1.a.On) {
                            accessibilityNodeInfo.setChecked(true);
                        } else if (aVar6 == p487y1.a.Off) {
                            accessibilityNodeInfo.setChecked(false);
                        }
                        Unit unit2 = Unit.f62964a;
                    }
                    Boolean bool = (Boolean) p447w1.r.a(c6562q, D.f80058I);
                    if (bool != null) {
                        boolean zBooleanValue2 = bool.booleanValue();
                        if (c6557l == null) {
                            c6557l2 = c6557l;
                        } else {
                            c6557l2 = c6557l;
                            if (c6557l2.f80145a == 4) {
                                accessibilityNodeInfo.setSelected(zBooleanValue2);
                            }
                            Unit unit3 = Unit.f62964a;
                        }
                        accessibilityNodeInfo.setChecked(zBooleanValue2);
                        Unit unit4 = Unit.f62964a;
                    } else {
                        c6557l2 = c6557l;
                    }
                    if (c6562q.f80180c) {
                        yVar6.getClass();
                        if (y.j(4, yVar6).isEmpty()) {
                            list = (List) p447w1.r.a(c6562q, D.f80066a);
                            if (list != null) {
                                str = (String) v.d0(list);
                            } else {
                                str = null;
                            }
                            accessibilityNodeInfo.setContentDescription(str);
                        }
                    } else {
                        list = (List) p447w1.r.a(c6562q, D.f80066a);
                        if (list != null) {
                            str = (String) v.d0(list);
                        } else {
                            str = null;
                        }
                        accessibilityNodeInfo.setContentDescription(str);
                    }
                    String str5 = (String) p447w1.r.a(c6562q, D.f80089z);
                    if (str5 != null) {
                        y yVarL2 = yVar6;
                        while (true) {
                            if (yVarL2 == null) {
                                zBooleanValue = false;
                                break;
                            }
                            K<Boolean> k15 = p447w1.E.f80105a;
                            C6562q c6562q2 = yVarL2.f80189d;
                            if (c6562q2.f80178a.b(k15)) {
                                zBooleanValue = ((Boolean) c6562q2.g(k15)).booleanValue();
                                break;
                            }
                            yVarL2 = yVarL2.l();
                        }
                        if (zBooleanValue) {
                            accessibilityNodeInfoObtain.setViewIdResourceName(str5);
                        }
                    }
                    if (((Unit) p447w1.r.a(c6562q, D.f80073h)) != null) {
                        accessibilityNodeInfo.setHeading(true);
                        Unit unit5 = Unit.f62964a;
                    }
                    if (i10 != -1) {
                        int iB3 = c1117z2.b(yVar6.f80192g);
                        if (iB3 != -1) {
                            accessibilityNodeInfoObtain.setDrawingOrder(iB3);
                            Unit unit6 = Unit.f62964a;
                        }
                    }
                    accessibilityNodeInfoObtain.setPassword(k13.b(D.f80060K));
                    accessibilityNodeInfoObtain.setEditable(k13.b(D.f80063N));
                    Integer num = (Integer) p447w1.r.a(c6562q, D.f80064O);
                    accessibilityNodeInfo.setMaxTextLength(num != null ? num.intValue() : -1);
                    accessibilityNodeInfo.setEnabled(C5687v.a(yVar6));
                    K<Boolean> k16 = D.f80076k;
                    accessibilityNodeInfo.setFocusable(k13.b(k16));
                    if (accessibilityNodeInfoObtain.isFocusable()) {
                        accessibilityNodeInfo.setFocused(((Boolean) c6562q.g(k16)).booleanValue());
                        if (accessibilityNodeInfoObtain.isFocused()) {
                            i11 = 2;
                            jVar2.a(2);
                            bVar.f30142y = i10;
                        } else {
                            i11 = 2;
                            z11 = true;
                            jVar2.a(1);
                        }
                        accessibilityNodeInfo.setVisibleToUser(p447w1.C.c(yVar6) ^ z11);
                        c6554i = (C6554i) p447w1.r.a(c6562q, D.f80075j);
                        if (c6554i != null) {
                            i17 = c6554i.f80139a;
                            if (i17 == 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            if (z25) {
                                i11 = 1;
                            } else {
                                if (i17 == 1) {
                                    z26 = true;
                                } else {
                                    z26 = false;
                                }
                                if (!z26) {
                                    i11 = 1;
                                }
                            }
                            accessibilityNodeInfoObtain.setLiveRegion(i11);
                            Unit unit7 = Unit.f62964a;
                        }
                        accessibilityNodeInfo.setClickable(false);
                        c6546a = (C6546a) p447w1.r.a(c6562q, C6561p.f80154b);
                        if (c6546a != null) {
                            boolean zC4 = kotlin.jvm.internal.l.c(p447w1.r.a(c6562q, D.f80058I), Boolean.TRUE);
                            if (c6557l2 == null && c6557l2.f80145a == 4) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z21) {
                                z22 = true;
                            } else {
                                if (c6557l2 == null && c6557l2.f80145a == 3) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                if (z24) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                            }
                            if (z22 || (z22 && !zC4)) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            accessibilityNodeInfo.setClickable(z23);
                            if (C5687v.a(yVar6) && accessibilityNodeInfoObtain.isClickable()) {
                                jVar2.b(new y2.j.a(16, c6546a.f80127a));
                            }
                            Unit unit8 = Unit.f62964a;
                        }
                        accessibilityNodeInfo.setLongClickable(false);
                        c6546a2 = (C6546a) p447w1.r.a(c6562q, C6561p.f80155c);
                        if (c6546a2 != null) {
                            accessibilityNodeInfo.setLongClickable(true);
                            if (C5687v.a(yVar6)) {
                                jVar2.b(new y2.j.a(32, c6546a2.f80127a));
                            }
                            Unit unit9 = Unit.f62964a;
                        }
                        c6546a3 = (C6546a) p447w1.r.a(c6562q, C6561p.f80168q);
                        if (c6546a3 != null) {
                            jVar2.b(new y2.j.a(com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK, c6546a3.f80127a));
                            Unit unit10 = Unit.f62964a;
                        }
                        if (C5687v.a(yVar6)) {
                            c6546a9 = (C6546a) p447w1.r.a(c6562q, C6561p.f80163k);
                            if (c6546a9 != null) {
                                jVar2.b(new y2.j.a(2097152, c6546a9.f80127a));
                                Unit unit11 = Unit.f62964a;
                            }
                            c6546a10 = (C6546a) p447w1.r.a(c6562q, C6561p.f80167p);
                            if (c6546a10 != null) {
                                jVar2.b(new y2.j.a(R.id.accessibilityActionImeEnter, c6546a10.f80127a));
                                Unit unit12 = Unit.f62964a;
                            }
                            c6546a11 = (C6546a) p447w1.r.a(c6562q, C6561p.f80169r);
                            if (c6546a11 != null) {
                                jVar2.b(new y2.j.a(com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE, c6546a11.f80127a));
                                Unit unit13 = Unit.f62964a;
                            }
                            c6546a12 = (C6546a) p447w1.r.a(c6562q, C6561p.f80170s);
                            if (c6546a12 != null) {
                                if (accessibilityNodeInfoObtain.isFocused()) {
                                    primaryClipDescription = aVar4.getClipboardManager().f67941a.getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        jVar2.b(new y2.j.a(32768, c6546a12.f80127a));
                                    }
                                }
                                Unit unit14 = Unit.f62964a;
                            }
                        }
                        strT = b.t(yVar6);
                        if (strT != null || strT.length() == 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        e10 = yVar6.f80188c;
                        if (!z12) {
                            accessibilityNodeInfoObtain.setTextSelection(bVar.r(yVar6), bVar.q(yVar6));
                            c6546a8 = (C6546a) p447w1.r.a(c6562q, C6561p.f80162j);
                            if (c6546a8 != null) {
                                str3 = c6546a8.f80127a;
                            } else {
                                str3 = null;
                            }
                            jVar2.b(new y2.j.a(131072, str3));
                            jVar2.a(256);
                            jVar2.a(512);
                            accessibilityNodeInfo.setMovementGranularities(11);
                            list3 = (List) p447w1.r.a(c6562q, D.f80066a);
                            if (list3 != null || list3.isEmpty()) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (z19 && k13.b(C6561p.f80153a)) {
                                if (k13.b(D.f80055F) || kotlin.jvm.internal.l.c(p447w1.r.a(c6562q, k16), Boolean.TRUE)) {
                                    eC = C5687v.c(e10, C5689w.f68046a);
                                    if (eC != null) {
                                        c6562qU = eC.u();
                                        if (c6562qU != null) {
                                            zC = kotlin.jvm.internal.l.c(p447w1.r.a(c6562qU, k16), Boolean.TRUE);
                                        } else {
                                            zC = false;
                                        }
                                        z20 = zC ? false : true;
                                    }
                                }
                                if (!z20) {
                                    accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceG = jVar2.g();
                        if (charSequenceG != null || charSequenceG.length() == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z13 && yVar6.m().e(C6561p.f80153a)) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (yVar6.m().e(D.f80089z)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (yVar6.m().e(D.f80065P)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        yVar6.m().getClass();
                        accessibilityNodeInfo.setAvailableExtraData(arrayList);
                        c6556k = (C6556k) p447w1.r.a(yVar6.m(), D.f80068c);
                        if (c6556k != null) {
                            c6562qM2 = yVar6.m();
                            k11 = C6561p.f80161i;
                            if (c6562qM2.e(k11)) {
                                jVar2.h("android.widget.SeekBar");
                            } else {
                                jVar2.h("android.widget.ProgressBar");
                            }
                            C6556k c6556k3 = C6556k.f80141d;
                            c6556k2 = C6556k.f80141d;
                            f10 = c6556k.f80142a;
                            if (c6556k != c6556k2) {
                                accessibilityNodeInfo.setRangeInfo(new y2.j.f(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) ((p425ui.a) c6556k.a()).e()).floatValue(), ((Number) ((p425ui.a) c6556k.a()).f()).floatValue(), f10)).f84820a);
                            }
                            if (yVar6.m().e(k11) && C5687v.a(yVar6)) {
                                fFloatValue = ((Number) ((p425ui.a) c6556k.a()).f()).floatValue();
                                fFloatValue2 = ((Number) ((p425ui.a) c6556k.a()).e()).floatValue();
                                if (fFloatValue < fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f10 < fFloatValue) {
                                    jVar2.b(y2.j.a.f84806j);
                                }
                                fFloatValue3 = ((Number) ((p425ui.a) c6556k.a()).e()).floatValue();
                                fFloatValue4 = ((Number) ((p425ui.a) c6556k.a()).f()).floatValue();
                                if (fFloatValue3 > fFloatValue4) {
                                    fFloatValue3 = fFloatValue4;
                                }
                                if (f10 > fFloatValue3) {
                                    jVar2.b(y2.j.a.f84807k);
                                }
                            }
                        }
                        if (C5687v.a(yVar6)) {
                            c6546a7 = (C6546a) p447w1.r.a(yVar6.f80189d, C6561p.f80161i);
                            if (c6546a7 != null) {
                                jVar2.b(new y2.j.a(R.id.accessibilityActionSetProgress, c6546a7.f80127a));
                            }
                        }
                        p332q1.a.b(yVar6, jVar2);
                        p332q1.a.c(yVar6, jVar2);
                        c6559n = (C6559n) p447w1.r.a(yVar6.m(), D.f80085u);
                        C6546a c6546a13 = (C6546a) p447w1.r.a(yVar6.m(), C6561p.f80156d);
                        if (c6559n != null && c6546a13 != null) {
                            if (p447w1.r.a(yVar6.k(), D.f80071f) == null || p447w1.r.a(yVar6.k(), D.f80070e) != null) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (!z16) {
                                jVar2.h("android.widget.HorizontalScrollView");
                            }
                            if (c6559n.f80148b.invoke().floatValue() > 0.0f) {
                                jVar2.k(true);
                            }
                            if (C5687v.a(yVar6)) {
                                if (b.z(c6559n)) {
                                    jVar2.b(y2.j.a.f84806j);
                                    if (e10.f66483c0 == O1.n.Rtl) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (z18) {
                                        aVar3 = y2.j.a.f84811p;
                                    } else {
                                        aVar3 = y2.j.a.f84813r;
                                    }
                                    jVar2.b(aVar3);
                                }
                                if (b.y(c6559n)) {
                                    jVar2.b(y2.j.a.f84807k);
                                    if (e10.f66483c0 == O1.n.Rtl) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        aVar2 = y2.j.a.f84813r;
                                    } else {
                                        aVar2 = y2.j.a.f84811p;
                                    }
                                    jVar2.b(aVar2);
                                }
                            }
                        }
                        c6559n2 = (C6559n) p447w1.r.a(yVar6.m(), D.f80086v);
                        if (c6559n2 != null && c6546a13 != null) {
                            if (p447w1.r.a(yVar6.k(), D.f80071f) == null || p447w1.r.a(yVar6.k(), D.f80070e) != null) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                jVar2.h("android.widget.ScrollView");
                            }
                            if (c6559n2.f80148b.invoke().floatValue() > 0.0f) {
                                jVar2.k(true);
                            }
                            if (C5687v.a(yVar6)) {
                                if (b.z(c6559n2)) {
                                    jVar2.b(y2.j.a.f84806j);
                                    jVar2.b(y2.j.a.f84812q);
                                }
                                if (b.y(c6559n2)) {
                                    jVar2.b(y2.j.a.f84807k);
                                    jVar2.b(y2.j.a.f84810o);
                                }
                            }
                        }
                        C0349b.a(yVar6, jVar2);
                        accessibilityNodeInfo.setPaneTitle((CharSequence) p447w1.r.a(yVar6.m(), D.f80069d));
                        if (C5687v.a(yVar6)) {
                            c6546a4 = (C6546a) p447w1.r.a(yVar6.m(), C6561p.f80171t);
                            if (c6546a4 != null) {
                                jVar2.b(new y2.j.a(262144, c6546a4.f80127a));
                                Unit unit15 = Unit.f62964a;
                            }
                            c6546a5 = (C6546a) p447w1.r.a(yVar6.m(), C6561p.f80172u);
                            if (c6546a5 != null) {
                                jVar2.b(new y2.j.a(524288, c6546a5.f80127a));
                                Unit unit16 = Unit.f62964a;
                            }
                            c6546a6 = (C6546a) p447w1.r.a(yVar6.m(), C6561p.f80173v);
                            if (c6546a6 != null) {
                                jVar2.b(new y2.j.a(1048576, c6546a6.f80127a));
                                Unit unit17 = Unit.f62964a;
                            }
                            c6562qM = yVar6.m();
                            k10 = C6561p.f80174x;
                            if (c6562qM.e(k10)) {
                                list2 = (List) yVar6.m().g(k10);
                                size = list2.size();
                                a10 = b.f30106q0;
                                if (size < a10.f3637b) {
                                    throw new IllegalStateException(G8.m.b(a10.f3637b, " custom actions for one widget", new StringBuilder("Can't have more than ")));
                                }
                                c0Var = new c0<>(0);
                                gA = O.a();
                                c0Var2 = bVar.f30113V;
                                if (c0Var2.c(i10)) {
                                    gE = c0Var2.e(i10);
                                    a11 = new A();
                                    iArr = a10.f3636a;
                                    i13 = a10.f3637b;
                                    for (i14 = 0; i14 < i13; i14++) {
                                        a11.e(iArr[i14]);
                                    }
                                    arrayList2 = new ArrayList();
                                    size3 = list2.size();
                                    i15 = 0;
                                    while (i15 < size3) {
                                        c6552g = (C6552g) list2.get(i15);
                                        kotlin.jvm.internal.l.d(gE);
                                        int i45 = size3;
                                        if (gE.a(c6552g.a()) >= 0) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            int iB4 = gE.b(c6552g.a());
                                            c0Var.g(iB4, c6552g.a());
                                            gA.h(iB4, c6552g.a());
                                            a11.g(iB4);
                                            jVar2.b(new y2.j.a(iB4, c6552g.a()));
                                            Unit unit18 = Unit.f62964a;
                                        } else {
                                            arrayList2.add(c6552g);
                                        }
                                        i15++;
                                        size3 = i45;
                                        gE = gE;
                                    }
                                    size4 = arrayList2.size();
                                    for (i16 = 0; i16 < size4; i16++) {
                                        C6552g c6552g2 = (C6552g) arrayList2.get(i16);
                                        int iB5 = a11.b(i16);
                                        c0Var.g(iB5, c6552g2.a());
                                        gA.h(iB5, c6552g2.a());
                                        jVar2.b(new y2.j.a(iB5, c6552g2.a()));
                                    }
                                } else {
                                    size2 = list2.size();
                                    for (i12 = 0; i12 < size2; i12++) {
                                        C6552g c6552g3 = (C6552g) list2.get(i12);
                                        int iB6 = a10.b(i12);
                                        c0Var.g(iB6, c6552g3.a());
                                        gA.h(iB6, c6552g3.a());
                                        jVar2.b(new y2.j.a(iB6, c6552g3.a()));
                                    }
                                }
                                bVar.f30112U.g(i10, c0Var);
                                c0Var2.g(i10, gA);
                            }
                        }
                        accessibilityNodeInfo.setScreenReaderFocusable(C5687v.b(yVar6, resources4));
                        iB = bVar.f30124e0.b(i10);
                        if (iB != -1) {
                            bVarC2 = Y0.c(aVar4.getAndroidViewsHandler$ui(), iB);
                            if (bVarC2 != null) {
                                accessibilityNodeInfo.setTraversalBefore(bVarC2);
                                aVar = aVar4;
                            } else {
                                aVar = aVar4;
                                accessibilityNodeInfo.setTraversalBefore(aVar, iB);
                            }
                            bVar.j(i10, jVar2, bVar.f30128g0, null);
                        } else {
                            aVar = aVar4;
                        }
                        iB2 = bVar.f30126f0.b(i10);
                        if (iB2 != -1 && (bVarC = Y0.c(aVar.getAndroidViewsHandler$ui(), iB2)) != null) {
                            accessibilityNodeInfo.setTraversalAfter(bVarC);
                            bVar.j(i10, jVar2, bVar.f30130h0, null);
                        }
                        str2 = (String) p447w1.r.a(yVar6.m(), p447w1.E.f80106b);
                        if (str2 != null) {
                            jVar2.h(str2);
                            Unit unit19 = Unit.f62964a;
                        }
                        jVar = jVar2;
                    } else {
                        i11 = 2;
                    }
                    z11 = true;
                    accessibilityNodeInfo.setVisibleToUser(p447w1.C.c(yVar6) ^ z11);
                    c6554i = (C6554i) p447w1.r.a(c6562q, D.f80075j);
                    if (c6554i != null) {
                        i17 = c6554i.f80139a;
                        if (i17 == 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        if (z25) {
                            if (i17 == 1) {
                                z26 = true;
                            } else {
                                z26 = false;
                            }
                            if (!z26) {
                                i11 = 1;
                            }
                        } else {
                            i11 = 1;
                        }
                        accessibilityNodeInfoObtain.setLiveRegion(i11);
                        Unit unit20 = Unit.f62964a;
                    }
                    accessibilityNodeInfo.setClickable(false);
                    c6546a = (C6546a) p447w1.r.a(c6562q, C6561p.f80154b);
                    if (c6546a != null) {
                        boolean zC5 = kotlin.jvm.internal.l.c(p447w1.r.a(c6562q, D.f80058I), Boolean.TRUE);
                        if (c6557l2 == null) {
                            z21 = false;
                        } else {
                            z21 = true;
                        }
                        if (z21) {
                            z22 = true;
                        } else {
                            if (c6557l2 == null) {
                                z24 = false;
                            } else {
                                z24 = true;
                            }
                            if (z24) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                        }
                        if (z22) {
                            z23 = true;
                        } else {
                            z23 = true;
                        }
                        accessibilityNodeInfo.setClickable(z23);
                        if (C5687v.a(yVar6)) {
                            jVar2.b(new y2.j.a(16, c6546a.f80127a));
                        }
                        Unit unit21 = Unit.f62964a;
                    }
                    accessibilityNodeInfo.setLongClickable(false);
                    c6546a2 = (C6546a) p447w1.r.a(c6562q, C6561p.f80155c);
                    if (c6546a2 != null) {
                        accessibilityNodeInfo.setLongClickable(true);
                        if (C5687v.a(yVar6)) {
                            jVar2.b(new y2.j.a(32, c6546a2.f80127a));
                        }
                        Unit unit22 = Unit.f62964a;
                    }
                    c6546a3 = (C6546a) p447w1.r.a(c6562q, C6561p.f80168q);
                    if (c6546a3 != null) {
                        jVar2.b(new y2.j.a(com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK, c6546a3.f80127a));
                        Unit unit110 = Unit.f62964a;
                    }
                    if (C5687v.a(yVar6)) {
                        c6546a9 = (C6546a) p447w1.r.a(c6562q, C6561p.f80163k);
                        if (c6546a9 != null) {
                            jVar2.b(new y2.j.a(2097152, c6546a9.f80127a));
                            Unit unit111 = Unit.f62964a;
                        }
                        c6546a10 = (C6546a) p447w1.r.a(c6562q, C6561p.f80167p);
                        if (c6546a10 != null) {
                            jVar2.b(new y2.j.a(R.id.accessibilityActionImeEnter, c6546a10.f80127a));
                            Unit unit112 = Unit.f62964a;
                        }
                        c6546a11 = (C6546a) p447w1.r.a(c6562q, C6561p.f80169r);
                        if (c6546a11 != null) {
                            jVar2.b(new y2.j.a(com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE, c6546a11.f80127a));
                            Unit unit113 = Unit.f62964a;
                        }
                        c6546a12 = (C6546a) p447w1.r.a(c6562q, C6561p.f80170s);
                        if (c6546a12 != null) {
                            if (accessibilityNodeInfoObtain.isFocused()) {
                                primaryClipDescription = aVar4.getClipboardManager().f67941a.getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    jVar2.b(new y2.j.a(32768, c6546a12.f80127a));
                                }
                            }
                            Unit unit114 = Unit.f62964a;
                        }
                    }
                    strT = b.t(yVar6);
                    if (strT != null) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    e10 = yVar6.f80188c;
                    if (!z12) {
                        accessibilityNodeInfoObtain.setTextSelection(bVar.r(yVar6), bVar.q(yVar6));
                        c6546a8 = (C6546a) p447w1.r.a(c6562q, C6561p.f80162j);
                        if (c6546a8 != null) {
                            str3 = c6546a8.f80127a;
                        } else {
                            str3 = null;
                        }
                        jVar2.b(new y2.j.a(131072, str3));
                        jVar2.a(256);
                        jVar2.a(512);
                        accessibilityNodeInfo.setMovementGranularities(11);
                        list3 = (List) p447w1.r.a(c6562q, D.f80066a);
                        if (list3 != null) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        if (z19) {
                            if (k13.b(D.f80055F)) {
                                eC = C5687v.c(e10, C5689w.f68046a);
                                if (eC != null) {
                                    c6562qU = eC.u();
                                    if (c6562qU != null) {
                                        zC = kotlin.jvm.internal.l.c(p447w1.r.a(c6562qU, k16), Boolean.TRUE);
                                    } else {
                                        zC = false;
                                    }
                                    if (zC) {
                                    }
                                }
                            } else {
                                eC = C5687v.c(e10, C5689w.f68046a);
                                if (eC != null) {
                                    c6562qU = eC.u();
                                    if (c6562qU != null) {
                                        zC = kotlin.jvm.internal.l.c(p447w1.r.a(c6562qU, k16), Boolean.TRUE);
                                    } else {
                                        zC = false;
                                    }
                                    if (zC) {
                                    }
                                }
                            }
                            if (!z20) {
                                accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceG = jVar2.g();
                    if (charSequenceG != null) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    if (!z13) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (yVar6.m().e(D.f80089z)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (yVar6.m().e(D.f80065P)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    yVar6.m().getClass();
                    accessibilityNodeInfo.setAvailableExtraData(arrayList);
                    c6556k = (C6556k) p447w1.r.a(yVar6.m(), D.f80068c);
                    if (c6556k != null) {
                        c6562qM2 = yVar6.m();
                        k11 = C6561p.f80161i;
                        if (c6562qM2.e(k11)) {
                            jVar2.h("android.widget.SeekBar");
                        } else {
                            jVar2.h("android.widget.ProgressBar");
                        }
                        C6556k c6556k4 = C6556k.f80141d;
                        c6556k2 = C6556k.f80141d;
                        f10 = c6556k.f80142a;
                        if (c6556k != c6556k2) {
                            accessibilityNodeInfo.setRangeInfo(new y2.j.f(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) ((p425ui.a) c6556k.a()).e()).floatValue(), ((Number) ((p425ui.a) c6556k.a()).f()).floatValue(), f10)).f84820a);
                        }
                        if (yVar6.m().e(k11)) {
                            fFloatValue = ((Number) ((p425ui.a) c6556k.a()).f()).floatValue();
                            fFloatValue2 = ((Number) ((p425ui.a) c6556k.a()).e()).floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f10 < fFloatValue) {
                                jVar2.b(y2.j.a.f84806j);
                            }
                            fFloatValue3 = ((Number) ((p425ui.a) c6556k.a()).e()).floatValue();
                            fFloatValue4 = ((Number) ((p425ui.a) c6556k.a()).f()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f10 > fFloatValue3) {
                                jVar2.b(y2.j.a.f84807k);
                            }
                        }
                    }
                    if (C5687v.a(yVar6)) {
                        c6546a7 = (C6546a) p447w1.r.a(yVar6.f80189d, C6561p.f80161i);
                        if (c6546a7 != null) {
                            jVar2.b(new y2.j.a(R.id.accessibilityActionSetProgress, c6546a7.f80127a));
                        }
                    }
                    p332q1.a.b(yVar6, jVar2);
                    p332q1.a.c(yVar6, jVar2);
                    c6559n = (C6559n) p447w1.r.a(yVar6.m(), D.f80085u);
                    C6546a c6546a14 = (C6546a) p447w1.r.a(yVar6.m(), C6561p.f80156d);
                    if (c6559n != null) {
                        if (p447w1.r.a(yVar6.k(), D.f80071f) == null) {
                            z16 = true;
                        } else {
                            z16 = true;
                        }
                        if (!z16) {
                            jVar2.h("android.widget.HorizontalScrollView");
                        }
                        if (c6559n.f80148b.invoke().floatValue() > 0.0f) {
                            jVar2.k(true);
                        }
                        if (C5687v.a(yVar6)) {
                            if (b.z(c6559n)) {
                                jVar2.b(y2.j.a.f84806j);
                                if (e10.f66483c0 == O1.n.Rtl) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                if (z18) {
                                    aVar3 = y2.j.a.f84813r;
                                } else {
                                    aVar3 = y2.j.a.f84811p;
                                }
                                jVar2.b(aVar3);
                            }
                            if (b.y(c6559n)) {
                                jVar2.b(y2.j.a.f84807k);
                                if (e10.f66483c0 == O1.n.Rtl) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    aVar2 = y2.j.a.f84811p;
                                } else {
                                    aVar2 = y2.j.a.f84813r;
                                }
                                jVar2.b(aVar2);
                            }
                        }
                    }
                    c6559n2 = (C6559n) p447w1.r.a(yVar6.m(), D.f80086v);
                    if (c6559n2 != null) {
                        if (p447w1.r.a(yVar6.k(), D.f80071f) == null) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (!z15) {
                            jVar2.h("android.widget.ScrollView");
                        }
                        if (c6559n2.f80148b.invoke().floatValue() > 0.0f) {
                            jVar2.k(true);
                        }
                        if (C5687v.a(yVar6)) {
                            if (b.z(c6559n2)) {
                                jVar2.b(y2.j.a.f84806j);
                                jVar2.b(y2.j.a.f84812q);
                            }
                            if (b.y(c6559n2)) {
                                jVar2.b(y2.j.a.f84807k);
                                jVar2.b(y2.j.a.f84810o);
                            }
                        }
                    }
                    C0349b.a(yVar6, jVar2);
                    accessibilityNodeInfo.setPaneTitle((CharSequence) p447w1.r.a(yVar6.m(), D.f80069d));
                    if (C5687v.a(yVar6)) {
                        c6546a4 = (C6546a) p447w1.r.a(yVar6.m(), C6561p.f80171t);
                        if (c6546a4 != null) {
                            jVar2.b(new y2.j.a(262144, c6546a4.f80127a));
                            Unit unit115 = Unit.f62964a;
                        }
                        c6546a5 = (C6546a) p447w1.r.a(yVar6.m(), C6561p.f80172u);
                        if (c6546a5 != null) {
                            jVar2.b(new y2.j.a(524288, c6546a5.f80127a));
                            Unit unit116 = Unit.f62964a;
                        }
                        c6546a6 = (C6546a) p447w1.r.a(yVar6.m(), C6561p.f80173v);
                        if (c6546a6 != null) {
                            jVar2.b(new y2.j.a(1048576, c6546a6.f80127a));
                            Unit unit117 = Unit.f62964a;
                        }
                        c6562qM = yVar6.m();
                        k10 = C6561p.f80174x;
                        if (c6562qM.e(k10)) {
                            list2 = (List) yVar6.m().g(k10);
                            size = list2.size();
                            a10 = b.f30106q0;
                            if (size < a10.f3637b) {
                                throw new IllegalStateException(G8.m.b(a10.f3637b, " custom actions for one widget", new StringBuilder("Can't have more than ")));
                            }
                            c0Var = new c0<>(0);
                            gA = O.a();
                            c0Var2 = bVar.f30113V;
                            if (c0Var2.c(i10)) {
                                gE = c0Var2.e(i10);
                                a11 = new A();
                                iArr = a10.f3636a;
                                i13 = a10.f3637b;
                                while (i14 < i13) {
                                    a11.e(iArr[i14]);
                                }
                                arrayList2 = new ArrayList();
                                size3 = list2.size();
                                i15 = 0;
                                while (i15 < size3) {
                                    c6552g = (C6552g) list2.get(i15);
                                    kotlin.jvm.internal.l.d(gE);
                                    int i46 = size3;
                                    if (gE.a(c6552g.a()) >= 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        int iB7 = gE.b(c6552g.a());
                                        c0Var.g(iB7, c6552g.a());
                                        gA.h(iB7, c6552g.a());
                                        a11.g(iB7);
                                        jVar2.b(new y2.j.a(iB7, c6552g.a()));
                                        Unit unit118 = Unit.f62964a;
                                    } else {
                                        arrayList2.add(c6552g);
                                    }
                                    i15++;
                                    size3 = i46;
                                    gE = gE;
                                }
                                size4 = arrayList2.size();
                                while (i16 < size4) {
                                    C6552g c6552g4 = (C6552g) arrayList2.get(i16);
                                    int iB8 = a11.b(i16);
                                    c0Var.g(iB8, c6552g4.a());
                                    gA.h(iB8, c6552g4.a());
                                    jVar2.b(new y2.j.a(iB8, c6552g4.a()));
                                }
                            } else {
                                size2 = list2.size();
                                while (i12 < size2) {
                                    C6552g c6552g5 = (C6552g) list2.get(i12);
                                    int iB9 = a10.b(i12);
                                    c0Var.g(iB9, c6552g5.a());
                                    gA.h(iB9, c6552g5.a());
                                    jVar2.b(new y2.j.a(iB9, c6552g5.a()));
                                }
                            }
                            bVar.f30112U.g(i10, c0Var);
                            c0Var2.g(i10, gA);
                        }
                    }
                    accessibilityNodeInfo.setScreenReaderFocusable(C5687v.b(yVar6, resources4));
                    iB = bVar.f30124e0.b(i10);
                    if (iB != -1) {
                        bVarC2 = Y0.c(aVar4.getAndroidViewsHandler$ui(), iB);
                        if (bVarC2 != null) {
                            accessibilityNodeInfo.setTraversalBefore(bVarC2);
                            aVar = aVar4;
                        } else {
                            aVar = aVar4;
                            accessibilityNodeInfo.setTraversalBefore(aVar, iB);
                        }
                        bVar.j(i10, jVar2, bVar.f30128g0, null);
                    } else {
                        aVar = aVar4;
                    }
                    iB2 = bVar.f30126f0.b(i10);
                    if (iB2 != -1) {
                        accessibilityNodeInfo.setTraversalAfter(bVarC);
                        bVar.j(i10, jVar2, bVar.f30130h0, null);
                    }
                    str2 = (String) p447w1.r.a(yVar6.m(), p447w1.E.f80106b);
                    if (str2 != null) {
                        jVar2.h(str2);
                        Unit unit119 = Unit.f62964a;
                    }
                    jVar = jVar2;
                } else if (accessibilityManager.isEnabled()) {
                    jVar = null;
                } else {
                    jVar = new p488y2.j(AccessibilityNodeInfo.obtain());
                }
            } else if (accessibilityManager.isEnabled()) {
                jVar = null;
            } else {
                jVar = new p488y2.j(AccessibilityNodeInfo.obtain());
            }
            if (bVar.f30109M) {
                if (i10 == bVar.f30141x) {
                    bVar.f30107H = jVar;
                }
                if (i10 == bVar.f30142y) {
                    bVar.f30108L = jVar;
                }
            }
            return jVar;
        }

        @Override // p488y2.k
        public final p488y2.j c(int i10) {
            b bVar = b.this;
            if (i10 != 1) {
                if (i10 == 2) {
                    return b(bVar.f30141x);
                }
                throw new IllegalArgumentException(F9.c.a(i10, "Unknown focus type: "));
            }
            int i11 = bVar.f30142y;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        /* JADX WARN: Code duplicated, block: B:114:0x0212  */
        /* JADX WARN: Code duplicated, block: B:403:0x0688  */
        /* JADX WARN: Code duplicated, block: B:410:0x069c  */
        /* JADX WARN: Code duplicated, block: B:412:0x06a0  */
        /* JADX WARN: Code duplicated, block: B:414:0x06b5  */
        /* JADX WARN: Code duplicated, block: B:416:0x06b9  */
        /* JADX WARN: Code restructure failed: missing block: B:496:0x0189, code lost:
        
            r1 = null;
         */
        @Override // p488y2.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean d(int r21, int r22, android.os.Bundle r23) {
            /*
                Method dump skipped, instruction units count: 2118
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.b.c.d(int, int, android.os.Bundle):boolean");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f30144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f30147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f30149f;

        public d(y yVar, int i10, int i11, int i12, int i13, long j10) {
            this.f30144a = yVar;
            this.f30145b = i10;
            this.f30146c = i11;
            this.f30147d = i12;
            this.f30148e = i13;
            this.f30149f = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements l<y, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f30150a = new e(1);

        @Override // p308oi.l
        public final Boolean invoke(y yVar) {
            C6562q c6562qK = yVar.k();
            return Boolean.valueOf(c6562qK.f80178a.b(D.f80050A));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p447w1.L {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f0 f30152b;

        public f(f0 f0Var) {
            this.f30152b = f0Var;
        }

        @Override // p447w1.L
        public final <T> void d(K<T> k10, T t9) {
            if (t9 == this.f30152b) {
                this.f30151a = true;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements l<AccessibilityEvent, Boolean> {
        public g() {
            super(1);
        }

        @Override // p308oi.l
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            b bVar = b.this;
            return Boolean.valueOf(bVar.f30121d.getParent().requestSendAccessibilityEvent(bVar.f30121d, accessibilityEvent));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements l<W0, Unit> {
        public h() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(W0 w10) {
            W0 w11 = w10;
            b bVar = b.this;
            bVar.getClass();
            if (w11.f67863b.contains(w11)) {
                A0 snapshotObserver = bVar.f30121d.getSnapshotObserver();
                snapshotObserver.f66444a.c(w11, bVar.f30140p0, new C5685u(w11, bVar));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements l<E, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f30155a = new i(1);

        @Override // p308oi.l
        public final Boolean invoke(E e10) {
            C6562q c6562qU = e10.u();
            boolean z10 = false;
            if (c6562qU != null && c6562qU.f80180c) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements l<E, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f30156a = new j(1);

        @Override // p308oi.l
        public final Boolean invoke(E e10) {
            return Boolean.valueOf(e10.f66494i0.d(8));
        }
    }

    static {
        int[] iArr = {com.apple.android.music.R.id.accessibility_custom_action_0, com.apple.android.music.R.id.accessibility_custom_action_1, com.apple.android.music.R.id.accessibility_custom_action_2, com.apple.android.music.R.id.accessibility_custom_action_3, com.apple.android.music.R.id.accessibility_custom_action_4, com.apple.android.music.R.id.accessibility_custom_action_5, com.apple.android.music.R.id.accessibility_custom_action_6, com.apple.android.music.R.id.accessibility_custom_action_7, com.apple.android.music.R.id.accessibility_custom_action_8, com.apple.android.music.R.id.accessibility_custom_action_9, com.apple.android.music.R.id.accessibility_custom_action_10, com.apple.android.music.R.id.accessibility_custom_action_11, com.apple.android.music.R.id.accessibility_custom_action_12, com.apple.android.music.R.id.accessibility_custom_action_13, com.apple.android.music.R.id.accessibility_custom_action_14, com.apple.android.music.R.id.accessibility_custom_action_15, com.apple.android.music.R.id.accessibility_custom_action_16, com.apple.android.music.R.id.accessibility_custom_action_17, com.apple.android.music.R.id.accessibility_custom_action_18, com.apple.android.music.R.id.accessibility_custom_action_19, com.apple.android.music.R.id.accessibility_custom_action_20, com.apple.android.music.R.id.accessibility_custom_action_21, com.apple.android.music.R.id.accessibility_custom_action_22, com.apple.android.music.R.id.accessibility_custom_action_23, com.apple.android.music.R.id.accessibility_custom_action_24, com.apple.android.music.R.id.accessibility_custom_action_25, com.apple.android.music.R.id.accessibility_custom_action_26, com.apple.android.music.R.id.accessibility_custom_action_27, com.apple.android.music.R.id.accessibility_custom_action_28, com.apple.android.music.R.id.accessibility_custom_action_29, com.apple.android.music.R.id.accessibility_custom_action_30, com.apple.android.music.R.id.accessibility_custom_action_31};
        A a10 = C1102j.f3638a;
        A a11 = new A(32);
        int i10 = a11.f3637b;
        if (i10 < 0) {
            E.a.m("");
            throw null;
        }
        int i11 = i10 + 32;
        a11.f(i11);
        int[] iArr2 = a11.f3636a;
        int i12 = a11.f3637b;
        if (i10 != i12) {
            C5335f0.f(i11, i10, i12, iArr2, iArr2);
        }
        C5335f0.k(i10, 0, 12, iArr, iArr2);
        a11.f3637b += 32;
        f30106q0 = a11;
    }

    public b(androidx.compose.ui.platform.a aVar) {
        this.f30121d = aVar;
        Object systemService = aVar.getContext().getSystemService("accessibility");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f30127g = (AccessibilityManager) systemService;
        this.f30129h = 100L;
        this.f30134k = new Handler(Looper.getMainLooper());
        this.l = new c();
        this.f30141x = Integer.MIN_VALUE;
        this.f30142y = Integer.MIN_VALUE;
        this.f30110Q = new B<>();
        this.f30111T = new B<>();
        this.f30112U = new c0<>(0);
        this.f30113V = new c0<>(0);
        this.f30114W = -1;
        this.f30116Y = new C1094b<>(null);
        this.f30117Z = Pj.k.a(1, 6, null);
        this.f30118a0 = true;
        B b10 = C1104l.f3644a;
        kotlin.jvm.internal.l.e(b10, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f30120c0 = b10;
        this.f30122d0 = new C((Object) null);
        this.f30124e0 = new C1117z();
        this.f30126f0 = new C1117z();
        this.f30128g0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f30130h0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f30131i0 = new p();
        this.f30133j0 = new B<>();
        y yVarA = aVar.getSemanticsOwner().a();
        kotlin.jvm.internal.l.e(b10, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f30135k0 = new X0(yVarA, b10);
        int i10 = C1099g.f3623a;
        this.f30137m0 = new C1117z();
        aVar.addOnAttachStateChangeListener(this);
        this.f30138n0 = new r(this, 1);
        this.f30139o0 = new ArrayList();
        this.f30140p0 = new h();
    }

    public static /* synthetic */ void E(b bVar, int i10, int i11, Integer num, int i12) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        bVar.D(i10, i11, num, null);
    }

    public static Rect L(U u9, float f10, float f11) {
        if (!(u9 instanceof U.b) && !(u9 instanceof U.c)) {
            return null;
        }
        U0.d dVarA = u9.a();
        return new Rect((int) (dVarA.f21745a + f10), (int) (dVarA.f21746b + f11), (int) (dVarA.f21747c + f10), (int) (dVarA.f21748d + f11));
    }

    public static float[] N(U u9) {
        if (!(u9 instanceof U.c)) {
            return null;
        }
        U.c cVar = (U.c) u9;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.f23207a.f21753e >> 32));
        U0.e eVar = cVar.f23207a;
        return new float[]{fIntBitsToFloat, Float.intBitsToFloat((int) (eVar.f21753e & 4294967295L)), Float.intBitsToFloat((int) (eVar.f21754f >> 32)), Float.intBitsToFloat((int) (eVar.f21754f & 4294967295L)), Float.intBitsToFloat((int) (eVar.f21755g >> 32)), Float.intBitsToFloat((int) (eVar.f21755g & 4294967295L)), Float.intBitsToFloat((int) (eVar.f21756h >> 32)), Float.intBitsToFloat((int) (4294967295L & eVar.f21756h))};
    }

    public static Region O(U u9, float f10, float f11) {
        if (!(u9 instanceof U.a)) {
            return null;
        }
        U.a aVar = (U.a) u9;
        U0.d dVarJ = aVar.f23205a.a().j(f10, f11);
        Region region = new Region(new Rect((int) (dVarJ.f21745a + 0.0f), (int) (dVarJ.f21746b + 0.0f), (int) (dVarJ.f21747c + 0.0f), (int) (dVarJ.f21748d + 0.0f)));
        Region region2 = new Region();
        C2545k c2545k = aVar.f23205a;
        if (c2545k == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = c2545k.f23283a;
        path.offset(f10, f11);
        region2.setPath(path, region);
        return region2;
    }

    public static CharSequence P(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i10 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i10 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i10);
                kotlin.jvm.internal.l.e(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String t(y yVar) {
        C7015c c7015c;
        if (yVar != null) {
            K<List<String>> k10 = D.f80066a;
            C6562q c6562q = yVar.f80189d;
            F.K<K<?>, Object> k11 = c6562q.f80178a;
            if (k11.b(k10)) {
                return Q1.a.b((List) c6562q.g(k10), ",", null, 62);
            }
            K<C7015c> k12 = D.f80055F;
            if (k11.b(k12)) {
                C7015c c7015c2 = (C7015c) p447w1.r.a(c6562q, k12);
                if (c7015c2 != null) {
                    return c7015c2.f86347b;
                }
            } else {
                List list = (List) p447w1.r.a(c6562q, D.f80051B);
                if (list != null && (c7015c = (C7015c) v.d0(list)) != null) {
                    return c7015c.f86347b;
                }
            }
        }
        return null;
    }

    public static final boolean x(C6559n c6559n, float f10) {
        p308oi.a<Float> aVar = c6559n.f80147a;
        if (f10 >= 0.0f || aVar.invoke().floatValue() <= 0.0f) {
            return f10 > 0.0f && aVar.invoke().floatValue() < c6559n.f80148b.invoke().floatValue();
        }
        return true;
    }

    public static final boolean y(C6559n c6559n) {
        p308oi.a<Float> aVar = c6559n.f80147a;
        if (aVar.invoke().floatValue() > 0.0f) {
            return true;
        }
        aVar.invoke().floatValue();
        c6559n.f80148b.invoke().floatValue();
        return false;
    }

    public static final boolean z(C6559n c6559n) {
        p308oi.a<Float> aVar = c6559n.f80147a;
        if (aVar.invoke().floatValue() < c6559n.f80148b.invoke().floatValue()) {
            return true;
        }
        aVar.invoke().floatValue();
        return false;
    }

    public final int A(int i10) {
        if (i10 == this.f30121d.getSemanticsOwner().a().f80192g) {
            return -1;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008e A[LOOP:1: B:16:0x0052->B:29:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0091 A[EDGE_INSN: B:45:0x0091->B:30:0x0091 BREAK  A[LOOP:1: B:16:0x0052->B:29:0x008e], SYNTHETIC] */
    public final void B(y yVar, X0 x10) {
        int[] iArr = C1106n.f3649a;
        C c10 = new C((Object) null);
        List listJ = y.j(4, yVar);
        int size = listJ.size();
        int i10 = 0;
        while (true) {
            E e10 = yVar.f80188c;
            if (i10 >= size) {
                C c11 = x10.f67871b;
                int[] iArr2 = c11.f3646b;
                long[] jArr = c11.f3645a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j10 = jArr[i11];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i11 != length) {
                                break;
                                break;
                            }
                            i11++;
                        } else {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((255 & j10) < 128 && !c10.a(iArr2[(i11 << 3) + i13])) {
                                    w(e10);
                                    return;
                                }
                                j10 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            } else if (i11 != length) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                List listJ2 = y.j(4, yVar);
                int size2 = listJ2.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    y yVar2 = (y) listJ2.get(i14);
                    X0 x0B = this.f30133j0.b(yVar2.f80192g);
                    if (x0B != null && s().a(yVar2.f80192g)) {
                        B(yVar2, x0B);
                    }
                }
                return;
            }
            y yVar3 = (y) listJ.get(i10);
            if (s().a(yVar3.f80192g)) {
                C c12 = x10.f67871b;
                int i15 = yVar3.f80192g;
                if (!c12.a(i15)) {
                    w(e10);
                    return;
                }
                c10.b(i15);
            }
            i10++;
        }
    }

    public final boolean C(AccessibilityEvent accessibilityEvent) {
        if (!v()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f30109M = true;
        }
        try {
            return ((Boolean) this.f30125f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f30109M = false;
        }
    }

    public final boolean D(int i10, int i11, Integer num, List<String> list) {
        if (i10 == Integer.MIN_VALUE || !v()) {
            return false;
        }
        AccessibilityEvent accessibilityEventO = o(i10, i11);
        if (num != null) {
            accessibilityEventO.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventO.setContentDescription(Q1.a.b(list, ",", null, 62));
        }
        return C(accessibilityEventO);
    }

    public final void F(int i10, int i11, String str) {
        AccessibilityEvent accessibilityEventO = o(A(i10), 32);
        accessibilityEventO.setContentChangeTypes(i11);
        if (str != null) {
            accessibilityEventO.getText().add(str);
        }
        C(accessibilityEventO);
    }

    public final void G(int i10) {
        d dVar = this.f30119b0;
        if (dVar != null) {
            y yVar = dVar.f30144a;
            if (i10 != yVar.f80192g) {
                return;
            }
            if (SystemClock.uptimeMillis() - dVar.f30149f <= 1000) {
                AccessibilityEvent accessibilityEventO = o(A(yVar.f80192g), 131072);
                accessibilityEventO.setFromIndex(dVar.f30147d);
                accessibilityEventO.setToIndex(dVar.f30148e);
                accessibilityEventO.setAction(dVar.f30145b);
                accessibilityEventO.setMovementGranularity(dVar.f30146c);
                accessibilityEventO.getText().add(t(yVar));
                C(accessibilityEventO);
            }
        }
        this.f30119b0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:185:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:207:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:209:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:46:0x0107  */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    /* JADX WARN: Code duplicated, block: B:51:0x012b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:55:0x013d  */
    public final void H(AbstractC1103k<p447w1.A> abstractC1103k) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i10;
        int i11;
        int i12;
        int i13;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        X0 x0B;
        int i19;
        C6562q c6562q;
        boolean z10;
        boolean z11;
        int i20;
        F.K<K<?>, Object> k10;
        ArrayList arrayList3;
        int i21;
        int i22;
        int i23;
        int i24;
        C6562q c6562q2;
        boolean z12;
        K<String> k11;
        boolean zC;
        F.K<K<?>, Object> k12;
        boolean z13;
        boolean z14;
        String str;
        int i25;
        C6562q c6562q3;
        int i26;
        int i27;
        int i28;
        int i29;
        AccessibilityEvent accessibilityEventP;
        int i30;
        Object obj;
        String str2;
        b bVar = this;
        AbstractC1103k<p447w1.A> abstractC1103k2 = abstractC1103k;
        ArrayList arrayList4 = bVar.f30139o0;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = abstractC1103k2.f3640b;
        long[] jArr3 = abstractC1103k2.f3639a;
        int i31 = 2;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i32 = 0;
        while (true) {
            long j10 = jArr3[i32];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i33 = 8;
                int i34 = 8 - ((~(i32 - length)) >>> 31);
                long j11 = j10;
                int i35 = 0;
                while (i35 < i34) {
                    if ((j11 & 255) >= 128 || (x0B = bVar.f30133j0.b((i18 = iArr3[(i32 << 3) + i35]))) == null) {
                        i13 = i35;
                        arrayList2 = arrayList5;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i14 = i31;
                        i15 = length;
                        i16 = i32;
                        i17 = i34;
                    } else {
                        i14 = i31;
                        p447w1.A aB = abstractC1103k2.b(i18);
                        y yVar = aB != null ? aB.f80043a : null;
                        if (yVar == null) {
                            throw C1336f.a("no value for specified key");
                        }
                        C6562q c6562q4 = yVar.f80189d;
                        F.K<K<?>, Object> k13 = c6562q4.f80178a;
                        int i36 = i33;
                        Object[] objArr = k13.f3548b;
                        Object[] objArr2 = k13.f3549c;
                        long[] jArr4 = k13.f3547a;
                        i13 = i35;
                        int length2 = jArr4.length - 2;
                        C6562q c6562q5 = x0B.f67870a;
                        if (length2 >= 0) {
                            int i37 = i34;
                            int i38 = 0;
                            z10 = false;
                            while (true) {
                                long j12 = jArr4[i38];
                                iArr2 = iArr3;
                                jArr2 = jArr3;
                                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i39 = 8 - ((~(i38 - length2)) >>> 31);
                                    long j13 = j12;
                                    int i40 = 0;
                                    while (i40 < i39) {
                                        if ((j13 & 255) < 128) {
                                            int i41 = (i38 << 3) + i40;
                                            Object obj2 = objArr[i41];
                                            Object obj3 = objArr2[i41];
                                            K k14 = (K) obj2;
                                            i23 = length2;
                                            K<C6559n> k15 = D.f80085u;
                                            if (kotlin.jvm.internal.l.c(k14, k15)) {
                                                i21 = i40;
                                            } else {
                                                i21 = i40;
                                                if (!kotlin.jvm.internal.l.c(k14, D.f80086v)) {
                                                    z12 = false;
                                                }
                                                if (z12 && kotlin.jvm.internal.l.c(obj3, p447w1.r.a(c6562q5, k14))) {
                                                    arrayList3 = arrayList5;
                                                    i22 = i36;
                                                } else {
                                                    k11 = D.f80069d;
                                                    zC = kotlin.jvm.internal.l.c(k14, k11);
                                                    arrayList3 = arrayList5;
                                                    k12 = c6562q5.f80178a;
                                                    if (zC) {
                                                        kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.String");
                                                        str2 = (String) obj3;
                                                        if (k12.b(k11)) {
                                                            bVar.F(i18, i36, str2);
                                                        }
                                                        Unit unit = Unit.f62964a;
                                                        k13 = k13;
                                                        length = length;
                                                        i32 = i32;
                                                        i22 = 8;
                                                    } else if (!kotlin.jvm.internal.l.c(k14, D.f80067b) || kotlin.jvm.internal.l.c(k14, D.f80059J)) {
                                                        k13 = k13;
                                                        length = length;
                                                        i32 = i32;
                                                        i37 = i37;
                                                        i23 = i23;
                                                        i24 = i18;
                                                        c6562q2 = c6562q5;
                                                        i22 = 8;
                                                        E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                        E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                    } else if (kotlin.jvm.internal.l.c(k14, D.f80068c)) {
                                                        i22 = 8;
                                                        E(bVar, bVar.A(i18), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                        E(bVar, bVar.A(i18), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                    } else {
                                                        K<Boolean> k16 = D.f80058I;
                                                        boolean zC2 = kotlin.jvm.internal.l.c(k14, k16);
                                                        length = length;
                                                        E e10 = yVar.f80188c;
                                                        i32 = i32;
                                                        if (zC2) {
                                                            C6557l c6557l = (C6557l) p447w1.r.a(c6562q4, D.f80088y);
                                                            if (!(c6557l != null && c6557l.f80145a == 4)) {
                                                                i30 = 8;
                                                                obj = null;
                                                                E(bVar, bVar.A(i18), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                                E(bVar, bVar.A(i18), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                            } else if (kotlin.jvm.internal.l.c(p447w1.r.a(c6562q4, k16), Boolean.TRUE)) {
                                                                AccessibilityEvent accessibilityEventO = bVar.o(bVar.A(i18), 4);
                                                                y yVar2 = new y(yVar.f80186a, true, e10, c6562q4);
                                                                List list = (List) p447w1.r.a(yVar2.k(), D.f80066a);
                                                                obj = null;
                                                                String strB = list != null ? Q1.a.b(list, ",", null, 62) : null;
                                                                List list2 = (List) p447w1.r.a(yVar2.k(), D.f80051B);
                                                                String strB2 = list2 != null ? Q1.a.b(list2, ",", null, 62) : null;
                                                                if (strB != null) {
                                                                    accessibilityEventO.setContentDescription(strB);
                                                                    Unit unit2 = Unit.f62964a;
                                                                }
                                                                if (strB2 != null) {
                                                                    accessibilityEventO.getText().add(strB2);
                                                                }
                                                                bVar.C(accessibilityEventO);
                                                                i30 = 8;
                                                            } else {
                                                                obj = null;
                                                                i30 = 8;
                                                                E(bVar, bVar.A(i18), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                            }
                                                            i24 = i18;
                                                            c6562q2 = c6562q5;
                                                            k13 = k13;
                                                            i22 = i30;
                                                            i37 = i37;
                                                            i23 = i23;
                                                        } else {
                                                            if (kotlin.jvm.internal.l.c(k14, D.f80066a)) {
                                                                int iA = bVar.A(i18);
                                                                kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                                bVar.D(iA, com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 4, (List) obj3);
                                                                i24 = i18;
                                                                c6562q2 = c6562q5;
                                                                k13 = k13;
                                                                i37 = i37;
                                                                i23 = i23;
                                                            } else {
                                                                K<C7015c> k17 = D.f80055F;
                                                                String str3 = "";
                                                                if (kotlin.jvm.internal.l.c(k14, k17)) {
                                                                    if (k13.b(C6561p.f80163k)) {
                                                                        C7015c c7015c = (C7015c) p447w1.r.a(c6562q5, k17);
                                                                        if (c7015c == null) {
                                                                            c7015c = "";
                                                                        }
                                                                        CharSequence charSequence = (C7015c) p447w1.r.a(c6562q4, k17);
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        C6562q c6562q6 = c6562q5;
                                                                        CharSequence charSequenceP = P(charSequence);
                                                                        int length3 = c7015c.length();
                                                                        int length4 = charSequence.length();
                                                                        int i42 = length3 > length4 ? length4 : length3;
                                                                        c6562q3 = c6562q6;
                                                                        int i43 = 0;
                                                                        while (true) {
                                                                            i27 = length3;
                                                                            if (i43 >= i42) {
                                                                                i28 = length4;
                                                                                break;
                                                                            }
                                                                            i28 = length4;
                                                                            if (c7015c.charAt(i43) != charSequence.charAt(i43)) {
                                                                                break;
                                                                            }
                                                                            i43++;
                                                                            length3 = i27;
                                                                            length4 = i28;
                                                                        }
                                                                        int i44 = 0;
                                                                        while (true) {
                                                                            if (i44 >= i42 - i43) {
                                                                                i29 = i44;
                                                                                break;
                                                                            }
                                                                            i29 = i44;
                                                                            if (c7015c.charAt((i27 - 1) - i44) != charSequence.charAt((i28 - 1) - i29)) {
                                                                                break;
                                                                            } else {
                                                                                i44 = i29 + 1;
                                                                            }
                                                                        }
                                                                        int i45 = (i27 - i29) - i43;
                                                                        int i46 = (i28 - i29) - i43;
                                                                        K<Unit> k18 = D.f80060K;
                                                                        boolean zB = k12.b(k18);
                                                                        boolean zB2 = k13.b(k18);
                                                                        boolean zB3 = k12.b(D.f80055F);
                                                                        boolean z15 = zB3 && !zB && zB2;
                                                                        boolean z16 = zB3 && zB && !zB2;
                                                                        if (z15 || z16) {
                                                                            i25 = i18;
                                                                            i26 = 8;
                                                                            accessibilityEventP = bVar.p(bVar.A(i18), 0, 0, Integer.valueOf(i28), charSequenceP);
                                                                        } else {
                                                                            accessibilityEventP = bVar.o(bVar.A(i18), 16);
                                                                            accessibilityEventP.setFromIndex(i43);
                                                                            accessibilityEventP.setRemovedCount(i45);
                                                                            accessibilityEventP.setAddedCount(i46);
                                                                            accessibilityEventP.setBeforeText(c7015c);
                                                                            accessibilityEventP.getText().add(charSequenceP);
                                                                            i25 = i18;
                                                                            i26 = 8;
                                                                        }
                                                                        accessibilityEventP.setClassName("android.widget.EditText");
                                                                        bVar.C(accessibilityEventP);
                                                                        if (z15 || z16) {
                                                                            long j14 = ((W) c6562q4.g(D.f80056G)).f86329a;
                                                                            accessibilityEventP.setFromIndex((int) (j14 >> 32));
                                                                            accessibilityEventP.setToIndex((int) (j14 & 4294967295L));
                                                                            bVar.C(accessibilityEventP);
                                                                        }
                                                                        Unit unit3 = Unit.f62964a;
                                                                    } else {
                                                                        i25 = i18;
                                                                        c6562q3 = c6562q5;
                                                                        k13 = k13;
                                                                        i26 = 8;
                                                                        E(bVar, bVar.A(i25), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, Integer.valueOf(i14), 8);
                                                                    }
                                                                    i22 = i26;
                                                                    i24 = i25;
                                                                    i37 = i37;
                                                                    i23 = i23;
                                                                    c6562q2 = c6562q3;
                                                                } else {
                                                                    i24 = i18;
                                                                    c6562q2 = c6562q5;
                                                                    k13 = k13;
                                                                    i37 = i37;
                                                                    K<W> k19 = D.f80056G;
                                                                    boolean zC3 = kotlin.jvm.internal.l.c(k14, k19);
                                                                    int i47 = yVar.f80192g;
                                                                    if (zC3) {
                                                                        C7015c c7015c2 = (C7015c) p447w1.r.a(c6562q4, k17);
                                                                        if (c7015c2 != null && (str = c7015c2.f86347b) != null) {
                                                                            str3 = str;
                                                                        }
                                                                        W w = (W) c6562q4.g(k19);
                                                                        int iA2 = bVar.A(i24);
                                                                        long j15 = w.f86329a;
                                                                        i23 = i23;
                                                                        bVar = this;
                                                                        bVar.C(bVar.p(iA2, Integer.valueOf((int) (j15 >> 32)), Integer.valueOf((int) (j15 & 4294967295L)), Integer.valueOf(str3.length()), P(str3)));
                                                                        bVar.G(i47);
                                                                        Unit unit4 = Unit.f62964a;
                                                                        c6562q2 = c6562q2;
                                                                    } else {
                                                                        i23 = i23;
                                                                        if (kotlin.jvm.internal.l.c(k14, k15) || kotlin.jvm.internal.l.c(k14, D.f80086v)) {
                                                                            bVar.w(e10);
                                                                            W0 w0A = Y0.a(i24, arrayList4);
                                                                            kotlin.jvm.internal.l.d(w0A);
                                                                            w0A.f67866e = (C6559n) p447w1.r.a(c6562q4, k15);
                                                                            w0A.f67867f = (C6559n) p447w1.r.a(c6562q4, D.f80086v);
                                                                            if (w0A.f67863b.contains(w0A)) {
                                                                                bVar.f30121d.getSnapshotObserver().f66444a.c(w0A, bVar.f30140p0, new C5685u(w0A, bVar));
                                                                            }
                                                                            Unit unit5 = Unit.f62964a;
                                                                        } else if (kotlin.jvm.internal.l.c(k14, D.f80076k)) {
                                                                            kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                                                                            if (((Boolean) obj3).booleanValue()) {
                                                                                i22 = 8;
                                                                                bVar.C(bVar.o(bVar.A(i47), 8));
                                                                            } else {
                                                                                i22 = 8;
                                                                            }
                                                                            E(bVar, bVar.A(i47), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, i22);
                                                                        } else {
                                                                            K<List<C6552g>> k20 = C6561p.f80174x;
                                                                            if (kotlin.jvm.internal.l.c(k14, k20)) {
                                                                                List list3 = (List) c6562q4.g(k20);
                                                                                List list4 = (List) p447w1.r.a(c6562q2, k20);
                                                                                if (list4 != null) {
                                                                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                                    int size = list3.size();
                                                                                    for (int i48 = 0; i48 < size; i48++) {
                                                                                        linkedHashSet.add(((C6552g) list3.get(i48)).f80137a);
                                                                                    }
                                                                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                                                                    int size2 = list4.size();
                                                                                    for (int i49 = 0; i49 < size2; i49++) {
                                                                                        linkedHashSet2.add(((C6552g) list4.get(i49)).f80137a);
                                                                                    }
                                                                                    if (linkedHashSet.containsAll(linkedHashSet2) && linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                        z13 = false;
                                                                                    } else {
                                                                                        z13 = true;
                                                                                    }
                                                                                } else if (list3.isEmpty()) {
                                                                                    z13 = z10;
                                                                                } else {
                                                                                    z13 = true;
                                                                                }
                                                                                Unit unit6 = Unit.f62964a;
                                                                            } else {
                                                                                if (obj3 instanceof C6546a) {
                                                                                    C6546a c6546a = (C6546a) obj3;
                                                                                    Object objA = p447w1.r.a(c6562q2, k14);
                                                                                    if (c6546a != objA) {
                                                                                        if (objA instanceof C6546a) {
                                                                                            C6546a c6546a2 = (C6546a) objA;
                                                                                            if (kotlin.jvm.internal.l.c(c6546a.f80127a, c6546a2.f80127a)) {
                                                                                                T t9 = c6546a2.f80128b;
                                                                                                T t10 = c6546a.f80128b;
                                                                                                z14 = (t10 != 0 || t9 == 0) && (t10 == 0 || t9 != 0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (z14) {
                                                                                        z13 = false;
                                                                                    } else {
                                                                                        z13 = true;
                                                                                    }
                                                                                } else {
                                                                                    z13 = true;
                                                                                }
                                                                                Unit unit7 = Unit.f62964a;
                                                                            }
                                                                            z10 = z13;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i22 = 8;
                                                        }
                                                    }
                                                    j13 >>= i22;
                                                    int i50 = i23;
                                                    i40 = i21 + 1;
                                                    length2 = i50;
                                                    c6562q5 = c6562q2;
                                                    i36 = i22;
                                                    i37 = i37;
                                                    i18 = i24;
                                                    arrayList5 = arrayList3;
                                                    length = length;
                                                    i32 = i32;
                                                    k13 = k13;
                                                }
                                            }
                                            W0 w0A2 = Y0.a(i18, arrayList5);
                                            if (w0A2 != null) {
                                                z12 = false;
                                            } else {
                                                w0A2 = new W0(i18, arrayList4);
                                                z12 = true;
                                            }
                                            arrayList4.add(w0A2);
                                            if (z12) {
                                                k11 = D.f80069d;
                                                zC = kotlin.jvm.internal.l.c(k14, k11);
                                                arrayList3 = arrayList5;
                                                k12 = c6562q5.f80178a;
                                                if (zC) {
                                                    kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.String");
                                                    str2 = (String) obj3;
                                                    if (k12.b(k11)) {
                                                        bVar.F(i18, i36, str2);
                                                    }
                                                    Unit unit8 = Unit.f62964a;
                                                    k13 = k13;
                                                    length = length;
                                                    i32 = i32;
                                                    i22 = 8;
                                                } else if (kotlin.jvm.internal.l.c(k14, D.f80067b)) {
                                                    k13 = k13;
                                                    length = length;
                                                    i32 = i32;
                                                    i37 = i37;
                                                    i23 = i23;
                                                    i24 = i18;
                                                    c6562q2 = c6562q5;
                                                    i22 = 8;
                                                    E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                    E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                } else {
                                                    k13 = k13;
                                                    length = length;
                                                    i32 = i32;
                                                    i37 = i37;
                                                    i23 = i23;
                                                    i24 = i18;
                                                    c6562q2 = c6562q5;
                                                    i22 = 8;
                                                    E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                    E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                }
                                            } else {
                                                k11 = D.f80069d;
                                                zC = kotlin.jvm.internal.l.c(k14, k11);
                                                arrayList3 = arrayList5;
                                                k12 = c6562q5.f80178a;
                                                if (zC) {
                                                    kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.String");
                                                    str2 = (String) obj3;
                                                    if (k12.b(k11)) {
                                                        bVar.F(i18, i36, str2);
                                                    }
                                                    Unit unit9 = Unit.f62964a;
                                                    k13 = k13;
                                                    length = length;
                                                    i32 = i32;
                                                    i22 = 8;
                                                } else if (kotlin.jvm.internal.l.c(k14, D.f80067b)) {
                                                    k13 = k13;
                                                    length = length;
                                                    i32 = i32;
                                                    i37 = i37;
                                                    i23 = i23;
                                                    i24 = i18;
                                                    c6562q2 = c6562q5;
                                                    i22 = 8;
                                                    E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                    E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                } else {
                                                    k13 = k13;
                                                    length = length;
                                                    i32 = i32;
                                                    i37 = i37;
                                                    i23 = i23;
                                                    i24 = i18;
                                                    c6562q2 = c6562q5;
                                                    i22 = 8;
                                                    E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                    E(bVar, bVar.A(i24), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                }
                                            }
                                            j13 >>= i22;
                                            int i51 = i23;
                                            i40 = i21 + 1;
                                            length2 = i51;
                                            c6562q5 = c6562q2;
                                            i36 = i22;
                                            i37 = i37;
                                            i18 = i24;
                                            arrayList5 = arrayList3;
                                            length = length;
                                            i32 = i32;
                                            k13 = k13;
                                        } else {
                                            k13 = k13;
                                            arrayList3 = arrayList5;
                                            i21 = i40;
                                            length = length;
                                            i32 = i32;
                                            i22 = i36;
                                            i37 = i37;
                                            i23 = length2;
                                        }
                                        i24 = i18;
                                        c6562q2 = c6562q5;
                                        j13 >>= i22;
                                        int i52 = i23;
                                        i40 = i21 + 1;
                                        length2 = i52;
                                        c6562q5 = c6562q2;
                                        i36 = i22;
                                        i37 = i37;
                                        i18 = i24;
                                        arrayList5 = arrayList3;
                                        length = length;
                                        i32 = i32;
                                        k13 = k13;
                                    }
                                    i20 = length2;
                                    k10 = k13;
                                    arrayList2 = arrayList5;
                                    i15 = length;
                                    i16 = i32;
                                    i17 = i37;
                                    i19 = i18;
                                    c6562q = c6562q5;
                                    if (i39 != i36) {
                                        break;
                                    }
                                } else {
                                    i20 = length2;
                                    k10 = k13;
                                    arrayList2 = arrayList5;
                                    i15 = length;
                                    i16 = i32;
                                    i17 = i37;
                                    i19 = i18;
                                    c6562q = c6562q5;
                                }
                                if (i38 == i20) {
                                    break;
                                }
                                i38++;
                                c6562q5 = c6562q;
                                i37 = i17;
                                length2 = i20;
                                i18 = i19;
                                iArr3 = iArr2;
                                jArr3 = jArr2;
                                arrayList5 = arrayList2;
                                length = i15;
                                i32 = i16;
                                k13 = k10;
                                i36 = 8;
                            }
                        } else {
                            arrayList2 = arrayList5;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i15 = length;
                            i16 = i32;
                            i19 = i18;
                            i17 = i34;
                            c6562q = c6562q5;
                            z10 = false;
                        }
                        if (!z10) {
                            Iterator<Map.Entry<? extends K<?>, ? extends Object>> it = c6562q.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z11 = false;
                                    break;
                                }
                                if (!yVar.k().f80178a.b(it.next().getKey())) {
                                    z11 = true;
                                    break;
                                }
                            }
                            z10 = z11;
                        }
                        if (z10) {
                            i33 = 8;
                            E(bVar, bVar.A(i19), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                        } else {
                            i33 = 8;
                        }
                    }
                    j11 >>= i33;
                    i35 = i13 + 1;
                    abstractC1103k2 = abstractC1103k;
                    i34 = i17;
                    i31 = i14;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    arrayList5 = arrayList2;
                    length = i15;
                    i32 = i16;
                }
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                i10 = i31;
                int i53 = length;
                int i54 = i32;
                if (i34 != i33) {
                    return;
                }
                i11 = i53;
                i12 = i54;
            } else {
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                i10 = i31;
                i11 = length;
                i12 = i32;
            }
            if (i12 == i11) {
                return;
            }
            i32 = i12 + 1;
            abstractC1103k2 = abstractC1103k;
            length = i11;
            i31 = i10;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList5 = arrayList;
        }
    }

    public final void I(E e10, C c10) {
        C6562q c6562qU;
        E eC;
        if (e10.b() && !this.f30121d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(e10)) {
            if (!e10.f66494i0.d(8)) {
                e10 = C5687v.c(e10, j.f30156a);
            }
            if (e10 == null || (c6562qU = e10.u()) == null) {
                return;
            }
            if (!c6562qU.f80180c && (eC = C5687v.c(e10, i.f30155a)) != null) {
                e10 = eC;
            }
            int i10 = e10.f66480b;
            if (c10.b(i10)) {
                E(this, A(i10), com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 1, 8);
            }
        }
    }

    public final void J(E e10) {
        if (e10.b() && !this.f30121d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(e10)) {
            int i10 = e10.f66480b;
            C6559n c6559nB = this.f30110Q.b(i10);
            C6559n c6559nB2 = this.f30111T.b(i10);
            if (c6559nB == null && c6559nB2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventO = o(i10, 4096);
            if (c6559nB != null) {
                accessibilityEventO.setScrollX((int) c6559nB.f80147a.invoke().floatValue());
                accessibilityEventO.setMaxScrollX((int) c6559nB.f80148b.invoke().floatValue());
            }
            if (c6559nB2 != null) {
                accessibilityEventO.setScrollY((int) c6559nB2.f80147a.invoke().floatValue());
                accessibilityEventO.setMaxScrollY((int) c6559nB2.f80148b.invoke().floatValue());
            }
            C(accessibilityEventO);
        }
    }

    public final boolean K(y yVar, int i10, int i11, boolean z10) {
        String strT;
        C6562q c6562q = yVar.f80189d;
        K<C6546a<q<Integer, Integer, Boolean, Boolean>>> k10 = C6561p.f80162j;
        if (c6562q.f80178a.b(k10) && C5687v.a(yVar)) {
            q qVar = (q) ((C6546a) yVar.f80189d.g(k10)).f80128b;
            if (qVar != null) {
                return ((Boolean) qVar.invoke(Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
            }
        } else if ((i10 != i11 || i11 != this.f30114W) && (strT = t(yVar)) != null) {
            if (i10 < 0 || i10 != i11 || i11 > strT.length()) {
                i10 = -1;
            }
            this.f30114W = i10;
            boolean z11 = strT.length() > 0;
            int i12 = yVar.f80192g;
            C(p(A(i12), z11 ? Integer.valueOf(this.f30114W) : null, z11 ? Integer.valueOf(this.f30114W) : null, z11 ? Integer.valueOf(strT.length()) : null, strT));
            G(i12);
            return true;
        }
        return false;
    }

    public final Rect M(float f10, float f11, float f12, float f13) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f10);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f11)) & 4294967295L;
        androidx.compose.ui.platform.a aVar = this.f30121d;
        long jW = aVar.w(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jW2 = aVar.w((((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32));
        int i10 = (int) (jW >> 32);
        int i11 = (int) (jW2 >> 32);
        int i12 = (int) (jW & 4294967295L);
        int i13 = (int) (jW2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.floor(Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    public final void Q() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i10;
        int[] iArr2;
        long j13;
        int iNumberOfTrailingZeros;
        char c11;
        long j14;
        X0 x0B;
        String str;
        C c12 = new C((Object) null);
        C c13 = this.f30122d0;
        int[] iArr3 = c13.f3646b;
        long[] jArr3 = c13.f3645a;
        int length = jArr3.length - 2;
        B<X0> b10 = this.f30133j0;
        char c14 = 7;
        long j15 = -9187201950435737472L;
        int i11 = 8;
        if (length >= 0) {
            int i12 = 0;
            j11 = 128;
            while (true) {
                long j16 = jArr3[i12];
                j12 = 255;
                if ((((~j16) << c14) & j16 & j15) != j15) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j16 & 255) < 128) {
                            c11 = c14;
                            int i15 = iArr3[(i12 << 3) + i14];
                            j14 = j15;
                            p447w1.A aB = s().b(i15);
                            y yVar = aB != null ? aB.f80043a : null;
                            if (yVar == null) {
                                c12.b(i15);
                                x0B = b10.b(i15);
                                if (x0B != null) {
                                    str = (String) p447w1.r.a(x0B.f67870a, D.f80069d);
                                } else {
                                    str = null;
                                }
                                F(i15, 32, str);
                            } else if (!yVar.f80189d.f80178a.b(D.f80069d)) {
                                c12.b(i15);
                                x0B = b10.b(i15);
                                if (x0B != null) {
                                    str = (String) p447w1.r.a(x0B.f67870a, D.f80069d);
                                } else {
                                    str = null;
                                }
                                F(i15, 32, str);
                            }
                        } else {
                            c11 = c14;
                            j14 = j15;
                        }
                        j16 >>= 8;
                        i14++;
                        c14 = c11;
                        j15 = j14;
                    }
                    c10 = c14;
                    j10 = j15;
                    if (i13 != 8) {
                        break;
                    }
                } else {
                    c10 = c14;
                    j10 = j15;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                c14 = c10;
                j15 = j10;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
        }
        int[] iArr4 = c12.f3646b;
        long[] jArr4 = c12.f3645a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i16 = 0;
            while (true) {
                long j17 = jArr4[i16];
                if ((((~j17) << c10) & j17 & j10) != j10) {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j17 & j12) < j11) {
                            int i19 = iArr4[(i16 << 3) + i18];
                            int iHashCode = Integer.hashCode(i19) * (-862048943);
                            int i20 = iHashCode ^ (iHashCode << 16);
                            int i21 = i20 & 127;
                            int i22 = c13.f3647c;
                            int i23 = (i20 >>> 7) & i22;
                            i10 = i11;
                            int i24 = 0;
                            while (true) {
                                long[] jArr5 = c13.f3645a;
                                int i25 = i23 >> 3;
                                jArr2 = jArr4;
                                int i26 = (i23 & 7) << 3;
                                long j18 = (jArr5[i25] >>> i26) | ((jArr5[i25 + 1] << (64 - i26)) & ((-i26) >> 63));
                                j13 = j17;
                                long j19 = (((long) i21) * 72340172838076673L) ^ j18;
                                long j20 = (j19 - 72340172838076673L) & (~j19) & j10;
                                while (j20 != 0) {
                                    iNumberOfTrailingZeros = (i23 + (Long.numberOfTrailingZeros(j20) >> 3)) & i22;
                                    iArr2 = iArr4;
                                    if (c13.f3646b[iNumberOfTrailingZeros] == i19) {
                                        break;
                                    }
                                    j20 &= j20 - 1;
                                    iArr4 = iArr2;
                                }
                                iArr2 = iArr4;
                                if ((j18 & ((~j18) << 6) & j10) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i24 += 8;
                                i23 = (i23 + i24) & i22;
                                j17 = j13;
                                jArr4 = jArr2;
                                iArr4 = iArr2;
                            }
                            int i27 = iNumberOfTrailingZeros;
                            if (i27 >= 0) {
                                c13.f(i27);
                            }
                        } else {
                            jArr2 = jArr4;
                            i10 = i11;
                            iArr2 = iArr4;
                            j13 = j17;
                        }
                        j17 = j13 >> i10;
                        i18++;
                        i11 = i10;
                        jArr4 = jArr2;
                        iArr4 = iArr2;
                    }
                    jArr = jArr4;
                    iArr = iArr4;
                    if (i17 != i11) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i16 == length2) {
                    break;
                }
                i16++;
                jArr4 = jArr;
                iArr4 = iArr;
                i11 = 8;
            }
        }
        b10.c();
        AbstractC1103k<p447w1.A> abstractC1103kS = s();
        int[] iArr5 = abstractC1103kS.f3640b;
        Object[] objArr = abstractC1103kS.f3641c;
        long[] jArr6 = abstractC1103kS.f3639a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i28 = 0;
            while (true) {
                long j21 = jArr6[i28];
                if ((((~j21) << c10) & j21 & j10) != j10) {
                    int i29 = 8 - ((~(i28 - length3)) >>> 31);
                    for (int i30 = 0; i30 < i29; i30++) {
                        if ((j21 & j12) < j11) {
                            int i31 = (i28 << 3) + i30;
                            int i32 = iArr5[i31];
                            p447w1.A a10 = (p447w1.A) objArr[i31];
                            C6562q c6562q = a10.f80043a.f80189d;
                            K<String> k10 = D.f80069d;
                            boolean zB = c6562q.f80178a.b(k10);
                            y yVar2 = a10.f80043a;
                            if (zB && c13.b(i32)) {
                                F(i32, 16, (String) yVar2.f80189d.g(k10));
                            }
                            b10.i(i32, new X0(yVar2, s()));
                        }
                        j21 >>= 8;
                    }
                    if (i29 != 8) {
                        break;
                    }
                }
                if (i28 == length3) {
                    break;
                } else {
                    i28++;
                }
            }
        }
        this.f30135k0 = new X0(this.f30121d.getSemanticsOwner().a(), s());
    }

    @Override // p468x2.C6757a
    public final k b(View view) {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i10, p488y2.j jVar, String str, Bundle bundle) {
        y yVar;
        f0 f0Var;
        Q qB;
        RectF rectF;
        p447w1.A aB = s().b(i10);
        if (aB == null || (yVar = aB.f80043a) == null) {
            return;
        }
        String strT = t(yVar);
        boolean zC = kotlin.jvm.internal.l.c(str, this.f30128g0);
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
        if (zC) {
            int iB = this.f30124e0.b(i10);
            if (iB != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iB);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.c(str, this.f30130h0)) {
            int iB2 = this.f30126f0.b(i10);
            if (iB2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iB2);
                return;
            }
            return;
        }
        K<C6546a<l<List<Q>, Boolean>>> k10 = C6561p.f80153a;
        C6562q c6562q = yVar.f80189d;
        F.K<K<?>, Object> k11 = c6562q.f80178a;
        boolean zB = k11.b(k10);
        AbstractC5558d0 abstractC5558d0 = null;
        androidx.compose.ui.platform.a aVar = this.f30121d;
        if (zB && bundle != null && kotlin.jvm.internal.l.c(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i11 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i12 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i12 <= 0 || i11 < 0) {
                return;
            }
            if (i11 < (strT != null ? strT.length() : Log.LOG_LEVEL_OFF) && (qB = Y0.b(c6562q)) != null) {
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                while (i13 < i12) {
                    int i14 = i11 + i13;
                    if (i14 >= qB.f86313a.f86303a.f86347b.length()) {
                        arrayList.add(abstractC5558d0);
                        i11 = i11;
                        i12 = i12;
                    } else {
                        U0.d dVarB = qB.b(i14);
                        AbstractC5558d0 abstractC5558d0D = yVar.d();
                        long jI = 0;
                        if (abstractC5558d0D != null) {
                            if (!abstractC5558d0D.n1().f14366H) {
                                abstractC5558d0D = abstractC5558d0;
                            }
                            if (abstractC5558d0D != null) {
                                jI = abstractC5558d0D.I(0L);
                            }
                        }
                        U0.d dVarK = dVarB.k(jI);
                        U0.d dVarG = yVar.g();
                        U0.d dVarG2 = dVarK.i(dVarG) ? dVarK.g(dVarG) : abstractC5558d0;
                        if (dVarG2 != 0) {
                            long jW = aVar.w((((long) Float.floatToRawIntBits(dVarG2.f21746b)) & 4294967295L) | (((long) Float.floatToRawIntBits(dVarG2.f21745a)) << 32));
                            long jW2 = aVar.w((((long) Float.floatToRawIntBits(dVarG2.f21748d)) & 4294967295L) | (((long) Float.floatToRawIntBits(dVarG2.f21747c)) << 32));
                            int i15 = (int) (jW >> 32);
                            int i16 = (int) (jW2 >> 32);
                            int i17 = (int) (jW & 4294967295L);
                            int i18 = (int) (jW2 & 4294967295L);
                            rectF = new RectF(Math.min(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16)), Math.min(Float.intBitsToFloat(i17), Float.intBitsToFloat(i18)), Math.max(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16)), Math.max(Float.intBitsToFloat(i17), Float.intBitsToFloat(i18)));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i13++;
                    i12 = i12;
                    i11 = i11;
                    abstractC5558d0 = null;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
            return;
        }
        K<String> k12 = D.f80089z;
        if (k11.b(k12) && bundle != null && kotlin.jvm.internal.l.c(str, "androidx.compose.ui.semantics.testTag")) {
            String str2 = (String) p447w1.r.a(c6562q, k12);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.c(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, yVar.f80192g);
            return;
        }
        boolean zC2 = kotlin.jvm.internal.l.c(str, "androidx.compose.ui.semantics.shapeType");
        E e10 = yVar.f80188c;
        if (zC2) {
            f0 f0Var2 = (f0) p447w1.r.a(c6562q, D.f80065P);
            if (f0Var2 != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                U0.d dVarU = u(yVar, rect, f0Var2);
                U uA = f0Var2.a(dVarU.e(), e10.f66483c0, aVar.getDensity());
                boolean z10 = uA instanceof U.b;
                float f10 = dVarU.f21746b;
                float f11 = dVarU.f21745a;
                if (z10) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", L(uA, f11, f10));
                    return;
                } else if (uA instanceof U.c) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", L(uA, f11, f10));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", N(uA));
                    return;
                } else {
                    if (!(uA instanceof U.a)) {
                        throw new p020ai.n();
                    }
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", O(uA, f11, f10));
                    return;
                }
            }
            return;
        }
        if (kotlin.jvm.internal.l.c(str, "androidx.compose.ui.semantics.shapeRect")) {
            f0 f0Var3 = (f0) p447w1.r.a(c6562q, D.f80065P);
            if (f0Var3 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                U0.d dVarU2 = u(yVar, rect2, f0Var3);
                Rect rectL = L(f0Var3.a(dVarU2.e(), e10.f66483c0, aVar.getDensity()), dVarU2.f21745a, dVarU2.f21746b);
                if (rectL != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectL);
                    return;
                }
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.c(str, "androidx.compose.ui.semantics.shapeCorners")) {
            f0 f0Var4 = (f0) p447w1.r.a(c6562q, D.f80065P);
            if (f0Var4 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrN = N(f0Var4.a(u(yVar, rect3, f0Var4).e(), e10.f66483c0, aVar.getDensity()));
                if (fArrN != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrN);
                    return;
                }
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.l.c(str, "androidx.compose.ui.semantics.shapeRegion") || (f0Var = (f0) p447w1.r.a(c6562q, D.f80065P)) == null) {
            return;
        }
        Rect rect4 = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect4);
        U0.d dVarU3 = u(yVar, rect4, f0Var);
        Region regionO = O(f0Var.a(dVarU3.e(), e10.f66483c0, aVar.getDensity()), dVarU3.f21745a, dVarU3.f21746b);
        if (regionO != null) {
            accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionO);
        }
    }

    public final Rect k(p447w1.A a10) {
        O1.k kVar = a10.f80044b;
        return M(kVar.f14402a, kVar.f14403b, kVar.f14404c, kVar.f14405d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005e, B:28:0x0070, B:30:0x0078, B:32:0x0081, B:34:0x0086, B:35:0x0095, B:37:0x009e, B:20:0x0047, B:23:0x004e), top: B:57:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005e, B:28:0x0070, B:30:0x0078, B:32:0x0081, B:34:0x0086, B:35:0x0095, B:37:0x009e, B:20:0x0047, B:23:0x004e), top: B:57:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: all -> 0x0037, LOOP:0: B:33:0x0084->B:34:0x0086, LOOP_END, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005e, B:28:0x0070, B:30:0x0078, B:32:0x0081, B:34:0x0086, B:35:0x0095, B:37:0x009e, B:20:0x0047, B:23:0x004e), top: B:57:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005e, B:28:0x0070, B:30:0x0078, B:32:0x0081, B:34:0x0086, B:35:0x0095, B:37:0x009e, B:20:0x0047, B:23:0x004e), top: B:57:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc A[Catch: all -> 0x00d6, TryCatch #0 {all -> 0x00d6, blocks: (B:39:0x00b9, B:41:0x00bd, B:43:0x00cc, B:47:0x00d9), top: B:55:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f3, code lost:
    
        if (Nj.S.b(r6, r2) == r3) goto L49;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00f3 -> B:50:0x00f6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(p150gi.c r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.b.l(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    public final boolean m(int i10, long j10, boolean z10) {
        K<C6559n> k10;
        int i11;
        C6559n c6559n;
        if (!kotlin.jvm.internal.l.c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        AbstractC1103k<p447w1.A> abstractC1103kS = s();
        if (U0.c.b(j10, 9205357640488583168L) || (((9223372034707292159L & j10) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z10) {
            k10 = D.f80086v;
        } else {
            if (z10) {
                throw new p020ai.n();
            }
            k10 = D.f80085u;
        }
        Object[] objArr = abstractC1103kS.f3641c;
        long[] jArr = abstractC1103kS.f3639a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i12 = 0;
        boolean z11 = false;
        while (true) {
            long j11 = jArr[i12];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                int i15 = 0;
                while (i15 < i14) {
                    if ((255 & j11) < 128) {
                        p447w1.A a10 = (p447w1.A) objArr[(i12 << 3) + i15];
                        O1.k kVar = a10.f80044b;
                        float f10 = kVar.f14402a;
                        i11 = i13;
                        float f11 = kVar.f14403b;
                        float f12 = kVar.f14404c;
                        float f13 = kVar.f14405d;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                        if (((fIntBitsToFloat2 < f13) & (fIntBitsToFloat >= f10) & (fIntBitsToFloat < f12) & (fIntBitsToFloat2 >= f11)) && (c6559n = (C6559n) p447w1.r.a(a10.f80043a.f80189d, k10)) != null) {
                            p308oi.a<Float> aVar = c6559n.f80147a;
                            if (i10 < 0) {
                                if (aVar.invoke().floatValue() > 0.0f) {
                                    z11 = true;
                                }
                            } else if (aVar.invoke().floatValue() < c6559n.f80148b.invoke().floatValue()) {
                                z11 = true;
                            }
                        }
                    } else {
                        i11 = i13;
                    }
                    j11 >>= i11;
                    i15++;
                    i13 = i11;
                }
                if (i14 != i13) {
                    return z11;
                }
            }
            if (i12 == length) {
                return z11;
            }
            i12++;
        }
    }

    public final void n() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (v()) {
                B(this.f30121d.getSemanticsOwner().a(), this.f30135k0);
            }
            Unit unit = Unit.f62964a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                H(s());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    Q();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final AccessibilityEvent o(int i10, int i11) {
        p447w1.A aB;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        androidx.compose.ui.platform.a aVar = this.f30121d;
        accessibilityEventObtain.setPackageName(aVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(aVar, i10);
        if (v() && (aB = s().b(i10)) != null) {
            y yVar = aB.f80043a;
            accessibilityEventObtain.setPassword(yVar.f80189d.f80178a.b(D.f80060K));
            boolean zC = kotlin.jvm.internal.l.c(p447w1.r.a(yVar.f80189d, D.f80078n), Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                p488y2.b.a(accessibilityEventObtain, zC);
            }
        }
        return accessibilityEventObtain;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z10) {
        this.f30132j = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        this.f30132j = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.f30127g;
        if (accessibilityManager.isEnabled()) {
            this.f30132j = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f30134k.removeCallbacks(this.f30138n0);
        AccessibilityManager accessibilityManager = this.f30127g;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    public final AccessibilityEvent p(int i10, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventO = o(i10, com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        if (num != null) {
            accessibilityEventO.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventO.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventO.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventO.getText().add(charSequence);
        }
        return accessibilityEventO;
    }

    public final int q(y yVar) {
        C6562q c6562q = yVar.f80189d;
        K<List<String>> k10 = D.f80066a;
        if (!c6562q.f80178a.b(D.f80066a)) {
            K<W> k11 = D.f80056G;
            C6562q c6562q2 = yVar.f80189d;
            if (c6562q2.f80178a.b(k11)) {
                return (int) (((W) c6562q2.g(k11)).f86329a & 4294967295L);
            }
        }
        return this.f30114W;
    }

    public final int r(y yVar) {
        C6562q c6562q = yVar.f80189d;
        K<List<String>> k10 = D.f80066a;
        if (!c6562q.f80178a.b(D.f80066a)) {
            K<W> k11 = D.f80056G;
            C6562q c6562q2 = yVar.f80189d;
            if (c6562q2.f80178a.b(k11)) {
                return (int) (((W) c6562q2.g(k11)).f86329a >> 32);
            }
        }
        return this.f30114W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC1103k<p447w1.A> s() {
        if (this.f30118a0) {
            this.f30118a0 = false;
            androidx.compose.ui.platform.a aVar = this.f30121d;
            this.f30120c0 = p447w1.C.a(aVar.getSemanticsOwner(), e.f30150a);
            if (v()) {
                B b10 = this.f30120c0;
                Resources resources = aVar.getContext().getResources();
                C1117z c1117z = this.f30124e0;
                c1117z.c();
                C1117z c1117z2 = this.f30126f0;
                c1117z2.c();
                p447w1.A a10 = (p447w1.A) b10.b(-1);
                y yVar = a10 != null ? a10.f80043a : null;
                kotlin.jvm.internal.l.d(yVar);
                ArrayList arrayListB = P.b(yVar, new t(b10, 1), new C5691x(resources), Bd.c.l(yVar));
                int iS = o.s(arrayListB);
                int i10 = 1;
                if (1 <= iS) {
                    while (true) {
                        int i11 = ((y) arrayListB.get(i10 - 1)).f80192g;
                        int i12 = ((y) arrayListB.get(i10)).f80192g;
                        c1117z.f(i11, i12);
                        c1117z2.f(i12, i11);
                        if (i10 == iS) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return this.f30120c0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073 A[LOOP:0: B:4:0x0014->B:36:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0076 A[EDGE_INSN: B:49:0x0076->B:37:0x0076 BREAK  A[LOOP:0: B:4:0x0014->B:36:0x0073], SYNTHETIC] */
    public final U0.d u(y yVar, Rect rect, f0 f0Var) {
        O0.i.c cVarG;
        f fVar = new f(f0Var);
        E e10 = yVar.f80188c;
        O0.i.c cVar = e10.f66494i0.f66680f;
        Object obj = null;
        if ((cVar.f14370d & 8) != 0) {
            loop0: while (cVar != null) {
                if ((cVar.f14369c & 8) == 0) {
                    if ((cVar.f14370d & 8) != 0) {
                        break;
                        break;
                    }
                    cVar = cVar.f14372f;
                } else {
                    O0.i.c cVarB = cVar;
                    B0.c cVar2 = null;
                    while (cVarB != null) {
                        if (cVarB instanceof G0) {
                            ((G0) cVarB).I0(fVar);
                            if (fVar.f30151a) {
                                obj = cVarB;
                                break loop0;
                            }
                        } else if ((cVarB.f14369c & 8) != 0 && (cVarB instanceof AbstractC5575m)) {
                            int i10 = 0;
                            for (O0.i.c cVar3 = ((AbstractC5575m) cVarB).f66782M; cVar3 != null; cVar3 = cVar3.f14372f) {
                                if ((cVar3.f14369c & 8) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVarB = cVar3;
                                    } else {
                                        if (cVar2 == null) {
                                            cVar2 = new B0.c(0, new O0.i.c[16]);
                                        }
                                        if (cVarB != null) {
                                            cVar2.e(cVarB);
                                            cVarB = null;
                                        }
                                        cVar2.e(cVar3);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        cVarB = C5571k.b(cVar2);
                    }
                    if ((cVar.f14370d & 8) != 0) {
                        break;
                    }
                    cVar = cVar.f14372f;
                }
            }
        }
        G0 g10 = (G0) obj;
        if (g10 == null || (cVarG = g10.g()) == null || !cVarG.f14366H) {
            return C1149a.g(e10.f66494i0.f66678d, false);
        }
        AbstractC5558d0 abstractC5558d0F = C5571k.f(g10);
        U0.d dVarN = C1149a.m(abstractC5558d0F).N(abstractC5558d0F, true);
        Rect rectM = M(dVarN.f21745a, dVarN.f21746b, dVarN.f21747c, dVarN.f21748d);
        float f10 = rectM.left - rect.left;
        float f11 = rectM.top - rect.top;
        return new U0.d(f10, f11, rectM.width() + f10, rectM.height() + f11);
    }

    public final boolean v() {
        AccessibilityManager accessibilityManager = this.f30127g;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<? extends AccessibilityServiceInfo> list = this.f30132j;
        List<? extends AccessibilityServiceInfo> list2 = list;
        if (list == null) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.f30132j = enabledAccessibilityServiceList;
            list2 = enabledAccessibilityServiceList;
        }
        return !list2.isEmpty();
    }

    public final void w(E e10) {
        if (this.f30116Y.add(e10)) {
            this.f30117Z.e(Unit.f62964a);
        }
    }
}
