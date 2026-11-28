package p389Sb;

import ai.C8541r;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p234L0.C3414g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p296O2.AbstractC4310e;
import p361R4.C5012i;
import p368Rb.C5068n;
import p388Sa.C5776M;
import p388Sa.C5777N;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p712ja.C19374E0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.r2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6132r2 {

    /* JADX INFO: renamed from: Sb.r2$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.PreferenceViewKt$PreferenceView$1$1$1", m24904f = "PreferenceView.kt", m24905l = {46}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f20690a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19374E0 f20691b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC15100b.b f20692c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f20693d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19374E0 c19374e0, AbstractC15100b.b bVar, boolean z10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20691b = c19374e0;
            this.f20692c = bVar;
            this.f20693d = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f20691b, this.f20692c, this.f20693d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f20690a;
            boolean z10 = this.f20693d;
            AbstractC15100b.b bVar = this.f20692c;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19374E0 c19374e0 = this.f20691b;
                    AbstractC4310e.a<Boolean> aVar = ((AbstractC15100b.b.i) bVar).f51365b.f19468a;
                    Boolean boolValueOf = Boolean.valueOf(z10);
                    this.f20690a = 1;
                    if (c19374e0.m25682g(aVar, boolValueOf, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                ((AbstractC15100b.b.i) bVar).f51369f.invoke(Boolean.valueOf(z10));
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String str = ((AbstractC15100b.b.i) bVar).f51365b.f19468a.f14605a;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f20694a;

        public b(String str) {
            this.f20694a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2);
                C23995S5.m30325b(this.f20694a, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131066);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5776M f20695a;

        public c(C5776M c5776m) {
            this.f20695a = c5776m;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C6014b2.m8390a(this.f20695a, null, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5776M f20696a;

        public d(C5776M c5776m) {
            this.f20696a = c5776m;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C6014b2.m8390a(this.f20696a, null, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f20697a;

        public e(String str) {
            this.f20697a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2);
                C23995S5.m30325b(this.f20697a, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131066);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f20698a;

        public f(String str) {
            this.f20698a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2);
                C23995S5.m30325b(this.f20698a, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131066);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC15100b.b f20699a;

        public g(AbstractC15100b.b bVar) {
            this.f20699a = bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                AbstractC15100b.b.a aVar = (AbstractC15100b.b.a) this.f20699a;
                C6160v2.m8450a(aVar.f51316e, aVar.f51317f, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36366E, null, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023a  */
    /* JADX WARN: Code duplicated, block: B:102:0x023e  */
    /* JADX WARN: Code duplicated, block: B:103:0x026d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0271  */
    /* JADX WARN: Code duplicated, block: B:108:0x0287  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:112:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:123:0x031a  */
    /* JADX WARN: Code duplicated, block: B:125:0x031f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0333  */
    /* JADX WARN: Code duplicated, block: B:130:0x0343  */
    /* JADX WARN: Code duplicated, block: B:132:0x034d  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x0103  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:69:0x0118  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x0121  */
    /* JADX WARN: Code duplicated, block: B:75:0x0146  */
    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Code duplicated, block: B:79:0x015e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0161  */
    /* JADX WARN: Code duplicated, block: B:84:0x017e  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x0215  */
    /* JADX WARN: Code duplicated, block: B:99:0x0219  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0146, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m8439a(final AbstractC15100b.b preference, final AbstractC4310e abstractC4310e, final C19374E0 preferencesManager, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC4052G interfaceC4052G;
        InterfaceC4280i interfaceC4280i3;
        Object[] objArr;
        Object objMo31795A2;
        InterfaceC4280i interfaceC4280i4;
        C5776M c5776m;
        C1852h c1852hM3073c;
        String str;
        C1852h c1852hM3073c2;
        Object[] objArr2;
        Object objMo31795A3;
        final InterfaceC4280i interfaceC4280i5;
        C5777N<Boolean> c5777n;
        boolean zBooleanValue;
        int i13;
        Object objMo31795A4;
        Boolean bool;
        C25550S0 c25550s0M31919a0;
        int i14 = 0;
        int i15 = 1;
        C19981l.m26525g(preference, "preference");
        C19981l.m26525g(preferencesManager, "preferencesManager");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1416595280);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(preference) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(abstractC4310e) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(preferencesManager) ? 256 : 128;
        }
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                if (i16 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    C25549S c25549s = C25555V.f87862a;
                    objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
                }
                interfaceC4052G = (InterfaceC4052G) objMo31795A;
                if (preference instanceof AbstractC15100b.b.i) {
                    c25613qMo31819i.mo31810P(-164886916);
                    AbstractC15100b.b.i iVar = (AbstractC15100b.b.i) preference;
                    c5777n = iVar.f51365b;
                    if (abstractC4310e != null || (bool = (Boolean) abstractC4310e.mo6534c(c5777n.f19468a)) == null) {
                        zBooleanValue = c5777n.f19469b.booleanValue();
                    } else {
                        zBooleanValue = bool.booleanValue();
                    }
                    c25613qMo31819i.mo31810P(-1252234655);
                    i13 = ((i12 & 14) != 4 ? 0 : 1) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 1 : 0) | (c25613qMo31819i.mo31797C(preferencesManager) ? 1 : 0);
                    objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (i13 == 0 || objMo31795A4 == c26305a) {
                        objMo31795A4 = new C6118p2(interfaceC4052G, preferencesManager, preference, i14);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
                    C5918N4.m8348a(interfaceC4280i6, zBooleanValue, iVar.f51366c, iVar.f51367d, iVar.f51368e, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, (i12 >> 9) & 14);
                    interfaceC4280i4 = interfaceC4280i6;
                    c25613qMo31819i.m31917Y(false);
                } else if (preference instanceof AbstractC15100b.b.e) {
                    c25613qMo31819i.mo31810P(-163360011);
                    AbstractC15100b.b.e eVar = (AbstractC15100b.b.e) preference;
                    c25613qMo31819i.mo31810P(-1252186919);
                    if ((i12 & 14) == 4) {
                        objArr2 = true;
                    } else {
                        objArr2 = false;
                    }
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (objArr2 == true || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C5012i(preference, i15);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i7 = interfaceC4280i2;
                    C5918N4.m8348a(interfaceC4280i7, eVar.f51344b, eVar.f51345c, eVar.f51346d, eVar.f51347e, (InterfaceC21233l) objMo31795A3, c25613qMo31819i, (i12 >> 9) & 14);
                    interfaceC4280i4 = interfaceC4280i7;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (preference instanceof AbstractC15100b.b.C26191b) {
                        c25613qMo31819i.mo31810P(-162891601);
                        AbstractC15100b.b.C26191b c26191b = (AbstractC15100b.b.C26191b) preference;
                        c25613qMo31819i.mo31810P(-1252165416);
                        str = c26191b.f51324e;
                        if (str == null) {
                            c1852hM3073c2 = null;
                        } else {
                            c1852hM3073c2 = C1853i.m3073c(-1627357195, true, new b(str), c25613qMo31819i);
                        }
                        c25613qMo31819i.m31917Y(false);
                        c25613qMo31819i.mo31810P(-1252153147);
                        C5776M c5776m2 = c26191b.f51325f;
                        C1852h c1852hM3073c3 = c5776m2 != null ? C1853i.m3073c(147034444, true, new c(c5776m2), c25613qMo31819i) : null;
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i8 = interfaceC4280i2;
                        C5952S4.m8363a(interfaceC4280i8, c26191b.f51321b, c26191b.f51322c, c26191b.f51323d, c26191b.f51327h, c26191b.f51328i, c26191b.f51326g, c26191b.f51329j, c1852hM3073c3, c1852hM3073c2, c25613qMo31819i, (i12 >> 9) & 14, 0);
                        interfaceC4280i4 = interfaceC4280i8;
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(false);
                    } else if (preference instanceof AbstractC15100b.b.c) {
                        c25613qMo31819i.mo31810P(-161831308);
                        AbstractC15100b.b.c cVar = (AbstractC15100b.b.c) preference;
                        c25613qMo31819i.mo31810P(-1252135515);
                        c5776m = cVar.f51334f;
                        if (c5776m == null) {
                            c1852hM3073c = null;
                        } else {
                            c1852hM3073c = C1853i.m3073c(-995970859, true, new d(c5776m), c25613qMo31819i);
                        }
                        c25613qMo31819i.m31917Y(false);
                        c25613qMo31819i.mo31810P(-1252130216);
                        String str2 = cVar.f51333e;
                        C1852h c1852hM3073c4 = str2 != null ? C1853i.m3073c(-1849752811, true, new e(str2), c25613qMo31819i) : null;
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i9 = interfaceC4280i2;
                        C6004a0.m8387a(interfaceC4280i9, cVar.f51330b, cVar.f51335g, cVar.f51336h, cVar.f51332d, cVar.f51331c, c1852hM3073c, c1852hM3073c4, cVar.f51337i, c25613qMo31819i, (i12 >> 9) & 14);
                        interfaceC4280i4 = interfaceC4280i9;
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(false);
                    } else if (preference instanceof AbstractC15100b.b.g) {
                        c25613qMo31819i.mo31810P(-160860202);
                        AbstractC15100b.b.g gVar = (AbstractC15100b.b.g) preference;
                        InterfaceC4280i interfaceC4280i10 = interfaceC4280i2;
                        C5839C2.m8320a(interfaceC4280i10, gVar.f51349b, gVar.f51351d, gVar.f51350c, gVar.f51352e, gVar.f51354g, c25613qMo31819i, (i12 >> 9) & 14);
                        interfaceC4280i4 = interfaceC4280i10;
                        c25613qMo31819i.m31917Y(false);
                    } else if (preference instanceof AbstractC15100b.b.h) {
                        c25613qMo31819i.mo31810P(-160464890);
                        AbstractC15100b.b.h hVar = (AbstractC15100b.b.h) preference;
                        InterfaceC4280i interfaceC4280i11 = interfaceC4280i2;
                        C6047f3.m8399a(interfaceC4280i11, hVar.f51355b, hVar.f51359f, hVar.f51356c, hVar.f51360g, hVar.f51361h, hVar.f51362i, hVar.f51363j, hVar.f51357d, hVar.f51364k, c25613qMo31819i, (i12 >> 9) & 14);
                        interfaceC4280i4 = interfaceC4280i11;
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        if (preference instanceof AbstractC15100b.b.a) {
                            c25613qMo31819i.mo31810P(-159759888);
                            AbstractC15100b.b.a aVar = (AbstractC15100b.b.a) preference;
                            c25613qMo31819i.mo31810P(-1252054542);
                            String str3 = aVar.f51318g;
                            C1852h c1852hM3073c5 = str3 != null ? C1853i.m3073c(-367800900, true, new f(str3), c25613qMo31819i) : null;
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i12 = interfaceC4280i2;
                            C5952S4.m8363a(interfaceC4280i12, aVar.f51313b, aVar.f51314c, aVar.f51315d, aVar.f51319h, false, false, aVar.f51320i, C1853i.m3073c(-2034124398, true, new g(preference), c25613qMo31819i), c1852hM3073c5, c25613qMo31819i, ((i12 >> 9) & 14) | 100663296, 0);
                            interfaceC4280i4 = interfaceC4280i12;
                            c25613qMo31819i = c25613qMo31819i;
                            c25613qMo31819i.m31917Y(false);
                        } else {
                            if (preference instanceof AbstractC15100b.b.f) {
                                c25613qMo31819i.mo31810P(-158550423);
                                abstractC4310e.getClass();
                                throw null;
                            }
                            if (preference instanceof AbstractC15100b.b.d) {
                                c25613qMo31819i.mo31810P(-157528663);
                                AbstractC15100b.b.d dVar = (AbstractC15100b.b.d) preference;
                                c25613qMo31819i.mo31810P(-1251997447);
                                if ((i12 & 14) == 4) {
                                    objArr = true;
                                } else {
                                    objArr = false;
                                }
                                objMo31795A2 = c25613qMo31819i.mo31795A();
                                if (objArr == true || objMo31795A2 == c26305a) {
                                    objMo31795A2 = new C3414g(preference, i15);
                                    c25613qMo31819i.mo31830t(objMo31795A2);
                                }
                                c25613qMo31819i.m31917Y(false);
                                interfaceC4280i3 = interfaceC4280i2;
                                C6187z1.m8452a(interfaceC4280i3, dVar.f51338b, dVar.f51339c, dVar.f51340d, dVar.f51341e, dVar.f51342f, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, (i12 >> 9) & 14, 0);
                                c25613qMo31819i = c25613qMo31819i;
                                c25613qMo31819i.m31917Y(false);
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                                if (preference instanceof AbstractC15100b.b.j) {
                                    c25613qMo31819i.mo31810P(-157045559);
                                    AbstractC15100b.b.j jVar = (AbstractC15100b.b.j) preference;
                                    C5985X2.m8382a(null, jVar.f51370b, jVar.f51371c, c25613qMo31819i, 0);
                                    c25613qMo31819i.m31917Y(false);
                                } else {
                                    c25613qMo31819i.mo31810P(-156880577);
                                    c25613qMo31819i.m31917Y(false);
                                }
                            }
                        }
                        interfaceC4280i5 = interfaceC4280i3;
                    }
                }
                interfaceC4280i3 = interfaceC4280i4;
                interfaceC4280i5 = interfaceC4280i3;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC4280i5 = interfaceC4280i2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.q2
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC4280i interfaceC4280i13 = interfaceC4280i5;
                        C6132r2.m8439a(preference, abstractC4310e, preferencesManager, interfaceC4280i13, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 3072;
        interfaceC4280i2 = interfaceC4280i;
        if ((i12 & 1171) == 1170) {
            if (i16 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s2 = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            interfaceC4052G = (InterfaceC4052G) objMo31795A;
            if (preference instanceof AbstractC15100b.b.i) {
                c25613qMo31819i.mo31810P(-164886916);
                AbstractC15100b.b.i iVar2 = (AbstractC15100b.b.i) preference;
                c5777n = iVar2.f51365b;
                if (abstractC4310e != null) {
                    zBooleanValue = c5777n.f19469b.booleanValue();
                } else {
                    zBooleanValue = c5777n.f19469b.booleanValue();
                }
                c25613qMo31819i.mo31810P(-1252234655);
                i13 = ((i12 & 14) != 4 ? 0 : 1) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 1 : 0) | (c25613qMo31819i.mo31797C(preferencesManager) ? 1 : 0);
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (i13 == 0) {
                    objMo31795A4 = new C6118p2(interfaceC4052G, preferencesManager, preference, i14);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                } else {
                    objMo31795A4 = new C6118p2(interfaceC4052G, preferencesManager, preference, i14);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i13 = interfaceC4280i2;
                C5918N4.m8348a(interfaceC4280i13, zBooleanValue, iVar2.f51366c, iVar2.f51367d, iVar2.f51368e, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, (i12 >> 9) & 14);
                interfaceC4280i4 = interfaceC4280i13;
                c25613qMo31819i.m31917Y(false);
            } else if (preference instanceof AbstractC15100b.b.e) {
                c25613qMo31819i.mo31810P(-163360011);
                AbstractC15100b.b.e eVar2 = (AbstractC15100b.b.e) preference;
                c25613qMo31819i.mo31810P(-1252186919);
                if ((i12 & 14) == 4) {
                    objArr2 = true;
                } else {
                    objArr2 = false;
                }
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objArr2 == true) {
                    objMo31795A3 = new C5012i(preference, i15);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    objMo31795A3 = new C5012i(preference, i15);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i14 = interfaceC4280i2;
                C5918N4.m8348a(interfaceC4280i14, eVar2.f51344b, eVar2.f51345c, eVar2.f51346d, eVar2.f51347e, (InterfaceC21233l) objMo31795A3, c25613qMo31819i, (i12 >> 9) & 14);
                interfaceC4280i4 = interfaceC4280i14;
                c25613qMo31819i.m31917Y(false);
            } else {
                if (preference instanceof AbstractC15100b.b.C26191b) {
                    c25613qMo31819i.mo31810P(-162891601);
                    AbstractC15100b.b.C26191b c26191b2 = (AbstractC15100b.b.C26191b) preference;
                    c25613qMo31819i.mo31810P(-1252165416);
                    str = c26191b2.f51324e;
                    if (str == null) {
                        c1852hM3073c2 = null;
                    } else {
                        c1852hM3073c2 = C1853i.m3073c(-1627357195, true, new b(str), c25613qMo31819i);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c25613qMo31819i.mo31810P(-1252153147);
                    C5776M c5776m3 = c26191b2.f51325f;
                    C1852h c1852hM3073c6 = c5776m3 != null ? C1853i.m3073c(147034444, true, new c(c5776m3), c25613qMo31819i) : null;
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i15 = interfaceC4280i2;
                    C5952S4.m8363a(interfaceC4280i15, c26191b2.f51321b, c26191b2.f51322c, c26191b2.f51323d, c26191b2.f51327h, c26191b2.f51328i, c26191b2.f51326g, c26191b2.f51329j, c1852hM3073c6, c1852hM3073c2, c25613qMo31819i, (i12 >> 9) & 14, 0);
                    interfaceC4280i4 = interfaceC4280i15;
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(false);
                } else if (preference instanceof AbstractC15100b.b.c) {
                    c25613qMo31819i.mo31810P(-161831308);
                    AbstractC15100b.b.c cVar2 = (AbstractC15100b.b.c) preference;
                    c25613qMo31819i.mo31810P(-1252135515);
                    c5776m = cVar2.f51334f;
                    if (c5776m == null) {
                        c1852hM3073c = null;
                    } else {
                        c1852hM3073c = C1853i.m3073c(-995970859, true, new d(c5776m), c25613qMo31819i);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c25613qMo31819i.mo31810P(-1252130216);
                    String str4 = cVar2.f51333e;
                    C1852h c1852hM3073c7 = str4 != null ? C1853i.m3073c(-1849752811, true, new e(str4), c25613qMo31819i) : null;
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i16 = interfaceC4280i2;
                    C6004a0.m8387a(interfaceC4280i16, cVar2.f51330b, cVar2.f51335g, cVar2.f51336h, cVar2.f51332d, cVar2.f51331c, c1852hM3073c, c1852hM3073c7, cVar2.f51337i, c25613qMo31819i, (i12 >> 9) & 14);
                    interfaceC4280i4 = interfaceC4280i16;
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(false);
                } else if (preference instanceof AbstractC15100b.b.g) {
                    c25613qMo31819i.mo31810P(-160860202);
                    AbstractC15100b.b.g gVar2 = (AbstractC15100b.b.g) preference;
                    InterfaceC4280i interfaceC4280i17 = interfaceC4280i2;
                    C5839C2.m8320a(interfaceC4280i17, gVar2.f51349b, gVar2.f51351d, gVar2.f51350c, gVar2.f51352e, gVar2.f51354g, c25613qMo31819i, (i12 >> 9) & 14);
                    interfaceC4280i4 = interfaceC4280i17;
                    c25613qMo31819i.m31917Y(false);
                } else if (preference instanceof AbstractC15100b.b.h) {
                    c25613qMo31819i.mo31810P(-160464890);
                    AbstractC15100b.b.h hVar2 = (AbstractC15100b.b.h) preference;
                    InterfaceC4280i interfaceC4280i18 = interfaceC4280i2;
                    C6047f3.m8399a(interfaceC4280i18, hVar2.f51355b, hVar2.f51359f, hVar2.f51356c, hVar2.f51360g, hVar2.f51361h, hVar2.f51362i, hVar2.f51363j, hVar2.f51357d, hVar2.f51364k, c25613qMo31819i, (i12 >> 9) & 14);
                    interfaceC4280i4 = interfaceC4280i18;
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (preference instanceof AbstractC15100b.b.a) {
                        c25613qMo31819i.mo31810P(-159759888);
                        AbstractC15100b.b.a aVar2 = (AbstractC15100b.b.a) preference;
                        c25613qMo31819i.mo31810P(-1252054542);
                        String str5 = aVar2.f51318g;
                        C1852h c1852hM3073c8 = str5 != null ? C1853i.m3073c(-367800900, true, new f(str5), c25613qMo31819i) : null;
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i19 = interfaceC4280i2;
                        C5952S4.m8363a(interfaceC4280i19, aVar2.f51313b, aVar2.f51314c, aVar2.f51315d, aVar2.f51319h, false, false, aVar2.f51320i, C1853i.m3073c(-2034124398, true, new g(preference), c25613qMo31819i), c1852hM3073c8, c25613qMo31819i, ((i12 >> 9) & 14) | 100663296, 0);
                        interfaceC4280i4 = interfaceC4280i19;
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        if (preference instanceof AbstractC15100b.b.f) {
                            c25613qMo31819i.mo31810P(-158550423);
                            abstractC4310e.getClass();
                            throw null;
                        }
                        if (preference instanceof AbstractC15100b.b.d) {
                            c25613qMo31819i.mo31810P(-157528663);
                            AbstractC15100b.b.d dVar2 = (AbstractC15100b.b.d) preference;
                            c25613qMo31819i.mo31810P(-1251997447);
                            if ((i12 & 14) == 4) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (objArr == true) {
                                objMo31795A2 = new C3414g(preference, i15);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            } else {
                                objMo31795A2 = new C3414g(preference, i15);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            c25613qMo31819i.m31917Y(false);
                            interfaceC4280i3 = interfaceC4280i2;
                            C6187z1.m8452a(interfaceC4280i3, dVar2.f51338b, dVar2.f51339c, dVar2.f51340d, dVar2.f51341e, dVar2.f51342f, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, (i12 >> 9) & 14, 0);
                            c25613qMo31819i = c25613qMo31819i;
                            c25613qMo31819i.m31917Y(false);
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                            if (preference instanceof AbstractC15100b.b.j) {
                                c25613qMo31819i.mo31810P(-157045559);
                                AbstractC15100b.b.j jVar2 = (AbstractC15100b.b.j) preference;
                                C5985X2.m8382a(null, jVar2.f51370b, jVar2.f51371c, c25613qMo31819i, 0);
                                c25613qMo31819i.m31917Y(false);
                            } else {
                                c25613qMo31819i.mo31810P(-156880577);
                                c25613qMo31819i.m31917Y(false);
                            }
                        }
                    }
                    interfaceC4280i5 = interfaceC4280i3;
                }
            }
            interfaceC4280i3 = interfaceC4280i4;
            interfaceC4280i5 = interfaceC4280i3;
        } else {
            if (i16 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s3 = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            interfaceC4052G = (InterfaceC4052G) objMo31795A;
            if (preference instanceof AbstractC15100b.b.i) {
                c25613qMo31819i.mo31810P(-164886916);
                AbstractC15100b.b.i iVar3 = (AbstractC15100b.b.i) preference;
                c5777n = iVar3.f51365b;
                if (abstractC4310e != null) {
                    zBooleanValue = c5777n.f19469b.booleanValue();
                } else {
                    zBooleanValue = c5777n.f19469b.booleanValue();
                }
                c25613qMo31819i.mo31810P(-1252234655);
                i13 = ((i12 & 14) != 4 ? 0 : 1) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 1 : 0) | (c25613qMo31819i.mo31797C(preferencesManager) ? 1 : 0);
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (i13 == 0) {
                    objMo31795A4 = new C6118p2(interfaceC4052G, preferencesManager, preference, i14);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                } else {
                    objMo31795A4 = new C6118p2(interfaceC4052G, preferencesManager, preference, i14);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i110 = interfaceC4280i2;
                C5918N4.m8348a(interfaceC4280i110, zBooleanValue, iVar3.f51366c, iVar3.f51367d, iVar3.f51368e, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, (i12 >> 9) & 14);
                interfaceC4280i4 = interfaceC4280i110;
                c25613qMo31819i.m31917Y(false);
            } else if (preference instanceof AbstractC15100b.b.e) {
                c25613qMo31819i.mo31810P(-163360011);
                AbstractC15100b.b.e eVar3 = (AbstractC15100b.b.e) preference;
                c25613qMo31819i.mo31810P(-1252186919);
                if ((i12 & 14) == 4) {
                    objArr2 = true;
                } else {
                    objArr2 = false;
                }
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objArr2 == true) {
                    objMo31795A3 = new C5012i(preference, i15);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    objMo31795A3 = new C5012i(preference, i15);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i111 = interfaceC4280i2;
                C5918N4.m8348a(interfaceC4280i111, eVar3.f51344b, eVar3.f51345c, eVar3.f51346d, eVar3.f51347e, (InterfaceC21233l) objMo31795A3, c25613qMo31819i, (i12 >> 9) & 14);
                interfaceC4280i4 = interfaceC4280i111;
                c25613qMo31819i.m31917Y(false);
            } else {
                if (preference instanceof AbstractC15100b.b.C26191b) {
                    c25613qMo31819i.mo31810P(-162891601);
                    AbstractC15100b.b.C26191b c26191b3 = (AbstractC15100b.b.C26191b) preference;
                    c25613qMo31819i.mo31810P(-1252165416);
                    str = c26191b3.f51324e;
                    if (str == null) {
                        c1852hM3073c2 = null;
                    } else {
                        c1852hM3073c2 = C1853i.m3073c(-1627357195, true, new b(str), c25613qMo31819i);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c25613qMo31819i.mo31810P(-1252153147);
                    C5776M c5776m4 = c26191b3.f51325f;
                    C1852h c1852hM3073c9 = c5776m4 != null ? C1853i.m3073c(147034444, true, new c(c5776m4), c25613qMo31819i) : null;
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i112 = interfaceC4280i2;
                    C5952S4.m8363a(interfaceC4280i112, c26191b3.f51321b, c26191b3.f51322c, c26191b3.f51323d, c26191b3.f51327h, c26191b3.f51328i, c26191b3.f51326g, c26191b3.f51329j, c1852hM3073c9, c1852hM3073c2, c25613qMo31819i, (i12 >> 9) & 14, 0);
                    interfaceC4280i4 = interfaceC4280i112;
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(false);
                } else if (preference instanceof AbstractC15100b.b.c) {
                    c25613qMo31819i.mo31810P(-161831308);
                    AbstractC15100b.b.c cVar3 = (AbstractC15100b.b.c) preference;
                    c25613qMo31819i.mo31810P(-1252135515);
                    c5776m = cVar3.f51334f;
                    if (c5776m == null) {
                        c1852hM3073c = null;
                    } else {
                        c1852hM3073c = C1853i.m3073c(-995970859, true, new d(c5776m), c25613qMo31819i);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c25613qMo31819i.mo31810P(-1252130216);
                    String str6 = cVar3.f51333e;
                    C1852h c1852hM3073c10 = str6 != null ? C1853i.m3073c(-1849752811, true, new e(str6), c25613qMo31819i) : null;
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i113 = interfaceC4280i2;
                    C6004a0.m8387a(interfaceC4280i113, cVar3.f51330b, cVar3.f51335g, cVar3.f51336h, cVar3.f51332d, cVar3.f51331c, c1852hM3073c, c1852hM3073c10, cVar3.f51337i, c25613qMo31819i, (i12 >> 9) & 14);
                    interfaceC4280i4 = interfaceC4280i113;
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(false);
                } else if (preference instanceof AbstractC15100b.b.g) {
                    c25613qMo31819i.mo31810P(-160860202);
                    AbstractC15100b.b.g gVar3 = (AbstractC15100b.b.g) preference;
                    InterfaceC4280i interfaceC4280i114 = interfaceC4280i2;
                    C5839C2.m8320a(interfaceC4280i114, gVar3.f51349b, gVar3.f51351d, gVar3.f51350c, gVar3.f51352e, gVar3.f51354g, c25613qMo31819i, (i12 >> 9) & 14);
                    interfaceC4280i4 = interfaceC4280i114;
                    c25613qMo31819i.m31917Y(false);
                } else if (preference instanceof AbstractC15100b.b.h) {
                    c25613qMo31819i.mo31810P(-160464890);
                    AbstractC15100b.b.h hVar3 = (AbstractC15100b.b.h) preference;
                    InterfaceC4280i interfaceC4280i115 = interfaceC4280i2;
                    C6047f3.m8399a(interfaceC4280i115, hVar3.f51355b, hVar3.f51359f, hVar3.f51356c, hVar3.f51360g, hVar3.f51361h, hVar3.f51362i, hVar3.f51363j, hVar3.f51357d, hVar3.f51364k, c25613qMo31819i, (i12 >> 9) & 14);
                    interfaceC4280i4 = interfaceC4280i115;
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (preference instanceof AbstractC15100b.b.a) {
                        c25613qMo31819i.mo31810P(-159759888);
                        AbstractC15100b.b.a aVar3 = (AbstractC15100b.b.a) preference;
                        c25613qMo31819i.mo31810P(-1252054542);
                        String str7 = aVar3.f51318g;
                        C1852h c1852hM3073c11 = str7 != null ? C1853i.m3073c(-367800900, true, new f(str7), c25613qMo31819i) : null;
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i116 = interfaceC4280i2;
                        C5952S4.m8363a(interfaceC4280i116, aVar3.f51313b, aVar3.f51314c, aVar3.f51315d, aVar3.f51319h, false, false, aVar3.f51320i, C1853i.m3073c(-2034124398, true, new g(preference), c25613qMo31819i), c1852hM3073c11, c25613qMo31819i, ((i12 >> 9) & 14) | 100663296, 0);
                        interfaceC4280i4 = interfaceC4280i116;
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        if (preference instanceof AbstractC15100b.b.f) {
                            c25613qMo31819i.mo31810P(-158550423);
                            abstractC4310e.getClass();
                            throw null;
                        }
                        if (preference instanceof AbstractC15100b.b.d) {
                            c25613qMo31819i.mo31810P(-157528663);
                            AbstractC15100b.b.d dVar3 = (AbstractC15100b.b.d) preference;
                            c25613qMo31819i.mo31810P(-1251997447);
                            if ((i12 & 14) == 4) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (objArr == true) {
                                objMo31795A2 = new C3414g(preference, i15);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            } else {
                                objMo31795A2 = new C3414g(preference, i15);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            c25613qMo31819i.m31917Y(false);
                            interfaceC4280i3 = interfaceC4280i2;
                            C6187z1.m8452a(interfaceC4280i3, dVar3.f51338b, dVar3.f51339c, dVar3.f51340d, dVar3.f51341e, dVar3.f51342f, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, (i12 >> 9) & 14, 0);
                            c25613qMo31819i = c25613qMo31819i;
                            c25613qMo31819i.m31917Y(false);
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                            if (preference instanceof AbstractC15100b.b.j) {
                                c25613qMo31819i.mo31810P(-157045559);
                                AbstractC15100b.b.j jVar3 = (AbstractC15100b.b.j) preference;
                                C5985X2.m8382a(null, jVar3.f51370b, jVar3.f51371c, c25613qMo31819i, 0);
                                c25613qMo31819i.m31917Y(false);
                            } else {
                                c25613qMo31819i.mo31810P(-156880577);
                                c25613qMo31819i.m31917Y(false);
                            }
                        }
                    }
                    interfaceC4280i5 = interfaceC4280i3;
                }
            }
            interfaceC4280i3 = interfaceC4280i4;
            interfaceC4280i5 = interfaceC4280i3;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.q2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4280i interfaceC4280i117 = interfaceC4280i5;
                    C6132r2.m8439a(preference, abstractC4310e, preferencesManager, interfaceC4280i117, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
