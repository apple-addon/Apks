package p985z1;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.SegmentFinder;
import android.text.TextPaint;
import android.text.TextUtils;
import com.apple.android.music.library3.librarypin.C13019q;
import java.util.List;
import p002A1.C0016C;
import p002A1.C0017D;
import p002A1.C0018E;
import p002A1.C0019F;
import p002A1.C0020a;
import p002A1.C0022c;
import p002A1.C0023d;
import p002A1.C0034o;
import p023B1.C0216a;
import p023B1.C0217b;
import p023B1.C0220e;
import p023B1.InterfaceC0218c;
import p152H1.C1866b;
import p152H1.C1868d;
import p152H1.C1871g;
import p214K1.C3077i;
import p214K1.EnumC3075g;
import p292Nj.C4130u0;
import p295O1.C4287a;
import p419U0.C6544d;
import p438V0.AbstractC7014v;
import p438V0.C6984c;
import p438V0.C6989e0;
import p438V0.InterfaceC7016x;
import p478X0.AbstractC7569f;

/* JADX INFO: renamed from: z1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25670b {

    /* JADX INFO: renamed from: a */
    public final C1868d f88255a;

    /* JADX INFO: renamed from: b */
    public final int f88256b;

    /* JADX INFO: renamed from: c */
    public final long f88257c;

    /* JADX INFO: renamed from: d */
    public final C0017D f88258d;

    /* JADX INFO: renamed from: e */
    public final CharSequence f88259e;

    /* JADX INFO: renamed from: f */
    public final Object f88260f;

    /* JADX INFO: renamed from: z1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f88261a;

        static {
            int[] iArr = new int[EnumC3075g.values().length];
            try {
                iArr[EnumC3075g.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3075g.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f88261a = iArr;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r1v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v7 ??, new type: H1.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v7 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v9 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v9 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v8 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public C25670b(p152H1.C1868d r22, int r23, int r24, long r25) {
        /*
            Method dump skipped, instruction units count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p985z1.C25670b.<init>(H1.d, int, int, long):void");
    }

    /* JADX INFO: renamed from: a */
    public final C0017D m32000a(int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence) {
        C25644B c25644b;
        float fM32008i = m32008i();
        C1868d c1868d = this.f88255a;
        C1866b.a aVar = C1866b.f6019a;
        C25646D c25646d = c1868d.f6022b.f88251c;
        return new C0017D(charSequence, fM32008i, c1868d.f6027g, i10, truncateAt, c1868d.f6032l, (c25646d == null || (c25644b = c25646d.f88155b) == null) ? false : c25644b.f88151a, i12, i14, i15, i16, i13, i11, c1868d.f6029i);
    }

    /* JADX INFO: renamed from: b */
    public final EnumC3075g m32001b(int i10) {
        return this.f88258d.f84f.isRtlCharAt(i10) ? EnumC3075g.Rtl : EnumC3075g.Ltr;
    }

    /* JADX INFO: renamed from: c */
    public final float m32002c() {
        return this.f88258d.m61d(0);
    }

    /* JADX INFO: renamed from: d */
    public final float m32003d() {
        return this.f88258d.m58a();
    }

    /* JADX INFO: renamed from: e */
    public final float m32004e(int i10, boolean z10) {
        C0017D c0017d = this.f88258d;
        return z10 ? c0017d.m65h(i10, false) : c0017d.m66i(i10, false);
    }

    /* JADX INFO: renamed from: f */
    public final float m32005f() {
        C0017D c0017d = this.f88258d;
        return c0017d.m61d(c0017d.f85g - 1);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<U0.d>] */
    /* JADX INFO: renamed from: g */
    public final List<C6544d> m32006g() {
        return this.f88260f;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Type inference failed for: r10v23, types: [A1.e] */
    /* JADX INFO: renamed from: h */
    public final long m32007h(C6544d c6544d, int i10, InterfaceC25657O interfaceC25657O) {
        int i11;
        int[] rangeForRect;
        SegmentFinder segmentFinderM72a;
        RectF rectFM16769q = C13019q.m16769q(c6544d);
        boolean z10 = i10 != 0 && i10 == 1;
        final C25668a c25668a = new C25668a(interfaceC25657O);
        int i12 = Build.VERSION.SDK_INT;
        C0017D c0017d = this.f88258d;
        TextPaint textPaint = c0017d.f79a;
        Layout layout = c0017d.f84f;
        if (i12 >= 34) {
            if (z10) {
                segmentFinderM72a = new C0216a(new C0220e(layout.getText(), c0017d.m67j()));
            } else {
                C0023d.m83c();
                segmentFinderM72a = C0020a.m72a(C0022c.m79d(layout.getText(), textPaint));
            }
            rangeForRect = layout.getRangeForRect(rectFM16769q, segmentFinderM72a, new Layout.TextInclusionStrategy() { // from class: A1.e
                @Override // android.text.Layout.TextInclusionStrategy
                public final boolean isSegmentInside(RectF rectF, RectF rectF2) {
                    return ((Boolean) c25668a.invoke(rectF, rectF2)).booleanValue();
                }
            });
        } else {
            C0034o c0034oM60c = c0017d.m60c();
            InterfaceC0218c c0220e = z10 ? new C0220e(layout.getText(), c0017d.m67j()) : new C0217b(layout.getText(), textPaint);
            int lineForVertical = layout.getLineForVertical((int) rectFM16769q.top);
            if (rectFM16769q.top <= c0017d.m62e(lineForVertical) || (lineForVertical = lineForVertical + 1) < c0017d.f85g) {
                int i13 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFM16769q.bottom);
                if (lineForVertical2 != 0 || rectFM16769q.bottom >= c0017d.m64g(0)) {
                    int iM69b = C0018E.m69b(c0017d, layout, c0034oM60c, i13, rectFM16769q, c0220e, c25668a, true);
                    while (true) {
                        i11 = i13;
                        if (iM69b != -1 || i11 >= lineForVertical2) {
                            break;
                        }
                        i13 = i11 + 1;
                        iM69b = C0018E.m69b(c0017d, layout, c0034oM60c, i13, rectFM16769q, c0220e, c25668a, true);
                    }
                    if (iM69b == -1) {
                        rangeForRect = null;
                    } else {
                        int i14 = lineForVertical2;
                        int iM69b2 = C0018E.m69b(c0017d, layout, c0034oM60c, i14, rectFM16769q, c0220e, c25668a, false);
                        while (iM69b2 == -1 && i11 < i14) {
                            i14--;
                            iM69b2 = C0018E.m69b(c0017d, layout, c0034oM60c, i14, rectFM16769q, c0220e, c25668a, false);
                        }
                        if (iM69b2 == -1) {
                            rangeForRect = null;
                        } else {
                            rangeForRect = new int[]{c0220e.mo425b(iM69b + 1), c0220e.mo426c(iM69b2 - 1)};
                        }
                    }
                } else {
                    rangeForRect = null;
                }
            } else {
                rangeForRect = null;
            }
        }
        return rangeForRect == null ? C25664W.f88245b : C4130u0.m6260d(rangeForRect[0], rangeForRect[1]);
    }

    /* JADX INFO: renamed from: i */
    public final float m32008i() {
        return C4287a.m6453h(this.f88257c);
    }

    /* JADX INFO: renamed from: j */
    public final void m32009j(InterfaceC7016x interfaceC7016x) {
        Canvas canvasM9427b = C6984c.m9427b(interfaceC7016x);
        C0017D c0017d = this.f88258d;
        if (c0017d.f82d) {
            canvasM9427b.save();
            canvasM9427b.clipRect(0.0f, 0.0f, m32008i(), m32003d());
        }
        if (canvasM9427b.getClipBounds(c0017d.f94p)) {
            int i10 = c0017d.f86h;
            if (i10 != 0) {
                canvasM9427b.translate(0.0f, i10);
            }
            ThreadLocal<C0016C> threadLocal = C0019F.f96a;
            C0016C c0016c = threadLocal.get();
            if (c0016c == null) {
                c0016c = new C0016C();
                threadLocal.set(c0016c);
            }
            C0016C c0016c2 = c0016c;
            c0016c2.f78a = canvasM9427b;
            try {
                c0017d.f84f.draw(c0016c2);
                c0016c2.f78a = null;
                if (i10 != 0) {
                    canvasM9427b.translate(0.0f, (-1) * i10);
                }
            } catch (Throwable th2) {
                c0016c2.f78a = null;
                throw th2;
            }
        }
        if (c0017d.f82d) {
            canvasM9427b.restore();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m32010k(InterfaceC7016x interfaceC7016x, long j10, C6989e0 c6989e0, C3077i c3077i, AbstractC7569f abstractC7569f) {
        C1871g c1871g = this.f88255a.f6027g;
        int i10 = c1871g.f6037c;
        c1871g.m3113d(j10);
        c1871g.m3115f(c6989e0);
        c1871g.m3116g(c3077i);
        c1871g.m3114e(abstractC7569f);
        c1871g.m3111b(3);
        m32009j(interfaceC7016x);
        c1871g.m3111b(i10);
    }

    /* JADX INFO: renamed from: l */
    public final void m32011l(InterfaceC7016x interfaceC7016x, AbstractC7014v abstractC7014v, float f10, C6989e0 c6989e0, C3077i c3077i, AbstractC7569f abstractC7569f) {
        C1871g c1871g = this.f88255a.f6027g;
        int i10 = c1871g.f6037c;
        float fM32008i = m32008i();
        c1871g.m3112c(abstractC7014v, (((long) Float.floatToRawIntBits(m32003d())) & 4294967295L) | (Float.floatToRawIntBits(fM32008i) << 32), f10);
        c1871g.m3115f(c6989e0);
        c1871g.m3116g(c3077i);
        c1871g.m3114e(abstractC7569f);
        c1871g.m3111b(3);
        m32009j(interfaceC7016x);
        c1871g.m3111b(i10);
    }
}
