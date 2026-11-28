package androidx.compose.p555ui.platform;

import ai.C8531h;
import ai.C8537n;
import ai.C8541r;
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
import androidx.lifecycle.AbstractC9187u;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p019Aj.AbstractC0144C;
import p022B0.C0212c;
import p035Bd.C0354c;
import p067D1.C0759n;
import p067D1.C0761p;
import p087E.C0911a;
import p108F.AbstractC1216k;
import p108F.C1174A;
import p108F.C1175B;
import p108F.C1176C;
import p108F.C1180G;
import p108F.C1184K;
import p108F.C1188O;
import p108F.C1195W;
import p108F.C1201b;
import p108F.C1204c0;
import p108F.C1211g;
import p108F.C1215j;
import p108F.C1217l;
import p108F.C1219n;
import p108F.C1231z;
import p112F3.C1255m;
import p118F9.C1357c;
import p138G8.C1592m;
import p149Gj.C1710a;
import p152H1.C1872h;
import p152H1.C1880p;
import p172I1.C2172b;
import p195J3.C2497f;
import p214K1.C3071c;
import p214K1.C3077i;
import p214K1.C3080l;
import p214K1.InterfaceC3079k;
import p234L0.C3408a;
import p294O0.InterfaceC4280i;
import p295O1.C4297k;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4684j;
import p337Q1.C4719a;
import p358R1.C4923b;
import p419U0.C6543c;
import p419U0.C6544d;
import p419U0.C6545e;
import p420U1.RunnableC6573r;
import p438V0.AbstractC6974U;
import p438V0.C7000k;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p503Y5.C7937t;
import p741l1.C20115a;
import p757m1.InterfaceC20458A;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C20949A0;
import p786o1.C20956E;
import p786o1.C21008k;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21421W0;
import p808p1.C21423X0;
import p808p1.C21425Y0;
import p808p1.C21431b;
import p808p1.C21434c;
import p808p1.C21437d;
import p808p1.C21440e;
import p808p1.C21443f;
import p808p1.C21485t;
import p808p1.C21488u;
import p808p1.C21491v;
import p808p1.C21494w;
import p808p1.C21497x;
import p823q1.C21841a;
import p837qi.C22829a;
import p902ui.C23530a;
import p921w1.C24242A;
import p921w1.C24244C;
import p921w1.C24245D;
import p921w1.C24246E;
import p921w1.C24252K;
import p921w1.C24257P;
import p921w1.C24260a;
import p921w1.C24266g;
import p921w1.C24268i;
import p921w1.C24270k;
import p921w1.C24271l;
import p921w1.C24273n;
import p921w1.C24275p;
import p921w1.C24276q;
import p921w1.C24277r;
import p921w1.C24284y;
import p921w1.InterfaceC24253L;
import p943x2.C24879a;
import p964y1.EnumC25271a;
import p965y2.C25273b;
import p965y2.C25274c;
import p965y2.C25281j;
import p965y2.C25282k;
import p985z1.AbstractC25667Z;
import p985z1.AbstractC25684o;
import p985z1.C25654L;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25669a0;
import p985z1.C25671b0;
import p985z1.C25672c;
import p985z1.C25674e;

