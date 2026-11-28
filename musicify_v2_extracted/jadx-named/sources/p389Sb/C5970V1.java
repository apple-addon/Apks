package p389Sb;

import ai.C8541r;
import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0684d;
import p067D1.C0752g;
import p116F7.C1330m;
import p195J3.C2444A;
import p195J3.C2448C;
import p212K.C3046s;
import p212K.InterfaceC3031n;
import p212K.InterfaceC3057v1;
import p292Nj.InterfaceC4052G;
import p293O.C4189X0;
import p294O0.InterfaceC4280i;
import p298O4.C4393z;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p358R1.C4926e;
import p368Rb.C5051F;
import p368Rb.C5068n;
import p368Rb.C5071q;
import p505Y7.C7946e;
import p505Y7.InterfaceC7942a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21240s;
import p824q3.C21845c;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.V1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5970V1 {

    /* JADX INFO: renamed from: Sb.V1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.MotionTextureViewKt$MotionTextureView$1$1", m24904f = "MotionTextureView.kt", m24905l = {94}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f20134a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<C5071q> f20135b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25516D1<Boolean> f20136c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f20137d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20138e;

        /* JADX INFO: renamed from: Sb.V1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26024a<T> implements InterfaceC4866h {
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Pair pair = (Pair) obj;
                C5071q c5071q = (C5071q) pair.component1();
                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                if (c5071q == null) {
                    return Unit.f64582a;
                }
                if (zBooleanValue) {
                    c5071q.mo7363b();
                } else {
                    c5071q.mo7362a();
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC25623t0<C5071q> interfaceC25623t0, InterfaceC25516D1<Boolean> interfaceC25516D1, String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20135b = interfaceC25623t0;
            this.f20136c = interfaceC25516D1;
            this.f20137d = str;
            this.f20138e = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f20135b, this.f20136c, this.f20137d, this.f20138e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f20134a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C5963U1(this.f20135b, 0, this.f20136c));
                C26024a c26024a = new C26024a();
                this.f20134a = 1;
                if (c4877m0M1097l.collect(c26024a, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.V1$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.MotionTextureViewKt$MotionTextureView$3$1$1", m24904f = "MotionTextureView.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21240s<InterfaceC3057v1, Surface, Integer, Integer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC3057v1 f20139a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Surface f20140b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ int f20141c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ int f20142d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C5071q f20143e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25623t0<C5071q> f20144f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ComponentRenderEvent f20145g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC21233l<EnumC5929P1, Unit> f20146h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C5071q c5071q, InterfaceC25623t0<C5071q> interfaceC25623t0, ComponentRenderEvent componentRenderEvent, InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l, Continuation<? super b> continuation) {
            super(5, continuation);
            this.f20143e = c5071q;
            this.f20144f = interfaceC25623t0;
            this.f20145g = componentRenderEvent;
            this.f20146h = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC3057v1 interfaceC3057v1 = this.f20139a;
            Surface surface = this.f20140b;
            int i10 = this.f20141c;
            int i11 = this.f20142d;
            C5071q c5071q = this.f20143e;
            c5071q.m7365d(surface, i10, i11);
            this.f20144f.setValue(c5071q);
            interfaceC3057v1.mo4887b(new C0684d(c5071q, surface, this.f20145g, this.f20146h, this.f20144f));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21240s
        /* JADX INFO: renamed from: k */
        public final Object mo3070k(InterfaceC3057v1 interfaceC3057v1, Surface surface, Integer num, Integer num2, Continuation<? super Unit> continuation) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            C5071q c5071q = this.f20143e;
            ComponentRenderEvent componentRenderEvent = this.f20145g;
            InterfaceC21233l<EnumC5929P1, Unit> interfaceC21233l = this.f20146h;
            b bVar = new b(c5071q, this.f20144f, componentRenderEvent, interfaceC21233l, continuation);
            bVar.f20139a = interfaceC3057v1;
            bVar.f20140b = surface;
            bVar.f20141c = iIntValue;
            bVar.f20142d = iIntValue2;
            return bVar.invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: Sb.V1$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20147a;

        static {
            int[] iArr = new int[EnumC5922O1.values().length];
            try {
                iArr[EnumC5922O1.PlainTexture.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5922O1.ExternalSurface.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20147a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0193  */
    /* JADX WARN: Code duplicated, block: B:103:0x019c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:119:0x0211  */
    /* JADX WARN: Code duplicated, block: B:120:0x0213  */
    /* JADX WARN: Code duplicated, block: B:123:0x0227  */
    /* JADX WARN: Code duplicated, block: B:124:0x0229  */
    /* JADX WARN: Code duplicated, block: B:128:0x0234  */
    /* JADX WARN: Code duplicated, block: B:131:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x023e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0264  */
    /* JADX WARN: Code duplicated, block: B:138:0x026d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0284  */
    /* JADX WARN: Code duplicated, block: B:145:0x02be  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x015b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0185  */
    /* JADX WARN: Code duplicated, block: B:96:0x0187  */
    /* JADX WARN: Code duplicated, block: B:99:0x0191  */
    /* JADX INFO: renamed from: a */
    public static final void m8369a(final InterfaceC4280i interfaceC4280i, final String videoAssetUrl, final String str, final String str2, final String str3, EnumC5922O1 enumC5922O1, InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        EnumC5922O1 enumC5922O2;
        int i13;
        InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l2;
        int i14;
        EnumC5922O1 enumC5922O3;
        final InterfaceC7942a interfaceC7942a;
        int i15;
        boolean z10;
        int i16;
        boolean z11;
        boolean z12;
        InterfaceC25604n.a.C26305a c26305a;
        Object obj;
        final ComponentRenderEvent componentRenderEvent;
        Object objM3855d;
        InterfaceC25623t0 interfaceC25623t0;
        InterfaceC25623t0 interfaceC25623t0M1089c;
        InterfaceC21222a interfaceC21222a;
        boolean zMo31809O;
        Object objMo31795A;
        InterfaceC25516D1 interfaceC25516D1;
        int i17;
        boolean z13;
        int i18;
        boolean z14;
        boolean z15;
        Object objMo31795A2;
        int i19;
        boolean z16;
        final InterfaceC25623t0 interfaceC25623t1;
        int i20;
        Object objMo31795A3;
        InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l3;
        C25613q c25613q;
        C25613q c25613q2;
        final EnumC5922O1 enumC5922O4;
        final InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l4;
        SimpleMediaPlayerController simpleMediaPlayerControllerMo31795A;
        final SimpleMediaPlayerController simpleMediaPlayerController;
        boolean z17;
        boolean z18;
        boolean z19;
        Object objMo31795A4;
        boolean z20;
        final InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l5;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(videoAssetUrl, "videoAssetUrl");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1639814749);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(videoAssetUrl) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str2) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i21 = i11 & 32;
        if (i21 == 0) {
            if ((196608 & i10) == 0) {
                enumC5922O2 = enumC5922O1;
                i12 |= c25613qMo31819i.mo31809O(enumC5922O2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 = i11 & 64;
            if (i13 != 0) {
                i12 |= 1572864;
                interfaceC21233l2 = interfaceC21233l;
            } else {
                interfaceC21233l2 = interfaceC21233l;
                if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i12 |= i14;
                }
            }
            if ((i12 & 599187) == 599186 || !c25613qMo31819i.mo31820j()) {
                if (i21 != 0) {
                    enumC5922O3 = EnumC5922O1.ExternalSurface;
                } else {
                    enumC5922O3 = enumC5922O2;
                }
                if (i13 != 0) {
                    interfaceC21233l2 = null;
                }
                interfaceC7942a = (InterfaceC7942a) c25613qMo31819i.mo31835y(C5068n.f17231j);
                c25613qMo31819i.mo31810P(1284809029);
                i15 = i12 & 7168;
                if (i15 == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i16 = i12 & 112;
                if (i16 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z10 | z11;
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (!z12 || objMo31795A5 == c26305a) {
                    ComponentRenderEvent componentRenderEvent2 = new ComponentRenderEvent(str2, str3);
                    componentRenderEvent2.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                    c25613qMo31819i.mo31830t(componentRenderEvent2);
                    obj = componentRenderEvent2;
                } else {
                    obj = objMo31795A5;
                }
                componentRenderEvent = (ComponentRenderEvent) obj;
                objM3855d = C2448C.m3855d(1284838460, c25613qMo31819i, false);
                if (objM3855d == c26305a) {
                    objM3855d = C0558f.m1093h(null);
                    c25613qMo31819i.mo31830t(objM3855d);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objM3855d;
                c25613qMo31819i.m31917Y(false);
                interfaceC25623t0M1089c = C0558f.m1089c(((InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a)).getLifecycle().mo12771c(), c25613qMo31819i);
                interfaceC21222a = (InterfaceC21222a) c25613qMo31819i.mo31835y(C5068n.f17235n);
                c25613qMo31819i.mo31810P(1284867239);
                zMo31809O = c25613qMo31819i.mo31809O(interfaceC21222a);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1091f(new C5051F(interfaceC21222a, 1, interfaceC25623t0M1089c));
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                Unit unit = Unit.f64582a;
                c25613qMo31819i.mo31810P(1284885509);
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25516D1);
                i17 = i12 & 896;
                if (i17 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z21 = zMo31809O2 | z13;
                i18 = i12;
                if (i15 == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z21 | z14;
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (!z15 || objMo31795A2 == c26305a) {
                    i19 = i17;
                    z16 = false;
                    objMo31795A2 = new a(interfaceC25623t0, interfaceC25516D1, str, str2, null);
                    interfaceC25623t1 = interfaceC25623t0;
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    i19 = i17;
                    interfaceC25623t1 = interfaceC25623t0;
                    z16 = false;
                }
                c25613qMo31819i.m31917Y(z16);
                C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                i20 = c.f20147a[enumC5922O3.ordinal()];
                if (i20 == 1) {
                    InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l6 = interfaceC21233l2;
                    boolean z22 = z16;
                    c25613qMo31819i.mo31810P(1177288485);
                    c25613qMo31819i.mo31810P(1284919876);
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (objMo31795A3 == c26305a) {
                        objMo31795A3 = new C0752g(interfaceC25623t1, 3);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(z22);
                    int i22 = i18 >> 3;
                    interfaceC21233l3 = interfaceC21233l6;
                    C25613q c25613q3 = c25613qMo31819i;
                    m8370b(interfaceC4280i, str, componentRenderEvent, interfaceC7942a, videoAssetUrl, interfaceC21233l3, (InterfaceC21233l) objMo31795A3, c25613q3, (i18 & 14) | 1572864 | (i22 & 112) | ((i18 << 9) & 57344) | (i22 & 458752));
                    c25613q3.m31917Y(z22);
                    c25613q = c25613q3;
                } else {
                    if (i20 != 2) {
                        throw C2444A.m3845a(1284902846, c25613qMo31819i, z16);
                    }
                    c25613qMo31819i.mo31810P(1177957961);
                    c25613qMo31819i.mo31810P(1284924045);
                    simpleMediaPlayerControllerMo31795A = c25613qMo31819i.mo31795A();
                    if (simpleMediaPlayerControllerMo31795A == c26305a) {
                        C7946e.f27167a.getClass();
                        simpleMediaPlayerControllerMo31795A = C7946e.f27168b.mo30512a();
                        if (simpleMediaPlayerControllerMo31795A == null) {
                            simpleMediaPlayerControllerMo31795A = new SimpleMediaPlayerController();
                        }
                        c25613qMo31819i.mo31830t(simpleMediaPlayerControllerMo31795A);
                    }
                    simpleMediaPlayerController = (SimpleMediaPlayerController) simpleMediaPlayerControllerMo31795A;
                    c25613qMo31819i.m31917Y(z16);
                    c25613qMo31819i.mo31810P(1284929738);
                    boolean zMo31797C = c25613qMo31819i.mo31797C(simpleMediaPlayerController);
                    if (i16 == 32) {
                        z17 = true;
                    } else {
                        z17 = z16;
                    }
                    boolean zMo31797C2 = zMo31797C | z17 | c25613qMo31819i.mo31797C(interfaceC7942a) | c25613qMo31819i.mo31797C(componentRenderEvent);
                    if (i19 == 256) {
                        z18 = true;
                    } else {
                        z18 = z16;
                    }
                    z19 = ((i18 & 3670016) != 1048576 ? z16 : true) | zMo31797C2 | z18;
                    objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (!z19 || objMo31795A4 == c26305a) {
                        z20 = z16;
                        interfaceC21233l5 = interfaceC21233l2;
                        InterfaceC21233l interfaceC21233l7 = new InterfaceC21233l() { // from class: Sb.Q1
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                InterfaceC3031n AndroidEmbeddedExternalSurface = (InterfaceC3031n) obj2;
                                C19981l.m26525g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                                InterfaceC21233l interfaceC21233l8 = interfaceC21233l5;
                                C4393z c4393z = new C4393z(interfaceC21233l8, 1);
                                String str4 = str;
                                SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                                String str5 = videoAssetUrl;
                                InterfaceC7942a interfaceC7942a2 = interfaceC7942a;
                                ComponentRenderEvent componentRenderEvent3 = componentRenderEvent;
                                AndroidEmbeddedExternalSurface.mo4778a(new C5970V1.b(new C5071q(simpleMediaPlayerController2, str5, interfaceC7942a2, componentRenderEvent3, str4, c4393z), interfaceC25623t1, componentRenderEvent3, interfaceC21233l8, null));
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(interfaceC21233l7);
                        objMo31795A4 = interfaceC21233l7;
                    } else {
                        z20 = z16;
                        interfaceC21233l5 = interfaceC21233l2;
                    }
                    c25613qMo31819i.m31917Y(z20);
                    C3046s.m4871a(interfaceC4280i, z20, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, i18 & 14);
                    c25613qMo31819i.m31917Y(z20);
                    interfaceC21233l3 = interfaceC21233l5;
                    c25613q = c25613qMo31819i;
                }
                c25613q2 = c25613q;
                enumC5922O4 = enumC5922O3;
                interfaceC21233l4 = interfaceC21233l3;
            } else {
                c25613qMo31819i.mo31803I();
                enumC5922O4 = enumC5922O2;
                c25613q2 = c25613qMo31819i;
                interfaceC21233l4 = interfaceC21233l2;
            }
            c25550s0M31919a0 = c25613q2.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.R1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        String str4 = str3;
                        InterfaceC21233l interfaceC21233l8 = interfaceC21233l4;
                        C5970V1.m8369a(interfaceC4280i, videoAssetUrl, str, str2, str4, enumC5922O4, interfaceC21233l8, (InterfaceC25604n) obj2, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 196608;
        enumC5922O2 = enumC5922O1;
        i13 = i11 & 64;
        if (i13 != 0) {
            i12 |= 1572864;
            interfaceC21233l2 = interfaceC21233l;
        } else {
            interfaceC21233l2 = interfaceC21233l;
            if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i12 |= i14;
            }
        }
        if ((i12 & 599187) == 599186) {
            if (i21 != 0) {
                enumC5922O3 = EnumC5922O1.ExternalSurface;
            } else {
                enumC5922O3 = enumC5922O2;
            }
            if (i13 != 0) {
                interfaceC21233l2 = null;
            }
            interfaceC7942a = (InterfaceC7942a) c25613qMo31819i.mo31835y(C5068n.f17231j);
            c25613qMo31819i.mo31810P(1284809029);
            i15 = i12 & 7168;
            if (i15 == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            i16 = i12 & 112;
            if (i16 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z10 | z11;
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (z12) {
                ComponentRenderEvent componentRenderEvent3 = new ComponentRenderEvent(str2, str3);
                componentRenderEvent3.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                c25613qMo31819i.mo31830t(componentRenderEvent3);
                obj = componentRenderEvent3;
            } else {
                ComponentRenderEvent componentRenderEvent4 = new ComponentRenderEvent(str2, str3);
                componentRenderEvent4.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                c25613qMo31819i.mo31830t(componentRenderEvent4);
                obj = componentRenderEvent4;
            }
            componentRenderEvent = (ComponentRenderEvent) obj;
            objM3855d = C2448C.m3855d(1284838460, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1093h(null);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objM3855d;
            c25613qMo31819i.m31917Y(false);
            interfaceC25623t0M1089c = C0558f.m1089c(((InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a)).getLifecycle().mo12771c(), c25613qMo31819i);
            interfaceC21222a = (InterfaceC21222a) c25613qMo31819i.mo31835y(C5068n.f17235n);
            c25613qMo31819i.mo31810P(1284867239);
            zMo31809O = c25613qMo31819i.mo31809O(interfaceC21222a);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                objMo31795A = C0558f.m1091f(new C5051F(interfaceC21222a, 1, interfaceC25623t0M1089c));
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = C0558f.m1091f(new C5051F(interfaceC21222a, 1, interfaceC25623t0M1089c));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Unit unit2 = Unit.f64582a;
            c25613qMo31819i.mo31810P(1284885509);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC25516D1);
            i17 = i12 & 896;
            if (i17 == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z23 = zMo31809O3 | z13;
            i18 = i12;
            if (i15 == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z23 | z14;
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z15) {
                i19 = i17;
                z16 = false;
                objMo31795A2 = new a(interfaceC25623t0, interfaceC25516D1, str, str2, null);
                interfaceC25623t1 = interfaceC25623t0;
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                i19 = i17;
                z16 = false;
                objMo31795A2 = new a(interfaceC25623t0, interfaceC25516D1, str, str2, null);
                interfaceC25623t1 = interfaceC25623t0;
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(z16);
            C25555V.m31754g(unit2, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            i20 = c.f20147a[enumC5922O3.ordinal()];
            if (i20 == 1) {
                InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l8 = interfaceC21233l2;
                boolean z24 = z16;
                c25613qMo31819i.mo31810P(1177288485);
                c25613qMo31819i.mo31810P(1284919876);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C0752g(interfaceC25623t1, 3);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(z24);
                int i23 = i18 >> 3;
                interfaceC21233l3 = interfaceC21233l8;
                C25613q c25613q4 = c25613qMo31819i;
                m8370b(interfaceC4280i, str, componentRenderEvent, interfaceC7942a, videoAssetUrl, interfaceC21233l3, (InterfaceC21233l) objMo31795A3, c25613q4, (i18 & 14) | 1572864 | (i23 & 112) | ((i18 << 9) & 57344) | (i23 & 458752));
                c25613q4.m31917Y(z24);
                c25613q = c25613q4;
            } else {
                if (i20 != 2) {
                    throw C2444A.m3845a(1284902846, c25613qMo31819i, z16);
                }
                c25613qMo31819i.mo31810P(1177957961);
                c25613qMo31819i.mo31810P(1284924045);
                simpleMediaPlayerControllerMo31795A = c25613qMo31819i.mo31795A();
                if (simpleMediaPlayerControllerMo31795A == c26305a) {
                    C7946e.f27167a.getClass();
                    simpleMediaPlayerControllerMo31795A = C7946e.f27168b.mo30512a();
                    if (simpleMediaPlayerControllerMo31795A == null) {
                        simpleMediaPlayerControllerMo31795A = new SimpleMediaPlayerController();
                    }
                    c25613qMo31819i.mo31830t(simpleMediaPlayerControllerMo31795A);
                }
                simpleMediaPlayerController = (SimpleMediaPlayerController) simpleMediaPlayerControllerMo31795A;
                c25613qMo31819i.m31917Y(z16);
                c25613qMo31819i.mo31810P(1284929738);
                boolean zMo31797C3 = c25613qMo31819i.mo31797C(simpleMediaPlayerController);
                if (i16 == 32) {
                    z17 = true;
                } else {
                    z17 = z16;
                }
                boolean zMo31797C4 = zMo31797C3 | z17 | c25613qMo31819i.mo31797C(interfaceC7942a) | c25613qMo31819i.mo31797C(componentRenderEvent);
                if (i19 == 256) {
                    z18 = true;
                } else {
                    z18 = z16;
                }
                z19 = ((i18 & 3670016) != 1048576 ? z16 : true) | zMo31797C4 | z18;
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (z19) {
                    z20 = z16;
                    interfaceC21233l5 = interfaceC21233l2;
                    InterfaceC21233l interfaceC21233l9 = new InterfaceC21233l() { // from class: Sb.Q1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            InterfaceC3031n AndroidEmbeddedExternalSurface = (InterfaceC3031n) obj2;
                            C19981l.m26525g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                            InterfaceC21233l interfaceC21233l10 = interfaceC21233l5;
                            C4393z c4393z = new C4393z(interfaceC21233l10, 1);
                            String str4 = str;
                            SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                            String str5 = videoAssetUrl;
                            InterfaceC7942a interfaceC7942a2 = interfaceC7942a;
                            ComponentRenderEvent componentRenderEvent5 = componentRenderEvent;
                            AndroidEmbeddedExternalSurface.mo4778a(new C5970V1.b(new C5071q(simpleMediaPlayerController2, str5, interfaceC7942a2, componentRenderEvent5, str4, c4393z), interfaceC25623t1, componentRenderEvent5, interfaceC21233l10, null));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(interfaceC21233l9);
                    objMo31795A4 = interfaceC21233l9;
                } else {
                    z20 = z16;
                    interfaceC21233l5 = interfaceC21233l2;
                    InterfaceC21233l interfaceC21233l10 = new InterfaceC21233l() { // from class: Sb.Q1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            InterfaceC3031n AndroidEmbeddedExternalSurface = (InterfaceC3031n) obj2;
                            C19981l.m26525g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                            InterfaceC21233l interfaceC21233l11 = interfaceC21233l5;
                            C4393z c4393z = new C4393z(interfaceC21233l11, 1);
                            String str4 = str;
                            SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                            String str5 = videoAssetUrl;
                            InterfaceC7942a interfaceC7942a2 = interfaceC7942a;
                            ComponentRenderEvent componentRenderEvent5 = componentRenderEvent;
                            AndroidEmbeddedExternalSurface.mo4778a(new C5970V1.b(new C5071q(simpleMediaPlayerController2, str5, interfaceC7942a2, componentRenderEvent5, str4, c4393z), interfaceC25623t1, componentRenderEvent5, interfaceC21233l11, null));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(interfaceC21233l10);
                    objMo31795A4 = interfaceC21233l10;
                }
                c25613qMo31819i.m31917Y(z20);
                C3046s.m4871a(interfaceC4280i, z20, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, i18 & 14);
                c25613qMo31819i.m31917Y(z20);
                interfaceC21233l3 = interfaceC21233l5;
                c25613q = c25613qMo31819i;
            }
            c25613q2 = c25613q;
            enumC5922O4 = enumC5922O3;
            interfaceC21233l4 = interfaceC21233l3;
        } else {
            if (i21 != 0) {
                enumC5922O3 = EnumC5922O1.ExternalSurface;
            } else {
                enumC5922O3 = enumC5922O2;
            }
            if (i13 != 0) {
                interfaceC21233l2 = null;
            }
            interfaceC7942a = (InterfaceC7942a) c25613qMo31819i.mo31835y(C5068n.f17231j);
            c25613qMo31819i.mo31810P(1284809029);
            i15 = i12 & 7168;
            if (i15 == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            i16 = i12 & 112;
            if (i16 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z10 | z11;
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (z12) {
                ComponentRenderEvent componentRenderEvent5 = new ComponentRenderEvent(str2, str3);
                componentRenderEvent5.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                c25613qMo31819i.mo31830t(componentRenderEvent5);
                obj = componentRenderEvent5;
            } else {
                ComponentRenderEvent componentRenderEvent6 = new ComponentRenderEvent(str2, str3);
                componentRenderEvent6.setComponentPlaceholderAppearTime(System.currentTimeMillis());
                c25613qMo31819i.mo31830t(componentRenderEvent6);
                obj = componentRenderEvent6;
            }
            componentRenderEvent = (ComponentRenderEvent) obj;
            objM3855d = C2448C.m3855d(1284838460, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1093h(null);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objM3855d;
            c25613qMo31819i.m31917Y(false);
            interfaceC25623t0M1089c = C0558f.m1089c(((InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a)).getLifecycle().mo12771c(), c25613qMo31819i);
            interfaceC21222a = (InterfaceC21222a) c25613qMo31819i.mo31835y(C5068n.f17235n);
            c25613qMo31819i.mo31810P(1284867239);
            zMo31809O = c25613qMo31819i.mo31809O(interfaceC21222a);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                objMo31795A = C0558f.m1091f(new C5051F(interfaceC21222a, 1, interfaceC25623t0M1089c));
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = C0558f.m1091f(new C5051F(interfaceC21222a, 1, interfaceC25623t0M1089c));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Unit unit3 = Unit.f64582a;
            c25613qMo31819i.mo31810P(1284885509);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(interfaceC25516D1);
            i17 = i12 & 896;
            if (i17 == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z25 = zMo31809O4 | z13;
            i18 = i12;
            if (i15 == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z25 | z14;
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z15) {
                i19 = i17;
                z16 = false;
                objMo31795A2 = new a(interfaceC25623t0, interfaceC25516D1, str, str2, null);
                interfaceC25623t1 = interfaceC25623t0;
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                i19 = i17;
                z16 = false;
                objMo31795A2 = new a(interfaceC25623t0, interfaceC25516D1, str, str2, null);
                interfaceC25623t1 = interfaceC25623t0;
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(z16);
            C25555V.m31754g(unit3, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            i20 = c.f20147a[enumC5922O3.ordinal()];
            if (i20 == 1) {
                InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l11 = interfaceC21233l2;
                boolean z26 = z16;
                c25613qMo31819i.mo31810P(1177288485);
                c25613qMo31819i.mo31810P(1284919876);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C0752g(interfaceC25623t1, 3);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(z26);
                int i24 = i18 >> 3;
                interfaceC21233l3 = interfaceC21233l11;
                C25613q c25613q5 = c25613qMo31819i;
                m8370b(interfaceC4280i, str, componentRenderEvent, interfaceC7942a, videoAssetUrl, interfaceC21233l3, (InterfaceC21233l) objMo31795A3, c25613q5, (i18 & 14) | 1572864 | (i24 & 112) | ((i18 << 9) & 57344) | (i24 & 458752));
                c25613q5.m31917Y(z26);
                c25613q = c25613q5;
            } else {
                if (i20 != 2) {
                    throw C2444A.m3845a(1284902846, c25613qMo31819i, z16);
                }
                c25613qMo31819i.mo31810P(1177957961);
                c25613qMo31819i.mo31810P(1284924045);
                simpleMediaPlayerControllerMo31795A = c25613qMo31819i.mo31795A();
                if (simpleMediaPlayerControllerMo31795A == c26305a) {
                    C7946e.f27167a.getClass();
                    simpleMediaPlayerControllerMo31795A = C7946e.f27168b.mo30512a();
                    if (simpleMediaPlayerControllerMo31795A == null) {
                        simpleMediaPlayerControllerMo31795A = new SimpleMediaPlayerController();
                    }
                    c25613qMo31819i.mo31830t(simpleMediaPlayerControllerMo31795A);
                }
                simpleMediaPlayerController = (SimpleMediaPlayerController) simpleMediaPlayerControllerMo31795A;
                c25613qMo31819i.m31917Y(z16);
                c25613qMo31819i.mo31810P(1284929738);
                boolean zMo31797C5 = c25613qMo31819i.mo31797C(simpleMediaPlayerController);
                if (i16 == 32) {
                    z17 = true;
                } else {
                    z17 = z16;
                }
                boolean zMo31797C6 = zMo31797C5 | z17 | c25613qMo31819i.mo31797C(interfaceC7942a) | c25613qMo31819i.mo31797C(componentRenderEvent);
                if (i19 == 256) {
                    z18 = true;
                } else {
                    z18 = z16;
                }
                z19 = ((i18 & 3670016) != 1048576 ? z16 : true) | zMo31797C6 | z18;
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (z19) {
                    z20 = z16;
                    interfaceC21233l5 = interfaceC21233l2;
                    InterfaceC21233l interfaceC21233l12 = new InterfaceC21233l() { // from class: Sb.Q1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            InterfaceC3031n AndroidEmbeddedExternalSurface = (InterfaceC3031n) obj2;
                            C19981l.m26525g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                            InterfaceC21233l interfaceC21233l13 = interfaceC21233l5;
                            C4393z c4393z = new C4393z(interfaceC21233l13, 1);
                            String str4 = str;
                            SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                            String str5 = videoAssetUrl;
                            InterfaceC7942a interfaceC7942a2 = interfaceC7942a;
                            ComponentRenderEvent componentRenderEvent7 = componentRenderEvent;
                            AndroidEmbeddedExternalSurface.mo4778a(new C5970V1.b(new C5071q(simpleMediaPlayerController2, str5, interfaceC7942a2, componentRenderEvent7, str4, c4393z), interfaceC25623t1, componentRenderEvent7, interfaceC21233l13, null));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(interfaceC21233l12);
                    objMo31795A4 = interfaceC21233l12;
                } else {
                    z20 = z16;
                    interfaceC21233l5 = interfaceC21233l2;
                    InterfaceC21233l interfaceC21233l13 = new InterfaceC21233l() { // from class: Sb.Q1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            InterfaceC3031n AndroidEmbeddedExternalSurface = (InterfaceC3031n) obj2;
                            C19981l.m26525g(AndroidEmbeddedExternalSurface, "$this$AndroidEmbeddedExternalSurface");
                            InterfaceC21233l interfaceC21233l14 = interfaceC21233l5;
                            C4393z c4393z = new C4393z(interfaceC21233l14, 1);
                            String str4 = str;
                            SimpleMediaPlayerController simpleMediaPlayerController2 = simpleMediaPlayerController;
                            String str5 = videoAssetUrl;
                            InterfaceC7942a interfaceC7942a2 = interfaceC7942a;
                            ComponentRenderEvent componentRenderEvent7 = componentRenderEvent;
                            AndroidEmbeddedExternalSurface.mo4778a(new C5970V1.b(new C5071q(simpleMediaPlayerController2, str5, interfaceC7942a2, componentRenderEvent7, str4, c4393z), interfaceC25623t1, componentRenderEvent7, interfaceC21233l14, null));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(interfaceC21233l13);
                    objMo31795A4 = interfaceC21233l13;
                }
                c25613qMo31819i.m31917Y(z20);
                C3046s.m4871a(interfaceC4280i, z20, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, i18 & 14);
                c25613qMo31819i.m31917Y(z20);
                interfaceC21233l3 = interfaceC21233l5;
                c25613q = c25613qMo31819i;
            }
            c25613q2 = c25613q;
            enumC5922O4 = enumC5922O3;
            interfaceC21233l4 = interfaceC21233l3;
        }
        c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.R1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    String str4 = str3;
                    InterfaceC21233l interfaceC21233l14 = interfaceC21233l4;
                    C5970V1.m8369a(interfaceC4280i, videoAssetUrl, str, str2, str4, enumC5922O4, interfaceC21233l14, (InterfaceC25604n) obj2, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8370b(final InterfaceC4280i interfaceC4280i, final String str, ComponentRenderEvent componentRenderEvent, final InterfaceC7942a interfaceC7942a, final String str2, final InterfaceC21233l interfaceC21233l, final InterfaceC21233l interfaceC21233l2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z10;
        final ComponentRenderEvent componentRenderEvent2 = componentRenderEvent;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1805193893);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(componentRenderEvent2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c25613qMo31819i.mo31809O(interfaceC7942a) : c25613qMo31819i.mo31797C(interfaceC7942a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 1048576 : 524288;
        }
        int i12 = i11;
        if ((599187 & i12) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            c25613qMo31819i.mo31800F(1849286031, str2);
            c25613qMo31819i.mo31810P(1849284967);
            SimpleMediaPlayerController simpleMediaPlayerControllerMo31795A = c25613qMo31819i.mo31795A();
            if (simpleMediaPlayerControllerMo31795A == c26305a) {
                C7946e.f27167a.getClass();
                simpleMediaPlayerControllerMo31795A = C7946e.f27168b.mo30512a();
                if (simpleMediaPlayerControllerMo31795A == null) {
                    simpleMediaPlayerControllerMo31795A = new SimpleMediaPlayerController();
                }
                c25613qMo31819i.mo31830t(simpleMediaPlayerControllerMo31795A);
            }
            SimpleMediaPlayerController simpleMediaPlayerController = (SimpleMediaPlayerController) simpleMediaPlayerControllerMo31795A;
            Object objM3855d = C2448C.m3855d(1849287230, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                z10 = false;
                C5071q c5071q = new C5071q(simpleMediaPlayerController, str2, interfaceC7942a, componentRenderEvent2, str, new C1330m(interfaceC21233l, 2));
                componentRenderEvent2 = componentRenderEvent2;
                c25613qMo31819i.mo31830t(c5071q);
                objM3855d = c5071q;
            } else {
                z10 = false;
            }
            final C5071q c5071q2 = (C5071q) objM3855d;
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(1849301009);
            int i13 = 3670016 & i12;
            boolean zMo31797C = c25613qMo31819i.mo31797C(c5071q2) | (i13 == 1048576 ? true : z10) | c25613qMo31819i.mo31797C(componentRenderEvent2) | ((458752 & i12) == 131072 ? true : z10);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.S1
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        Context context = (Context) obj;
                        C19981l.m26525g(context, "context");
                        TextureView textureView = new TextureView(context);
                        textureView.setOpaque(false);
                        textureView.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC5977W1(c5071q2, interfaceC21233l2, componentRenderEvent2, interfaceC21233l));
                        return textureView;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A;
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(1849359802);
            boolean zMo31797C2 = (i13 == 1048576 ? true : z10) | c25613qMo31819i.mo31797C(c5071q2);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C4189X0(interfaceC21233l2, 1, c5071q2);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(z10);
            C4926e.m7170a(interfaceC21233l3, interfaceC4280i, null, (InterfaceC21233l) objMo31795A2, null, c25613qMo31819i, (i12 << 3) & 112, 20);
            c25613qMo31819i.m31917Y(z10);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.T1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21233l interfaceC21233l4 = interfaceC21233l;
                    InterfaceC21233l interfaceC21233l5 = interfaceC21233l2;
                    C5970V1.m8370b(interfaceC4280i, str, componentRenderEvent2, interfaceC7942a, str2, interfaceC21233l4, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
