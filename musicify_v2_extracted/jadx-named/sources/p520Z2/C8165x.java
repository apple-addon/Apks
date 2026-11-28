package p520Z2;

import ai.C8537n;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.RemoteViews;
import androidx.glance.appwidget.action.C9048a;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p024B2.C0224d;
import p371Re.C5173M;
import p388Sa.C5782T;
import p480X2.C7597H;
import p480X2.C7598a;
import p480X2.EnumC7596G;
import p480X2.InterfaceC7594E;
import p480X2.InterfaceC7601d;
import p480X2.InterfaceC7616s;
import p500Y2.C7897b;
import p500Y2.InterfaceC7896a;
import p542a3.C8392e;
import p542a3.C8393f;
import p651g3.C18640E;
import p651g3.C18658r;
import p651g3.C18659s;
import p651g3.C18660t;
import p651g3.C18661u;
import p685i3.C19087b;
import p685i3.C19088c;
import p759m3.AbstractC20570b;
import p759m3.C20572d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8165x {

    /* JADX INFO: renamed from: Z2.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28318a;

        static {
            int[] iArr = new int[EnumC7596G.values().length];
            try {
                iArr[EnumC7596G.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7596G.Invisible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7596G.Gone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28318a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:111:0x0236  */
    /* JADX WARN: Code duplicated, block: B:112:0x0238  */
    /* JADX WARN: Code duplicated, block: B:116:0x023d  */
    /* JADX WARN: Code duplicated, block: B:123:0x027a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0281  */
    /* JADX WARN: Code duplicated, block: B:129:0x0290  */
    /* JADX WARN: Code duplicated, block: B:131:0x029c  */
    /* JADX WARN: Code duplicated, block: B:132:0x029e  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:140:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:142:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:146:0x02da  */
    /* JADX WARN: Code duplicated, block: B:78:0x0186  */
    /* JADX WARN: Code duplicated, block: B:80:0x018c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0191  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196 A[Catch: all -> 0x01ae, TryCatch #1 {all -> 0x01ae, blocks: (B:82:0x0192, B:84:0x0196, B:86:0x01a4, B:88:0x01aa, B:90:0x01b0, B:91:0x01b4), top: B:155:0x0192 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b0 A[Catch: all -> 0x01ae, TryCatch #1 {all -> 0x01ae, blocks: (B:82:0x0192, B:84:0x0196, B:86:0x01a4, B:88:0x01aa, B:90:0x01b0, B:91:0x01b4), top: B:155:0x0192 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b4 A[Catch: all -> 0x01ae, TRY_LEAVE, TryCatch #1 {all -> 0x01ae, blocks: (B:82:0x0192, B:84:0x0196, B:86:0x01a4, B:88:0x01aa, B:90:0x01b0, B:91:0x01b4), top: B:155:0x0192 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ce A[Catch: all -> 0x01d2, TRY_LEAVE, TryCatch #0 {all -> 0x01d2, blocks: (B:93:0x01b7, B:95:0x01c4, B:97:0x01ca, B:98:0x01ce), top: B:153:0x01b7 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, X2.G] */
    /* JADX INFO: renamed from: a */
    public static final void m10685a(final C8144o1 c8144o1, final RemoteViews remoteViews, InterfaceC7616s interfaceC7616s, final C8166x0 c8166x0) {
        int i10;
        C19964F c19964f;
        Context context;
        C7897b c7897b;
        int i11;
        AbstractC20570b abstractC20570b;
        C18661u c18661u;
        int i12;
        C8088U c8088u;
        C19087b c19087b;
        int i13;
        int i14;
        Object obj;
        Object obj2;
        List list;
        float fM24786a;
        float fM24786a2;
        boolean z10;
        float f10;
        InterfaceC7896a interfaceC7896a;
        Integer num;
        int iIntValue;
        PendingIntent pendingIntentM12371c;
        Intent intentM12370b;
        final Context context2 = c8144o1.f28234a;
        final C19964F c19964f2 = new C19964F();
        final C19964F c19964f3 = new C19964F();
        final C19964F c19964f4 = new C19964F();
        final C19964F c19964f5 = new C19964F();
        final C19964F c19964f6 = new C19964F();
        c19964f6.f64587a = EnumC7596G.Visible;
        final C19964F c19964f7 = new C19964F();
        final C19964F c19964f8 = new C19964F();
        final C19964F c19964f9 = new C19964F();
        final C19964F c19964f10 = new C19964F();
        interfaceC7616s.mo10104b(Unit.f64582a, new InterfaceC21237p(c19964f2, c19964f3, context2, remoteViews, c8166x0, c19964f4, c19964f6, c19964f5, c8144o1, c19964f9, c19964f8, c19964f10) { // from class: Z2.w

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C19964F f28306b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C19964F f28307c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ RemoteViews f28308d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C8166x0 f28309e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ C19964F f28310f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C19964F f28311g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ C19964F f28312h;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C19964F f28313j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C19964F f28314k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C19964F f28315l;

            {
                this.f28308d = remoteViews;
                this.f28309e = c8166x0;
                this.f28310f = c19964f4;
                this.f28311g = c19964f6;
                this.f28312h = c19964f5;
                this.f28313j = c19964f9;
                this.f28314k = c19964f8;
                this.f28315l = c19964f10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v14, types: [T, m3.b$a] */
            /* JADX WARN: Type inference failed for: r9v1, types: [T, X2.s$b, java.lang.Object] */
            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Object obj3, Object obj4) {
                T c18661u2;
                ?? r10 = (InterfaceC7616s.b) obj4;
                if (r10 instanceof C7897b) {
                    this.f28305a.f64587a = r10;
                } else if (r10 instanceof C18640E) {
                    this.f28306b.f64587a = r10;
                } else if (r10 instanceof C18658r) {
                    this.f28307c.f64587a = r10;
                } else if (r10 instanceof InterfaceC7601d) {
                    InterfaceC7601d interfaceC7601d = (InterfaceC7601d) r10;
                    boolean z11 = interfaceC7601d instanceof InterfaceC7601d.b;
                    int i15 = this.f28309e.f28319a;
                    RemoteViews remoteViews2 = this.f28308d;
                    if (z11) {
                        InterfaceC7594E interfaceC7594E = ((InterfaceC7601d.b) interfaceC7601d).f25853a;
                        if (interfaceC7594E instanceof C7598a) {
                            C19981l.m26525g(remoteViews2, "<this>");
                            remoteViews2.setInt(i15, "setBackgroundResource", ((C7598a) interfaceC7594E).f25850a);
                        }
                    } else {
                        if (!(interfaceC7601d instanceof InterfaceC7601d.a)) {
                            throw new C8537n();
                        }
                        C20572d c20572d = ((InterfaceC7601d.a) interfaceC7601d).f25852a;
                        C19981l.m26525g(remoteViews2, "<this>");
                        int i16 = Build.VERSION.SDK_INT;
                        int i17 = c20572d.f66734a;
                        if (i16 >= 31) {
                            C0224d.m455d(remoteViews2, i15, "setBackgroundColor", i17);
                        } else {
                            remoteViews2.setInt(i15, "setBackgroundResource", i17);
                        }
                    }
                } else if (r10 instanceof C18661u) {
                    C19964F c19964f11 = this.f28310f;
                    C18661u c18661u3 = (C18661u) c19964f11.f64587a;
                    if (c18661u3 != null) {
                        C18661u c18661u4 = (C18661u) r10;
                        c18661u2 = new C18661u(c18661u3.f60139a.m24785a(c18661u4.f60139a), c18661u3.f60140b.m24785a(c18661u4.f60140b), c18661u3.f60141c.m24785a(c18661u4.f60141c), c18661u3.f60142d.m24785a(c18661u4.f60142d), c18661u3.f60143e.m24785a(c18661u4.f60143e), c18661u3.f60144f.m24785a(c18661u4.f60144f));
                    } else {
                        c18661u2 = (C18661u) r10;
                    }
                    c19964f11.f64587a = c18661u2;
                } else if (r10 instanceof C7597H) {
                    ((C7597H) r10).getClass();
                    this.f28311g.f64587a = null;
                } else if (r10 instanceof C8065I) {
                    this.f28312h.f64587a = ((C8065I) r10).f28040a;
                } else if (!(r10 instanceof C8121h) && !(r10 instanceof C8100a)) {
                    if (r10 instanceof C8169z) {
                        this.f28313j.f64587a = r10;
                    } else if (r10 instanceof C8088U) {
                        this.f28314k.f64587a = r10;
                    } else if (r10 instanceof C19087b) {
                        this.f28315l.f64587a = r10;
                    } else {
                        Objects.toString(r10);
                    }
                }
                return Unit.f64582a;
            }
        });
        C18640E c18640e = (C18640E) c19964f2.f64587a;
        C18658r c18658r = (C18658r) c19964f3.f64587a;
        Object obj3 = C8056D0.f28019a;
        Context context3 = c8144o1.f28234a;
        int i15 = c8166x0.f28320b;
        int i16 = c8166x0.f28319a;
        if (i15 != -1) {
            if (Build.VERSION.SDK_INT >= 31) {
                throw new IllegalStateException("There is currently no valid use case where a complex view is used on Android S");
            }
            AbstractC20570b abstractC20570b2 = c18640e != null ? c18640e.f60100a : null;
            AbstractC20570b abstractC20570b3 = c18658r != null ? c18658r.f60136a : null;
            if (m10688d(abstractC20570b2) || m10688d(abstractC20570b3)) {
                boolean z11 = (abstractC20570b2 instanceof AbstractC20570b.c) || (abstractC20570b2 instanceof AbstractC20570b.b);
                boolean z12 = (abstractC20570b3 instanceof AbstractC20570b.c) || (abstractC20570b3 instanceof AbstractC20570b.b);
                if (z11 && z12) {
                    i10 = R.layout.size_match_match;
                } else if (z11) {
                    i10 = R.layout.size_match_wrap;
                } else {
                    i10 = z12 ? R.layout.size_wrap_match : R.layout.size_wrap_wrap;
                }
                c19964f = c19964f10;
                int iM7513f = C5173M.m7513f(remoteViews, c8144o1, R.id.sizeViewStub, i10, 8);
                if (abstractC20570b2 instanceof AbstractC20570b.a) {
                    context = context2;
                    int iApplyDimension = (int) TypedValue.applyDimension(1, ((AbstractC20570b.a) abstractC20570b2).f66729a, context3.getResources().getDisplayMetrics());
                    C19981l.m26525g(remoteViews, "<this>");
                    remoteViews.setInt(iM7513f, "setWidth", iApplyDimension);
                } else {
                    context = context2;
                    if (abstractC20570b2 instanceof AbstractC20570b.d) {
                        Resources resources = context3.getResources();
                        ((AbstractC20570b.d) abstractC20570b2).getClass();
                        int dimensionPixelSize = resources.getDimensionPixelSize(0);
                        C19981l.m26525g(remoteViews, "<this>");
                        remoteViews.setInt(iM7513f, "setWidth", dimensionPixelSize);
                    } else if (!C19981l.m26521c(abstractC20570b2, AbstractC20570b.b.f66730a) && !C19981l.m26521c(abstractC20570b2, AbstractC20570b.c.f66731a) && !C19981l.m26521c(abstractC20570b2, AbstractC20570b.e.f66732a) && abstractC20570b2 != null) {
                        throw new C8537n();
                    }
                }
                if (abstractC20570b3 instanceof AbstractC20570b.a) {
                    int iApplyDimension2 = (int) TypedValue.applyDimension(1, ((AbstractC20570b.a) abstractC20570b3).f66729a, context3.getResources().getDisplayMetrics());
                    C19981l.m26525g(remoteViews, "<this>");
                    remoteViews.setInt(iM7513f, "setHeight", iApplyDimension2);
                } else if (abstractC20570b3 instanceof AbstractC20570b.d) {
                    Resources resources2 = context3.getResources();
                    ((AbstractC20570b.d) abstractC20570b3).getClass();
                    int dimensionPixelSize2 = resources2.getDimensionPixelSize(0);
                    C19981l.m26525g(remoteViews, "<this>");
                    remoteViews.setInt(iM7513f, "setHeight", dimensionPixelSize2);
                } else if (!C19981l.m26521c(abstractC20570b3, AbstractC20570b.b.f66730a) && !C19981l.m26521c(abstractC20570b3, AbstractC20570b.c.f66731a) && !C19981l.m26521c(abstractC20570b3, AbstractC20570b.e.f66732a) && abstractC20570b3 != null) {
                    throw new C8537n();
                }
            }
            c7897b = (C7897b) c19964f7.f64587a;
            if (c7897b != null) {
                interfaceC7896a = c7897b.f26960a;
                num = c8144o1.f28246m;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = i16;
                }
                try {
                    if (c8144o1.f28239f) {
                        intentM12370b = C9048a.m12370b(interfaceC7896a, c8144o1, iIntValue, new C5782T(4));
                        if ((interfaceC7896a instanceof C8393f) || Build.VERSION.SDK_INT < 31) {
                            remoteViews.setOnClickFillInIntent(iIntValue, intentM12370b);
                        } else {
                            C8392e.m10905b(remoteViews, iIntValue, intentM12370b);
                        }
                        i11 = 4;
                    } else {
                        i11 = 4;
                        try {
                            pendingIntentM12371c = C9048a.m12371c(interfaceC7896a, c8144o1, iIntValue, new C5782T(4), 67108864);
                            if ((interfaceC7896a instanceof C8393f) || Build.VERSION.SDK_INT < 31) {
                                remoteViews.setOnClickPendingIntent(iIntValue, pendingIntentM12371c);
                            } else {
                                C8392e.m10904a(remoteViews, iIntValue, pendingIntentM12371c);
                            }
                        } catch (Throwable unused) {
                            Objects.toString(interfaceC7896a);
                        }
                    }
                } catch (Throwable unused2) {
                    i11 = 4;
                }
            } else {
                i11 = 4;
            }
            abstractC20570b = (AbstractC20570b) c19964f5.f64587a;
            if (abstractC20570b != null && Build.VERSION.SDK_INT >= 31) {
                C8161v.m10680a(remoteViews, i16, abstractC20570b);
            }
            c18661u = (C18661u) c19964f4.f64587a;
            if (c18661u != null) {
                Resources resources3 = context.getResources();
                C18659s c18659s = c18661u.f60139a;
                float fM24786a3 = C18660t.m24786a(c18659s.f60138b, resources3) + c18659s.f60137a;
                C18659s c18659s2 = c18661u.f60140b;
                fM24786a = C18660t.m24786a(c18659s2.f60138b, resources3) + c18659s2.f60137a;
                C18659s c18659s3 = c18661u.f60141c;
                float fM24786a4 = C18660t.m24786a(c18659s3.f60138b, resources3) + c18659s3.f60137a;
                C18659s c18659s4 = c18661u.f60142d;
                float fM24786a5 = C18660t.m24786a(c18659s4.f60138b, resources3) + c18659s4.f60137a;
                C18659s c18659s5 = c18661u.f60143e;
                fM24786a2 = C18660t.m24786a(c18659s5.f60138b, resources3) + c18659s5.f60137a;
                C18659s c18659s6 = c18661u.f60144f;
                float fM24786a6 = C18660t.m24786a(c18659s6.f60138b, resources3) + c18659s6.f60137a;
                z10 = c8144o1.f28236c;
                if (z10) {
                    f10 = fM24786a2;
                } else {
                    f10 = fM24786a;
                }
                float f11 = fM24786a3 + f10;
                if (!z10) {
                    fM24786a = fM24786a2;
                }
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                remoteViews.setViewPadding(c8166x0.f28319a, (int) TypedValue.applyDimension(1, f11, displayMetrics), (int) TypedValue.applyDimension(1, fM24786a4, displayMetrics), (int) TypedValue.applyDimension(1, fM24786a5 + fM24786a, displayMetrics), (int) TypedValue.applyDimension(1, fM24786a6, displayMetrics));
            }
            if (((C8169z) c19964f9.f64587a) != null || Build.VERSION.SDK_INT < 31) {
                i12 = 0;
            } else {
                i12 = 0;
                remoteViews.setBoolean(i16, "setClipToOutline", false);
            }
            c8088u = (C8088U) c19964f8.f64587a;
            if (c8088u != null) {
                remoteViews.setBoolean(i16, "setEnabled", c8088u.f28077a);
            }
            c19087b = (C19087b) c19964f.f64587a;
            if (c19087b != null) {
                obj = c19087b.f61121a.f61120a.get(C19088c.f61122a);
                if (obj == null) {
                    obj2 = null;
                } else {
                    obj2 = obj;
                }
                list = (List) obj2;
                if (list != null) {
                    remoteViews.setContentDescription(i16, C10083v.m14454j0(list, null, null, null, null, 63));
                }
            }
            i13 = a.f28318a[((EnumC7596G) c19964f6.f64587a).ordinal()];
            if (i13 != 1) {
                i14 = i12;
            } else if (i13 != 2) {
                i14 = i11;
            } else {
                if (i13 == 3) {
                    throw new C8537n();
                }
                i14 = 8;
            }
            remoteViews.setViewVisibility(i16, i14);
        }
        if (c18640e != null) {
            m10687c(context3, remoteViews, c18640e, i16);
        }
        if (c18658r != null) {
            m10686b(context3, remoteViews, c18658r, i16);
        }
        context = context2;
        c19964f = c19964f10;
        c7897b = (C7897b) c19964f7.f64587a;
        if (c7897b != null) {
            interfaceC7896a = c7897b.f26960a;
            num = c8144o1.f28246m;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = i16;
            }
            if (c8144o1.f28239f) {
                intentM12370b = C9048a.m12370b(interfaceC7896a, c8144o1, iIntValue, new C5782T(4));
                if (interfaceC7896a instanceof C8393f) {
                    remoteViews.setOnClickFillInIntent(iIntValue, intentM12370b);
                } else {
                    remoteViews.setOnClickFillInIntent(iIntValue, intentM12370b);
                }
                i11 = 4;
            } else {
                i11 = 4;
                pendingIntentM12371c = C9048a.m12371c(interfaceC7896a, c8144o1, iIntValue, new C5782T(4), 67108864);
                if (interfaceC7896a instanceof C8393f) {
                    remoteViews.setOnClickPendingIntent(iIntValue, pendingIntentM12371c);
                } else {
                    remoteViews.setOnClickPendingIntent(iIntValue, pendingIntentM12371c);
                }
            }
        } else {
            i11 = 4;
        }
        abstractC20570b = (AbstractC20570b) c19964f5.f64587a;
        if (abstractC20570b != null) {
            C8161v.m10680a(remoteViews, i16, abstractC20570b);
        }
        c18661u = (C18661u) c19964f4.f64587a;
        if (c18661u != null) {
            Resources resources4 = context.getResources();
            C18659s c18659s7 = c18661u.f60139a;
            float fM24786a7 = C18660t.m24786a(c18659s7.f60138b, resources4) + c18659s7.f60137a;
            C18659s c18659s8 = c18661u.f60140b;
            fM24786a = C18660t.m24786a(c18659s8.f60138b, resources4) + c18659s8.f60137a;
            C18659s c18659s9 = c18661u.f60141c;
            float fM24786a8 = C18660t.m24786a(c18659s9.f60138b, resources4) + c18659s9.f60137a;
            C18659s c18659s10 = c18661u.f60142d;
            float fM24786a9 = C18660t.m24786a(c18659s10.f60138b, resources4) + c18659s10.f60137a;
            C18659s c18659s11 = c18661u.f60143e;
            fM24786a2 = C18660t.m24786a(c18659s11.f60138b, resources4) + c18659s11.f60137a;
            C18659s c18659s12 = c18661u.f60144f;
            float fM24786a10 = C18660t.m24786a(c18659s12.f60138b, resources4) + c18659s12.f60137a;
            z10 = c8144o1.f28236c;
            if (z10) {
                f10 = fM24786a2;
            } else {
                f10 = fM24786a;
            }
            float f12 = fM24786a7 + f10;
            if (!z10) {
                fM24786a = fM24786a2;
            }
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            remoteViews.setViewPadding(c8166x0.f28319a, (int) TypedValue.applyDimension(1, f12, displayMetrics2), (int) TypedValue.applyDimension(1, fM24786a8, displayMetrics2), (int) TypedValue.applyDimension(1, fM24786a9 + fM24786a, displayMetrics2), (int) TypedValue.applyDimension(1, fM24786a10, displayMetrics2));
        }
        if (((C8169z) c19964f9.f64587a) != null) {
            i12 = 0;
        } else {
            i12 = 0;
        }
        c8088u = (C8088U) c19964f8.f64587a;
        if (c8088u != null) {
            remoteViews.setBoolean(i16, "setEnabled", c8088u.f28077a);
        }
        c19087b = (C19087b) c19964f.f64587a;
        if (c19087b != null) {
            obj = c19087b.f61121a.f61120a.get(C19088c.f61122a);
            if (obj == null) {
                obj2 = null;
            } else {
                obj2 = obj;
            }
            list = (List) obj2;
            if (list != null) {
                remoteViews.setContentDescription(i16, C10083v.m14454j0(list, null, null, null, null, 63));
            }
        }
        i13 = a.f28318a[((EnumC7596G) c19964f6.f64587a).ordinal()];
        if (i13 != 1) {
            i14 = i12;
        } else if (i13 != 2) {
            i14 = i11;
        } else {
            if (i13 == 3) {
                throw new C8537n();
            }
            i14 = 8;
        }
        remoteViews.setViewVisibility(i16, i14);
    }

    /* JADX INFO: renamed from: b */
    public static final void m10686b(Context context, RemoteViews remoteViews, C18658r c18658r, int i10) {
        AbstractC20570b abstractC20570b = c18658r.f60136a;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            if (i11 >= 33 || !C10076o.m14390t(AbstractC20570b.e.f66732a, AbstractC20570b.b.f66730a).contains(abstractC20570b)) {
                C8161v.m10681b(remoteViews, i10, abstractC20570b);
                return;
            }
            return;
        }
        if (C10076o.m14390t(AbstractC20570b.e.f66732a, AbstractC20570b.c.f66731a, AbstractC20570b.b.f66730a).contains(C8056D0.m10609e(abstractC20570b, context))) {
            return;
        }
        throw new IllegalArgumentException("Using a height of " + abstractC20570b + " requires a complex layout before API 31");
    }

    /* JADX INFO: renamed from: c */
    public static final void m10687c(Context context, RemoteViews remoteViews, C18640E c18640e, int i10) {
        AbstractC20570b abstractC20570b = c18640e.f60100a;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            if (i11 >= 33 || !C10076o.m14390t(AbstractC20570b.e.f66732a, AbstractC20570b.b.f66730a).contains(abstractC20570b)) {
                C8161v.m10682c(remoteViews, i10, abstractC20570b);
                return;
            }
            return;
        }
        if (C10076o.m14390t(AbstractC20570b.e.f66732a, AbstractC20570b.c.f66731a, AbstractC20570b.b.f66730a).contains(C8056D0.m10609e(abstractC20570b, context))) {
            return;
        }
        throw new IllegalArgumentException("Using a width of " + abstractC20570b + " requires a complex layout before API 31");
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m10688d(AbstractC20570b abstractC20570b) {
        if ((abstractC20570b instanceof AbstractC20570b.a) || (abstractC20570b instanceof AbstractC20570b.d)) {
            return true;
        }
        if (C19981l.m26521c(abstractC20570b, AbstractC20570b.b.f66730a) || C19981l.m26521c(abstractC20570b, AbstractC20570b.c.f66731a) || C19981l.m26521c(abstractC20570b, AbstractC20570b.e.f66732a) || abstractC20570b == null) {
            return false;
        }
        throw new C8537n();
    }
}
