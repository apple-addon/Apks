package androidx.paging;

import ai.C8537n;
import ai.C8541r;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p402T4.C6328k0;
import p402T4.C6332m0;
import p402T4.EnumC6285D;
import p402T4.EnumC6356y0;
import p902ui.C23535f;

/* JADX INFO: renamed from: androidx.paging.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9323i0<R, T extends R> {

    /* JADX INFO: renamed from: a */
    public final EnumC6356y0 f33261a;

    /* JADX INFO: renamed from: b */
    public final C6332m0 f33262b;

    /* JADX INFO: renamed from: d */
    public boolean f33264d;

    /* JADX INFO: renamed from: e */
    public boolean f33265e;

    /* JADX INFO: renamed from: g */
    public C9346y f33267g;

    /* JADX INFO: renamed from: h */
    public int f33268h;

    /* JADX INFO: renamed from: i */
    public int f33269i;

    /* JADX INFO: renamed from: j */
    public boolean f33270j;

    /* JADX INFO: renamed from: k */
    public boolean f33271k;

    /* JADX INFO: renamed from: c */
    public final ArrayList f33263c = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final C9280B f33266f = new C9280B();

    /* JADX INFO: renamed from: androidx.paging.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33272a;

        static {
            int[] iArr = new int[EnumC6356y0.values().length];
            try {
                iArr[EnumC6356y0.FULLY_COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6356y0.SOURCE_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33272a = iArr;
        }
    }

    public C9323i0(EnumC6356y0 enumC6356y0, C6332m0 c6332m0) {
        this.f33261a = enumC6356y0;
        this.f33262b = c6332m0;
    }

    /* JADX INFO: renamed from: d */
    public static C9333n0 m13208d(C9333n0 c9333n0) {
        List<T> list = c9333n0.f33327b;
        List listM14390t = C10076o.m14390t(C10083v.m14446b0(list), C10083v.m14456l0(list));
        List<Integer> list2 = c9333n0.f33329d;
        return new C9333n0(c9333n0.f33326a, listM14390t, c9333n0.f33328c, C10076o.m14390t(Integer.valueOf(list2 != null ? ((Number) C10083v.m14446b0(list2)).intValue() : 0), Integer.valueOf(list2 != null ? ((Number) C10083v.m14456l0(list2)).intValue() : C10076o.m14389s(list))));
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:62:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r13 == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011d, code lost:
    
        if (r13 == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0131, code lost:
    
        if (r13 == r1) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.paging.C$c] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m13209a(AbstractC9281C abstractC9281C, AbstractC18775c abstractC18775c) {
        C6328k0 c6328k0;
        AbstractC9345x abstractC9345x;
        Object obj;
        ?? r13;
        AbstractC9281C abstractC9281C2;
        Object obj2;
        if (abstractC18775c instanceof C6328k0) {
            c6328k0 = (C6328k0) abstractC18775c;
            int i10 = c6328k0.f21269d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6328k0.f21269d = i10 - Integer.MIN_VALUE;
            } else {
                c6328k0 = new C6328k0(this, abstractC18775c);
            }
        } else {
            c6328k0 = new C6328k0(this, abstractC18775c);
        }
        Object obj3 = c6328k0.f21267b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6328k0.f21269d;
        if (i11 == 0) {
            C8541r.m11034b(obj3);
            if (abstractC9281C instanceof AbstractC9281C.b) {
                c6328k0.f21266a = this;
                c6328k0.f21269d = 1;
                Object objM13210b = m13210b((AbstractC9281C.b) abstractC9281C, c6328k0);
                obj = objM13210b;
            } else {
                boolean z10 = abstractC9281C instanceof AbstractC9281C.a;
                C9280B c9280b = this.f33266f;
                if (z10) {
                    AbstractC9281C.a event = (AbstractC9281C.a) abstractC9281C;
                    C19981l.m26525g(event, "event");
                    AbstractC9345x.c cVar = AbstractC9345x.c.f33377c;
                    EnumC6285D enumC6285D = event.f32946a;
                    c9280b.m13121b(enumC6285D, cVar);
                    EnumC6285D enumC6285D2 = EnumC6285D.PREPEND;
                    int i12 = event.f32949d;
                    if (enumC6285D == enumC6285D2) {
                        this.f33268h = i12;
                        this.f33271k = false;
                    } else if (enumC6285D == EnumC6285D.APPEND) {
                        this.f33269i = i12;
                        this.f33270j = false;
                    }
                    ArrayList arrayList = this.f33263c;
                    if (arrayList.isEmpty()) {
                        if (enumC6285D == enumC6285D2) {
                            this.f33265e = false;
                        } else {
                            this.f33264d = false;
                        }
                    }
                    C10080s.m14407K(arrayList, new C9325j0(new C23535f(event.f32947b, event.f32948c, 1)));
                    abstractC9281C2 = event;
                } else if (abstractC9281C instanceof AbstractC9281C.c) {
                    ?? M13210b = (AbstractC9281C.c) abstractC9281C;
                    c6328k0.f21266a = this;
                    c6328k0.f21269d = 2;
                    C9346y c9346y = this.f33267g;
                    boolean zEquals = c9280b.m13123d().equals(M13210b.f32958a);
                    C9346y c9346y2 = M13210b.f32959b;
                    if (!zEquals || !C19981l.m26521c(c9346y, c9346y2)) {
                        C9346y c9346y3 = M13210b.f32958a;
                        c9280b.m13122c(c9346y3);
                        this.f33267g = c9346y2;
                        C10085x c10085x = C10085x.f36819a;
                        if (c9346y2 != null) {
                            AbstractC9345x abstractC9345x2 = c9346y2.f33380b;
                            if (abstractC9345x2.f33374a) {
                                if (!C19981l.m26521c(c9346y != null ? c9346y.f33380b : null, abstractC9345x2)) {
                                    AbstractC9281C.b<Object> bVar = AbstractC9281C.b.f32951g;
                                    M13210b = m13210b(new AbstractC9281C.b(EnumC6285D.PREPEND, c10085x, this.f33268h, -1, c9346y3, c9346y2), c6328k0);
                                } else if (c9346y2 != null) {
                                    abstractC9345x = c9346y2.f33381c;
                                    if (abstractC9345x.f33374a) {
                                        if (!C19981l.m26521c(c9346y != null ? c9346y.f33381c : null, abstractC9345x)) {
                                            AbstractC9281C.b<Object> bVar2 = AbstractC9281C.b.f32951g;
                                            M13210b = m13210b(new AbstractC9281C.b(EnumC6285D.APPEND, c10085x, -1, this.f33269i, c9346y3, c9346y2), c6328k0);
                                        }
                                    }
                                }
                            } else if (c9346y2 != null) {
                                abstractC9345x = c9346y2.f33381c;
                                if (abstractC9345x.f33374a) {
                                    if (!C19981l.m26521c(c9346y != null ? c9346y.f33381c : null, abstractC9345x)) {
                                        AbstractC9281C.b<Object> bVar3 = AbstractC9281C.b.f32951g;
                                        M13210b = m13210b(new AbstractC9281C.b(EnumC6285D.APPEND, c10085x, -1, this.f33269i, c9346y3, c9346y2), c6328k0);
                                    }
                                }
                            }
                        } else if (c9346y2 != null) {
                            abstractC9345x = c9346y2.f33381c;
                            if (abstractC9345x.f33374a) {
                                if (!C19981l.m26521c(c9346y != null ? c9346y.f33381c : null, abstractC9345x)) {
                                    AbstractC9281C.b<Object> bVar4 = AbstractC9281C.b.f32951g;
                                    M13210b = m13210b(new AbstractC9281C.b(EnumC6285D.APPEND, c10085x, -1, this.f33269i, c9346y3, c9346y2), c6328k0);
                                }
                            }
                        }
                    }
                    ?? r14 = M13210b;
                    r13 = r14;
                } else {
                    if (!(abstractC9281C instanceof AbstractC9281C.d)) {
                        throw new C8537n();
                    }
                    c6328k0.f21266a = this;
                    c6328k0.f21269d = 3;
                    Object objM13211c = m13211c((AbstractC9281C.d) abstractC9281C, c6328k0);
                    obj2 = objM13211c;
                }
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c6328k0.f21266a;
            C8541r.m11034b(obj3);
            obj = obj3;
            abstractC9281C2 = (AbstractC9281C) obj;
        } else if (i11 == 2) {
            this = c6328k0.f21266a;
            C8541r.m11034b(obj3);
            r13 = obj3;
            abstractC9281C2 = (AbstractC9281C) r13;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c6328k0.f21266a;
            C8541r.m11034b(obj3);
            obj2 = obj3;
            abstractC9281C2 = (AbstractC9281C) obj2;
        }
        boolean z11 = this.f33264d;
        ArrayList arrayList2 = this.f33263c;
        if (z11 && !arrayList2.isEmpty()) {
            throw new IllegalStateException("deferred endTerm, page stash should be empty");
        }
        if (!this.f33265e || arrayList2.isEmpty()) {
            return abstractC9281C2;
        }
        throw new IllegalStateException("deferred startTerm, page stash should be empty");
    }

    /* JADX WARN: Code duplicated, block: B:170:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:173:0x042b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x042b -> B:174:0x0431). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x05ff -> B:17:0x00ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:251:0x06d5 -> B:252:0x06d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m13210b(androidx.paging.AbstractC9281C.b r25, gi.AbstractC18775c r26) {
        /*
            Method dump skipped, instruction units count: 1964
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.C9323i0.m13210b(androidx.paging.C$b, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0079 -> B:21:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m13211c(androidx.paging.AbstractC9281C.d r11, gi.AbstractC18775c r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof androidx.paging.C9329l0
            if (r0 == 0) goto L13
            r0 = r12
            androidx.paging.l0 r0 = (androidx.paging.C9329l0) r0
            int r1 = r0.f33311j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33311j = r1
            goto L18
        L13:
            androidx.paging.l0 r0 = new androidx.paging.l0
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f33309g
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f33311j
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            int r10 = r0.f33308f
            int r11 = r0.f33307e
            java.lang.Object r2 = r0.f33306d
            java.util.List r4 = r0.f33305c
            java.util.List r4 = (java.util.List) r4
            androidx.paging.C$d r5 = r0.f33304b
            androidx.paging.i0 r6 = r0.f33303a
            ai.C8541r.m11034b(r12)
            r9 = r6
            r6 = r10
            r10 = r9
            goto L81
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L40:
            ai.C8541r.m11034b(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.List<T> r2 = r11.f32960a
            int r2 = r2.size()
            if (r2 < 0) goto L96
            r4 = 0
        L51:
            java.util.List<T> r5 = r11.f32960a
            int r6 = r4 + (-1)
            java.lang.Object r5 = bi.C10083v.m14449e0(r6, r5)
            java.util.List<T> r6 = r11.f32960a
            java.lang.Object r6 = bi.C10083v.m14449e0(r4, r6)
            T4.m0 r7 = r10.f33262b
            r0.f33303a = r10
            r0.f33304b = r11
            r8 = r12
            java.util.List r8 = (java.util.List) r8
            r0.f33305c = r8
            r0.f33306d = r6
            r0.f33307e = r4
            r0.f33308f = r2
            r0.f33311j = r3
            java.lang.Object r5 = r7.invoke(r5, r6, r0)
            if (r5 != r1) goto L79
            return r1
        L79:
            r9 = r5
            r5 = r11
            r11 = r4
            r4 = r12
            r12 = r9
            r9 = r6
            r6 = r2
            r2 = r9
        L81:
            if (r12 == 0) goto L86
            r4.add(r12)
        L86:
            if (r2 == 0) goto L8b
            r4.add(r2)
        L8b:
            if (r11 == r6) goto L94
            int r11 = r11 + 1
            r12 = r4
            r2 = r6
            r4 = r11
            r11 = r5
            goto L51
        L94:
            r12 = r4
            r11 = r5
        L96:
            androidx.paging.C$d r10 = new androidx.paging.C$d
            r11.getClass()
            r10.<init>(r12)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.C9323i0.m13211c(androidx.paging.C$d, gi.c):java.lang.Object");
    }
}