/* JADX INFO: renamed from: androidx.compose.ui.platform.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC8825b extends C24879a implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: q0 */
    public static final C1174A f30545q0;

    /* JADX INFO: renamed from: H */
    public C25281j f30546H;

    /* JADX INFO: renamed from: L */
    public C25281j f30547L;

    /* JADX INFO: renamed from: M */
    public boolean f30548M;

    /* JADX INFO: renamed from: Q */
    public final C1175B<C24273n> f30549Q;

    /* JADX INFO: renamed from: T */
    public final C1175B<C24273n> f30550T;

    /* JADX INFO: renamed from: U */
    public final C1204c0<C1204c0<CharSequence>> f30551U;

    /* JADX INFO: renamed from: V */
    public final C1204c0<C1180G<CharSequence>> f30552V;

    /* JADX INFO: renamed from: W */
    public int f30553W;

    /* JADX INFO: renamed from: X */
    public Integer f30554X;

    /* JADX INFO: renamed from: Y */
    public final C1201b<C20956E> f30555Y;

    /* JADX INFO: renamed from: Z */
    public final C4677c f30556Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f30557a0;

    /* JADX INFO: renamed from: b0 */
    public d f30558b0;

    /* JADX INFO: renamed from: c0 */
    public C1175B f30559c0;

    /* JADX INFO: renamed from: d */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f30560d;

    /* JADX INFO: renamed from: d0 */
    public final C1176C f30561d0;

    /* JADX INFO: renamed from: e0 */
    public final C1231z f30563e0;

    /* JADX INFO: renamed from: f0 */
    public final C1231z f30565f0;

    /* JADX INFO: renamed from: g */
    public final AccessibilityManager f30566g;

    /* JADX INFO: renamed from: g0 */
    public final String f30567g0;

    /* JADX INFO: renamed from: h */
    public long f30568h;

    /* JADX INFO: renamed from: h0 */
    public final String f30569h0;

    /* JADX INFO: renamed from: i0 */
    public final C1880p f30570i0;

    /* JADX INFO: renamed from: j */
    public List<? extends AccessibilityServiceInfo> f30571j;

    /* JADX INFO: renamed from: j0 */
    public final C1175B<C21423X0> f30572j0;

    /* JADX INFO: renamed from: k */
    public final Handler f30573k;

    /* JADX INFO: renamed from: k0 */
    public C21423X0 f30574k0;

    /* JADX INFO: renamed from: l */
    public final c f30575l;

    /* JADX INFO: renamed from: l0 */
    public boolean f30576l0;

    /* JADX INFO: renamed from: m0 */
    public final C1231z f30577m0;

    /* JADX INFO: renamed from: n0 */
    public final RunnableC6573r f30578n0;

    /* JADX INFO: renamed from: o0 */
    public final ArrayList f30579o0;

    /* JADX INFO: renamed from: p0 */
    public final h f30580p0;

    /* JADX INFO: renamed from: x */
    public int f30581x;

    /* JADX INFO: renamed from: y */
    public int f30582y;

    /* JADX INFO: renamed from: e */
    public int f30562e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f */
    public final g f30564f = new g();

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static final void m11525a(C24284y c24284y, C25281j c25281j) {
            C24271l c24271l = (C24271l) C24277r.m30491a(c24284y.f82016d, C24245D.f81913y);
            if (C21491v.m28197a(c24284y)) {
                if (c24271l != null && c24271l.f81970a == 8) {
                    return;
                }
                C24252K<C24260a<InterfaceC21222a<Boolean>>> c24252k = C24275p.f82002y;
                C24276q c24276q = c24284y.f82016d;
                C24260a c24260a = (C24260a) C24277r.m30491a(c24276q, c24252k);
                if (c24260a != null) {
                    c25281j.m31337b(new C25281j.a(R.id.accessibilityActionPageUp, c24260a.f81952a));
                }
                C24260a c24260a2 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81975A);
                if (c24260a2 != null) {
                    c25281j.m31337b(new C25281j.a(R.id.accessibilityActionPageDown, c24260a2.f81952a));
                }
                C24260a c24260a3 = (C24260a) C24277r.m30491a(c24276q, C24275p.f82003z);
                if (c24260a3 != null) {
                    c25281j.m31337b(new C25281j.a(R.id.accessibilityActionPageLeft, c24260a3.f81952a));
                }
                C24260a c24260a4 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81976B);
                if (c24260a4 != null) {
                    c25281j.m31337b(new C25281j.a(R.id.accessibilityActionPageRight, c24260a4.f81952a));
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends C25282k {
        public c() {
        }

        @Override // p965y2.C25282k
        /* JADX INFO: renamed from: a */
        public final void mo11526a(int i10, C25281j c25281j, String str, Bundle bundle) {
            ViewOnAttachStateChangeListenerC8825b.this.m11512j(i10, c25281j, str, bundle);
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
        @Override // p965y2.C25282k
        /* JADX INFO: renamed from: b */
        public final C25281j mo3138b(int i10) {
            boolean z10;
            C1231z c1231z;
            C1231z c1231z2;
            Resources resources;
            C24284y c24284y;
            C24271l c24271l;
            SpannableString spannableString;
            C24271l c24271l2;
            List list;
            String str;
            int i11;
            boolean z11;
            C24268i c24268i;
            C24260a c24260a;
            C24260a c24260a2;
            C24260a c24260a3;
            String strM11496t;
            boolean z12;
            C20956E c20956e;
            ArrayList arrayList;
            CharSequence charSequenceM31341g;
            boolean z13;
            C24270k c24270k;
            C24273n c24273n;
            C24273n c24273n2;
            int iM2112b;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a;
            int iM2112b2;
            String str2;
            C25281j c25281j;
            C4923b c4923bM28166c;
            C4923b c4923bM28166c2;
            C24260a c24260a4;
            C24260a c24260a5;
            C24260a c24260a6;
            C24276q c24276qM30506m;
            C24252K<List<C24266g>> c24252k;
            List list2;
            int size;
            C1174A c1174a;
            C1204c0<CharSequence> c1204c0;
            C1180G<CharSequence> c1180gM2059a;
            C1204c0<C1180G<CharSequence>> c1204c1;
            int size2;
            int i12;
            C1180G<CharSequence> c1180gM2104e;
            C1174A c1174a2;
            int[] iArr;
            int i13;
            int i14;
            ArrayList arrayList2;
            int size3;
            int i15;
            int size4;
            int i16;
            C24266g c24266g;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            C25281j.a aVar;
            boolean z18;
            C25281j.a aVar2;
            C24260a c24260a7;
            C24276q c24276qM30506m2;
            C24252K<C24260a<InterfaceC21233l<Float, Boolean>>> c24252k2;
            C24270k c24270k2;
            float f10;
            float fFloatValue;
            float fFloatValue2;
            float fFloatValue3;
            float fFloatValue4;
            C24260a c24260a8;
            String str3;
            List list3;
            boolean z19;
            C20956E c20956eM28199c;
            C24276q c24276qMo27604u;
            boolean zM26521c;
            boolean z20;
            C24260a c24260a9;
            C24260a c24260a10;
            C24260a c24260a11;
            C24260a c24260a12;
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
            C10085x c10085x;
            List list4;
            ?? arrayList3;
            C1880p c1880p;
            List list5;
            int i18;
            int i19;
            int i20;
            int i21;
            int i22;
            C24284y c24284y2;
            AbstractC9187u lifecycle;
            ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = ViewOnAttachStateChangeListenerC8825b.this;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a2 = viewOnAttachStateChangeListenerC8825b.f30560d;
            ViewTreeObserverOnGlobalLayoutListenerC8824a.b viewTreeOwners = viewTreeObserverOnGlobalLayoutListenerC8824a2.getViewTreeOwners();
            AbstractC9187u.b bVarMo12770b = (viewTreeOwners == null || (lifecycle = viewTreeOwners.f30528a.getLifecycle()) == null) ? null : lifecycle.mo12770b();
            AbstractC9187u.b bVar = AbstractC9187u.b.DESTROYED;
            AccessibilityManager accessibilityManager = viewOnAttachStateChangeListenerC8825b.f30566g;
            if (bVarMo12770b != bVar) {
                C24242A c24242aM2118b = viewOnAttachStateChangeListenerC8825b.m11521s().m2118b(i10);
                if (c24242aM2118b != null) {
                    C24284y c24284y3 = c24242aM2118b.f81866a;
                    boolean zM26521c2 = C19981l.m26521c(C24277r.m30491a(c24284y3.m30504k(), C24245D.f81902n), Boolean.TRUE);
                    if (zM26521c2) {
                        if (!(Build.VERSION.SDK_INT >= 34 ? C25274c.m31330a(accessibilityManager) : true)) {
                            c25281j = null;
                        }
                    }
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    C25281j c25281j2 = new C25281j(accessibilityNodeInfoObtain);
                    AccessibilityNodeInfo accessibilityNodeInfo = c25281j2.f86683a;
                    int i23 = Build.VERSION.SDK_INT;
                    if (i23 >= 34) {
                        C25281j.c.m31354e(accessibilityNodeInfoObtain, zM26521c2);
                        z10 = true;
                    } else {
                        z10 = true;
                        Bundle extras = accessibilityNodeInfoObtain.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65)) | (zM26521c2 ? 64 : 0));
                        }
                    }
                    if (i10 == -1) {
                        Object parentForAccessibility = viewTreeObserverOnGlobalLayoutListenerC8824a2.getParentForAccessibility();
                        View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                        c25281j2.f86684b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        C24284y c24284yM30505l = c24284y3.m30505l();
                        Integer numValueOf = c24284yM30505l != null ? Integer.valueOf(c24284yM30505l.f82019g) : null;
                        if (numValueOf == null) {
                            C20115a.m26658c("semanticsNode " + i10 + " has null parent");
                            throw new C8531h();
                        }
                        int iIntValue = numValueOf.intValue();
                        if (iIntValue == viewTreeObserverOnGlobalLayoutListenerC8824a2.getSemanticsOwner().m30456a().f82019g) {
                            iIntValue = -1;
                        }
                        c25281j2.f86684b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(viewTreeObserverOnGlobalLayoutListenerC8824a2, iIntValue);
                    }
                    c25281j2.f86685c = i10;
                    accessibilityNodeInfoObtain.setSource(viewTreeObserverOnGlobalLayoutListenerC8824a2, i10);
                    accessibilityNodeInfoObtain.setBoundsInScreen(viewOnAttachStateChangeListenerC8825b.m11513k(c24242aM2118b));
                    Resources resources2 = viewTreeObserverOnGlobalLayoutListenerC8824a2.getContext().getResources();
                    c25281j2.m31342h("android.view.View");
                    C24252K<C25672c> c24252k3 = C24245D.f81878F;
                    C24276q c24276q = c24284y3.f82016d;
                    C1184K<C24252K<?>, Object> c1184k = c24276q.f82005a;
                    if (c1184k.m2070b(c24252k3)) {
                        c25281j2.m31342h("android.widget.EditText");
                    }
                    if (c1184k.m2070b(C24245D.f81874B)) {
                        c25281j2.m31342h("android.widget.TextView");
                    }
                    C24271l c24271l3 = (C24271l) C24277r.m30491a(c24276q, C24245D.f81913y);
                    if (c24271l3 != null) {
                        if (c24284y3.f82017e || C24284y.m30494j(4, c24284y3).isEmpty()) {
                            int i24 = c24271l3.f81970a;
                            if (i24 == 4) {
                                accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources2.getString(com.apple.android.music.R.string.tab));
                            } else if (i24 == 2) {
                                accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources2.getString(com.apple.android.music.R.string.switch_role));
                            } else {
                                String strM28167d = C21425Y0.m28167d(i24);
                                if (i24 != 5 || c24284y3.m30508o() || c24276q.f82007c) {
                                    c25281j2.m31342h(strM28167d);
                                }
                            }
                        }
                        Unit unit = Unit.f64582a;
                    }
                    accessibilityNodeInfoObtain.setPackageName(viewTreeObserverOnGlobalLayoutListenerC8824a2.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(C24244C.m30460d(c24284y3));
                    boolean zM31330a = i23 >= 34 ? C25274c.m31330a(accessibilityManager) : z10;
                    List listM30494j = C24284y.m30494j(4, c24284y3);
                    int size5 = listM30494j.size();
                    boolean z27 = zM31330a;
                    int i25 = 0;
                    int i26 = 0;
                    while (true) {
                        c1231z = viewOnAttachStateChangeListenerC8825b.f30577m0;
                        if (i25 >= size5) {
                            break;
                        }
                        int i27 = size5;
                        C24284y c24284y4 = (C24284y) listM30494j.get(i25);
                        List list6 = listM30494j;
                        int i28 = i25;
                        if (viewOnAttachStateChangeListenerC8825b.m11521s().m2117a(c24284y4.f82019g)) {
                            C4923b c4923b = viewTreeObserverOnGlobalLayoutListenerC8824a2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(c24284y4.f82015c);
                            int i29 = c24284y4.f82019g;
                            if (i29 != -1) {
                                if (c4923b != null) {
                                    accessibilityNodeInfo.addChild(c4923b);
                                } else {
                                    C24242A c24242aM2118b2 = viewOnAttachStateChangeListenerC8825b.m11521s().m2118b(i29);
                                    boolean zM26521c3 = (c24242aM2118b2 == null || (c24284y2 = c24242aM2118b2.f81866a) == null) ? false : C19981l.m26521c(C24277r.m30491a(c24284y2.m30504k(), C24245D.f81902n), Boolean.TRUE);
                                    if (z27 || !zM26521c3) {
                                        accessibilityNodeInfo.addChild(viewTreeObserverOnGlobalLayoutListenerC8824a2, i29);
                                    }
                                }
                                c1231z.m2145f(i29, i26);
                                i26++;
                            }
                        }
                        i25 = i28 + 1;
                        listM30494j = list6;
                        size5 = i27;
                    }
                    if (i10 == viewOnAttachStateChangeListenerC8825b.f30581x) {
                        accessibilityNodeInfo.setAccessibilityFocused(z10);
                        c25281j2.m31337b(C25281j.a.f86690i);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        c25281j2.m31337b(C25281j.a.f86689h);
                    }
                    C25672c c25672cM28202f = C21491v.m28202f(c24284y3);
                    if (c25672cM28202f != null) {
                        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a3 = viewOnAttachStateChangeListenerC8825b.f30560d;
                        viewTreeObserverOnGlobalLayoutListenerC8824a3.getFontFamilyResolver();
                        InterfaceC4289c density = viewTreeObserverOnGlobalLayoutListenerC8824a3.getDensity();
                        String str4 = c25672cM28202f.f88265b;
                        SpannableString spannableString2 = new SpannableString(str4);
                        ArrayList arrayList4 = c25672cM28202f.f88266c;
                        if (arrayList4 != null) {
                            int size6 = arrayList4.size();
                            int i30 = 0;
                            while (i30 < size6) {
                                int i31 = size6;
                                C25672c.d dVar = (C25672c.d) arrayList4.get(i30);
                                int i32 = i30;
                                C25654L c25654l = (C25654L) dVar.f88275a;
                                ArrayList arrayList5 = arrayList4;
                                C24271l c24271l4 = c24271l3;
                                long jMo4889a = c25654l.f88198a.mo4889a();
                                C1231z c1231z3 = c1231z;
                                InterfaceC3079k c3071c = c25654l.f88198a;
                                Resources resources3 = resources2;
                                C24284y c24284y5 = c24284y3;
                                if (!C7017y.m9470c(jMo4889a, c3071c.mo4889a())) {
                                    c3071c = jMo4889a != 16 ? new C3071c(jMo4889a) : InterfaceC3079k.a.f9992a;
                                }
                                long jMo4889a2 = c3071c.mo4889a();
                                int i33 = dVar.f88276b;
                                int i34 = dVar.f88277c;
                                C2172b.m3543c(spannableString2, jMo4889a2, i33, i34);
                                SpannableString spannableString3 = spannableString2;
                                C2172b.m3544d(spannableString3, c25654l.f88199b, density, i33, i34);
                                C0761p c0761p = c25654l.f88200c;
                                C0759n c0759n = c25654l.f88201d;
                                if (c0761p == null && c0759n == null) {
                                    i22 = 33;
                                } else {
                                    if (c0761p == null) {
                                        c0761p = C0761p.f2516d;
                                    }
                                    int i35 = c0759n != null ? c0759n.f2512a : 0;
                                    boolean z28 = C19981l.m26526h(c0761p.f2520a, C0761p.f2514b.f2520a) >= 0;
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
                                C3077i c3077i = c25654l.f88210m;
                                if (c3077i != null) {
                                    int i36 = c3077i.f9990a;
                                    if ((i36 | 1) == i36) {
                                        spannableString3.setSpan(new UnderlineSpan(), i33, i34, i22);
                                    }
                                    if ((i36 | 2) == i36) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i33, i34, i22);
                                    }
                                }
                                C3080l c3080l = c25654l.f88207j;
                                if (c3080l != null) {
                                    spannableString3.setSpan(new ScaleXSpan(c3080l.f9994a), i33, i34, i22);
                                }
                                C2172b.m3545e(spannableString3, c25654l.f88208k, i33, i34);
                                long j10 = c25654l.f88209l;
                                if (j10 != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(C1255m.m2187L(j10)), i33, i34, 33);
                                }
                                i30 = i32 + 1;
                                spannableString2 = spannableString3;
                                size6 = i31;
                                arrayList4 = arrayList5;
                                c24271l3 = c24271l4;
                                c1231z = c1231z3;
                                c24284y3 = c24284y5;
                                resources2 = resources3;
                            }
                        }
                        c1231z2 = c1231z;
                        SpannableString spannableString4 = spannableString2;
                        resources = resources2;
                        c24284y = c24284y3;
                        c24271l = c24271l3;
                        int length = str4.length();
                        C10085x c10085x2 = C10085x.f36819a;
                        List<C25672c.d<? extends C25672c.a>> list7 = c25672cM28202f.f88264a;
                        if (list7 != null) {
                            ArrayList arrayList6 = new ArrayList(list7.size());
                            int size7 = list7.size();
                            int i37 = 0;
                            while (i37 < size7) {
                                C25672c.d<? extends C25672c.a> dVar2 = list7.get(i37);
                                C10085x c10085x3 = c10085x2;
                                C25672c.d<? extends C25672c.a> dVar3 = dVar2;
                                int i38 = size7;
                                if (dVar3.f88275a instanceof AbstractC25667Z) {
                                    i20 = i37;
                                    if (C25674e.m32028b(0, length, dVar3.f88276b, dVar3.f88277c)) {
                                        arrayList6.add(dVar2);
                                    }
                                } else {
                                    i20 = i37;
                                }
                                i37 = i20 + 1;
                                c10085x2 = c10085x3;
                                size7 = i38;
                            }
                            c10085x = c10085x2;
                            list4 = arrayList6;
                        } else {
                            c10085x = c10085x2;
                            list4 = c10085x;
                        }
                        int i39 = 0;
                        for (int size8 = list4.size(); i39 < size8; size8 = size8) {
                            C25672c.d dVar4 = (C25672c.d) list4.get(i39);
                            AbstractC25667Z abstractC25667Z = (AbstractC25667Z) dVar4.f88275a;
                            if (!(abstractC25667Z instanceof C25671b0)) {
                                throw new C8537n();
                            }
                            spannableString4.setSpan(new TtsSpan.VerbatimBuilder(((C25671b0) abstractC25667Z).f88262a).build(), dVar4.f88276b, dVar4.f88277c, 33);
                            i39++;
                        }
                        int length2 = str4.length();
                        if (list7 != null) {
                            arrayList3 = new ArrayList(list7.size());
                            int size9 = list7.size();
                            int i40 = 0;
                            while (i40 < size9) {
                                C25672c.d<? extends C25672c.a> dVar5 = list7.get(i40);
                                C25672c.d<? extends C25672c.a> dVar6 = dVar5;
                                List<C25672c.d<? extends C25672c.a>> list8 = list7;
                                if (dVar6.f88275a instanceof C25669a0) {
                                    i19 = size9;
                                    if (C25674e.m32028b(0, length2, dVar6.f88276b, dVar6.f88277c)) {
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
                            arrayList3 = c10085x;
                        }
                        int size10 = ((Collection) arrayList3).size();
                        int i41 = 0;
                        while (true) {
                            c1880p = viewOnAttachStateChangeListenerC8825b.f30570i0;
                            if (i41 >= size10) {
                                break;
                            }
                            C25672c.d dVar7 = (C25672c.d) arrayList3.get(i41);
                            C25669a0 c25669a0 = (C25669a0) dVar7.f88275a;
                            WeakHashMap<C25669a0, URLSpan> weakHashMap = c1880p.f6057a;
                            URLSpan uRLSpan = weakHashMap.get(c25669a0);
                            if (uRLSpan == null) {
                                uRLSpan = new URLSpan(c25669a0.f88254a);
                                weakHashMap.put(c25669a0, uRLSpan);
                            }
                            spannableString4.setSpan(uRLSpan, dVar7.f88276b, dVar7.f88277c, 33);
                            i41++;
                            size10 = size10;
                        }
                        List listM32013b = c25672cM28202f.m32013b(str4.length());
                        int i42 = 0;
                        for (int size11 = listM32013b.size(); i42 < size11; size11 = i18) {
                            C25672c.d<AbstractC25684o> dVar8 = (C25672c.d) listM32013b.get(i42);
                            int i43 = dVar8.f88276b;
                            int i44 = dVar8.f88277c;
                            if (i43 != i44) {
                                AbstractC25684o abstractC25684o = dVar8.f88275a;
                                list5 = listM32013b;
                                AbstractC25684o abstractC25684o2 = abstractC25684o;
                                i18 = size11;
                                if ((abstractC25684o2 instanceof AbstractC25684o.b) && ((AbstractC25684o.b) abstractC25684o2).f88307c == null) {
                                    C19981l.m26523e(abstractC25684o, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                                    AbstractC25684o.b bVar2 = (AbstractC25684o.b) abstractC25684o;
                                    C25672c.d<AbstractC25684o.b> dVar9 = new C25672c.d<>(i43, i44, bVar2);
                                    WeakHashMap<C25672c.d<AbstractC25684o.b>, URLSpan> weakHashMap2 = c1880p.f6058b;
                                    URLSpan uRLSpan2 = weakHashMap2.get(dVar9);
                                    if (uRLSpan2 == null) {
                                        uRLSpan2 = new URLSpan(bVar2.f88305a);
                                        weakHashMap2.put(dVar9, uRLSpan2);
                                    }
                                    spannableString4.setSpan(uRLSpan2, i43, i44, 33);
                                } else {
                                    WeakHashMap<C25672c.d<AbstractC25684o>, C1872h> weakHashMap3 = c1880p.f6059c;
                                    C1872h c1872h = weakHashMap3.get(dVar8);
                                    if (c1872h == null) {
                                        c1872h = new C1872h(abstractC25684o2);
                                        weakHashMap3.put(dVar8, c1872h);
                                    }
                                    spannableString4.setSpan(c1872h, i43, i44, 33);
                                }
                            } else {
                                list5 = listM32013b;
                                i18 = size11;
                            }
                            i42++;
                            listM32013b = list5;
                        }
                        spannableString = (SpannableString) ViewOnAttachStateChangeListenerC8825b.m11495P(spannableString4);
                    } else {
                        c1231z2 = c1231z;
                        viewTreeObserverOnGlobalLayoutListenerC8824a2 = viewTreeObserverOnGlobalLayoutListenerC8824a2;
                        resources = resources2;
                        c24284y = c24284y3;
                        c24271l = c24271l3;
                        spannableString = null;
                    }
                    c25281j2.m31346l(spannableString);
                    C24252K<String> c24252k4 = C24245D.f81884L;
                    if (c1184k.m2070b(c24252k4)) {
                        accessibilityNodeInfoObtain.setContentInvalid(true);
                        accessibilityNodeInfo.setError((CharSequence) C24277r.m30491a(c24276q, c24252k4));
                    }
                    C24284y c24284y6 = c24284y;
                    Resources resources4 = resources;
                    accessibilityNodeInfo.setStateDescription(C21491v.m28201e(c24284y6, resources4));
                    accessibilityNodeInfo.setCheckable(C21491v.m28200d(c24284y6));
                    EnumC25271a enumC25271a = (EnumC25271a) C24277r.m30491a(c24276q, C24245D.f81882J);
                    if (enumC25271a != null) {
                        if (enumC25271a == EnumC25271a.f86678On) {
                            accessibilityNodeInfo.setChecked(true);
                        } else if (enumC25271a == EnumC25271a.Off) {
                            accessibilityNodeInfo.setChecked(false);
                        }
                        Unit unit2 = Unit.f64582a;
                    }
                    Boolean bool = (Boolean) C24277r.m30491a(c24276q, C24245D.f81881I);
                    if (bool != null) {
                        boolean zBooleanValue2 = bool.booleanValue();
                        if (c24271l == null) {
                            c24271l2 = c24271l;
                        } else {
                            c24271l2 = c24271l;
                            if (c24271l2.f81970a == 4) {
                                accessibilityNodeInfo.setSelected(zBooleanValue2);
                            }
                            Unit unit3 = Unit.f64582a;
                        }
                        accessibilityNodeInfo.setChecked(zBooleanValue2);
                        Unit unit4 = Unit.f64582a;
                    } else {
                        c24271l2 = c24271l;
                    }
                    if (c24276q.f82007c) {
                        c24284y6.getClass();
                        if (C24284y.m30494j(4, c24284y6).isEmpty()) {
                            list = (List) C24277r.m30491a(c24276q, C24245D.f81889a);
                            if (list != null) {
                                str = (String) C10083v.m14448d0(list);
                            } else {
                                str = null;
                            }
                            accessibilityNodeInfo.setContentDescription(str);
                        }
                    } else {
                        list = (List) C24277r.m30491a(c24276q, C24245D.f81889a);
                        if (list != null) {
                            str = (String) C10083v.m14448d0(list);
                        } else {
                            str = null;
                        }
                        accessibilityNodeInfo.setContentDescription(str);
                    }
                    String str5 = (String) C24277r.m30491a(c24276q, C24245D.f81914z);
                    if (str5 != null) {
                        C24284y c24284yM30505l2 = c24284y6;
                        while (true) {
                            if (c24284yM30505l2 == null) {
                                zBooleanValue = false;
                                break;
                            }
                            C24252K<Boolean> c24252k5 = C24246E.f81930a;
                            C24276q c24276q2 = c24284yM30505l2.f82016d;
                            if (c24276q2.f82005a.m2070b(c24252k5)) {
                                zBooleanValue = ((Boolean) c24276q2.m30488g(c24252k5)).booleanValue();
                                break;
                            }
                            c24284yM30505l2 = c24284yM30505l2.m30505l();
                        }
                        if (zBooleanValue) {
                            accessibilityNodeInfoObtain.setViewIdResourceName(str5);
                        }
                    }
                    if (((Unit) C24277r.m30491a(c24276q, C24245D.f81896h)) != null) {
                        accessibilityNodeInfo.setHeading(true);
                        Unit unit5 = Unit.f64582a;
                    }
                    if (i10 != -1) {
                        int iM2112b3 = c1231z2.m2112b(c24284y6.f82019g);
                        if (iM2112b3 != -1) {
                            accessibilityNodeInfoObtain.setDrawingOrder(iM2112b3);
                            Unit unit6 = Unit.f64582a;
                        }
                    }
                    accessibilityNodeInfoObtain.setPassword(c1184k.m2070b(C24245D.f81883K));
                    accessibilityNodeInfoObtain.setEditable(c1184k.m2070b(C24245D.f81886N));
                    Integer num = (Integer) C24277r.m30491a(c24276q, C24245D.f81887O);
                    accessibilityNodeInfo.setMaxTextLength(num != null ? num.intValue() : -1);
                    accessibilityNodeInfo.setEnabled(C21491v.m28197a(c24284y6));
                    C24252K<Boolean> c24252k6 = C24245D.f81899k;
                    accessibilityNodeInfo.setFocusable(c1184k.m2070b(c24252k6));
                    if (accessibilityNodeInfoObtain.isFocusable()) {
                        accessibilityNodeInfo.setFocused(((Boolean) c24276q.m30488g(c24252k6)).booleanValue());
                        if (accessibilityNodeInfoObtain.isFocused()) {
                            i11 = 2;
                            c25281j2.m31336a(2);
                            viewOnAttachStateChangeListenerC8825b.f30582y = i10;
                        } else {
                            i11 = 2;
                            z11 = true;
                            c25281j2.m31336a(1);
                        }
                        accessibilityNodeInfo.setVisibleToUser(C24244C.m30459c(c24284y6) ^ z11);
                        c24268i = (C24268i) C24277r.m30491a(c24276q, C24245D.f81898j);
                        if (c24268i != null) {
                            i17 = c24268i.f81964a;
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
                            Unit unit7 = Unit.f64582a;
                        }
                        accessibilityNodeInfo.setClickable(false);
                        c24260a = (C24260a) C24277r.m30491a(c24276q, C24275p.f81979b);
                        if (c24260a != null) {
                            boolean zM26521c4 = C19981l.m26521c(C24277r.m30491a(c24276q, C24245D.f81881I), Boolean.TRUE);
                            if (c24271l2 == null && c24271l2.f81970a == 4) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z21) {
                                z22 = true;
                            } else {
                                if (c24271l2 == null && c24271l2.f81970a == 3) {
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
                            if (z22 || (z22 && !zM26521c4)) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            accessibilityNodeInfo.setClickable(z23);
                            if (C21491v.m28197a(c24284y6) && accessibilityNodeInfoObtain.isClickable()) {
                                c25281j2.m31337b(new C25281j.a(16, c24260a.f81952a));
                            }
                            Unit unit8 = Unit.f64582a;
                        }
                        accessibilityNodeInfo.setLongClickable(false);
                        c24260a2 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81980c);
                        if (c24260a2 != null) {
                            accessibilityNodeInfo.setLongClickable(true);
                            if (C21491v.m28197a(c24284y6)) {
                                c25281j2.m31337b(new C25281j.a(32, c24260a2.f81952a));
                            }
                            Unit unit9 = Unit.f64582a;
                        }
                        c24260a3 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81994q);
                        if (c24260a3 != null) {
                            c25281j2.m31337b(new C25281j.a(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK, c24260a3.f81952a));
                            Unit unit10 = Unit.f64582a;
                        }
                        if (C21491v.m28197a(c24284y6)) {
                            c24260a9 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81988k);
                            if (c24260a9 != null) {
                                c25281j2.m31337b(new C25281j.a(2097152, c24260a9.f81952a));
                                Unit unit11 = Unit.f64582a;
                            }
                            c24260a10 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81993p);
                            if (c24260a10 != null) {
                                c25281j2.m31337b(new C25281j.a(R.id.accessibilityActionImeEnter, c24260a10.f81952a));
                                Unit unit12 = Unit.f64582a;
                            }
                            c24260a11 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81995r);
                            if (c24260a11 != null) {
                                c25281j2.m31337b(new C25281j.a(C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, c24260a11.f81952a));
                                Unit unit13 = Unit.f64582a;
                            }
                            c24260a12 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81996s);
                            if (c24260a12 != null) {
                                if (accessibilityNodeInfoObtain.isFocused()) {
                                    primaryClipDescription = viewTreeObserverOnGlobalLayoutListenerC8824a2.getClipboardManager().f69626a.getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        c25281j2.m31337b(new C25281j.a(32768, c24260a12.f81952a));
                                    }
                                }
                                Unit unit14 = Unit.f64582a;
                            }
                        }
                        strM11496t = ViewOnAttachStateChangeListenerC8825b.m11496t(c24284y6);
                        if (strM11496t != null || strM11496t.length() == 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c20956e = c24284y6.f82015c;
                        if (!z12) {
                            accessibilityNodeInfoObtain.setTextSelection(viewOnAttachStateChangeListenerC8825b.m11520r(c24284y6), viewOnAttachStateChangeListenerC8825b.m11519q(c24284y6));
                            c24260a8 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81987j);
                            if (c24260a8 != null) {
                                str3 = c24260a8.f81952a;
                            } else {
                                str3 = null;
                            }
                            c25281j2.m31337b(new C25281j.a(131072, str3));
                            c25281j2.m31336a(256);
                            c25281j2.m31336a(512);
                            accessibilityNodeInfo.setMovementGranularities(11);
                            list3 = (List) C24277r.m30491a(c24276q, C24245D.f81889a);
                            if (list3 != null || list3.isEmpty()) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (z19 && c1184k.m2070b(C24275p.f81978a)) {
                                if (c1184k.m2070b(C24245D.f81878F) || C19981l.m26521c(C24277r.m30491a(c24276q, c24252k6), Boolean.TRUE)) {
                                    c20956eM28199c = C21491v.m28199c(c20956e, C21494w.f69733a);
                                    if (c20956eM28199c != null) {
                                        c24276qMo27604u = c20956eM28199c.mo27604u();
                                        if (c24276qMo27604u != null) {
                                            zM26521c = C19981l.m26521c(C24277r.m30491a(c24276qMo27604u, c24252k6), Boolean.TRUE);
                                        } else {
                                            zM26521c = false;
                                        }
                                        z20 = zM26521c ? false : true;
                                    }
                                }
                                if (!z20) {
                                    accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceM31341g = c25281j2.m31341g();
                        if (charSequenceM31341g != null || charSequenceM31341g.length() == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z13 && c24284y6.m30506m().m30486e(C24275p.f81978a)) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (c24284y6.m30506m().m30486e(C24245D.f81914z)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (c24284y6.m30506m().m30486e(C24245D.f81888P)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        c24284y6.m30506m().getClass();
                        accessibilityNodeInfo.setAvailableExtraData(arrayList);
                        c24270k = (C24270k) C24277r.m30491a(c24284y6.m30506m(), C24245D.f81891c);
                        if (c24270k != null) {
                            c24276qM30506m2 = c24284y6.m30506m();
                            c24252k2 = C24275p.f81986i;
                            if (c24276qM30506m2.m30486e(c24252k2)) {
                                c25281j2.m31342h("android.widget.SeekBar");
                            } else {
                                c25281j2.m31342h("android.widget.ProgressBar");
                            }
                            C24270k c24270k3 = C24270k.f81966d;
                            c24270k2 = C24270k.f81966d;
                            f10 = c24270k.f81967a;
                            if (c24270k != c24270k2) {
                                accessibilityNodeInfo.setRangeInfo(new C25281j.f(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) ((C23530a) c24270k.m30483a()).mo29855e()).floatValue(), ((Number) ((C23530a) c24270k.m30483a()).mo29856f()).floatValue(), f10)).f86706a);
                            }
                            if (c24284y6.m30506m().m30486e(c24252k2) && C21491v.m28197a(c24284y6)) {
                                fFloatValue = ((Number) ((C23530a) c24270k.m30483a()).mo29856f()).floatValue();
                                fFloatValue2 = ((Number) ((C23530a) c24270k.m30483a()).mo29855e()).floatValue();
                                if (fFloatValue < fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f10 < fFloatValue) {
                                    c25281j2.m31337b(C25281j.a.f86691j);
                                }
                                fFloatValue3 = ((Number) ((C23530a) c24270k.m30483a()).mo29855e()).floatValue();
                                fFloatValue4 = ((Number) ((C23530a) c24270k.m30483a()).mo29856f()).floatValue();
                                if (fFloatValue3 > fFloatValue4) {
                                    fFloatValue3 = fFloatValue4;
                                }
                                if (f10 > fFloatValue3) {
                                    c25281j2.m31337b(C25281j.a.f86692k);
                                }
                            }
                        }
                        if (C21491v.m28197a(c24284y6)) {
                            c24260a7 = (C24260a) C24277r.m30491a(c24284y6.f82016d, C24275p.f81986i);
                            if (c24260a7 != null) {
                                c25281j2.m31337b(new C25281j.a(R.id.accessibilityActionSetProgress, c24260a7.f81952a));
                            }
                        }
                        C21841a.m28506b(c24284y6, c25281j2);
                        C21841a.m28507c(c24284y6, c25281j2);
                        c24273n = (C24273n) C24277r.m30491a(c24284y6.m30506m(), C24245D.f81909u);
                        C24260a c24260a13 = (C24260a) C24277r.m30491a(c24284y6.m30506m(), C24275p.f81981d);
                        if (c24273n != null && c24260a13 != null) {
                            if (C24277r.m30491a(c24284y6.m30504k(), C24245D.f81894f) == null || C24277r.m30491a(c24284y6.m30504k(), C24245D.f81893e) != null) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (!z16) {
                                c25281j2.m31342h("android.widget.HorizontalScrollView");
                            }
                            if (c24273n.f81973b.invoke().floatValue() > 0.0f) {
                                c25281j2.m31345k(true);
                            }
                            if (C21491v.m28197a(c24284y6)) {
                                if (ViewOnAttachStateChangeListenerC8825b.m11499z(c24273n)) {
                                    c25281j2.m31337b(C25281j.a.f86691j);
                                    if (c20956e.f68152c0 == EnumC4300n.Rtl) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (z18) {
                                        aVar2 = C25281j.a.f86697p;
                                    } else {
                                        aVar2 = C25281j.a.f86699r;
                                    }
                                    c25281j2.m31337b(aVar2);
                                }
                                if (ViewOnAttachStateChangeListenerC8825b.m11498y(c24273n)) {
                                    c25281j2.m31337b(C25281j.a.f86692k);
                                    if (c20956e.f68152c0 == EnumC4300n.Rtl) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        aVar = C25281j.a.f86699r;
                                    } else {
                                        aVar = C25281j.a.f86697p;
                                    }
                                    c25281j2.m31337b(aVar);
                                }
                            }
                        }
                        c24273n2 = (C24273n) C24277r.m30491a(c24284y6.m30506m(), C24245D.f81910v);
                        if (c24273n2 != null && c24260a13 != null) {
                            if (C24277r.m30491a(c24284y6.m30504k(), C24245D.f81894f) == null || C24277r.m30491a(c24284y6.m30504k(), C24245D.f81893e) != null) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (!z15) {
                                c25281j2.m31342h("android.widget.ScrollView");
                            }
                            if (c24273n2.f81973b.invoke().floatValue() > 0.0f) {
                                c25281j2.m31345k(true);
                            }
                            if (C21491v.m28197a(c24284y6)) {
                                if (ViewOnAttachStateChangeListenerC8825b.m11499z(c24273n2)) {
                                    c25281j2.m31337b(C25281j.a.f86691j);
                                    c25281j2.m31337b(C25281j.a.f86698q);
                                }
                                if (ViewOnAttachStateChangeListenerC8825b.m11498y(c24273n2)) {
                                    c25281j2.m31337b(C25281j.a.f86692k);
                                    c25281j2.m31337b(C25281j.a.f86696o);
                                }
                            }
                        }
                        b.m11525a(c24284y6, c25281j2);
                        accessibilityNodeInfo.setPaneTitle((CharSequence) C24277r.m30491a(c24284y6.m30506m(), C24245D.f81892d));
                        if (C21491v.m28197a(c24284y6)) {
                            c24260a4 = (C24260a) C24277r.m30491a(c24284y6.m30506m(), C24275p.f81997t);
                            if (c24260a4 != null) {
                                c25281j2.m31337b(new C25281j.a(262144, c24260a4.f81952a));
                                Unit unit15 = Unit.f64582a;
                            }
                            c24260a5 = (C24260a) C24277r.m30491a(c24284y6.m30506m(), C24275p.f81998u);
                            if (c24260a5 != null) {
                                c25281j2.m31337b(new C25281j.a(524288, c24260a5.f81952a));
                                Unit unit16 = Unit.f64582a;
                            }
                            c24260a6 = (C24260a) C24277r.m30491a(c24284y6.m30506m(), C24275p.f81999v);
                            if (c24260a6 != null) {
                                c25281j2.m31337b(new C25281j.a(1048576, c24260a6.f81952a));
                                Unit unit17 = Unit.f64582a;
                            }
                            c24276qM30506m = c24284y6.m30506m();
                            c24252k = C24275p.f82001x;
                            if (c24276qM30506m.m30486e(c24252k)) {
                                list2 = (List) c24284y6.m30506m().m30488g(c24252k);
                                size = list2.size();
                                c1174a = ViewOnAttachStateChangeListenerC8825b.f30545q0;
                                if (size < c1174a.f3647b) {
                                    throw new IllegalStateException(C1592m.m2677b(c1174a.f3647b, " custom actions for one widget", new StringBuilder("Can't have more than ")));
                                }
                                c1204c0 = new C1204c0<>(0);
                                c1180gM2059a = C1188O.m2059a();
                                c1204c1 = viewOnAttachStateChangeListenerC8825b.f30552V;
                                if (c1204c1.m2103c(i10)) {
                                    c1180gM2104e = c1204c1.m2104e(i10);
                                    c1174a2 = new C1174A();
                                    iArr = c1174a.f3646a;
                                    i13 = c1174a.f3647b;
                                    for (i14 = 0; i14 < i13; i14++) {
                                        c1174a2.m1991e(iArr[i14]);
                                    }
                                    arrayList2 = new ArrayList();
                                    size3 = list2.size();
                                    i15 = 0;
                                    while (i15 < size3) {
                                        c24266g = (C24266g) list2.get(i15);
                                        C19981l.m26522d(c1180gM2104e);
                                        int i45 = size3;
                                        if (c1180gM2104e.m2057a(c24266g.m30482a()) >= 0) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            int iM2058b = c1180gM2104e.m2058b(c24266g.m30482a());
                                            c1204c0.m2106g(iM2058b, c24266g.m30482a());
                                            c1180gM2059a.m2023h(iM2058b, c24266g.m30482a());
                                            c1174a2.m1993g(iM2058b);
                                            c25281j2.m31337b(new C25281j.a(iM2058b, c24266g.m30482a()));
                                            Unit unit18 = Unit.f64582a;
                                        } else {
                                            arrayList2.add(c24266g);
                                        }
                                        i15++;
                                        size3 = i45;
                                        c1180gM2104e = c1180gM2104e;
                                    }
                                    size4 = arrayList2.size();
                                    for (i16 = 0; i16 < size4; i16++) {
                                        C24266g c24266g2 = (C24266g) arrayList2.get(i16);
                                        int iM2115b = c1174a2.m2115b(i16);
                                        c1204c0.m2106g(iM2115b, c24266g2.m30482a());
                                        c1180gM2059a.m2023h(iM2115b, c24266g2.m30482a());
                                        c25281j2.m31337b(new C25281j.a(iM2115b, c24266g2.m30482a()));
                                    }
                                } else {
                                    size2 = list2.size();
                                    for (i12 = 0; i12 < size2; i12++) {
                                        C24266g c24266g3 = (C24266g) list2.get(i12);
                                        int iM2115b2 = c1174a.m2115b(i12);
                                        c1204c0.m2106g(iM2115b2, c24266g3.m30482a());
                                        c1180gM2059a.m2023h(iM2115b2, c24266g3.m30482a());
                                        c25281j2.m31337b(new C25281j.a(iM2115b2, c24266g3.m30482a()));
                                    }
                                }
                                viewOnAttachStateChangeListenerC8825b.f30551U.m2106g(i10, c1204c0);
                                c1204c1.m2106g(i10, c1180gM2059a);
                            }
                        }
                        accessibilityNodeInfo.setScreenReaderFocusable(C21491v.m28198b(c24284y6, resources4));
                        iM2112b = viewOnAttachStateChangeListenerC8825b.f30563e0.m2112b(i10);
                        if (iM2112b != -1) {
                            c4923bM28166c2 = C21425Y0.m28166c(viewTreeObserverOnGlobalLayoutListenerC8824a2.getAndroidViewsHandler$ui(), iM2112b);
                            if (c4923bM28166c2 != null) {
                                accessibilityNodeInfo.setTraversalBefore(c4923bM28166c2);
                                viewTreeObserverOnGlobalLayoutListenerC8824a = viewTreeObserverOnGlobalLayoutListenerC8824a2;
                            } else {
                                viewTreeObserverOnGlobalLayoutListenerC8824a = viewTreeObserverOnGlobalLayoutListenerC8824a2;
                                accessibilityNodeInfo.setTraversalBefore(viewTreeObserverOnGlobalLayoutListenerC8824a, iM2112b);
                            }
                            viewOnAttachStateChangeListenerC8825b.m11512j(i10, c25281j2, viewOnAttachStateChangeListenerC8825b.f30567g0, null);
                        } else {
                            viewTreeObserverOnGlobalLayoutListenerC8824a = viewTreeObserverOnGlobalLayoutListenerC8824a2;
                        }
                        iM2112b2 = viewOnAttachStateChangeListenerC8825b.f30565f0.m2112b(i10);
                        if (iM2112b2 != -1 && (c4923bM28166c = C21425Y0.m28166c(viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui(), iM2112b2)) != null) {
                            accessibilityNodeInfo.setTraversalAfter(c4923bM28166c);
                            viewOnAttachStateChangeListenerC8825b.m11512j(i10, c25281j2, viewOnAttachStateChangeListenerC8825b.f30569h0, null);
                        }
                        str2 = (String) C24277r.m30491a(c24284y6.m30506m(), C24246E.f81931b);
                        if (str2 != null) {
                            c25281j2.m31342h(str2);
                            Unit unit19 = Unit.f64582a;
                        }
                        c25281j = c25281j2;
                    } else {
                        i11 = 2;
                    }
                    z11 = true;
                    accessibilityNodeInfo.setVisibleToUser(C24244C.m30459c(c24284y6) ^ z11);
                    c24268i = (C24268i) C24277r.m30491a(c24276q, C24245D.f81898j);
                    if (c24268i != null) {
                        i17 = c24268i.f81964a;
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
                        Unit unit20 = Unit.f64582a;
                    }
                    accessibilityNodeInfo.setClickable(false);
                    c24260a = (C24260a) C24277r.m30491a(c24276q, C24275p.f81979b);
                    if (c24260a != null) {
                        boolean zM26521c5 = C19981l.m26521c(C24277r.m30491a(c24276q, C24245D.f81881I), Boolean.TRUE);
                        if (c24271l2 == null) {
                            z21 = false;
                        } else {
                            z21 = true;
                        }
                        if (z21) {
                            z22 = true;
                        } else {
                            if (c24271l2 == null) {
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
                        if (C21491v.m28197a(c24284y6)) {
                            c25281j2.m31337b(new C25281j.a(16, c24260a.f81952a));
                        }
                        Unit unit21 = Unit.f64582a;
                    }
                    accessibilityNodeInfo.setLongClickable(false);
                    c24260a2 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81980c);
                    if (c24260a2 != null) {
                        accessibilityNodeInfo.setLongClickable(true);
                        if (C21491v.m28197a(c24284y6)) {
                            c25281j2.m31337b(new C25281j.a(32, c24260a2.f81952a));
                        }
                        Unit unit22 = Unit.f64582a;
                    }
                    c24260a3 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81994q);
                    if (c24260a3 != null) {
                        c25281j2.m31337b(new C25281j.a(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK, c24260a3.f81952a));
                        Unit unit110 = Unit.f64582a;
                    }
                    if (C21491v.m28197a(c24284y6)) {
                        c24260a9 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81988k);
                        if (c24260a9 != null) {
                            c25281j2.m31337b(new C25281j.a(2097152, c24260a9.f81952a));
                            Unit unit111 = Unit.f64582a;
                        }
                        c24260a10 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81993p);
                        if (c24260a10 != null) {
                            c25281j2.m31337b(new C25281j.a(R.id.accessibilityActionImeEnter, c24260a10.f81952a));
                            Unit unit112 = Unit.f64582a;
                        }
                        c24260a11 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81995r);
                        if (c24260a11 != null) {
                            c25281j2.m31337b(new C25281j.a(C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, c24260a11.f81952a));
                            Unit unit113 = Unit.f64582a;
                        }
                        c24260a12 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81996s);
                        if (c24260a12 != null) {
                            if (accessibilityNodeInfoObtain.isFocused()) {
                                primaryClipDescription = viewTreeObserverOnGlobalLayoutListenerC8824a2.getClipboardManager().f69626a.getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    c25281j2.m31337b(new C25281j.a(32768, c24260a12.f81952a));
                                }
                            }
                            Unit unit114 = Unit.f64582a;
                        }
                    }
                    strM11496t = ViewOnAttachStateChangeListenerC8825b.m11496t(c24284y6);
                    if (strM11496t != null) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    c20956e = c24284y6.f82015c;
                    if (!z12) {
                        accessibilityNodeInfoObtain.setTextSelection(viewOnAttachStateChangeListenerC8825b.m11520r(c24284y6), viewOnAttachStateChangeListenerC8825b.m11519q(c24284y6));
                        c24260a8 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81987j);
                        if (c24260a8 != null) {
                            str3 = c24260a8.f81952a;
                        } else {
                            str3 = null;
                        }
                        c25281j2.m31337b(new C25281j.a(131072, str3));
                        c25281j2.m31336a(256);
                        c25281j2.m31336a(512);
                        accessibilityNodeInfo.setMovementGranularities(11);
                        list3 = (List) C24277r.m30491a(c24276q, C24245D.f81889a);
                        if (list3 != null) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        if (z19) {
                            if (c1184k.m2070b(C24245D.f81878F)) {
                                c20956eM28199c = C21491v.m28199c(c20956e, C21494w.f69733a);
                                if (c20956eM28199c != null) {
                                    c24276qMo27604u = c20956eM28199c.mo27604u();
                                    if (c24276qMo27604u != null) {
                                        zM26521c = C19981l.m26521c(C24277r.m30491a(c24276qMo27604u, c24252k6), Boolean.TRUE);
                                    } else {
                                        zM26521c = false;
                                    }
                                    if (zM26521c) {
                                    }
                                }
                            } else {
                                c20956eM28199c = C21491v.m28199c(c20956e, C21494w.f69733a);
                                if (c20956eM28199c != null) {
                                    c24276qMo27604u = c20956eM28199c.mo27604u();
                                    if (c24276qMo27604u != null) {
                                        zM26521c = C19981l.m26521c(C24277r.m30491a(c24276qMo27604u, c24252k6), Boolean.TRUE);
                                    } else {
                                        zM26521c = false;
                                    }
                                    if (zM26521c) {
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
                    charSequenceM31341g = c25281j2.m31341g();
                    if (charSequenceM31341g != null) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    if (!z13) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (c24284y6.m30506m().m30486e(C24245D.f81914z)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (c24284y6.m30506m().m30486e(C24245D.f81888P)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    c24284y6.m30506m().getClass();
                    accessibilityNodeInfo.setAvailableExtraData(arrayList);
                    c24270k = (C24270k) C24277r.m30491a(c24284y6.m30506m(), C24245D.f81891c);
                    if (c24270k != null) {
                        c24276qM30506m2 = c24284y6.m30506m();
                        c24252k2 = C24275p.f81986i;
                        if (c24276qM30506m2.m30486e(c24252k2)) {
                            c25281j2.m31342h("android.widget.SeekBar");
                        } else {
                            c25281j2.m31342h("android.widget.ProgressBar");
                        }
                        C24270k c24270k4 = C24270k.f81966d;
                        c24270k2 = C24270k.f81966d;
                        f10 = c24270k.f81967a;
                        if (c24270k != c24270k2) {
                            accessibilityNodeInfo.setRangeInfo(new C25281j.f(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) ((C23530a) c24270k.m30483a()).mo29855e()).floatValue(), ((Number) ((C23530a) c24270k.m30483a()).mo29856f()).floatValue(), f10)).f86706a);
                        }
                        if (c24284y6.m30506m().m30486e(c24252k2)) {
                            fFloatValue = ((Number) ((C23530a) c24270k.m30483a()).mo29856f()).floatValue();
                            fFloatValue2 = ((Number) ((C23530a) c24270k.m30483a()).mo29855e()).floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f10 < fFloatValue) {
                                c25281j2.m31337b(C25281j.a.f86691j);
                            }
                            fFloatValue3 = ((Number) ((C23530a) c24270k.m30483a()).mo29855e()).floatValue();
                            fFloatValue4 = ((Number) ((C23530a) c24270k.m30483a()).mo29856f()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f10 > fFloatValue3) {
                                c25281j2.m31337b(C25281j.a.f86692k);
                            }
                        }
                    }
                    if (C21491v.m28197a(c24284y6)) {
                        c24260a7 = (C24260a) C24277r.m30491a(c24284y6.f82016d, C24275p.f81986i);
                        if (c24260a7 != null) {
                            c25281j2.m31337b(new C25281j.a(R.id.accessibilityActionSetProgress, c24260a7.f81952a));
                        }
                    }
                    C21841a.m28506b(c24284y6, c25281j2);
                    C21841a.m28507c(c24284y6, c25281j2);
                    c24273n = (C24273n) C24277r.m30491a(c24284y6.m30506m(), C24245D.f81909u);
                    C24260a c24260a14 = (C24260a) C24277r.m30491a(c24284y6.m30506m(), C24275p.f81981d);
                    if (c24273n != null) {
                        if (C24277r.m30491a(c24284y6.m30504k(), C24245D.f81894f) == null) {
                            z16 = true;
                        } else {
                            z16 = true;
                        }
                        if (!z16) {
                            c25281j2.m31342h("android.widget.HorizontalScrollView");
                        }
                        if (c24273n.f81973b.invoke().floatValue() > 0.0f) {
                            c25281j2.m31345k(true);
                        }
                        if (C21491v.m28197a(c24284y6)) {
                            if (ViewOnAttachStateChangeListenerC8825b.m11499z(c24273n)) {
                                c25281j2.m31337b(C25281j.a.f86691j);
                                if (c20956e.f68152c0 == EnumC4300n.Rtl) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                if (z18) {
                                    aVar2 = C25281j.a.f86699r;
                                } else {
                                    aVar2 = C25281j.a.f86697p;
                                }
                                c25281j2.m31337b(aVar2);
                            }
                            if (ViewOnAttachStateChangeListenerC8825b.m11498y(c24273n)) {
                                c25281j2.m31337b(C25281j.a.f86692k);
                                if (c20956e.f68152c0 == EnumC4300n.Rtl) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    aVar = C25281j.a.f86697p;
                                } else {
                                    aVar = C25281j.a.f86699r;
                                }
                                c25281j2.m31337b(aVar);
                            }
                        }
                    }
                    c24273n2 = (C24273n) C24277r.m30491a(c24284y6.m30506m(), C24245D.f81910v);
                    if (c24273n2 != null) {
                        if (C24277r.m30491a(c24284y6.m30504k(), C24245D.f81894f) == null) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (!z15) {
                            c25281j2.m31342h("android.widget.ScrollView");
                        }
                        if (c24273n2.f81973b.invoke().floatValue() > 0.0f) {
                            c25281j2.m31345k(true);
                        }
                        if (C21491v.m28197a(c24284y6)) {
                            if (ViewOnAttachStateChangeListenerC8825b.m11499z(c24273n2)) {
                                c25281j2.m31337b(C25281j.a.f86691j);
                                c25281j2.m31337b(C25281j.a.f86698q);
                            }
                            if (ViewOnAttachStateChangeListenerC8825b.m11498y(c24273n2)) {
                                c25281j2.m31337b(C25281j.a.f86692k);
                                c25281j2.m31337b(C25281j.a.f86696o);
                            }
                        }
                    }
                    b.m11525a(c24284y6, c25281j2);
                    accessibilityNodeInfo.setPaneTitle((CharSequence) C24277r.m30491a(c24284y6.m30506m(), C24245D.f81892d));
                    if (C21491v.m28197a(c24284y6)) {
                        c24260a4 = (C24260a) C24277r.m30491a(c24284y6.m30506m(), C24275p.f81997t);
                        if (c24260a4 != null) {
                            c25281j2.m31337b(new C25281j.a(262144, c24260a4.f81952a));
                            Unit unit115 = Unit.f64582a;
                        }
                        c24260a5 = (C24260a) C24277r.m30491a(c24284y6.m30506m(), C24275p.f81998u);
                        if (c24260a5 != null) {
                            c25281j2.m31337b(new C25281j.a(524288, c24260a5.f81952a));
                            Unit unit116 = Unit.f64582a;
                        }
                        c24260a6 = (C24260a) C24277r.m30491a(c24284y6.m30506m(), C24275p.f81999v);
                        if (c24260a6 != null) {
                            c25281j2.m31337b(new C25281j.a(1048576, c24260a6.f81952a));
                            Unit unit117 = Unit.f64582a;
                        }
                        c24276qM30506m = c24284y6.m30506m();
                        c24252k = C24275p.f82001x;
                        if (c24276qM30506m.m30486e(c24252k)) {
                            list2 = (List) c24284y6.m30506m().m30488g(c24252k);
                            size = list2.size();
                            c1174a = ViewOnAttachStateChangeListenerC8825b.f30545q0;
                            if (size < c1174a.f3647b) {
                                throw new IllegalStateException(C1592m.m2677b(c1174a.f3647b, " custom actions for one widget", new StringBuilder("Can't have more than ")));
                            }
                            c1204c0 = new C1204c0<>(0);
                            c1180gM2059a = C1188O.m2059a();
                            c1204c1 = viewOnAttachStateChangeListenerC8825b.f30552V;
                            if (c1204c1.m2103c(i10)) {
                                c1180gM2104e = c1204c1.m2104e(i10);
                                c1174a2 = new C1174A();
                                iArr = c1174a.f3646a;
                                i13 = c1174a.f3647b;
                                while (i14 < i13) {
                                    c1174a2.m1991e(iArr[i14]);
                                }
                                arrayList2 = new ArrayList();
                                size3 = list2.size();
                                i15 = 0;
                                while (i15 < size3) {
                                    c24266g = (C24266g) list2.get(i15);
                                    C19981l.m26522d(c1180gM2104e);
                                    int i46 = size3;
                                    if (c1180gM2104e.m2057a(c24266g.m30482a()) >= 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        int iM2058b2 = c1180gM2104e.m2058b(c24266g.m30482a());
                                        c1204c0.m2106g(iM2058b2, c24266g.m30482a());
                                        c1180gM2059a.m2023h(iM2058b2, c24266g.m30482a());
                                        c1174a2.m1993g(iM2058b2);
                                        c25281j2.m31337b(new C25281j.a(iM2058b2, c24266g.m30482a()));
                                        Unit unit118 = Unit.f64582a;
                                    } else {
                                        arrayList2.add(c24266g);
                                    }
                                    i15++;
                                    size3 = i46;
                                    c1180gM2104e = c1180gM2104e;
                                }
                                size4 = arrayList2.size();
                                while (i16 < size4) {
                                    C24266g c24266g4 = (C24266g) arrayList2.get(i16);
                                    int iM2115b3 = c1174a2.m2115b(i16);
                                    c1204c0.m2106g(iM2115b3, c24266g4.m30482a());
                                    c1180gM2059a.m2023h(iM2115b3, c24266g4.m30482a());
                                    c25281j2.m31337b(new C25281j.a(iM2115b3, c24266g4.m30482a()));
                                }
                            } else {
                                size2 = list2.size();
                                while (i12 < size2) {
                                    C24266g c24266g5 = (C24266g) list2.get(i12);
                                    int iM2115b4 = c1174a.m2115b(i12);
                                    c1204c0.m2106g(iM2115b4, c24266g5.m30482a());
                                    c1180gM2059a.m2023h(iM2115b4, c24266g5.m30482a());
                                    c25281j2.m31337b(new C25281j.a(iM2115b4, c24266g5.m30482a()));
                                }
                            }
                            viewOnAttachStateChangeListenerC8825b.f30551U.m2106g(i10, c1204c0);
                            c1204c1.m2106g(i10, c1180gM2059a);
                        }
                    }
                    accessibilityNodeInfo.setScreenReaderFocusable(C21491v.m28198b(c24284y6, resources4));
                    iM2112b = viewOnAttachStateChangeListenerC8825b.f30563e0.m2112b(i10);
                    if (iM2112b != -1) {
                        c4923bM28166c2 = C21425Y0.m28166c(viewTreeObserverOnGlobalLayoutListenerC8824a2.getAndroidViewsHandler$ui(), iM2112b);
                        if (c4923bM28166c2 != null) {
                            accessibilityNodeInfo.setTraversalBefore(c4923bM28166c2);
                            viewTreeObserverOnGlobalLayoutListenerC8824a = viewTreeObserverOnGlobalLayoutListenerC8824a2;
                        } else {
                            viewTreeObserverOnGlobalLayoutListenerC8824a = viewTreeObserverOnGlobalLayoutListenerC8824a2;
                            accessibilityNodeInfo.setTraversalBefore(viewTreeObserverOnGlobalLayoutListenerC8824a, iM2112b);
                        }
                        viewOnAttachStateChangeListenerC8825b.m11512j(i10, c25281j2, viewOnAttachStateChangeListenerC8825b.f30567g0, null);
                    } else {
                        viewTreeObserverOnGlobalLayoutListenerC8824a = viewTreeObserverOnGlobalLayoutListenerC8824a2;
                    }
                    iM2112b2 = viewOnAttachStateChangeListenerC8825b.f30565f0.m2112b(i10);
                    if (iM2112b2 != -1) {
                        accessibilityNodeInfo.setTraversalAfter(c4923bM28166c);
                        viewOnAttachStateChangeListenerC8825b.m11512j(i10, c25281j2, viewOnAttachStateChangeListenerC8825b.f30569h0, null);
                    }
                    str2 = (String) C24277r.m30491a(c24284y6.m30506m(), C24246E.f81931b);
                    if (str2 != null) {
                        c25281j2.m31342h(str2);
                        Unit unit119 = Unit.f64582a;
                    }
                    c25281j = c25281j2;
                } else if (accessibilityManager.isEnabled()) {
                    c25281j = null;
                } else {
                    c25281j = new C25281j(AccessibilityNodeInfo.obtain());
                }
            } else if (accessibilityManager.isEnabled()) {
                c25281j = null;
            } else {
                c25281j = new C25281j(AccessibilityNodeInfo.obtain());
            }
            if (viewOnAttachStateChangeListenerC8825b.f30548M) {
                if (i10 == viewOnAttachStateChangeListenerC8825b.f30581x) {
                    viewOnAttachStateChangeListenerC8825b.f30546H = c25281j;
                }
                if (i10 == viewOnAttachStateChangeListenerC8825b.f30582y) {
                    viewOnAttachStateChangeListenerC8825b.f30547L = c25281j;
                }
            }
            return c25281j;
        }

        @Override // p965y2.C25282k
        /* JADX INFO: renamed from: c */
        public final C25281j mo3139c(int i10) {
            ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = ViewOnAttachStateChangeListenerC8825b.this;
            if (i10 != 1) {
                if (i10 == 2) {
                    return mo3138b(viewOnAttachStateChangeListenerC8825b.f30581x);
                }
                throw new IllegalArgumentException(C1357c.m2282a(i10, "Unknown focus type: "));
            }
            int i11 = viewOnAttachStateChangeListenerC8825b.f30582y;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return mo3138b(i11);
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
        @Override // p965y2.C25282k
        /* JADX INFO: renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean mo3140d(int i10, int i11, Bundle bundle) {
            C24284y c24284y;
            int iM11520r;
            int i12;
            C25659Q c25659qM28165b;
            InterfaceC21222a interfaceC21222a;
            int i13;
            int i14;
            InterfaceC21222a interfaceC21222a2;
            InterfaceC21222a interfaceC21222a3;
            InterfaceC21222a interfaceC21222a4;
            float f10;
            int i15;
            InterfaceC21222a interfaceC21222a5;
            InterfaceC21222a interfaceC21222a6;
            InterfaceC21233l interfaceC21233l;
            InterfaceC21222a interfaceC21222a7;
            InterfaceC21222a interfaceC21222a8;
            InterfaceC21222a interfaceC21222a9;
            InterfaceC21222a interfaceC21222a10;
            InterfaceC21222a interfaceC21222a11;
            InterfaceC21233l interfaceC21233l2;
            long jMo26995I;
            InterfaceC21237p interfaceC21237p;
            C24260a c24260a;
            InterfaceC21233l interfaceC21233l3;
            InterfaceC21222a interfaceC21222a12;
            InterfaceC21222a interfaceC21222a13;
            InterfaceC21222a interfaceC21222a14;
            InterfaceC21222a interfaceC21222a15;
            InterfaceC21222a interfaceC21222a16;
            CharSequence charSequenceM2104e;
            List list;
            ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = ViewOnAttachStateChangeListenerC8825b.this;
            C24242A c24242aM2118b = viewOnAttachStateChangeListenerC8825b.m11521s().m2118b(i10);
            if (c24242aM2118b == null || (c24284y = c24242aM2118b.f81866a) == null) {
                return false;
            }
            C24252K<Boolean> c24252k = C24245D.f81902n;
            C24276q c24276q = c24284y.f82016d;
            Object objM30491a = C24277r.m30491a(c24276q, c24252k);
            Boolean bool = Boolean.TRUE;
            boolean zM26521c = C19981l.m26521c(objM30491a, bool);
            AccessibilityManager accessibilityManager = viewOnAttachStateChangeListenerC8825b.f30566g;
            if (zM26521c) {
                if (!(Build.VERSION.SDK_INT >= 34 ? C25274c.m31330a(accessibilityManager) : true)) {
                    return false;
                }
            }
            AbstractC0144C abstractC0144C = null;
            f = null;
            f = null;
            Float f11 = null;
            abstractC0144C = null;
            abstractC0144C = null;
            abstractC0144C = null;
            abstractC0144C = null;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = viewOnAttachStateChangeListenerC8825b.f30560d;
            if (i11 == 64) {
                if (!(accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled())) {
                    return false;
                }
                int i16 = viewOnAttachStateChangeListenerC8825b.f30581x;
                if (i16 == i10) {
                    return false;
                }
                if (i16 != Integer.MIN_VALUE) {
                    ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, i16, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, null, 12);
                }
                viewOnAttachStateChangeListenerC8825b.f30581x = i10;
                viewTreeObserverOnGlobalLayoutListenerC8824a.invalidate();
                ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, i10, 32768, null, 12);
                return true;
            }
            if (i11 == 128) {
                if (!(viewOnAttachStateChangeListenerC8825b.f30581x == i10)) {
                    return false;
                }
                viewOnAttachStateChangeListenerC8825b.f30581x = Integer.MIN_VALUE;
                viewOnAttachStateChangeListenerC8825b.f30546H = null;
                viewTreeObserverOnGlobalLayoutListenerC8824a.invalidate();
                ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, i10, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, null, 12);
                return true;
            }
            C1184K<C24252K<?>, Object> c1184k = c24276q.f82005a;
            int i17 = c24284y.f82019g;
            if (i11 == 256 || i11 == 512) {
                if (bundle == null) {
                    return false;
                }
                int i18 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                boolean z10 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                boolean z11 = i11 == 256;
                Integer num = viewOnAttachStateChangeListenerC8825b.f30554X;
                if (num == null || i17 != num.intValue()) {
                    viewOnAttachStateChangeListenerC8825b.f30553W = -1;
                    viewOnAttachStateChangeListenerC8825b.f30554X = Integer.valueOf(i17);
                }
                String strM11496t = ViewOnAttachStateChangeListenerC8825b.m11496t(c24284y);
                if (strM11496t == null || strM11496t.length() == 0) {
                    return false;
                }
                String strM11496t2 = ViewOnAttachStateChangeListenerC8825b.m11496t(c24284y);
                if (strM11496t2 != null && strM11496t2.length() != 0) {
                    if (i18 == 1) {
                        Locale locale = viewTreeObserverOnGlobalLayoutListenerC8824a.getContext().getResources().getConfiguration().locale;
                        if (C21431b.f69568d == null) {
                            C21431b c21431b = new C21431b(4);
                            c21431b.f69569c = BreakIterator.getCharacterInstance(locale);
                            C21431b.f69568d = c21431b;
                        }
                        C21431b c21431b2 = C21431b.f69568d;
                        C19981l.m26523e(c21431b2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
                        c21431b2.f471a = strM11496t2;
                        BreakIterator breakIterator = c21431b2.f69569c;
                        if (breakIterator == null) {
                            C19981l.m26531m("impl");
                            throw null;
                        }
                        breakIterator.setText(strM11496t2);
                        abstractC0144C = c21431b2;
                    } else if (i18 == 2) {
                        Locale locale2 = viewTreeObserverOnGlobalLayoutListenerC8824a.getContext().getResources().getConfiguration().locale;
                        if (C21443f.f69591d == null) {
                            C21443f c21443f = new C21443f(4);
                            c21443f.f69592c = BreakIterator.getWordInstance(locale2);
                            C21443f.f69591d = c21443f;
                        }
                        C21443f c21443f2 = C21443f.f69591d;
                        C19981l.m26523e(c21443f2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
                        c21443f2.f471a = strM11496t2;
                        BreakIterator breakIterator2 = c21443f2.f69592c;
                        if (breakIterator2 == null) {
                            C19981l.m26531m("impl");
                            throw null;
                        }
                        breakIterator2.setText(strM11496t2);
                        abstractC0144C = c21443f2;
                    } else if (i18 == 4) {
                        if (c1184k.m2070b(C24275p.f81978a) && (c25659qM28165b = C21425Y0.m28165b(c24276q)) != null) {
                            if (i18 == 4) {
                                if (C21434c.f69572d == null) {
                                    C21434c.f69572d = new C21434c(4);
                                }
                                C21434c c21434c = C21434c.f69572d;
                                C19981l.m26523e(c21434c, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                                c21434c.f471a = strM11496t2;
                                c21434c.f69575c = c25659qM28165b;
                                abstractC0144C = c21434c;
                            } else {
                                if (C21437d.f69578e == null) {
                                    C21437d c21437d = new C21437d(4);
                                    new Rect();
                                    C21437d.f69578e = c21437d;
                                }
                                C21437d c21437d2 = C21437d.f69578e;
                                C19981l.m26523e(c21437d2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                                c21437d2.f471a = strM11496t2;
                                c21437d2.f69581c = c25659qM28165b;
                                c21437d2.f69582d = c24284y;
                                abstractC0144C = c21437d2;
                            }
                        }
                    } else if (i18 == 8) {
                        if (C21440e.f69587c == null) {
                            C21440e.f69587c = new C21440e(4);
                        }
                        C21440e c21440e = C21440e.f69587c;
                        C19981l.m26523e(c21440e, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
                        c21440e.f471a = strM11496t2;
                        abstractC0144C = c21440e;
                    } else if (i18 == 16) {
                        if (c1184k.m2070b(C24275p.f81978a)) {
                            if (i18 == 4) {
                                if (C21434c.f69572d == null) {
                                    C21434c.f69572d = new C21434c(4);
                                }
                                C21434c c21434c2 = C21434c.f69572d;
                                C19981l.m26523e(c21434c2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                                c21434c2.f471a = strM11496t2;
                                c21434c2.f69575c = c25659qM28165b;
                                abstractC0144C = c21434c2;
                            } else {
                                if (C21437d.f69578e == null) {
                                    C21437d c21437d3 = new C21437d(4);
                                    new Rect();
                                    C21437d.f69578e = c21437d3;
                                }
                                C21437d c21437d4 = C21437d.f69578e;
                                C19981l.m26523e(c21437d4, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                                c21437d4.f471a = strM11496t2;
                                c21437d4.f69581c = c25659qM28165b;
                                c21437d4.f69582d = c24284y;
                                abstractC0144C = c21437d4;
                            }
                        }
                    }
                }
                if (abstractC0144C == null) {
                    return false;
                }
                int iM11519q = viewOnAttachStateChangeListenerC8825b.m11519q(c24284y);
                if (iM11519q == -1) {
                    iM11519q = z11 ? 0 : strM11496t.length();
                }
                int[] iArrMo324e = z11 ? abstractC0144C.mo324e(iM11519q) : abstractC0144C.mo327h(iM11519q);
                if (iArrMo324e == null) {
                    return false;
                }
                int i19 = iArrMo324e[0];
                int i20 = iArrMo324e[1];
                if (z10 && !c1184k.m2070b(C24245D.f81889a) && c1184k.m2070b(C24245D.f81878F)) {
                    iM11520r = viewOnAttachStateChangeListenerC8825b.m11520r(c24284y);
                    if (iM11520r == -1) {
                        iM11520r = z11 ? i19 : i20;
                    }
                    i12 = z11 ? i20 : i19;
                } else {
                    iM11520r = z11 ? i20 : i19;
                    i12 = iM11520r;
                }
                viewOnAttachStateChangeListenerC8825b.f30558b0 = new d(c24284y, z11 ? 256 : 512, i18, i19, i20, SystemClock.uptimeMillis());
                viewOnAttachStateChangeListenerC8825b.m11509K(c24284y, iM11520r, i12, true);
                return true;
            }
            if (i11 == 16384) {
                C24260a c24260a2 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81994q);
                if (c24260a2 == null || (interfaceC21222a = (InterfaceC21222a) c24260a2.f81953b) == null) {
                    return false;
                }
                return ((Boolean) interfaceC21222a.invoke()).booleanValue();
            }
            if (i11 == 131072) {
                if (bundle != null) {
                    i13 = -1;
                    i14 = bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
                } else {
                    i13 = -1;
                    i14 = -1;
                }
                boolean zM11509K = viewOnAttachStateChangeListenerC8825b.m11509K(c24284y, i14, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", i13) : -1, false);
                if (zM11509K) {
                    ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i17), 0, null, 12);
                }
                return zM11509K;
            }
            if (!C21491v.m28197a(c24284y)) {
                return false;
            }
            if (i11 == 1) {
                if (viewTreeObserverOnGlobalLayoutListenerC8824a.isInTouchMode()) {
                    viewTreeObserverOnGlobalLayoutListenerC8824a.requestFocusFromTouch();
                }
                C24260a c24260a3 = (C24260a) C24277r.m30491a(c24276q, C24275p.f82000w);
                if (c24260a3 == null || (interfaceC21222a2 = (InterfaceC21222a) c24260a3.f81953b) == null) {
                    return false;
                }
                return ((Boolean) interfaceC21222a2.invoke()).booleanValue();
            }
            if (i11 == 2) {
                if (!C19981l.m26521c(C24277r.m30491a(c24276q, C24245D.f81899k), bool)) {
                    return false;
                }
                viewTreeObserverOnGlobalLayoutListenerC8824a.getFocusOwner().mo8574r(8, false, true);
                return true;
            }
            C20956E c20956e = c24284y.f82015c;
            switch (i11) {
                case 16:
                    C24260a c24260a4 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81979b);
                    Boolean bool2 = (c24260a4 == null || (interfaceC21222a3 = (InterfaceC21222a) c24260a4.f81953b) == null) ? null : (Boolean) interfaceC21222a3.invoke();
                    ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, i10, 1, null, 12);
                    if (bool2 != null) {
                        return bool2.booleanValue();
                    }
                    return false;
                case 32:
                    C24260a c24260a5 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81980c);
                    if (c24260a5 == null || (interfaceC21222a4 = (InterfaceC21222a) c24260a5.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21222a4.invoke()).booleanValue();
                case 4096:
                case C16311C.ROLE_FLAG_EASY_TO_READ /* 8192 */:
                    break;
                case 32768:
                    C24260a c24260a6 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81996s);
                    if (c24260a6 == null || (interfaceC21222a7 = (InterfaceC21222a) c24260a6.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21222a7.invoke()).booleanValue();
                case C16311C.DEFAULT_BUFFER_SEGMENT_SIZE /* 65536 */:
                    C24260a c24260a7 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81995r);
                    if (c24260a7 == null || (interfaceC21222a8 = (InterfaceC21222a) c24260a7.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21222a8.invoke()).booleanValue();
                case 262144:
                    C24260a c24260a8 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81997t);
                    if (c24260a8 == null || (interfaceC21222a9 = (InterfaceC21222a) c24260a8.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21222a9.invoke()).booleanValue();
                case 524288:
                    C24260a c24260a9 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81998u);
                    if (c24260a9 == null || (interfaceC21222a10 = (InterfaceC21222a) c24260a9.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21222a10.invoke()).booleanValue();
                case 1048576:
                    C24260a c24260a10 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81999v);
                    if (c24260a10 == null || (interfaceC21222a11 = (InterfaceC21222a) c24260a10.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21222a11.invoke()).booleanValue();
                case 2097152:
                    String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                    C24260a c24260a11 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81988k);
                    if (c24260a11 == null || (interfaceC21233l2 = (InterfaceC21233l) c24260a11.f81953b) == null) {
                        return false;
                    }
                    if (string == null) {
                        string = "";
                    }
                    return ((Boolean) interfaceC21233l2.invoke(new C25672c(string))).booleanValue();
                case R.id.accessibilityActionShowOnScreen:
                    C24284y c24284yM30505l = c24284y.m30505l();
                    if (c24284yM30505l != null) {
                        C24260a c24260a12 = (C24260a) C24277r.m30491a(c24284yM30505l.f82016d, C24275p.f81981d);
                        while (c24284yM30505l != null && c24260a12 == null) {
                            c24284yM30505l = c24284yM30505l.m30505l();
                            c24260a12 = c24284yM30505l != null ? (C24260a) C24277r.m30491a(c24284yM30505l.f82016d, C24275p.f81981d) : null;
                        }
                        if (c24284yM30505l == null) {
                            C6544d c6544dM30501g = c24284y.m30501g();
                            return viewTreeObserverOnGlobalLayoutListenerC8824a.requestRectangleOnScreen(new Rect((int) Math.floor(c6544dM30501g.f22021a), (int) Math.floor(c6544dM30501g.f22022b), C22829a.m29134b((float) Math.ceil(c6544dM30501g.f22023c)), C22829a.m29134b((float) Math.ceil(c6544dM30501g.f22024d))));
                        }
                        C20956E c20956e2 = c24284yM30505l.f82015c;
                        C6544d c6544dM2892f = C1710a.m2892f(c20956e2.f68163i0.f68351c);
                        InterfaceC20458A interfaceC20458AMo26992E = c20956e2.f68163i0.f68351c.mo26992E();
                        C6544d c6544dM8829k = c6544dM2892f.m8829k(interfaceC20458AMo26992E != null ? ((AbstractC20995d0) interfaceC20458AMo26992E).mo26995I(0L) : 0L);
                        AbstractC20995d0 abstractC20995d0M30498d = c24284y.m30498d();
                        if (abstractC20995d0M30498d == null) {
                            jMo26995I = 0;
                        } else {
                            AbstractC20995d0 abstractC20995d0 = abstractC20995d0M30498d.mo27548n1().f14548H ? abstractC20995d0M30498d : null;
                            if (abstractC20995d0 != null) {
                                jMo26995I = abstractC20995d0.mo26995I(0L);
                            } else {
                                jMo26995I = 0;
                            }
                        }
                        AbstractC20995d0 abstractC20995d0M30498d2 = c24284y.m30498d();
                        C6544d c6544dM5300e = C3408a.m5300e(jMo26995I, C4299m.m6495c(abstractC20995d0M30498d2 != null ? abstractC20995d0M30498d2.f66672c : 0L));
                        C24252K<C24273n> c24252k2 = C24245D.f81909u;
                        C24276q c24276q2 = c24284yM30505l.f82016d;
                        float f12 = c6544dM5300e.f22021a - c6544dM8829k.f22021a;
                        float f13 = c6544dM5300e.f22023c - c6544dM8829k.f22023c;
                        if (Math.signum(f12) != Math.signum(f13)) {
                            f12 = 0.0f;
                        } else if (Math.abs(f12) >= Math.abs(f13)) {
                            f12 = f13;
                        }
                        if (c20956e.f68152c0 == EnumC4300n.Rtl) {
                            f12 = -f12;
                        }
                        float f14 = c6544dM5300e.f22022b - c6544dM8829k.f22022b;
                        float f15 = c6544dM5300e.f22024d - c6544dM8829k.f22024d;
                        return (c24260a12 == null || (interfaceC21237p = (InterfaceC21237p) c24260a12.f81953b) == null || !((Boolean) interfaceC21237p.invoke(Float.valueOf(f12), Float.valueOf(Math.signum(f14) == Math.signum(f15) ? Math.abs(f14) < Math.abs(f15) ? f14 : f15 : 0.0f))).booleanValue()) ? false : true;
                    }
                    break;
                case R.id.accessibilityActionSetProgress:
                    if (bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || (c24260a = (C24260a) C24277r.m30491a(c24276q, C24275p.f81986i)) == null || (interfaceC21233l3 = (InterfaceC21233l) c24260a.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21233l3.invoke(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                case R.id.accessibilityActionImeEnter:
                    C24260a c24260a13 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81993p);
                    if (c24260a13 == null || (interfaceC21222a12 = (InterfaceC21222a) c24260a13.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21222a12.invoke()).booleanValue();
                default:
                    switch (i11) {
                        case R.id.accessibilityActionScrollUp:
                        case R.id.accessibilityActionScrollLeft:
                        case R.id.accessibilityActionScrollDown:
                        case R.id.accessibilityActionScrollRight:
                            break;
                        default:
                            switch (i11) {
                                case R.id.accessibilityActionPageUp:
                                    C24260a c24260a14 = (C24260a) C24277r.m30491a(c24276q, C24275p.f82002y);
                                    if (c24260a14 == null || (interfaceC21222a13 = (InterfaceC21222a) c24260a14.f81953b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC21222a13.invoke()).booleanValue();
                                case R.id.accessibilityActionPageDown:
                                    C24260a c24260a15 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81975A);
                                    if (c24260a15 == null || (interfaceC21222a14 = (InterfaceC21222a) c24260a15.f81953b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC21222a14.invoke()).booleanValue();
                                case R.id.accessibilityActionPageLeft:
                                    C24260a c24260a16 = (C24260a) C24277r.m30491a(c24276q, C24275p.f82003z);
                                    if (c24260a16 == null || (interfaceC21222a15 = (InterfaceC21222a) c24260a16.f81953b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC21222a15.invoke()).booleanValue();
                                case R.id.accessibilityActionPageRight:
                                    C24260a c24260a17 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81976B);
                                    if (c24260a17 == null || (interfaceC21222a16 = (InterfaceC21222a) c24260a17.f81953b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC21222a16.invoke()).booleanValue();
                                default:
                                    C1204c0<CharSequence> c1204c0M2104e = viewOnAttachStateChangeListenerC8825b.f30551U.m2104e(i10);
                                    if (c1204c0M2104e == null || (charSequenceM2104e = c1204c0M2104e.m2104e(i11)) == null || (list = (List) C24277r.m30491a(c24276q, C24275p.f82001x)) == null) {
                                        return false;
                                    }
                                    int size = list.size();
                                    for (int i21 = 0; i21 < size; i21++) {
                                        C24266g c24266g = (C24266g) list.get(i21);
                                        if (C19981l.m26521c(c24266g.f81962a, charSequenceM2104e)) {
                                            return c24266g.f81963b.invoke().booleanValue();
                                        }
                                    }
                                    return false;
                            }
                    }
                    break;
            }
            boolean z12 = i11 == 4096;
            boolean z13 = i11 == 8192;
            boolean z14 = i11 == 16908345;
            boolean z15 = i11 == 16908347;
            boolean z16 = i11 == 16908344;
            boolean z17 = i11 == 16908346;
            boolean z18 = z14 || z15 || z12 || z13;
            boolean z19 = z16 || z17 || z12 || z13;
            if (z12 || z13) {
                C24270k c24270k = (C24270k) C24277r.m30491a(c24276q, C24245D.f81891c);
                C24260a c24260a18 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81986i);
                if (c24270k != null && c24260a18 != null) {
                    C23530a c23530a = c24270k.f81968b;
                    float fFloatValue = Float.valueOf(c23530a.f78731b).floatValue();
                    float f16 = c23530a.f78730a;
                    float fFloatValue2 = Float.valueOf(f16).floatValue();
                    if (fFloatValue < fFloatValue2) {
                        fFloatValue = fFloatValue2;
                    }
                    float fFloatValue3 = Float.valueOf(f16).floatValue();
                    float fFloatValue4 = Float.valueOf(c23530a.f78731b).floatValue();
                    if (fFloatValue3 > fFloatValue4) {
                        fFloatValue3 = fFloatValue4;
                    }
                    int i22 = c24270k.f81969c;
                    if (i22 > 0) {
                        f10 = fFloatValue - fFloatValue3;
                        i15 = i22 + 1;
                    } else {
                        f10 = fFloatValue - fFloatValue3;
                        i15 = 20;
                    }
                    float f17 = f10 / i15;
                    if (z13) {
                        f17 = -f17;
                    }
                    InterfaceC21233l interfaceC21233l4 = (InterfaceC21233l) c24260a18.f81953b;
                    if (interfaceC21233l4 != null) {
                        return ((Boolean) interfaceC21233l4.invoke(Float.valueOf(c24270k.f81967a + f17))).booleanValue();
                    }
                    return false;
                }
            }
            long jM8823e = C1710a.m2892f(c20956e.f68163i0.f68351c).m8823e();
            ArrayList arrayList = new ArrayList();
            C24260a c24260a19 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81977C);
            if (c24260a19 != null && (interfaceC21233l = (InterfaceC21233l) c24260a19.f81953b) != null && ((Boolean) interfaceC21233l.invoke(arrayList)).booleanValue()) {
                f11 = (Float) arrayList.get(0);
            }
            C24260a c24260a20 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81981d);
            if (c24260a20 == null) {
                return false;
            }
            C24273n c24273n = (C24273n) C24277r.m30491a(c24276q, C24245D.f81909u);
            T t9 = c24260a20.f81953b;
            if (c24273n != null && z18) {
                float fFloatValue5 = f11 != null ? f11.floatValue() : Float.intBitsToFloat((int) (jM8823e >> 32));
                if (z14 || z13) {
                    fFloatValue5 = -fFloatValue5;
                }
                if ((c20956e.f68152c0 == EnumC4300n.Rtl) && (z14 || z15)) {
                    fFloatValue5 = -fFloatValue5;
                }
                if (ViewOnAttachStateChangeListenerC8825b.m11497x(c24273n, fFloatValue5)) {
                    C24252K<C24260a<InterfaceC21222a<Boolean>>> c24252k3 = C24275p.f82003z;
                    if (!c1184k.m2070b(c24252k3) && !c1184k.m2070b(C24275p.f81976B)) {
                        InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) t9;
                        if (interfaceC21237p2 != null) {
                            return ((Boolean) interfaceC21237p2.invoke(Float.valueOf(fFloatValue5), Float.valueOf(0.0f))).booleanValue();
                        }
                        return false;
                    }
                    C24260a c24260a21 = fFloatValue5 > 0.0f ? (C24260a) C24277r.m30491a(c24276q, C24275p.f81976B) : (C24260a) C24277r.m30491a(c24276q, c24252k3);
                    if (c24260a21 == null || (interfaceC21222a6 = (InterfaceC21222a) c24260a21.f81953b) == null) {
                        return false;
                    }
                    return ((Boolean) interfaceC21222a6.invoke()).booleanValue();
                }
            }
            C24273n c24273n2 = (C24273n) C24277r.m30491a(c24276q, C24245D.f81910v);
            if (c24273n2 == null || !z19) {
                return false;
            }
            float fFloatValue6 = f11 != null ? f11.floatValue() : Float.intBitsToFloat((int) (4294967295L & jM8823e));
            if (z16 || z13) {
                fFloatValue6 = -fFloatValue6;
            }
            if (!ViewOnAttachStateChangeListenerC8825b.m11497x(c24273n2, fFloatValue6)) {
                return false;
            }
            C24252K<C24260a<InterfaceC21222a<Boolean>>> c24252k4 = C24275p.f82002y;
            if (!c1184k.m2070b(c24252k4) && !c1184k.m2070b(C24275p.f81975A)) {
                InterfaceC21237p interfaceC21237p3 = (InterfaceC21237p) t9;
                if (interfaceC21237p3 != null) {
                    return ((Boolean) interfaceC21237p3.invoke(Float.valueOf(0.0f), Float.valueOf(fFloatValue6))).booleanValue();
                }
                return false;
            }
            C24260a c24260a22 = fFloatValue6 > 0.0f ? (C24260a) C24277r.m30491a(c24276q, C24275p.f81975A) : (C24260a) C24277r.m30491a(c24276q, c24252k4);
            if (c24260a22 == null || (interfaceC21222a5 = (InterfaceC21222a) c24260a22.f81953b) == null) {
                return false;
            }
            return ((Boolean) interfaceC21222a5.invoke()).booleanValue();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final C24284y f30584a;

        /* JADX INFO: renamed from: b */
        public final int f30585b;

        /* JADX INFO: renamed from: c */
        public final int f30586c;

        /* JADX INFO: renamed from: d */
        public final int f30587d;

        /* JADX INFO: renamed from: e */
        public final int f30588e;

        /* JADX INFO: renamed from: f */
        public final long f30589f;

        public d(C24284y c24284y, int i10, int i11, int i12, int i13, long j10) {
            this.f30584a = c24284y;
            this.f30585b = i10;
            this.f30586c = i11;
            this.f30587d = i12;
            this.f30588e = i13;
            this.f30589f = j10;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21233l<C24284y, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final e f30590a = new e(1);

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C24284y c24284y) {
            C24276q c24276qM30504k = c24284y.m30504k();
            return Boolean.valueOf(c24276qM30504k.f82005a.m2070b(C24245D.f81873A));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC24253L {

        /* JADX INFO: renamed from: a */
        public boolean f30591a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC6991f0 f30592b;

        public f(InterfaceC6991f0 interfaceC6991f0) {
            this.f30592b = interfaceC6991f0;
        }

        @Override // p921w1.InterfaceC24253L
        /* JADX INFO: renamed from: d */
        public final <T> void mo11527d(C24252K<T> c24252k, T t9) {
            if (t9 == this.f30592b) {
                this.f30591a = true;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21233l<AccessibilityEvent, Boolean> {
        public g() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = ViewOnAttachStateChangeListenerC8825b.this;
            return Boolean.valueOf(viewOnAttachStateChangeListenerC8825b.f30560d.getParent().requestSendAccessibilityEvent(viewOnAttachStateChangeListenerC8825b.f30560d, accessibilityEvent));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21233l<C21421W0, Unit> {
        public h() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C21421W0 c21421w0) {
            C21421W0 c21421w1 = c21421w0;
            ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = ViewOnAttachStateChangeListenerC8825b.this;
            viewOnAttachStateChangeListenerC8825b.getClass();
            if (c21421w1.f69548b.contains(c21421w1)) {
                C20949A0 snapshotObserver = viewOnAttachStateChangeListenerC8825b.f30560d.getSnapshotObserver();
                snapshotObserver.f68113a.m5563c(c21421w1, viewOnAttachStateChangeListenerC8825b.f30580p0, new C21488u(c21421w1, viewOnAttachStateChangeListenerC8825b));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC19983n implements InterfaceC21233l<C20956E, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final i f30595a = new i(1);

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C20956E c20956e) {
            C24276q c24276qMo27604u = c20956e.mo27604u();
            boolean z10 = false;
            if (c24276qMo27604u != null && c24276qMo27604u.f82007c) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC19983n implements InterfaceC21233l<C20956E, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final j f30596a = new j(1);

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C20956E c20956e) {
            return Boolean.valueOf(c20956e.f68163i0.m27708d(8));
        }
    }

    static {
        int[] iArr = {com.apple.android.music.R.id.accessibility_custom_action_0, com.apple.android.music.R.id.accessibility_custom_action_1, com.apple.android.music.R.id.accessibility_custom_action_2, com.apple.android.music.R.id.accessibility_custom_action_3, com.apple.android.music.R.id.accessibility_custom_action_4, com.apple.android.music.R.id.accessibility_custom_action_5, com.apple.android.music.R.id.accessibility_custom_action_6, com.apple.android.music.R.id.accessibility_custom_action_7, com.apple.android.music.R.id.accessibility_custom_action_8, com.apple.android.music.R.id.accessibility_custom_action_9, com.apple.android.music.R.id.accessibility_custom_action_10, com.apple.android.music.R.id.accessibility_custom_action_11, com.apple.android.music.R.id.accessibility_custom_action_12, com.apple.android.music.R.id.accessibility_custom_action_13, com.apple.android.music.R.id.accessibility_custom_action_14, com.apple.android.music.R.id.accessibility_custom_action_15, com.apple.android.music.R.id.accessibility_custom_action_16, com.apple.android.music.R.id.accessibility_custom_action_17, com.apple.android.music.R.id.accessibility_custom_action_18, com.apple.android.music.R.id.accessibility_custom_action_19, com.apple.android.music.R.id.accessibility_custom_action_20, com.apple.android.music.R.id.accessibility_custom_action_21, com.apple.android.music.R.id.accessibility_custom_action_22, com.apple.android.music.R.id.accessibility_custom_action_23, com.apple.android.music.R.id.accessibility_custom_action_24, com.apple.android.music.R.id.accessibility_custom_action_25, com.apple.android.music.R.id.accessibility_custom_action_26, com.apple.android.music.R.id.accessibility_custom_action_27, com.apple.android.music.R.id.accessibility_custom_action_28, com.apple.android.music.R.id.accessibility_custom_action_29, com.apple.android.music.R.id.accessibility_custom_action_30, com.apple.android.music.R.id.accessibility_custom_action_31};
        C1174A c1174a = C1215j.f3648a;
        C1174A c1174a2 = new C1174A(32);
        int i10 = c1174a2.f3647b;
        if (i10 < 0) {
            C0911a.m1580m("");
            throw null;
        }
        int i11 = i10 + 32;
        c1174a2.m1992f(i11);
        int[] iArr2 = c1174a2.f3646a;
        int i12 = c1174a2.f3647b;
        if (i10 != i12) {
            C20236f0.m26724f(i11, i10, i12, iArr2, iArr2);
        }
        C20236f0.m26729k(i10, 0, 12, iArr, iArr2);
        c1174a2.f3647b += 32;
        f30545q0 = c1174a2;
    }

    public ViewOnAttachStateChangeListenerC8825b(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        this.f30560d = viewTreeObserverOnGlobalLayoutListenerC8824a;
        Object systemService = viewTreeObserverOnGlobalLayoutListenerC8824a.getContext().getSystemService("accessibility");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f30566g = (AccessibilityManager) systemService;
        this.f30568h = 100L;
        this.f30573k = new Handler(Looper.getMainLooper());
        this.f30575l = new c();
        this.f30581x = Integer.MIN_VALUE;
        this.f30582y = Integer.MIN_VALUE;
        this.f30549Q = new C1175B<>();
        this.f30550T = new C1175B<>();
        this.f30551U = new C1204c0<>(0);
        this.f30552V = new C1204c0<>(0);
        this.f30553W = -1;
        this.f30555Y = new C1201b<>(null);
        this.f30556Z = C4685k.m6971a(1, 6, null);
        this.f30557a0 = true;
        C1175B c1175b = C1217l.f3654a;
        C19981l.m26523e(c1175b, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f30559c0 = c1175b;
        this.f30561d0 = new C1176C((Object) null);
        this.f30563e0 = new C1231z();
        this.f30565f0 = new C1231z();
        this.f30567g0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f30569h0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f30570i0 = new C1880p();
        this.f30572j0 = new C1175B<>();
        C24284y c24284yM30456a = viewTreeObserverOnGlobalLayoutListenerC8824a.getSemanticsOwner().m30456a();
        C19981l.m26523e(c1175b, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f30574k0 = new C21423X0(c24284yM30456a, c1175b);
        int i10 = C1211g.f3633a;
        this.f30577m0 = new C1231z();
        viewTreeObserverOnGlobalLayoutListenerC8824a.addOnAttachStateChangeListener(this);
        this.f30578n0 = new RunnableC6573r(this, 1);
        this.f30579o0 = new ArrayList();
        this.f30580p0 = new h();
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m11491E(ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b, int i10, int i11, Integer num, int i12) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        viewOnAttachStateChangeListenerC8825b.m11503D(i10, i11, num, null);
    }

    /* JADX INFO: renamed from: L */
    public static Rect m11492L(AbstractC6974U abstractC6974U, float f10, float f11) {
        if (!(abstractC6974U instanceof AbstractC6974U.b) && !(abstractC6974U instanceof AbstractC6974U.c)) {
            return null;
        }
        C6544d c6544dMo9369a = abstractC6974U.mo9369a();
        return new Rect((int) (c6544dMo9369a.f22021a + f10), (int) (c6544dMo9369a.f22022b + f11), (int) (c6544dMo9369a.f22023c + f10), (int) (c6544dMo9369a.f22024d + f11));
    }

    /* JADX INFO: renamed from: N */
    public static float[] m11493N(AbstractC6974U abstractC6974U) {
        if (!(abstractC6974U instanceof AbstractC6974U.c)) {
            return null;
        }
        AbstractC6974U.c cVar = (AbstractC6974U.c) abstractC6974U;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.f23507a.f22029e >> 32));
        C6545e c6545e = cVar.f23507a;
        return new float[]{fIntBitsToFloat, Float.intBitsToFloat((int) (c6545e.f22029e & 4294967295L)), Float.intBitsToFloat((int) (c6545e.f22030f >> 32)), Float.intBitsToFloat((int) (c6545e.f22030f & 4294967295L)), Float.intBitsToFloat((int) (c6545e.f22031g >> 32)), Float.intBitsToFloat((int) (c6545e.f22031g & 4294967295L)), Float.intBitsToFloat((int) (c6545e.f22032h >> 32)), Float.intBitsToFloat((int) (4294967295L & c6545e.f22032h))};
    }

    /* JADX INFO: renamed from: O */
    public static Region m11494O(AbstractC6974U abstractC6974U, float f10, float f11) {
        if (!(abstractC6974U instanceof AbstractC6974U.a)) {
            return null;
        }
        AbstractC6974U.a aVar = (AbstractC6974U.a) abstractC6974U;
        C6544d c6544dM8828j = aVar.f23505a.m9442a().m8828j(f10, f11);
        Region region = new Region(new Rect((int) (c6544dM8828j.f22021a + 0.0f), (int) (c6544dM8828j.f22022b + 0.0f), (int) (c6544dM8828j.f22023c + 0.0f), (int) (c6544dM8828j.f22024d + 0.0f)));
        Region region2 = new Region();
        C7000k c7000k = aVar.f23505a;
        if (c7000k == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = c7000k.f23584a;
        path.offset(f10, f11);
        region2.setPath(path, region);
        return region2;
    }

    /* JADX INFO: renamed from: P */
    public static CharSequence m11495P(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i10 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i10 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i10);
                C19981l.m26523e(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: t */
    public static String m11496t(C24284y c24284y) {
        C25672c c25672c;
        if (c24284y != null) {
            C24252K<List<String>> c24252k = C24245D.f81889a;
            C24276q c24276q = c24284y.f82016d;
            C1184K<C24252K<?>, Object> c1184k = c24276q.f82005a;
            if (c1184k.m2070b(c24252k)) {
                return C4719a.m7008b((List) c24276q.m30488g(c24252k), ",", null, 62);
            }
            C24252K<C25672c> c24252k2 = C24245D.f81878F;
            if (c1184k.m2070b(c24252k2)) {
                C25672c c25672c2 = (C25672c) C24277r.m30491a(c24276q, c24252k2);
                if (c25672c2 != null) {
                    return c25672c2.f88265b;
                }
            } else {
                List list = (List) C24277r.m30491a(c24276q, C24245D.f81874B);
                if (list != null && (c25672c = (C25672c) C10083v.m14448d0(list)) != null) {
                    return c25672c.f88265b;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m11497x(C24273n c24273n, float f10) {
        InterfaceC21222a<Float> interfaceC21222a = c24273n.f81972a;
        if (f10 >= 0.0f || interfaceC21222a.invoke().floatValue() <= 0.0f) {
            return f10 > 0.0f && interfaceC21222a.invoke().floatValue() < c24273n.f81973b.invoke().floatValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m11498y(C24273n c24273n) {
        InterfaceC21222a<Float> interfaceC21222a = c24273n.f81972a;
        if (interfaceC21222a.invoke().floatValue() > 0.0f) {
            return true;
        }
        interfaceC21222a.invoke().floatValue();
        c24273n.f81973b.invoke().floatValue();
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m11499z(C24273n c24273n) {
        InterfaceC21222a<Float> interfaceC21222a = c24273n.f81972a;
        if (interfaceC21222a.invoke().floatValue() < c24273n.f81973b.invoke().floatValue()) {
            return true;
        }
        interfaceC21222a.invoke().floatValue();
        return false;
    }

    /* JADX INFO: renamed from: A */
    public final int m11500A(int i10) {
        if (i10 == this.f30560d.getSemanticsOwner().m30456a().f82019g) {
            return -1;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008e A[LOOP:1: B:16:0x0052->B:29:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0091 A[EDGE_INSN: B:45:0x0091->B:30:0x0091 BREAK  A[LOOP:1: B:16:0x0052->B:29:0x008e], SYNTHETIC] */
    /* JADX INFO: renamed from: B */
    public final void m11501B(C24284y c24284y, C21423X0 c21423x0) {
        int[] iArr = C1219n.f3659a;
        C1176C c1176c = new C1176C((Object) null);
        List listM30494j = C24284y.m30494j(4, c24284y);
        int size = listM30494j.size();
        int i10 = 0;
        while (true) {
            C20956E c20956e = c24284y.f82015c;
            if (i10 >= size) {
                C1176C c1176c2 = c21423x0.f69556b;
                int[] iArr2 = c1176c2.f3656b;
                long[] jArr = c1176c2.f3655a;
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
                                if ((255 & j10) < 128 && !c1176c.m2120a(iArr2[(i11 << 3) + i13])) {
                                    m11524w(c20956e);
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
                List listM30494j2 = C24284y.m30494j(4, c24284y);
                int size2 = listM30494j2.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    C24284y c24284y2 = (C24284y) listM30494j2.get(i14);
                    C21423X0 c21423x0M2118b = this.f30572j0.m2118b(c24284y2.f82019g);
                    if (c21423x0M2118b != null && m11521s().m2117a(c24284y2.f82019g)) {
                        m11501B(c24284y2, c21423x0M2118b);
                    }
                }
                return;
            }
            C24284y c24284y3 = (C24284y) listM30494j.get(i10);
            if (m11521s().m2117a(c24284y3.f82019g)) {
                C1176C c1176c3 = c21423x0.f69556b;
                int i15 = c24284y3.f82019g;
                if (!c1176c3.m2120a(i15)) {
                    m11524w(c20956e);
                    return;
                }
                c1176c.m2003b(i15);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m11502C(AccessibilityEvent accessibilityEvent) {
        if (!m11523v()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f30548M = true;
        }
        try {
            return ((Boolean) this.f30564f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f30548M = false;
        }
    }

    /* JADX INFO: renamed from: D */
    public final boolean m11503D(int i10, int i11, Integer num, List<String> list) {
        if (i10 == Integer.MIN_VALUE || !m11523v()) {
            return false;
        }
        AccessibilityEvent accessibilityEventM11517o = m11517o(i10, i11);
        if (num != null) {
            accessibilityEventM11517o.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventM11517o.setContentDescription(C4719a.m7008b(list, ",", null, 62));
        }
        return m11502C(accessibilityEventM11517o);
    }

    /* JADX INFO: renamed from: F */
    public final void m11504F(int i10, int i11, String str) {
        AccessibilityEvent accessibilityEventM11517o = m11517o(m11500A(i10), 32);
        accessibilityEventM11517o.setContentChangeTypes(i11);
        if (str != null) {
            accessibilityEventM11517o.getText().add(str);
        }
        m11502C(accessibilityEventM11517o);
    }

    /* JADX INFO: renamed from: G */
    public final void m11505G(int i10) {
        d dVar = this.f30558b0;
        if (dVar != null) {
            C24284y c24284y = dVar.f30584a;
            if (i10 != c24284y.f82019g) {
                return;
            }
            if (SystemClock.uptimeMillis() - dVar.f30589f <= 1000) {
                AccessibilityEvent accessibilityEventM11517o = m11517o(m11500A(c24284y.f82019g), 131072);
                accessibilityEventM11517o.setFromIndex(dVar.f30587d);
                accessibilityEventM11517o.setToIndex(dVar.f30588e);
                accessibilityEventM11517o.setAction(dVar.f30585b);
                accessibilityEventM11517o.setMovementGranularity(dVar.f30586c);
                accessibilityEventM11517o.getText().add(m11496t(c24284y));
                m11502C(accessibilityEventM11517o);
            }
        }
        this.f30558b0 = null;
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
    /* JADX INFO: renamed from: H */
    public final void m11506H(AbstractC1216k<C24242A> abstractC1216k) {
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
        C21423X0 c21423x0M2118b;
        int i19;
        C24276q c24276q;
        boolean z10;
        boolean z11;
        int i20;
        C1184K<C24252K<?>, Object> c1184k;
        ArrayList arrayList3;
        int i21;
        int i22;
        int i23;
        int i24;
        C24276q c24276q2;
        boolean z12;
        C24252K<String> c24252k;
        boolean zM26521c;
        C1184K<C24252K<?>, Object> c1184k2;
        boolean z13;
        boolean z14;
        String str;
        int i25;
        C24276q c24276q3;
        int i26;
        int i27;
        int i28;
        int i29;
        AccessibilityEvent accessibilityEventM11518p;
        int i30;
        Object obj;
        String str2;
        ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = this;
        AbstractC1216k<C24242A> abstractC1216k2 = abstractC1216k;
        ArrayList arrayList4 = viewOnAttachStateChangeListenerC8825b.f30579o0;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = abstractC1216k2.f3650b;
        long[] jArr3 = abstractC1216k2.f3649a;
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
                    if ((j11 & 255) >= 128 || (c21423x0M2118b = viewOnAttachStateChangeListenerC8825b.f30572j0.m2118b((i18 = iArr3[(i32 << 3) + i35]))) == null) {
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
                        C24242A c24242aM2118b = abstractC1216k2.m2118b(i18);
                        C24284y c24284y = c24242aM2118b != null ? c24242aM2118b.f81866a : null;
                        if (c24284y == null) {
                            throw C2497f.m3983a("no value for specified key");
                        }
                        C24276q c24276q4 = c24284y.f82016d;
                        C1184K<C24252K<?>, Object> c1184k3 = c24276q4.f82005a;
                        int i36 = i33;
                        Object[] objArr = c1184k3.f3558b;
                        Object[] objArr2 = c1184k3.f3559c;
                        long[] jArr4 = c1184k3.f3557a;
                        i13 = i35;
                        int length2 = jArr4.length - 2;
                        C24276q c24276q5 = c21423x0M2118b.f69555a;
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
                                            C24252K c24252k2 = (C24252K) obj2;
                                            i23 = length2;
                                            C24252K<C24273n> c24252k3 = C24245D.f81909u;
                                            if (C19981l.m26521c(c24252k2, c24252k3)) {
                                                i21 = i40;
                                            } else {
                                                i21 = i40;
                                                if (!C19981l.m26521c(c24252k2, C24245D.f81910v)) {
                                                    z12 = false;
                                                }
                                                if (z12 && C19981l.m26521c(obj3, C24277r.m30491a(c24276q5, c24252k2))) {
                                                    arrayList3 = arrayList5;
                                                    i22 = i36;
                                                } else {
                                                    c24252k = C24245D.f81892d;
                                                    zM26521c = C19981l.m26521c(c24252k2, c24252k);
                                                    arrayList3 = arrayList5;
                                                    c1184k2 = c24276q5.f82005a;
                                                    if (zM26521c) {
                                                        C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.String");
                                                        str2 = (String) obj3;
                                                        if (c1184k2.m2070b(c24252k)) {
                                                            viewOnAttachStateChangeListenerC8825b.m11504F(i18, i36, str2);
                                                        }
                                                        Unit unit = Unit.f64582a;
                                                        c1184k3 = c1184k3;
                                                        length = length;
                                                        i32 = i32;
                                                        i22 = 8;
                                                    } else if (!C19981l.m26521c(c24252k2, C24245D.f81890b) || C19981l.m26521c(c24252k2, C24245D.f81882J)) {
                                                        c1184k3 = c1184k3;
                                                        length = length;
                                                        i32 = i32;
                                                        i37 = i37;
                                                        i23 = i23;
                                                        i24 = i18;
                                                        c24276q2 = c24276q5;
                                                        i22 = 8;
                                                        m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                        m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                    } else if (C19981l.m26521c(c24252k2, C24245D.f81891c)) {
                                                        i22 = 8;
                                                        m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i18), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                        m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i18), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                    } else {
                                                        C24252K<Boolean> c24252k4 = C24245D.f81881I;
                                                        boolean zM26521c2 = C19981l.m26521c(c24252k2, c24252k4);
                                                        length = length;
                                                        C20956E c20956e = c24284y.f82015c;
                                                        i32 = i32;
                                                        if (zM26521c2) {
                                                            C24271l c24271l = (C24271l) C24277r.m30491a(c24276q4, C24245D.f81913y);
                                                            if (!(c24271l != null && c24271l.f81970a == 4)) {
                                                                i30 = 8;
                                                                obj = null;
                                                                m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i18), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                                m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i18), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                            } else if (C19981l.m26521c(C24277r.m30491a(c24276q4, c24252k4), Boolean.TRUE)) {
                                                                AccessibilityEvent accessibilityEventM11517o = viewOnAttachStateChangeListenerC8825b.m11517o(viewOnAttachStateChangeListenerC8825b.m11500A(i18), 4);
                                                                C24284y c24284y2 = new C24284y(c24284y.f82013a, true, c20956e, c24276q4);
                                                                List list = (List) C24277r.m30491a(c24284y2.m30504k(), C24245D.f81889a);
                                                                obj = null;
                                                                String strM7008b = list != null ? C4719a.m7008b(list, ",", null, 62) : null;
                                                                List list2 = (List) C24277r.m30491a(c24284y2.m30504k(), C24245D.f81874B);
                                                                String strM7008b2 = list2 != null ? C4719a.m7008b(list2, ",", null, 62) : null;
                                                                if (strM7008b != null) {
                                                                    accessibilityEventM11517o.setContentDescription(strM7008b);
                                                                    Unit unit2 = Unit.f64582a;
                                                                }
                                                                if (strM7008b2 != null) {
                                                                    accessibilityEventM11517o.getText().add(strM7008b2);
                                                                }
                                                                viewOnAttachStateChangeListenerC8825b.m11502C(accessibilityEventM11517o);
                                                                i30 = 8;
                                                            } else {
                                                                obj = null;
                                                                i30 = 8;
                                                                m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i18), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                            }
                                                            i24 = i18;
                                                            c24276q2 = c24276q5;
                                                            c1184k3 = c1184k3;
                                                            i22 = i30;
                                                            i37 = i37;
                                                            i23 = i23;
                                                        } else {
                                                            if (C19981l.m26521c(c24252k2, C24245D.f81889a)) {
                                                                int iM11500A = viewOnAttachStateChangeListenerC8825b.m11500A(i18);
                                                                C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                                viewOnAttachStateChangeListenerC8825b.m11503D(iM11500A, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 4, (List) obj3);
                                                                i24 = i18;
                                                                c24276q2 = c24276q5;
                                                                c1184k3 = c1184k3;
                                                                i37 = i37;
                                                                i23 = i23;
                                                            } else {
                                                                C24252K<C25672c> c24252k5 = C24245D.f81878F;
                                                                String str3 = "";
                                                                if (C19981l.m26521c(c24252k2, c24252k5)) {
                                                                    if (c1184k3.m2070b(C24275p.f81988k)) {
                                                                        C25672c c25672c = (C25672c) C24277r.m30491a(c24276q5, c24252k5);
                                                                        if (c25672c == null) {
                                                                            c25672c = "";
                                                                        }
                                                                        CharSequence charSequence = (C25672c) C24277r.m30491a(c24276q4, c24252k5);
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        C24276q c24276q6 = c24276q5;
                                                                        CharSequence charSequenceM11495P = m11495P(charSequence);
                                                                        int length3 = c25672c.length();
                                                                        int length4 = charSequence.length();
                                                                        int i42 = length3 > length4 ? length4 : length3;
                                                                        c24276q3 = c24276q6;
                                                                        int i43 = 0;
                                                                        while (true) {
                                                                            i27 = length3;
                                                                            if (i43 >= i42) {
                                                                                i28 = length4;
                                                                                break;
                                                                            }
                                                                            i28 = length4;
                                                                            if (c25672c.charAt(i43) != charSequence.charAt(i43)) {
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
                                                                            if (c25672c.charAt((i27 - 1) - i44) != charSequence.charAt((i28 - 1) - i29)) {
                                                                                break;
                                                                            } else {
                                                                                i44 = i29 + 1;
                                                                            }
                                                                        }
                                                                        int i45 = (i27 - i29) - i43;
                                                                        int i46 = (i28 - i29) - i43;
                                                                        C24252K<Unit> c24252k6 = C24245D.f81883K;
                                                                        boolean zM2070b = c1184k2.m2070b(c24252k6);
                                                                        boolean zM2070b2 = c1184k3.m2070b(c24252k6);
                                                                        boolean zM2070b3 = c1184k2.m2070b(C24245D.f81878F);
                                                                        boolean z15 = zM2070b3 && !zM2070b && zM2070b2;
                                                                        boolean z16 = zM2070b3 && zM2070b && !zM2070b2;
                                                                        if (z15 || z16) {
                                                                            i25 = i18;
                                                                            i26 = 8;
                                                                            accessibilityEventM11518p = viewOnAttachStateChangeListenerC8825b.m11518p(viewOnAttachStateChangeListenerC8825b.m11500A(i18), 0, 0, Integer.valueOf(i28), charSequenceM11495P);
                                                                        } else {
                                                                            accessibilityEventM11518p = viewOnAttachStateChangeListenerC8825b.m11517o(viewOnAttachStateChangeListenerC8825b.m11500A(i18), 16);
                                                                            accessibilityEventM11518p.setFromIndex(i43);
                                                                            accessibilityEventM11518p.setRemovedCount(i45);
                                                                            accessibilityEventM11518p.setAddedCount(i46);
                                                                            accessibilityEventM11518p.setBeforeText(c25672c);
                                                                            accessibilityEventM11518p.getText().add(charSequenceM11495P);
                                                                            i25 = i18;
                                                                            i26 = 8;
                                                                        }
                                                                        accessibilityEventM11518p.setClassName("android.widget.EditText");
                                                                        viewOnAttachStateChangeListenerC8825b.m11502C(accessibilityEventM11518p);
                                                                        if (z15 || z16) {
                                                                            long j14 = ((C25664W) c24276q4.m30488g(C24245D.f81879G)).f88247a;
                                                                            accessibilityEventM11518p.setFromIndex((int) (j14 >> 32));
                                                                            accessibilityEventM11518p.setToIndex((int) (j14 & 4294967295L));
                                                                            viewOnAttachStateChangeListenerC8825b.m11502C(accessibilityEventM11518p);
                                                                        }
                                                                        Unit unit3 = Unit.f64582a;
                                                                    } else {
                                                                        i25 = i18;
                                                                        c24276q3 = c24276q5;
                                                                        c1184k3 = c1184k3;
                                                                        i26 = 8;
                                                                        m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i25), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, Integer.valueOf(i14), 8);
                                                                    }
                                                                    i22 = i26;
                                                                    i24 = i25;
                                                                    i37 = i37;
                                                                    i23 = i23;
                                                                    c24276q2 = c24276q3;
                                                                } else {
                                                                    i24 = i18;
                                                                    c24276q2 = c24276q5;
                                                                    c1184k3 = c1184k3;
                                                                    i37 = i37;
                                                                    C24252K<C25664W> c24252k7 = C24245D.f81879G;
                                                                    boolean zM26521c3 = C19981l.m26521c(c24252k2, c24252k7);
                                                                    int i47 = c24284y.f82019g;
                                                                    if (zM26521c3) {
                                                                        C25672c c25672c2 = (C25672c) C24277r.m30491a(c24276q4, c24252k5);
                                                                        if (c25672c2 != null && (str = c25672c2.f88265b) != null) {
                                                                            str3 = str;
                                                                        }
                                                                        C25664W c25664w = (C25664W) c24276q4.m30488g(c24252k7);
                                                                        int iM11500A2 = viewOnAttachStateChangeListenerC8825b.m11500A(i24);
                                                                        long j15 = c25664w.f88247a;
                                                                        i23 = i23;
                                                                        viewOnAttachStateChangeListenerC8825b = this;
                                                                        viewOnAttachStateChangeListenerC8825b.m11502C(viewOnAttachStateChangeListenerC8825b.m11518p(iM11500A2, Integer.valueOf((int) (j15 >> 32)), Integer.valueOf((int) (j15 & 4294967295L)), Integer.valueOf(str3.length()), m11495P(str3)));
                                                                        viewOnAttachStateChangeListenerC8825b.m11505G(i47);
                                                                        Unit unit4 = Unit.f64582a;
                                                                        c24276q2 = c24276q2;
                                                                    } else {
                                                                        i23 = i23;
                                                                        if (C19981l.m26521c(c24252k2, c24252k3) || C19981l.m26521c(c24252k2, C24245D.f81910v)) {
                                                                            viewOnAttachStateChangeListenerC8825b.m11524w(c20956e);
                                                                            C21421W0 c21421w0M28164a = C21425Y0.m28164a(i24, arrayList4);
                                                                            C19981l.m26522d(c21421w0M28164a);
                                                                            c21421w0M28164a.f69551e = (C24273n) C24277r.m30491a(c24276q4, c24252k3);
                                                                            c21421w0M28164a.f69552f = (C24273n) C24277r.m30491a(c24276q4, C24245D.f81910v);
                                                                            if (c21421w0M28164a.f69548b.contains(c21421w0M28164a)) {
                                                                                viewOnAttachStateChangeListenerC8825b.f30560d.getSnapshotObserver().f68113a.m5563c(c21421w0M28164a, viewOnAttachStateChangeListenerC8825b.f30580p0, new C21488u(c21421w0M28164a, viewOnAttachStateChangeListenerC8825b));
                                                                            }
                                                                            Unit unit5 = Unit.f64582a;
                                                                        } else if (C19981l.m26521c(c24252k2, C24245D.f81899k)) {
                                                                            C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                                                                            if (((Boolean) obj3).booleanValue()) {
                                                                                i22 = 8;
                                                                                viewOnAttachStateChangeListenerC8825b.m11502C(viewOnAttachStateChangeListenerC8825b.m11517o(viewOnAttachStateChangeListenerC8825b.m11500A(i47), 8));
                                                                            } else {
                                                                                i22 = 8;
                                                                            }
                                                                            m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i47), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, i22);
                                                                        } else {
                                                                            C24252K<List<C24266g>> c24252k8 = C24275p.f82001x;
                                                                            if (C19981l.m26521c(c24252k2, c24252k8)) {
                                                                                List list3 = (List) c24276q4.m30488g(c24252k8);
                                                                                List list4 = (List) C24277r.m30491a(c24276q2, c24252k8);
                                                                                if (list4 != null) {
                                                                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                                    int size = list3.size();
                                                                                    for (int i48 = 0; i48 < size; i48++) {
                                                                                        linkedHashSet.add(((C24266g) list3.get(i48)).f81962a);
                                                                                    }
                                                                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                                                                    int size2 = list4.size();
                                                                                    for (int i49 = 0; i49 < size2; i49++) {
                                                                                        linkedHashSet2.add(((C24266g) list4.get(i49)).f81962a);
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
                                                                                Unit unit6 = Unit.f64582a;
                                                                            } else {
                                                                                if (obj3 instanceof C24260a) {
                                                                                    C24260a c24260a = (C24260a) obj3;
                                                                                    Object objM30491a = C24277r.m30491a(c24276q2, c24252k2);
                                                                                    if (c24260a != objM30491a) {
                                                                                        if (objM30491a instanceof C24260a) {
                                                                                            C24260a c24260a2 = (C24260a) objM30491a;
                                                                                            if (C19981l.m26521c(c24260a.f81952a, c24260a2.f81952a)) {
                                                                                                T t9 = c24260a2.f81953b;
                                                                                                T t10 = c24260a.f81953b;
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
                                                                                Unit unit7 = Unit.f64582a;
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
                                                    c24276q5 = c24276q2;
                                                    i36 = i22;
                                                    i37 = i37;
                                                    i18 = i24;
                                                    arrayList5 = arrayList3;
                                                    length = length;
                                                    i32 = i32;
                                                    c1184k3 = c1184k3;
                                                }
                                            }
                                            C21421W0 c21421w0M28164a2 = C21425Y0.m28164a(i18, arrayList5);
                                            if (c21421w0M28164a2 != null) {
                                                z12 = false;
                                            } else {
                                                c21421w0M28164a2 = new C21421W0(i18, arrayList4);
                                                z12 = true;
                                            }
                                            arrayList4.add(c21421w0M28164a2);
                                            if (z12) {
                                                c24252k = C24245D.f81892d;
                                                zM26521c = C19981l.m26521c(c24252k2, c24252k);
                                                arrayList3 = arrayList5;
                                                c1184k2 = c24276q5.f82005a;
                                                if (zM26521c) {
                                                    C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.String");
                                                    str2 = (String) obj3;
                                                    if (c1184k2.m2070b(c24252k)) {
                                                        viewOnAttachStateChangeListenerC8825b.m11504F(i18, i36, str2);
                                                    }
                                                    Unit unit8 = Unit.f64582a;
                                                    c1184k3 = c1184k3;
                                                    length = length;
                                                    i32 = i32;
                                                    i22 = 8;
                                                } else if (C19981l.m26521c(c24252k2, C24245D.f81890b)) {
                                                    c1184k3 = c1184k3;
                                                    length = length;
                                                    i32 = i32;
                                                    i37 = i37;
                                                    i23 = i23;
                                                    i24 = i18;
                                                    c24276q2 = c24276q5;
                                                    i22 = 8;
                                                    m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                    m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                } else {
                                                    c1184k3 = c1184k3;
                                                    length = length;
                                                    i32 = i32;
                                                    i37 = i37;
                                                    i23 = i23;
                                                    i24 = i18;
                                                    c24276q2 = c24276q5;
                                                    i22 = 8;
                                                    m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                    m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                }
                                            } else {
                                                c24252k = C24245D.f81892d;
                                                zM26521c = C19981l.m26521c(c24252k2, c24252k);
                                                arrayList3 = arrayList5;
                                                c1184k2 = c24276q5.f82005a;
                                                if (zM26521c) {
                                                    C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.String");
                                                    str2 = (String) obj3;
                                                    if (c1184k2.m2070b(c24252k)) {
                                                        viewOnAttachStateChangeListenerC8825b.m11504F(i18, i36, str2);
                                                    }
                                                    Unit unit9 = Unit.f64582a;
                                                    c1184k3 = c1184k3;
                                                    length = length;
                                                    i32 = i32;
                                                    i22 = 8;
                                                } else if (C19981l.m26521c(c24252k2, C24245D.f81890b)) {
                                                    c1184k3 = c1184k3;
                                                    length = length;
                                                    i32 = i32;
                                                    i37 = i37;
                                                    i23 = i23;
                                                    i24 = i18;
                                                    c24276q2 = c24276q5;
                                                    i22 = 8;
                                                    m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                    m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                } else {
                                                    c1184k3 = c1184k3;
                                                    length = length;
                                                    i32 = i32;
                                                    i37 = i37;
                                                    i23 = i23;
                                                    i24 = i18;
                                                    c24276q2 = c24276q5;
                                                    i22 = 8;
                                                    m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 64, 8);
                                                    m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i24), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                                                }
                                            }
                                            j13 >>= i22;
                                            int i51 = i23;
                                            i40 = i21 + 1;
                                            length2 = i51;
                                            c24276q5 = c24276q2;
                                            i36 = i22;
                                            i37 = i37;
                                            i18 = i24;
                                            arrayList5 = arrayList3;
                                            length = length;
                                            i32 = i32;
                                            c1184k3 = c1184k3;
                                        } else {
                                            c1184k3 = c1184k3;
                                            arrayList3 = arrayList5;
                                            i21 = i40;
                                            length = length;
                                            i32 = i32;
                                            i22 = i36;
                                            i37 = i37;
                                            i23 = length2;
                                        }
                                        i24 = i18;
                                        c24276q2 = c24276q5;
                                        j13 >>= i22;
                                        int i52 = i23;
                                        i40 = i21 + 1;
                                        length2 = i52;
                                        c24276q5 = c24276q2;
                                        i36 = i22;
                                        i37 = i37;
                                        i18 = i24;
                                        arrayList5 = arrayList3;
                                        length = length;
                                        i32 = i32;
                                        c1184k3 = c1184k3;
                                    }
                                    i20 = length2;
                                    c1184k = c1184k3;
                                    arrayList2 = arrayList5;
                                    i15 = length;
                                    i16 = i32;
                                    i17 = i37;
                                    i19 = i18;
                                    c24276q = c24276q5;
                                    if (i39 != i36) {
                                        break;
                                    }
                                } else {
                                    i20 = length2;
                                    c1184k = c1184k3;
                                    arrayList2 = arrayList5;
                                    i15 = length;
                                    i16 = i32;
                                    i17 = i37;
                                    i19 = i18;
                                    c24276q = c24276q5;
                                }
                                if (i38 == i20) {
                                    break;
                                }
                                i38++;
                                c24276q5 = c24276q;
                                i37 = i17;
                                length2 = i20;
                                i18 = i19;
                                iArr3 = iArr2;
                                jArr3 = jArr2;
                                arrayList5 = arrayList2;
                                length = i15;
                                i32 = i16;
                                c1184k3 = c1184k;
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
                            c24276q = c24276q5;
                            z10 = false;
                        }
                        if (!z10) {
                            Iterator<Map.Entry<? extends C24252K<?>, ? extends Object>> it = c24276q.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z11 = false;
                                    break;
                                }
                                if (!c24284y.m30504k().f82005a.m2070b(it.next().getKey())) {
                                    z11 = true;
                                    break;
                                }
                            }
                            z10 = z11;
                        }
                        if (z10) {
                            i33 = 8;
                            m11491E(viewOnAttachStateChangeListenerC8825b, viewOnAttachStateChangeListenerC8825b.m11500A(i19), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 0, 8);
                        } else {
                            i33 = 8;
                        }
                    }
                    j11 >>= i33;
                    i35 = i13 + 1;
                    abstractC1216k2 = abstractC1216k;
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
            abstractC1216k2 = abstractC1216k;
            length = i11;
            i31 = i10;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList5 = arrayList;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m11507I(C20956E c20956e, C1176C c1176c) {
        C24276q c24276qMo27604u;
        C20956E c20956eM28199c;
        if (c20956e.mo27013b() && !this.f30560d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(c20956e)) {
            if (!c20956e.f68163i0.m27708d(8)) {
                c20956e = C21491v.m28199c(c20956e, j.f30596a);
            }
            if (c20956e == null || (c24276qMo27604u = c20956e.mo27604u()) == null) {
                return;
            }
            if (!c24276qMo27604u.f82007c && (c20956eM28199c = C21491v.m28199c(c20956e, i.f30595a)) != null) {
                c20956e = c20956eM28199c;
            }
            int i10 = c20956e.f68149b;
            if (c1176c.m2003b(i10)) {
                m11491E(this, m11500A(i10), C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 1, 8);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m11508J(C20956E c20956e) {
        if (c20956e.mo27013b() && !this.f30560d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(c20956e)) {
            int i10 = c20956e.f68149b;
            C24273n c24273nM2118b = this.f30549Q.m2118b(i10);
            C24273n c24273nM2118b2 = this.f30550T.m2118b(i10);
            if (c24273nM2118b == null && c24273nM2118b2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventM11517o = m11517o(i10, 4096);
            if (c24273nM2118b != null) {
                accessibilityEventM11517o.setScrollX((int) c24273nM2118b.f81972a.invoke().floatValue());
                accessibilityEventM11517o.setMaxScrollX((int) c24273nM2118b.f81973b.invoke().floatValue());
            }
            if (c24273nM2118b2 != null) {
                accessibilityEventM11517o.setScrollY((int) c24273nM2118b2.f81972a.invoke().floatValue());
                accessibilityEventM11517o.setMaxScrollY((int) c24273nM2118b2.f81973b.invoke().floatValue());
            }
            m11502C(accessibilityEventM11517o);
        }
    }

    /* JADX INFO: renamed from: K */
    public final boolean m11509K(C24284y c24284y, int i10, int i11, boolean z10) {
        String strM11496t;
        C24276q c24276q = c24284y.f82016d;
        C24252K<C24260a<InterfaceC21238q<Integer, Integer, Boolean, Boolean>>> c24252k = C24275p.f81987j;
        if (c24276q.f82005a.m2070b(c24252k) && C21491v.m28197a(c24284y)) {
            InterfaceC21238q interfaceC21238q = (InterfaceC21238q) ((C24260a) c24284y.f82016d.m30488g(c24252k)).f81953b;
            if (interfaceC21238q != null) {
                return ((Boolean) interfaceC21238q.invoke(Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
            }
        } else if ((i10 != i11 || i11 != this.f30553W) && (strM11496t = m11496t(c24284y)) != null) {
            if (i10 < 0 || i10 != i11 || i11 > strM11496t.length()) {
                i10 = -1;
            }
            this.f30553W = i10;
            boolean z11 = strM11496t.length() > 0;
            int i12 = c24284y.f82019g;
            m11502C(m11518p(m11500A(i12), z11 ? Integer.valueOf(this.f30553W) : null, z11 ? Integer.valueOf(this.f30553W) : null, z11 ? Integer.valueOf(strM11496t.length()) : null, strM11496t));
            m11505G(i12);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    public final Rect m11510M(float f10, float f11, float f12, float f13) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f10);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f11)) & 4294967295L;
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f30560d;
        long jM11484w = viewTreeObserverOnGlobalLayoutListenerC8824a.m11484w(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jM11484w2 = viewTreeObserverOnGlobalLayoutListenerC8824a.m11484w((((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32));
        int i10 = (int) (jM11484w >> 32);
        int i11 = (int) (jM11484w2 >> 32);
        int i12 = (int) (jM11484w & 4294967295L);
        int i13 = (int) (jM11484w2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.floor(Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX INFO: renamed from: Q */
    public final void m11511Q() {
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
        C21423X0 c21423x0M2118b;
        String str;
        C1176C c1176c = new C1176C((Object) null);
        C1176C c1176c2 = this.f30561d0;
        int[] iArr3 = c1176c2.f3656b;
        long[] jArr3 = c1176c2.f3655a;
        int length = jArr3.length - 2;
        C1175B<C21423X0> c1175b = this.f30572j0;
        char c12 = 7;
        long j15 = -9187201950435737472L;
        int i11 = 8;
        if (length >= 0) {
            int i12 = 0;
            j11 = 128;
            while (true) {
                long j16 = jArr3[i12];
                j12 = 255;
                if ((((~j16) << c12) & j16 & j15) != j15) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j16 & 255) < 128) {
                            c11 = c12;
                            int i15 = iArr3[(i12 << 3) + i14];
                            j14 = j15;
                            C24242A c24242aM2118b = m11521s().m2118b(i15);
                            C24284y c24284y = c24242aM2118b != null ? c24242aM2118b.f81866a : null;
                            if (c24284y == null) {
                                c1176c.m2003b(i15);
                                c21423x0M2118b = c1175b.m2118b(i15);
                                if (c21423x0M2118b != null) {
                                    str = (String) C24277r.m30491a(c21423x0M2118b.f69555a, C24245D.f81892d);
                                } else {
                                    str = null;
                                }
                                m11504F(i15, 32, str);
                            } else if (!c24284y.f82016d.f82005a.m2070b(C24245D.f81892d)) {
                                c1176c.m2003b(i15);
                                c21423x0M2118b = c1175b.m2118b(i15);
                                if (c21423x0M2118b != null) {
                                    str = (String) C24277r.m30491a(c21423x0M2118b.f69555a, C24245D.f81892d);
                                } else {
                                    str = null;
                                }
                                m11504F(i15, 32, str);
                            }
                        } else {
                            c11 = c12;
                            j14 = j15;
                        }
                        j16 >>= 8;
                        i14++;
                        c12 = c11;
                        j15 = j14;
                    }
                    c10 = c12;
                    j10 = j15;
                    if (i13 != 8) {
                        break;
                    }
                } else {
                    c10 = c12;
                    j10 = j15;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                c12 = c10;
                j15 = j10;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
        }
        int[] iArr4 = c1176c.f3656b;
        long[] jArr4 = c1176c.f3655a;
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
                            int i22 = c1176c2.f3657c;
                            int i23 = (i20 >>> 7) & i22;
                            i10 = i11;
                            int i24 = 0;
                            while (true) {
                                long[] jArr5 = c1176c2.f3655a;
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
                                    if (c1176c2.f3656b[iNumberOfTrailingZeros] == i19) {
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
                                c1176c2.m2007f(i27);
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
        c1175b.m1996c();
        AbstractC1216k<C24242A> abstractC1216kM11521s = m11521s();
        int[] iArr5 = abstractC1216kM11521s.f3650b;
        Object[] objArr = abstractC1216kM11521s.f3651c;
        long[] jArr6 = abstractC1216kM11521s.f3649a;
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
                            C24242A c24242a = (C24242A) objArr[i31];
                            C24276q c24276q = c24242a.f81866a.f82016d;
                            C24252K<String> c24252k = C24245D.f81892d;
                            boolean zM2070b = c24276q.f82005a.m2070b(c24252k);
                            C24284y c24284y2 = c24242a.f81866a;
                            if (zM2070b && c1176c2.m2003b(i32)) {
                                m11504F(i32, 16, (String) c24284y2.f82016d.m30488g(c24252k));
                            }
                            c1175b.m2002i(i32, new C21423X0(c24284y2, m11521s()));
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
        this.f30574k0 = new C21423X0(this.f30560d.getSemanticsOwner().m30456a(), m11521s());
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: b */
    public final C25282k mo3129b(View view) {
        return this.f30575l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m11512j(int i10, C25281j c25281j, String str, Bundle bundle) {
        C24284y c24284y;
        InterfaceC6991f0 interfaceC6991f0;
        C25659Q c25659qM28165b;
        RectF rectF;
        C24242A c24242aM2118b = m11521s().m2118b(i10);
        if (c24242aM2118b == null || (c24284y = c24242aM2118b.f81866a) == null) {
            return;
        }
        String strM11496t = m11496t(c24284y);
        boolean zM26521c = C19981l.m26521c(str, this.f30567g0);
        AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
        if (zM26521c) {
            int iM2112b = this.f30563e0.m2112b(i10);
            if (iM2112b != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iM2112b);
                return;
            }
            return;
        }
        if (C19981l.m26521c(str, this.f30569h0)) {
            int iM2112b2 = this.f30565f0.m2112b(i10);
            if (iM2112b2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iM2112b2);
                return;
            }
            return;
        }
        C24252K<C24260a<InterfaceC21233l<List<C25659Q>, Boolean>>> c24252k = C24275p.f81978a;
        C24276q c24276q = c24284y.f82016d;
        C1184K<C24252K<?>, Object> c1184k = c24276q.f82005a;
        boolean zM2070b = c1184k.m2070b(c24252k);
        AbstractC20995d0 abstractC20995d0 = null;
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f30560d;
        if (zM2070b && bundle != null && C19981l.m26521c(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i11 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i12 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i12 <= 0 || i11 < 0) {
                return;
            }
            if (i11 < (strM11496t != null ? strM11496t.length() : Log.LOG_LEVEL_OFF) && (c25659qM28165b = C21425Y0.m28165b(c24276q)) != null) {
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                while (i13 < i12) {
                    int i14 = i11 + i13;
                    if (i14 >= c25659qM28165b.f88231a.f88221a.f88265b.length()) {
                        arrayList.add(abstractC20995d0);
                        i11 = i11;
                        i12 = i12;
                    } else {
                        C6544d c6544dM31971b = c25659qM28165b.m31971b(i14);
                        AbstractC20995d0 abstractC20995d0M30498d = c24284y.m30498d();
                        long jMo26995I = 0;
                        if (abstractC20995d0M30498d != null) {
                            if (!abstractC20995d0M30498d.mo27548n1().f14548H) {
                                abstractC20995d0M30498d = abstractC20995d0;
                            }
                            if (abstractC20995d0M30498d != null) {
                                jMo26995I = abstractC20995d0M30498d.mo26995I(0L);
                            }
                        }
                        C6544d c6544dM8829k = c6544dM31971b.m8829k(jMo26995I);
                        C6544d c6544dM30501g = c24284y.m30501g();
                        C6544d c6544dM8825g = c6544dM8829k.m8827i(c6544dM30501g) ? c6544dM8829k.m8825g(c6544dM30501g) : abstractC20995d0;
                        if (c6544dM8825g != 0) {
                            long jM11484w = viewTreeObserverOnGlobalLayoutListenerC8824a.m11484w((((long) Float.floatToRawIntBits(c6544dM8825g.f22022b)) & 4294967295L) | (((long) Float.floatToRawIntBits(c6544dM8825g.f22021a)) << 32));
                            long jM11484w2 = viewTreeObserverOnGlobalLayoutListenerC8824a.m11484w((((long) Float.floatToRawIntBits(c6544dM8825g.f22024d)) & 4294967295L) | (((long) Float.floatToRawIntBits(c6544dM8825g.f22023c)) << 32));
                            int i15 = (int) (jM11484w >> 32);
                            int i16 = (int) (jM11484w2 >> 32);
                            int i17 = (int) (jM11484w & 4294967295L);
                            int i18 = (int) (jM11484w2 & 4294967295L);
                            rectF = new RectF(Math.min(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16)), Math.min(Float.intBitsToFloat(i17), Float.intBitsToFloat(i18)), Math.max(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16)), Math.max(Float.intBitsToFloat(i17), Float.intBitsToFloat(i18)));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i13++;
                    i12 = i12;
                    i11 = i11;
                    abstractC20995d0 = null;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
            return;
        }
        C24252K<String> c24252k2 = C24245D.f81914z;
        if (c1184k.m2070b(c24252k2) && bundle != null && C19981l.m26521c(str, "androidx.compose.ui.semantics.testTag")) {
            String str2 = (String) C24277r.m30491a(c24276q, c24252k2);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (C19981l.m26521c(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, c24284y.f82019g);
            return;
        }
        boolean zM26521c2 = C19981l.m26521c(str, "androidx.compose.ui.semantics.shapeType");
        C20956E c20956e = c24284y.f82015c;
        if (zM26521c2) {
            InterfaceC6991f0 interfaceC6991f1 = (InterfaceC6991f0) C24277r.m30491a(c24276q, C24245D.f81888P);
            if (interfaceC6991f1 != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                C6544d c6544dM11522u = m11522u(c24284y, rect, interfaceC6991f1);
                AbstractC6974U abstractC6974UMo4869a = interfaceC6991f1.mo4869a(c6544dM11522u.m8823e(), c20956e.f68152c0, viewTreeObserverOnGlobalLayoutListenerC8824a.getDensity());
                boolean z10 = abstractC6974UMo4869a instanceof AbstractC6974U.b;
                float f10 = c6544dM11522u.f22022b;
                float f11 = c6544dM11522u.f22021a;
                if (z10) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", m11492L(abstractC6974UMo4869a, f11, f10));
                    return;
                } else if (abstractC6974UMo4869a instanceof AbstractC6974U.c) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", m11492L(abstractC6974UMo4869a, f11, f10));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", m11493N(abstractC6974UMo4869a));
                    return;
                } else {
                    if (!(abstractC6974UMo4869a instanceof AbstractC6974U.a)) {
                        throw new C8537n();
                    }
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", m11494O(abstractC6974UMo4869a, f11, f10));
                    return;
                }
            }
            return;
        }
        if (C19981l.m26521c(str, "androidx.compose.ui.semantics.shapeRect")) {
            InterfaceC6991f0 interfaceC6991f2 = (InterfaceC6991f0) C24277r.m30491a(c24276q, C24245D.f81888P);
            if (interfaceC6991f2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                C6544d c6544dM11522u2 = m11522u(c24284y, rect2, interfaceC6991f2);
                Rect rectM11492L = m11492L(interfaceC6991f2.mo4869a(c6544dM11522u2.m8823e(), c20956e.f68152c0, viewTreeObserverOnGlobalLayoutListenerC8824a.getDensity()), c6544dM11522u2.f22021a, c6544dM11522u2.f22022b);
                if (rectM11492L != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectM11492L);
                    return;
                }
                return;
            }
            return;
        }
        if (C19981l.m26521c(str, "androidx.compose.ui.semantics.shapeCorners")) {
            InterfaceC6991f0 interfaceC6991f3 = (InterfaceC6991f0) C24277r.m30491a(c24276q, C24245D.f81888P);
            if (interfaceC6991f3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrM11493N = m11493N(interfaceC6991f3.mo4869a(m11522u(c24284y, rect3, interfaceC6991f3).m8823e(), c20956e.f68152c0, viewTreeObserverOnGlobalLayoutListenerC8824a.getDensity()));
                if (fArrM11493N != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrM11493N);
                    return;
                }
                return;
            }
            return;
        }
        if (!C19981l.m26521c(str, "androidx.compose.ui.semantics.shapeRegion") || (interfaceC6991f0 = (InterfaceC6991f0) C24277r.m30491a(c24276q, C24245D.f81888P)) == null) {
            return;
        }
        Rect rect4 = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect4);
        C6544d c6544dM11522u3 = m11522u(c24284y, rect4, interfaceC6991f0);
        Region regionM11494O = m11494O(interfaceC6991f0.mo4869a(c6544dM11522u3.m8823e(), c20956e.f68152c0, viewTreeObserverOnGlobalLayoutListenerC8824a.getDensity()), c6544dM11522u3.f22021a, c6544dM11522u3.f22022b);
        if (regionM11494O != null) {
            accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionM11494O);
        }
    }

    /* JADX INFO: renamed from: k */
    public final Rect m11513k(C24242A c24242a) {
        C4297k c4297k = c24242a.f81867b;
        return m11510M(c4297k.f14585a, c4297k.f14586b, c4297k.f14587c, c4297k.f14588d);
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
    
        if (p292Nj.C4075S.m6178b(r6, r2) == r3) goto L49;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00f3 -> B:50:0x00f6). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11514l(AbstractC18775c abstractC18775c) throws Throwable {
        C21485t c21485t;
        C1201b<C20956E> c1201b;
        C1176C c1176c;
        InterfaceC4684j aVar;
        C1176C c1176c2;
        InterfaceC4684j interfaceC4684j;
        char c10;
        int i10;
        int i11;
        long[] jArr;
        Object objMo6969a;
        if (abstractC18775c instanceof C21485t) {
            c21485t = (C21485t) abstractC18775c;
            int i12 = c21485t.f69722e;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c21485t.f69722e = i12 - Integer.MIN_VALUE;
            } else {
                c21485t = new C21485t(this, abstractC18775c);
            }
        } else {
            c21485t = new C21485t(this, abstractC18775c);
        }
        Object obj = c21485t.f69720c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c21485t.f69722e;
        C1201b<C20956E> c1201b2 = this.f30555Y;
        try {
            if (i13 == 0) {
                C8541r.m11034b(obj);
                c1176c = new C1176C((Object) null);
                C4677c c4677c = this.f30556Z;
                c4677c.getClass();
                aVar = new C4677c.a();
                c21485t.f69718a = c1176c;
                c21485t.f69719b = aVar;
                c21485t.f69722e = 1;
                objMo6969a = aVar.mo6969a(c21485t);
                if (objMo6969a == enumC18475a) {
                    InterfaceC4684j interfaceC4684j2 = aVar;
                    c1176c2 = c1176c;
                    obj = objMo6969a;
                    interfaceC4684j = interfaceC4684j2;
                    if (!((Boolean) obj).booleanValue()) {
                        c1201b2.clear();
                        return Unit.f64582a;
                    }
                    interfaceC4684j.next();
                    if (m11523v()) {
                        i10 = c1201b2.f3596c;
                        for (i11 = 0; i11 < i10; i11++) {
                            C20956E c20956e = (C20956E) c1201b2.f3595b[i11];
                            m11507I(c20956e, c1176c2);
                            m11508J(c20956e);
                        }
                        c1176c2.f3658d = 0;
                        jArr = c1176c2.f3655a;
                        if (jArr != C1195W.f3562a) {
                            C20236f0.m26742x(jArr, -9187201950435737472L);
                            long[] jArr2 = c1176c2.f3655a;
                            int i14 = c1176c2.f3657c;
                            int i15 = i14 >> 3;
                            long j10 = 255 << ((i14 & 7) << 3);
                            c1201b = c1201b2;
                            jArr2[i15] = ((~j10) & jArr2[i15]) | j10;
                        } else {
                            c1201b = c1201b2;
                        }
                        c1176c2.f3488e = C1195W.m2075a(c1176c2.f3657c) - c1176c2.f3658d;
                        if (!this.f30576l0) {
                            this.f30576l0 = true;
                            this.f30573k.post(this.f30578n0);
                        }
                    } else {
                        c1201b = c1201b2;
                    }
                    c1201b.clear();
                    this.f30549Q.m1996c();
                    this.f30550T.m1996c();
                    long j11 = this.f30568h;
                    c21485t.f69718a = c1176c2;
                    c21485t.f69719b = interfaceC4684j;
                    c10 = 2;
                    c21485t.f69722e = 2;
                }
                return enumC18475a;
            }
            if (i13 == 1) {
                interfaceC4684j = c21485t.f69719b;
                c1176c2 = c21485t.f69718a;
                C8541r.m11034b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    c1201b2.clear();
                    return Unit.f64582a;
                }
                interfaceC4684j.next();
                if (m11523v()) {
                    i10 = c1201b2.f3596c;
                    while (i11 < i10) {
                        C20956E c20956e2 = (C20956E) c1201b2.f3595b[i11];
                        m11507I(c20956e2, c1176c2);
                        m11508J(c20956e2);
                    }
                    c1176c2.f3658d = 0;
                    jArr = c1176c2.f3655a;
                    if (jArr != C1195W.f3562a) {
                        try {
                            C20236f0.m26742x(jArr, -9187201950435737472L);
                            long[] jArr3 = c1176c2.f3655a;
                            int i16 = c1176c2.f3657c;
                            int i17 = i16 >> 3;
                            long j12 = 255 << ((i16 & 7) << 3);
                            c1201b = c1201b2;
                            jArr3[i17] = ((~j12) & jArr3[i17]) | j12;
                        } catch (Throwable th2) {
                            th = th2;
                            c1201b.clear();
                            throw th;
                        }
                    } else {
                        c1201b = c1201b2;
                    }
                    c1176c2.f3488e = C1195W.m2075a(c1176c2.f3657c) - c1176c2.f3658d;
                    if (!this.f30576l0) {
                        this.f30576l0 = true;
                        this.f30573k.post(this.f30578n0);
                    }
                } else {
                    c1201b = c1201b2;
                }
                c1201b.clear();
                this.f30549Q.m1996c();
                this.f30550T.m1996c();
                long j13 = this.f30568h;
                c21485t.f69718a = c1176c2;
                c21485t.f69719b = interfaceC4684j;
                c10 = 2;
                c21485t.f69722e = 2;
            } else {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4684j = c21485t.f69719b;
                c1176c2 = c21485t.f69718a;
                C8541r.m11034b(obj);
                c10 = 2;
                c1201b = c1201b2;
            }
            c1176c = c1176c2;
            c1201b2 = c1201b;
            aVar = interfaceC4684j;
            c21485t.f69718a = c1176c;
            c21485t.f69719b = aVar;
            c21485t.f69722e = 1;
            objMo6969a = aVar.mo6969a(c21485t);
            if (objMo6969a == enumC18475a) {
                InterfaceC4684j interfaceC4684j3 = aVar;
                c1176c2 = c1176c;
                obj = objMo6969a;
                interfaceC4684j = interfaceC4684j3;
                if (!((Boolean) obj).booleanValue()) {
                    c1201b2.clear();
                    return Unit.f64582a;
                }
                interfaceC4684j.next();
                if (m11523v()) {
                    i10 = c1201b2.f3596c;
                    while (i11 < i10) {
                        C20956E c20956e3 = (C20956E) c1201b2.f3595b[i11];
                        m11507I(c20956e3, c1176c2);
                        m11508J(c20956e3);
                    }
                    c1176c2.f3658d = 0;
                    jArr = c1176c2.f3655a;
                    if (jArr != C1195W.f3562a) {
                        C20236f0.m26742x(jArr, -9187201950435737472L);
                        long[] jArr4 = c1176c2.f3655a;
                        int i18 = c1176c2.f3657c;
                        int i19 = i18 >> 3;
                        long j14 = 255 << ((i18 & 7) << 3);
                        c1201b = c1201b2;
                        jArr4[i19] = ((~j14) & jArr4[i19]) | j14;
                    } else {
                        c1201b = c1201b2;
                    }
                    c1176c2.f3488e = C1195W.m2075a(c1176c2.f3657c) - c1176c2.f3658d;
                    if (!this.f30576l0) {
                        this.f30576l0 = true;
                        this.f30573k.post(this.f30578n0);
                    }
                } else {
                    c1201b = c1201b2;
                }
                c1201b.clear();
                this.f30549Q.m1996c();
                this.f30550T.m1996c();
                long j15 = this.f30568h;
                c21485t.f69718a = c1176c2;
                c21485t.f69719b = interfaceC4684j;
                c10 = 2;
                c21485t.f69722e = 2;
            }
            return enumC18475a;
        } catch (Throwable th3) {
            th = th3;
            c1201b = c1201b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX INFO: renamed from: m */
    public final boolean m11515m(int i10, long j10, boolean z10) {
        C24252K<C24273n> c24252k;
        int i11;
        C24273n c24273n;
        if (!C19981l.m26521c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        AbstractC1216k<C24242A> abstractC1216kM11521s = m11521s();
        if (C6543c.m8812b(j10, 9205357640488583168L) || (((9223372034707292159L & j10) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z10) {
            c24252k = C24245D.f81910v;
        } else {
            if (z10) {
                throw new C8537n();
            }
            c24252k = C24245D.f81909u;
        }
        Object[] objArr = abstractC1216kM11521s.f3651c;
        long[] jArr = abstractC1216kM11521s.f3649a;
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
                        C24242A c24242a = (C24242A) objArr[(i12 << 3) + i15];
                        C4297k c4297k = c24242a.f81867b;
                        float f10 = c4297k.f14585a;
                        i11 = i13;
                        float f11 = c4297k.f14586b;
                        float f12 = c4297k.f14587c;
                        float f13 = c4297k.f14588d;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                        if (((fIntBitsToFloat2 < f13) & (fIntBitsToFloat >= f10) & (fIntBitsToFloat < f12) & (fIntBitsToFloat2 >= f11)) && (c24273n = (C24273n) C24277r.m30491a(c24242a.f81866a.f82016d, c24252k)) != null) {
                            InterfaceC21222a<Float> interfaceC21222a = c24273n.f81972a;
                            if (i10 < 0) {
                                if (interfaceC21222a.invoke().floatValue() > 0.0f) {
                                    z11 = true;
                                }
                            } else if (interfaceC21222a.invoke().floatValue() < c24273n.f81973b.invoke().floatValue()) {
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

    /* JADX INFO: renamed from: n */
    public final void m11516n() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m11523v()) {
                m11501B(this.f30560d.getSemanticsOwner().m30456a(), this.f30574k0);
            }
            Unit unit = Unit.f64582a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                m11506H(m11521s());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    m11511Q();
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

    /* JADX INFO: renamed from: o */
    public final AccessibilityEvent m11517o(int i10, int i11) {
        C24242A c24242aM2118b;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f30560d;
        accessibilityEventObtain.setPackageName(viewTreeObserverOnGlobalLayoutListenerC8824a.getContext().getPackageName());
        accessibilityEventObtain.setSource(viewTreeObserverOnGlobalLayoutListenerC8824a, i10);
        if (m11523v() && (c24242aM2118b = m11521s().m2118b(i10)) != null) {
            C24284y c24284y = c24242aM2118b.f81866a;
            accessibilityEventObtain.setPassword(c24284y.f82016d.f82005a.m2070b(C24245D.f81883K));
            boolean zM26521c = C19981l.m26521c(C24277r.m30491a(c24284y.f82016d, C24245D.f81902n), Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                C25273b.m31329a(accessibilityEventObtain, zM26521c);
            }
        }
        return accessibilityEventObtain;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z10) {
        this.f30571j = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        this.f30571j = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.f30566g;
        if (accessibilityManager.isEnabled()) {
            this.f30571j = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f30573k.removeCallbacks(this.f30578n0);
        AccessibilityManager accessibilityManager = this.f30566g;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    /* JADX INFO: renamed from: p */
    public final AccessibilityEvent m11518p(int i10, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventM11517o = m11517o(i10, C16311C.ROLE_FLAG_EASY_TO_READ);
        if (num != null) {
            accessibilityEventM11517o.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventM11517o.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventM11517o.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventM11517o.getText().add(charSequence);
        }
        return accessibilityEventM11517o;
    }

    /* JADX INFO: renamed from: q */
    public final int m11519q(C24284y c24284y) {
        C24276q c24276q = c24284y.f82016d;
        C24252K<List<String>> c24252k = C24245D.f81889a;
        if (!c24276q.f82005a.m2070b(C24245D.f81889a)) {
            C24252K<C25664W> c24252k2 = C24245D.f81879G;
            C24276q c24276q2 = c24284y.f82016d;
            if (c24276q2.f82005a.m2070b(c24252k2)) {
                return (int) (((C25664W) c24276q2.m30488g(c24252k2)).f88247a & 4294967295L);
            }
        }
        return this.f30553W;
    }

    /* JADX INFO: renamed from: r */
    public final int m11520r(C24284y c24284y) {
        C24276q c24276q = c24284y.f82016d;
        C24252K<List<String>> c24252k = C24245D.f81889a;
        if (!c24276q.f82005a.m2070b(C24245D.f81889a)) {
            C24252K<C25664W> c24252k2 = C24245D.f81879G;
            C24276q c24276q2 = c24284y.f82016d;
            if (c24276q2.f82005a.m2070b(c24252k2)) {
                return (int) (((C25664W) c24276q2.m30488g(c24252k2)).f88247a >> 32);
            }
        }
        return this.f30553W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public final AbstractC1216k<C24242A> m11521s() {
        if (this.f30557a0) {
            this.f30557a0 = false;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f30560d;
            this.f30559c0 = C24244C.m30457a(viewTreeObserverOnGlobalLayoutListenerC8824a.getSemanticsOwner(), e.f30590a);
            if (m11523v()) {
                C1175B c1175b = this.f30559c0;
                Resources resources = viewTreeObserverOnGlobalLayoutListenerC8824a.getContext().getResources();
                C1231z c1231z = this.f30563e0;
                c1231z.m2142c();
                C1231z c1231z2 = this.f30565f0;
                c1231z2.m2142c();
                C24242A c24242a = (C24242A) c1175b.m2118b(-1);
                C24284y c24284y = c24242a != null ? c24242a.f81866a : null;
                C19981l.m26522d(c24284y);
                ArrayList arrayListM30480b = C24257P.m30480b(c24284y, new C7937t(c1175b, 1), new C21497x(resources), C0354c.m568l(c24284y));
                int iM14389s = C10076o.m14389s(arrayListM30480b);
                int i10 = 1;
                if (1 <= iM14389s) {
                    while (true) {
                        int i11 = ((C24284y) arrayListM30480b.get(i10 - 1)).f82019g;
                        int i12 = ((C24284y) arrayListM30480b.get(i10)).f82019g;
                        c1231z.m2145f(i11, i12);
                        c1231z2.m2145f(i12, i11);
                        if (i10 == iM14389s) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return this.f30559c0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073 A[LOOP:0: B:4:0x0014->B:36:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0076 A[EDGE_INSN: B:49:0x0076->B:37:0x0076 BREAK  A[LOOP:0: B:4:0x0014->B:36:0x0073], SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    public final C6544d m11522u(C24284y c24284y, Rect rect, InterfaceC6991f0 interfaceC6991f0) {
        InterfaceC4280i.c cVarMo6438g;
        f fVar = new f(interfaceC6991f0);
        C20956E c20956e = c24284y.f82015c;
        InterfaceC4280i.c cVar = c20956e.f68163i0.f68354f;
        Object obj = null;
        if ((cVar.f14552d & 8) != 0) {
            loop0: while (cVar != null) {
                if ((cVar.f14551c & 8) == 0) {
                    if ((cVar.f14552d & 8) != 0) {
                        break;
                        break;
                    }
                    cVar = cVar.f14554f;
                } else {
                    InterfaceC4280i.c cVarM27765b = cVar;
                    C0212c c0212c = null;
                    while (cVarM27765b != null) {
                        if (cVarM27765b instanceof InterfaceC20961G0) {
                            ((InterfaceC20961G0) cVarM27765b).mo4787I0(fVar);
                            if (fVar.f30591a) {
                                obj = cVarM27765b;
                                break loop0;
                            }
                        } else if ((cVarM27765b.f14551c & 8) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                            int i10 = 0;
                            for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                if ((cVar2.f14551c & 8) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVarM27765b = cVar2;
                                    } else {
                                        if (c0212c == null) {
                                            c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                        }
                                        if (cVarM27765b != null) {
                                            c0212c.m403e(cVarM27765b);
                                            cVarM27765b = null;
                                        }
                                        c0212c.m403e(cVar2);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        cVarM27765b = C21008k.m27765b(c0212c);
                    }
                    if ((cVar.f14552d & 8) != 0) {
                        break;
                    }
                    cVar = cVar.f14554f;
                }
            }
        }
        InterfaceC20961G0 interfaceC20961G0 = (InterfaceC20961G0) obj;
        if (interfaceC20961G0 == null || (cVarMo6438g = interfaceC20961G0.mo6438g()) == null || !cVarMo6438g.f14548H) {
            return C1710a.m2893g(c20956e.f68163i0.f68352d, false);
        }
        AbstractC20995d0 abstractC20995d0M27769f = C21008k.m27769f(interfaceC20961G0);
        C6544d c6544dMo26996N = C1710a.m2899m(abstractC20995d0M27769f).mo26996N(abstractC20995d0M27769f, true);
        Rect rectM11510M = m11510M(c6544dMo26996N.f22021a, c6544dMo26996N.f22022b, c6544dMo26996N.f22023c, c6544dMo26996N.f22024d);
        float f10 = rectM11510M.left - rect.left;
        float f11 = rectM11510M.top - rect.top;
        return new C6544d(f10, f11, rectM11510M.width() + f10, rectM11510M.height() + f11);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11523v() {
        AccessibilityManager accessibilityManager = this.f30566g;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<? extends AccessibilityServiceInfo> list = this.f30571j;
        List<? extends AccessibilityServiceInfo> list2 = list;
        if (list == null) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.f30571j = enabledAccessibilityServiceList;
            list2 = enabledAccessibilityServiceList;
        }
        return !list2.isEmpty();
    }

    /* JADX INFO: renamed from: w */
    public final void m11524w(C20956E c20956e) {
        if (this.f30555Y.add(c20956e)) {
            this.f30556Z.mo6950e(Unit.f64582a);
        }
    }
}
