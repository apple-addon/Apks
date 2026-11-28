package Z2;

import X2.C2699a;
import X2.InterfaceC2702d;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: renamed from: Z2.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2787x {

    /* JADX INFO: renamed from: Z2.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27923a;

        static {
            int[] iArr = new int[X2.G.values().length];
            try {
                iArr[X2.G.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[X2.G.Invisible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[X2.G.Gone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27923a = iArr;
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
    public static final void a(final o1 o1Var, final RemoteViews remoteViews, X2.s sVar, final C2788x0 c2788x0) {
        int i10;
        kotlin.jvm.internal.F f10;
        Context context;
        Y2.b bVar;
        int i11;
        p254m3.b bVar2;
        p135g3.u uVar;
        int i12;
        U u9;
        p175i3.b bVar3;
        int i13;
        int i14;
        Object obj;
        Object obj2;
        List list;
        float fA;
        float fA2;
        boolean z10;
        float f11;
        Y2.a aVar;
        Integer num;
        int iIntValue;
        PendingIntent pendingIntentC;
        Intent intentB;
        final Context context2 = o1Var.f27841a;
        final kotlin.jvm.internal.F f12 = new kotlin.jvm.internal.F();
        final kotlin.jvm.internal.F f13 = new kotlin.jvm.internal.F();
        final kotlin.jvm.internal.F f14 = new kotlin.jvm.internal.F();
        final kotlin.jvm.internal.F f15 = new kotlin.jvm.internal.F();
        final kotlin.jvm.internal.F f16 = new kotlin.jvm.internal.F();
        f16.f62969a = X2.G.Visible;
        final kotlin.jvm.internal.F f17 = new kotlin.jvm.internal.F();
        final kotlin.jvm.internal.F f18 = new kotlin.jvm.internal.F();
        final kotlin.jvm.internal.F f19 = new kotlin.jvm.internal.F();
        final kotlin.jvm.internal.F f20 = new kotlin.jvm.internal.F();
        sVar.b(Unit.f62964a, new p308oi.p(f12, f13, context2, remoteViews, c2788x0, f14, f16, f15, o1Var, f19, f18, f20) { // from class: Z2.w

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F f27912b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F f27913c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ RemoteViews f27914d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ C2788x0 f27915e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F f27916f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F f27917g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F f27918h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F f27919j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F f27920k;
            public final /* synthetic */ kotlin.jvm.internal.F l;

            {
                this.f27914d = remoteViews;
                this.f27915e = c2788x0;
                this.f27916f = f14;
                this.f27917g = f16;
                this.f27918h = f15;
                this.f27919j = f19;
                this.f27920k = f18;
                this.l = f20;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v14, types: [T, m3.b$a] */
            /* JADX WARN: Type inference failed for: r9v1, types: [T, X2.s$b, java.lang.Object] */
            @Override // p308oi.p
            public final Object invoke(Object obj3, Object obj4) {
                T uVar2;
                ?? r10 = (X2.s.b) obj4;
                if (r10 instanceof Y2.b) {
                    this.f27911a.f62969a = r10;
                } else if (r10 instanceof p135g3.E) {
                    this.f27912b.f62969a = r10;
                } else if (r10 instanceof p135g3.r) {
                    this.f27913c.f62969a = r10;
                } else if (r10 instanceof InterfaceC2702d) {
                    InterfaceC2702d interfaceC2702d = (InterfaceC2702d) r10;
                    boolean z11 = interfaceC2702d instanceof InterfaceC2702d.b;
                    int i15 = this.f27915e.f27924a;
                    RemoteViews remoteViews2 = this.f27914d;
                    if (z11) {
                        X2.E e10 = ((InterfaceC2702d.b) interfaceC2702d).f25508a;
                        if (e10 instanceof C2699a) {
                            kotlin.jvm.internal.l.g(remoteViews2, "<this>");
                            remoteViews2.setInt(i15, "setBackgroundResource", ((C2699a) e10).f25505a);
                        }
                    } else {
                        if (!(interfaceC2702d instanceof InterfaceC2702d.a)) {
                            throw new p020ai.n();
                        }
                        p254m3.d dVar = ((InterfaceC2702d.a) interfaceC2702d).f25507a;
                        kotlin.jvm.internal.l.g(remoteViews2, "<this>");
                        int i16 = Build.VERSION.SDK_INT;
                        int i17 = dVar.f65083a;
                        if (i16 >= 31) {
                            B2.d.d(remoteViews2, i15, "setBackgroundColor", i17);
                        } else {
                            remoteViews2.setInt(i15, "setBackgroundResource", i17);
                        }
                    }
                } else if (r10 instanceof p135g3.u) {
                    kotlin.jvm.internal.F f21 = this.f27916f;
                    p135g3.u uVar3 = (p135g3.u) f21.f62969a;
                    if (uVar3 != null) {
                        p135g3.u uVar4 = (p135g3.u) r10;
                        uVar2 = new p135g3.u(uVar3.f58584a.a(uVar4.f58584a), uVar3.f58585b.a(uVar4.f58585b), uVar3.f58586c.a(uVar4.f58586c), uVar3.f58587d.a(uVar4.f58587d), uVar3.f58588e.a(uVar4.f58588e), uVar3.f58589f.a(uVar4.f58589f));
                    } else {
                        uVar2 = (p135g3.u) r10;
                    }
                    f21.f62969a = uVar2;
                } else if (r10 instanceof X2.H) {
                    ((X2.H) r10).getClass();
                    this.f27917g.f62969a = null;
                } else if (r10 instanceof I) {
                    this.f27918h.f62969a = ((I) r10).f27648a;
                } else if (!(r10 instanceof C2756h) && !(r10 instanceof C2742a)) {
                    if (r10 instanceof C2791z) {
                        this.f27919j.f62969a = r10;
                    } else if (r10 instanceof U) {
                        this.f27920k.f62969a = r10;
                    } else if (r10 instanceof p175i3.b) {
                        this.l.f62969a = r10;
                    } else {
                        Objects.toString(r10);
                    }
                }
                return Unit.f62964a;
            }
        });
        p135g3.E e10 = (p135g3.E) f12.f62969a;
        p135g3.r rVar = (p135g3.r) f13.f62969a;
        Object obj3 = D0.f27627a;
        Context context3 = o1Var.f27841a;
        int i15 = c2788x0.f27925b;
        int i16 = c2788x0.f27924a;
        if (i15 != -1) {
            if (Build.VERSION.SDK_INT >= 31) {
                throw new IllegalStateException("There is currently no valid use case where a complex view is used on Android S");
            }
            p254m3.b bVar4 = e10 != null ? e10.f58545a : null;
            p254m3.b bVar5 = rVar != null ? rVar.f58581a : null;
            if (d(bVar4) || d(bVar5)) {
                boolean z11 = (bVar4 instanceof m3.b.c) || (bVar4 instanceof p254m3.b.C0770b);
                boolean z12 = (bVar5 instanceof m3.b.c) || (bVar5 instanceof p254m3.b.C0770b);
                if (z11 && z12) {
                    i10 = R.layout.size_match_match;
                } else if (z11) {
                    i10 = R.layout.size_match_wrap;
                } else {
                    i10 = z12 ? R.layout.size_wrap_match : R.layout.size_wrap_wrap;
                }
                f10 = f20;
                int iF = Re.M.f(remoteViews, o1Var, R.id.sizeViewStub, i10, 8);
                if (bVar4 instanceof m3.b.a) {
                    context = context2;
                    int iApplyDimension = (int) TypedValue.applyDimension(1, ((m3.b.a) bVar4).f65078a, context3.getResources().getDisplayMetrics());
                    kotlin.jvm.internal.l.g(remoteViews, "<this>");
                    remoteViews.setInt(iF, "setWidth", iApplyDimension);
                } else {
                    context = context2;
                    if (bVar4 instanceof m3.b.d) {
                        Resources resources = context3.getResources();
                        ((m3.b.d) bVar4).getClass();
                        int dimensionPixelSize = resources.getDimensionPixelSize(0);
                        kotlin.jvm.internal.l.g(remoteViews, "<this>");
                        remoteViews.setInt(iF, "setWidth", dimensionPixelSize);
                    } else if (!kotlin.jvm.internal.l.c(bVar4, p254m3.b.C0770b.f65079a) && !kotlin.jvm.internal.l.c(bVar4, m3.b.c.f65080a) && !kotlin.jvm.internal.l.c(bVar4, m3.b.e.f65081a) && bVar4 != null) {
                        throw new p020ai.n();
                    }
                }
                if (bVar5 instanceof m3.b.a) {
                    int iApplyDimension2 = (int) TypedValue.applyDimension(1, ((m3.b.a) bVar5).f65078a, context3.getResources().getDisplayMetrics());
                    kotlin.jvm.internal.l.g(remoteViews, "<this>");
                    remoteViews.setInt(iF, "setHeight", iApplyDimension2);
                } else if (bVar5 instanceof m3.b.d) {
                    Resources resources2 = context3.getResources();
                    ((m3.b.d) bVar5).getClass();
                    int dimensionPixelSize2 = resources2.getDimensionPixelSize(0);
                    kotlin.jvm.internal.l.g(remoteViews, "<this>");
                    remoteViews.setInt(iF, "setHeight", dimensionPixelSize2);
                } else if (!kotlin.jvm.internal.l.c(bVar5, p254m3.b.C0770b.f65079a) && !kotlin.jvm.internal.l.c(bVar5, m3.b.c.f65080a) && !kotlin.jvm.internal.l.c(bVar5, m3.b.e.f65081a) && bVar5 != null) {
                    throw new p020ai.n();
                }
            }
            bVar = (Y2.b) f17.f62969a;
            if (bVar != null) {
                aVar = bVar.f26602a;
                num = o1Var.f27852m;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = i16;
                }
                try {
                    if (o1Var.f27846f) {
                        intentB = androidx.glance.appwidget.action.a.b(aVar, o1Var, iIntValue, new Sa.T(4));
                        if ((aVar instanceof p005a3.f) || Build.VERSION.SDK_INT < 31) {
                            remoteViews.setOnClickFillInIntent(iIntValue, intentB);
                        } else {
                            p005a3.e.b(remoteViews, iIntValue, intentB);
                        }
                        i11 = 4;
                    } else {
                        i11 = 4;
                        try {
                            pendingIntentC = androidx.glance.appwidget.action.a.c(aVar, o1Var, iIntValue, new Sa.T(4), 67108864);
                            if ((aVar instanceof p005a3.f) || Build.VERSION.SDK_INT < 31) {
                                remoteViews.setOnClickPendingIntent(iIntValue, pendingIntentC);
                            } else {
                                p005a3.e.a(remoteViews, iIntValue, pendingIntentC);
                            }
                        } catch (Throwable unused) {
                            Objects.toString(aVar);
                        }
                    }
                } catch (Throwable unused2) {
                    i11 = 4;
                }
            } else {
                i11 = 4;
            }
            bVar2 = (p254m3.b) f15.f62969a;
            if (bVar2 != null && Build.VERSION.SDK_INT >= 31) {
                C2783v.a(remoteViews, i16, bVar2);
            }
            uVar = (p135g3.u) f14.f62969a;
            if (uVar != null) {
                Resources resources3 = context.getResources();
                p135g3.s sVar2 = uVar.f58584a;
                float fA3 = p135g3.t.a(sVar2.f58583b, resources3) + sVar2.f58582a;
                p135g3.s sVar3 = uVar.f58585b;
                fA = p135g3.t.a(sVar3.f58583b, resources3) + sVar3.f58582a;
                p135g3.s sVar4 = uVar.f58586c;
                float fA4 = p135g3.t.a(sVar4.f58583b, resources3) + sVar4.f58582a;
                p135g3.s sVar5 = uVar.f58587d;
                float fA5 = p135g3.t.a(sVar5.f58583b, resources3) + sVar5.f58582a;
                p135g3.s sVar6 = uVar.f58588e;
                fA2 = p135g3.t.a(sVar6.f58583b, resources3) + sVar6.f58582a;
                p135g3.s sVar7 = uVar.f58589f;
                float fA6 = p135g3.t.a(sVar7.f58583b, resources3) + sVar7.f58582a;
                z10 = o1Var.f27843c;
                if (z10) {
                    f11 = fA2;
                } else {
                    f11 = fA;
                }
                float f21 = fA3 + f11;
                if (!z10) {
                    fA = fA2;
                }
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                remoteViews.setViewPadding(c2788x0.f27924a, (int) TypedValue.applyDimension(1, f21, displayMetrics), (int) TypedValue.applyDimension(1, fA4, displayMetrics), (int) TypedValue.applyDimension(1, fA5 + fA, displayMetrics), (int) TypedValue.applyDimension(1, fA6, displayMetrics));
            }
            if (((C2791z) f19.f62969a) != null || Build.VERSION.SDK_INT < 31) {
                i12 = 0;
            } else {
                i12 = 0;
                remoteViews.setBoolean(i16, "setClipToOutline", false);
            }
            u9 = (U) f18.f62969a;
            if (u9 != null) {
                remoteViews.setBoolean(i16, "setEnabled", u9.f27685a);
            }
            bVar3 = (p175i3.b) f10.f62969a;
            if (bVar3 != null) {
                obj = bVar3.f59558a.f59557a.get(p175i3.c.f59559a);
                if (obj == null) {
                    obj2 = null;
                } else {
                    obj2 = obj;
                }
                list = (List) obj2;
                if (list != null) {
                    remoteViews.setContentDescription(i16, p042bi.v.j0(list, null, null, null, null, 63));
                }
            }
            i13 = a.f27923a[((X2.G) f16.f62969a).ordinal()];
            if (i13 != 1) {
                i14 = i12;
            } else if (i13 != 2) {
                i14 = i11;
            } else {
                if (i13 == 3) {
                    throw new p020ai.n();
                }
                i14 = 8;
            }
            remoteViews.setViewVisibility(i16, i14);
        }
        if (e10 != null) {
            c(context3, remoteViews, e10, i16);
        }
        if (rVar != null) {
            b(context3, remoteViews, rVar, i16);
        }
        context = context2;
        f10 = f20;
        bVar = (Y2.b) f17.f62969a;
        if (bVar != null) {
            aVar = bVar.f26602a;
            num = o1Var.f27852m;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = i16;
            }
            if (o1Var.f27846f) {
                intentB = androidx.glance.appwidget.action.a.b(aVar, o1Var, iIntValue, new Sa.T(4));
                if (aVar instanceof p005a3.f) {
                    remoteViews.setOnClickFillInIntent(iIntValue, intentB);
                } else {
                    remoteViews.setOnClickFillInIntent(iIntValue, intentB);
                }
                i11 = 4;
            } else {
                i11 = 4;
                pendingIntentC = androidx.glance.appwidget.action.a.c(aVar, o1Var, iIntValue, new Sa.T(4), 67108864);
                if (aVar instanceof p005a3.f) {
                    remoteViews.setOnClickPendingIntent(iIntValue, pendingIntentC);
                } else {
                    remoteViews.setOnClickPendingIntent(iIntValue, pendingIntentC);
                }
            }
        } else {
            i11 = 4;
        }
        bVar2 = (p254m3.b) f15.f62969a;
        if (bVar2 != null) {
            C2783v.a(remoteViews, i16, bVar2);
        }
        uVar = (p135g3.u) f14.f62969a;
        if (uVar != null) {
            Resources resources4 = context.getResources();
            p135g3.s sVar8 = uVar.f58584a;
            float fA7 = p135g3.t.a(sVar8.f58583b, resources4) + sVar8.f58582a;
            p135g3.s sVar9 = uVar.f58585b;
            fA = p135g3.t.a(sVar9.f58583b, resources4) + sVar9.f58582a;
            p135g3.s sVar10 = uVar.f58586c;
            float fA8 = p135g3.t.a(sVar10.f58583b, resources4) + sVar10.f58582a;
            p135g3.s sVar11 = uVar.f58587d;
            float fA9 = p135g3.t.a(sVar11.f58583b, resources4) + sVar11.f58582a;
            p135g3.s sVar12 = uVar.f58588e;
            fA2 = p135g3.t.a(sVar12.f58583b, resources4) + sVar12.f58582a;
            p135g3.s sVar13 = uVar.f58589f;
            float fA10 = p135g3.t.a(sVar13.f58583b, resources4) + sVar13.f58582a;
            z10 = o1Var.f27843c;
            if (z10) {
                f11 = fA2;
            } else {
                f11 = fA;
            }
            float f22 = fA7 + f11;
            if (!z10) {
                fA = fA2;
            }
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            remoteViews.setViewPadding(c2788x0.f27924a, (int) TypedValue.applyDimension(1, f22, displayMetrics2), (int) TypedValue.applyDimension(1, fA8, displayMetrics2), (int) TypedValue.applyDimension(1, fA9 + fA, displayMetrics2), (int) TypedValue.applyDimension(1, fA10, displayMetrics2));
        }
        if (((C2791z) f19.f62969a) != null) {
            i12 = 0;
        } else {
            i12 = 0;
        }
        u9 = (U) f18.f62969a;
        if (u9 != null) {
            remoteViews.setBoolean(i16, "setEnabled", u9.f27685a);
        }
        bVar3 = (p175i3.b) f10.f62969a;
        if (bVar3 != null) {
            obj = bVar3.f59558a.f59557a.get(p175i3.c.f59559a);
            if (obj == null) {
                obj2 = null;
            } else {
                obj2 = obj;
            }
            list = (List) obj2;
            if (list != null) {
                remoteViews.setContentDescription(i16, p042bi.v.j0(list, null, null, null, null, 63));
            }
        }
        i13 = a.f27923a[((X2.G) f16.f62969a).ordinal()];
        if (i13 != 1) {
            i14 = i12;
        } else if (i13 != 2) {
            i14 = i11;
        } else {
            if (i13 == 3) {
                throw new p020ai.n();
            }
            i14 = 8;
        }
        remoteViews.setViewVisibility(i16, i14);
    }

    public static final void b(Context context, RemoteViews remoteViews, p135g3.r rVar, int i10) {
        p254m3.b bVar = rVar.f58581a;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            if (i11 >= 33 || !p042bi.o.t(m3.b.e.f65081a, p254m3.b.C0770b.f65079a).contains(bVar)) {
                C2783v.b(remoteViews, i10, bVar);
                return;
            }
            return;
        }
        if (p042bi.o.t(m3.b.e.f65081a, m3.b.c.f65080a, p254m3.b.C0770b.f65079a).contains(D0.e(bVar, context))) {
            return;
        }
        throw new IllegalArgumentException("Using a height of " + bVar + " requires a complex layout before API 31");
    }

    public static final void c(Context context, RemoteViews remoteViews, p135g3.E e10, int i10) {
        p254m3.b bVar = e10.f58545a;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            if (i11 >= 33 || !p042bi.o.t(m3.b.e.f65081a, p254m3.b.C0770b.f65079a).contains(bVar)) {
                C2783v.c(remoteViews, i10, bVar);
                return;
            }
            return;
        }
        if (p042bi.o.t(m3.b.e.f65081a, m3.b.c.f65080a, p254m3.b.C0770b.f65079a).contains(D0.e(bVar, context))) {
            return;
        }
        throw new IllegalArgumentException("Using a width of " + bVar + " requires a complex layout before API 31");
    }

    public static final boolean d(p254m3.b bVar) {
        if ((bVar instanceof m3.b.a) || (bVar instanceof m3.b.d)) {
            return true;
        }
        if (kotlin.jvm.internal.l.c(bVar, p254m3.b.C0770b.f65079a) || kotlin.jvm.internal.l.c(bVar, m3.b.c.f65080a) || kotlin.jvm.internal.l.c(bVar, m3.b.e.f65081a) || bVar == null) {
            return false;
        }
        throw new p020ai.n();
    }
}
