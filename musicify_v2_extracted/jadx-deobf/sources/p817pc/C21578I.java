package p817pc;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mc.C20609F;
import mc.C20618O;
import mc.InterfaceC20626a;
import p048C4.C0558f;
import p151H0.C1853i;
import p292Nj.InterfaceC4052G;
import p295O1.C4292f;
import p480X2.C7593D;
import p480X2.C7598a;
import p480X2.C7602e;
import p480X2.C7607j;
import p480X2.InterfaceC7594E;
import p480X2.InterfaceC7601d;
import p480X2.InterfaceC7616s;
import p520Z2.C8063H;
import p651g3.C18637B;
import p651g3.C18646f;
import p651g3.C18660t;
import p759m3.C20572d;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: pc.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21578I {

    /* JADX INFO: renamed from: pc.I$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.composables.ImageViewKt$ImageView$2$1", m24904f = "ImageView.kt", m24905l = {141, C13449BR.frequencyTxt}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC25623t0 f70053a;

        /* JADX INFO: renamed from: b */
        public int f70054b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f70055c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Context f70056d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ float f70057e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ float f70058f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ int f70059g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC25623t0<Bitmap> f70060h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Context context, float f10, float f11, int i10, InterfaceC25623t0<Bitmap> interfaceC25623t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f70055c = str;
            this.f70056d = context;
            this.f70057e = f10;
            this.f70058f = f11;
            this.f70059g = i10;
            this.f70060h = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f70055c, this.f70056d, this.f70057e, this.f70058f, this.f70059g, this.f70060h, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005c  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            if (r13 == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            InterfaceC25623t0<Bitmap> interfaceC25623t0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f70054b;
            InterfaceC25623t0<Bitmap> interfaceC25623t1 = this.f70060h;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC25623t0 = this.f70053a;
                    C8541r.m11034b(obj);
                    aVar = this;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC25623t1 = this.f70053a;
                    C8541r.m11034b(obj);
                }
                interfaceC25623t1.setValue((Bitmap) obj);
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC25623t1.setValue(null);
            String str = this.f70055c;
            if (str == null || str.length() == 0) {
                aVar = this;
                if (interfaceC25623t1.getValue() == null) {
                    C20618O c20618o = C20618O.f66915a;
                    aVar.f70053a = interfaceC25623t1;
                    aVar.f70054b = 2;
                    obj = c20618o.m27188o(aVar.f70056d, aVar.f70057e, aVar.f70059g, aVar.f70058f, false, aVar);
                }
                return Unit.f64582a;
            }
            C20618O c20618o2 = C20618O.f66915a;
            this.f70053a = interfaceC25623t1;
            this.f70054b = 1;
            aVar = this;
            obj = C20618O.m27184n(c20618o2, this.f70056d, this.f70057e, this.f70055c, this.f70058f, aVar, 16);
            if (obj != enumC18475a) {
                interfaceC25623t0 = interfaceC25623t1;
            }
            return enumC18475a;
            interfaceC25623t0.setValue((Bitmap) obj);
            if (interfaceC25623t1.getValue() == null) {
                C20618O c20618o3 = C20618O.f66915a;
                aVar.f70053a = interfaceC25623t1;
                aVar.f70054b = 2;
                obj = c20618o3.m27188o(aVar.f70056d, aVar.f70057e, aVar.f70059g, aVar.f70058f, false, aVar);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: pc.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f70061a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC7594E f70062b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f70063c;

        public b(float f10, InterfaceC7594E interfaceC7594E, String str) {
            this.f70061a = f10;
            this.f70062b = interfaceC7594E;
            this.f70063c = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C7593D.m10093a(this.f70062b, this.f70063c, C8063H.m10616a(C18637B.m24768a(C18637B.m24770c(InterfaceC7616s.a.f25880a)), this.f70061a), 0, null, interfaceC25604n2, 0, 16);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: pc.I$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f70064a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC7594E f70065b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f70066c;

        public c(float f10, InterfaceC7594E interfaceC7594E, String str) {
            this.f70064a = f10;
            this.f70065b = interfaceC7594E;
            this.f70066c = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C7593D.m10093a(this.f70065b, this.f70066c, C18637B.m24772e(InterfaceC7616s.a.f25880a, this.f70064a), 0, null, interfaceC25604n2, 0, 24);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28281a(float f10, final InterfaceC20626a entity, InterfaceC25604n interfaceC25604n, final int i10) {
        C4292f c4292f;
        final float f11;
        C19981l.m26525g(entity, "entity");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1089004097);
        int i11 = (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(entity) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f11 = f10;
        } else {
            if ((entity instanceof C20609F) && ((C20609F) entity).f66869d.getContentType() == 6) {
                float f12 = 2;
                c4292f = new C4292f((f10 - ((Build.VERSION.SDK_INT > 30 ? C21181b.f68981B : 0) * f12)) / f12);
            } else {
                c4292f = null;
            }
            f11 = f10;
            m28282b(null, f11, entity.getArtworkUrl(), m28284d(entity), c4292f, null, c25613qMo31819i, (i11 << 3) & 112, 33);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(f11, entity, i10) { // from class: pc.H

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ float f70051a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC20626a f70052b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C21578I.m28281a(this.f70051a, this.f70052b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0114  */
    /* JADX WARN: Code duplicated, block: B:81:0x0116  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c  */
    /* JADX WARN: Code duplicated, block: B:85:0x012e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0136 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x016a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0170  */
    /* JADX WARN: Code duplicated, block: B:97:0x0177  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m28282b(InterfaceC7616s interfaceC7616s, final float f10, final String str, int i10, final C4292f c4292f, String str2, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        InterfaceC7616s interfaceC7616s2;
        int i13;
        String str3;
        InterfaceC7616s interfaceC7616s3;
        Context context;
        boolean z10;
        float f11;
        float f12;
        float fM27875a;
        float f13;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC25623t0 interfaceC25623t0;
        float f14;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objMo31795A2;
        float f15;
        float f16;
        InterfaceC25623t0 interfaceC25623t1;
        final int i14;
        Bitmap bitmap;
        InterfaceC7594E c7598a;
        C25613q c25613q;
        final InterfaceC7616s interfaceC7616s4;
        final String str4;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(326803023);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
            interfaceC7616s2 = interfaceC7616s;
        } else if ((i11 & 6) == 0) {
            interfaceC7616s2 = interfaceC7616s;
            i13 = (c25613qMo31819i.mo31809O(interfaceC7616s2) ? 4 : 2) | i11;
        } else {
            interfaceC7616s2 = interfaceC7616s;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31809O(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c4292f) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i16 = i12 & 32;
        if (i16 == 0) {
            if ((196608 & i11) == 0) {
                str3 = str2;
                i13 |= c25613qMo31819i.mo31809O(str3) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((74899 & i13) == 74898 || !c25613qMo31819i.mo31820j()) {
                if (i15 != 0) {
                    interfaceC7616s3 = InterfaceC7616s.a.f25880a;
                } else {
                    interfaceC7616s3 = interfaceC7616s2;
                }
                if (i16 != 0) {
                    str3 = null;
                }
                context = (Context) c25613qMo31819i.mo31835y(C7607j.f25862b);
                if (Build.VERSION.SDK_INT > 30) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    f11 = C21181b.f68981B;
                } else {
                    f11 = 0;
                }
                f12 = f10 - (2 * f11);
                if (c4292f != null) {
                    fM27875a = c4292f.f14580a;
                } else {
                    fM27875a = C21181b.m27875a(f10);
                }
                f13 = fM27875a + f11;
                c25613qMo31819i.mo31810P(-1427012447);
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1093h(null);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                f14 = f11;
                Object[] objArr = {str, Integer.valueOf(i10), new C4292f(f12), new C4292f(fM27875a)};
                c25613qMo31819i.mo31810P(-1427008203);
                if ((i13 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean zMo31797C = z11 | c25613qMo31819i.mo31797C(context) | c25613qMo31819i.mo31814d(f12) | c25613qMo31819i.mo31814d(fM27875a);
                if ((i13 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | zMo31797C;
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (!z13 || objMo31795A2 == c26305a) {
                    f15 = fM27875a;
                    f16 = f13;
                    interfaceC25623t1 = interfaceC25623t0;
                    a aVar = new a(str, context, f12, f15, i10, interfaceC25623t1, null);
                    i14 = i10;
                    c25613qMo31819i.mo31830t(aVar);
                    objMo31795A2 = aVar;
                } else {
                    f15 = fM27875a;
                    f16 = f13;
                    interfaceC25623t1 = interfaceC25623t0;
                    i14 = i10;
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31755h(objArr, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                bitmap = (Bitmap) interfaceC25623t1.getValue();
                if (bitmap != null) {
                    c7598a = new C7602e(bitmap);
                } else {
                    c7598a = new C7598a(i14);
                }
                if (z10) {
                    c25613qMo31819i.mo31810P(-1286982876);
                    c25613q = c25613qMo31819i;
                    C18646f.m24781a(C18660t.m24787b(C8063H.m10616a(C18637B.m24772e(interfaceC7616s3, f10), f16).mo10110d(new InterfaceC7601d.a(new C20572d(R.color.appwidget_image_outline_color))), f14), null, C1853i.m3073c(367962806, true, new b(f15, c7598a, str3), c25613qMo31819i), c25613q, C13449BR.showDescription, 2);
                    c25613q.m31917Y(false);
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31810P(-1286408477);
                    C18646f.m24781a(C18637B.m24775h(interfaceC7616s3), null, C1853i.m3073c(-1041027955, true, new c(f10, c7598a, str3), c25613q), c25613q, C13449BR.showDescription, 2);
                    c25613q.m31917Y(false);
                }
                interfaceC7616s4 = interfaceC7616s3;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC7616s4 = interfaceC7616s2;
                i14 = i10;
                c25613q = c25613qMo31819i;
            }
            str4 = str3;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: pc.G
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        String str5 = str4;
                        C21578I.m28282b(interfaceC7616s4, f10, str, i14, c4292f, str5, (InterfaceC25604n) obj, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 196608;
        str3 = str2;
        if ((74899 & i13) == 74898) {
            if (i15 != 0) {
                interfaceC7616s3 = InterfaceC7616s.a.f25880a;
            } else {
                interfaceC7616s3 = interfaceC7616s2;
            }
            if (i16 != 0) {
                str3 = null;
            }
            context = (Context) c25613qMo31819i.mo31835y(C7607j.f25862b);
            if (Build.VERSION.SDK_INT > 30) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                f11 = C21181b.f68981B;
            } else {
                f11 = 0;
            }
            f12 = f10 - (2 * f11);
            if (c4292f != null) {
                fM27875a = c4292f.f14580a;
            } else {
                fM27875a = C21181b.m27875a(f10);
            }
            f13 = fM27875a + f11;
            c25613qMo31819i.mo31810P(-1427012447);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            f14 = f11;
            Object[] objArr2 = {str, Integer.valueOf(i10), new C4292f(f12), new C4292f(fM27875a)};
            c25613qMo31819i.mo31810P(-1427008203);
            if ((i13 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean zMo31797C2 = z11 | c25613qMo31819i.mo31797C(context) | c25613qMo31819i.mo31814d(f12) | c25613qMo31819i.mo31814d(fM27875a);
            if ((i13 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | zMo31797C2;
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z13) {
                f15 = fM27875a;
                f16 = f13;
                interfaceC25623t1 = interfaceC25623t0;
                a aVar2 = new a(str, context, f12, f15, i10, interfaceC25623t1, null);
                i14 = i10;
                c25613qMo31819i.mo31830t(aVar2);
                objMo31795A2 = aVar2;
            } else {
                f15 = fM27875a;
                f16 = f13;
                interfaceC25623t1 = interfaceC25623t0;
                a aVar3 = new a(str, context, f12, f15, i10, interfaceC25623t1, null);
                i14 = i10;
                c25613qMo31819i.mo31830t(aVar3);
                objMo31795A2 = aVar3;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31755h(objArr2, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            bitmap = (Bitmap) interfaceC25623t1.getValue();
            if (bitmap != null) {
                c7598a = new C7602e(bitmap);
            } else {
                c7598a = new C7598a(i14);
            }
            if (z10) {
                c25613qMo31819i.mo31810P(-1286982876);
                c25613q = c25613qMo31819i;
                C18646f.m24781a(C18660t.m24787b(C8063H.m10616a(C18637B.m24772e(interfaceC7616s3, f10), f16).mo10110d(new InterfaceC7601d.a(new C20572d(R.color.appwidget_image_outline_color))), f14), null, C1853i.m3073c(367962806, true, new b(f15, c7598a, str3), c25613qMo31819i), c25613q, C13449BR.showDescription, 2);
                c25613q.m31917Y(false);
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(-1286408477);
                C18646f.m24781a(C18637B.m24775h(interfaceC7616s3), null, C1853i.m3073c(-1041027955, true, new c(f10, c7598a, str3), c25613q), c25613q, C13449BR.showDescription, 2);
                c25613q.m31917Y(false);
            }
            interfaceC7616s4 = interfaceC7616s3;
        } else {
            if (i15 != 0) {
                interfaceC7616s3 = InterfaceC7616s.a.f25880a;
            } else {
                interfaceC7616s3 = interfaceC7616s2;
            }
            if (i16 != 0) {
                str3 = null;
            }
            context = (Context) c25613qMo31819i.mo31835y(C7607j.f25862b);
            if (Build.VERSION.SDK_INT > 30) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                f11 = C21181b.f68981B;
            } else {
                f11 = 0;
            }
            f12 = f10 - (2 * f11);
            if (c4292f != null) {
                fM27875a = c4292f.f14580a;
            } else {
                fM27875a = C21181b.m27875a(f10);
            }
            f13 = fM27875a + f11;
            c25613qMo31819i.mo31810P(-1427012447);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            f14 = f11;
            Object[] objArr3 = {str, Integer.valueOf(i10), new C4292f(f12), new C4292f(fM27875a)};
            c25613qMo31819i.mo31810P(-1427008203);
            if ((i13 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean zMo31797C3 = z11 | c25613qMo31819i.mo31797C(context) | c25613qMo31819i.mo31814d(f12) | c25613qMo31819i.mo31814d(fM27875a);
            if ((i13 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | zMo31797C3;
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z13) {
                f15 = fM27875a;
                f16 = f13;
                interfaceC25623t1 = interfaceC25623t0;
                a aVar4 = new a(str, context, f12, f15, i10, interfaceC25623t1, null);
                i14 = i10;
                c25613qMo31819i.mo31830t(aVar4);
                objMo31795A2 = aVar4;
            } else {
                f15 = fM27875a;
                f16 = f13;
                interfaceC25623t1 = interfaceC25623t0;
                a aVar5 = new a(str, context, f12, f15, i10, interfaceC25623t1, null);
                i14 = i10;
                c25613qMo31819i.mo31830t(aVar5);
                objMo31795A2 = aVar5;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31755h(objArr3, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            bitmap = (Bitmap) interfaceC25623t1.getValue();
            if (bitmap != null) {
                c7598a = new C7602e(bitmap);
            } else {
                c7598a = new C7598a(i14);
            }
            if (z10) {
                c25613qMo31819i.mo31810P(-1286982876);
                c25613q = c25613qMo31819i;
                C18646f.m24781a(C18660t.m24787b(C8063H.m10616a(C18637B.m24772e(interfaceC7616s3, f10), f16).mo10110d(new InterfaceC7601d.a(new C20572d(R.color.appwidget_image_outline_color))), f14), null, C1853i.m3073c(367962806, true, new b(f15, c7598a, str3), c25613qMo31819i), c25613q, C13449BR.showDescription, 2);
                c25613q.m31917Y(false);
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(-1286408477);
                C18646f.m24781a(C18637B.m24775h(interfaceC7616s3), null, C1853i.m3073c(-1041027955, true, new c(f10, c7598a, str3), c25613q), c25613q, C13449BR.showDescription, 2);
                c25613q.m31917Y(false);
            }
            interfaceC7616s4 = interfaceC7616s3;
        }
        str4 = str3;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: pc.G
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    String str5 = str4;
                    C21578I.m28282b(interfaceC7616s4, f10, str, i14, c4292f, str5, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m28283c(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        int contentType = mediaEntity.getContentType();
        if (contentType == 4 && (mediaEntity instanceof Playlist) && mediaEntity.isSmart()) {
            return R.drawable.placeholder_smartplaylist;
        }
        if (contentType == 4) {
            return R.drawable.placeholder_emptyplaylist;
        }
        if (contentType == 6) {
            return R.drawable.placeholder_artist;
        }
        return (contentType == 2 || contentType == 30) ? R.drawable.placeholder_video : R.drawable.placeholder_music_default_artwork;
    }

    /* JADX INFO: renamed from: d */
    public static final int m28284d(InterfaceC20626a entity) {
        C19981l.m26525g(entity, "entity");
        return m28283c(entity.mo27167a());
    }
}
