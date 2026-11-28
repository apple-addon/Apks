package H;

import I.C1230b0;
import I.C1251m;
import I.i1;
import Qj.C1843s;
import com.apple.android.music.playback.BR;
import java.util.ListIterator;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: H.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1155c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f5744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f5745b = 0;

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: H.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<S> extends kotlin.jvm.internal.n implements p308oi.l<InterfaceC1183q<S>, C1154b0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5746a = new a(1);

        @Override // p308oi.l
        public final C1154b0 invoke(Object obj) {
            N0 n0B = C1182p0.e(C1251m.f(BR.isEnabled, 90, null, 4), 2).b(C1182p0.g(C1251m.f(BR.isEnabled, 90, null, 4), 0.92f));
            P0 p0F = C1182p0.f(C1251m.f(90, 0, null, 6), 2);
            int i10 = C1155c.f5745b;
            return new C1154b0(n0B, p0F);
        }
    }

    /* JADX INFO: renamed from: H.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0060c extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ S f5748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O0.i f5749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<InterfaceC1183q<S>, C1154b0> f5750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ O0.c f5751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f5752e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<S, Object> f5753f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.r<InterfaceC1175m, S, InterfaceC6988n, Integer, Unit> f5754g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f5755h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f5756j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0060c(S s10, O0.i iVar, p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar, O0.c cVar, String str, p308oi.l<? super S, ? extends Object> lVar2, p308oi.r<? super InterfaceC1175m, ? super S, ? super InterfaceC6988n, ? super Integer, Unit> rVar, int i10, int i11) {
            super(2);
            this.f5748a = s10;
            this.f5749b = iVar;
            this.f5750c = lVar;
            this.f5751d = cVar;
            this.f5752e = str;
            this.f5753f = lVar2;
            this.f5754g = rVar;
            this.f5755h = i10;
            this.f5756j = i11;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = com.apple.android.music.library3.librarypin.o.m(this.f5755h | 1);
            String str = this.f5752e;
            C1155c.b(this.f5748a, this.f5749b, this.f5750c, this.f5751d, str, this.f5753f, this.f5754g, interfaceC6988n, iM, this.f5756j);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: H.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.C0<S> f5758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ S f5759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<InterfaceC1183q<S>, C1154b0> f5760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ r<S> f5761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ M0.q<S> f5762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p308oi.r<InterfaceC1175m, S, InterfaceC6988n, Integer, Unit> f5763f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(I.C0<S> c10, S s10, p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar, r<S> rVar, M0.q<S> qVar, p308oi.r<? super InterfaceC1175m, ? super S, ? super InterfaceC6988n, ? super Integer, Unit> rVar2) {
            super(2);
            this.f5758a = c10;
            this.f5759b = s10;
            this.f5760c = lVar;
            this.f5761d = rVar;
            this.f5762e = qVar;
            this.f5763f = rVar2;
        }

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
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                C1154b0 c1154b0A = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                p308oi.l<InterfaceC1183q<S>, C1154b0> lVar = this.f5760c;
                r<S> rVar = this.f5761d;
                if (c1154b0A == c0912a) {
                    c1154b0A = lVar.invoke(rVar);
                    interfaceC6988n2.t(c1154b0A);
                }
                C1154b0 c1154b0 = (C1154b0) c1154b0A;
                I.C0<S> c10 = this.f5758a;
                Object objB = c10.e().b();
                Object obj = this.f5759b;
                boolean zC = interfaceC6988n2.c(kotlin.jvm.internal.l.c(objB, obj));
                Object objA = interfaceC6988n2.A();
                if (zC || objA == c0912a) {
                    objA = kotlin.jvm.internal.l.c(c10.e().b(), obj) ? O0.f5679a : lVar.invoke(rVar).f5739b;
                    interfaceC6988n2.t(objA);
                }
                O0 o10 = (O0) objA;
                Object objA2 = interfaceC6988n2.A();
                p506z0.C0 c11 = c10.f6561d;
                if (objA2 == c0912a) {
                    objA2 = new r.a(kotlin.jvm.internal.l.c(obj, c11.getValue()));
                    interfaceC6988n2.t(objA2);
                }
                r.a aVar = (r.a) objA2;
                M0 m10 = c1154b0.f5738a;
                O0.i.a aVar2 = O0.i.a.f14365a;
                boolean zC2 = interfaceC6988n2.C(c1154b0);
                Object objA3 = interfaceC6988n2.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new C1159e(c1154b0);
                    interfaceC6988n2.t(objA3);
                }
                O0.i iVarA = p252m1.O.a(aVar2, (p308oi.q) objA3);
                aVar.f5860a.setValue(Boolean.valueOf(kotlin.jvm.internal.l.c(obj, c11.getValue())));
                O0.i iVarD1 = iVarA.d1(aVar);
                boolean zC3 = interfaceC6988n2.C(obj);
                Object objA4 = interfaceC6988n2.A();
                if (zC3 || objA4 == c0912a) {
                    objA4 = new C1161f(obj);
                    interfaceC6988n2.t(objA4);
                }
                p308oi.l lVar2 = (p308oi.l) objA4;
                boolean zO = interfaceC6988n2.O(o10);
                Object objA5 = interfaceC6988n2.A();
                if (zO || objA5 == c0912a) {
                    objA5 = new C1163g(o10);
                    interfaceC6988n2.t(objA5);
                }
                S.a(c10, lVar2, iVarD1, m10, o10, (p308oi.p) objA5, H0.i.c(-143346359, true, new C1169j(this.f5762e, obj, rVar, this.f5763f), interfaceC6988n2), interfaceC6988n2, 12582912);
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: H.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.C0<S> f5764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O0.i f5765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<InterfaceC1183q<S>, C1154b0> f5766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ O0.c f5767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<S, Object> f5768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p308oi.r<InterfaceC1175m, S, InterfaceC6988n, Integer, Unit> f5769f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f5770g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f5771h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(I.C0<S> c10, O0.i iVar, p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar, O0.c cVar, p308oi.l<? super S, ? extends Object> lVar2, p308oi.r<? super InterfaceC1175m, ? super S, ? super InterfaceC6988n, ? super Integer, Unit> rVar, int i10, int i11) {
            super(2);
            this.f5764a = c10;
            this.f5765b = iVar;
            this.f5766c = lVar;
            this.f5767d = cVar;
            this.f5768e = lVar2;
            this.f5769f = rVar;
            this.f5770g = i10;
            this.f5771h = i11;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = com.apple.android.music.library3.librarypin.o.m(this.f5770g | 1);
            I.C0<S> c10 = this.f5764a;
            O0.c cVar = this.f5767d;
            C1155c.a(c10, this.f5765b, this.f5766c, cVar, this.f5768e, this.f5769f, interfaceC6988n, iM, this.f5771h);
            return Unit.f62964a;
        }
    }

    static {
        long j10 = Integer.MIN_VALUE;
        f5744a = (j10 & 4294967295L) | (j10 << 32);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0153  */
    /* JADX WARN: Code duplicated, block: B:102:0x0162  */
    /* JADX WARN: Code duplicated, block: B:105:0x0171  */
    /* JADX WARN: Code duplicated, block: B:107:0x017b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0190  */
    /* JADX WARN: Code duplicated, block: B:116:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c2 A[LOOP:0: B:114:0x019f->B:119:0x01c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:132:0x020c A[LOOP:2: B:131:0x020a->B:132:0x020c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x024b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x024d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0266 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x0268  */
    /* JADX WARN: Code duplicated, block: B:144:0x0290  */
    /* JADX WARN: Code duplicated, block: B:145:0x0296  */
    /* JADX WARN: Code duplicated, block: B:147:0x029c  */
    /* JADX WARN: Code duplicated, block: B:150:0x02af  */
    /* JADX WARN: Code duplicated, block: B:152:0x02d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x02db  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:164:0x0316  */
    /* JADX WARN: Code duplicated, block: B:167:0x033c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0340  */
    /* JADX WARN: Code duplicated, block: B:171:0x036d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0385  */
    /* JADX WARN: Code duplicated, block: B:175:0x0390  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:182:0x03be  */
    /* JADX WARN: Code duplicated, block: B:184:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x01c0 A[EDGE_INSN: B:185:0x01c0->B:118:0x01c0 BREAK  A[LOOP:0: B:114:0x019f->B:119:0x01c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x010b  */
    /* JADX WARN: Code duplicated, block: B:88:0x010d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x012c  */
    /* JADX WARN: Code duplicated, block: B:98:0x014c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <S> void a(I.C0<S> c10, O0.i iVar, p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar, O0.c cVar, p308oi.l<? super S, ? extends Object> lVar2, p308oi.r<? super InterfaceC1175m, ? super S, ? super InterfaceC6988n, ? super Integer, Unit> rVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        O0.c cVar2;
        int i12;
        p308oi.l<? super S, ? extends Object> lVar3;
        int i13;
        p308oi.r<? super InterfaceC1175m, ? super S, ? super InterfaceC6988n, ? super Integer, Unit> rVar2;
        boolean z10;
        O0.c cVar3;
        C6994q c6994q;
        p308oi.l<? super S, ? extends Object> lVar4;
        p506z0.S0 s0A0;
        InterfaceC6988n.a.C0912a c0912a;
        O1.n nVar;
        int i14;
        boolean z11;
        Object objA;
        r rVar3;
        boolean z12;
        C1230b0 c1230b0;
        Object obj;
        M0.q qVar;
        boolean z13;
        Object objA2;
        F.K k10;
        p506z0.C0 c11;
        boolean zC;
        p506z0.C0 c12;
        int size;
        int i15;
        p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar5;
        r rVar4;
        boolean zO;
        C1154b0 c1154b0A;
        boolean zO2;
        Object objA3;
        InterfaceC7000t0 interfaceC7000t0;
        InterfaceC7000t0 interfaceC7000t0J;
        r rVar5;
        I.C0<S> c13;
        boolean zBooleanValue;
        O0.i iVarG;
        M0.q qVar2;
        r rVar6;
        I.C0.a aVarB;
        C6994q c6994q2;
        Object objA4;
        o1.E.a aVar;
        int size2;
        int i16;
        p308oi.p pVar;
        boolean z14;
        C6994q c6994q3;
        boolean zO3;
        Object objA5;
        a1 a1Var;
        ListIterator listIterator;
        int i17;
        M0.u uVar;
        ListIterator listIterator2;
        Object objA6;
        int i18;
        p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar6 = lVar;
        C6994q c6994qI = interfaceC6988n.i(511725103);
        int i19 = (i10 & 6) == 0 ? (c6994qI.O(c10) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i19 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i19 |= c6994qI.C(lVar6) ? 256 : 128;
        }
        int i20 = i11 & 4;
        if (i20 == 0) {
            if ((i10 & 3072) == 0) {
                cVar2 = cVar;
                i19 |= c6994qI.O(cVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i12 = i11 & 8;
            if (i12 != 0) {
                if ((i10 & 24576) == 0) {
                    lVar3 = lVar2;
                    if (c6994qI.C(lVar3)) {
                        i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i19 |= i13;
                }
                if ((196608 & i10) == 0) {
                    rVar2 = rVar;
                    if (c6994qI.C(rVar2)) {
                        i18 = 131072;
                    } else {
                        i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i19 |= i18;
                } else {
                    rVar2 = rVar;
                }
                if ((74899 & i19) != 74898) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i20 != 0) {
                        cVar3 = O0.c.a.f14339a;
                    } else {
                        cVar3 = cVar2;
                    }
                    if (i12 != 0) {
                        objA6 = c6994qI.A();
                        if (objA6 == c0912a) {
                            objA6 = d.f5757a;
                            c6994qI.t(objA6);
                        }
                        lVar3 = (p308oi.l) objA6;
                    }
                    nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                    i14 = i19 & 14;
                    if (i14 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA = c6994qI.A();
                    if (z11 || objA == c0912a) {
                        objA = new r(c10, cVar3, nVar);
                        c6994qI.t(objA);
                    }
                    rVar3 = (r) objA;
                    if (i14 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    Object objA7 = c6994qI.A();
                    c1230b0 = c10.f6558a;
                    obj = objA7;
                    if (z12 || objA7 == c0912a) {
                        Object[] objArr = {c1230b0.f6712b.getValue()};
                        M0.q qVar3 = new M0.q();
                        qVar3.addAll(p042bi.n.m0(objArr));
                        c6994qI.t(qVar3);
                        obj = qVar3;
                    }
                    qVar = (M0.q) obj;
                    if (i14 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z13 || objA2 == c0912a) {
                        objA2 = F.W.b();
                        c6994qI.t(objA2);
                    }
                    k10 = (F.K) objA2;
                    if (!qVar.contains(c1230b0.f6712b.getValue())) {
                        qVar.clear();
                        qVar.add(c1230b0.f6712b.getValue());
                    }
                    T value = c1230b0.f6712b.getValue();
                    c11 = c10.f6561d;
                    zC = kotlin.jvm.internal.l.c(value, c11.getValue());
                    c12 = c1230b0.f6712b;
                    if (zC) {
                        if (qVar.size() == 1 || !kotlin.jvm.internal.l.c(qVar.get(0), c12.getValue())) {
                            qVar.clear();
                            qVar.add(c12.getValue());
                        }
                        if (k10.f3551e == 1 || k10.b(c12.getValue())) {
                            k10.g();
                        }
                        rVar3.f5855b = cVar3;
                        rVar3.f5856c = nVar;
                    }
                    if (!kotlin.jvm.internal.l.c(c12.getValue(), c11.getValue()) && !qVar.contains(c11.getValue())) {
                        listIterator = qVar.listIterator();
                        i17 = 0;
                        while (true) {
                            uVar = (M0.u) listIterator;
                            listIterator2 = listIterator;
                            if (uVar.hasNext()) {
                                i17 = -1;
                                break;
                            } else {
                                if (kotlin.jvm.internal.l.c(lVar3.invoke((Object) uVar.next()), lVar3.invoke((Object) c11.getValue()))) {
                                    break;
                                }
                                i17++;
                                listIterator = listIterator2;
                            }
                        }
                        if (i17 == -1) {
                            qVar.add(c11.getValue());
                        } else {
                            qVar.set(i17, c11.getValue());
                        }
                    }
                    if (k10.b(c11.getValue()) || !k10.b(c12.getValue())) {
                        c6994qI.P(1966410449);
                        k10.g();
                        size = qVar.size();
                        for (i15 = 0; i15 < size; i15++) {
                            Object obj2 = qVar.get(i15);
                            r rVar7 = rVar3;
                            k10.m(obj2, H0.i.c(-23915175, true, new e(c10, obj2, lVar6, rVar7, qVar, rVar2), c6994qI));
                            rVar2 = rVar;
                            lVar6 = lVar6;
                            rVar3 = rVar7;
                        }
                        lVar5 = lVar6;
                        rVar4 = rVar3;
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1925931827);
                        c6994qI.Y(false);
                        lVar5 = lVar6;
                        rVar4 = rVar3;
                    }
                    zO = c6994qI.O(c10.e()) | c6994qI.O(rVar4);
                    c1154b0A = c6994qI.A();
                    if (zO || c1154b0A == c0912a) {
                        c1154b0A = lVar5.invoke(rVar4);
                        c6994qI.t(c1154b0A);
                    }
                    C1154b0 c1154b0 = (C1154b0) c1154b0A;
                    rVar4.getClass();
                    zO2 = c6994qI.O(rVar4);
                    objA3 = c6994qI.A();
                    if (zO2 || objA3 == c0912a) {
                        objA3 = C4.f.h(Boolean.FALSE);
                        c6994qI.t(objA3);
                    }
                    interfaceC7000t0 = (InterfaceC7000t0) objA3;
                    interfaceC7000t0J = C4.f.j(c1154b0.f5741d, c6994qI);
                    rVar5 = rVar4;
                    c13 = rVar5.f5854a;
                    if (kotlin.jvm.internal.l.c(c13.f6558a.f6712b.getValue(), c13.f6561d.getValue())) {
                        interfaceC7000t0.setValue(Boolean.FALSE);
                    } else if (interfaceC7000t0J.getValue() != 0) {
                        interfaceC7000t0.setValue(Boolean.TRUE);
                    }
                    zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                    iVarG = O0.i.a.f14365a;
                    if (zBooleanValue) {
                        c6994qI.P(1353077497);
                        qVar2 = qVar;
                        rVar6 = rVar5;
                        c6994q3 = c6994qI;
                        aVarB = I.P0.b(c13, i1.f6775h, null, c6994q3, 0, 2);
                        zO3 = c6994q3.O(aVarB);
                        objA5 = c6994q3.A();
                        if (zO3 || objA5 == c0912a) {
                            a1Var = (a1) interfaceC7000t0J.getValue();
                            if (a1Var != null || a1Var.a()) {
                                iVarG = Kf.f.g(iVarG);
                            }
                            c6994q3.t(iVarG);
                            objA5 = iVarG;
                        }
                        iVarG = (O0.i) objA5;
                        c6994q3.Y(false);
                        c6994q2 = c6994q3;
                    } else {
                        qVar2 = qVar;
                        C6994q c6994q4 = c6994qI;
                        rVar6 = rVar5;
                        c6994q4.P(1353343539);
                        c6994q4.Y(false);
                        aVarB = null;
                        rVar6.f5859f = null;
                        c6994q2 = c6994q4;
                    }
                    O0.i iVarD1 = iVar.d1(iVarG.d1(new r.b(aVarB, interfaceC7000t0J, rVar6)));
                    objA4 = c6994q2.A();
                    if (objA4 == c0912a) {
                        objA4 = new C1173l(rVar6);
                        c6994q2.t(objA4);
                    }
                    C1173l c1173l = (C1173l) objA4;
                    int iHashCode = Long.hashCode(c6994q2.f86140T);
                    p506z0.J0 j0T = c6994q2.T();
                    O0.i iVarC = O0.h.c(iVarD1, c6994q2);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994q2.G();
                    if (c6994q2.f86139S) {
                        c6994q2.H(aVar);
                    } else {
                        c6994q2.r();
                    }
                    H1.c(c1173l, InterfaceC5563g.a.f66771f, c6994q2);
                    H1.c(j0T, InterfaceC5563g.a.f66770e, c6994q2);
                    H1.a(c6994q2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(c6994q2, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994q2);
                    c6994q2.P(-860173498);
                    size2 = qVar2.size();
                    i16 = 0;
                    while (i16 < size2) {
                        M0.q qVar4 = qVar2;
                        A.e eVar = (Object) qVar4.get(i16);
                        c6994q2.F(-2026002954, lVar3.invoke(eVar));
                        pVar = (p308oi.p) k10.d(eVar);
                        if (pVar == null) {
                            c6994q2.P(1618454323);
                            z14 = false;
                        } else {
                            z14 = false;
                            c6994q2.P(-2026001778);
                            pVar.invoke(c6994q2, 0);
                        }
                        c6994q2.Y(z14);
                        c6994q2.Y(z14);
                        i16++;
                        qVar2 = qVar4;
                    }
                    c6994q2.Y(false);
                    c6994q2.Y(true);
                    c6994q = c6994q2;
                } else {
                    C6994q c6994q5 = c6994qI;
                    c6994q5.I();
                    cVar3 = cVar2;
                    c6994q = c6994q5;
                }
                lVar4 = lVar3;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new f(c10, iVar, lVar, cVar3, lVar4, rVar, i10, i11);
                }
            }
            i19 |= 24576;
            lVar3 = lVar2;
            if ((196608 & i10) == 0) {
                rVar2 = rVar;
                if (c6994qI.C(rVar2)) {
                    i18 = 131072;
                } else {
                    i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i19 |= i18;
            } else {
                rVar2 = rVar;
            }
            if ((74899 & i19) != 74898) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                c0912a = InterfaceC6988n.a.f86081a;
                if (i20 != 0) {
                    cVar3 = O0.c.a.f14339a;
                } else {
                    cVar3 = cVar2;
                }
                if (i12 != 0) {
                    objA6 = c6994qI.A();
                    if (objA6 == c0912a) {
                        objA6 = d.f5757a;
                        c6994qI.t(objA6);
                    }
                    lVar3 = (p308oi.l) objA6;
                }
                nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                i14 = i19 & 14;
                if (i14 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objA = c6994qI.A();
                if (z11) {
                    objA = new r(c10, cVar3, nVar);
                    c6994qI.t(objA);
                } else {
                    objA = new r(c10, cVar3, nVar);
                    c6994qI.t(objA);
                }
                rVar3 = (r) objA;
                if (i14 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Object objA8 = c6994qI.A();
                c1230b0 = c10.f6558a;
                obj = objA8;
                if (z12) {
                    Object[] objArr2 = {c1230b0.f6712b.getValue()};
                    M0.q qVar5 = new M0.q();
                    qVar5.addAll(p042bi.n.m0(objArr2));
                    c6994qI.t(qVar5);
                    obj = qVar5;
                } else {
                    Object[] objArr3 = {c1230b0.f6712b.getValue()};
                    M0.q qVar6 = new M0.q();
                    qVar6.addAll(p042bi.n.m0(objArr3));
                    c6994qI.t(qVar6);
                    obj = qVar6;
                }
                qVar = (M0.q) obj;
                if (i14 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA2 = c6994qI.A();
                if (z13) {
                    objA2 = F.W.b();
                    c6994qI.t(objA2);
                } else {
                    objA2 = F.W.b();
                    c6994qI.t(objA2);
                }
                k10 = (F.K) objA2;
                if (!qVar.contains(c1230b0.f6712b.getValue())) {
                    qVar.clear();
                    qVar.add(c1230b0.f6712b.getValue());
                }
                T value2 = c1230b0.f6712b.getValue();
                c11 = c10.f6561d;
                zC = kotlin.jvm.internal.l.c(value2, c11.getValue());
                c12 = c1230b0.f6712b;
                if (zC) {
                    if (qVar.size() == 1) {
                        qVar.clear();
                        qVar.add(c12.getValue());
                    } else {
                        qVar.clear();
                        qVar.add(c12.getValue());
                    }
                    if (k10.f3551e == 1) {
                        k10.g();
                    } else {
                        k10.g();
                    }
                    rVar3.f5855b = cVar3;
                    rVar3.f5856c = nVar;
                }
                if (!kotlin.jvm.internal.l.c(c12.getValue(), c11.getValue())) {
                    listIterator = qVar.listIterator();
                    i17 = 0;
                    while (true) {
                        uVar = (M0.u) listIterator;
                        listIterator2 = listIterator;
                        if (uVar.hasNext()) {
                            i17 = -1;
                            break;
                        } else if (kotlin.jvm.internal.l.c(lVar3.invoke((Object) uVar.next()), lVar3.invoke((Object) c11.getValue()))) {
                            break;
                            break;
                        } else {
                            i17++;
                            listIterator = listIterator2;
                        }
                    }
                    if (i17 == -1) {
                        qVar.add(c11.getValue());
                    } else {
                        qVar.set(i17, c11.getValue());
                    }
                }
                if (k10.b(c11.getValue())) {
                    c6994qI.P(1966410449);
                    k10.g();
                    size = qVar.size();
                    while (i15 < size) {
                        Object obj3 = qVar.get(i15);
                        r rVar8 = rVar3;
                        k10.m(obj3, H0.i.c(-23915175, true, new e(c10, obj3, lVar6, rVar8, qVar, rVar2), c6994qI));
                        rVar2 = rVar;
                        lVar6 = lVar6;
                        rVar3 = rVar8;
                    }
                    lVar5 = lVar6;
                    rVar4 = rVar3;
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1966410449);
                    k10.g();
                    size = qVar.size();
                    while (i15 < size) {
                        Object obj4 = qVar.get(i15);
                        r rVar9 = rVar3;
                        k10.m(obj4, H0.i.c(-23915175, true, new e(c10, obj4, lVar6, rVar9, qVar, rVar2), c6994qI));
                        rVar2 = rVar;
                        lVar6 = lVar6;
                        rVar3 = rVar9;
                    }
                    lVar5 = lVar6;
                    rVar4 = rVar3;
                    c6994qI.Y(false);
                }
                zO = c6994qI.O(c10.e()) | c6994qI.O(rVar4);
                c1154b0A = c6994qI.A();
                if (zO) {
                    c1154b0A = lVar5.invoke(rVar4);
                    c6994qI.t(c1154b0A);
                } else {
                    c1154b0A = lVar5.invoke(rVar4);
                    c6994qI.t(c1154b0A);
                }
                C1154b0 c1154b1 = (C1154b0) c1154b0A;
                rVar4.getClass();
                zO2 = c6994qI.O(rVar4);
                objA3 = c6994qI.A();
                if (zO2) {
                    objA3 = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objA3);
                } else {
                    objA3 = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objA3);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA3;
                interfaceC7000t0J = C4.f.j(c1154b1.f5741d, c6994qI);
                rVar5 = rVar4;
                c13 = rVar5.f5854a;
                if (kotlin.jvm.internal.l.c(c13.f6558a.f6712b.getValue(), c13.f6561d.getValue())) {
                    interfaceC7000t0.setValue(Boolean.FALSE);
                } else if (interfaceC7000t0J.getValue() != 0) {
                    interfaceC7000t0.setValue(Boolean.TRUE);
                }
                zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                iVarG = O0.i.a.f14365a;
                if (zBooleanValue) {
                    c6994qI.P(1353077497);
                    qVar2 = qVar;
                    rVar6 = rVar5;
                    c6994q3 = c6994qI;
                    aVarB = I.P0.b(c13, i1.f6775h, null, c6994q3, 0, 2);
                    zO3 = c6994q3.O(aVarB);
                    objA5 = c6994q3.A();
                    if (zO3) {
                        a1Var = (a1) interfaceC7000t0J.getValue();
                        if (a1Var != null) {
                            iVarG = Kf.f.g(iVarG);
                        } else {
                            iVarG = Kf.f.g(iVarG);
                        }
                        c6994q3.t(iVarG);
                        objA5 = iVarG;
                    } else {
                        a1Var = (a1) interfaceC7000t0J.getValue();
                        if (a1Var != null) {
                            iVarG = Kf.f.g(iVarG);
                        } else {
                            iVarG = Kf.f.g(iVarG);
                        }
                        c6994q3.t(iVarG);
                        objA5 = iVarG;
                    }
                    iVarG = (O0.i) objA5;
                    c6994q3.Y(false);
                    c6994q2 = c6994q3;
                } else {
                    qVar2 = qVar;
                    C6994q c6994q6 = c6994qI;
                    rVar6 = rVar5;
                    c6994q6.P(1353343539);
                    c6994q6.Y(false);
                    aVarB = null;
                    rVar6.f5859f = null;
                    c6994q2 = c6994q6;
                }
                O0.i iVarD2 = iVar.d1(iVarG.d1(new r.b(aVarB, interfaceC7000t0J, rVar6)));
                objA4 = c6994q2.A();
                if (objA4 == c0912a) {
                    objA4 = new C1173l(rVar6);
                    c6994q2.t(objA4);
                }
                C1173l c1173l2 = (C1173l) objA4;
                int iHashCode2 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T2 = c6994q2.T();
                O0.i iVarC2 = O0.h.c(iVarD2, c6994q2);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar);
                } else {
                    c6994q2.r();
                }
                H1.c(c1173l2, InterfaceC5563g.a.f66771f, c6994q2);
                H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994q2);
                H1.a(c6994q2, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                H1.b(c6994q2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994q2);
                c6994q2.P(-860173498);
                size2 = qVar2.size();
                i16 = 0;
                while (i16 < size2) {
                    M0.q qVar7 = qVar2;
                    A.e eVar2 = (Object) qVar7.get(i16);
                    c6994q2.F(-2026002954, lVar3.invoke(eVar2));
                    pVar = (p308oi.p) k10.d(eVar2);
                    if (pVar == null) {
                        c6994q2.P(1618454323);
                        z14 = false;
                    } else {
                        z14 = false;
                        c6994q2.P(-2026001778);
                        pVar.invoke(c6994q2, 0);
                    }
                    c6994q2.Y(z14);
                    c6994q2.Y(z14);
                    i16++;
                    qVar2 = qVar7;
                }
                c6994q2.Y(false);
                c6994q2.Y(true);
                c6994q = c6994q2;
            } else {
                C6994q c6994q7 = c6994qI;
                c6994q7.I();
                cVar3 = cVar2;
                c6994q = c6994q7;
            }
            lVar4 = lVar3;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new f(c10, iVar, lVar, cVar3, lVar4, rVar, i10, i11);
            }
        }
        i19 |= 3072;
        cVar2 = cVar;
        i12 = i11 & 8;
        if (i12 != 0) {
            if ((i10 & 24576) == 0) {
                lVar3 = lVar2;
                if (c6994qI.C(lVar3)) {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i19 |= i13;
            }
            if ((196608 & i10) == 0) {
                rVar2 = rVar;
                if (c6994qI.C(rVar2)) {
                    i18 = 131072;
                } else {
                    i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i19 |= i18;
            } else {
                rVar2 = rVar;
            }
            if ((74899 & i19) != 74898) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                c0912a = InterfaceC6988n.a.f86081a;
                if (i20 != 0) {
                    cVar3 = O0.c.a.f14339a;
                } else {
                    cVar3 = cVar2;
                }
                if (i12 != 0) {
                    objA6 = c6994qI.A();
                    if (objA6 == c0912a) {
                        objA6 = d.f5757a;
                        c6994qI.t(objA6);
                    }
                    lVar3 = (p308oi.l) objA6;
                }
                nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                i14 = i19 & 14;
                if (i14 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objA = c6994qI.A();
                if (z11) {
                    objA = new r(c10, cVar3, nVar);
                    c6994qI.t(objA);
                } else {
                    objA = new r(c10, cVar3, nVar);
                    c6994qI.t(objA);
                }
                rVar3 = (r) objA;
                if (i14 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Object objA9 = c6994qI.A();
                c1230b0 = c10.f6558a;
                obj = objA9;
                if (z12) {
                    Object[] objArr4 = {c1230b0.f6712b.getValue()};
                    M0.q qVar8 = new M0.q();
                    qVar8.addAll(p042bi.n.m0(objArr4));
                    c6994qI.t(qVar8);
                    obj = qVar8;
                } else {
                    Object[] objArr5 = {c1230b0.f6712b.getValue()};
                    M0.q qVar9 = new M0.q();
                    qVar9.addAll(p042bi.n.m0(objArr5));
                    c6994qI.t(qVar9);
                    obj = qVar9;
                }
                qVar = (M0.q) obj;
                if (i14 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA2 = c6994qI.A();
                if (z13) {
                    objA2 = F.W.b();
                    c6994qI.t(objA2);
                } else {
                    objA2 = F.W.b();
                    c6994qI.t(objA2);
                }
                k10 = (F.K) objA2;
                if (!qVar.contains(c1230b0.f6712b.getValue())) {
                    qVar.clear();
                    qVar.add(c1230b0.f6712b.getValue());
                }
                T value3 = c1230b0.f6712b.getValue();
                c11 = c10.f6561d;
                zC = kotlin.jvm.internal.l.c(value3, c11.getValue());
                c12 = c1230b0.f6712b;
                if (zC) {
                    if (qVar.size() == 1) {
                        qVar.clear();
                        qVar.add(c12.getValue());
                    } else {
                        qVar.clear();
                        qVar.add(c12.getValue());
                    }
                    if (k10.f3551e == 1) {
                        k10.g();
                    } else {
                        k10.g();
                    }
                    rVar3.f5855b = cVar3;
                    rVar3.f5856c = nVar;
                }
                if (!kotlin.jvm.internal.l.c(c12.getValue(), c11.getValue())) {
                    listIterator = qVar.listIterator();
                    i17 = 0;
                    while (true) {
                        uVar = (M0.u) listIterator;
                        listIterator2 = listIterator;
                        if (uVar.hasNext()) {
                            i17 = -1;
                            break;
                        } else if (kotlin.jvm.internal.l.c(lVar3.invoke((Object) uVar.next()), lVar3.invoke((Object) c11.getValue()))) {
                            break;
                            break;
                        } else {
                            i17++;
                            listIterator = listIterator2;
                        }
                    }
                    if (i17 == -1) {
                        qVar.add(c11.getValue());
                    } else {
                        qVar.set(i17, c11.getValue());
                    }
                }
                if (k10.b(c11.getValue())) {
                    c6994qI.P(1966410449);
                    k10.g();
                    size = qVar.size();
                    while (i15 < size) {
                        Object obj5 = qVar.get(i15);
                        r rVar10 = rVar3;
                        k10.m(obj5, H0.i.c(-23915175, true, new e(c10, obj5, lVar6, rVar10, qVar, rVar2), c6994qI));
                        rVar2 = rVar;
                        lVar6 = lVar6;
                        rVar3 = rVar10;
                    }
                    lVar5 = lVar6;
                    rVar4 = rVar3;
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1966410449);
                    k10.g();
                    size = qVar.size();
                    while (i15 < size) {
                        Object obj6 = qVar.get(i15);
                        r rVar11 = rVar3;
                        k10.m(obj6, H0.i.c(-23915175, true, new e(c10, obj6, lVar6, rVar11, qVar, rVar2), c6994qI));
                        rVar2 = rVar;
                        lVar6 = lVar6;
                        rVar3 = rVar11;
                    }
                    lVar5 = lVar6;
                    rVar4 = rVar3;
                    c6994qI.Y(false);
                }
                zO = c6994qI.O(c10.e()) | c6994qI.O(rVar4);
                c1154b0A = c6994qI.A();
                if (zO) {
                    c1154b0A = lVar5.invoke(rVar4);
                    c6994qI.t(c1154b0A);
                } else {
                    c1154b0A = lVar5.invoke(rVar4);
                    c6994qI.t(c1154b0A);
                }
                C1154b0 c1154b2 = (C1154b0) c1154b0A;
                rVar4.getClass();
                zO2 = c6994qI.O(rVar4);
                objA3 = c6994qI.A();
                if (zO2) {
                    objA3 = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objA3);
                } else {
                    objA3 = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objA3);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA3;
                interfaceC7000t0J = C4.f.j(c1154b2.f5741d, c6994qI);
                rVar5 = rVar4;
                c13 = rVar5.f5854a;
                if (kotlin.jvm.internal.l.c(c13.f6558a.f6712b.getValue(), c13.f6561d.getValue())) {
                    interfaceC7000t0.setValue(Boolean.FALSE);
                } else if (interfaceC7000t0J.getValue() != 0) {
                    interfaceC7000t0.setValue(Boolean.TRUE);
                }
                zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                iVarG = O0.i.a.f14365a;
                if (zBooleanValue) {
                    c6994qI.P(1353077497);
                    qVar2 = qVar;
                    rVar6 = rVar5;
                    c6994q3 = c6994qI;
                    aVarB = I.P0.b(c13, i1.f6775h, null, c6994q3, 0, 2);
                    zO3 = c6994q3.O(aVarB);
                    objA5 = c6994q3.A();
                    if (zO3) {
                        a1Var = (a1) interfaceC7000t0J.getValue();
                        if (a1Var != null) {
                            iVarG = Kf.f.g(iVarG);
                        } else {
                            iVarG = Kf.f.g(iVarG);
                        }
                        c6994q3.t(iVarG);
                        objA5 = iVarG;
                    } else {
                        a1Var = (a1) interfaceC7000t0J.getValue();
                        if (a1Var != null) {
                            iVarG = Kf.f.g(iVarG);
                        } else {
                            iVarG = Kf.f.g(iVarG);
                        }
                        c6994q3.t(iVarG);
                        objA5 = iVarG;
                    }
                    iVarG = (O0.i) objA5;
                    c6994q3.Y(false);
                    c6994q2 = c6994q3;
                } else {
                    qVar2 = qVar;
                    C6994q c6994q8 = c6994qI;
                    rVar6 = rVar5;
                    c6994q8.P(1353343539);
                    c6994q8.Y(false);
                    aVarB = null;
                    rVar6.f5859f = null;
                    c6994q2 = c6994q8;
                }
                O0.i iVarD3 = iVar.d1(iVarG.d1(new r.b(aVarB, interfaceC7000t0J, rVar6)));
                objA4 = c6994q2.A();
                if (objA4 == c0912a) {
                    objA4 = new C1173l(rVar6);
                    c6994q2.t(objA4);
                }
                C1173l c1173l3 = (C1173l) objA4;
                int iHashCode3 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T3 = c6994q2.T();
                O0.i iVarC3 = O0.h.c(iVarD3, c6994q2);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar);
                } else {
                    c6994q2.r();
                }
                H1.c(c1173l3, InterfaceC5563g.a.f66771f, c6994q2);
                H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994q2);
                H1.a(c6994q2, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                H1.b(c6994q2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994q2);
                c6994q2.P(-860173498);
                size2 = qVar2.size();
                i16 = 0;
                while (i16 < size2) {
                    M0.q qVar10 = qVar2;
                    A.e eVar3 = (Object) qVar10.get(i16);
                    c6994q2.F(-2026002954, lVar3.invoke(eVar3));
                    pVar = (p308oi.p) k10.d(eVar3);
                    if (pVar == null) {
                        c6994q2.P(1618454323);
                        z14 = false;
                    } else {
                        z14 = false;
                        c6994q2.P(-2026001778);
                        pVar.invoke(c6994q2, 0);
                    }
                    c6994q2.Y(z14);
                    c6994q2.Y(z14);
                    i16++;
                    qVar2 = qVar10;
                }
                c6994q2.Y(false);
                c6994q2.Y(true);
                c6994q = c6994q2;
            } else {
                C6994q c6994q9 = c6994qI;
                c6994q9.I();
                cVar3 = cVar2;
                c6994q = c6994q9;
            }
            lVar4 = lVar3;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new f(c10, iVar, lVar, cVar3, lVar4, rVar, i10, i11);
            }
        }
        i19 |= 24576;
        lVar3 = lVar2;
        if ((196608 & i10) == 0) {
            rVar2 = rVar;
            if (c6994qI.C(rVar2)) {
                i18 = 131072;
            } else {
                i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i19 |= i18;
        } else {
            rVar2 = rVar;
        }
        if ((74899 & i19) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i19 & 1, z10)) {
            c0912a = InterfaceC6988n.a.f86081a;
            if (i20 != 0) {
                cVar3 = O0.c.a.f14339a;
            } else {
                cVar3 = cVar2;
            }
            if (i12 != 0) {
                objA6 = c6994qI.A();
                if (objA6 == c0912a) {
                    objA6 = d.f5757a;
                    c6994qI.t(objA6);
                }
                lVar3 = (p308oi.l) objA6;
            }
            nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
            i14 = i19 & 14;
            if (i14 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA = c6994qI.A();
            if (z11) {
                objA = new r(c10, cVar3, nVar);
                c6994qI.t(objA);
            } else {
                objA = new r(c10, cVar3, nVar);
                c6994qI.t(objA);
            }
            rVar3 = (r) objA;
            if (i14 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            Object objA10 = c6994qI.A();
            c1230b0 = c10.f6558a;
            obj = objA10;
            if (z12) {
                Object[] objArr6 = {c1230b0.f6712b.getValue()};
                M0.q qVar11 = new M0.q();
                qVar11.addAll(p042bi.n.m0(objArr6));
                c6994qI.t(qVar11);
                obj = qVar11;
            } else {
                Object[] objArr7 = {c1230b0.f6712b.getValue()};
                M0.q qVar12 = new M0.q();
                qVar12.addAll(p042bi.n.m0(objArr7));
                c6994qI.t(qVar12);
                obj = qVar12;
            }
            qVar = (M0.q) obj;
            if (i14 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            objA2 = c6994qI.A();
            if (z13) {
                objA2 = F.W.b();
                c6994qI.t(objA2);
            } else {
                objA2 = F.W.b();
                c6994qI.t(objA2);
            }
            k10 = (F.K) objA2;
            if (!qVar.contains(c1230b0.f6712b.getValue())) {
                qVar.clear();
                qVar.add(c1230b0.f6712b.getValue());
            }
            T value4 = c1230b0.f6712b.getValue();
            c11 = c10.f6561d;
            zC = kotlin.jvm.internal.l.c(value4, c11.getValue());
            c12 = c1230b0.f6712b;
            if (zC) {
                if (qVar.size() == 1) {
                    qVar.clear();
                    qVar.add(c12.getValue());
                } else {
                    qVar.clear();
                    qVar.add(c12.getValue());
                }
                if (k10.f3551e == 1) {
                    k10.g();
                } else {
                    k10.g();
                }
                rVar3.f5855b = cVar3;
                rVar3.f5856c = nVar;
            }
            if (!kotlin.jvm.internal.l.c(c12.getValue(), c11.getValue())) {
                listIterator = qVar.listIterator();
                i17 = 0;
                while (true) {
                    uVar = (M0.u) listIterator;
                    listIterator2 = listIterator;
                    if (uVar.hasNext()) {
                        i17 = -1;
                        break;
                    } else if (kotlin.jvm.internal.l.c(lVar3.invoke((Object) uVar.next()), lVar3.invoke((Object) c11.getValue()))) {
                        break;
                        break;
                    } else {
                        i17++;
                        listIterator = listIterator2;
                    }
                }
                if (i17 == -1) {
                    qVar.add(c11.getValue());
                } else {
                    qVar.set(i17, c11.getValue());
                }
            }
            if (k10.b(c11.getValue())) {
                c6994qI.P(1966410449);
                k10.g();
                size = qVar.size();
                while (i15 < size) {
                    Object obj7 = qVar.get(i15);
                    r rVar12 = rVar3;
                    k10.m(obj7, H0.i.c(-23915175, true, new e(c10, obj7, lVar6, rVar12, qVar, rVar2), c6994qI));
                    rVar2 = rVar;
                    lVar6 = lVar6;
                    rVar3 = rVar12;
                }
                lVar5 = lVar6;
                rVar4 = rVar3;
                c6994qI.Y(false);
            } else {
                c6994qI.P(1966410449);
                k10.g();
                size = qVar.size();
                while (i15 < size) {
                    Object obj8 = qVar.get(i15);
                    r rVar13 = rVar3;
                    k10.m(obj8, H0.i.c(-23915175, true, new e(c10, obj8, lVar6, rVar13, qVar, rVar2), c6994qI));
                    rVar2 = rVar;
                    lVar6 = lVar6;
                    rVar3 = rVar13;
                }
                lVar5 = lVar6;
                rVar4 = rVar3;
                c6994qI.Y(false);
            }
            zO = c6994qI.O(c10.e()) | c6994qI.O(rVar4);
            c1154b0A = c6994qI.A();
            if (zO) {
                c1154b0A = lVar5.invoke(rVar4);
                c6994qI.t(c1154b0A);
            } else {
                c1154b0A = lVar5.invoke(rVar4);
                c6994qI.t(c1154b0A);
            }
            C1154b0 c1154b3 = (C1154b0) c1154b0A;
            rVar4.getClass();
            zO2 = c6994qI.O(rVar4);
            objA3 = c6994qI.A();
            if (zO2) {
                objA3 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA3);
            } else {
                objA3 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA3);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA3;
            interfaceC7000t0J = C4.f.j(c1154b3.f5741d, c6994qI);
            rVar5 = rVar4;
            c13 = rVar5.f5854a;
            if (kotlin.jvm.internal.l.c(c13.f6558a.f6712b.getValue(), c13.f6561d.getValue())) {
                interfaceC7000t0.setValue(Boolean.FALSE);
            } else if (interfaceC7000t0J.getValue() != 0) {
                interfaceC7000t0.setValue(Boolean.TRUE);
            }
            zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            iVarG = O0.i.a.f14365a;
            if (zBooleanValue) {
                c6994qI.P(1353077497);
                qVar2 = qVar;
                rVar6 = rVar5;
                c6994q3 = c6994qI;
                aVarB = I.P0.b(c13, i1.f6775h, null, c6994q3, 0, 2);
                zO3 = c6994q3.O(aVarB);
                objA5 = c6994q3.A();
                if (zO3) {
                    a1Var = (a1) interfaceC7000t0J.getValue();
                    if (a1Var != null) {
                        iVarG = Kf.f.g(iVarG);
                    } else {
                        iVarG = Kf.f.g(iVarG);
                    }
                    c6994q3.t(iVarG);
                    objA5 = iVarG;
                } else {
                    a1Var = (a1) interfaceC7000t0J.getValue();
                    if (a1Var != null) {
                        iVarG = Kf.f.g(iVarG);
                    } else {
                        iVarG = Kf.f.g(iVarG);
                    }
                    c6994q3.t(iVarG);
                    objA5 = iVarG;
                }
                iVarG = (O0.i) objA5;
                c6994q3.Y(false);
                c6994q2 = c6994q3;
            } else {
                qVar2 = qVar;
                C6994q c6994q10 = c6994qI;
                rVar6 = rVar5;
                c6994q10.P(1353343539);
                c6994q10.Y(false);
                aVarB = null;
                rVar6.f5859f = null;
                c6994q2 = c6994q10;
            }
            O0.i iVarD4 = iVar.d1(iVarG.d1(new r.b(aVarB, interfaceC7000t0J, rVar6)));
            objA4 = c6994q2.A();
            if (objA4 == c0912a) {
                objA4 = new C1173l(rVar6);
                c6994q2.t(objA4);
            }
            C1173l c1173l4 = (C1173l) objA4;
            int iHashCode4 = Long.hashCode(c6994q2.f86140T);
            p506z0.J0 j0T4 = c6994q2.T();
            O0.i iVarC4 = O0.h.c(iVarD4, c6994q2);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar);
            } else {
                c6994q2.r();
            }
            H1.c(c1173l4, InterfaceC5563g.a.f66771f, c6994q2);
            H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994q2);
            H1.a(c6994q2, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
            H1.b(c6994q2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994q2);
            c6994q2.P(-860173498);
            size2 = qVar2.size();
            i16 = 0;
            while (i16 < size2) {
                M0.q qVar13 = qVar2;
                A.e eVar4 = (Object) qVar13.get(i16);
                c6994q2.F(-2026002954, lVar3.invoke(eVar4));
                pVar = (p308oi.p) k10.d(eVar4);
                if (pVar == null) {
                    c6994q2.P(1618454323);
                    z14 = false;
                } else {
                    z14 = false;
                    c6994q2.P(-2026001778);
                    pVar.invoke(c6994q2, 0);
                }
                c6994q2.Y(z14);
                c6994q2.Y(z14);
                i16++;
                qVar2 = qVar13;
            }
            c6994q2.Y(false);
            c6994q2.Y(true);
            c6994q = c6994q2;
        } else {
            C6994q c6994q11 = c6994qI;
            c6994q11.I();
            cVar3 = cVar2;
            c6994q = c6994q11;
        }
        lVar4 = lVar3;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new f(c10, iVar, lVar, cVar3, lVar4, rVar, i10, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x0119  */
    /* JADX WARN: Code duplicated, block: B:93:0x0129  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final <S> void b(S s10, O0.i iVar, p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar, O0.c cVar, String str, p308oi.l<? super S, ? extends Object> lVar2, p308oi.r<? super InterfaceC1175m, ? super S, ? super InterfaceC6988n, ? super Integer, Unit> rVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar3;
        int i14;
        int i15;
        O0.c cVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z10;
        p308oi.l<? super S, ? extends Object> lVar4;
        O0.i iVar3;
        p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar5;
        O0.c cVar3;
        String str2;
        p506z0.S0 s0A0;
        O0.i iVar4;
        InterfaceC6988n.a.C0912a c0912a;
        p308oi.l<? super InterfaceC1183q<S>, C1154b0> lVar6;
        O0.c cVar4;
        String str3;
        Object objA;
        Object objA2;
        int i20;
        C6994q c6994qI = interfaceC6988n.i(1501828832);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c6994qI.O(s10) : c6994qI.C(s10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    lVar3 = lVar;
                    if (c6994qI.C(lVar3)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        cVar2 = cVar;
                        if (c6994qI.O(cVar2)) {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        } else {
                            i16 = 1024;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 16;
                    if (i17 != 0) {
                        if ((i10 & 24576) == 0) {
                            if (c6994qI.O(str)) {
                                i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                            } else {
                                i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                            }
                            i12 |= i18;
                        }
                        i19 = i12 | 196608;
                        if ((1572864 & i10) == 0) {
                            if (c6994qI.C(rVar)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i19 |= i20;
                        }
                        if ((599187 & i19) != 599186) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c6994qI.s(i19 & 1, z10)) {
                            if (i21 != 0) {
                                iVar4 = O0.i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            c0912a = InterfaceC6988n.a.f86081a;
                            if (i13 != 0) {
                                objA2 = c6994qI.A();
                                if (objA2 == c0912a) {
                                    objA2 = a.f5746a;
                                    c6994qI.t(objA2);
                                }
                                lVar6 = (p308oi.l) objA2;
                            } else {
                                lVar6 = lVar3;
                            }
                            if (i15 != 0) {
                                cVar4 = O0.c.a.f14339a;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i17 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = b.f5747a;
                                c6994qI.t(objA);
                            }
                            p308oi.l<? super S, ? extends Object> lVar7 = (p308oi.l) objA;
                            I.C0 c0E = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                            int i22 = i19 & 8176;
                            int i23 = i19 >> 3;
                            a(c0E, iVar4, lVar6, cVar4, lVar7, rVar, c6994qI, i22 | (57344 & i23) | (i23 & 458752), 0);
                            str2 = str3;
                            iVar3 = iVar4;
                            lVar5 = lVar6;
                            cVar3 = cVar4;
                            lVar4 = lVar7;
                        } else {
                            c6994qI.I();
                            lVar4 = lVar2;
                            iVar3 = iVar2;
                            lVar5 = lVar3;
                            cVar3 = cVar2;
                            str2 = str;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                        }
                    }
                    i12 |= 24576;
                    i19 = i12 | 196608;
                    if ((1572864 & i10) == 0) {
                        if (c6994qI.C(rVar)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i19 |= i20;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i19 & 1, z10)) {
                        if (i21 != 0) {
                            iVar4 = O0.i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i13 != 0) {
                            objA2 = c6994qI.A();
                            if (objA2 == c0912a) {
                                objA2 = a.f5746a;
                                c6994qI.t(objA2);
                            }
                            lVar6 = (p308oi.l) objA2;
                        } else {
                            lVar6 = lVar3;
                        }
                        if (i15 != 0) {
                            cVar4 = O0.c.a.f14339a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i17 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = b.f5747a;
                            c6994qI.t(objA);
                        }
                        p308oi.l<? super S, ? extends Object> lVar8 = (p308oi.l) objA;
                        I.C0 c0E2 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                        int i24 = i19 & 8176;
                        int i25 = i19 >> 3;
                        a(c0E2, iVar4, lVar6, cVar4, lVar8, rVar, c6994qI, i24 | (57344 & i25) | (i25 & 458752), 0);
                        str2 = str3;
                        iVar3 = iVar4;
                        lVar5 = lVar6;
                        cVar3 = cVar4;
                        lVar4 = lVar8;
                    } else {
                        c6994qI.I();
                        lVar4 = lVar2;
                        iVar3 = iVar2;
                        lVar5 = lVar3;
                        cVar3 = cVar2;
                        str2 = str;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                    }
                }
                i12 |= 3072;
                cVar2 = cVar;
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        if (c6994qI.O(str)) {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i12 | 196608;
                    if ((1572864 & i10) == 0) {
                        if (c6994qI.C(rVar)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i19 |= i20;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i19 & 1, z10)) {
                        if (i21 != 0) {
                            iVar4 = O0.i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i13 != 0) {
                            objA2 = c6994qI.A();
                            if (objA2 == c0912a) {
                                objA2 = a.f5746a;
                                c6994qI.t(objA2);
                            }
                            lVar6 = (p308oi.l) objA2;
                        } else {
                            lVar6 = lVar3;
                        }
                        if (i15 != 0) {
                            cVar4 = O0.c.a.f14339a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i17 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = b.f5747a;
                            c6994qI.t(objA);
                        }
                        p308oi.l<? super S, ? extends Object> lVar9 = (p308oi.l) objA;
                        I.C0 c0E3 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                        int i26 = i19 & 8176;
                        int i27 = i19 >> 3;
                        a(c0E3, iVar4, lVar6, cVar4, lVar9, rVar, c6994qI, i26 | (57344 & i27) | (i27 & 458752), 0);
                        str2 = str3;
                        iVar3 = iVar4;
                        lVar5 = lVar6;
                        cVar3 = cVar4;
                        lVar4 = lVar9;
                    } else {
                        c6994qI.I();
                        lVar4 = lVar2;
                        iVar3 = iVar2;
                        lVar5 = lVar3;
                        cVar3 = cVar2;
                        str2 = str;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                    }
                }
                i12 |= 24576;
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c6994qI.C(rVar)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i13 != 0) {
                        objA2 = c6994qI.A();
                        if (objA2 == c0912a) {
                            objA2 = a.f5746a;
                            c6994qI.t(objA2);
                        }
                        lVar6 = (p308oi.l) objA2;
                    } else {
                        lVar6 = lVar3;
                    }
                    if (i15 != 0) {
                        cVar4 = O0.c.a.f14339a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f5747a;
                        c6994qI.t(objA);
                    }
                    p308oi.l<? super S, ? extends Object> lVar10 = (p308oi.l) objA;
                    I.C0 c0E4 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i28 = i19 & 8176;
                    int i29 = i19 >> 3;
                    a(c0E4, iVar4, lVar6, cVar4, lVar10, rVar, c6994qI, i28 | (57344 & i29) | (i29 & 458752), 0);
                    str2 = str3;
                    iVar3 = iVar4;
                    lVar5 = lVar6;
                    cVar3 = cVar4;
                    lVar4 = lVar10;
                } else {
                    c6994qI.I();
                    lVar4 = lVar2;
                    iVar3 = iVar2;
                    lVar5 = lVar3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                }
            }
            i12 |= BR.showDescription;
            lVar3 = lVar;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    cVar2 = cVar;
                    if (c6994qI.O(cVar2)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        if (c6994qI.O(str)) {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i12 | 196608;
                    if ((1572864 & i10) == 0) {
                        if (c6994qI.C(rVar)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i19 |= i20;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i19 & 1, z10)) {
                        if (i21 != 0) {
                            iVar4 = O0.i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i13 != 0) {
                            objA2 = c6994qI.A();
                            if (objA2 == c0912a) {
                                objA2 = a.f5746a;
                                c6994qI.t(objA2);
                            }
                            lVar6 = (p308oi.l) objA2;
                        } else {
                            lVar6 = lVar3;
                        }
                        if (i15 != 0) {
                            cVar4 = O0.c.a.f14339a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i17 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = b.f5747a;
                            c6994qI.t(objA);
                        }
                        p308oi.l<? super S, ? extends Object> lVar11 = (p308oi.l) objA;
                        I.C0 c0E5 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                        int i210 = i19 & 8176;
                        int i211 = i19 >> 3;
                        a(c0E5, iVar4, lVar6, cVar4, lVar11, rVar, c6994qI, i210 | (57344 & i211) | (i211 & 458752), 0);
                        str2 = str3;
                        iVar3 = iVar4;
                        lVar5 = lVar6;
                        cVar3 = cVar4;
                        lVar4 = lVar11;
                    } else {
                        c6994qI.I();
                        lVar4 = lVar2;
                        iVar3 = iVar2;
                        lVar5 = lVar3;
                        cVar3 = cVar2;
                        str2 = str;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                    }
                }
                i12 |= 24576;
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c6994qI.C(rVar)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i13 != 0) {
                        objA2 = c6994qI.A();
                        if (objA2 == c0912a) {
                            objA2 = a.f5746a;
                            c6994qI.t(objA2);
                        }
                        lVar6 = (p308oi.l) objA2;
                    } else {
                        lVar6 = lVar3;
                    }
                    if (i15 != 0) {
                        cVar4 = O0.c.a.f14339a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f5747a;
                        c6994qI.t(objA);
                    }
                    p308oi.l<? super S, ? extends Object> lVar12 = (p308oi.l) objA;
                    I.C0 c0E6 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i212 = i19 & 8176;
                    int i213 = i19 >> 3;
                    a(c0E6, iVar4, lVar6, cVar4, lVar12, rVar, c6994qI, i212 | (57344 & i213) | (i213 & 458752), 0);
                    str2 = str3;
                    iVar3 = iVar4;
                    lVar5 = lVar6;
                    cVar3 = cVar4;
                    lVar4 = lVar12;
                } else {
                    c6994qI.I();
                    lVar4 = lVar2;
                    iVar3 = iVar2;
                    lVar5 = lVar3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                }
            }
            i12 |= 3072;
            cVar2 = cVar;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    if (c6994qI.O(str)) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c6994qI.C(rVar)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i13 != 0) {
                        objA2 = c6994qI.A();
                        if (objA2 == c0912a) {
                            objA2 = a.f5746a;
                            c6994qI.t(objA2);
                        }
                        lVar6 = (p308oi.l) objA2;
                    } else {
                        lVar6 = lVar3;
                    }
                    if (i15 != 0) {
                        cVar4 = O0.c.a.f14339a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f5747a;
                        c6994qI.t(objA);
                    }
                    p308oi.l<? super S, ? extends Object> lVar13 = (p308oi.l) objA;
                    I.C0 c0E7 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i214 = i19 & 8176;
                    int i215 = i19 >> 3;
                    a(c0E7, iVar4, lVar6, cVar4, lVar13, rVar, c6994qI, i214 | (57344 & i215) | (i215 & 458752), 0);
                    str2 = str3;
                    iVar3 = iVar4;
                    lVar5 = lVar6;
                    cVar3 = cVar4;
                    lVar4 = lVar13;
                } else {
                    c6994qI.I();
                    lVar4 = lVar2;
                    iVar3 = iVar2;
                    lVar5 = lVar3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                }
            }
            i12 |= 24576;
            i19 = i12 | 196608;
            if ((1572864 & i10) == 0) {
                if (c6994qI.C(rVar)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i19 |= i20;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                if (i21 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (i13 != 0) {
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = a.f5746a;
                        c6994qI.t(objA2);
                    }
                    lVar6 = (p308oi.l) objA2;
                } else {
                    lVar6 = lVar3;
                }
                if (i15 != 0) {
                    cVar4 = O0.c.a.f14339a;
                } else {
                    cVar4 = cVar2;
                }
                if (i17 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = b.f5747a;
                    c6994qI.t(objA);
                }
                p308oi.l<? super S, ? extends Object> lVar14 = (p308oi.l) objA;
                I.C0 c0E8 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                int i216 = i19 & 8176;
                int i217 = i19 >> 3;
                a(c0E8, iVar4, lVar6, cVar4, lVar14, rVar, c6994qI, i216 | (57344 & i217) | (i217 & 458752), 0);
                str2 = str3;
                iVar3 = iVar4;
                lVar5 = lVar6;
                cVar3 = cVar4;
                lVar4 = lVar14;
            } else {
                c6994qI.I();
                lVar4 = lVar2;
                iVar3 = iVar2;
                lVar5 = lVar3;
                cVar3 = cVar2;
                str2 = str;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                lVar3 = lVar;
                if (c6994qI.C(lVar3)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    cVar2 = cVar;
                    if (c6994qI.O(cVar2)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        if (c6994qI.O(str)) {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i12 | 196608;
                    if ((1572864 & i10) == 0) {
                        if (c6994qI.C(rVar)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i19 |= i20;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i19 & 1, z10)) {
                        if (i21 != 0) {
                            iVar4 = O0.i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i13 != 0) {
                            objA2 = c6994qI.A();
                            if (objA2 == c0912a) {
                                objA2 = a.f5746a;
                                c6994qI.t(objA2);
                            }
                            lVar6 = (p308oi.l) objA2;
                        } else {
                            lVar6 = lVar3;
                        }
                        if (i15 != 0) {
                            cVar4 = O0.c.a.f14339a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i17 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = b.f5747a;
                            c6994qI.t(objA);
                        }
                        p308oi.l<? super S, ? extends Object> lVar15 = (p308oi.l) objA;
                        I.C0 c0E9 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                        int i218 = i19 & 8176;
                        int i219 = i19 >> 3;
                        a(c0E9, iVar4, lVar6, cVar4, lVar15, rVar, c6994qI, i218 | (57344 & i219) | (i219 & 458752), 0);
                        str2 = str3;
                        iVar3 = iVar4;
                        lVar5 = lVar6;
                        cVar3 = cVar4;
                        lVar4 = lVar15;
                    } else {
                        c6994qI.I();
                        lVar4 = lVar2;
                        iVar3 = iVar2;
                        lVar5 = lVar3;
                        cVar3 = cVar2;
                        str2 = str;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                    }
                }
                i12 |= 24576;
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c6994qI.C(rVar)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i13 != 0) {
                        objA2 = c6994qI.A();
                        if (objA2 == c0912a) {
                            objA2 = a.f5746a;
                            c6994qI.t(objA2);
                        }
                        lVar6 = (p308oi.l) objA2;
                    } else {
                        lVar6 = lVar3;
                    }
                    if (i15 != 0) {
                        cVar4 = O0.c.a.f14339a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f5747a;
                        c6994qI.t(objA);
                    }
                    p308oi.l<? super S, ? extends Object> lVar16 = (p308oi.l) objA;
                    I.C0 c0E10 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i2110 = i19 & 8176;
                    int i2111 = i19 >> 3;
                    a(c0E10, iVar4, lVar6, cVar4, lVar16, rVar, c6994qI, i2110 | (57344 & i2111) | (i2111 & 458752), 0);
                    str2 = str3;
                    iVar3 = iVar4;
                    lVar5 = lVar6;
                    cVar3 = cVar4;
                    lVar4 = lVar16;
                } else {
                    c6994qI.I();
                    lVar4 = lVar2;
                    iVar3 = iVar2;
                    lVar5 = lVar3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                }
            }
            i12 |= 3072;
            cVar2 = cVar;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    if (c6994qI.O(str)) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c6994qI.C(rVar)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i13 != 0) {
                        objA2 = c6994qI.A();
                        if (objA2 == c0912a) {
                            objA2 = a.f5746a;
                            c6994qI.t(objA2);
                        }
                        lVar6 = (p308oi.l) objA2;
                    } else {
                        lVar6 = lVar3;
                    }
                    if (i15 != 0) {
                        cVar4 = O0.c.a.f14339a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f5747a;
                        c6994qI.t(objA);
                    }
                    p308oi.l<? super S, ? extends Object> lVar17 = (p308oi.l) objA;
                    I.C0 c0E11 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i2112 = i19 & 8176;
                    int i2113 = i19 >> 3;
                    a(c0E11, iVar4, lVar6, cVar4, lVar17, rVar, c6994qI, i2112 | (57344 & i2113) | (i2113 & 458752), 0);
                    str2 = str3;
                    iVar3 = iVar4;
                    lVar5 = lVar6;
                    cVar3 = cVar4;
                    lVar4 = lVar17;
                } else {
                    c6994qI.I();
                    lVar4 = lVar2;
                    iVar3 = iVar2;
                    lVar5 = lVar3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                }
            }
            i12 |= 24576;
            i19 = i12 | 196608;
            if ((1572864 & i10) == 0) {
                if (c6994qI.C(rVar)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i19 |= i20;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                if (i21 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (i13 != 0) {
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = a.f5746a;
                        c6994qI.t(objA2);
                    }
                    lVar6 = (p308oi.l) objA2;
                } else {
                    lVar6 = lVar3;
                }
                if (i15 != 0) {
                    cVar4 = O0.c.a.f14339a;
                } else {
                    cVar4 = cVar2;
                }
                if (i17 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = b.f5747a;
                    c6994qI.t(objA);
                }
                p308oi.l<? super S, ? extends Object> lVar18 = (p308oi.l) objA;
                I.C0 c0E12 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                int i2114 = i19 & 8176;
                int i2115 = i19 >> 3;
                a(c0E12, iVar4, lVar6, cVar4, lVar18, rVar, c6994qI, i2114 | (57344 & i2115) | (i2115 & 458752), 0);
                str2 = str3;
                iVar3 = iVar4;
                lVar5 = lVar6;
                cVar3 = cVar4;
                lVar4 = lVar18;
            } else {
                c6994qI.I();
                lVar4 = lVar2;
                iVar3 = iVar2;
                lVar5 = lVar3;
                cVar3 = cVar2;
                str2 = str;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
            }
        }
        i12 |= BR.showDescription;
        lVar3 = lVar;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                cVar2 = cVar;
                if (c6994qI.O(cVar2)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    if (c6994qI.O(str)) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c6994qI.C(rVar)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        iVar4 = O0.i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i13 != 0) {
                        objA2 = c6994qI.A();
                        if (objA2 == c0912a) {
                            objA2 = a.f5746a;
                            c6994qI.t(objA2);
                        }
                        lVar6 = (p308oi.l) objA2;
                    } else {
                        lVar6 = lVar3;
                    }
                    if (i15 != 0) {
                        cVar4 = O0.c.a.f14339a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f5747a;
                        c6994qI.t(objA);
                    }
                    p308oi.l<? super S, ? extends Object> lVar19 = (p308oi.l) objA;
                    I.C0 c0E13 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i2116 = i19 & 8176;
                    int i2117 = i19 >> 3;
                    a(c0E13, iVar4, lVar6, cVar4, lVar19, rVar, c6994qI, i2116 | (57344 & i2117) | (i2117 & 458752), 0);
                    str2 = str3;
                    iVar3 = iVar4;
                    lVar5 = lVar6;
                    cVar3 = cVar4;
                    lVar4 = lVar19;
                } else {
                    c6994qI.I();
                    lVar4 = lVar2;
                    iVar3 = iVar2;
                    lVar5 = lVar3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
                }
            }
            i12 |= 24576;
            i19 = i12 | 196608;
            if ((1572864 & i10) == 0) {
                if (c6994qI.C(rVar)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i19 |= i20;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                if (i21 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (i13 != 0) {
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = a.f5746a;
                        c6994qI.t(objA2);
                    }
                    lVar6 = (p308oi.l) objA2;
                } else {
                    lVar6 = lVar3;
                }
                if (i15 != 0) {
                    cVar4 = O0.c.a.f14339a;
                } else {
                    cVar4 = cVar2;
                }
                if (i17 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = b.f5747a;
                    c6994qI.t(objA);
                }
                p308oi.l<? super S, ? extends Object> lVar110 = (p308oi.l) objA;
                I.C0 c0E14 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                int i2118 = i19 & 8176;
                int i2119 = i19 >> 3;
                a(c0E14, iVar4, lVar6, cVar4, lVar110, rVar, c6994qI, i2118 | (57344 & i2119) | (i2119 & 458752), 0);
                str2 = str3;
                iVar3 = iVar4;
                lVar5 = lVar6;
                cVar3 = cVar4;
                lVar4 = lVar110;
            } else {
                c6994qI.I();
                lVar4 = lVar2;
                iVar3 = iVar2;
                lVar5 = lVar3;
                cVar3 = cVar2;
                str2 = str;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
            }
        }
        i12 |= 3072;
        cVar2 = cVar;
        i17 = i11 & 16;
        if (i17 != 0) {
            if ((i10 & 24576) == 0) {
                if (c6994qI.O(str)) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            i19 = i12 | 196608;
            if ((1572864 & i10) == 0) {
                if (c6994qI.C(rVar)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i19 |= i20;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                if (i21 != 0) {
                    iVar4 = O0.i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (i13 != 0) {
                    objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = a.f5746a;
                        c6994qI.t(objA2);
                    }
                    lVar6 = (p308oi.l) objA2;
                } else {
                    lVar6 = lVar3;
                }
                if (i15 != 0) {
                    cVar4 = O0.c.a.f14339a;
                } else {
                    cVar4 = cVar2;
                }
                if (i17 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = b.f5747a;
                    c6994qI.t(objA);
                }
                p308oi.l<? super S, ? extends Object> lVar111 = (p308oi.l) objA;
                I.C0 c0E15 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
                int i21110 = i19 & 8176;
                int i21111 = i19 >> 3;
                a(c0E15, iVar4, lVar6, cVar4, lVar111, rVar, c6994qI, i21110 | (57344 & i21111) | (i21111 & 458752), 0);
                str2 = str3;
                iVar3 = iVar4;
                lVar5 = lVar6;
                cVar3 = cVar4;
                lVar4 = lVar111;
            } else {
                c6994qI.I();
                lVar4 = lVar2;
                iVar3 = iVar2;
                lVar5 = lVar3;
                cVar3 = cVar2;
                str2 = str;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
            }
        }
        i12 |= 24576;
        i19 = i12 | 196608;
        if ((1572864 & i10) == 0) {
            if (c6994qI.C(rVar)) {
                i20 = 1048576;
            } else {
                i20 = 524288;
            }
            i19 |= i20;
        }
        if ((599187 & i19) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i19 & 1, z10)) {
            if (i21 != 0) {
                iVar4 = O0.i.a.f14365a;
            } else {
                iVar4 = iVar2;
            }
            c0912a = InterfaceC6988n.a.f86081a;
            if (i13 != 0) {
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = a.f5746a;
                    c6994qI.t(objA2);
                }
                lVar6 = (p308oi.l) objA2;
            } else {
                lVar6 = lVar3;
            }
            if (i15 != 0) {
                cVar4 = O0.c.a.f14339a;
            } else {
                cVar4 = cVar2;
            }
            if (i17 != 0) {
                str3 = "AnimatedContent";
            } else {
                str3 = str;
            }
            objA = c6994qI.A();
            if (objA == c0912a) {
                objA = b.f5747a;
                c6994qI.t(objA);
            }
            p308oi.l<? super S, ? extends Object> lVar112 = (p308oi.l) objA;
            I.C0 c0E16 = I.P0.e(s10, str3, c6994qI, (i19 & 14) | ((i19 >> 9) & 112), 0);
            int i21112 = i19 & 8176;
            int i21113 = i19 >> 3;
            a(c0E16, iVar4, lVar6, cVar4, lVar112, rVar, c6994qI, i21112 | (57344 & i21113) | (i21113 & 458752), 0);
            str2 = str3;
            iVar3 = iVar4;
            lVar5 = lVar6;
            cVar3 = cVar4;
            lVar4 = lVar112;
        } else {
            c6994qI.I();
            lVar4 = lVar2;
            iVar3 = iVar2;
            lVar5 = lVar3;
            cVar3 = cVar2;
            str2 = str;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0060c(s10, iVar3, lVar5, cVar3, str2, lVar4, rVar, i10, i11);
        }
    }

    public static b1 c(C1843s c1843s, int i10) {
        boolean z10 = (i10 & 1) != 0;
        p308oi.p pVar = c1843s;
        if ((i10 & 2) != 0) {
            pVar = C1171k.f5817a;
        }
        return new b1(z10, pVar);
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: H.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<S> extends kotlin.jvm.internal.n implements p308oi.l<S, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5747a = new b(1);

        @Override // p308oi.l
        public final S invoke(S s10) {
            return s10;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: H.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<S> extends kotlin.jvm.internal.n implements p308oi.l<S, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f5757a = new d(1);

        @Override // p308oi.l
        public final S invoke(S s10) {
            return s10;
        }
    }
}
