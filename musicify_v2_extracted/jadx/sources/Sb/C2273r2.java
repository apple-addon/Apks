package Sb;

import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2273r2 {

    /* JADX INFO: renamed from: Sb.r2$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.PreferenceViewKt$PreferenceView$1$1$1", f = "PreferenceView.kt", l = {46}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p202ja.E0 f20429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.b.AbstractC0601b f20430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f20431d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p202ja.E0 e10, com.apple.android.music.settings2.model.b.AbstractC0601b abstractC0601b, boolean z10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20429b = e10;
            this.f20430c = abstractC0601b;
            this.f20431d = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f20429b, this.f20430c, this.f20431d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f20428a;
            boolean z10 = this.f20431d;
            com.apple.android.music.settings2.model.b.AbstractC0601b abstractC0601b = this.f20430c;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    p202ja.E0 e10 = this.f20429b;
                    O2.e.a<Boolean> aVar2 = ((com.apple.android.music.settings2.model.b.AbstractC0601b.i) abstractC0601b).f49994b.f19221a;
                    Boolean boolValueOf = Boolean.valueOf(z10);
                    this.f20428a = 1;
                    if (e10.g(aVar2, boolValueOf, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                ((com.apple.android.music.settings2.model.b.AbstractC0601b.i) abstractC0601b).f49998f.invoke(Boolean.valueOf(z10));
            } catch (CancellationException e11) {
                throw e11;
            } catch (Exception unused) {
                String str = ((com.apple.android.music.settings2.model.b.AbstractC0601b.i) abstractC0601b).f49994b.f19221a.f14422a;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f20432a;

        public b(String str) {
            this.f20432a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2);
                p446w0.S5.b(this.f20432a, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Sa.M f20433a;

        public c(Sa.M m10) {
            this.f20433a = m10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C2162b2.a(this.f20433a, null, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Sa.M f20434a;

        public d(Sa.M m10) {
            this.f20434a = m10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C2162b2.a(this.f20434a, null, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f20435a;

        public e(String str) {
            this.f20435a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2);
                p446w0.S5.b(this.f20435a, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f20436a;

        public f(String str) {
            this.f20436a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2);
                p446w0.S5.b(this.f20436a, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.r2$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.b.AbstractC0601b f20437a;

        public g(com.apple.android.music.settings2.model.b.AbstractC0601b abstractC0601b) {
            this.f20437a = abstractC0601b;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                com.apple.android.music.settings2.model.b.AbstractC0601b.a aVar = (com.apple.android.music.settings2.model.b.AbstractC0601b.a) this.f20437a;
                C2301v2.a(aVar.f49945e, aVar.f49946f, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35813E, null, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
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
    public static final void a(final com.apple.android.music.settings2.model.b.AbstractC0601b preference, final O2.e eVar, final p202ja.E0 preferencesManager, O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        Nj.G g10;
        O0.i iVar3;
        Object[] objArr;
        Object objA2;
        O0.i iVar4;
        Sa.M m10;
        H0.h hVarC;
        String str;
        H0.h hVarC2;
        Object[] objArr2;
        Object objA3;
        final O0.i iVar5;
        Sa.N<Boolean> n10;
        boolean zBooleanValue;
        int i13;
        Object objA4;
        Boolean bool;
        p506z0.S0 s0A0;
        int i14 = 0;
        int i15 = 1;
        kotlin.jvm.internal.l.g(preference, "preference");
        kotlin.jvm.internal.l.g(preferencesManager, "preferencesManager");
        C6994q c6994qI = interfaceC6988n.i(1416595280);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(preference) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(eVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(preferencesManager) ? 256 : 128;
        }
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                if (i16 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    p506z0.S s10 = p506z0.V.f85954a;
                    objA = I.B0.f(c6994qI.p(), c6994qI);
                }
                g10 = (Nj.G) objA;
                if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.i) {
                    c6994qI.P(-164886916);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.i iVar6 = (com.apple.android.music.settings2.model.b.AbstractC0601b.i) preference;
                    n10 = iVar6.f49994b;
                    if (eVar != null || (bool = (Boolean) eVar.c(n10.f19221a)) == null) {
                        zBooleanValue = n10.f19222b.booleanValue();
                    } else {
                        zBooleanValue = bool.booleanValue();
                    }
                    c6994qI.P(-1252234655);
                    i13 = ((i12 & 14) != 4 ? 0 : 1) | (c6994qI.C(g10) ? 1 : 0) | (c6994qI.C(preferencesManager) ? 1 : 0);
                    objA4 = c6994qI.A();
                    if (i13 == 0 || objA4 == c0912a) {
                        objA4 = new C2260p2(g10, preferencesManager, preference, i14);
                        c6994qI.t(objA4);
                    }
                    c6994qI.Y(false);
                    O0.i iVar7 = iVar2;
                    N4.a(iVar7, zBooleanValue, iVar6.f49995c, iVar6.f49996d, iVar6.f49997e, (p308oi.l) objA4, c6994qI, (i12 >> 9) & 14);
                    iVar4 = iVar7;
                    c6994qI.Y(false);
                } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.e) {
                    c6994qI.P(-163360011);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.e eVar2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.e) preference;
                    c6994qI.P(-1252186919);
                    if ((i12 & 14) == 4) {
                        objArr2 = true;
                    } else {
                        objArr2 = false;
                    }
                    objA3 = c6994qI.A();
                    if (objArr2 == true || objA3 == c0912a) {
                        objA3 = new R4.i(preference, i15);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    O0.i iVar8 = iVar2;
                    N4.a(iVar8, eVar2.f49973b, eVar2.f49974c, eVar2.f49975d, eVar2.f49976e, (p308oi.l) objA3, c6994qI, (i12 >> 9) & 14);
                    iVar4 = iVar8;
                    c6994qI.Y(false);
                } else {
                    if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b) {
                        c6994qI.P(-162891601);
                        com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b c0602b = (com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b) preference;
                        c6994qI.P(-1252165416);
                        str = c0602b.f49953e;
                        if (str == null) {
                            hVarC2 = null;
                        } else {
                            hVarC2 = H0.i.c(-1627357195, true, new b(str), c6994qI);
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1252153147);
                        Sa.M m11 = c0602b.f49954f;
                        H0.h hVarC3 = m11 != null ? H0.i.c(147034444, true, new c(m11), c6994qI) : null;
                        c6994qI.Y(false);
                        O0.i iVar9 = iVar2;
                        S4.a(iVar9, c0602b.f49950b, c0602b.f49951c, c0602b.f49952d, c0602b.f49956h, c0602b.f49957i, c0602b.f49955g, c0602b.f49958j, hVarC3, hVarC2, c6994qI, (i12 >> 9) & 14, 0);
                        iVar4 = iVar9;
                        c6994qI = c6994qI;
                        c6994qI.Y(false);
                    } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.c) {
                        c6994qI.P(-161831308);
                        com.apple.android.music.settings2.model.b.AbstractC0601b.c cVar = (com.apple.android.music.settings2.model.b.AbstractC0601b.c) preference;
                        c6994qI.P(-1252135515);
                        m10 = cVar.f49963f;
                        if (m10 == null) {
                            hVarC = null;
                        } else {
                            hVarC = H0.i.c(-995970859, true, new d(m10), c6994qI);
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1252130216);
                        String str2 = cVar.f49962e;
                        H0.h hVarC4 = str2 != null ? H0.i.c(-1849752811, true, new e(str2), c6994qI) : null;
                        c6994qI.Y(false);
                        O0.i iVar10 = iVar2;
                        C2153a0.a(iVar10, cVar.f49959b, cVar.f49964g, cVar.f49965h, cVar.f49961d, cVar.f49960c, hVarC, hVarC4, cVar.f49966i, c6994qI, (i12 >> 9) & 14);
                        iVar4 = iVar10;
                        c6994qI = c6994qI;
                        c6994qI.Y(false);
                    } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.g) {
                        c6994qI.P(-160860202);
                        com.apple.android.music.settings2.model.b.AbstractC0601b.g gVar = (com.apple.android.music.settings2.model.b.AbstractC0601b.g) preference;
                        O0.i iVar11 = iVar2;
                        C2.a(iVar11, gVar.f49978b, gVar.f49980d, gVar.f49979c, gVar.f49981e, gVar.f49983g, c6994qI, (i12 >> 9) & 14);
                        iVar4 = iVar11;
                        c6994qI.Y(false);
                    } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.h) {
                        c6994qI.P(-160464890);
                        com.apple.android.music.settings2.model.b.AbstractC0601b.h hVar = (com.apple.android.music.settings2.model.b.AbstractC0601b.h) preference;
                        O0.i iVar12 = iVar2;
                        C2191f3.a(iVar12, hVar.f49984b, hVar.f49988f, hVar.f49985c, hVar.f49989g, hVar.f49990h, hVar.f49991i, hVar.f49992j, hVar.f49986d, hVar.f49993k, c6994qI, (i12 >> 9) & 14);
                        iVar4 = iVar12;
                        c6994qI = c6994qI;
                        c6994qI.Y(false);
                    } else {
                        if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.a) {
                            c6994qI.P(-159759888);
                            com.apple.android.music.settings2.model.b.AbstractC0601b.a aVar = (com.apple.android.music.settings2.model.b.AbstractC0601b.a) preference;
                            c6994qI.P(-1252054542);
                            String str3 = aVar.f49947g;
                            H0.h hVarC5 = str3 != null ? H0.i.c(-367800900, true, new f(str3), c6994qI) : null;
                            c6994qI.Y(false);
                            O0.i iVar13 = iVar2;
                            S4.a(iVar13, aVar.f49942b, aVar.f49943c, aVar.f49944d, aVar.f49948h, false, false, aVar.f49949i, H0.i.c(-2034124398, true, new g(preference), c6994qI), hVarC5, c6994qI, ((i12 >> 9) & 14) | 100663296, 0);
                            iVar4 = iVar13;
                            c6994qI = c6994qI;
                            c6994qI.Y(false);
                        } else {
                            if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.f) {
                                c6994qI.P(-158550423);
                                eVar.getClass();
                                throw null;
                            }
                            if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.d) {
                                c6994qI.P(-157528663);
                                com.apple.android.music.settings2.model.b.AbstractC0601b.d dVar = (com.apple.android.music.settings2.model.b.AbstractC0601b.d) preference;
                                c6994qI.P(-1251997447);
                                if ((i12 & 14) == 4) {
                                    objArr = true;
                                } else {
                                    objArr = false;
                                }
                                objA2 = c6994qI.A();
                                if (objArr == true || objA2 == c0912a) {
                                    objA2 = new L0.g(preference, i15);
                                    c6994qI.t(objA2);
                                }
                                c6994qI.Y(false);
                                iVar3 = iVar2;
                                C2328z1.a(iVar3, dVar.f49967b, dVar.f49968c, dVar.f49969d, dVar.f49970e, dVar.f49971f, (p308oi.l) objA2, c6994qI, (i12 >> 9) & 14, 0);
                                c6994qI = c6994qI;
                                c6994qI.Y(false);
                            } else {
                                iVar3 = iVar2;
                                if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.j) {
                                    c6994qI.P(-157045559);
                                    com.apple.android.music.settings2.model.b.AbstractC0601b.j jVar = (com.apple.android.music.settings2.model.b.AbstractC0601b.j) preference;
                                    X2.a(null, jVar.f49999b, jVar.f50000c, c6994qI, 0);
                                    c6994qI.Y(false);
                                } else {
                                    c6994qI.P(-156880577);
                                    c6994qI.Y(false);
                                }
                            }
                        }
                        iVar5 = iVar3;
                    }
                }
                iVar3 = iVar4;
                iVar5 = iVar3;
            } else {
                c6994qI.I();
                iVar5 = iVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.q2
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        O0.i iVar14 = iVar5;
                        C2273r2.a(preference, eVar, preferencesManager, iVar14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        iVar2 = iVar;
        if ((i12 & 1171) == 1170) {
            if (i16 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s11 = p506z0.V.f85954a;
                objA = I.B0.f(c6994qI.p(), c6994qI);
            }
            g10 = (Nj.G) objA;
            if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.i) {
                c6994qI.P(-164886916);
                com.apple.android.music.settings2.model.b.AbstractC0601b.i iVar14 = (com.apple.android.music.settings2.model.b.AbstractC0601b.i) preference;
                n10 = iVar14.f49994b;
                if (eVar != null) {
                    zBooleanValue = n10.f19222b.booleanValue();
                } else {
                    zBooleanValue = n10.f19222b.booleanValue();
                }
                c6994qI.P(-1252234655);
                i13 = ((i12 & 14) != 4 ? 0 : 1) | (c6994qI.C(g10) ? 1 : 0) | (c6994qI.C(preferencesManager) ? 1 : 0);
                objA4 = c6994qI.A();
                if (i13 == 0) {
                    objA4 = new C2260p2(g10, preferencesManager, preference, i14);
                    c6994qI.t(objA4);
                } else {
                    objA4 = new C2260p2(g10, preferencesManager, preference, i14);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                O0.i iVar15 = iVar2;
                N4.a(iVar15, zBooleanValue, iVar14.f49995c, iVar14.f49996d, iVar14.f49997e, (p308oi.l) objA4, c6994qI, (i12 >> 9) & 14);
                iVar4 = iVar15;
                c6994qI.Y(false);
            } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.e) {
                c6994qI.P(-163360011);
                com.apple.android.music.settings2.model.b.AbstractC0601b.e eVar3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.e) preference;
                c6994qI.P(-1252186919);
                if ((i12 & 14) == 4) {
                    objArr2 = true;
                } else {
                    objArr2 = false;
                }
                objA3 = c6994qI.A();
                if (objArr2 == true) {
                    objA3 = new R4.i(preference, i15);
                    c6994qI.t(objA3);
                } else {
                    objA3 = new R4.i(preference, i15);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                O0.i iVar16 = iVar2;
                N4.a(iVar16, eVar3.f49973b, eVar3.f49974c, eVar3.f49975d, eVar3.f49976e, (p308oi.l) objA3, c6994qI, (i12 >> 9) & 14);
                iVar4 = iVar16;
                c6994qI.Y(false);
            } else {
                if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b) {
                    c6994qI.P(-162891601);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b c0602b2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b) preference;
                    c6994qI.P(-1252165416);
                    str = c0602b2.f49953e;
                    if (str == null) {
                        hVarC2 = null;
                    } else {
                        hVarC2 = H0.i.c(-1627357195, true, new b(str), c6994qI);
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1252153147);
                    Sa.M m12 = c0602b2.f49954f;
                    H0.h hVarC6 = m12 != null ? H0.i.c(147034444, true, new c(m12), c6994qI) : null;
                    c6994qI.Y(false);
                    O0.i iVar17 = iVar2;
                    S4.a(iVar17, c0602b2.f49950b, c0602b2.f49951c, c0602b2.f49952d, c0602b2.f49956h, c0602b2.f49957i, c0602b2.f49955g, c0602b2.f49958j, hVarC6, hVarC2, c6994qI, (i12 >> 9) & 14, 0);
                    iVar4 = iVar17;
                    c6994qI = c6994qI;
                    c6994qI.Y(false);
                } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.c) {
                    c6994qI.P(-161831308);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.c cVar2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.c) preference;
                    c6994qI.P(-1252135515);
                    m10 = cVar2.f49963f;
                    if (m10 == null) {
                        hVarC = null;
                    } else {
                        hVarC = H0.i.c(-995970859, true, new d(m10), c6994qI);
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1252130216);
                    String str4 = cVar2.f49962e;
                    H0.h hVarC7 = str4 != null ? H0.i.c(-1849752811, true, new e(str4), c6994qI) : null;
                    c6994qI.Y(false);
                    O0.i iVar18 = iVar2;
                    C2153a0.a(iVar18, cVar2.f49959b, cVar2.f49964g, cVar2.f49965h, cVar2.f49961d, cVar2.f49960c, hVarC, hVarC7, cVar2.f49966i, c6994qI, (i12 >> 9) & 14);
                    iVar4 = iVar18;
                    c6994qI = c6994qI;
                    c6994qI.Y(false);
                } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.g) {
                    c6994qI.P(-160860202);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.g gVar2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.g) preference;
                    O0.i iVar19 = iVar2;
                    C2.a(iVar19, gVar2.f49978b, gVar2.f49980d, gVar2.f49979c, gVar2.f49981e, gVar2.f49983g, c6994qI, (i12 >> 9) & 14);
                    iVar4 = iVar19;
                    c6994qI.Y(false);
                } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.h) {
                    c6994qI.P(-160464890);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.h hVar2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.h) preference;
                    O0.i iVar110 = iVar2;
                    C2191f3.a(iVar110, hVar2.f49984b, hVar2.f49988f, hVar2.f49985c, hVar2.f49989g, hVar2.f49990h, hVar2.f49991i, hVar2.f49992j, hVar2.f49986d, hVar2.f49993k, c6994qI, (i12 >> 9) & 14);
                    iVar4 = iVar110;
                    c6994qI = c6994qI;
                    c6994qI.Y(false);
                } else {
                    if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.a) {
                        c6994qI.P(-159759888);
                        com.apple.android.music.settings2.model.b.AbstractC0601b.a aVar2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.a) preference;
                        c6994qI.P(-1252054542);
                        String str5 = aVar2.f49947g;
                        H0.h hVarC8 = str5 != null ? H0.i.c(-367800900, true, new f(str5), c6994qI) : null;
                        c6994qI.Y(false);
                        O0.i iVar111 = iVar2;
                        S4.a(iVar111, aVar2.f49942b, aVar2.f49943c, aVar2.f49944d, aVar2.f49948h, false, false, aVar2.f49949i, H0.i.c(-2034124398, true, new g(preference), c6994qI), hVarC8, c6994qI, ((i12 >> 9) & 14) | 100663296, 0);
                        iVar4 = iVar111;
                        c6994qI = c6994qI;
                        c6994qI.Y(false);
                    } else {
                        if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.f) {
                            c6994qI.P(-158550423);
                            eVar.getClass();
                            throw null;
                        }
                        if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.d) {
                            c6994qI.P(-157528663);
                            com.apple.android.music.settings2.model.b.AbstractC0601b.d dVar2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.d) preference;
                            c6994qI.P(-1251997447);
                            if ((i12 & 14) == 4) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                            objA2 = c6994qI.A();
                            if (objArr == true) {
                                objA2 = new L0.g(preference, i15);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new L0.g(preference, i15);
                                c6994qI.t(objA2);
                            }
                            c6994qI.Y(false);
                            iVar3 = iVar2;
                            C2328z1.a(iVar3, dVar2.f49967b, dVar2.f49968c, dVar2.f49969d, dVar2.f49970e, dVar2.f49971f, (p308oi.l) objA2, c6994qI, (i12 >> 9) & 14, 0);
                            c6994qI = c6994qI;
                            c6994qI.Y(false);
                        } else {
                            iVar3 = iVar2;
                            if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.j) {
                                c6994qI.P(-157045559);
                                com.apple.android.music.settings2.model.b.AbstractC0601b.j jVar2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.j) preference;
                                X2.a(null, jVar2.f49999b, jVar2.f50000c, c6994qI, 0);
                                c6994qI.Y(false);
                            } else {
                                c6994qI.P(-156880577);
                                c6994qI.Y(false);
                            }
                        }
                    }
                    iVar5 = iVar3;
                }
            }
            iVar3 = iVar4;
            iVar5 = iVar3;
        } else {
            if (i16 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s12 = p506z0.V.f85954a;
                objA = I.B0.f(c6994qI.p(), c6994qI);
            }
            g10 = (Nj.G) objA;
            if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.i) {
                c6994qI.P(-164886916);
                com.apple.android.music.settings2.model.b.AbstractC0601b.i iVar112 = (com.apple.android.music.settings2.model.b.AbstractC0601b.i) preference;
                n10 = iVar112.f49994b;
                if (eVar != null) {
                    zBooleanValue = n10.f19222b.booleanValue();
                } else {
                    zBooleanValue = n10.f19222b.booleanValue();
                }
                c6994qI.P(-1252234655);
                i13 = ((i12 & 14) != 4 ? 0 : 1) | (c6994qI.C(g10) ? 1 : 0) | (c6994qI.C(preferencesManager) ? 1 : 0);
                objA4 = c6994qI.A();
                if (i13 == 0) {
                    objA4 = new C2260p2(g10, preferencesManager, preference, i14);
                    c6994qI.t(objA4);
                } else {
                    objA4 = new C2260p2(g10, preferencesManager, preference, i14);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                O0.i iVar113 = iVar2;
                N4.a(iVar113, zBooleanValue, iVar112.f49995c, iVar112.f49996d, iVar112.f49997e, (p308oi.l) objA4, c6994qI, (i12 >> 9) & 14);
                iVar4 = iVar113;
                c6994qI.Y(false);
            } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.e) {
                c6994qI.P(-163360011);
                com.apple.android.music.settings2.model.b.AbstractC0601b.e eVar4 = (com.apple.android.music.settings2.model.b.AbstractC0601b.e) preference;
                c6994qI.P(-1252186919);
                if ((i12 & 14) == 4) {
                    objArr2 = true;
                } else {
                    objArr2 = false;
                }
                objA3 = c6994qI.A();
                if (objArr2 == true) {
                    objA3 = new R4.i(preference, i15);
                    c6994qI.t(objA3);
                } else {
                    objA3 = new R4.i(preference, i15);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                O0.i iVar114 = iVar2;
                N4.a(iVar114, eVar4.f49973b, eVar4.f49974c, eVar4.f49975d, eVar4.f49976e, (p308oi.l) objA3, c6994qI, (i12 >> 9) & 14);
                iVar4 = iVar114;
                c6994qI.Y(false);
            } else {
                if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b) {
                    c6994qI.P(-162891601);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b c0602b3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b) preference;
                    c6994qI.P(-1252165416);
                    str = c0602b3.f49953e;
                    if (str == null) {
                        hVarC2 = null;
                    } else {
                        hVarC2 = H0.i.c(-1627357195, true, new b(str), c6994qI);
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1252153147);
                    Sa.M m13 = c0602b3.f49954f;
                    H0.h hVarC9 = m13 != null ? H0.i.c(147034444, true, new c(m13), c6994qI) : null;
                    c6994qI.Y(false);
                    O0.i iVar115 = iVar2;
                    S4.a(iVar115, c0602b3.f49950b, c0602b3.f49951c, c0602b3.f49952d, c0602b3.f49956h, c0602b3.f49957i, c0602b3.f49955g, c0602b3.f49958j, hVarC9, hVarC2, c6994qI, (i12 >> 9) & 14, 0);
                    iVar4 = iVar115;
                    c6994qI = c6994qI;
                    c6994qI.Y(false);
                } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.c) {
                    c6994qI.P(-161831308);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.c cVar3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.c) preference;
                    c6994qI.P(-1252135515);
                    m10 = cVar3.f49963f;
                    if (m10 == null) {
                        hVarC = null;
                    } else {
                        hVarC = H0.i.c(-995970859, true, new d(m10), c6994qI);
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1252130216);
                    String str6 = cVar3.f49962e;
                    H0.h hVarC10 = str6 != null ? H0.i.c(-1849752811, true, new e(str6), c6994qI) : null;
                    c6994qI.Y(false);
                    O0.i iVar116 = iVar2;
                    C2153a0.a(iVar116, cVar3.f49959b, cVar3.f49964g, cVar3.f49965h, cVar3.f49961d, cVar3.f49960c, hVarC, hVarC10, cVar3.f49966i, c6994qI, (i12 >> 9) & 14);
                    iVar4 = iVar116;
                    c6994qI = c6994qI;
                    c6994qI.Y(false);
                } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.g) {
                    c6994qI.P(-160860202);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.g gVar3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.g) preference;
                    O0.i iVar117 = iVar2;
                    C2.a(iVar117, gVar3.f49978b, gVar3.f49980d, gVar3.f49979c, gVar3.f49981e, gVar3.f49983g, c6994qI, (i12 >> 9) & 14);
                    iVar4 = iVar117;
                    c6994qI.Y(false);
                } else if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.h) {
                    c6994qI.P(-160464890);
                    com.apple.android.music.settings2.model.b.AbstractC0601b.h hVar3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.h) preference;
                    O0.i iVar118 = iVar2;
                    C2191f3.a(iVar118, hVar3.f49984b, hVar3.f49988f, hVar3.f49985c, hVar3.f49989g, hVar3.f49990h, hVar3.f49991i, hVar3.f49992j, hVar3.f49986d, hVar3.f49993k, c6994qI, (i12 >> 9) & 14);
                    iVar4 = iVar118;
                    c6994qI = c6994qI;
                    c6994qI.Y(false);
                } else {
                    if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.a) {
                        c6994qI.P(-159759888);
                        com.apple.android.music.settings2.model.b.AbstractC0601b.a aVar3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.a) preference;
                        c6994qI.P(-1252054542);
                        String str7 = aVar3.f49947g;
                        H0.h hVarC11 = str7 != null ? H0.i.c(-367800900, true, new f(str7), c6994qI) : null;
                        c6994qI.Y(false);
                        O0.i iVar119 = iVar2;
                        S4.a(iVar119, aVar3.f49942b, aVar3.f49943c, aVar3.f49944d, aVar3.f49948h, false, false, aVar3.f49949i, H0.i.c(-2034124398, true, new g(preference), c6994qI), hVarC11, c6994qI, ((i12 >> 9) & 14) | 100663296, 0);
                        iVar4 = iVar119;
                        c6994qI = c6994qI;
                        c6994qI.Y(false);
                    } else {
                        if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.f) {
                            c6994qI.P(-158550423);
                            eVar.getClass();
                            throw null;
                        }
                        if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.d) {
                            c6994qI.P(-157528663);
                            com.apple.android.music.settings2.model.b.AbstractC0601b.d dVar3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.d) preference;
                            c6994qI.P(-1251997447);
                            if ((i12 & 14) == 4) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                            objA2 = c6994qI.A();
                            if (objArr == true) {
                                objA2 = new L0.g(preference, i15);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new L0.g(preference, i15);
                                c6994qI.t(objA2);
                            }
                            c6994qI.Y(false);
                            iVar3 = iVar2;
                            C2328z1.a(iVar3, dVar3.f49967b, dVar3.f49968c, dVar3.f49969d, dVar3.f49970e, dVar3.f49971f, (p308oi.l) objA2, c6994qI, (i12 >> 9) & 14, 0);
                            c6994qI = c6994qI;
                            c6994qI.Y(false);
                        } else {
                            iVar3 = iVar2;
                            if (preference instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.j) {
                                c6994qI.P(-157045559);
                                com.apple.android.music.settings2.model.b.AbstractC0601b.j jVar3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.j) preference;
                                X2.a(null, jVar3.f49999b, jVar3.f50000c, c6994qI, 0);
                                c6994qI.Y(false);
                            } else {
                                c6994qI.P(-156880577);
                                c6994qI.Y(false);
                            }
                        }
                    }
                    iVar5 = iVar3;
                }
            }
            iVar3 = iVar4;
            iVar5 = iVar3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.q2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    O0.i iVar120 = iVar5;
                    C2273r2.a(preference, eVar, preferencesManager, iVar120, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
