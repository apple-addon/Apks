package com.google.protobuf;

import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4906p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final C4908q.b f55949A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final I.f f55950B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final C4908q.b f55951C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final I.f f55952D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final C4908q.b f55953E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final I.f f55954F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C4908q.b f55955G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final I.f f55956H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C4908q.b f55957I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final I.f f55958J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C4908q.b f55959K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final I.f f55960L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C4908q.b f55961M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final I.f f55962N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final C4908q.b f55963O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final I.f f55964P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final C4908q.b f55965Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final I.f f55966R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final C4908q.b f55967S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final I.f f55968T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final C4908q.b f55969U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final I.f f55970V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4908q.b f55971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I.f f55972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4908q.b f55973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I.f f55974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4908q.b f55975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I.f f55976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4908q.b f55977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I.f f55978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C4908q.b f55979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final I.f f55980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C4908q.b f55981k;
    public static final I.f l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C4908q.b f55982m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final I.f f55983n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C4908q.b f55984o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final I.f f55985p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C4908q.b f55986q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final I.f f55987r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C4908q.b f55988s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final I.f f55989t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C4908q.b f55990u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final I.f f55991v;
    public static final C4908q.b w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final I.f f55992x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C4908q.b f55993y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final I.f f55994z;

    /* JADX INFO: renamed from: com.google.protobuf.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends I implements InterfaceC4895j0 {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Serializable f55998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<g> f55999c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<g> f56000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<a> f56001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<b> f56002f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<c> f56003g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<n> f56004h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public k f56005j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<d> f56006k;
        public Q l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public byte f56007x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f55996y = new a();

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        @Deprecated
        public static final C0649a f55995H = new C0649a();

        /* JADX INFO: renamed from: com.google.protobuf.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0649a extends AbstractC4880c<a> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = a.f55996y.toBuilder();
                try {
                    builder.l(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public z0<n, n.b, Object> f56008H;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            public k f56009L;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            public C0<k, k.b, Object> f56010M;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            public List<d> f56011Q;

            /* JADX INFO: renamed from: T, reason: collision with root package name */
            public z0<d, d.b, Object> f56012T;

            /* JADX INFO: renamed from: U, reason: collision with root package name */
            public Q f56013U;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Serializable f56015b = "";

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public List<g> f56016c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public z0<g, g.b, Object> f56017d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public List<g> f56018e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public z0<g, g.b, Object> f56019f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public List<a> f56020g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public z0<a, b, Object> f56021h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public List<b> f56022j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public z0<b, b.C0652b, Object> f56023k;
            public List<c> l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public z0<c, c.b, Object> f56024x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public List<n> f56025y;

            public b() {
                List list = Collections.EMPTY_LIST;
                this.f56016c = list;
                this.f56018e = list;
                this.f56020g = list;
                this.f56022j = list;
                this.l = list;
                this.f56025y = list;
                this.f56011Q = list;
                this.f56013U = P.f55801c;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final a buildPartial() {
                int i10;
                a aVar = new a(this);
                aVar.f55998b = "";
                aVar.f56007x = (byte) -1;
                z0<g, g.b, Object> z0Var = this.f56017d;
                if (z0Var == null) {
                    if ((this.f56014a & 2) != 0) {
                        this.f56016c = Collections.unmodifiableList(this.f56016c);
                        this.f56014a &= -3;
                    }
                    aVar.f55999c = this.f56016c;
                } else {
                    aVar.f55999c = z0Var.g();
                }
                z0<g, g.b, Object> z0Var2 = this.f56019f;
                if (z0Var2 == null) {
                    if ((this.f56014a & 4) != 0) {
                        this.f56018e = Collections.unmodifiableList(this.f56018e);
                        this.f56014a &= -5;
                    }
                    aVar.f56000d = this.f56018e;
                } else {
                    aVar.f56000d = z0Var2.g();
                }
                z0<a, b, Object> z0Var3 = this.f56021h;
                if (z0Var3 == null) {
                    if ((this.f56014a & 8) != 0) {
                        this.f56020g = Collections.unmodifiableList(this.f56020g);
                        this.f56014a &= -9;
                    }
                    aVar.f56001e = this.f56020g;
                } else {
                    aVar.f56001e = z0Var3.g();
                }
                z0<b, b.C0652b, Object> z0Var4 = this.f56023k;
                if (z0Var4 == null) {
                    if ((this.f56014a & 16) != 0) {
                        this.f56022j = Collections.unmodifiableList(this.f56022j);
                        this.f56014a &= -17;
                    }
                    aVar.f56002f = this.f56022j;
                } else {
                    aVar.f56002f = z0Var4.g();
                }
                z0<c, c.b, Object> z0Var5 = this.f56024x;
                if (z0Var5 == null) {
                    if ((this.f56014a & 32) != 0) {
                        this.l = Collections.unmodifiableList(this.l);
                        this.f56014a &= -33;
                    }
                    aVar.f56003g = this.l;
                } else {
                    aVar.f56003g = z0Var5.g();
                }
                z0<n, n.b, Object> z0Var6 = this.f56008H;
                if (z0Var6 == null) {
                    if ((this.f56014a & 64) != 0) {
                        this.f56025y = Collections.unmodifiableList(this.f56025y);
                        this.f56014a &= -65;
                    }
                    aVar.f56004h = this.f56025y;
                } else {
                    aVar.f56004h = z0Var6.g();
                }
                z0<d, d.b, Object> z0Var7 = this.f56012T;
                if (z0Var7 == null) {
                    if ((this.f56014a & 256) != 0) {
                        this.f56011Q = Collections.unmodifiableList(this.f56011Q);
                        this.f56014a &= -257;
                    }
                    aVar.f56006k = this.f56011Q;
                } else {
                    aVar.f56006k = z0Var7.g();
                }
                if ((this.f56014a & 512) != 0) {
                    this.f56013U = this.f56013U.o();
                    this.f56014a &= -513;
                }
                aVar.l = this.f56013U;
                int i11 = this.f56014a;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        aVar.f55998b = this.f56015b;
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if ((i11 & 128) != 0) {
                        C0<k, k.b, Object> c10 = this.f56010M;
                        aVar.f56005j = c10 == null ? this.f56009L : (k) c10.b();
                        i10 |= 2;
                    }
                    aVar.f55997a |= i10;
                }
                onBuilt();
                return aVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56014a = 0;
                this.f56015b = "";
                z0<g, g.b, Object> z0Var = this.f56017d;
                if (z0Var == null) {
                    this.f56016c = Collections.EMPTY_LIST;
                } else {
                    this.f56016c = null;
                    z0Var.h();
                }
                this.f56014a &= -3;
                z0<g, g.b, Object> z0Var2 = this.f56019f;
                if (z0Var2 == null) {
                    this.f56018e = Collections.EMPTY_LIST;
                } else {
                    this.f56018e = null;
                    z0Var2.h();
                }
                this.f56014a &= -5;
                z0<a, b, Object> z0Var3 = this.f56021h;
                if (z0Var3 == null) {
                    this.f56020g = Collections.EMPTY_LIST;
                } else {
                    this.f56020g = null;
                    z0Var3.h();
                }
                this.f56014a &= -9;
                z0<b, b.C0652b, Object> z0Var4 = this.f56023k;
                if (z0Var4 == null) {
                    this.f56022j = Collections.EMPTY_LIST;
                } else {
                    this.f56022j = null;
                    z0Var4.h();
                }
                this.f56014a &= -17;
                z0<c, c.b, Object> z0Var5 = this.f56024x;
                if (z0Var5 == null) {
                    this.l = Collections.EMPTY_LIST;
                } else {
                    this.l = null;
                    z0Var5.h();
                }
                this.f56014a &= -33;
                z0<n, n.b, Object> z0Var6 = this.f56008H;
                if (z0Var6 == null) {
                    this.f56025y = Collections.EMPTY_LIST;
                } else {
                    this.f56025y = null;
                    z0Var6.h();
                }
                this.f56014a &= -65;
                this.f56009L = null;
                C0<k, k.b, Object> c10 = this.f56010M;
                if (c10 != null) {
                    c10.f55632a = null;
                    this.f56010M = null;
                }
                z0<d, d.b, Object> z0Var7 = this.f56012T;
                if (z0Var7 == null) {
                    this.f56011Q = Collections.EMPTY_LIST;
                } else {
                    this.f56011Q = null;
                    z0Var7.h();
                }
                int i10 = this.f56014a;
                this.f56014a = i10 & (-257);
                this.f56013U = P.f55801c;
                this.f56014a = i10 & (-769);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                a aVarBuildPartial = buildPartial();
                if (aVarBuildPartial.isInitialized()) {
                    return aVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) aVarBuildPartial);
            }

            public final void c() {
                if ((this.f56014a & 32) == 0) {
                    this.l = new ArrayList(this.l);
                    this.f56014a |= 32;
                }
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final z0<b, b.C0652b, Object> e() {
                if (this.f56023k == null) {
                    this.f56023k = new z0<>(this.f56022j, (this.f56014a & 16) != 0, getParentForChildren(), isClean());
                    this.f56022j = null;
                }
                return this.f56023k;
            }

            public final z0<g, g.b, Object> f() {
                if (this.f56019f == null) {
                    this.f56019f = new z0<>(this.f56018e, (this.f56014a & 4) != 0, getParentForChildren(), isClean());
                    this.f56018e = null;
                }
                return this.f56019f;
            }

            public final z0<c, c.b, Object> g() {
                if (this.f56024x == null) {
                    this.f56024x = new z0<>(this.l, (this.f56014a & 32) != 0, getParentForChildren(), isClean());
                    this.l = null;
                }
                return this.f56024x;
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return a.f55996y;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55973c;
            }

            public final C0<k, k.b, Object> getOptionsFieldBuilder() {
                k kVar;
                C0<k, k.b, Object> c10 = this.f56010M;
                if (c10 == null) {
                    if (c10 == null) {
                        kVar = this.f56009L;
                        if (kVar == null) {
                            kVar = k.f56240j;
                        }
                    } else {
                        kVar = (k) c10.e();
                    }
                    this.f56010M = new C0<>(kVar, getParentForChildren(), isClean());
                    this.f56009L = null;
                }
                return this.f56010M;
            }

            public final z0<g, g.b, Object> h() {
                if (this.f56017d == null) {
                    this.f56017d = new z0<>(this.f56016c, (this.f56014a & 2) != 0, getParentForChildren(), isClean());
                    this.f56016c = null;
                }
                return this.f56017d;
            }

            public final z0<a, b, Object> i() {
                if (this.f56021h == null) {
                    this.f56021h = new z0<>(this.f56020g, (this.f56014a & 8) != 0, getParentForChildren(), isClean());
                    this.f56020g = null;
                }
                return this.f56021h;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55974d;
                fVar.c(a.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                k kVar;
                int i10 = 0;
                while (true) {
                    z0<g, g.b, Object> z0Var = this.f56017d;
                    if (i10 < (z0Var == null ? this.f56016c.size() : z0Var.f56488b.size())) {
                        z0<g, g.b, Object> z0Var2 = this.f56017d;
                        if (!(z0Var2 == null ? this.f56016c.get(i10) : (g) z0Var2.m(i10, false)).isInitialized()) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 0;
                        while (true) {
                            z0<g, g.b, Object> z0Var3 = this.f56019f;
                            if (i11 < (z0Var3 == null ? this.f56018e.size() : z0Var3.f56488b.size())) {
                                z0<g, g.b, Object> z0Var4 = this.f56019f;
                                if (!(z0Var4 == null ? this.f56018e.get(i11) : (g) z0Var4.m(i11, false)).isInitialized()) {
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 0;
                                while (true) {
                                    z0<a, b, Object> z0Var5 = this.f56021h;
                                    if (i12 < (z0Var5 == null ? this.f56020g.size() : z0Var5.f56488b.size())) {
                                        z0<a, b, Object> z0Var6 = this.f56021h;
                                        if (!(z0Var6 == null ? this.f56020g.get(i12) : (a) z0Var6.m(i12, false)).isInitialized()) {
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 0;
                                        while (true) {
                                            z0<b, b.C0652b, Object> z0Var7 = this.f56023k;
                                            if (i13 < (z0Var7 == null ? this.f56022j.size() : z0Var7.f56488b.size())) {
                                                z0<b, b.C0652b, Object> z0Var8 = this.f56023k;
                                                if (!(z0Var8 == null ? this.f56022j.get(i13) : (b) z0Var8.m(i13, false)).isInitialized()) {
                                                    break;
                                                }
                                                i13++;
                                            } else {
                                                int i14 = 0;
                                                while (true) {
                                                    z0<c, c.b, Object> z0Var9 = this.f56024x;
                                                    if (i14 < (z0Var9 == null ? this.l.size() : z0Var9.f56488b.size())) {
                                                        z0<c, c.b, Object> z0Var10 = this.f56024x;
                                                        if (!(z0Var10 == null ? this.l.get(i14) : (c) z0Var10.m(i14, false)).isInitialized()) {
                                                            break;
                                                        }
                                                        i14++;
                                                    } else {
                                                        int i15 = 0;
                                                        while (true) {
                                                            z0<n, n.b, Object> z0Var11 = this.f56008H;
                                                            if (i15 >= (z0Var11 == null ? this.f56025y.size() : z0Var11.f56488b.size())) {
                                                                if ((this.f56014a & 128) == 0) {
                                                                    return true;
                                                                }
                                                                C0<k, k.b, Object> c10 = this.f56010M;
                                                                if (c10 == null) {
                                                                    kVar = this.f56009L;
                                                                    if (kVar == null) {
                                                                        kVar = k.f56240j;
                                                                    }
                                                                } else {
                                                                    kVar = (k) c10.e();
                                                                }
                                                                if (!kVar.isInitialized()) {
                                                                    break;
                                                                }
                                                                return true;
                                                            }
                                                            z0<n, n.b, Object> z0Var12 = this.f56008H;
                                                            if (!(z0Var12 == null ? this.f56025y.get(i15) : (n) z0Var12.m(i15, false)).isInitialized()) {
                                                                break;
                                                            }
                                                            i15++;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }

            public final z0<n, n.b, Object> j() {
                if (this.f56008H == null) {
                    this.f56008H = new z0<>(this.f56025y, (this.f56014a & 64) != 0, getParentForChildren(), isClean());
                    this.f56025y = null;
                }
                return this.f56008H;
            }

            public final z0<d, d.b, Object> k() {
                if (this.f56012T == null) {
                    this.f56012T = new z0<>(this.f56011Q, (this.f56014a & 256) != 0, getParentForChildren(), isClean());
                    this.f56011Q = null;
                }
                return this.f56012T;
            }

            public final void l(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            switch (iF) {
                                case 0:
                                    break;
                                case 10:
                                    this.f56015b = abstractC4892i.m();
                                    this.f56014a |= 1;
                                    continue;
                                case 18:
                                    g gVar = (g) abstractC4892i.v(g.f56116L, c4919x);
                                    z0<g, g.b, Object> z0Var = this.f56017d;
                                    if (z0Var == null) {
                                        if ((this.f56014a & 2) == 0) {
                                            this.f56016c = new ArrayList(this.f56016c);
                                            this.f56014a |= 2;
                                        }
                                        this.f56016c.add(gVar);
                                    } else {
                                        z0Var.f(gVar);
                                        continue;
                                    }
                                    break;
                                case 26:
                                    a aVar = (a) abstractC4892i.v(a.f55995H, c4919x);
                                    z0<a, b, Object> z0Var2 = this.f56021h;
                                    if (z0Var2 == null) {
                                        if ((this.f56014a & 8) == 0) {
                                            this.f56020g = new ArrayList(this.f56020g);
                                            this.f56014a |= 8;
                                        }
                                        this.f56020g.add(aVar);
                                    } else {
                                        z0Var2.f(aVar);
                                        continue;
                                    }
                                    break;
                                case 34:
                                    b bVar = (b) abstractC4892i.v(b.f56048j, c4919x);
                                    z0<b, b.C0652b, Object> z0Var3 = this.f56023k;
                                    if (z0Var3 == null) {
                                        if ((this.f56014a & 16) == 0) {
                                            this.f56022j = new ArrayList(this.f56022j);
                                            this.f56014a |= 16;
                                        }
                                        this.f56022j.add(bVar);
                                    } else {
                                        z0Var3.f(bVar);
                                        continue;
                                    }
                                    break;
                                case 42:
                                    c cVar = (c) abstractC4892i.v(c.f56027g, c4919x);
                                    z0<c, c.b, Object> z0Var4 = this.f56024x;
                                    if (z0Var4 == null) {
                                        c();
                                        this.l.add(cVar);
                                    } else {
                                        z0Var4.f(cVar);
                                        continue;
                                    }
                                    break;
                                case 50:
                                    g gVar2 = (g) abstractC4892i.v(g.f56116L, c4919x);
                                    z0<g, g.b, Object> z0Var5 = this.f56019f;
                                    if (z0Var5 == null) {
                                        if ((this.f56014a & 4) == 0) {
                                            this.f56018e = new ArrayList(this.f56018e);
                                            this.f56014a |= 4;
                                        }
                                        this.f56018e.add(gVar2);
                                    } else {
                                        z0Var5.f(gVar2);
                                        continue;
                                    }
                                    break;
                                case 58:
                                    abstractC4892i.w(getOptionsFieldBuilder().d(), c4919x);
                                    this.f56014a |= 128;
                                    continue;
                                case 66:
                                    n nVar = (n) abstractC4892i.v(n.f56287f, c4919x);
                                    z0<n, n.b, Object> z0Var6 = this.f56008H;
                                    if (z0Var6 == null) {
                                        if ((this.f56014a & 64) == 0) {
                                            this.f56025y = new ArrayList(this.f56025y);
                                            this.f56014a |= 64;
                                        }
                                        this.f56025y.add(nVar);
                                    } else {
                                        z0Var6.f(nVar);
                                        continue;
                                    }
                                    break;
                                case 74:
                                    d dVar = (d) abstractC4892i.v(d.f56039f, c4919x);
                                    z0<d, d.b, Object> z0Var7 = this.f56012T;
                                    if (z0Var7 == null) {
                                        if ((this.f56014a & 256) == 0) {
                                            this.f56011Q = new ArrayList(this.f56011Q);
                                            this.f56014a |= 256;
                                        }
                                        this.f56011Q.add(dVar);
                                    } else {
                                        z0Var7.f(dVar);
                                        continue;
                                    }
                                    break;
                                case 82:
                                    AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                    if ((this.f56014a & 512) == 0) {
                                        this.f56013U = new P(this.f56013U);
                                        this.f56014a |= 512;
                                    }
                                    this.f56013U.G(c0647hM);
                                    continue;
                                default:
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                        break;
                                    }
                                    break;
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            public final void m(a aVar) {
                k kVar;
                if (aVar == a.f55996y) {
                    return;
                }
                if ((aVar.f55997a & 1) != 0) {
                    this.f56015b = aVar.f55998b;
                    this.f56014a |= 1;
                    onChanged();
                }
                if (this.f56017d == null) {
                    if (!aVar.f55999c.isEmpty()) {
                        if (this.f56016c.isEmpty()) {
                            this.f56016c = aVar.f55999c;
                            this.f56014a &= -3;
                        } else {
                            if ((this.f56014a & 2) == 0) {
                                this.f56016c = new ArrayList(this.f56016c);
                                this.f56014a |= 2;
                            }
                            this.f56016c.addAll(aVar.f55999c);
                        }
                        onChanged();
                    }
                } else if (!aVar.f55999c.isEmpty()) {
                    if (this.f56017d.f56488b.isEmpty()) {
                        this.f56017d.f56487a = null;
                        this.f56017d = null;
                        this.f56016c = aVar.f55999c;
                        this.f56014a &= -3;
                        this.f56017d = I.alwaysUseFieldBuilders ? h() : null;
                    } else {
                        this.f56017d.b(aVar.f55999c);
                    }
                }
                if (this.f56019f == null) {
                    if (!aVar.f56000d.isEmpty()) {
                        if (this.f56018e.isEmpty()) {
                            this.f56018e = aVar.f56000d;
                            this.f56014a &= -5;
                        } else {
                            if ((this.f56014a & 4) == 0) {
                                this.f56018e = new ArrayList(this.f56018e);
                                this.f56014a |= 4;
                            }
                            this.f56018e.addAll(aVar.f56000d);
                        }
                        onChanged();
                    }
                } else if (!aVar.f56000d.isEmpty()) {
                    if (this.f56019f.f56488b.isEmpty()) {
                        this.f56019f.f56487a = null;
                        this.f56019f = null;
                        this.f56018e = aVar.f56000d;
                        this.f56014a &= -5;
                        this.f56019f = I.alwaysUseFieldBuilders ? f() : null;
                    } else {
                        this.f56019f.b(aVar.f56000d);
                    }
                }
                if (this.f56021h == null) {
                    if (!aVar.f56001e.isEmpty()) {
                        if (this.f56020g.isEmpty()) {
                            this.f56020g = aVar.f56001e;
                            this.f56014a &= -9;
                        } else {
                            if ((this.f56014a & 8) == 0) {
                                this.f56020g = new ArrayList(this.f56020g);
                                this.f56014a |= 8;
                            }
                            this.f56020g.addAll(aVar.f56001e);
                        }
                        onChanged();
                    }
                } else if (!aVar.f56001e.isEmpty()) {
                    if (this.f56021h.f56488b.isEmpty()) {
                        this.f56021h.f56487a = null;
                        this.f56021h = null;
                        this.f56020g = aVar.f56001e;
                        this.f56014a &= -9;
                        this.f56021h = I.alwaysUseFieldBuilders ? i() : null;
                    } else {
                        this.f56021h.b(aVar.f56001e);
                    }
                }
                if (this.f56023k == null) {
                    if (!aVar.f56002f.isEmpty()) {
                        if (this.f56022j.isEmpty()) {
                            this.f56022j = aVar.f56002f;
                            this.f56014a &= -17;
                        } else {
                            if ((this.f56014a & 16) == 0) {
                                this.f56022j = new ArrayList(this.f56022j);
                                this.f56014a |= 16;
                            }
                            this.f56022j.addAll(aVar.f56002f);
                        }
                        onChanged();
                    }
                } else if (!aVar.f56002f.isEmpty()) {
                    if (this.f56023k.f56488b.isEmpty()) {
                        this.f56023k.f56487a = null;
                        this.f56023k = null;
                        this.f56022j = aVar.f56002f;
                        this.f56014a &= -17;
                        this.f56023k = I.alwaysUseFieldBuilders ? e() : null;
                    } else {
                        this.f56023k.b(aVar.f56002f);
                    }
                }
                if (this.f56024x == null) {
                    if (!aVar.f56003g.isEmpty()) {
                        if (this.l.isEmpty()) {
                            this.l = aVar.f56003g;
                            this.f56014a &= -33;
                        } else {
                            c();
                            this.l.addAll(aVar.f56003g);
                        }
                        onChanged();
                    }
                } else if (!aVar.f56003g.isEmpty()) {
                    if (this.f56024x.f56488b.isEmpty()) {
                        this.f56024x.f56487a = null;
                        this.f56024x = null;
                        this.l = aVar.f56003g;
                        this.f56014a &= -33;
                        this.f56024x = I.alwaysUseFieldBuilders ? g() : null;
                    } else {
                        this.f56024x.b(aVar.f56003g);
                    }
                }
                if (this.f56008H == null) {
                    if (!aVar.f56004h.isEmpty()) {
                        if (this.f56025y.isEmpty()) {
                            this.f56025y = aVar.f56004h;
                            this.f56014a &= -65;
                        } else {
                            if ((this.f56014a & 64) == 0) {
                                this.f56025y = new ArrayList(this.f56025y);
                                this.f56014a |= 64;
                            }
                            this.f56025y.addAll(aVar.f56004h);
                        }
                        onChanged();
                    }
                } else if (!aVar.f56004h.isEmpty()) {
                    if (this.f56008H.f56488b.isEmpty()) {
                        this.f56008H.f56487a = null;
                        this.f56008H = null;
                        this.f56025y = aVar.f56004h;
                        this.f56014a &= -65;
                        this.f56008H = I.alwaysUseFieldBuilders ? j() : null;
                    } else {
                        this.f56008H.b(aVar.f56004h);
                    }
                }
                if (aVar.hasOptions()) {
                    k kVarA = aVar.a();
                    C0<k, k.b, Object> c10 = this.f56010M;
                    if (c10 == null) {
                        int i10 = this.f56014a;
                        if ((i10 & 128) == 0 || (kVar = this.f56009L) == null || kVar == k.f56240j) {
                            this.f56009L = kVarA;
                        } else {
                            this.f56014a = i10 | 128;
                            onChanged();
                            ((k.b) getOptionsFieldBuilder().d()).m(kVarA);
                        }
                    } else {
                        c10.g(kVarA);
                    }
                    this.f56014a |= 128;
                    onChanged();
                }
                if (this.f56012T == null) {
                    if (!aVar.f56006k.isEmpty()) {
                        if (this.f56011Q.isEmpty()) {
                            this.f56011Q = aVar.f56006k;
                            this.f56014a &= -257;
                        } else {
                            if ((this.f56014a & 256) == 0) {
                                this.f56011Q = new ArrayList(this.f56011Q);
                                this.f56014a |= 256;
                            }
                            this.f56011Q.addAll(aVar.f56006k);
                        }
                        onChanged();
                    }
                } else if (!aVar.f56006k.isEmpty()) {
                    if (this.f56012T.f56488b.isEmpty()) {
                        this.f56012T.f56487a = null;
                        this.f56012T = null;
                        this.f56011Q = aVar.f56006k;
                        this.f56014a &= -257;
                        this.f56012T = I.alwaysUseFieldBuilders ? k() : null;
                    } else {
                        this.f56012T.b(aVar.f56006k);
                    }
                }
                if (!aVar.l.isEmpty()) {
                    if (this.f56013U.isEmpty()) {
                        this.f56013U = aVar.l;
                        this.f56014a &= -513;
                    } else {
                        if ((this.f56014a & 512) == 0) {
                            this.f56013U = new P(this.f56013U);
                            this.f56014a |= 512;
                        }
                        this.f56013U.addAll(aVar.l);
                    }
                    onChanged();
                }
                onChanged();
            }

            public final void maybeForceBuilderInitialization() {
                if (I.alwaysUseFieldBuilders) {
                    h();
                    f();
                    i();
                    e();
                    g();
                    j();
                    getOptionsFieldBuilder();
                    k();
                }
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                l(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return a.f55996y;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                l(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                l(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                a aVarBuildPartial = buildPartial();
                if (aVarBuildPartial.isInitialized()) {
                    return aVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) aVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                l(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof a) {
                    m((a) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof a) {
                    m((a) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends I implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final c f56026f = new c();

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @Deprecated
            public static final C0650a f56027g = new C0650a();
            private static final long serialVersionUID = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56028a;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public f f56031d;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56029b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f56030c = 0;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public byte f56032e = -1;

            /* JADX INFO: renamed from: com.google.protobuf.p$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public class C0650a extends AbstractC4880c<c> {
                @Override // com.google.protobuf.InterfaceC4912s0
                public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                    b builder = c.f56026f.toBuilder();
                    try {
                        builder.f(abstractC4892i, c4919x);
                        return builder.buildPartial();
                    } catch (K0 e10) {
                        L lA = e10.a();
                        lA.f55777a = builder.buildPartial();
                        throw lA;
                    } catch (L e11) {
                        e11.f55777a = builder.buildPartial();
                        throw e11;
                    } catch (IOException e12) {
                        L l = new L(e12);
                        l.f55777a = builder.buildPartial();
                        throw l;
                    }
                }
            }

            /* JADX INFO: renamed from: com.google.protobuf.p$a$c$b */
            /* JADX INFO: compiled from: MusicApp */
            public static final class b extends I.b<b> implements InterfaceC4895j0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f56033a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f56034b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f56035c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public f f56036d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public C0<f, f.b, Object> f56037e;

                public b() {
                    if (I.alwaysUseFieldBuilders) {
                        c();
                    }
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final c buildPartial() {
                    c cVar = new c(this);
                    int i10 = 0;
                    cVar.f56029b = 0;
                    cVar.f56030c = 0;
                    cVar.f56032e = (byte) -1;
                    int i11 = this.f56033a;
                    if (i11 != 0) {
                        if ((i11 & 1) != 0) {
                            cVar.f56029b = this.f56034b;
                            i10 = 1;
                        }
                        if ((i11 & 2) != 0) {
                            cVar.f56030c = this.f56035c;
                            i10 |= 2;
                        }
                        if ((i11 & 4) != 0) {
                            C0<f, f.b, Object> c10 = this.f56037e;
                            cVar.f56031d = c10 == null ? this.f56036d : (f) c10.b();
                            i10 |= 4;
                        }
                        cVar.f56028a = i10 | cVar.f56028a;
                    }
                    onBuilt();
                    return cVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                public final void b() {
                    super.mo27clear();
                    this.f56033a = 0;
                    this.f56034b = 0;
                    this.f56035c = 0;
                    this.f56036d = null;
                    C0<f, f.b, Object> c10 = this.f56037e;
                    if (c10 != null) {
                        c10.f55632a = null;
                        this.f56037e = null;
                    }
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0 build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
                }

                public final C0<f, f.b, Object> c() {
                    f fVar;
                    C0<f, f.b, Object> c10 = this.f56037e;
                    if (c10 == null) {
                        if (c10 == null) {
                            fVar = this.f56036d;
                            if (fVar == null) {
                                fVar = f.f56108d;
                            }
                        } else {
                            fVar = (f) c10.e();
                        }
                        this.f56037e = new C0<>(fVar, getParentForChildren(), isClean());
                        this.f56036d = null;
                    }
                    return this.f56037e;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b clearField(C4908q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4876a.AbstractC0645a mo29clone() {
                    return (b) super.mo29clone();
                }

                public final void e(c cVar) {
                    f fVar;
                    if (cVar == c.f56026f) {
                        return;
                    }
                    if ((cVar.f56028a & 1) != 0) {
                        this.f56034b = cVar.f56029b;
                        this.f56033a |= 1;
                        onChanged();
                    }
                    if (cVar.b()) {
                        this.f56035c = cVar.f56030c;
                        this.f56033a |= 2;
                        onChanged();
                    }
                    if (cVar.hasOptions()) {
                        f fVarA = cVar.a();
                        C0<f, f.b, Object> c10 = this.f56037e;
                        if (c10 == null) {
                            int i10 = this.f56033a;
                            if ((i10 & 4) == 0 || (fVar = this.f56036d) == null || fVar == f.f56108d) {
                                this.f56036d = fVarA;
                            } else {
                                this.f56033a = i10 | 4;
                                onChanged();
                                ((f.b) c().d()).m(fVarA);
                            }
                        } else {
                            c10.g(fVarA);
                        }
                        this.f56033a |= 4;
                        onChanged();
                    }
                    onChanged();
                }

                public final void f(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c4919x.getClass();
                    boolean z10 = false;
                    while (!z10) {
                        try {
                            try {
                                int iF = abstractC4892i.F();
                                if (iF != 0) {
                                    if (iF == 8) {
                                        this.f56034b = abstractC4892i.t();
                                        this.f56033a |= 1;
                                    } else if (iF == 16) {
                                        this.f56035c = abstractC4892i.t();
                                        this.f56033a |= 2;
                                    } else if (iF == 26) {
                                        abstractC4892i.w(c().d(), c4919x);
                                        this.f56033a |= 4;
                                    } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                }
                                z10 = true;
                            } catch (L e10) {
                                throw e10.i();
                            }
                        } catch (Throwable th2) {
                            onChanged();
                            throw th2;
                        }
                    }
                    onChanged();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4883d0 getDefaultInstanceForType() {
                    return c.f56026f;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final C4908q.b getDescriptorForType() {
                    return C4906p.f55975e;
                }

                @Override // com.google.protobuf.I.b
                public final I.f internalGetFieldAccessorTable() {
                    I.f fVar = C4906p.f55976f;
                    fVar.c(c.class, b.class);
                    return fVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final boolean isInitialized() {
                    f fVar;
                    if ((this.f56033a & 4) == 0) {
                        return true;
                    }
                    C0<f, f.b, Object> c10 = this.f56037e;
                    if (c10 == null) {
                        fVar = this.f56036d;
                        if (fVar == null) {
                            fVar = f.f56108d;
                        }
                    } else {
                        fVar = (f) c10.e();
                    }
                    return fVar.isInitialized();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    f(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setField(C4908q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setUnknownFields(M0 m10) {
                    return (b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ I.b mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final I.b mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4878b.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4889g0 getDefaultInstanceForType() {
                    return c.f56026f;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    f(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final I.b mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                    return (b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final I.b mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    f(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4889g0 build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4883d0.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    f(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4889g0.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof c) {
                        e((c) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final Object mo29clone() throws CloneNotSupportedException {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof c) {
                        e((c) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }
            }

            public final f a() {
                f fVar = this.f56031d;
                return fVar == null ? f.f56108d : fVar;
            }

            public final boolean b() {
                return (this.f56028a & 2) != 0;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final b toBuilder() {
                if (this == f56026f) {
                    return new b();
                }
                b bVar = new b();
                bVar.e(this);
                return bVar;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final boolean equals(Object obj) {
                if (obj != this) {
                    if (!(obj instanceof c)) {
                        return super.equals(obj);
                    }
                    c cVar = (c) obj;
                    int i10 = this.f56028a;
                    if (((i10 & 1) != 0) != ((cVar.f56028a & 1) != 0) || (((i10 & 1) != 0 && this.f56029b != cVar.f56029b) || b() != cVar.b() || ((b() && this.f56030c != cVar.f56030c) || hasOptions() != cVar.hasOptions() || ((hasOptions() && !a().equals(cVar.a())) || !this.unknownFields.equals(cVar.unknownFields))))) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return f56026f;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
            public final InterfaceC4912s0<c> getParserForType() {
                return f56027g;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final int getSerializedSize() {
                int i10 = this.memoizedSize;
                if (i10 != -1) {
                    return i10;
                }
                int iK = (this.f56028a & 1) != 0 ? AbstractC4896k.k(1, this.f56029b) : 0;
                if ((this.f56028a & 2) != 0) {
                    iK += AbstractC4896k.k(2, this.f56030c);
                }
                if ((this.f56028a & 4) != 0) {
                    iK += AbstractC4896k.o(3, a());
                }
                int serializedSize = this.unknownFields.getSerializedSize() + iK;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final M0 getUnknownFields() {
                return this.unknownFields;
            }

            public final boolean hasOptions() {
                return (this.f56028a & 4) != 0;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final int hashCode() {
                int i10 = this.memoizedHashCode;
                if (i10 != 0) {
                    return i10;
                }
                int iHashCode = C4906p.f55975e.hashCode() + 779;
                if ((this.f56028a & 1) != 0) {
                    iHashCode = H4.b.a(iHashCode, 37, 1, 53) + this.f56029b;
                }
                if (b()) {
                    iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f56030c;
                }
                if (hasOptions()) {
                    iHashCode = H4.b.a(iHashCode, 37, 3, 53) + a().hashCode();
                }
                int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.I
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55976f;
                fVar.c(c.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                byte b10 = this.f56032e;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if (!hasOptions() || a().isInitialized()) {
                    this.f56032e = (byte) 1;
                    return true;
                }
                this.f56032e = (byte) 0;
                return false;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4883d0.a newBuilderForType() {
                return f56026f.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final Object newInstance(I.g gVar) {
                return new c();
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
                if ((this.f56028a & 1) != 0) {
                    abstractC4896k.H(1, this.f56029b);
                }
                if ((this.f56028a & 2) != 0) {
                    abstractC4896k.H(2, this.f56030c);
                }
                if ((this.f56028a & 4) != 0) {
                    abstractC4896k.J(3, a());
                }
                this.unknownFields.writeTo(abstractC4896k);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return f56026f;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4889g0.a newBuilderForType() {
                return f56026f.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
                b bVar = new b(cVar);
                if (I.alwaysUseFieldBuilders) {
                    bVar.c();
                }
                return bVar;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends I implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final d f56038e = new d();

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @Deprecated
            public static final C0651a f56039f = new C0651a();
            private static final long serialVersionUID = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56040a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56041b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f56042c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public byte f56043d = -1;

            /* JADX INFO: renamed from: com.google.protobuf.p$a$d$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public class C0651a extends AbstractC4880c<d> {
                @Override // com.google.protobuf.InterfaceC4912s0
                public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                    b builder = d.f56038e.toBuilder();
                    try {
                        builder.c(abstractC4892i, c4919x);
                        return builder.buildPartial();
                    } catch (K0 e10) {
                        L lA = e10.a();
                        lA.f55777a = builder.buildPartial();
                        throw lA;
                    } catch (L e11) {
                        e11.f55777a = builder.buildPartial();
                        throw e11;
                    } catch (IOException e12) {
                        L l = new L(e12);
                        l.f55777a = builder.buildPartial();
                        throw l;
                    }
                }
            }

            /* JADX INFO: renamed from: com.google.protobuf.p$a$d$b */
            /* JADX INFO: compiled from: MusicApp */
            public static final class b extends I.b<b> implements InterfaceC4895j0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f56044a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f56045b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f56046c;

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final d buildPartial() {
                    d dVar = new d(this);
                    int i10 = 0;
                    dVar.f56041b = 0;
                    dVar.f56042c = 0;
                    dVar.f56043d = (byte) -1;
                    int i11 = this.f56044a;
                    if (i11 != 0) {
                        if ((i11 & 1) != 0) {
                            dVar.f56041b = this.f56045b;
                            i10 = 1;
                        }
                        if ((i11 & 2) != 0) {
                            dVar.f56042c = this.f56046c;
                            i10 |= 2;
                        }
                        dVar.f56040a = i10 | dVar.f56040a;
                    }
                    onBuilt();
                    return dVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                public final void b(d dVar) {
                    if (dVar == d.f56038e) {
                        return;
                    }
                    if ((dVar.f56040a & 1) != 0) {
                        this.f56045b = dVar.f56041b;
                        this.f56044a |= 1;
                        onChanged();
                    }
                    if (dVar.a()) {
                        this.f56046c = dVar.f56042c;
                        this.f56044a |= 2;
                        onChanged();
                    }
                    onChanged();
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0 build() {
                    d dVarBuildPartial = buildPartial();
                    if (dVarBuildPartial.isInitialized()) {
                        return dVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) dVarBuildPartial);
                }

                public final void c(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c4919x.getClass();
                    boolean z10 = false;
                    while (!z10) {
                        try {
                            try {
                                int iF = abstractC4892i.F();
                                if (iF != 0) {
                                    if (iF == 8) {
                                        this.f56045b = abstractC4892i.t();
                                        this.f56044a |= 1;
                                    } else if (iF == 16) {
                                        this.f56046c = abstractC4892i.t();
                                        this.f56044a |= 2;
                                    } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                }
                                z10 = true;
                            } catch (L e10) {
                                throw e10.i();
                            }
                        } catch (Throwable th2) {
                            onChanged();
                            throw th2;
                        }
                    }
                    onChanged();
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final AbstractC4876a.AbstractC0645a mo27clear() {
                    super.mo27clear();
                    this.f56044a = 0;
                    this.f56045b = 0;
                    this.f56046c = 0;
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b clearField(C4908q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4876a.AbstractC0645a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4883d0 getDefaultInstanceForType() {
                    return d.f56038e;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final C4908q.b getDescriptorForType() {
                    return C4906p.f55977g;
                }

                @Override // com.google.protobuf.I.b
                public final I.f internalGetFieldAccessorTable() {
                    I.f fVar = C4906p.f55978h;
                    fVar.c(d.class, b.class);
                    return fVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setField(C4908q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setUnknownFields(M0 m10) {
                    return (b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final I.b mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4878b.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4889g0 getDefaultInstanceForType() {
                    return d.f56038e;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final I.b mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                    return (b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final I.b mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4889g0 build() {
                    d dVarBuildPartial = buildPartial();
                    if (dVarBuildPartial.isInitialized()) {
                        return dVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) dVarBuildPartial);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4883d0.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final I.b mo27clear() {
                    super.mo27clear();
                    this.f56044a = 0;
                    this.f56045b = 0;
                    this.f56046c = 0;
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4889g0.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof d) {
                        b((d) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final Object mo29clone() throws CloneNotSupportedException {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof d) {
                        b((d) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final InterfaceC4883d0.a mo27clear() {
                    super.mo27clear();
                    this.f56044a = 0;
                    this.f56045b = 0;
                    this.f56046c = 0;
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final InterfaceC4889g0.a mo27clear() {
                    super.mo27clear();
                    this.f56044a = 0;
                    this.f56045b = 0;
                    this.f56046c = 0;
                    return this;
                }
            }

            public final boolean a() {
                return (this.f56040a & 2) != 0;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b toBuilder() {
                if (this == f56038e) {
                    return new b();
                }
                b bVar = new b();
                bVar.b(this);
                return bVar;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final boolean equals(Object obj) {
                if (obj != this) {
                    if (!(obj instanceof d)) {
                        return super.equals(obj);
                    }
                    d dVar = (d) obj;
                    int i10 = this.f56040a;
                    if (((i10 & 1) != 0) != ((dVar.f56040a & 1) != 0) || (((i10 & 1) != 0 && this.f56041b != dVar.f56041b) || a() != dVar.a() || ((a() && this.f56042c != dVar.f56042c) || !this.unknownFields.equals(dVar.unknownFields)))) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return f56038e;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
            public final InterfaceC4912s0<d> getParserForType() {
                return f56039f;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final int getSerializedSize() {
                int i10 = this.memoizedSize;
                if (i10 != -1) {
                    return i10;
                }
                int iK = (this.f56040a & 1) != 0 ? AbstractC4896k.k(1, this.f56041b) : 0;
                if ((this.f56040a & 2) != 0) {
                    iK += AbstractC4896k.k(2, this.f56042c);
                }
                int serializedSize = this.unknownFields.getSerializedSize() + iK;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final M0 getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final int hashCode() {
                int i10 = this.memoizedHashCode;
                if (i10 != 0) {
                    return i10;
                }
                int iHashCode = C4906p.f55977g.hashCode() + 779;
                if ((this.f56040a & 1) != 0) {
                    iHashCode = H4.b.a(iHashCode, 37, 1, 53) + this.f56041b;
                }
                if (a()) {
                    iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f56042c;
                }
                int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.I
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55978h;
                fVar.c(d.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                byte b10 = this.f56043d;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f56043d = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4883d0.a newBuilderForType() {
                return f56038e.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final Object newInstance(I.g gVar) {
                return new d();
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
                if ((this.f56040a & 1) != 0) {
                    abstractC4896k.H(1, this.f56041b);
                }
                if ((this.f56040a & 2) != 0) {
                    abstractC4896k.H(2, this.f56042c);
                }
                this.unknownFields.writeTo(abstractC4896k);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return f56038e;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4889g0.a newBuilderForType() {
                return f56038e.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
                return new b(cVar);
            }
        }

        public a() {
            this.f55998b = "";
            this.f55998b = "";
            List list = Collections.EMPTY_LIST;
            this.f55999c = list;
            this.f56000d = list;
            this.f56001e = list;
            this.f56002f = list;
            this.f56003g = list;
            this.f56004h = list;
            this.f56006k = list;
            this.l = P.f55801c;
        }

        public final k a() {
            k kVar = this.f56005j;
            return kVar == null ? k.f56240j : kVar;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f55996y) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof a)) {
                    return super.equals(obj);
                }
                a aVar = (a) obj;
                int i10 = this.f55997a;
                if (((i10 & 1) != 0) != ((aVar.f55997a & 1) != 0) || (((i10 & 1) != 0 && !getName().equals(aVar.getName())) || !this.f55999c.equals(aVar.f55999c) || !this.f56000d.equals(aVar.f56000d) || !this.f56001e.equals(aVar.f56001e) || !this.f56002f.equals(aVar.f56002f) || !this.f56003g.equals(aVar.f56003g) || !this.f56004h.equals(aVar.f56004h) || hasOptions() != aVar.hasOptions() || ((hasOptions() && !a().equals(aVar.a())) || !this.f56006k.equals(aVar.f56006k) || !this.l.equals(aVar.l) || !this.unknownFields.equals(aVar.unknownFields)))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f55996y;
        }

        public final String getName() {
            Serializable serializable = this.f55998b;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f55998b = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<a> getParserForType() {
            return f55995H;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f55997a & 1) != 0 ? I.computeStringSize(1, this.f55998b) : 0;
            for (int i11 = 0; i11 < this.f55999c.size(); i11++) {
                iComputeStringSize += AbstractC4896k.o(2, this.f55999c.get(i11));
            }
            for (int i12 = 0; i12 < this.f56001e.size(); i12++) {
                iComputeStringSize += AbstractC4896k.o(3, this.f56001e.get(i12));
            }
            for (int i13 = 0; i13 < this.f56002f.size(); i13++) {
                iComputeStringSize += AbstractC4896k.o(4, this.f56002f.get(i13));
            }
            for (int i14 = 0; i14 < this.f56003g.size(); i14++) {
                iComputeStringSize += AbstractC4896k.o(5, this.f56003g.get(i14));
            }
            for (int i15 = 0; i15 < this.f56000d.size(); i15++) {
                iComputeStringSize += AbstractC4896k.o(6, this.f56000d.get(i15));
            }
            if ((this.f55997a & 2) != 0) {
                iComputeStringSize += AbstractC4896k.o(7, a());
            }
            for (int i16 = 0; i16 < this.f56004h.size(); i16++) {
                iComputeStringSize += AbstractC4896k.o(8, this.f56004h.get(i16));
            }
            for (int i17 = 0; i17 < this.f56006k.size(); i17++) {
                iComputeStringSize += AbstractC4896k.o(9, this.f56006k.get(i17));
            }
            int iComputeStringSizeNoTag = 0;
            for (int i18 = 0; i18 < this.l.size(); i18++) {
                iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.l.C(i18));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.l.size() + iComputeStringSize + iComputeStringSizeNoTag;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        public final boolean hasOptions() {
            return (this.f55997a & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55973c.hashCode() + 779;
            if ((this.f55997a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (this.f55999c.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f55999c.hashCode();
            }
            if (this.f56000d.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 6, 53) + this.f56000d.hashCode();
            }
            if (this.f56001e.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + this.f56001e.hashCode();
            }
            if (this.f56002f.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 4, 53) + this.f56002f.hashCode();
            }
            if (this.f56003g.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 5, 53) + this.f56003g.hashCode();
            }
            if (this.f56004h.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 8, 53) + this.f56004h.hashCode();
            }
            if (hasOptions()) {
                iHashCode = H4.b.a(iHashCode, 37, 7, 53) + a().hashCode();
            }
            if (this.f56006k.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 9, 53) + this.f56006k.hashCode();
            }
            if (this.l.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 10, 53) + this.l.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55974d;
            fVar.c(a.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56007x;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f55999c.size(); i10++) {
                if (!this.f55999c.get(i10).isInitialized()) {
                    this.f56007x = (byte) 0;
                    return false;
                }
            }
            for (int i11 = 0; i11 < this.f56000d.size(); i11++) {
                if (!this.f56000d.get(i11).isInitialized()) {
                    this.f56007x = (byte) 0;
                    return false;
                }
            }
            for (int i12 = 0; i12 < this.f56001e.size(); i12++) {
                if (!this.f56001e.get(i12).isInitialized()) {
                    this.f56007x = (byte) 0;
                    return false;
                }
            }
            for (int i13 = 0; i13 < this.f56002f.size(); i13++) {
                if (!this.f56002f.get(i13).isInitialized()) {
                    this.f56007x = (byte) 0;
                    return false;
                }
            }
            for (int i14 = 0; i14 < this.f56003g.size(); i14++) {
                if (!this.f56003g.get(i14).isInitialized()) {
                    this.f56007x = (byte) 0;
                    return false;
                }
            }
            for (int i15 = 0; i15 < this.f56004h.size(); i15++) {
                if (!this.f56004h.get(i15).isInitialized()) {
                    this.f56007x = (byte) 0;
                    return false;
                }
            }
            if (!hasOptions() || a().isInitialized()) {
                this.f56007x = (byte) 1;
                return true;
            }
            this.f56007x = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f55996y.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new a();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.f55997a & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f55998b);
            }
            for (int i10 = 0; i10 < this.f55999c.size(); i10++) {
                abstractC4896k.J(2, this.f55999c.get(i10));
            }
            for (int i11 = 0; i11 < this.f56001e.size(); i11++) {
                abstractC4896k.J(3, this.f56001e.get(i11));
            }
            for (int i12 = 0; i12 < this.f56002f.size(); i12++) {
                abstractC4896k.J(4, this.f56002f.get(i12));
            }
            for (int i13 = 0; i13 < this.f56003g.size(); i13++) {
                abstractC4896k.J(5, this.f56003g.get(i13));
            }
            for (int i14 = 0; i14 < this.f56000d.size(); i14++) {
                abstractC4896k.J(6, this.f56000d.get(i14));
            }
            if ((this.f55997a & 2) != 0) {
                abstractC4896k.J(7, a());
            }
            for (int i15 = 0; i15 < this.f56004h.size(); i15++) {
                abstractC4896k.J(8, this.f56004h.get(i15));
            }
            for (int i16 = 0; i16 < this.f56006k.size(); i16++) {
                abstractC4896k.J(9, this.f56006k.get(i16));
            }
            for (int i17 = 0; i17 < this.l.size(); i17++) {
                I.writeString(abstractC4896k, 10, this.l.C(i17));
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f55996y;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f55996y.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56015b = "";
            List list = Collections.EMPTY_LIST;
            bVar.f56016c = list;
            bVar.f56018e = list;
            bVar.f56020g = list;
            bVar.f56022j = list;
            bVar.l = list;
            bVar.f56025y = list;
            bVar.f56011Q = list;
            bVar.f56013U = P.f55801c;
            bVar.maybeForceBuilderInitialization();
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f56047h = new b();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Deprecated
        public static final a f56048j = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Serializable f56050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<d> f56051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f56052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<c> f56053e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Q f56054f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte f56055g = -1;

        /* JADX INFO: renamed from: com.google.protobuf.p$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<b> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                C0652b builder = b.f56047h.toBuilder();
                try {
                    builder.h(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0652b extends I.b<C0652b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56056a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Serializable f56057b = "";

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public List<d> f56058c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public z0<d, d.b, Object> f56059d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public c f56060e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public C0<c, c.b, Object> f56061f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public List<c> f56062g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public z0<c, c.C0653b, Object> f56063h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public Q f56064j;

            public C0652b() {
                List list = Collections.EMPTY_LIST;
                this.f56058c = list;
                this.f56062g = list;
                this.f56064j = P.f55801c;
                if (I.alwaysUseFieldBuilders) {
                    f();
                    c();
                    e();
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b buildPartial() {
                int i10;
                b bVar = new b(this);
                bVar.f56050b = "";
                bVar.f56055g = (byte) -1;
                z0<d, d.b, Object> z0Var = this.f56059d;
                if (z0Var == null) {
                    if ((this.f56056a & 2) != 0) {
                        this.f56058c = Collections.unmodifiableList(this.f56058c);
                        this.f56056a &= -3;
                    }
                    bVar.f56051c = this.f56058c;
                } else {
                    bVar.f56051c = z0Var.g();
                }
                z0<c, c.C0653b, Object> z0Var2 = this.f56063h;
                if (z0Var2 == null) {
                    if ((this.f56056a & 8) != 0) {
                        this.f56062g = Collections.unmodifiableList(this.f56062g);
                        this.f56056a &= -9;
                    }
                    bVar.f56053e = this.f56062g;
                } else {
                    bVar.f56053e = z0Var2.g();
                }
                if ((this.f56056a & 16) != 0) {
                    this.f56064j = this.f56064j.o();
                    this.f56056a &= -17;
                }
                bVar.f56054f = this.f56064j;
                int i11 = this.f56056a;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        bVar.f56050b = this.f56057b;
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if ((i11 & 4) != 0) {
                        C0<c, c.b, Object> c10 = this.f56061f;
                        bVar.f56052d = c10 == null ? this.f56060e : (c) c10.b();
                        i10 |= 2;
                    }
                    bVar.f56049a |= i10;
                }
                onBuilt();
                return bVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (C0652b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56056a = 0;
                this.f56057b = "";
                z0<d, d.b, Object> z0Var = this.f56059d;
                if (z0Var == null) {
                    this.f56058c = Collections.EMPTY_LIST;
                } else {
                    this.f56058c = null;
                    z0Var.h();
                }
                this.f56056a &= -3;
                this.f56060e = null;
                C0<c, c.b, Object> c10 = this.f56061f;
                if (c10 != null) {
                    c10.f55632a = null;
                    this.f56061f = null;
                }
                z0<c, c.C0653b, Object> z0Var2 = this.f56063h;
                if (z0Var2 == null) {
                    this.f56062g = Collections.EMPTY_LIST;
                } else {
                    this.f56062g = null;
                    z0Var2.h();
                }
                int i10 = this.f56056a;
                this.f56056a = i10 & (-9);
                this.f56064j = P.f55801c;
                this.f56056a = i10 & (-25);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                b bVarBuildPartial = buildPartial();
                if (bVarBuildPartial.isInitialized()) {
                    return bVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) bVarBuildPartial);
            }

            public final C0<c, c.b, Object> c() {
                c cVar;
                C0<c, c.b, Object> c10 = this.f56061f;
                if (c10 == null) {
                    if (c10 == null) {
                        cVar = this.f56060e;
                        if (cVar == null) {
                            cVar = c.f56074g;
                        }
                    } else {
                        cVar = (c) c10.e();
                    }
                    this.f56061f = new C0<>(cVar, getParentForChildren(), isClean());
                    this.f56060e = null;
                }
                return this.f56061f;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (C0652b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (C0652b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (C0652b) super.mo29clone();
            }

            public final z0<c, c.C0653b, Object> e() {
                if (this.f56063h == null) {
                    this.f56063h = new z0<>(this.f56062g, (this.f56056a & 8) != 0, getParentForChildren(), isClean());
                    this.f56062g = null;
                }
                return this.f56063h;
            }

            public final z0<d, d.b, Object> f() {
                if (this.f56059d == null) {
                    this.f56059d = new z0<>(this.f56058c, (this.f56056a & 2) != 0, getParentForChildren(), isClean());
                    this.f56058c = null;
                }
                return this.f56059d;
            }

            public final void g(b bVar) {
                c cVar;
                if (bVar == b.f56047h) {
                    return;
                }
                if ((bVar.f56049a & 1) != 0) {
                    this.f56057b = bVar.f56050b;
                    this.f56056a |= 1;
                    onChanged();
                }
                if (this.f56059d == null) {
                    if (!bVar.f56051c.isEmpty()) {
                        if (this.f56058c.isEmpty()) {
                            this.f56058c = bVar.f56051c;
                            this.f56056a &= -3;
                        } else {
                            if ((this.f56056a & 2) == 0) {
                                this.f56058c = new ArrayList(this.f56058c);
                                this.f56056a |= 2;
                            }
                            this.f56058c.addAll(bVar.f56051c);
                        }
                        onChanged();
                    }
                } else if (!bVar.f56051c.isEmpty()) {
                    if (this.f56059d.f56488b.isEmpty()) {
                        this.f56059d.f56487a = null;
                        this.f56059d = null;
                        this.f56058c = bVar.f56051c;
                        this.f56056a &= -3;
                        this.f56059d = I.alwaysUseFieldBuilders ? f() : null;
                    } else {
                        this.f56059d.b(bVar.f56051c);
                    }
                }
                if (bVar.hasOptions()) {
                    c cVarA = bVar.a();
                    C0<c, c.b, Object> c10 = this.f56061f;
                    if (c10 == null) {
                        int i10 = this.f56056a;
                        if ((i10 & 4) == 0 || (cVar = this.f56060e) == null || cVar == c.f56074g) {
                            this.f56060e = cVarA;
                        } else {
                            this.f56056a = i10 | 4;
                            onChanged();
                            ((c.b) c().d()).m(cVarA);
                        }
                    } else {
                        c10.g(cVarA);
                    }
                    this.f56056a |= 4;
                    onChanged();
                }
                if (this.f56063h == null) {
                    if (!bVar.f56053e.isEmpty()) {
                        if (this.f56062g.isEmpty()) {
                            this.f56062g = bVar.f56053e;
                            this.f56056a &= -9;
                        } else {
                            if ((this.f56056a & 8) == 0) {
                                this.f56062g = new ArrayList(this.f56062g);
                                this.f56056a |= 8;
                            }
                            this.f56062g.addAll(bVar.f56053e);
                        }
                        onChanged();
                    }
                } else if (!bVar.f56053e.isEmpty()) {
                    if (this.f56063h.f56488b.isEmpty()) {
                        this.f56063h.f56487a = null;
                        this.f56063h = null;
                        this.f56062g = bVar.f56053e;
                        this.f56056a &= -9;
                        this.f56063h = I.alwaysUseFieldBuilders ? e() : null;
                    } else {
                        this.f56063h.b(bVar.f56053e);
                    }
                }
                if (!bVar.f56054f.isEmpty()) {
                    if (this.f56064j.isEmpty()) {
                        this.f56064j = bVar.f56054f;
                        this.f56056a &= -17;
                    } else {
                        if ((this.f56056a & 16) == 0) {
                            this.f56064j = new P(this.f56064j);
                            this.f56056a |= 16;
                        }
                        this.f56064j.addAll(bVar.f56054f);
                    }
                    onChanged();
                }
                onChanged();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return b.f56047h;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55984o;
            }

            public final void h(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    this.f56057b = abstractC4892i.m();
                                    this.f56056a |= 1;
                                } else if (iF == 18) {
                                    d dVar = (d) abstractC4892i.v(d.f56087g, c4919x);
                                    z0<d, d.b, Object> z0Var = this.f56059d;
                                    if (z0Var == null) {
                                        if ((this.f56056a & 2) == 0) {
                                            this.f56058c = new ArrayList(this.f56058c);
                                            this.f56056a |= 2;
                                        }
                                        this.f56058c.add(dVar);
                                    } else {
                                        z0Var.f(dVar);
                                    }
                                } else if (iF == 26) {
                                    abstractC4892i.w(c().d(), c4919x);
                                    this.f56056a |= 4;
                                } else if (iF == 34) {
                                    c cVar = (c) abstractC4892i.v(c.f56066f, c4919x);
                                    z0<c, c.C0653b, Object> z0Var2 = this.f56063h;
                                    if (z0Var2 == null) {
                                        if ((this.f56056a & 8) == 0) {
                                            this.f56062g = new ArrayList(this.f56062g);
                                            this.f56056a |= 8;
                                        }
                                        this.f56062g.add(cVar);
                                    } else {
                                        z0Var2.f(cVar);
                                    }
                                } else if (iF == 42) {
                                    AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                    if ((this.f56056a & 16) == 0) {
                                        this.f56064j = new P(this.f56064j);
                                        this.f56056a |= 16;
                                    }
                                    this.f56064j.G(c0647hM);
                                } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55985p;
                fVar.c(b.class, C0652b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                c cVar;
                int i10 = 0;
                while (true) {
                    z0<d, d.b, Object> z0Var = this.f56059d;
                    if (i10 >= (z0Var == null ? this.f56058c.size() : z0Var.f56488b.size())) {
                        if ((this.f56056a & 4) == 0) {
                            return true;
                        }
                        C0<c, c.b, Object> c10 = this.f56061f;
                        if (c10 == null) {
                            cVar = this.f56060e;
                            if (cVar == null) {
                                cVar = c.f56074g;
                            }
                        } else {
                            cVar = (c) c10.e();
                        }
                        if (!cVar.isInitialized()) {
                            break;
                        }
                        return true;
                    }
                    z0<d, d.b, Object> z0Var2 = this.f56059d;
                    if (!(z0Var2 == null ? this.f56058c.get(i10) : (d) z0Var2.m(i10, false)).isInitialized()) {
                        break;
                    }
                    i10++;
                }
                return false;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                h(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (C0652b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (C0652b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (C0652b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (C0652b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (C0652b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (C0652b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (C0652b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (C0652b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return b.f56047h;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                h(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (C0652b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (C0652b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (C0652b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (C0652b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (C0652b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (C0652b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                h(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (C0652b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                b bVarBuildPartial = buildPartial();
                if (bVarBuildPartial.isInitialized()) {
                    return bVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) bVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (C0652b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                h(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (C0652b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof b) {
                    g((b) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (C0652b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof b) {
                    g((b) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends I implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final c f56065e = new c();

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @Deprecated
            public static final a f56066f = new a();
            private static final long serialVersionUID = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56067a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56068b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f56069c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public byte f56070d = -1;

            /* JADX INFO: renamed from: com.google.protobuf.p$b$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a extends AbstractC4880c<c> {
                @Override // com.google.protobuf.InterfaceC4912s0
                public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                    C0653b builder = c.f56065e.toBuilder();
                    try {
                        builder.c(abstractC4892i, c4919x);
                        return builder.buildPartial();
                    } catch (K0 e10) {
                        L lA = e10.a();
                        lA.f55777a = builder.buildPartial();
                        throw lA;
                    } catch (L e11) {
                        e11.f55777a = builder.buildPartial();
                        throw e11;
                    } catch (IOException e12) {
                        L l = new L(e12);
                        l.f55777a = builder.buildPartial();
                        throw l;
                    }
                }
            }

            /* JADX INFO: renamed from: com.google.protobuf.p$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0653b extends I.b<C0653b> implements InterfaceC4895j0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f56071a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f56072b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f56073c;

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final c buildPartial() {
                    c cVar = new c(this);
                    int i10 = 0;
                    cVar.f56068b = 0;
                    cVar.f56069c = 0;
                    cVar.f56070d = (byte) -1;
                    int i11 = this.f56071a;
                    if (i11 != 0) {
                        if ((i11 & 1) != 0) {
                            cVar.f56068b = this.f56072b;
                            i10 = 1;
                        }
                        if ((i11 & 2) != 0) {
                            cVar.f56069c = this.f56073c;
                            i10 |= 2;
                        }
                        cVar.f56067a = i10 | cVar.f56067a;
                    }
                    onBuilt();
                    return cVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                    return (C0653b) super.addRepeatedField(gVar, obj);
                }

                public final void b(c cVar) {
                    if (cVar == c.f56065e) {
                        return;
                    }
                    if ((cVar.f56067a & 1) != 0) {
                        this.f56072b = cVar.f56068b;
                        this.f56071a |= 1;
                        onChanged();
                    }
                    if (cVar.a()) {
                        this.f56073c = cVar.f56069c;
                        this.f56071a |= 2;
                        onChanged();
                    }
                    onChanged();
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0 build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
                }

                public final void c(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c4919x.getClass();
                    boolean z10 = false;
                    while (!z10) {
                        try {
                            try {
                                int iF = abstractC4892i.F();
                                if (iF != 0) {
                                    if (iF == 8) {
                                        this.f56072b = abstractC4892i.t();
                                        this.f56071a |= 1;
                                    } else if (iF == 16) {
                                        this.f56073c = abstractC4892i.t();
                                        this.f56071a |= 2;
                                    } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                }
                                z10 = true;
                            } catch (L e10) {
                                throw e10.i();
                            }
                        } catch (Throwable th2) {
                            onChanged();
                            throw th2;
                        }
                    }
                    onChanged();
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final AbstractC4876a.AbstractC0645a mo27clear() {
                    super.mo27clear();
                    this.f56071a = 0;
                    this.f56072b = 0;
                    this.f56073c = 0;
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b clearField(C4908q.g gVar) {
                    return (C0653b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                    return (C0653b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4876a.AbstractC0645a mo29clone() {
                    return (C0653b) super.mo29clone();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4883d0 getDefaultInstanceForType() {
                    return c.f56065e;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final C4908q.b getDescriptorForType() {
                    return C4906p.f55986q;
                }

                @Override // com.google.protobuf.I.b
                public final I.f internalGetFieldAccessorTable() {
                    I.f fVar = C4906p.f55987r;
                    fVar.c(c.class, C0653b.class);
                    return fVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                    return (C0653b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setField(C4908q.g gVar, Object obj) {
                    return (C0653b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (C0653b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setUnknownFields(M0 m10) {
                    return (C0653b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                    return (C0653b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                    return (C0653b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final I.b mo28clearOneof(C4908q.k kVar) {
                    return (C0653b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4878b.a mo29clone() {
                    return (C0653b) super.mo29clone();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4889g0 getDefaultInstanceForType() {
                    return c.f56065e;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final I.b mo30mergeUnknownFields(M0 m10) {
                    return (C0653b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                    return (C0653b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (C0653b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                    return (C0653b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                    return (C0653b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final I.b mo29clone() {
                    return (C0653b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                    return (C0653b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4889g0 build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4883d0.a mo29clone() {
                    return (C0653b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final I.b mo27clear() {
                    super.mo27clear();
                    this.f56071a = 0;
                    this.f56072b = 0;
                    this.f56073c = 0;
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4889g0.a mo29clone() {
                    return (C0653b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof c) {
                        b((c) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final Object mo29clone() throws CloneNotSupportedException {
                    return (C0653b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof c) {
                        b((c) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final InterfaceC4883d0.a mo27clear() {
                    super.mo27clear();
                    this.f56071a = 0;
                    this.f56072b = 0;
                    this.f56073c = 0;
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final InterfaceC4889g0.a mo27clear() {
                    super.mo27clear();
                    this.f56071a = 0;
                    this.f56072b = 0;
                    this.f56073c = 0;
                    return this;
                }
            }

            public final boolean a() {
                return (this.f56067a & 2) != 0;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final C0653b toBuilder() {
                if (this == f56065e) {
                    return new C0653b();
                }
                C0653b c0653b = new C0653b();
                c0653b.b(this);
                return c0653b;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final boolean equals(Object obj) {
                if (obj != this) {
                    if (!(obj instanceof c)) {
                        return super.equals(obj);
                    }
                    c cVar = (c) obj;
                    int i10 = this.f56067a;
                    if (((i10 & 1) != 0) != ((cVar.f56067a & 1) != 0) || (((i10 & 1) != 0 && this.f56068b != cVar.f56068b) || a() != cVar.a() || ((a() && this.f56069c != cVar.f56069c) || !this.unknownFields.equals(cVar.unknownFields)))) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return f56065e;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
            public final InterfaceC4912s0<c> getParserForType() {
                return f56066f;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final int getSerializedSize() {
                int i10 = this.memoizedSize;
                if (i10 != -1) {
                    return i10;
                }
                int iK = (this.f56067a & 1) != 0 ? AbstractC4896k.k(1, this.f56068b) : 0;
                if ((this.f56067a & 2) != 0) {
                    iK += AbstractC4896k.k(2, this.f56069c);
                }
                int serializedSize = this.unknownFields.getSerializedSize() + iK;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final M0 getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final int hashCode() {
                int i10 = this.memoizedHashCode;
                if (i10 != 0) {
                    return i10;
                }
                int iHashCode = C4906p.f55986q.hashCode() + 779;
                if ((this.f56067a & 1) != 0) {
                    iHashCode = H4.b.a(iHashCode, 37, 1, 53) + this.f56068b;
                }
                if (a()) {
                    iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f56069c;
                }
                int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.I
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55987r;
                fVar.c(c.class, C0653b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                byte b10 = this.f56070d;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f56070d = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4883d0.a newBuilderForType() {
                return f56065e.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final Object newInstance(I.g gVar) {
                return new c();
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
                if ((this.f56067a & 1) != 0) {
                    abstractC4896k.H(1, this.f56068b);
                }
                if ((this.f56067a & 2) != 0) {
                    abstractC4896k.H(2, this.f56069c);
                }
                this.unknownFields.writeTo(abstractC4896k);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return f56065e;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4889g0.a newBuilderForType() {
                return f56065e.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
                return new C0653b(cVar);
            }
        }

        public b() {
            this.f56050b = "";
            this.f56050b = "";
            List list = Collections.EMPTY_LIST;
            this.f56051c = list;
            this.f56053e = list;
            this.f56054f = P.f55801c;
        }

        public final c a() {
            c cVar = this.f56052d;
            return cVar == null ? c.f56074g : cVar;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0652b toBuilder() {
            if (this == f56047h) {
                return new C0652b();
            }
            C0652b c0652b = new C0652b();
            c0652b.g(this);
            return c0652b;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof b)) {
                    return super.equals(obj);
                }
                b bVar = (b) obj;
                int i10 = this.f56049a;
                if (((i10 & 1) != 0) != ((bVar.f56049a & 1) != 0) || (((i10 & 1) != 0 && !getName().equals(bVar.getName())) || !this.f56051c.equals(bVar.f56051c) || hasOptions() != bVar.hasOptions() || ((hasOptions() && !a().equals(bVar.a())) || !this.f56053e.equals(bVar.f56053e) || !this.f56054f.equals(bVar.f56054f) || !this.unknownFields.equals(bVar.unknownFields)))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56047h;
        }

        public final String getName() {
            Serializable serializable = this.f56050b;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56050b = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<b> getParserForType() {
            return f56048j;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f56049a & 1) != 0 ? I.computeStringSize(1, this.f56050b) : 0;
            for (int i11 = 0; i11 < this.f56051c.size(); i11++) {
                iComputeStringSize += AbstractC4896k.o(2, this.f56051c.get(i11));
            }
            if ((this.f56049a & 2) != 0) {
                iComputeStringSize += AbstractC4896k.o(3, a());
            }
            for (int i12 = 0; i12 < this.f56053e.size(); i12++) {
                iComputeStringSize += AbstractC4896k.o(4, this.f56053e.get(i12));
            }
            int iComputeStringSizeNoTag = 0;
            for (int i13 = 0; i13 < this.f56054f.size(); i13++) {
                iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.f56054f.C(i13));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f56054f.size() + iComputeStringSize + iComputeStringSizeNoTag;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        public final boolean hasOptions() {
            return (this.f56049a & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55984o.hashCode() + 779;
            if ((this.f56049a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (this.f56051c.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f56051c.hashCode();
            }
            if (hasOptions()) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + a().hashCode();
            }
            if (this.f56053e.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 4, 53) + this.f56053e.hashCode();
            }
            if (this.f56054f.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 5, 53) + this.f56054f.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55985p;
            fVar.c(b.class, C0652b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56055g;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56051c.size(); i10++) {
                if (!this.f56051c.get(i10).isInitialized()) {
                    this.f56055g = (byte) 0;
                    return false;
                }
            }
            if (!hasOptions() || a().isInitialized()) {
                this.f56055g = (byte) 1;
                return true;
            }
            this.f56055g = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56047h.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new b();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.f56049a & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f56050b);
            }
            for (int i10 = 0; i10 < this.f56051c.size(); i10++) {
                abstractC4896k.J(2, this.f56051c.get(i10));
            }
            if ((this.f56049a & 2) != 0) {
                abstractC4896k.J(3, a());
            }
            for (int i11 = 0; i11 < this.f56053e.size(); i11++) {
                abstractC4896k.J(4, this.f56053e.get(i11));
            }
            for (int i12 = 0; i12 < this.f56054f.size(); i12++) {
                I.writeString(abstractC4896k, 5, this.f56054f.C(i12));
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56047h;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56047h.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            C0652b c0652b = new C0652b(cVar);
            c0652b.f56057b = "";
            List list = Collections.EMPTY_LIST;
            c0652b.f56058c = list;
            c0652b.f56062g = list;
            c0652b.f56064j = P.f55801c;
            if (I.alwaysUseFieldBuilders) {
                c0652b.f();
                c0652b.c();
                c0652b.e();
            }
            return c0652b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends I.e<c> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f56074g = new c();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Deprecated
        public static final a f56075h = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f56076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f56077c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f56078d = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f56080f = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<s> f56079e = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<c> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = c.f56074g.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<c, b> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56081b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f56082c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f56083d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public List<s> f56084e = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public z0<s, s.b, Object> f56085f;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                c cVarBuildPartial = buildPartial();
                if (cVarBuildPartial.isInitialized()) {
                    return cVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return c.f56074g;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55955G;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55956H;
                fVar.c(c.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.f56085f;
                    if (i10 >= (z0Var == null ? this.f56084e.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.f56085f;
                    if (!(z0Var2 == null ? this.f56084e.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final c buildPartial() {
                c cVar = new c(this);
                int i10 = 0;
                cVar.f56077c = false;
                cVar.f56078d = false;
                cVar.f56080f = (byte) -1;
                z0<s, s.b, Object> z0Var = this.f56085f;
                if (z0Var == null) {
                    if ((this.f56081b & 4) != 0) {
                        this.f56084e = Collections.unmodifiableList(this.f56084e);
                        this.f56081b &= -5;
                    }
                    cVar.f56079e = this.f56084e;
                } else {
                    cVar.f56079e = z0Var.g();
                }
                int i11 = this.f56081b;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        cVar.f56077c = this.f56082c;
                        i10 = 1;
                    }
                    if ((i11 & 2) != 0) {
                        cVar.f56078d = this.f56083d;
                        i10 |= 2;
                    }
                    cVar.f56076b = i10 | cVar.f56076b;
                }
                onBuilt();
                return cVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56081b = 0;
                this.f56082c = false;
                this.f56083d = false;
                z0<s, s.b, Object> z0Var = this.f56085f;
                if (z0Var == null) {
                    this.f56084e = Collections.EMPTY_LIST;
                } else {
                    this.f56084e = null;
                    z0Var.h();
                }
                this.f56081b &= -5;
            }

            public final void m(c cVar) {
                if (cVar == c.f56074g) {
                    return;
                }
                if ((cVar.f56076b & 1) != 0) {
                    this.f56082c = cVar.f56077c;
                    this.f56081b |= 1;
                    onChanged();
                }
                if (cVar.b()) {
                    this.f56083d = cVar.f56078d;
                    this.f56081b |= 2;
                    onChanged();
                }
                if (this.f56085f == null) {
                    if (!cVar.f56079e.isEmpty()) {
                        if (this.f56084e.isEmpty()) {
                            this.f56084e = cVar.f56079e;
                            this.f56081b &= -5;
                        } else {
                            if ((this.f56081b & 4) == 0) {
                                this.f56084e = new ArrayList(this.f56084e);
                                this.f56081b |= 4;
                            }
                            this.f56084e.addAll(cVar.f56079e);
                        }
                        onChanged();
                    }
                } else if (!cVar.f56079e.isEmpty()) {
                    if (this.f56085f.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.f56085f.f56487a = null;
                        this.f56085f = null;
                        List<s> list = cVar.f56079e;
                        this.f56084e = list;
                        this.f56081b &= -5;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56085f = z0Var2;
                            this.f56084e = null;
                            z0Var = z0Var2;
                        }
                        this.f56085f = z0Var;
                    } else {
                        this.f56085f.b(cVar.f56079e);
                    }
                }
                g(cVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 16) {
                                    this.f56082c = abstractC4892i.l();
                                    this.f56081b |= 1;
                                } else if (iF == 24) {
                                    this.f56083d = abstractC4892i.l();
                                    this.f56081b |= 2;
                                } else if (iF == 7994) {
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.f56085f;
                                    if (z0Var == null) {
                                        if ((this.f56081b & 4) == 0) {
                                            this.f56084e = new ArrayList(this.f56084e);
                                            this.f56081b |= 4;
                                        }
                                        this.f56084e.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                    }
                                } else if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return c.f56074g;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                c cVarBuildPartial = buildPartial();
                if (cVarBuildPartial.isInitialized()) {
                    return cVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof c) {
                    m((c) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof c) {
                    m((c) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        public final boolean b() {
            return (this.f56076b & 2) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56074g) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof c)) {
                    return super.equals(obj);
                }
                c cVar = (c) obj;
                int i10 = this.f56076b;
                if (((i10 & 1) != 0) != ((cVar.f56076b & 1) != 0) || (((i10 & 1) != 0 && this.f56077c != cVar.f56077c) || b() != cVar.b() || ((b() && this.f56078d != cVar.f56078d) || !this.f56079e.equals(cVar.f56079e) || !this.unknownFields.equals(cVar.unknownFields) || !this.f55707a.g().equals(cVar.f55707a.g())))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56074g;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<c> getParserForType() {
            return f56075h;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f56076b & 1) != 0 ? AbstractC4896k.b(2) : 0;
            if ((2 & this.f56076b) != 0) {
                iB += AbstractC4896k.b(3);
            }
            for (int i11 = 0; i11 < this.f56079e.size(); i11++) {
                iB += AbstractC4896k.o(999, this.f56079e.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iB;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55955G.hashCode() + 779;
            if ((this.f56076b & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + K.b(this.f56077c);
            }
            if (b()) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + K.b(this.f56078d);
            }
            if (this.f56079e.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56079e.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55956H;
            fVar.c(c.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56080f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56079e.size(); i10++) {
                if (!this.f56079e.get(i10).isInitialized()) {
                    this.f56080f = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.f56080f = (byte) 1;
                return true;
            }
            this.f56080f = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56074g.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new c();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            if ((this.f56076b & 1) != 0) {
                abstractC4896k.x(2, this.f56077c);
            }
            if ((this.f56076b & 2) != 0) {
                abstractC4896k.x(3, this.f56078d);
            }
            for (int i10 = 0; i10 < this.f56079e.size(); i10++) {
                abstractC4896k.J(999, this.f56079e.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56074g;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56074g.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56084e = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f56086f = new d();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public static final a f56087g = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Serializable f56089b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f56091d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56090c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f56092e = -1;

        /* JADX INFO: renamed from: com.google.protobuf.p$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<d> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = d.f56086f.toBuilder();
                try {
                    builder.f(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56093a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Serializable f56094b = "";

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f56095c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public e f56096d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public C0<e, e.b, Object> f56097e;

            public b() {
                if (I.alwaysUseFieldBuilders) {
                    c();
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final d buildPartial() {
                d dVar = new d(this);
                dVar.f56089b = "";
                int i10 = 0;
                dVar.f56090c = 0;
                dVar.f56092e = (byte) -1;
                int i11 = this.f56093a;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        dVar.f56089b = this.f56094b;
                        i10 = 1;
                    }
                    if ((i11 & 2) != 0) {
                        dVar.f56090c = this.f56095c;
                        i10 |= 2;
                    }
                    if ((i11 & 4) != 0) {
                        C0<e, e.b, Object> c10 = this.f56097e;
                        dVar.f56091d = c10 == null ? this.f56096d : (e) c10.b();
                        i10 |= 4;
                    }
                    dVar.f56088a = i10 | dVar.f56088a;
                }
                onBuilt();
                return dVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56093a = 0;
                this.f56094b = "";
                this.f56095c = 0;
                this.f56096d = null;
                C0<e, e.b, Object> c10 = this.f56097e;
                if (c10 != null) {
                    c10.f55632a = null;
                    this.f56097e = null;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                d dVarBuildPartial = buildPartial();
                if (dVarBuildPartial.isInitialized()) {
                    return dVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) dVarBuildPartial);
            }

            public final C0<e, e.b, Object> c() {
                e eVar;
                C0<e, e.b, Object> c10 = this.f56097e;
                if (c10 == null) {
                    if (c10 == null) {
                        eVar = this.f56096d;
                        if (eVar == null) {
                            eVar = e.f56098f;
                        }
                    } else {
                        eVar = (e) c10.e();
                    }
                    this.f56097e = new C0<>(eVar, getParentForChildren(), isClean());
                    this.f56096d = null;
                }
                return this.f56097e;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final void e(d dVar) {
                e eVar;
                if (dVar == d.f56086f) {
                    return;
                }
                if ((dVar.f56088a & 1) != 0) {
                    this.f56094b = dVar.f56089b;
                    this.f56093a |= 1;
                    onChanged();
                }
                if (dVar.b()) {
                    this.f56095c = dVar.f56090c;
                    this.f56093a |= 2;
                    onChanged();
                }
                if (dVar.hasOptions()) {
                    e eVarA = dVar.a();
                    C0<e, e.b, Object> c10 = this.f56097e;
                    if (c10 == null) {
                        int i10 = this.f56093a;
                        if ((i10 & 4) == 0 || (eVar = this.f56096d) == null || eVar == e.f56098f) {
                            this.f56096d = eVarA;
                        } else {
                            this.f56093a = i10 | 4;
                            onChanged();
                            ((e.b) c().d()).m(eVarA);
                        }
                    } else {
                        c10.g(eVarA);
                    }
                    this.f56093a |= 4;
                    onChanged();
                }
                onChanged();
            }

            public final void f(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    this.f56094b = abstractC4892i.m();
                                    this.f56093a |= 1;
                                } else if (iF == 16) {
                                    this.f56095c = abstractC4892i.t();
                                    this.f56093a |= 2;
                                } else if (iF == 26) {
                                    abstractC4892i.w(c().d(), c4919x);
                                    this.f56093a |= 4;
                                } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return d.f56086f;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55988s;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55989t;
                fVar.c(d.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                e eVar;
                if ((this.f56093a & 4) == 0) {
                    return true;
                }
                C0<e, e.b, Object> c10 = this.f56097e;
                if (c10 == null) {
                    eVar = this.f56096d;
                    if (eVar == null) {
                        eVar = e.f56098f;
                    }
                } else {
                    eVar = (e) c10.e();
                }
                return eVar.isInitialized();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return d.f56086f;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                d dVarBuildPartial = buildPartial();
                if (dVarBuildPartial.isInitialized()) {
                    return dVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) dVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof d) {
                    e((d) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof d) {
                    e((d) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        public d() {
            this.f56089b = "";
            this.f56089b = "";
        }

        public final e a() {
            e eVar = this.f56091d;
            return eVar == null ? e.f56098f : eVar;
        }

        public final boolean b() {
            return (this.f56088a & 2) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56086f) {
                return new b();
            }
            b bVar = new b();
            bVar.e(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof d)) {
                    return super.equals(obj);
                }
                d dVar = (d) obj;
                int i10 = this.f56088a;
                if (((i10 & 1) != 0) != ((dVar.f56088a & 1) != 0) || (((i10 & 1) != 0 && !getName().equals(dVar.getName())) || b() != dVar.b() || ((b() && this.f56090c != dVar.f56090c) || hasOptions() != dVar.hasOptions() || ((hasOptions() && !a().equals(dVar.a())) || !this.unknownFields.equals(dVar.unknownFields))))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56086f;
        }

        public final String getName() {
            Serializable serializable = this.f56089b;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56089b = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<d> getParserForType() {
            return f56087g;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f56088a & 1) != 0 ? I.computeStringSize(1, this.f56089b) : 0;
            if ((this.f56088a & 2) != 0) {
                iComputeStringSize += AbstractC4896k.k(2, this.f56090c);
            }
            if ((this.f56088a & 4) != 0) {
                iComputeStringSize += AbstractC4896k.o(3, a());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        public final boolean hasOptions() {
            return (this.f56088a & 4) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55988s.hashCode() + 779;
            if ((this.f56088a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (b()) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f56090c;
            }
            if (hasOptions()) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + a().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55989t;
            fVar.c(d.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56092e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!hasOptions() || a().isInitialized()) {
                this.f56092e = (byte) 1;
                return true;
            }
            this.f56092e = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56086f.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new d();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.f56088a & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f56089b);
            }
            if ((this.f56088a & 2) != 0) {
                abstractC4896k.H(2, this.f56090c);
            }
            if ((this.f56088a & 4) != 0) {
                abstractC4896k.J(3, a());
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56086f;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56086f.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56094b = "";
            if (I.alwaysUseFieldBuilders) {
                bVar.c();
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends I.e<e> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final e f56098f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public static final a f56099g = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f56100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f56101c = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f56103e = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<s> f56102d = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<e> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = e.f56098f.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$e$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<e, b> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56104b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f56105c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public List<s> f56106d = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public z0<s, s.b, Object> f56107e;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                e eVarBuildPartial = buildPartial();
                if (eVarBuildPartial.isInitialized()) {
                    return eVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) eVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return e.f56098f;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55957I;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55958J;
                fVar.c(e.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.f56107e;
                    if (i10 >= (z0Var == null ? this.f56106d.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.f56107e;
                    if (!(z0Var2 == null ? this.f56106d.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final e buildPartial() {
                e eVar = new e(this);
                int i10 = 0;
                eVar.f56101c = false;
                eVar.f56103e = (byte) -1;
                z0<s, s.b, Object> z0Var = this.f56107e;
                if (z0Var == null) {
                    if ((this.f56104b & 2) != 0) {
                        this.f56106d = Collections.unmodifiableList(this.f56106d);
                        this.f56104b &= -3;
                    }
                    eVar.f56102d = this.f56106d;
                } else {
                    eVar.f56102d = z0Var.g();
                }
                int i11 = this.f56104b;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        eVar.f56101c = this.f56105c;
                        i10 = 1;
                    }
                    eVar.f56100b = i10 | eVar.f56100b;
                }
                onBuilt();
                return eVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56104b = 0;
                this.f56105c = false;
                z0<s, s.b, Object> z0Var = this.f56107e;
                if (z0Var == null) {
                    this.f56106d = Collections.EMPTY_LIST;
                } else {
                    this.f56106d = null;
                    z0Var.h();
                }
                this.f56104b &= -3;
            }

            public final void m(e eVar) {
                if (eVar == e.f56098f) {
                    return;
                }
                if ((eVar.f56100b & 1) != 0) {
                    this.f56105c = eVar.f56101c;
                    this.f56104b |= 1;
                    onChanged();
                }
                if (this.f56107e == null) {
                    if (!eVar.f56102d.isEmpty()) {
                        if (this.f56106d.isEmpty()) {
                            this.f56106d = eVar.f56102d;
                            this.f56104b &= -3;
                        } else {
                            if ((this.f56104b & 2) == 0) {
                                this.f56106d = new ArrayList(this.f56106d);
                                this.f56104b |= 2;
                            }
                            this.f56106d.addAll(eVar.f56102d);
                        }
                        onChanged();
                    }
                } else if (!eVar.f56102d.isEmpty()) {
                    if (this.f56107e.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.f56107e.f56487a = null;
                        this.f56107e = null;
                        List<s> list = eVar.f56102d;
                        this.f56106d = list;
                        this.f56104b &= -3;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56107e = z0Var2;
                            this.f56106d = null;
                            z0Var = z0Var2;
                        }
                        this.f56107e = z0Var;
                    } else {
                        this.f56107e.b(eVar.f56102d);
                    }
                }
                g(eVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 8) {
                                    this.f56105c = abstractC4892i.l();
                                    this.f56104b |= 1;
                                } else if (iF == 7994) {
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.f56107e;
                                    if (z0Var == null) {
                                        if ((this.f56104b & 2) == 0) {
                                            this.f56106d = new ArrayList(this.f56106d);
                                            this.f56104b |= 2;
                                        }
                                        this.f56106d.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                    }
                                } else if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return e.f56098f;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                e eVarBuildPartial = buildPartial();
                if (eVarBuildPartial.isInitialized()) {
                    return eVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) eVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof e) {
                    m((e) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof e) {
                    m((e) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56098f) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof e)) {
                    return super.equals(obj);
                }
                e eVar = (e) obj;
                int i10 = this.f56100b;
                if (((i10 & 1) != 0) != ((eVar.f56100b & 1) != 0) || (((i10 & 1) != 0 && this.f56101c != eVar.f56101c) || !this.f56102d.equals(eVar.f56102d) || !this.unknownFields.equals(eVar.unknownFields) || !this.f55707a.g().equals(eVar.f55707a.g()))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56098f;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<e> getParserForType() {
            return f56099g;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f56100b & 1) != 0 ? AbstractC4896k.b(1) : 0;
            for (int i11 = 0; i11 < this.f56102d.size(); i11++) {
                iB += AbstractC4896k.o(999, this.f56102d.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iB;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55957I.hashCode() + 779;
            if ((this.f56100b & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + K.b(this.f56101c);
            }
            if (this.f56102d.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56102d.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55958J;
            fVar.c(e.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56103e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56102d.size(); i10++) {
                if (!this.f56102d.get(i10).isInitialized()) {
                    this.f56103e = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.f56103e = (byte) 1;
                return true;
            }
            this.f56103e = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56098f.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new e();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            if ((this.f56100b & 1) != 0) {
                abstractC4896k.x(1, this.f56101c);
            }
            for (int i10 = 0; i10 < this.f56102d.size(); i10++) {
                abstractC4896k.J(999, this.f56102d.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56098f;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56098f.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56106d = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends I.e<f> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final f f56108d = new f();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public static final a f56109e = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte f56111c = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<s> f56110b = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<f> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = f.f56108d.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$f$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<f, b> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56112b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public List<s> f56113c = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public z0<s, s.b, Object> f56114d;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                f fVarBuildPartial = buildPartial();
                if (fVarBuildPartial.isInitialized()) {
                    return fVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) fVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return f.f56108d;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55979i;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55980j;
                fVar.c(f.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.f56114d;
                    if (i10 >= (z0Var == null ? this.f56113c.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.f56114d;
                    if (!(z0Var2 == null ? this.f56113c.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final f buildPartial() {
                f fVar = new f(this);
                fVar.f56111c = (byte) -1;
                z0<s, s.b, Object> z0Var = this.f56114d;
                if (z0Var == null) {
                    if ((this.f56112b & 1) != 0) {
                        this.f56113c = Collections.unmodifiableList(this.f56113c);
                        this.f56112b &= -2;
                    }
                    fVar.f56110b = this.f56113c;
                } else {
                    fVar.f56110b = z0Var.g();
                }
                onBuilt();
                return fVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56112b = 0;
                z0<s, s.b, Object> z0Var = this.f56114d;
                if (z0Var == null) {
                    this.f56113c = Collections.EMPTY_LIST;
                } else {
                    this.f56113c = null;
                    z0Var.h();
                }
                this.f56112b &= -2;
            }

            public final void m(f fVar) {
                if (fVar == f.f56108d) {
                    return;
                }
                if (this.f56114d == null) {
                    if (!fVar.f56110b.isEmpty()) {
                        if (this.f56113c.isEmpty()) {
                            this.f56113c = fVar.f56110b;
                            this.f56112b &= -2;
                        } else {
                            if ((this.f56112b & 1) == 0) {
                                this.f56113c = new ArrayList(this.f56113c);
                                this.f56112b |= 1;
                            }
                            this.f56113c.addAll(fVar.f56110b);
                        }
                        onChanged();
                    }
                } else if (!fVar.f56110b.isEmpty()) {
                    if (this.f56114d.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.f56114d.f56487a = null;
                        this.f56114d = null;
                        List<s> list = fVar.f56110b;
                        this.f56113c = list;
                        this.f56112b &= -2;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56114d = z0Var2;
                            this.f56113c = null;
                            z0Var = z0Var2;
                        }
                        this.f56114d = z0Var;
                    } else {
                        this.f56114d.b(fVar.f56110b);
                    }
                }
                g(fVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 7994) {
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.f56114d;
                                    if (z0Var == null) {
                                        if ((this.f56112b & 1) == 0) {
                                            this.f56113c = new ArrayList(this.f56113c);
                                            this.f56112b = 1 | this.f56112b;
                                        }
                                        this.f56113c.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                    }
                                } else if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return f.f56108d;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                f fVarBuildPartial = buildPartial();
                if (fVarBuildPartial.isInitialized()) {
                    return fVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) fVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof f) {
                    m((f) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof f) {
                    m((f) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56108d) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof f)) {
                return super.equals(obj);
            }
            f fVar = (f) obj;
            return this.f56110b.equals(fVar.f56110b) && this.unknownFields.equals(fVar.unknownFields) && this.f55707a.g().equals(fVar.f55707a.g());
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56108d;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<f> getParserForType() {
            return f56109e;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iO = 0;
            for (int i11 = 0; i11 < this.f56110b.size(); i11++) {
                iO += AbstractC4896k.o(999, this.f56110b.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iO;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55979i.hashCode() + 779;
            if (this.f56110b.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56110b.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55980j;
            fVar.c(f.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56111c;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56110b.size(); i10++) {
                if (!this.f56110b.get(i10).isInitialized()) {
                    this.f56111c = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.f56111c = (byte) 1;
                return true;
            }
            this.f56111c = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56108d.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new f();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            for (int i10 = 0; i10 < this.f56110b.size(); i10++) {
                abstractC4896k.J(999, this.f56110b.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56108d;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56108d.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56113c = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final g f56115H = new g();

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        @Deprecated
        public static final a f56116L = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Serializable f56118b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f56120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f56121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile Serializable f56122f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile Serializable f56123g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile Serializable f56124h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile Serializable f56126k;
        public h l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56119c = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f56125j = 0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f56127x = false;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public byte f56128y = -1;

        /* JADX INFO: renamed from: com.google.protobuf.p$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<g> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = g.f56115H.toBuilder();
                try {
                    builder.f(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$g$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56129a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f56131c;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f56137j;
            public h l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public C0<h, h.b, Object> f56139x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public boolean f56140y;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Serializable f56130b = "";

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f56132d = 1;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f56133e = 1;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public Serializable f56134f = "";

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public Serializable f56135g = "";

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public Serializable f56136h = "";

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public Serializable f56138k = "";

            public b() {
                if (I.alwaysUseFieldBuilders) {
                    c();
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g buildPartial() {
                g gVar = new g(this);
                gVar.f56118b = "";
                int i10 = 0;
                gVar.f56119c = 0;
                gVar.f56120d = 1;
                gVar.f56121e = 1;
                gVar.f56122f = "";
                gVar.f56123g = "";
                gVar.f56124h = "";
                gVar.f56125j = 0;
                gVar.f56126k = "";
                gVar.f56127x = false;
                gVar.f56128y = (byte) -1;
                int i11 = this.f56129a;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        gVar.f56118b = this.f56130b;
                        i10 = 1;
                    }
                    if ((i11 & 2) != 0) {
                        gVar.f56119c = this.f56131c;
                        i10 |= 2;
                    }
                    if ((i11 & 4) != 0) {
                        gVar.f56120d = this.f56132d;
                        i10 |= 4;
                    }
                    if ((i11 & 8) != 0) {
                        gVar.f56121e = this.f56133e;
                        i10 |= 8;
                    }
                    if ((i11 & 16) != 0) {
                        gVar.f56122f = this.f56134f;
                        i10 |= 16;
                    }
                    if ((i11 & 32) != 0) {
                        gVar.f56123g = this.f56135g;
                        i10 |= 32;
                    }
                    if ((i11 & 64) != 0) {
                        gVar.f56124h = this.f56136h;
                        i10 |= 64;
                    }
                    if ((i11 & 128) != 0) {
                        gVar.f56125j = this.f56137j;
                        i10 |= 128;
                    }
                    if ((i11 & 256) != 0) {
                        gVar.f56126k = this.f56138k;
                        i10 |= 256;
                    }
                    if ((i11 & 512) != 0) {
                        C0<h, h.b, Object> c10 = this.f56139x;
                        gVar.l = c10 == null ? this.l : (h) c10.b();
                        i10 |= 512;
                    }
                    if ((i11 & 1024) != 0) {
                        gVar.f56127x = this.f56140y;
                        i10 |= 1024;
                    }
                    gVar.f56117a |= i10;
                }
                onBuilt();
                return gVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56129a = 0;
                this.f56130b = "";
                this.f56131c = 0;
                this.f56132d = 1;
                this.f56133e = 1;
                this.f56134f = "";
                this.f56135g = "";
                this.f56136h = "";
                this.f56137j = 0;
                this.f56138k = "";
                this.l = null;
                C0<h, h.b, Object> c10 = this.f56139x;
                if (c10 != null) {
                    c10.f55632a = null;
                    this.f56139x = null;
                }
                this.f56140y = false;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                g gVarBuildPartial = buildPartial();
                if (gVarBuildPartial.isInitialized()) {
                    return gVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) gVarBuildPartial);
            }

            public final C0<h, h.b, Object> c() {
                h hVar;
                C0<h, h.b, Object> c10 = this.f56139x;
                if (c10 == null) {
                    if (c10 == null) {
                        hVar = this.l;
                        if (hVar == null) {
                            hVar = h.f56141x;
                        }
                    } else {
                        hVar = (h) c10.e();
                    }
                    this.f56139x = new C0<>(hVar, getParentForChildren(), isClean());
                    this.l = null;
                }
                return this.f56139x;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final void e(g gVar) {
                h hVar;
                if (gVar == g.f56115H) {
                    return;
                }
                if ((gVar.f56117a & 1) != 0) {
                    this.f56130b = gVar.f56118b;
                    this.f56129a |= 1;
                    onChanged();
                }
                if (gVar.i()) {
                    this.f56131c = gVar.f56119c;
                    this.f56129a |= 2;
                    onChanged();
                }
                if (gVar.hasLabel()) {
                    c cVarA = c.a(gVar.f56120d);
                    if (cVarA == null) {
                        cVarA = c.LABEL_OPTIONAL;
                    }
                    cVarA.getClass();
                    this.f56129a |= 4;
                    this.f56132d = cVarA.getNumber();
                    onChanged();
                }
                if (gVar.hasType()) {
                    d dVarA = d.a(gVar.f56121e);
                    if (dVarA == null) {
                        dVarA = d.TYPE_DOUBLE;
                    }
                    dVarA.getClass();
                    this.f56129a |= 8;
                    this.f56133e = dVarA.getNumber();
                    onChanged();
                }
                if (gVar.l()) {
                    this.f56134f = gVar.f56122f;
                    this.f56129a |= 16;
                    onChanged();
                }
                if (gVar.g()) {
                    this.f56135g = gVar.f56123g;
                    this.f56129a |= 32;
                    onChanged();
                }
                if (gVar.f()) {
                    this.f56136h = gVar.f56124h;
                    this.f56129a |= 64;
                    onChanged();
                }
                if (gVar.j()) {
                    this.f56137j = gVar.f56125j;
                    this.f56129a |= 128;
                    onChanged();
                }
                if (gVar.h()) {
                    this.f56138k = gVar.f56126k;
                    this.f56129a |= 256;
                    onChanged();
                }
                if (gVar.hasOptions()) {
                    h hVarD = gVar.d();
                    C0<h, h.b, Object> c10 = this.f56139x;
                    if (c10 == null) {
                        int i10 = this.f56129a;
                        if ((i10 & 512) == 0 || (hVar = this.l) == null || hVar == h.f56141x) {
                            this.l = hVarD;
                        } else {
                            this.f56129a = i10 | 512;
                            onChanged();
                            ((h.b) c().d()).m(hVarD);
                        }
                    } else {
                        c10.g(hVarD);
                    }
                    this.f56129a |= 512;
                    onChanged();
                }
                if (gVar.k()) {
                    this.f56140y = gVar.f56127x;
                    this.f56129a |= 1024;
                    onChanged();
                }
                onChanged();
            }

            public final void f(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            switch (iF) {
                                case 0:
                                    break;
                                case 10:
                                    this.f56130b = abstractC4892i.m();
                                    this.f56129a |= 1;
                                    continue;
                                case 18:
                                    this.f56135g = abstractC4892i.m();
                                    this.f56129a |= 32;
                                    continue;
                                case 24:
                                    this.f56131c = abstractC4892i.t();
                                    this.f56129a |= 2;
                                    continue;
                                case 32:
                                    int iO = abstractC4892i.o();
                                    if (c.a(iO) == null) {
                                        mergeUnknownVarintField(4, iO);
                                    } else {
                                        this.f56132d = iO;
                                        this.f56129a |= 4;
                                        continue;
                                    }
                                    break;
                                case 40:
                                    int iO2 = abstractC4892i.o();
                                    if (d.a(iO2) == null) {
                                        mergeUnknownVarintField(5, iO2);
                                    } else {
                                        this.f56133e = iO2;
                                        this.f56129a |= 8;
                                        continue;
                                    }
                                    break;
                                case 50:
                                    this.f56134f = abstractC4892i.m();
                                    this.f56129a |= 16;
                                    continue;
                                case 58:
                                    this.f56136h = abstractC4892i.m();
                                    this.f56129a |= 64;
                                    continue;
                                case 66:
                                    abstractC4892i.w(c().d(), c4919x);
                                    this.f56129a |= 512;
                                    continue;
                                case 72:
                                    this.f56137j = abstractC4892i.t();
                                    this.f56129a |= 128;
                                    continue;
                                case 82:
                                    this.f56138k = abstractC4892i.m();
                                    this.f56129a |= 256;
                                    continue;
                                case BR.explanation /* 136 */:
                                    this.f56140y = abstractC4892i.l();
                                    this.f56129a |= 1024;
                                    continue;
                                default:
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                        break;
                                    }
                                    break;
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return g.f56115H;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55981k;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.l;
                fVar.c(g.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                h hVar;
                if ((this.f56129a & 512) == 0) {
                    return true;
                }
                C0<h, h.b, Object> c10 = this.f56139x;
                if (c10 == null) {
                    hVar = this.l;
                    if (hVar == null) {
                        hVar = h.f56141x;
                    }
                } else {
                    hVar = (h) c10.e();
                }
                return hVar.isInitialized();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return g.f56115H;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                g gVarBuildPartial = buildPartial();
                if (gVarBuildPartial.isInitialized()) {
                    return gVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) gVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof g) {
                    e((g) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof g) {
                    e((g) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$g$c */
        /* JADX INFO: compiled from: MusicApp */
        public enum c implements K.c {
            LABEL_OPTIONAL(1),
            LABEL_REQUIRED(2),
            LABEL_REPEATED(3);

            public static final int LABEL_OPTIONAL_VALUE = 1;
            public static final int LABEL_REPEATED_VALUE = 3;
            public static final int LABEL_REQUIRED_VALUE = 2;
            private final int value;
            private static final K.d<c> internalValueMap = new a();
            private static final c[] VALUES = values();

            /* JADX INFO: renamed from: com.google.protobuf.p$g$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a implements K.d<c> {
            }

            c(int i10) {
                this.value = i10;
            }

            public static c a(int i10) {
                if (i10 == 1) {
                    return LABEL_OPTIONAL;
                }
                if (i10 == 2) {
                    return LABEL_REQUIRED;
                }
                if (i10 != 3) {
                    return null;
                }
                return LABEL_REPEATED;
            }

            @Override // com.google.protobuf.K.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$g$d */
        /* JADX INFO: compiled from: MusicApp */
        public enum d implements K.c {
            TYPE_DOUBLE(1),
            TYPE_FLOAT(2),
            TYPE_INT64(3),
            TYPE_UINT64(4),
            TYPE_INT32(5),
            TYPE_FIXED64(6),
            TYPE_FIXED32(7),
            TYPE_BOOL(8),
            TYPE_STRING(9),
            TYPE_GROUP(10),
            TYPE_MESSAGE(11),
            TYPE_BYTES(12),
            TYPE_UINT32(13),
            TYPE_ENUM(14),
            TYPE_SFIXED32(15),
            TYPE_SFIXED64(16),
            TYPE_SINT32(17),
            TYPE_SINT64(18);

            public static final int TYPE_BOOL_VALUE = 8;
            public static final int TYPE_BYTES_VALUE = 12;
            public static final int TYPE_DOUBLE_VALUE = 1;
            public static final int TYPE_ENUM_VALUE = 14;
            public static final int TYPE_FIXED32_VALUE = 7;
            public static final int TYPE_FIXED64_VALUE = 6;
            public static final int TYPE_FLOAT_VALUE = 2;
            public static final int TYPE_GROUP_VALUE = 10;
            public static final int TYPE_INT32_VALUE = 5;
            public static final int TYPE_INT64_VALUE = 3;
            public static final int TYPE_MESSAGE_VALUE = 11;
            public static final int TYPE_SFIXED32_VALUE = 15;
            public static final int TYPE_SFIXED64_VALUE = 16;
            public static final int TYPE_SINT32_VALUE = 17;
            public static final int TYPE_SINT64_VALUE = 18;
            public static final int TYPE_STRING_VALUE = 9;
            public static final int TYPE_UINT32_VALUE = 13;
            public static final int TYPE_UINT64_VALUE = 4;
            private final int value;
            private static final K.d<d> internalValueMap = new a();
            private static final d[] VALUES = values();

            /* JADX INFO: renamed from: com.google.protobuf.p$g$d$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a implements K.d<d> {
            }

            d(int i10) {
                this.value = i10;
            }

            public static d a(int i10) {
                switch (i10) {
                    case 1:
                        return TYPE_DOUBLE;
                    case 2:
                        return TYPE_FLOAT;
                    case 3:
                        return TYPE_INT64;
                    case 4:
                        return TYPE_UINT64;
                    case 5:
                        return TYPE_INT32;
                    case 6:
                        return TYPE_FIXED64;
                    case 7:
                        return TYPE_FIXED32;
                    case 8:
                        return TYPE_BOOL;
                    case 9:
                        return TYPE_STRING;
                    case 10:
                        return TYPE_GROUP;
                    case 11:
                        return TYPE_MESSAGE;
                    case 12:
                        return TYPE_BYTES;
                    case 13:
                        return TYPE_UINT32;
                    case 14:
                        return TYPE_ENUM;
                    case 15:
                        return TYPE_SFIXED32;
                    case 16:
                        return TYPE_SFIXED64;
                    case 17:
                        return TYPE_SINT32;
                    case 18:
                        return TYPE_SINT64;
                    default:
                        return null;
                }
            }

            @Override // com.google.protobuf.K.c
            public final int getNumber() {
                return this.value;
            }
        }

        public g() {
            this.f56118b = "";
            this.f56120d = 1;
            this.f56121e = 1;
            this.f56122f = "";
            this.f56123g = "";
            this.f56124h = "";
            this.f56126k = "";
            this.f56118b = "";
            this.f56120d = 1;
            this.f56121e = 1;
            this.f56122f = "";
            this.f56123g = "";
            this.f56124h = "";
            this.f56126k = "";
        }

        public final String a() {
            Serializable serializable = this.f56124h;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56124h = strB;
            }
            return strB;
        }

        public final String b() {
            Serializable serializable = this.f56123g;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56123g = strB;
            }
            return strB;
        }

        public final String c() {
            Serializable serializable = this.f56126k;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56126k = strB;
            }
            return strB;
        }

        public final h d() {
            h hVar = this.l;
            return hVar == null ? h.f56141x : hVar;
        }

        public final String e() {
            Serializable serializable = this.f56122f;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56122f = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof g)) {
                    return super.equals(obj);
                }
                g gVar = (g) obj;
                int i10 = this.f56117a;
                if (((i10 & 1) != 0) != ((gVar.f56117a & 1) != 0) || (((i10 & 1) != 0 && !getName().equals(gVar.getName())) || i() != gVar.i() || ((i() && this.f56119c != gVar.f56119c) || hasLabel() != gVar.hasLabel() || ((hasLabel() && this.f56120d != gVar.f56120d) || hasType() != gVar.hasType() || ((hasType() && this.f56121e != gVar.f56121e) || l() != gVar.l() || ((l() && !e().equals(gVar.e())) || g() != gVar.g() || ((g() && !b().equals(gVar.b())) || f() != gVar.f() || ((f() && !a().equals(gVar.a())) || j() != gVar.j() || ((j() && this.f56125j != gVar.f56125j) || h() != gVar.h() || ((h() && !c().equals(gVar.c())) || hasOptions() != gVar.hasOptions() || ((hasOptions() && !d().equals(gVar.d())) || k() != gVar.k() || ((k() && this.f56127x != gVar.f56127x) || !this.unknownFields.equals(gVar.unknownFields))))))))))))) {
                    return false;
                }
            }
            return true;
        }

        public final boolean f() {
            return (this.f56117a & 64) != 0;
        }

        public final boolean g() {
            return (this.f56117a & 32) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56115H;
        }

        public final String getName() {
            Serializable serializable = this.f56118b;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56118b = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<g> getParserForType() {
            return f56116L;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f56117a & 1) != 0 ? I.computeStringSize(1, this.f56118b) : 0;
            if ((this.f56117a & 32) != 0) {
                iComputeStringSize += I.computeStringSize(2, this.f56123g);
            }
            if ((this.f56117a & 2) != 0) {
                iComputeStringSize += AbstractC4896k.k(3, this.f56119c);
            }
            if ((this.f56117a & 4) != 0) {
                iComputeStringSize += AbstractC4896k.f(4, this.f56120d);
            }
            if ((this.f56117a & 8) != 0) {
                iComputeStringSize += AbstractC4896k.f(5, this.f56121e);
            }
            if ((this.f56117a & 16) != 0) {
                iComputeStringSize += I.computeStringSize(6, this.f56122f);
            }
            if ((this.f56117a & 64) != 0) {
                iComputeStringSize += I.computeStringSize(7, this.f56124h);
            }
            if ((this.f56117a & 512) != 0) {
                iComputeStringSize += AbstractC4896k.o(8, d());
            }
            if ((this.f56117a & 128) != 0) {
                iComputeStringSize += AbstractC4896k.k(9, this.f56125j);
            }
            if ((this.f56117a & 256) != 0) {
                iComputeStringSize += I.computeStringSize(10, this.f56126k);
            }
            if ((this.f56117a & 1024) != 0) {
                iComputeStringSize += AbstractC4896k.b(17);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        public final boolean h() {
            return (this.f56117a & 256) != 0;
        }

        public final boolean hasLabel() {
            return (this.f56117a & 4) != 0;
        }

        public final boolean hasOptions() {
            return (this.f56117a & 512) != 0;
        }

        public final boolean hasType() {
            return (this.f56117a & 8) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55981k.hashCode() + 779;
            if ((this.f56117a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (i()) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + this.f56119c;
            }
            if (hasLabel()) {
                iHashCode = H4.b.a(iHashCode, 37, 4, 53) + this.f56120d;
            }
            if (hasType()) {
                iHashCode = H4.b.a(iHashCode, 37, 5, 53) + this.f56121e;
            }
            if (l()) {
                iHashCode = H4.b.a(iHashCode, 37, 6, 53) + e().hashCode();
            }
            if (g()) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + b().hashCode();
            }
            if (f()) {
                iHashCode = H4.b.a(iHashCode, 37, 7, 53) + a().hashCode();
            }
            if (j()) {
                iHashCode = H4.b.a(iHashCode, 37, 9, 53) + this.f56125j;
            }
            if (h()) {
                iHashCode = H4.b.a(iHashCode, 37, 10, 53) + c().hashCode();
            }
            if (hasOptions()) {
                iHashCode = H4.b.a(iHashCode, 37, 8, 53) + d().hashCode();
            }
            if (k()) {
                iHashCode = H4.b.a(iHashCode, 37, 17, 53) + K.b(this.f56127x);
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public final boolean i() {
            return (this.f56117a & 2) != 0;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.l;
            fVar.c(g.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56128y;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!hasOptions() || d().isInitialized()) {
                this.f56128y = (byte) 1;
                return true;
            }
            this.f56128y = (byte) 0;
            return false;
        }

        public final boolean j() {
            return (this.f56117a & 128) != 0;
        }

        public final boolean k() {
            return (this.f56117a & 1024) != 0;
        }

        public final boolean l() {
            return (this.f56117a & 16) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56115H) {
                return new b();
            }
            b bVar = new b();
            bVar.e(this);
            return bVar;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56115H.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new g();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.f56117a & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f56118b);
            }
            if ((this.f56117a & 32) != 0) {
                I.writeString(abstractC4896k, 2, this.f56123g);
            }
            if ((this.f56117a & 2) != 0) {
                abstractC4896k.H(3, this.f56119c);
            }
            if ((this.f56117a & 4) != 0) {
                abstractC4896k.H(4, this.f56120d);
            }
            if ((this.f56117a & 8) != 0) {
                abstractC4896k.H(5, this.f56121e);
            }
            if ((this.f56117a & 16) != 0) {
                I.writeString(abstractC4896k, 6, this.f56122f);
            }
            if ((this.f56117a & 64) != 0) {
                I.writeString(abstractC4896k, 7, this.f56124h);
            }
            if ((this.f56117a & 512) != 0) {
                abstractC4896k.J(8, d());
            }
            if ((this.f56117a & 128) != 0) {
                abstractC4896k.H(9, this.f56125j);
            }
            if ((this.f56117a & 256) != 0) {
                I.writeString(abstractC4896k, 10, this.f56126k);
            }
            if ((this.f56117a & 1024) != 0) {
                abstractC4896k.x(17, this.f56127x);
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56115H;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56115H.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56130b = "";
            bVar.f56132d = 1;
            bVar.f56133e = 1;
            bVar.f56134f = "";
            bVar.f56135g = "";
            bVar.f56136h = "";
            bVar.f56138k = "";
            if (I.alwaysUseFieldBuilders) {
                bVar.c();
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends I.e<h> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final h f56141x = new h();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        @Deprecated
        public static final a f56142y = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f56143b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f56145d = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f56147f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f56148g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f56149h = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f56150j = false;
        public byte l = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56144c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f56146e = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<s> f56151k = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<h> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = h.f56141x.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$h$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<h, b> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56152b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f56154d;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f56156f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f56157g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public boolean f56158h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f56159j;
            public z0<s, s.b, Object> l;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f56153c = 0;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f56155e = 0;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public List<s> f56160k = Collections.EMPTY_LIST;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                h hVarBuildPartial = buildPartial();
                if (hVarBuildPartial.isInitialized()) {
                    return hVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) hVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return h.f56141x;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55951C;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55952D;
                fVar.c(h.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.l;
                    if (i10 >= (z0Var == null ? this.f56160k.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.l;
                    if (!(z0Var2 == null ? this.f56160k.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final h buildPartial() {
                h hVar = new h(this);
                int i10 = 0;
                hVar.f56144c = 0;
                hVar.f56145d = false;
                hVar.f56146e = 0;
                hVar.f56147f = false;
                hVar.f56148g = false;
                hVar.f56149h = false;
                hVar.f56150j = false;
                hVar.l = (byte) -1;
                z0<s, s.b, Object> z0Var = this.l;
                if (z0Var == null) {
                    if ((this.f56152b & 128) != 0) {
                        this.f56160k = Collections.unmodifiableList(this.f56160k);
                        this.f56152b &= -129;
                    }
                    hVar.f56151k = this.f56160k;
                } else {
                    hVar.f56151k = z0Var.g();
                }
                int i11 = this.f56152b;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        hVar.f56144c = this.f56153c;
                        i10 = 1;
                    }
                    if ((i11 & 2) != 0) {
                        hVar.f56145d = this.f56154d;
                        i10 |= 2;
                    }
                    if ((i11 & 4) != 0) {
                        hVar.f56146e = this.f56155e;
                        i10 |= 4;
                    }
                    if ((i11 & 8) != 0) {
                        hVar.f56147f = this.f56156f;
                        i10 |= 8;
                    }
                    if ((i11 & 16) != 0) {
                        hVar.f56148g = this.f56157g;
                        i10 |= 16;
                    }
                    if ((i11 & 32) != 0) {
                        hVar.f56149h = this.f56158h;
                        i10 |= 32;
                    }
                    if ((i11 & 64) != 0) {
                        hVar.f56150j = this.f56159j;
                        i10 |= 64;
                    }
                    hVar.f56143b = i10 | hVar.f56143b;
                }
                onBuilt();
                return hVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56152b = 0;
                this.f56153c = 0;
                this.f56154d = false;
                this.f56155e = 0;
                this.f56156f = false;
                this.f56157g = false;
                this.f56158h = false;
                this.f56159j = false;
                z0<s, s.b, Object> z0Var = this.l;
                if (z0Var == null) {
                    this.f56160k = Collections.EMPTY_LIST;
                } else {
                    this.f56160k = null;
                    z0Var.h();
                }
                this.f56152b &= -129;
            }

            public final void m(h hVar) {
                if (hVar == h.f56141x) {
                    return;
                }
                if ((hVar.f56143b & 1) != 0) {
                    c cVarA = c.a(hVar.f56144c);
                    if (cVarA == null) {
                        cVarA = c.STRING;
                    }
                    cVarA.getClass();
                    this.f56152b |= 1;
                    this.f56153c = cVarA.getNumber();
                    onChanged();
                }
                if (hVar.e()) {
                    this.f56154d = hVar.f56145d;
                    this.f56152b |= 2;
                    onChanged();
                }
                if (hVar.c()) {
                    d dVarA = d.a(hVar.f56146e);
                    if (dVarA == null) {
                        dVarA = d.JS_NORMAL;
                    }
                    dVarA.getClass();
                    this.f56152b |= 4;
                    this.f56155e = dVarA.getNumber();
                    onChanged();
                }
                if (hVar.d()) {
                    this.f56156f = hVar.f56147f;
                    this.f56152b |= 8;
                    onChanged();
                }
                if (hVar.f()) {
                    this.f56157g = hVar.f56148g;
                    this.f56152b |= 16;
                    onChanged();
                }
                if (hVar.b()) {
                    this.f56158h = hVar.f56149h;
                    this.f56152b |= 32;
                    onChanged();
                }
                if (hVar.g()) {
                    this.f56159j = hVar.f56150j;
                    this.f56152b |= 64;
                    onChanged();
                }
                if (this.l == null) {
                    if (!hVar.f56151k.isEmpty()) {
                        if (this.f56160k.isEmpty()) {
                            this.f56160k = hVar.f56151k;
                            this.f56152b &= -129;
                        } else {
                            if ((this.f56152b & 128) == 0) {
                                this.f56160k = new ArrayList(this.f56160k);
                                this.f56152b |= 128;
                            }
                            this.f56160k.addAll(hVar.f56151k);
                        }
                        onChanged();
                    }
                } else if (!hVar.f56151k.isEmpty()) {
                    if (this.l.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.l.f56487a = null;
                        this.l = null;
                        List<s> list = hVar.f56151k;
                        this.f56160k = list;
                        this.f56152b &= -129;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.l = z0Var2;
                            this.f56160k = null;
                            z0Var = z0Var2;
                        }
                        this.l = z0Var;
                    } else {
                        this.l.b(hVar.f56151k);
                    }
                }
                g(hVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 8) {
                                    int iO = abstractC4892i.o();
                                    if (c.a(iO) == null) {
                                        mergeUnknownVarintField(1, iO);
                                    } else {
                                        this.f56153c = iO;
                                        this.f56152b |= 1;
                                    }
                                } else if (iF == 16) {
                                    this.f56154d = abstractC4892i.l();
                                    this.f56152b |= 2;
                                } else if (iF == 24) {
                                    this.f56158h = abstractC4892i.l();
                                    this.f56152b |= 32;
                                } else if (iF == 40) {
                                    this.f56156f = abstractC4892i.l();
                                    this.f56152b |= 8;
                                } else if (iF == 48) {
                                    int iO2 = abstractC4892i.o();
                                    if (d.a(iO2) == null) {
                                        mergeUnknownVarintField(6, iO2);
                                    } else {
                                        this.f56155e = iO2;
                                        this.f56152b |= 4;
                                    }
                                } else if (iF == 80) {
                                    this.f56159j = abstractC4892i.l();
                                    this.f56152b |= 64;
                                } else if (iF == 120) {
                                    this.f56157g = abstractC4892i.l();
                                    this.f56152b |= 16;
                                } else if (iF == 7994) {
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.l;
                                    if (z0Var == null) {
                                        if ((this.f56152b & 128) == 0) {
                                            this.f56160k = new ArrayList(this.f56160k);
                                            this.f56152b |= 128;
                                        }
                                        this.f56160k.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                    }
                                } else if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return h.f56141x;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                h hVarBuildPartial = buildPartial();
                if (hVarBuildPartial.isInitialized()) {
                    return hVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) hVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof h) {
                    m((h) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof h) {
                    m((h) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$h$c */
        /* JADX INFO: compiled from: MusicApp */
        public enum c implements K.c {
            STRING(0),
            CORD(1),
            STRING_PIECE(2);

            public static final int CORD_VALUE = 1;
            public static final int STRING_PIECE_VALUE = 2;
            public static final int STRING_VALUE = 0;
            private final int value;
            private static final K.d<c> internalValueMap = new a();
            private static final c[] VALUES = values();

            /* JADX INFO: renamed from: com.google.protobuf.p$h$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a implements K.d<c> {
            }

            c(int i10) {
                this.value = i10;
            }

            public static c a(int i10) {
                if (i10 == 0) {
                    return STRING;
                }
                if (i10 == 1) {
                    return CORD;
                }
                if (i10 != 2) {
                    return null;
                }
                return STRING_PIECE;
            }

            @Override // com.google.protobuf.K.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$h$d */
        /* JADX INFO: compiled from: MusicApp */
        public enum d implements K.c {
            JS_NORMAL(0),
            JS_STRING(1),
            JS_NUMBER(2);

            public static final int JS_NORMAL_VALUE = 0;
            public static final int JS_NUMBER_VALUE = 2;
            public static final int JS_STRING_VALUE = 1;
            private final int value;
            private static final K.d<d> internalValueMap = new a();
            private static final d[] VALUES = values();

            /* JADX INFO: renamed from: com.google.protobuf.p$h$d$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a implements K.d<d> {
            }

            d(int i10) {
                this.value = i10;
            }

            public static d a(int i10) {
                if (i10 == 0) {
                    return JS_NORMAL;
                }
                if (i10 == 1) {
                    return JS_STRING;
                }
                if (i10 != 2) {
                    return null;
                }
                return JS_NUMBER;
            }

            @Override // com.google.protobuf.K.c
            public final int getNumber() {
                return this.value;
            }
        }

        public final boolean b() {
            return (this.f56143b & 32) != 0;
        }

        public final boolean c() {
            return (this.f56143b & 4) != 0;
        }

        public final boolean d() {
            return (this.f56143b & 8) != 0;
        }

        public final boolean e() {
            return (this.f56143b & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof h)) {
                    return super.equals(obj);
                }
                h hVar = (h) obj;
                int i10 = this.f56143b;
                if (((i10 & 1) != 0) != ((hVar.f56143b & 1) != 0) || (((i10 & 1) != 0 && this.f56144c != hVar.f56144c) || e() != hVar.e() || ((e() && this.f56145d != hVar.f56145d) || c() != hVar.c() || ((c() && this.f56146e != hVar.f56146e) || d() != hVar.d() || ((d() && this.f56147f != hVar.f56147f) || f() != hVar.f() || ((f() && this.f56148g != hVar.f56148g) || b() != hVar.b() || ((b() && this.f56149h != hVar.f56149h) || g() != hVar.g() || ((g() && this.f56150j != hVar.f56150j) || !this.f56151k.equals(hVar.f56151k) || !this.unknownFields.equals(hVar.unknownFields) || !this.f55707a.g().equals(hVar.f55707a.g()))))))))) {
                    return false;
                }
            }
            return true;
        }

        public final boolean f() {
            return (this.f56143b & 16) != 0;
        }

        public final boolean g() {
            return (this.f56143b & 64) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56141x;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<h> getParserForType() {
            return f56142y;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iF = (this.f56143b & 1) != 0 ? AbstractC4896k.f(1, this.f56144c) : 0;
            if ((this.f56143b & 2) != 0) {
                iF += AbstractC4896k.b(2);
            }
            if ((this.f56143b & 32) != 0) {
                iF += AbstractC4896k.b(3);
            }
            if ((this.f56143b & 8) != 0) {
                iF += AbstractC4896k.b(5);
            }
            if ((this.f56143b & 4) != 0) {
                iF += AbstractC4896k.f(6, this.f56146e);
            }
            if ((this.f56143b & 64) != 0) {
                iF += AbstractC4896k.b(10);
            }
            if ((this.f56143b & 16) != 0) {
                iF += AbstractC4896k.b(15);
            }
            for (int i11 = 0; i11 < this.f56151k.size(); i11++) {
                iF += AbstractC4896k.o(999, this.f56151k.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iF;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56141x) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55951C.hashCode() + 779;
            if ((this.f56143b & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + this.f56144c;
            }
            if (e()) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + K.b(this.f56145d);
            }
            if (c()) {
                iHashCode = H4.b.a(iHashCode, 37, 6, 53) + this.f56146e;
            }
            if (d()) {
                iHashCode = H4.b.a(iHashCode, 37, 5, 53) + K.b(this.f56147f);
            }
            if (f()) {
                iHashCode = H4.b.a(iHashCode, 37, 15, 53) + K.b(this.f56148g);
            }
            if (b()) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + K.b(this.f56149h);
            }
            if (g()) {
                iHashCode = H4.b.a(iHashCode, 37, 10, 53) + K.b(this.f56150j);
            }
            if (this.f56151k.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56151k.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55952D;
            fVar.c(h.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.l;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56151k.size(); i10++) {
                if (!this.f56151k.get(i10).isInitialized()) {
                    this.l = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.l = (byte) 1;
                return true;
            }
            this.l = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56141x.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new h();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            if ((this.f56143b & 1) != 0) {
                abstractC4896k.H(1, this.f56144c);
            }
            if ((this.f56143b & 2) != 0) {
                abstractC4896k.x(2, this.f56145d);
            }
            if ((this.f56143b & 32) != 0) {
                abstractC4896k.x(3, this.f56149h);
            }
            if ((this.f56143b & 8) != 0) {
                abstractC4896k.x(5, this.f56147f);
            }
            if ((this.f56143b & 4) != 0) {
                abstractC4896k.H(6, this.f56146e);
            }
            if ((this.f56143b & 64) != 0) {
                abstractC4896k.x(10, this.f56150j);
            }
            if ((this.f56143b & 16) != 0) {
                abstractC4896k.x(15, this.f56148g);
            }
            for (int i10 = 0; i10 < this.f56151k.size(); i10++) {
                abstractC4896k.J(999, this.f56151k.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56141x;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56141x.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56153c = 0;
            bVar.f56155e = 0;
            bVar.f56160k = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final i f56161L = new i();

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        @Deprecated
        public static final a f56162M = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Serializable f56165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Serializable f56166c;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<a> f56170g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<b> f56171h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<C0654p> f56172j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<g> f56173k;
        public j l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public r f56174x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public volatile Serializable f56175y;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public byte f56163H = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Q f56167d = P.f55801c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public K.g f56168e = I.emptyIntList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public K.g f56169f = I.emptyIntList();

        /* JADX INFO: renamed from: com.google.protobuf.p$i$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<i> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = i.f56161L.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$i$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public z0<g, g.b, Object> f56176H;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            public j f56177L;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            public C0<j, j.b, Object> f56178M;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            public r f56179Q;

            /* JADX INFO: renamed from: T, reason: collision with root package name */
            public C0<r, r.b, Object> f56180T;

            /* JADX INFO: renamed from: U, reason: collision with root package name */
            public Serializable f56181U;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56182a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Serializable f56183b = "";

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Serializable f56184c = "";

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Q f56185d = P.f55801c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public K.g f56186e = I.emptyIntList();

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public K.g f56187f = I.emptyIntList();

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public List<a> f56188g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public z0<a, a.b, Object> f56189h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public List<b> f56190j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public z0<b, b.C0652b, Object> f56191k;
            public List<C0654p> l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public z0<C0654p, C0654p.b, Object> f56192x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public List<g> f56193y;

            public b() {
                List list = Collections.EMPTY_LIST;
                this.f56188g = list;
                this.f56190j = list;
                this.l = list;
                this.f56193y = list;
                this.f56181U = "";
                if (I.alwaysUseFieldBuilders) {
                    i();
                    g();
                    k();
                    h();
                    j();
                    l();
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final i buildPartial() {
                i iVar = new i(this);
                iVar.f56165b = "";
                iVar.f56166c = "";
                iVar.f56175y = "";
                iVar.f56163H = (byte) -1;
                if ((this.f56182a & 4) != 0) {
                    this.f56185d = this.f56185d.o();
                    this.f56182a &= -5;
                }
                iVar.f56167d = this.f56185d;
                int i10 = this.f56182a;
                int i11 = 0;
                if ((i10 & 8) != 0) {
                    ((AbstractC4882d) this.f56186e).f55848a = false;
                    this.f56182a = i10 & (-9);
                }
                iVar.f56168e = this.f56186e;
                int i12 = this.f56182a;
                if ((i12 & 16) != 0) {
                    ((AbstractC4882d) this.f56187f).f55848a = false;
                    this.f56182a = i12 & (-17);
                }
                iVar.f56169f = this.f56187f;
                z0<a, a.b, Object> z0Var = this.f56189h;
                if (z0Var == null) {
                    if ((this.f56182a & 32) != 0) {
                        this.f56188g = Collections.unmodifiableList(this.f56188g);
                        this.f56182a &= -33;
                    }
                    iVar.f56170g = this.f56188g;
                } else {
                    iVar.f56170g = z0Var.g();
                }
                z0<b, b.C0652b, Object> z0Var2 = this.f56191k;
                if (z0Var2 == null) {
                    if ((this.f56182a & 64) != 0) {
                        this.f56190j = Collections.unmodifiableList(this.f56190j);
                        this.f56182a &= -65;
                    }
                    iVar.f56171h = this.f56190j;
                } else {
                    iVar.f56171h = z0Var2.g();
                }
                z0<C0654p, C0654p.b, Object> z0Var3 = this.f56192x;
                if (z0Var3 == null) {
                    if ((this.f56182a & 128) != 0) {
                        this.l = Collections.unmodifiableList(this.l);
                        this.f56182a &= -129;
                    }
                    iVar.f56172j = this.l;
                } else {
                    iVar.f56172j = z0Var3.g();
                }
                z0<g, g.b, Object> z0Var4 = this.f56176H;
                if (z0Var4 == null) {
                    if ((this.f56182a & 256) != 0) {
                        this.f56193y = Collections.unmodifiableList(this.f56193y);
                        this.f56182a &= -257;
                    }
                    iVar.f56173k = this.f56193y;
                } else {
                    iVar.f56173k = z0Var4.g();
                }
                int i13 = this.f56182a;
                if (i13 != 0) {
                    if ((i13 & 1) != 0) {
                        iVar.f56165b = this.f56183b;
                        i11 = 1;
                    }
                    if ((i13 & 2) != 0) {
                        iVar.f56166c = this.f56184c;
                        i11 |= 2;
                    }
                    if ((i13 & 512) != 0) {
                        C0<j, j.b, Object> c10 = this.f56178M;
                        iVar.l = c10 == null ? this.f56177L : (j) c10.b();
                        i11 |= 4;
                    }
                    if ((i13 & 1024) != 0) {
                        C0<r, r.b, Object> c11 = this.f56180T;
                        iVar.f56174x = c11 == null ? this.f56179Q : (r) c11.b();
                        i11 |= 8;
                    }
                    if ((i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                        iVar.f56175y = this.f56181U;
                        i11 |= 16;
                    }
                    iVar.f56164a |= i11;
                }
                onBuilt();
                return iVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56182a = 0;
                this.f56183b = "";
                this.f56184c = "";
                this.f56185d = P.f55801c;
                this.f56182a = 0;
                this.f56186e = I.emptyIntList();
                this.f56187f = I.emptyIntList();
                z0<a, a.b, Object> z0Var = this.f56189h;
                if (z0Var == null) {
                    this.f56188g = Collections.EMPTY_LIST;
                } else {
                    this.f56188g = null;
                    z0Var.h();
                }
                this.f56182a &= -33;
                z0<b, b.C0652b, Object> z0Var2 = this.f56191k;
                if (z0Var2 == null) {
                    this.f56190j = Collections.EMPTY_LIST;
                } else {
                    this.f56190j = null;
                    z0Var2.h();
                }
                this.f56182a &= -65;
                z0<C0654p, C0654p.b, Object> z0Var3 = this.f56192x;
                if (z0Var3 == null) {
                    this.l = Collections.EMPTY_LIST;
                } else {
                    this.l = null;
                    z0Var3.h();
                }
                this.f56182a &= -129;
                z0<g, g.b, Object> z0Var4 = this.f56176H;
                if (z0Var4 == null) {
                    this.f56193y = Collections.EMPTY_LIST;
                } else {
                    this.f56193y = null;
                    z0Var4.h();
                }
                this.f56182a &= -257;
                this.f56177L = null;
                C0<j, j.b, Object> c10 = this.f56178M;
                if (c10 != null) {
                    c10.f55632a = null;
                    this.f56178M = null;
                }
                this.f56179Q = null;
                C0<r, r.b, Object> c11 = this.f56180T;
                if (c11 != null) {
                    c11.f55632a = null;
                    this.f56180T = null;
                }
                this.f56181U = "";
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                i iVarBuildPartial = buildPartial();
                if (iVarBuildPartial.isInitialized()) {
                    return iVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) iVarBuildPartial);
            }

            public final void c() {
                if ((this.f56182a & 32) == 0) {
                    this.f56188g = new ArrayList(this.f56188g);
                    this.f56182a |= 32;
                }
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final void e() {
                if ((this.f56182a & 8) == 0) {
                    this.f56186e = I.mutableCopy(this.f56186e);
                    this.f56182a |= 8;
                }
            }

            public final void f() {
                if ((this.f56182a & 16) == 0) {
                    this.f56187f = I.mutableCopy(this.f56187f);
                    this.f56182a |= 16;
                }
            }

            public final z0<b, b.C0652b, Object> g() {
                if (this.f56191k == null) {
                    this.f56191k = new z0<>(this.f56190j, (this.f56182a & 64) != 0, getParentForChildren(), isClean());
                    this.f56190j = null;
                }
                return this.f56191k;
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return i.f56161L;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55971a;
            }

            public final z0<g, g.b, Object> h() {
                if (this.f56176H == null) {
                    this.f56176H = new z0<>(this.f56193y, (this.f56182a & 256) != 0, getParentForChildren(), isClean());
                    this.f56193y = null;
                }
                return this.f56176H;
            }

            public final z0<a, a.b, Object> i() {
                if (this.f56189h == null) {
                    this.f56189h = new z0<>(this.f56188g, (this.f56182a & 32) != 0, getParentForChildren(), isClean());
                    this.f56188g = null;
                }
                return this.f56189h;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55972b;
                fVar.c(i.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                j jVar;
                int i10 = 0;
                while (true) {
                    z0<a, a.b, Object> z0Var = this.f56189h;
                    if (i10 < (z0Var == null ? this.f56188g.size() : z0Var.f56488b.size())) {
                        z0<a, a.b, Object> z0Var2 = this.f56189h;
                        if (!(z0Var2 == null ? this.f56188g.get(i10) : (a) z0Var2.m(i10, false)).isInitialized()) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 0;
                        while (true) {
                            z0<b, b.C0652b, Object> z0Var3 = this.f56191k;
                            if (i11 < (z0Var3 == null ? this.f56190j.size() : z0Var3.f56488b.size())) {
                                z0<b, b.C0652b, Object> z0Var4 = this.f56191k;
                                if (!(z0Var4 == null ? this.f56190j.get(i11) : (b) z0Var4.m(i11, false)).isInitialized()) {
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 0;
                                while (true) {
                                    z0<C0654p, C0654p.b, Object> z0Var5 = this.f56192x;
                                    if (i12 < (z0Var5 == null ? this.l.size() : z0Var5.f56488b.size())) {
                                        z0<C0654p, C0654p.b, Object> z0Var6 = this.f56192x;
                                        if (!(z0Var6 == null ? this.l.get(i12) : (C0654p) z0Var6.m(i12, false)).isInitialized()) {
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 0;
                                        while (true) {
                                            z0<g, g.b, Object> z0Var7 = this.f56176H;
                                            if (i13 >= (z0Var7 == null ? this.f56193y.size() : z0Var7.f56488b.size())) {
                                                if ((this.f56182a & 512) == 0) {
                                                    return true;
                                                }
                                                C0<j, j.b, Object> c10 = this.f56178M;
                                                if (c10 == null) {
                                                    jVar = this.f56177L;
                                                    if (jVar == null) {
                                                        jVar = j.f56194a0;
                                                    }
                                                } else {
                                                    jVar = (j) c10.e();
                                                }
                                                if (!jVar.isInitialized()) {
                                                    break;
                                                }
                                                return true;
                                            }
                                            z0<g, g.b, Object> z0Var8 = this.f56176H;
                                            if (!(z0Var8 == null ? this.f56193y.get(i13) : (g) z0Var8.m(i13, false)).isInitialized()) {
                                                break;
                                            }
                                            i13++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }

            public final C0<j, j.b, Object> j() {
                j jVar;
                C0<j, j.b, Object> c10 = this.f56178M;
                if (c10 == null) {
                    if (c10 == null) {
                        jVar = this.f56177L;
                        if (jVar == null) {
                            jVar = j.f56194a0;
                        }
                    } else {
                        jVar = (j) c10.e();
                    }
                    this.f56178M = new C0<>(jVar, getParentForChildren(), isClean());
                    this.f56177L = null;
                }
                return this.f56178M;
            }

            public final z0<C0654p, C0654p.b, Object> k() {
                if (this.f56192x == null) {
                    this.f56192x = new z0<>(this.l, (this.f56182a & 128) != 0, getParentForChildren(), isClean());
                    this.l = null;
                }
                return this.f56192x;
            }

            public final C0<r, r.b, Object> l() {
                r rVar;
                C0<r, r.b, Object> c10 = this.f56180T;
                if (c10 == null) {
                    if (c10 == null) {
                        rVar = this.f56179Q;
                        if (rVar == null) {
                            rVar = r.f56326c;
                        }
                    } else {
                        rVar = (r) c10.e();
                    }
                    this.f56180T = new C0<>(rVar, getParentForChildren(), isClean());
                    this.f56179Q = null;
                }
                return this.f56180T;
            }

            public final void m(i iVar) {
                r rVar;
                j jVar;
                if (iVar == i.f56161L) {
                    return;
                }
                if ((iVar.f56164a & 1) != 0) {
                    this.f56183b = iVar.f56165b;
                    this.f56182a |= 1;
                    onChanged();
                }
                if (iVar.e()) {
                    this.f56184c = iVar.f56166c;
                    this.f56182a |= 2;
                    onChanged();
                }
                if (!iVar.f56167d.isEmpty()) {
                    if (this.f56185d.isEmpty()) {
                        this.f56185d = iVar.f56167d;
                        this.f56182a &= -5;
                    } else {
                        if ((this.f56182a & 4) == 0) {
                            this.f56185d = new P(this.f56185d);
                            this.f56182a |= 4;
                        }
                        this.f56185d.addAll(iVar.f56167d);
                    }
                    onChanged();
                }
                if (!iVar.f56168e.isEmpty()) {
                    if (this.f56186e.isEmpty()) {
                        this.f56186e = iVar.f56168e;
                        this.f56182a &= -9;
                    } else {
                        e();
                        this.f56186e.addAll(iVar.f56168e);
                    }
                    onChanged();
                }
                if (!iVar.f56169f.isEmpty()) {
                    if (this.f56187f.isEmpty()) {
                        this.f56187f = iVar.f56169f;
                        this.f56182a &= -17;
                    } else {
                        f();
                        this.f56187f.addAll(iVar.f56169f);
                    }
                    onChanged();
                }
                if (this.f56189h == null) {
                    if (!iVar.f56170g.isEmpty()) {
                        if (this.f56188g.isEmpty()) {
                            this.f56188g = iVar.f56170g;
                            this.f56182a &= -33;
                        } else {
                            c();
                            this.f56188g.addAll(iVar.f56170g);
                        }
                        onChanged();
                    }
                } else if (!iVar.f56170g.isEmpty()) {
                    if (this.f56189h.f56488b.isEmpty()) {
                        this.f56189h.f56487a = null;
                        this.f56189h = null;
                        this.f56188g = iVar.f56170g;
                        this.f56182a &= -33;
                        this.f56189h = I.alwaysUseFieldBuilders ? i() : null;
                    } else {
                        this.f56189h.b(iVar.f56170g);
                    }
                }
                if (this.f56191k == null) {
                    if (!iVar.f56171h.isEmpty()) {
                        if (this.f56190j.isEmpty()) {
                            this.f56190j = iVar.f56171h;
                            this.f56182a &= -65;
                        } else {
                            if ((this.f56182a & 64) == 0) {
                                this.f56190j = new ArrayList(this.f56190j);
                                this.f56182a |= 64;
                            }
                            this.f56190j.addAll(iVar.f56171h);
                        }
                        onChanged();
                    }
                } else if (!iVar.f56171h.isEmpty()) {
                    if (this.f56191k.f56488b.isEmpty()) {
                        this.f56191k.f56487a = null;
                        this.f56191k = null;
                        this.f56190j = iVar.f56171h;
                        this.f56182a &= -65;
                        this.f56191k = I.alwaysUseFieldBuilders ? g() : null;
                    } else {
                        this.f56191k.b(iVar.f56171h);
                    }
                }
                if (this.f56192x == null) {
                    if (!iVar.f56172j.isEmpty()) {
                        if (this.l.isEmpty()) {
                            this.l = iVar.f56172j;
                            this.f56182a &= -129;
                        } else {
                            if ((this.f56182a & 128) == 0) {
                                this.l = new ArrayList(this.l);
                                this.f56182a |= 128;
                            }
                            this.l.addAll(iVar.f56172j);
                        }
                        onChanged();
                    }
                } else if (!iVar.f56172j.isEmpty()) {
                    if (this.f56192x.f56488b.isEmpty()) {
                        this.f56192x.f56487a = null;
                        this.f56192x = null;
                        this.l = iVar.f56172j;
                        this.f56182a &= -129;
                        this.f56192x = I.alwaysUseFieldBuilders ? k() : null;
                    } else {
                        this.f56192x.b(iVar.f56172j);
                    }
                }
                if (this.f56176H == null) {
                    if (!iVar.f56173k.isEmpty()) {
                        if (this.f56193y.isEmpty()) {
                            this.f56193y = iVar.f56173k;
                            this.f56182a &= -257;
                        } else {
                            if ((this.f56182a & 256) == 0) {
                                this.f56193y = new ArrayList(this.f56193y);
                                this.f56182a |= 256;
                            }
                            this.f56193y.addAll(iVar.f56173k);
                        }
                        onChanged();
                    }
                } else if (!iVar.f56173k.isEmpty()) {
                    if (this.f56176H.f56488b.isEmpty()) {
                        this.f56176H.f56487a = null;
                        this.f56176H = null;
                        this.f56193y = iVar.f56173k;
                        this.f56182a &= -257;
                        this.f56176H = I.alwaysUseFieldBuilders ? h() : null;
                    } else {
                        this.f56176H.b(iVar.f56173k);
                    }
                }
                if (iVar.hasOptions()) {
                    j jVarA = iVar.a();
                    C0<j, j.b, Object> c10 = this.f56178M;
                    if (c10 == null) {
                        int i10 = this.f56182a;
                        if ((i10 & 512) == 0 || (jVar = this.f56177L) == null || jVar == j.f56194a0) {
                            this.f56177L = jVarA;
                        } else {
                            this.f56182a = i10 | 512;
                            onChanged();
                            ((j.b) j().d()).m(jVarA);
                        }
                    } else {
                        c10.g(jVarA);
                    }
                    this.f56182a |= 512;
                    onChanged();
                }
                if (iVar.f()) {
                    r rVarC = iVar.c();
                    C0<r, r.b, Object> c11 = this.f56180T;
                    if (c11 == null) {
                        int i11 = this.f56182a;
                        if ((i11 & 1024) == 0 || (rVar = this.f56179Q) == null || rVar == r.f56326c) {
                            this.f56179Q = rVarC;
                        } else {
                            this.f56182a = i11 | 1024;
                            onChanged();
                            ((r.b) l().d()).c(rVarC);
                        }
                    } else {
                        c11.g(rVarC);
                    }
                    this.f56182a |= 1024;
                    onChanged();
                }
                if (iVar.g()) {
                    this.f56181U = iVar.f56175y;
                    this.f56182a |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    onChanged();
                }
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            switch (iF) {
                                case 0:
                                    break;
                                case 10:
                                    this.f56183b = abstractC4892i.m();
                                    this.f56182a |= 1;
                                    continue;
                                case 18:
                                    this.f56184c = abstractC4892i.m();
                                    this.f56182a |= 2;
                                    continue;
                                case 26:
                                    AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                    if ((this.f56182a & 4) == 0) {
                                        this.f56185d = new P(this.f56185d);
                                        this.f56182a |= 4;
                                    }
                                    this.f56185d.G(c0647hM);
                                    continue;
                                case 34:
                                    a aVar = (a) abstractC4892i.v(a.f55995H, c4919x);
                                    z0<a, a.b, Object> z0Var = this.f56189h;
                                    if (z0Var == null) {
                                        c();
                                        this.f56188g.add(aVar);
                                    } else {
                                        z0Var.f(aVar);
                                        continue;
                                    }
                                    break;
                                case 42:
                                    b bVar = (b) abstractC4892i.v(b.f56048j, c4919x);
                                    z0<b, b.C0652b, Object> z0Var2 = this.f56191k;
                                    if (z0Var2 == null) {
                                        if ((this.f56182a & 64) == 0) {
                                            this.f56190j = new ArrayList(this.f56190j);
                                            this.f56182a |= 64;
                                        }
                                        this.f56190j.add(bVar);
                                    } else {
                                        z0Var2.f(bVar);
                                        continue;
                                    }
                                    break;
                                case 50:
                                    C0654p c0654p = (C0654p) abstractC4892i.v(C0654p.f56304g, c4919x);
                                    z0<C0654p, C0654p.b, Object> z0Var3 = this.f56192x;
                                    if (z0Var3 == null) {
                                        if ((this.f56182a & 128) == 0) {
                                            this.l = new ArrayList(this.l);
                                            this.f56182a |= 128;
                                        }
                                        this.l.add(c0654p);
                                    } else {
                                        z0Var3.f(c0654p);
                                        continue;
                                    }
                                    break;
                                case 58:
                                    g gVar = (g) abstractC4892i.v(g.f56116L, c4919x);
                                    z0<g, g.b, Object> z0Var4 = this.f56176H;
                                    if (z0Var4 == null) {
                                        if ((this.f56182a & 256) == 0) {
                                            this.f56193y = new ArrayList(this.f56193y);
                                            this.f56182a |= 256;
                                        }
                                        this.f56193y.add(gVar);
                                    } else {
                                        z0Var4.f(gVar);
                                        continue;
                                    }
                                    break;
                                case 66:
                                    abstractC4892i.w(j().d(), c4919x);
                                    this.f56182a |= 512;
                                    continue;
                                case 74:
                                    abstractC4892i.w(l().d(), c4919x);
                                    this.f56182a |= 1024;
                                    continue;
                                case 80:
                                    int iT = abstractC4892i.t();
                                    e();
                                    ((J) this.f56186e).e(iT);
                                    continue;
                                case 82:
                                    int iK = abstractC4892i.k(abstractC4892i.x());
                                    e();
                                    while (abstractC4892i.e() > 0) {
                                        ((J) this.f56186e).e(abstractC4892i.t());
                                    }
                                    abstractC4892i.j(iK);
                                    continue;
                                case 88:
                                    int iT2 = abstractC4892i.t();
                                    f();
                                    ((J) this.f56187f).e(iT2);
                                    continue;
                                case 90:
                                    int iK2 = abstractC4892i.k(abstractC4892i.x());
                                    f();
                                    while (abstractC4892i.e() > 0) {
                                        ((J) this.f56187f).e(abstractC4892i.t());
                                    }
                                    abstractC4892i.j(iK2);
                                    continue;
                                case 98:
                                    this.f56181U = abstractC4892i.m();
                                    this.f56182a |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                    continue;
                                default:
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                        break;
                                    }
                                    break;
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return i.f56161L;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                i iVarBuildPartial = buildPartial();
                if (iVarBuildPartial.isInitialized()) {
                    return iVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) iVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof i) {
                    m((i) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof i) {
                    m((i) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        public i() {
            this.f56165b = "";
            this.f56166c = "";
            this.f56175y = "";
            this.f56165b = "";
            this.f56166c = "";
            List list = Collections.EMPTY_LIST;
            this.f56170g = list;
            this.f56171h = list;
            this.f56172j = list;
            this.f56173k = list;
            this.f56175y = "";
        }

        public final j a() {
            j jVar = this.l;
            return jVar == null ? j.f56194a0 : jVar;
        }

        public final String b() {
            Serializable serializable = this.f56166c;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56166c = strB;
            }
            return strB;
        }

        public final r c() {
            r rVar = this.f56174x;
            return rVar == null ? r.f56326c : rVar;
        }

        public final String d() {
            Serializable serializable = this.f56175y;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56175y = strB;
            }
            return strB;
        }

        public final boolean e() {
            return (this.f56164a & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof i)) {
                    return super.equals(obj);
                }
                i iVar = (i) obj;
                int i10 = this.f56164a;
                if (((i10 & 1) != 0) != ((iVar.f56164a & 1) != 0) || (((i10 & 1) != 0 && !getName().equals(iVar.getName())) || e() != iVar.e() || ((e() && !b().equals(iVar.b())) || !this.f56167d.equals(iVar.f56167d) || !this.f56168e.equals(iVar.f56168e) || !this.f56169f.equals(iVar.f56169f) || !this.f56170g.equals(iVar.f56170g) || !this.f56171h.equals(iVar.f56171h) || !this.f56172j.equals(iVar.f56172j) || !this.f56173k.equals(iVar.f56173k) || hasOptions() != iVar.hasOptions() || ((hasOptions() && !a().equals(iVar.a())) || f() != iVar.f() || ((f() && !c().equals(iVar.c())) || g() != iVar.g() || ((g() && !d().equals(iVar.d())) || !this.unknownFields.equals(iVar.unknownFields))))))) {
                    return false;
                }
            }
            return true;
        }

        public final boolean f() {
            return (this.f56164a & 8) != 0;
        }

        public final boolean g() {
            return (this.f56164a & 16) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56161L;
        }

        public final String getName() {
            Serializable serializable = this.f56165b;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56165b = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<i> getParserForType() {
            return f56162M;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f56164a & 1) != 0 ? I.computeStringSize(1, this.f56165b) : 0;
            if ((this.f56164a & 2) != 0) {
                iComputeStringSize += I.computeStringSize(2, this.f56166c);
            }
            int iComputeStringSizeNoTag = 0;
            for (int i11 = 0; i11 < this.f56167d.size(); i11++) {
                iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.f56167d.C(i11));
            }
            int size = this.f56167d.size() + iComputeStringSize + iComputeStringSizeNoTag;
            for (int i12 = 0; i12 < this.f56170g.size(); i12++) {
                size += AbstractC4896k.o(4, this.f56170g.get(i12));
            }
            for (int i13 = 0; i13 < this.f56171h.size(); i13++) {
                size += AbstractC4896k.o(5, this.f56171h.get(i13));
            }
            for (int i14 = 0; i14 < this.f56172j.size(); i14++) {
                size += AbstractC4896k.o(6, this.f56172j.get(i14));
            }
            for (int i15 = 0; i15 < this.f56173k.size(); i15++) {
                size += AbstractC4896k.o(7, this.f56173k.get(i15));
            }
            if ((this.f56164a & 4) != 0) {
                size += AbstractC4896k.o(8, a());
            }
            if ((this.f56164a & 8) != 0) {
                size += AbstractC4896k.o(9, c());
            }
            int iL = 0;
            for (int i16 = 0; i16 < this.f56168e.size(); i16++) {
                iL += AbstractC4896k.l(((J) this.f56168e).g(i16));
            }
            int size2 = this.f56168e.size() + size + iL;
            int iL2 = 0;
            for (int i17 = 0; i17 < this.f56169f.size(); i17++) {
                iL2 += AbstractC4896k.l(((J) this.f56169f).g(i17));
            }
            int size3 = this.f56169f.size() + size2 + iL2;
            if ((this.f56164a & 16) != 0) {
                size3 += I.computeStringSize(12, this.f56175y);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + size3;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56161L) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        public final boolean hasOptions() {
            return (this.f56164a & 4) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55971a.hashCode() + 779;
            if ((this.f56164a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (e()) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + b().hashCode();
            }
            if (this.f56167d.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + this.f56167d.hashCode();
            }
            if (this.f56168e.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 10, 53) + this.f56168e.hashCode();
            }
            if (this.f56169f.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 11, 53) + this.f56169f.hashCode();
            }
            if (this.f56170g.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 4, 53) + this.f56170g.hashCode();
            }
            if (this.f56171h.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 5, 53) + this.f56171h.hashCode();
            }
            if (this.f56172j.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 6, 53) + this.f56172j.hashCode();
            }
            if (this.f56173k.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 7, 53) + this.f56173k.hashCode();
            }
            if (hasOptions()) {
                iHashCode = H4.b.a(iHashCode, 37, 8, 53) + a().hashCode();
            }
            if (f()) {
                iHashCode = H4.b.a(iHashCode, 37, 9, 53) + c().hashCode();
            }
            if (g()) {
                iHashCode = H4.b.a(iHashCode, 37, 12, 53) + d().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55972b;
            fVar.c(i.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56163H;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56170g.size(); i10++) {
                if (!this.f56170g.get(i10).isInitialized()) {
                    this.f56163H = (byte) 0;
                    return false;
                }
            }
            for (int i11 = 0; i11 < this.f56171h.size(); i11++) {
                if (!this.f56171h.get(i11).isInitialized()) {
                    this.f56163H = (byte) 0;
                    return false;
                }
            }
            for (int i12 = 0; i12 < this.f56172j.size(); i12++) {
                if (!this.f56172j.get(i12).isInitialized()) {
                    this.f56163H = (byte) 0;
                    return false;
                }
            }
            for (int i13 = 0; i13 < this.f56173k.size(); i13++) {
                if (!this.f56173k.get(i13).isInitialized()) {
                    this.f56163H = (byte) 0;
                    return false;
                }
            }
            if (!hasOptions() || a().isInitialized()) {
                this.f56163H = (byte) 1;
                return true;
            }
            this.f56163H = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56161L.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new i();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.f56164a & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f56165b);
            }
            if ((this.f56164a & 2) != 0) {
                I.writeString(abstractC4896k, 2, this.f56166c);
            }
            for (int i10 = 0; i10 < this.f56167d.size(); i10++) {
                I.writeString(abstractC4896k, 3, this.f56167d.C(i10));
            }
            for (int i11 = 0; i11 < this.f56170g.size(); i11++) {
                abstractC4896k.J(4, this.f56170g.get(i11));
            }
            for (int i12 = 0; i12 < this.f56171h.size(); i12++) {
                abstractC4896k.J(5, this.f56171h.get(i12));
            }
            for (int i13 = 0; i13 < this.f56172j.size(); i13++) {
                abstractC4896k.J(6, this.f56172j.get(i13));
            }
            for (int i14 = 0; i14 < this.f56173k.size(); i14++) {
                abstractC4896k.J(7, this.f56173k.get(i14));
            }
            if ((this.f56164a & 4) != 0) {
                abstractC4896k.J(8, a());
            }
            if ((this.f56164a & 8) != 0) {
                abstractC4896k.J(9, c());
            }
            for (int i15 = 0; i15 < this.f56168e.size(); i15++) {
                abstractC4896k.H(10, ((J) this.f56168e).g(i15));
            }
            for (int i16 = 0; i16 < this.f56169f.size(); i16++) {
                abstractC4896k.H(11, ((J) this.f56169f).g(i16));
            }
            if ((this.f56164a & 16) != 0) {
                I.writeString(abstractC4896k, 12, this.f56175y);
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56161L;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56161L.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56183b = "";
            bVar.f56184c = "";
            bVar.f56185d = P.f55801c;
            bVar.f56186e = I.emptyIntList();
            bVar.f56187f = I.emptyIntList();
            List list = Collections.EMPTY_LIST;
            bVar.f56188g = list;
            bVar.f56190j = list;
            bVar.l = list;
            bVar.f56193y = list;
            bVar.f56181U = "";
            if (I.alwaysUseFieldBuilders) {
                bVar.i();
                bVar.g();
                bVar.k();
                bVar.h();
                bVar.j();
                bVar.l();
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends I.e<j> {

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public static final j f56194a0 = new j();

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        @Deprecated
        public static final a f56195b0 = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public boolean f56197L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public volatile Serializable f56198M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public volatile Serializable f56199Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public volatile Serializable f56200T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public volatile Serializable f56201U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public volatile Serializable f56202V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public volatile Serializable f56203W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public volatile Serializable f56204X;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f56207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Serializable f56208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile Serializable f56209d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f56213h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile Serializable f56214j;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f56210e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f56211f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f56212g = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f56215k = false;
        public boolean l = false;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f56216x = false;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f56217y = false;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f56196H = false;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public byte f56206Z = -1;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public List<s> f56205Y = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<j> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = j.f56194a0.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$j$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<j, b> {

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public boolean f56218H;

            /* JADX INFO: renamed from: Z, reason: collision with root package name */
            public z0<s, s.b, Object> f56228Z;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56229b;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f56232e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f56233f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f56234g;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public boolean f56237k;
            public boolean l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public boolean f56238x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public boolean f56239y;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Serializable f56230c = "";

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Serializable f56231d = "";

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f56235h = 1;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public Serializable f56236j = "";

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            public boolean f56219L = true;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            public Serializable f56220M = "";

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            public Serializable f56221Q = "";

            /* JADX INFO: renamed from: T, reason: collision with root package name */
            public Serializable f56222T = "";

            /* JADX INFO: renamed from: U, reason: collision with root package name */
            public Serializable f56223U = "";

            /* JADX INFO: renamed from: V, reason: collision with root package name */
            public Serializable f56224V = "";

            /* JADX INFO: renamed from: W, reason: collision with root package name */
            public Serializable f56225W = "";

            /* JADX INFO: renamed from: X, reason: collision with root package name */
            public Serializable f56226X = "";

            /* JADX INFO: renamed from: Y, reason: collision with root package name */
            public List<s> f56227Y = Collections.EMPTY_LIST;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                j jVarBuildPartial = buildPartial();
                if (jVarBuildPartial.isInitialized()) {
                    return jVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) jVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return j.f56194a0;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55993y;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55994z;
                fVar.c(j.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.f56228Z;
                    if (i10 >= (z0Var == null ? this.f56227Y.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.f56228Z;
                    if (!(z0Var2 == null ? this.f56227Y.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final j buildPartial() {
                j jVar = new j(this);
                jVar.f56208c = "";
                jVar.f56209d = "";
                int i10 = 0;
                jVar.f56210e = false;
                jVar.f56211f = false;
                jVar.f56212g = false;
                jVar.f56213h = 1;
                jVar.f56214j = "";
                jVar.f56215k = false;
                jVar.l = false;
                jVar.f56216x = false;
                jVar.f56217y = false;
                jVar.f56196H = false;
                jVar.f56197L = true;
                jVar.f56198M = "";
                jVar.f56199Q = "";
                jVar.f56200T = "";
                jVar.f56201U = "";
                jVar.f56202V = "";
                jVar.f56203W = "";
                jVar.f56204X = "";
                jVar.f56206Z = (byte) -1;
                z0<s, s.b, Object> z0Var = this.f56228Z;
                if (z0Var == null) {
                    if ((this.f56229b & 1048576) != 0) {
                        this.f56227Y = Collections.unmodifiableList(this.f56227Y);
                        this.f56229b &= -1048577;
                    }
                    jVar.f56205Y = this.f56227Y;
                } else {
                    jVar.f56205Y = z0Var.g();
                }
                int i11 = this.f56229b;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        jVar.f56208c = this.f56230c;
                        i10 = 1;
                    }
                    if ((i11 & 2) != 0) {
                        jVar.f56209d = this.f56231d;
                        i10 |= 2;
                    }
                    if ((i11 & 4) != 0) {
                        jVar.f56210e = this.f56232e;
                        i10 |= 4;
                    }
                    if ((i11 & 8) != 0) {
                        jVar.f56211f = this.f56233f;
                        i10 |= 8;
                    }
                    if ((i11 & 16) != 0) {
                        jVar.f56212g = this.f56234g;
                        i10 |= 16;
                    }
                    if ((i11 & 32) != 0) {
                        jVar.f56213h = this.f56235h;
                        i10 |= 32;
                    }
                    if ((i11 & 64) != 0) {
                        jVar.f56214j = this.f56236j;
                        i10 |= 64;
                    }
                    if ((i11 & 128) != 0) {
                        jVar.f56215k = this.f56237k;
                        i10 |= 128;
                    }
                    if ((i11 & 256) != 0) {
                        jVar.l = this.l;
                        i10 |= 256;
                    }
                    if ((i11 & 512) != 0) {
                        jVar.f56216x = this.f56238x;
                        i10 |= 512;
                    }
                    if ((i11 & 1024) != 0) {
                        jVar.f56217y = this.f56239y;
                        i10 |= 1024;
                    }
                    if ((i11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                        jVar.f56196H = this.f56218H;
                        i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    }
                    if ((i11 & 4096) != 0) {
                        jVar.f56197L = this.f56219L;
                        i10 |= 4096;
                    }
                    if ((i11 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                        jVar.f56198M = this.f56220M;
                        i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    if ((i11 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                        jVar.f56199Q = this.f56221Q;
                        i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    if ((i11 & 32768) != 0) {
                        jVar.f56200T = this.f56222T;
                        i10 |= 32768;
                    }
                    if ((i11 & com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        jVar.f56201U = this.f56223U;
                        i10 |= com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    if ((i11 & 131072) != 0) {
                        jVar.f56202V = this.f56224V;
                        i10 |= 131072;
                    }
                    if ((i11 & 262144) != 0) {
                        jVar.f56203W = this.f56225W;
                        i10 |= 262144;
                    }
                    if ((i11 & 524288) != 0) {
                        jVar.f56204X = this.f56226X;
                        i10 |= 524288;
                    }
                    jVar.f56207b |= i10;
                }
                onBuilt();
                return jVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56229b = 0;
                this.f56230c = "";
                this.f56231d = "";
                this.f56232e = false;
                this.f56233f = false;
                this.f56234g = false;
                this.f56235h = 1;
                this.f56236j = "";
                this.f56237k = false;
                this.l = false;
                this.f56238x = false;
                this.f56239y = false;
                this.f56218H = false;
                this.f56219L = true;
                this.f56220M = "";
                this.f56221Q = "";
                this.f56222T = "";
                this.f56223U = "";
                this.f56224V = "";
                this.f56225W = "";
                this.f56226X = "";
                z0<s, s.b, Object> z0Var = this.f56228Z;
                if (z0Var == null) {
                    this.f56227Y = Collections.EMPTY_LIST;
                } else {
                    this.f56227Y = null;
                    z0Var.h();
                }
                this.f56229b &= -1048577;
            }

            public final void m(j jVar) {
                if (jVar == j.f56194a0) {
                    return;
                }
                if ((jVar.f56207b & 1) != 0) {
                    this.f56230c = jVar.f56208c;
                    this.f56229b |= 1;
                    onChanged();
                }
                if (jVar.t()) {
                    this.f56231d = jVar.f56209d;
                    this.f56229b |= 2;
                    onChanged();
                }
                if (jVar.s()) {
                    this.f56232e = jVar.f56210e;
                    this.f56229b |= 4;
                    onChanged();
                }
                if (jVar.q()) {
                    this.f56233f = jVar.f56211f;
                    this.f56229b |= 8;
                    onChanged();
                }
                if (jVar.u()) {
                    this.f56234g = jVar.f56212g;
                    this.f56229b |= 16;
                    onChanged();
                }
                if (jVar.w()) {
                    c cVarA = c.a(jVar.f56213h);
                    if (cVarA == null) {
                        cVarA = c.SPEED;
                    }
                    cVarA.getClass();
                    this.f56229b |= 32;
                    this.f56235h = cVarA.getNumber();
                    onChanged();
                }
                if (jVar.p()) {
                    this.f56236j = jVar.f56214j;
                    this.f56229b |= 64;
                    onChanged();
                }
                if (jVar.m()) {
                    this.f56237k = jVar.f56215k;
                    this.f56229b |= 128;
                    onChanged();
                }
                if (jVar.r()) {
                    this.l = jVar.l;
                    this.f56229b |= 256;
                    onChanged();
                }
                if (jVar.B()) {
                    this.f56238x = jVar.f56216x;
                    this.f56229b |= 512;
                    onChanged();
                }
                if (jVar.y()) {
                    this.f56239y = jVar.f56217y;
                    this.f56229b |= 1024;
                    onChanged();
                }
                if (jVar.o()) {
                    this.f56218H = jVar.f56196H;
                    this.f56229b |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    onChanged();
                }
                if (jVar.l()) {
                    this.f56219L = jVar.f56197L;
                    this.f56229b |= 4096;
                    onChanged();
                }
                if (jVar.v()) {
                    this.f56220M = jVar.f56198M;
                    this.f56229b |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    onChanged();
                }
                if (jVar.n()) {
                    this.f56221Q = jVar.f56199Q;
                    this.f56229b |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    onChanged();
                }
                if (jVar.D()) {
                    this.f56222T = jVar.f56200T;
                    this.f56229b |= 32768;
                    onChanged();
                }
                if (jVar.x()) {
                    this.f56223U = jVar.f56201U;
                    this.f56229b |= com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    onChanged();
                }
                if (jVar.A()) {
                    this.f56224V = jVar.f56202V;
                    this.f56229b |= 131072;
                    onChanged();
                }
                if (jVar.z()) {
                    this.f56225W = jVar.f56203W;
                    this.f56229b |= 262144;
                    onChanged();
                }
                if (jVar.C()) {
                    this.f56226X = jVar.f56204X;
                    this.f56229b |= 524288;
                    onChanged();
                }
                if (this.f56228Z == null) {
                    if (!jVar.f56205Y.isEmpty()) {
                        if (this.f56227Y.isEmpty()) {
                            this.f56227Y = jVar.f56205Y;
                            this.f56229b &= -1048577;
                        } else {
                            if ((this.f56229b & 1048576) == 0) {
                                this.f56227Y = new ArrayList(this.f56227Y);
                                this.f56229b |= 1048576;
                            }
                            this.f56227Y.addAll(jVar.f56205Y);
                        }
                        onChanged();
                    }
                } else if (!jVar.f56205Y.isEmpty()) {
                    if (this.f56228Z.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.f56228Z.f56487a = null;
                        this.f56228Z = null;
                        List<s> list = jVar.f56205Y;
                        this.f56227Y = list;
                        this.f56229b = (-1048577) & this.f56229b;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56228Z = z0Var2;
                            this.f56227Y = null;
                            z0Var = z0Var2;
                        }
                        this.f56228Z = z0Var;
                    } else {
                        this.f56228Z.b(jVar.f56205Y);
                    }
                }
                g(jVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            switch (iF) {
                                case 0:
                                    break;
                                case 10:
                                    this.f56230c = abstractC4892i.m();
                                    this.f56229b |= 1;
                                    continue;
                                case 66:
                                    this.f56231d = abstractC4892i.m();
                                    this.f56229b |= 2;
                                    continue;
                                case 72:
                                    int iO = abstractC4892i.o();
                                    if (c.a(iO) == null) {
                                        mergeUnknownVarintField(9, iO);
                                    } else {
                                        this.f56235h = iO;
                                        this.f56229b |= 32;
                                        continue;
                                    }
                                    break;
                                case 80:
                                    this.f56232e = abstractC4892i.l();
                                    this.f56229b |= 4;
                                    continue;
                                case 90:
                                    this.f56236j = abstractC4892i.m();
                                    this.f56229b |= 64;
                                    continue;
                                case 128:
                                    this.f56237k = abstractC4892i.l();
                                    this.f56229b |= 128;
                                    continue;
                                case BR.explanation /* 136 */:
                                    this.l = abstractC4892i.l();
                                    this.f56229b |= 256;
                                    continue;
                                case 144:
                                    this.f56238x = abstractC4892i.l();
                                    this.f56229b |= 512;
                                    continue;
                                case BR.hasVariation /* 160 */:
                                    this.f56233f = abstractC4892i.l();
                                    this.f56229b |= 8;
                                    continue;
                                case BR.icon /* 184 */:
                                    this.f56218H = abstractC4892i.l();
                                    this.f56229b |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                    continue;
                                case BR.isDigitalMaster /* 216 */:
                                    this.f56234g = abstractC4892i.l();
                                    this.f56229b |= 16;
                                    continue;
                                case BR.isProfileEditMode /* 248 */:
                                    this.f56219L = abstractC4892i.l();
                                    this.f56229b |= 4096;
                                    continue;
                                case BR.menuItem /* 290 */:
                                    this.f56220M = abstractC4892i.m();
                                    this.f56229b |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                                    continue;
                                case BR.navTabsHeight /* 298 */:
                                    this.f56221Q = abstractC4892i.m();
                                    this.f56229b |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                    continue;
                                case BR.outlineResource /* 314 */:
                                    this.f56222T = abstractC4892i.m();
                                    this.f56229b |= 32768;
                                    continue;
                                case 322:
                                    this.f56223U = abstractC4892i.m();
                                    this.f56229b |= com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                    continue;
                                case 330:
                                    this.f56224V = abstractC4892i.m();
                                    this.f56229b |= 131072;
                                    continue;
                                case 336:
                                    this.f56239y = abstractC4892i.l();
                                    this.f56229b |= 1024;
                                    continue;
                                case 354:
                                    this.f56225W = abstractC4892i.m();
                                    this.f56229b |= 262144;
                                    continue;
                                case BR.reverseFollowState /* 362 */:
                                    this.f56226X = abstractC4892i.m();
                                    this.f56229b |= 524288;
                                    continue;
                                case 7994:
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.f56228Z;
                                    if (z0Var == null) {
                                        if ((this.f56229b & 1048576) == 0) {
                                            this.f56227Y = new ArrayList(this.f56227Y);
                                            this.f56229b |= 1048576;
                                        }
                                        this.f56227Y.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                        continue;
                                    }
                                    break;
                                default:
                                    if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                        break;
                                    }
                                    break;
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return j.f56194a0;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                j jVarBuildPartial = buildPartial();
                if (jVarBuildPartial.isInitialized()) {
                    return jVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) jVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof j) {
                    m((j) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof j) {
                    m((j) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$j$c */
        /* JADX INFO: compiled from: MusicApp */
        public enum c implements K.c {
            SPEED(1),
            CODE_SIZE(2),
            LITE_RUNTIME(3);

            public static final int CODE_SIZE_VALUE = 2;
            public static final int LITE_RUNTIME_VALUE = 3;
            public static final int SPEED_VALUE = 1;
            private final int value;
            private static final K.d<c> internalValueMap = new a();
            private static final c[] VALUES = values();

            /* JADX INFO: renamed from: com.google.protobuf.p$j$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a implements K.d<c> {
            }

            c(int i10) {
                this.value = i10;
            }

            public static c a(int i10) {
                if (i10 == 1) {
                    return SPEED;
                }
                if (i10 == 2) {
                    return CODE_SIZE;
                }
                if (i10 != 3) {
                    return null;
                }
                return LITE_RUNTIME;
            }

            @Override // com.google.protobuf.K.c
            public final int getNumber() {
                return this.value;
            }
        }

        public j() {
            this.f56208c = "";
            this.f56209d = "";
            this.f56213h = 1;
            this.f56214j = "";
            this.f56197L = true;
            this.f56198M = "";
            this.f56199Q = "";
            this.f56200T = "";
            this.f56201U = "";
            this.f56202V = "";
            this.f56203W = "";
            this.f56204X = "";
            this.f56208c = "";
            this.f56209d = "";
            this.f56213h = 1;
            this.f56214j = "";
            this.f56197L = true;
            this.f56198M = "";
            this.f56199Q = "";
            this.f56200T = "";
            this.f56201U = "";
            this.f56202V = "";
            this.f56203W = "";
            this.f56204X = "";
        }

        public final boolean A() {
            return (this.f56207b & 131072) != 0;
        }

        public final boolean B() {
            return (this.f56207b & 512) != 0;
        }

        public final boolean C() {
            return (this.f56207b & 524288) != 0;
        }

        public final boolean D() {
            return (this.f56207b & 32768) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56194a0) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        public final String b() {
            Serializable serializable = this.f56199Q;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56199Q = strB;
            }
            return strB;
        }

        public final String c() {
            Serializable serializable = this.f56214j;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56214j = strB;
            }
            return strB;
        }

        public final String d() {
            Serializable serializable = this.f56209d;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56209d = strB;
            }
            return strB;
        }

        public final String e() {
            Serializable serializable = this.f56208c;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56208c = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof j)) {
                    return super.equals(obj);
                }
                j jVar = (j) obj;
                int i10 = this.f56207b;
                if (((i10 & 1) != 0) != ((jVar.f56207b & 1) != 0) || (((i10 & 1) != 0 && !e().equals(jVar.e())) || t() != jVar.t() || ((t() && !d().equals(jVar.d())) || s() != jVar.s() || ((s() && this.f56210e != jVar.f56210e) || q() != jVar.q() || ((q() && this.f56211f != jVar.f56211f) || u() != jVar.u() || ((u() && this.f56212g != jVar.f56212g) || w() != jVar.w() || ((w() && this.f56213h != jVar.f56213h) || p() != jVar.p() || ((p() && !c().equals(jVar.c())) || m() != jVar.m() || ((m() && this.f56215k != jVar.f56215k) || r() != jVar.r() || ((r() && this.l != jVar.l) || B() != jVar.B() || ((B() && this.f56216x != jVar.f56216x) || y() != jVar.y() || ((y() && this.f56217y != jVar.f56217y) || o() != jVar.o() || ((o() && this.f56196H != jVar.f56196H) || l() != jVar.l() || ((l() && this.f56197L != jVar.f56197L) || v() != jVar.v() || ((v() && !f().equals(jVar.f())) || n() != jVar.n() || ((n() && !b().equals(jVar.b())) || D() != jVar.D() || ((D() && !k().equals(jVar.k())) || x() != jVar.x() || ((x() && !g().equals(jVar.g())) || A() != jVar.A() || ((A() && !i().equals(jVar.i())) || z() != jVar.z() || ((z() && !h().equals(jVar.h())) || C() != jVar.C() || ((C() && !j().equals(jVar.j())) || !this.f56205Y.equals(jVar.f56205Y) || !this.unknownFields.equals(jVar.unknownFields) || !this.f55707a.g().equals(jVar.f55707a.g())))))))))))))))))))))) {
                    return false;
                }
            }
            return true;
        }

        public final String f() {
            Serializable serializable = this.f56198M;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56198M = strB;
            }
            return strB;
        }

        public final String g() {
            Serializable serializable = this.f56201U;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56201U = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56194a0;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<j> getParserForType() {
            return f56195b0;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f56207b & 1) != 0 ? I.computeStringSize(1, this.f56208c) : 0;
            if ((this.f56207b & 2) != 0) {
                iComputeStringSize += I.computeStringSize(8, this.f56209d);
            }
            if ((this.f56207b & 32) != 0) {
                iComputeStringSize += AbstractC4896k.f(9, this.f56213h);
            }
            if ((this.f56207b & 4) != 0) {
                iComputeStringSize += AbstractC4896k.b(10);
            }
            if ((this.f56207b & 64) != 0) {
                iComputeStringSize += I.computeStringSize(11, this.f56214j);
            }
            if ((this.f56207b & 128) != 0) {
                iComputeStringSize += AbstractC4896k.b(16);
            }
            if ((this.f56207b & 256) != 0) {
                iComputeStringSize += AbstractC4896k.b(17);
            }
            if ((this.f56207b & 512) != 0) {
                iComputeStringSize += AbstractC4896k.b(18);
            }
            if ((this.f56207b & 8) != 0) {
                iComputeStringSize += AbstractC4896k.b(20);
            }
            if ((this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                iComputeStringSize += AbstractC4896k.b(23);
            }
            if ((this.f56207b & 16) != 0) {
                iComputeStringSize += AbstractC4896k.b(27);
            }
            if ((this.f56207b & 4096) != 0) {
                iComputeStringSize += AbstractC4896k.b(31);
            }
            if ((this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                iComputeStringSize += I.computeStringSize(36, this.f56198M);
            }
            if ((this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                iComputeStringSize += I.computeStringSize(37, this.f56199Q);
            }
            if ((this.f56207b & 32768) != 0) {
                iComputeStringSize += I.computeStringSize(39, this.f56200T);
            }
            if ((this.f56207b & com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                iComputeStringSize += I.computeStringSize(40, this.f56201U);
            }
            if ((this.f56207b & 131072) != 0) {
                iComputeStringSize += I.computeStringSize(41, this.f56202V);
            }
            if ((this.f56207b & 1024) != 0) {
                iComputeStringSize += AbstractC4896k.b(42);
            }
            if ((this.f56207b & 262144) != 0) {
                iComputeStringSize += I.computeStringSize(44, this.f56203W);
            }
            if ((this.f56207b & 524288) != 0) {
                iComputeStringSize += I.computeStringSize(45, this.f56204X);
            }
            for (int i11 = 0; i11 < this.f56205Y.size(); i11++) {
                iComputeStringSize += AbstractC4896k.o(999, this.f56205Y.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        public final String h() {
            Serializable serializable = this.f56203W;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56203W = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55993y.hashCode() + 779;
            if ((this.f56207b & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + e().hashCode();
            }
            if (t()) {
                iHashCode = H4.b.a(iHashCode, 37, 8, 53) + d().hashCode();
            }
            if (s()) {
                iHashCode = H4.b.a(iHashCode, 37, 10, 53) + K.b(this.f56210e);
            }
            if (q()) {
                iHashCode = H4.b.a(iHashCode, 37, 20, 53) + K.b(this.f56211f);
            }
            if (u()) {
                iHashCode = H4.b.a(iHashCode, 37, 27, 53) + K.b(this.f56212g);
            }
            if (w()) {
                iHashCode = H4.b.a(iHashCode, 37, 9, 53) + this.f56213h;
            }
            if (p()) {
                iHashCode = H4.b.a(iHashCode, 37, 11, 53) + c().hashCode();
            }
            if (m()) {
                iHashCode = H4.b.a(iHashCode, 37, 16, 53) + K.b(this.f56215k);
            }
            if (r()) {
                iHashCode = H4.b.a(iHashCode, 37, 17, 53) + K.b(this.l);
            }
            if (B()) {
                iHashCode = H4.b.a(iHashCode, 37, 18, 53) + K.b(this.f56216x);
            }
            if (y()) {
                iHashCode = H4.b.a(iHashCode, 37, 42, 53) + K.b(this.f56217y);
            }
            if (o()) {
                iHashCode = H4.b.a(iHashCode, 37, 23, 53) + K.b(this.f56196H);
            }
            if (l()) {
                iHashCode = H4.b.a(iHashCode, 37, 31, 53) + K.b(this.f56197L);
            }
            if (v()) {
                iHashCode = H4.b.a(iHashCode, 37, 36, 53) + f().hashCode();
            }
            if (n()) {
                iHashCode = H4.b.a(iHashCode, 37, 37, 53) + b().hashCode();
            }
            if (D()) {
                iHashCode = H4.b.a(iHashCode, 37, 39, 53) + k().hashCode();
            }
            if (x()) {
                iHashCode = H4.b.a(iHashCode, 37, 40, 53) + g().hashCode();
            }
            if (A()) {
                iHashCode = H4.b.a(iHashCode, 37, 41, 53) + i().hashCode();
            }
            if (z()) {
                iHashCode = H4.b.a(iHashCode, 37, 44, 53) + h().hashCode();
            }
            if (C()) {
                iHashCode = H4.b.a(iHashCode, 37, 45, 53) + j().hashCode();
            }
            if (this.f56205Y.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56205Y.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public final String i() {
            Serializable serializable = this.f56202V;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56202V = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55994z;
            fVar.c(j.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56206Z;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56205Y.size(); i10++) {
                if (!this.f56205Y.get(i10).isInitialized()) {
                    this.f56206Z = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.f56206Z = (byte) 1;
                return true;
            }
            this.f56206Z = (byte) 0;
            return false;
        }

        public final String j() {
            Serializable serializable = this.f56204X;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56204X = strB;
            }
            return strB;
        }

        public final String k() {
            Serializable serializable = this.f56200T;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56200T = strB;
            }
            return strB;
        }

        public final boolean l() {
            return (this.f56207b & 4096) != 0;
        }

        public final boolean m() {
            return (this.f56207b & 128) != 0;
        }

        public final boolean n() {
            return (this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56194a0.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new j();
        }

        public final boolean o() {
            return (this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        public final boolean p() {
            return (this.f56207b & 64) != 0;
        }

        @Deprecated
        public final boolean q() {
            return (this.f56207b & 8) != 0;
        }

        public final boolean r() {
            return (this.f56207b & 256) != 0;
        }

        public final boolean s() {
            return (this.f56207b & 4) != 0;
        }

        public final boolean t() {
            return (this.f56207b & 2) != 0;
        }

        public final boolean u() {
            return (this.f56207b & 16) != 0;
        }

        public final boolean v() {
            return (this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        public final boolean w() {
            return (this.f56207b & 32) != 0;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            if ((this.f56207b & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f56208c);
            }
            if ((this.f56207b & 2) != 0) {
                I.writeString(abstractC4896k, 8, this.f56209d);
            }
            if ((this.f56207b & 32) != 0) {
                abstractC4896k.H(9, this.f56213h);
            }
            if ((this.f56207b & 4) != 0) {
                abstractC4896k.x(10, this.f56210e);
            }
            if ((this.f56207b & 64) != 0) {
                I.writeString(abstractC4896k, 11, this.f56214j);
            }
            if ((this.f56207b & 128) != 0) {
                abstractC4896k.x(16, this.f56215k);
            }
            if ((this.f56207b & 256) != 0) {
                abstractC4896k.x(17, this.l);
            }
            if ((this.f56207b & 512) != 0) {
                abstractC4896k.x(18, this.f56216x);
            }
            if ((this.f56207b & 8) != 0) {
                abstractC4896k.x(20, this.f56211f);
            }
            if ((this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                abstractC4896k.x(23, this.f56196H);
            }
            if ((this.f56207b & 16) != 0) {
                abstractC4896k.x(27, this.f56212g);
            }
            if ((this.f56207b & 4096) != 0) {
                abstractC4896k.x(31, this.f56197L);
            }
            if ((this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                I.writeString(abstractC4896k, 36, this.f56198M);
            }
            if ((this.f56207b & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                I.writeString(abstractC4896k, 37, this.f56199Q);
            }
            if ((this.f56207b & 32768) != 0) {
                I.writeString(abstractC4896k, 39, this.f56200T);
            }
            if ((this.f56207b & com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                I.writeString(abstractC4896k, 40, this.f56201U);
            }
            if ((this.f56207b & 131072) != 0) {
                I.writeString(abstractC4896k, 41, this.f56202V);
            }
            if ((this.f56207b & 1024) != 0) {
                abstractC4896k.x(42, this.f56217y);
            }
            if ((this.f56207b & 262144) != 0) {
                I.writeString(abstractC4896k, 44, this.f56203W);
            }
            if ((this.f56207b & 524288) != 0) {
                I.writeString(abstractC4896k, 45, this.f56204X);
            }
            for (int i10 = 0; i10 < this.f56205Y.size(); i10++) {
                abstractC4896k.J(999, this.f56205Y.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        public final boolean x() {
            return (this.f56207b & com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        public final boolean y() {
            return (this.f56207b & 1024) != 0;
        }

        public final boolean z() {
            return (this.f56207b & 262144) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56194a0;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56194a0.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56230c = "";
            bVar.f56231d = "";
            bVar.f56235h = 1;
            bVar.f56236j = "";
            bVar.f56219L = true;
            bVar.f56220M = "";
            bVar.f56221Q = "";
            bVar.f56222T = "";
            bVar.f56223U = "";
            bVar.f56224V = "";
            bVar.f56225W = "";
            bVar.f56226X = "";
            bVar.f56227Y = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends I.e<k> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final k f56240j = new k();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Deprecated
        public static final a f56241k = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f56242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f56243c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f56244d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f56245e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f56246f = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f56248h = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<s> f56247g = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<k> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = k.f56240j.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$k$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<k, b> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56249b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f56250c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f56251d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f56252e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f56253f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public List<s> f56254g = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public z0<s, s.b, Object> f56255h;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                k kVarBuildPartial = buildPartial();
                if (kVarBuildPartial.isInitialized()) {
                    return kVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) kVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return k.f56240j;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55949A;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55950B;
                fVar.c(k.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.f56255h;
                    if (i10 >= (z0Var == null ? this.f56254g.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.f56255h;
                    if (!(z0Var2 == null ? this.f56254g.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final k buildPartial() {
                k kVar = new k(this);
                int i10 = 0;
                kVar.f56243c = false;
                kVar.f56244d = false;
                kVar.f56245e = false;
                kVar.f56246f = false;
                kVar.f56248h = (byte) -1;
                z0<s, s.b, Object> z0Var = this.f56255h;
                if (z0Var == null) {
                    if ((this.f56249b & 16) != 0) {
                        this.f56254g = Collections.unmodifiableList(this.f56254g);
                        this.f56249b &= -17;
                    }
                    kVar.f56247g = this.f56254g;
                } else {
                    kVar.f56247g = z0Var.g();
                }
                int i11 = this.f56249b;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        kVar.f56243c = this.f56250c;
                        i10 = 1;
                    }
                    if ((i11 & 2) != 0) {
                        kVar.f56244d = this.f56251d;
                        i10 |= 2;
                    }
                    if ((i11 & 4) != 0) {
                        kVar.f56245e = this.f56252e;
                        i10 |= 4;
                    }
                    if ((i11 & 8) != 0) {
                        kVar.f56246f = this.f56253f;
                        i10 |= 8;
                    }
                    kVar.f56242b = i10 | kVar.f56242b;
                }
                onBuilt();
                return kVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56249b = 0;
                this.f56250c = false;
                this.f56251d = false;
                this.f56252e = false;
                this.f56253f = false;
                z0<s, s.b, Object> z0Var = this.f56255h;
                if (z0Var == null) {
                    this.f56254g = Collections.EMPTY_LIST;
                } else {
                    this.f56254g = null;
                    z0Var.h();
                }
                this.f56249b &= -17;
            }

            public final void m(k kVar) {
                if (kVar == k.f56240j) {
                    return;
                }
                if ((kVar.f56242b & 1) != 0) {
                    this.f56250c = kVar.f56243c;
                    this.f56249b |= 1;
                    onChanged();
                }
                if (kVar.d()) {
                    this.f56251d = kVar.f56244d;
                    this.f56249b |= 2;
                    onChanged();
                }
                if (kVar.b()) {
                    this.f56252e = kVar.f56245e;
                    this.f56249b |= 4;
                    onChanged();
                }
                if (kVar.c()) {
                    this.f56253f = kVar.f56246f;
                    this.f56249b |= 8;
                    onChanged();
                }
                if (this.f56255h == null) {
                    if (!kVar.f56247g.isEmpty()) {
                        if (this.f56254g.isEmpty()) {
                            this.f56254g = kVar.f56247g;
                            this.f56249b &= -17;
                        } else {
                            if ((this.f56249b & 16) == 0) {
                                this.f56254g = new ArrayList(this.f56254g);
                                this.f56249b |= 16;
                            }
                            this.f56254g.addAll(kVar.f56247g);
                        }
                        onChanged();
                    }
                } else if (!kVar.f56247g.isEmpty()) {
                    if (this.f56255h.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.f56255h.f56487a = null;
                        this.f56255h = null;
                        List<s> list = kVar.f56247g;
                        this.f56254g = list;
                        this.f56249b &= -17;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56255h = z0Var2;
                            this.f56254g = null;
                            z0Var = z0Var2;
                        }
                        this.f56255h = z0Var;
                    } else {
                        this.f56255h.b(kVar.f56247g);
                    }
                }
                g(kVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 8) {
                                    this.f56250c = abstractC4892i.l();
                                    this.f56249b |= 1;
                                } else if (iF == 16) {
                                    this.f56251d = abstractC4892i.l();
                                    this.f56249b |= 2;
                                } else if (iF == 24) {
                                    this.f56252e = abstractC4892i.l();
                                    this.f56249b |= 4;
                                } else if (iF == 56) {
                                    this.f56253f = abstractC4892i.l();
                                    this.f56249b |= 8;
                                } else if (iF == 7994) {
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.f56255h;
                                    if (z0Var == null) {
                                        if ((this.f56249b & 16) == 0) {
                                            this.f56254g = new ArrayList(this.f56254g);
                                            this.f56249b |= 16;
                                        }
                                        this.f56254g.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                    }
                                } else if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return k.f56240j;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                k kVarBuildPartial = buildPartial();
                if (kVarBuildPartial.isInitialized()) {
                    return kVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) kVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof k) {
                    m((k) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof k) {
                    m((k) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        public final boolean b() {
            return (this.f56242b & 4) != 0;
        }

        public final boolean c() {
            return (this.f56242b & 8) != 0;
        }

        public final boolean d() {
            return (this.f56242b & 2) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56240j) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof k)) {
                    return super.equals(obj);
                }
                k kVar = (k) obj;
                int i10 = this.f56242b;
                if (((i10 & 1) != 0) != ((kVar.f56242b & 1) != 0) || (((i10 & 1) != 0 && this.f56243c != kVar.f56243c) || d() != kVar.d() || ((d() && this.f56244d != kVar.f56244d) || b() != kVar.b() || ((b() && this.f56245e != kVar.f56245e) || c() != kVar.c() || ((c() && this.f56246f != kVar.f56246f) || !this.f56247g.equals(kVar.f56247g) || !this.unknownFields.equals(kVar.unknownFields) || !this.f55707a.g().equals(kVar.f55707a.g())))))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56240j;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<k> getParserForType() {
            return f56241k;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f56242b & 1) != 0 ? AbstractC4896k.b(1) : 0;
            if ((this.f56242b & 2) != 0) {
                iB += AbstractC4896k.b(2);
            }
            if ((this.f56242b & 4) != 0) {
                iB += AbstractC4896k.b(3);
            }
            if ((this.f56242b & 8) != 0) {
                iB += AbstractC4896k.b(7);
            }
            for (int i11 = 0; i11 < this.f56247g.size(); i11++) {
                iB += AbstractC4896k.o(999, this.f56247g.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iB;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55949A.hashCode() + 779;
            if ((this.f56242b & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + K.b(this.f56243c);
            }
            if (d()) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + K.b(this.f56244d);
            }
            if (b()) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + K.b(this.f56245e);
            }
            if (c()) {
                iHashCode = H4.b.a(iHashCode, 37, 7, 53) + K.b(this.f56246f);
            }
            if (this.f56247g.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56247g.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55950B;
            fVar.c(k.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56248h;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56247g.size(); i10++) {
                if (!this.f56247g.get(i10).isInitialized()) {
                    this.f56248h = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.f56248h = (byte) 1;
                return true;
            }
            this.f56248h = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56240j.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new k();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            if ((this.f56242b & 1) != 0) {
                abstractC4896k.x(1, this.f56243c);
            }
            if ((this.f56242b & 2) != 0) {
                abstractC4896k.x(2, this.f56244d);
            }
            if ((this.f56242b & 4) != 0) {
                abstractC4896k.x(3, this.f56245e);
            }
            if ((this.f56242b & 8) != 0) {
                abstractC4896k.x(7, this.f56246f);
            }
            for (int i10 = 0; i10 < this.f56247g.size(); i10++) {
                abstractC4896k.J(999, this.f56247g.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56240j;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56240j.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56254g = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final l f56256j = new l();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Deprecated
        public static final a f56257k = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Serializable f56259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Serializable f56260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile Serializable f56261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public m f56262e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f56263f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f56264g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f56265h = -1;

        /* JADX INFO: renamed from: com.google.protobuf.p$l$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<l> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = l.f56256j.toBuilder();
                try {
                    builder.f(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$l$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56266a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Serializable f56267b = "";

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Serializable f56268c = "";

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Serializable f56269d = "";

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public m f56270e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public C0<m, m.b, Object> f56271f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f56272g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public boolean f56273h;

            public b() {
                if (I.alwaysUseFieldBuilders) {
                    c();
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final l buildPartial() {
                l lVar = new l(this);
                lVar.f56259b = "";
                lVar.f56260c = "";
                lVar.f56261d = "";
                int i10 = 0;
                lVar.f56263f = false;
                lVar.f56264g = false;
                lVar.f56265h = (byte) -1;
                int i11 = this.f56266a;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        lVar.f56259b = this.f56267b;
                        i10 = 1;
                    }
                    if ((i11 & 2) != 0) {
                        lVar.f56260c = this.f56268c;
                        i10 |= 2;
                    }
                    if ((i11 & 4) != 0) {
                        lVar.f56261d = this.f56269d;
                        i10 |= 4;
                    }
                    if ((i11 & 8) != 0) {
                        C0<m, m.b, Object> c10 = this.f56271f;
                        lVar.f56262e = c10 == null ? this.f56270e : (m) c10.b();
                        i10 |= 8;
                    }
                    if ((i11 & 16) != 0) {
                        lVar.f56263f = this.f56272g;
                        i10 |= 16;
                    }
                    if ((i11 & 32) != 0) {
                        lVar.f56264g = this.f56273h;
                        i10 |= 32;
                    }
                    lVar.f56258a = i10 | lVar.f56258a;
                }
                onBuilt();
                return lVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56266a = 0;
                this.f56267b = "";
                this.f56268c = "";
                this.f56269d = "";
                this.f56270e = null;
                C0<m, m.b, Object> c10 = this.f56271f;
                if (c10 != null) {
                    c10.f55632a = null;
                    this.f56271f = null;
                }
                this.f56272g = false;
                this.f56273h = false;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                l lVarBuildPartial = buildPartial();
                if (lVarBuildPartial.isInitialized()) {
                    return lVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) lVarBuildPartial);
            }

            public final C0<m, m.b, Object> c() {
                m mVar;
                C0<m, m.b, Object> c10 = this.f56271f;
                if (c10 == null) {
                    if (c10 == null) {
                        mVar = this.f56270e;
                        if (mVar == null) {
                            mVar = m.f56274g;
                        }
                    } else {
                        mVar = (m) c10.e();
                    }
                    this.f56271f = new C0<>(mVar, getParentForChildren(), isClean());
                    this.f56270e = null;
                }
                return this.f56271f;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final void e(l lVar) {
                m mVar;
                if (lVar == l.f56256j) {
                    return;
                }
                if ((lVar.f56258a & 1) != 0) {
                    this.f56267b = lVar.f56259b;
                    this.f56266a |= 1;
                    onChanged();
                }
                if (lVar.e()) {
                    this.f56268c = lVar.f56260c;
                    this.f56266a |= 2;
                    onChanged();
                }
                if (lVar.f()) {
                    this.f56269d = lVar.f56261d;
                    this.f56266a |= 4;
                    onChanged();
                }
                if (lVar.hasOptions()) {
                    m mVarB = lVar.b();
                    C0<m, m.b, Object> c10 = this.f56271f;
                    if (c10 == null) {
                        int i10 = this.f56266a;
                        if ((i10 & 8) == 0 || (mVar = this.f56270e) == null || mVar == m.f56274g) {
                            this.f56270e = mVarB;
                        } else {
                            this.f56266a = i10 | 8;
                            onChanged();
                            ((m.b) c().d()).m(mVarB);
                        }
                    } else {
                        c10.g(mVarB);
                    }
                    this.f56266a |= 8;
                    onChanged();
                }
                if (lVar.d()) {
                    this.f56272g = lVar.f56263f;
                    this.f56266a |= 16;
                    onChanged();
                }
                if (lVar.g()) {
                    this.f56273h = lVar.f56264g;
                    this.f56266a |= 32;
                    onChanged();
                }
                onChanged();
            }

            public final void f(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    this.f56267b = abstractC4892i.m();
                                    this.f56266a |= 1;
                                } else if (iF == 18) {
                                    this.f56268c = abstractC4892i.m();
                                    this.f56266a |= 2;
                                } else if (iF == 26) {
                                    this.f56269d = abstractC4892i.m();
                                    this.f56266a |= 4;
                                } else if (iF == 34) {
                                    abstractC4892i.w(c().d(), c4919x);
                                    this.f56266a |= 8;
                                } else if (iF == 40) {
                                    this.f56272g = abstractC4892i.l();
                                    this.f56266a |= 16;
                                } else if (iF == 48) {
                                    this.f56273h = abstractC4892i.l();
                                    this.f56266a |= 32;
                                } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return l.f56256j;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.w;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55992x;
                fVar.c(l.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                m mVar;
                if ((this.f56266a & 8) == 0) {
                    return true;
                }
                C0<m, m.b, Object> c10 = this.f56271f;
                if (c10 == null) {
                    mVar = this.f56270e;
                    if (mVar == null) {
                        mVar = m.f56274g;
                    }
                } else {
                    mVar = (m) c10.e();
                }
                return mVar.isInitialized();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return l.f56256j;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                l lVarBuildPartial = buildPartial();
                if (lVarBuildPartial.isInitialized()) {
                    return lVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) lVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof l) {
                    e((l) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof l) {
                    e((l) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        public l() {
            this.f56259b = "";
            this.f56260c = "";
            this.f56261d = "";
            this.f56259b = "";
            this.f56260c = "";
            this.f56261d = "";
        }

        public final String a() {
            Serializable serializable = this.f56260c;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56260c = strB;
            }
            return strB;
        }

        public final m b() {
            m mVar = this.f56262e;
            return mVar == null ? m.f56274g : mVar;
        }

        public final String c() {
            Serializable serializable = this.f56261d;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56261d = strB;
            }
            return strB;
        }

        public final boolean d() {
            return (this.f56258a & 16) != 0;
        }

        public final boolean e() {
            return (this.f56258a & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof l)) {
                    return super.equals(obj);
                }
                l lVar = (l) obj;
                int i10 = this.f56258a;
                if (((i10 & 1) != 0) != ((lVar.f56258a & 1) != 0) || (((i10 & 1) != 0 && !getName().equals(lVar.getName())) || e() != lVar.e() || ((e() && !a().equals(lVar.a())) || f() != lVar.f() || ((f() && !c().equals(lVar.c())) || hasOptions() != lVar.hasOptions() || ((hasOptions() && !b().equals(lVar.b())) || d() != lVar.d() || ((d() && this.f56263f != lVar.f56263f) || g() != lVar.g() || ((g() && this.f56264g != lVar.f56264g) || !this.unknownFields.equals(lVar.unknownFields)))))))) {
                    return false;
                }
            }
            return true;
        }

        public final boolean f() {
            return (this.f56258a & 4) != 0;
        }

        public final boolean g() {
            return (this.f56258a & 32) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56256j;
        }

        public final String getName() {
            Serializable serializable = this.f56259b;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56259b = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<l> getParserForType() {
            return f56257k;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f56258a & 1) != 0 ? I.computeStringSize(1, this.f56259b) : 0;
            if ((this.f56258a & 2) != 0) {
                iComputeStringSize += I.computeStringSize(2, this.f56260c);
            }
            if ((this.f56258a & 4) != 0) {
                iComputeStringSize += I.computeStringSize(3, this.f56261d);
            }
            if ((this.f56258a & 8) != 0) {
                iComputeStringSize += AbstractC4896k.o(4, b());
            }
            if ((this.f56258a & 16) != 0) {
                iComputeStringSize += AbstractC4896k.b(5);
            }
            if ((this.f56258a & 32) != 0) {
                iComputeStringSize += AbstractC4896k.b(6);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56256j) {
                return new b();
            }
            b bVar = new b();
            bVar.e(this);
            return bVar;
        }

        public final boolean hasOptions() {
            return (this.f56258a & 8) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.w.hashCode() + 779;
            if ((this.f56258a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (e()) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + a().hashCode();
            }
            if (f()) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + c().hashCode();
            }
            if (hasOptions()) {
                iHashCode = H4.b.a(iHashCode, 37, 4, 53) + b().hashCode();
            }
            if (d()) {
                iHashCode = H4.b.a(iHashCode, 37, 5, 53) + K.b(this.f56263f);
            }
            if (g()) {
                iHashCode = H4.b.a(iHashCode, 37, 6, 53) + K.b(this.f56264g);
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55992x;
            fVar.c(l.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56265h;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!hasOptions() || b().isInitialized()) {
                this.f56265h = (byte) 1;
                return true;
            }
            this.f56265h = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56256j.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new l();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.f56258a & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f56259b);
            }
            if ((this.f56258a & 2) != 0) {
                I.writeString(abstractC4896k, 2, this.f56260c);
            }
            if ((this.f56258a & 4) != 0) {
                I.writeString(abstractC4896k, 3, this.f56261d);
            }
            if ((this.f56258a & 8) != 0) {
                abstractC4896k.J(4, b());
            }
            if ((this.f56258a & 16) != 0) {
                abstractC4896k.x(5, this.f56263f);
            }
            if ((this.f56258a & 32) != 0) {
                abstractC4896k.x(6, this.f56264g);
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56256j;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56256j.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56267b = "";
            bVar.f56268c = "";
            bVar.f56269d = "";
            if (I.alwaysUseFieldBuilders) {
                bVar.c();
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends I.e<m> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final m f56274g = new m();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Deprecated
        public static final a f56275h = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f56276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f56277c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f56280f = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f56278d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<s> f56279e = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$m$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<m> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = m.f56274g.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$m$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<m, b> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56281b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f56282c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f56283d = 0;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public List<s> f56284e = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public z0<s, s.b, Object> f56285f;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                m mVarBuildPartial = buildPartial();
                if (mVarBuildPartial.isInitialized()) {
                    return mVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) mVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return m.f56274g;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55961M;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55962N;
                fVar.c(m.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.f56285f;
                    if (i10 >= (z0Var == null ? this.f56284e.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.f56285f;
                    if (!(z0Var2 == null ? this.f56284e.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final m buildPartial() {
                m mVar = new m(this);
                int i10 = 0;
                mVar.f56277c = false;
                mVar.f56278d = 0;
                mVar.f56280f = (byte) -1;
                z0<s, s.b, Object> z0Var = this.f56285f;
                if (z0Var == null) {
                    if ((this.f56281b & 4) != 0) {
                        this.f56284e = Collections.unmodifiableList(this.f56284e);
                        this.f56281b &= -5;
                    }
                    mVar.f56279e = this.f56284e;
                } else {
                    mVar.f56279e = z0Var.g();
                }
                int i11 = this.f56281b;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        mVar.f56277c = this.f56282c;
                        i10 = 1;
                    }
                    if ((i11 & 2) != 0) {
                        mVar.f56278d = this.f56283d;
                        i10 |= 2;
                    }
                    mVar.f56276b = i10 | mVar.f56276b;
                }
                onBuilt();
                return mVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56281b = 0;
                this.f56282c = false;
                this.f56283d = 0;
                z0<s, s.b, Object> z0Var = this.f56285f;
                if (z0Var == null) {
                    this.f56284e = Collections.EMPTY_LIST;
                } else {
                    this.f56284e = null;
                    z0Var.h();
                }
                this.f56281b &= -5;
            }

            public final void m(m mVar) {
                if (mVar == m.f56274g) {
                    return;
                }
                if ((mVar.f56276b & 1) != 0) {
                    this.f56282c = mVar.f56277c;
                    this.f56281b |= 1;
                    onChanged();
                }
                if (mVar.b()) {
                    c cVarA = c.a(mVar.f56278d);
                    if (cVarA == null) {
                        cVarA = c.IDEMPOTENCY_UNKNOWN;
                    }
                    cVarA.getClass();
                    this.f56281b |= 2;
                    this.f56283d = cVarA.getNumber();
                    onChanged();
                }
                if (this.f56285f == null) {
                    if (!mVar.f56279e.isEmpty()) {
                        if (this.f56284e.isEmpty()) {
                            this.f56284e = mVar.f56279e;
                            this.f56281b &= -5;
                        } else {
                            if ((this.f56281b & 4) == 0) {
                                this.f56284e = new ArrayList(this.f56284e);
                                this.f56281b |= 4;
                            }
                            this.f56284e.addAll(mVar.f56279e);
                        }
                        onChanged();
                    }
                } else if (!mVar.f56279e.isEmpty()) {
                    if (this.f56285f.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.f56285f.f56487a = null;
                        this.f56285f = null;
                        List<s> list = mVar.f56279e;
                        this.f56284e = list;
                        this.f56281b &= -5;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56285f = z0Var2;
                            this.f56284e = null;
                            z0Var = z0Var2;
                        }
                        this.f56285f = z0Var;
                    } else {
                        this.f56285f.b(mVar.f56279e);
                    }
                }
                g(mVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 264) {
                                    this.f56282c = abstractC4892i.l();
                                    this.f56281b |= 1;
                                } else if (iF == 272) {
                                    int iO = abstractC4892i.o();
                                    if (c.a(iO) == null) {
                                        mergeUnknownVarintField(34, iO);
                                    } else {
                                        this.f56283d = iO;
                                        this.f56281b |= 2;
                                    }
                                } else if (iF == 7994) {
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.f56285f;
                                    if (z0Var == null) {
                                        if ((this.f56281b & 4) == 0) {
                                            this.f56284e = new ArrayList(this.f56284e);
                                            this.f56281b |= 4;
                                        }
                                        this.f56284e.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                    }
                                } else if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return m.f56274g;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                m mVarBuildPartial = buildPartial();
                if (mVarBuildPartial.isInitialized()) {
                    return mVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) mVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof m) {
                    m((m) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof m) {
                    m((m) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$m$c */
        /* JADX INFO: compiled from: MusicApp */
        public enum c implements K.c {
            IDEMPOTENCY_UNKNOWN(0),
            NO_SIDE_EFFECTS(1),
            IDEMPOTENT(2);

            public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
            public static final int IDEMPOTENT_VALUE = 2;
            public static final int NO_SIDE_EFFECTS_VALUE = 1;
            private final int value;
            private static final K.d<c> internalValueMap = new a();
            private static final c[] VALUES = values();

            /* JADX INFO: renamed from: com.google.protobuf.p$m$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a implements K.d<c> {
            }

            c(int i10) {
                this.value = i10;
            }

            public static c a(int i10) {
                if (i10 == 0) {
                    return IDEMPOTENCY_UNKNOWN;
                }
                if (i10 == 1) {
                    return NO_SIDE_EFFECTS;
                }
                if (i10 != 2) {
                    return null;
                }
                return IDEMPOTENT;
            }

            @Override // com.google.protobuf.K.c
            public final int getNumber() {
                return this.value;
            }
        }

        public final boolean b() {
            return (this.f56276b & 2) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56274g) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof m)) {
                    return super.equals(obj);
                }
                m mVar = (m) obj;
                int i10 = this.f56276b;
                if (((i10 & 1) != 0) != ((mVar.f56276b & 1) != 0) || (((i10 & 1) != 0 && this.f56277c != mVar.f56277c) || b() != mVar.b() || ((b() && this.f56278d != mVar.f56278d) || !this.f56279e.equals(mVar.f56279e) || !this.unknownFields.equals(mVar.unknownFields) || !this.f55707a.g().equals(mVar.f55707a.g())))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56274g;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<m> getParserForType() {
            return f56275h;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f56276b & 1) != 0 ? AbstractC4896k.b(33) : 0;
            if ((this.f56276b & 2) != 0) {
                iB += AbstractC4896k.f(34, this.f56278d);
            }
            for (int i11 = 0; i11 < this.f56279e.size(); i11++) {
                iB += AbstractC4896k.o(999, this.f56279e.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iB;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55961M.hashCode() + 779;
            if ((this.f56276b & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 33, 53) + K.b(this.f56277c);
            }
            if (b()) {
                iHashCode = H4.b.a(iHashCode, 37, 34, 53) + this.f56278d;
            }
            if (this.f56279e.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56279e.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55962N;
            fVar.c(m.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56280f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56279e.size(); i10++) {
                if (!this.f56279e.get(i10).isInitialized()) {
                    this.f56280f = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.f56280f = (byte) 1;
                return true;
            }
            this.f56280f = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56274g.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new m();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            if ((this.f56276b & 1) != 0) {
                abstractC4896k.x(33, this.f56277c);
            }
            if ((this.f56276b & 2) != 0) {
                abstractC4896k.H(34, this.f56278d);
            }
            for (int i10 = 0; i10 < this.f56279e.size(); i10++) {
                abstractC4896k.J(999, this.f56279e.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56274g;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56274g.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56283d = 0;
            bVar.f56284e = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final n f56286e = new n();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public static final a f56287f = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Serializable f56289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public o f56290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte f56291d = -1;

        /* JADX INFO: renamed from: com.google.protobuf.p$n$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<n> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = n.f56286e.toBuilder();
                try {
                    builder.f(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$n$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56292a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Serializable f56293b = "";

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public o f56294c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public C0<o, o.b, Object> f56295d;

            public b() {
                if (I.alwaysUseFieldBuilders) {
                    c();
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final n buildPartial() {
                int i10;
                n nVar = new n(this);
                nVar.f56289b = "";
                nVar.f56291d = (byte) -1;
                int i11 = this.f56292a;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        nVar.f56289b = this.f56293b;
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if ((i11 & 2) != 0) {
                        C0<o, o.b, Object> c10 = this.f56295d;
                        nVar.f56290c = c10 == null ? this.f56294c : (o) c10.b();
                        i10 |= 2;
                    }
                    nVar.f56288a |= i10;
                }
                onBuilt();
                return nVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56292a = 0;
                this.f56293b = "";
                this.f56294c = null;
                C0<o, o.b, Object> c10 = this.f56295d;
                if (c10 != null) {
                    c10.f55632a = null;
                    this.f56295d = null;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                n nVarBuildPartial = buildPartial();
                if (nVarBuildPartial.isInitialized()) {
                    return nVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) nVarBuildPartial);
            }

            public final C0<o, o.b, Object> c() {
                o oVar;
                C0<o, o.b, Object> c10 = this.f56295d;
                if (c10 == null) {
                    if (c10 == null) {
                        oVar = this.f56294c;
                        if (oVar == null) {
                            oVar = o.f56296d;
                        }
                    } else {
                        oVar = (o) c10.e();
                    }
                    this.f56295d = new C0<>(oVar, getParentForChildren(), isClean());
                    this.f56294c = null;
                }
                return this.f56295d;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final void e(n nVar) {
                o oVar;
                if (nVar == n.f56286e) {
                    return;
                }
                if ((nVar.f56288a & 1) != 0) {
                    this.f56293b = nVar.f56289b;
                    this.f56292a |= 1;
                    onChanged();
                }
                if (nVar.hasOptions()) {
                    o oVarA = nVar.a();
                    C0<o, o.b, Object> c10 = this.f56295d;
                    if (c10 == null) {
                        int i10 = this.f56292a;
                        if ((i10 & 2) == 0 || (oVar = this.f56294c) == null || oVar == o.f56296d) {
                            this.f56294c = oVarA;
                        } else {
                            this.f56292a = i10 | 2;
                            onChanged();
                            ((o.b) c().d()).m(oVarA);
                        }
                    } else {
                        c10.g(oVarA);
                    }
                    this.f56292a |= 2;
                    onChanged();
                }
                onChanged();
            }

            public final void f(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    this.f56293b = abstractC4892i.m();
                                    this.f56292a |= 1;
                                } else if (iF == 18) {
                                    abstractC4892i.w(c().d(), c4919x);
                                    this.f56292a |= 2;
                                } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return n.f56286e;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55982m;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55983n;
                fVar.c(n.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                o oVar;
                if ((this.f56292a & 2) == 0) {
                    return true;
                }
                C0<o, o.b, Object> c10 = this.f56295d;
                if (c10 == null) {
                    oVar = this.f56294c;
                    if (oVar == null) {
                        oVar = o.f56296d;
                    }
                } else {
                    oVar = (o) c10.e();
                }
                return oVar.isInitialized();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return n.f56286e;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                n nVarBuildPartial = buildPartial();
                if (nVarBuildPartial.isInitialized()) {
                    return nVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) nVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                f(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof n) {
                    e((n) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof n) {
                    e((n) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        public n() {
            this.f56289b = "";
            this.f56289b = "";
        }

        public final o a() {
            o oVar = this.f56290c;
            return oVar == null ? o.f56296d : oVar;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56286e) {
                return new b();
            }
            b bVar = new b();
            bVar.e(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof n)) {
                    return super.equals(obj);
                }
                n nVar = (n) obj;
                int i10 = this.f56288a;
                if (((i10 & 1) != 0) != ((nVar.f56288a & 1) != 0) || (((i10 & 1) != 0 && !getName().equals(nVar.getName())) || hasOptions() != nVar.hasOptions() || ((hasOptions() && !a().equals(nVar.a())) || !this.unknownFields.equals(nVar.unknownFields)))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56286e;
        }

        public final String getName() {
            Serializable serializable = this.f56289b;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56289b = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<n> getParserForType() {
            return f56287f;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f56288a & 1) != 0 ? I.computeStringSize(1, this.f56289b) : 0;
            if ((this.f56288a & 2) != 0) {
                iComputeStringSize += AbstractC4896k.o(2, a());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        public final boolean hasOptions() {
            return (this.f56288a & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55982m.hashCode() + 779;
            if ((this.f56288a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (hasOptions()) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + a().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55983n;
            fVar.c(n.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56291d;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!hasOptions() || a().isInitialized()) {
                this.f56291d = (byte) 1;
                return true;
            }
            this.f56291d = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56286e.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new n();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.f56288a & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f56289b);
            }
            if ((this.f56288a & 2) != 0) {
                abstractC4896k.J(2, a());
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56286e;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56286e.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56293b = "";
            if (I.alwaysUseFieldBuilders) {
                bVar.c();
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends I.e<o> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final o f56296d = new o();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public static final a f56297e = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte f56299c = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<s> f56298b = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$o$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<o> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = o.f56296d.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$o$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<o, b> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56300b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public List<s> f56301c = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public z0<s, s.b, Object> f56302d;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                o oVarBuildPartial = buildPartial();
                if (oVarBuildPartial.isInitialized()) {
                    return oVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) oVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return o.f56296d;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55953E;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55954F;
                fVar.c(o.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.f56302d;
                    if (i10 >= (z0Var == null ? this.f56301c.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.f56302d;
                    if (!(z0Var2 == null ? this.f56301c.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final o buildPartial() {
                o oVar = new o(this);
                oVar.f56299c = (byte) -1;
                z0<s, s.b, Object> z0Var = this.f56302d;
                if (z0Var == null) {
                    if ((this.f56300b & 1) != 0) {
                        this.f56301c = Collections.unmodifiableList(this.f56301c);
                        this.f56300b &= -2;
                    }
                    oVar.f56298b = this.f56301c;
                } else {
                    oVar.f56298b = z0Var.g();
                }
                onBuilt();
                return oVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56300b = 0;
                z0<s, s.b, Object> z0Var = this.f56302d;
                if (z0Var == null) {
                    this.f56301c = Collections.EMPTY_LIST;
                } else {
                    this.f56301c = null;
                    z0Var.h();
                }
                this.f56300b &= -2;
            }

            public final void m(o oVar) {
                if (oVar == o.f56296d) {
                    return;
                }
                if (this.f56302d == null) {
                    if (!oVar.f56298b.isEmpty()) {
                        if (this.f56301c.isEmpty()) {
                            this.f56301c = oVar.f56298b;
                            this.f56300b &= -2;
                        } else {
                            if ((this.f56300b & 1) == 0) {
                                this.f56301c = new ArrayList(this.f56301c);
                                this.f56300b |= 1;
                            }
                            this.f56301c.addAll(oVar.f56298b);
                        }
                        onChanged();
                    }
                } else if (!oVar.f56298b.isEmpty()) {
                    if (this.f56302d.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.f56302d.f56487a = null;
                        this.f56302d = null;
                        List<s> list = oVar.f56298b;
                        this.f56301c = list;
                        this.f56300b &= -2;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56302d = z0Var2;
                            this.f56301c = null;
                            z0Var = z0Var2;
                        }
                        this.f56302d = z0Var;
                    } else {
                        this.f56302d.b(oVar.f56298b);
                    }
                }
                g(oVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 7994) {
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.f56302d;
                                    if (z0Var == null) {
                                        if ((this.f56300b & 1) == 0) {
                                            this.f56301c = new ArrayList(this.f56301c);
                                            this.f56300b = 1 | this.f56300b;
                                        }
                                        this.f56301c.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                    }
                                } else if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return o.f56296d;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                o oVarBuildPartial = buildPartial();
                if (oVarBuildPartial.isInitialized()) {
                    return oVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) oVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof o) {
                    m((o) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof o) {
                    m((o) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56296d) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof o)) {
                return super.equals(obj);
            }
            o oVar = (o) obj;
            return this.f56298b.equals(oVar.f56298b) && this.unknownFields.equals(oVar.unknownFields) && this.f55707a.g().equals(oVar.f55707a.g());
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56296d;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<o> getParserForType() {
            return f56297e;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iO = 0;
            for (int i11 = 0; i11 < this.f56298b.size(); i11++) {
                iO += AbstractC4896k.o(999, this.f56298b.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iO;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55953E.hashCode() + 779;
            if (this.f56298b.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56298b.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55954F;
            fVar.c(o.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56299c;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56298b.size(); i10++) {
                if (!this.f56298b.get(i10).isInitialized()) {
                    this.f56299c = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.f56299c = (byte) 1;
                return true;
            }
            this.f56299c = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56296d.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new o();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            for (int i10 = 0; i10 < this.f56298b.size(); i10++) {
                abstractC4896k.J(999, this.f56298b.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56296d;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56296d.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56301c = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$p, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0654p extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final C0654p f56303f = new C0654p();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public static final a f56304g = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Serializable f56306b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public q f56308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f56309e = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<l> f56307c = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$p$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<C0654p> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = C0654p.f56303f.toBuilder();
                try {
                    builder.g(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$p$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56310a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Serializable f56311b = "";

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public List<l> f56312c = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public z0<l, l.b, Object> f56313d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public q f56314e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public C0<q, q.b, Object> f56315f;

            public b() {
                if (I.alwaysUseFieldBuilders) {
                    c();
                    e();
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C0654p buildPartial() {
                int i10;
                C0654p c0654p = new C0654p(this);
                c0654p.f56306b = "";
                c0654p.f56309e = (byte) -1;
                z0<l, l.b, Object> z0Var = this.f56313d;
                if (z0Var == null) {
                    if ((this.f56310a & 2) != 0) {
                        this.f56312c = Collections.unmodifiableList(this.f56312c);
                        this.f56310a &= -3;
                    }
                    c0654p.f56307c = this.f56312c;
                } else {
                    c0654p.f56307c = z0Var.g();
                }
                int i11 = this.f56310a;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        c0654p.f56306b = this.f56311b;
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if ((i11 & 4) != 0) {
                        C0<q, q.b, Object> c10 = this.f56315f;
                        c0654p.f56308d = c10 == null ? this.f56314e : (q) c10.b();
                        i10 |= 2;
                    }
                    c0654p.f56305a |= i10;
                }
                onBuilt();
                return c0654p;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56310a = 0;
                this.f56311b = "";
                z0<l, l.b, Object> z0Var = this.f56313d;
                if (z0Var == null) {
                    this.f56312c = Collections.EMPTY_LIST;
                } else {
                    this.f56312c = null;
                    z0Var.h();
                }
                this.f56310a &= -3;
                this.f56314e = null;
                C0<q, q.b, Object> c10 = this.f56315f;
                if (c10 != null) {
                    c10.f55632a = null;
                    this.f56315f = null;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                C0654p c0654pBuildPartial = buildPartial();
                if (c0654pBuildPartial.isInitialized()) {
                    return c0654pBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) c0654pBuildPartial);
            }

            public final z0<l, l.b, Object> c() {
                if (this.f56313d == null) {
                    this.f56313d = new z0<>(this.f56312c, (this.f56310a & 2) != 0, getParentForChildren(), isClean());
                    this.f56312c = null;
                }
                return this.f56313d;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final C0<q, q.b, Object> e() {
                q qVar;
                C0<q, q.b, Object> c10 = this.f56315f;
                if (c10 == null) {
                    if (c10 == null) {
                        qVar = this.f56314e;
                        if (qVar == null) {
                            qVar = q.f56316f;
                        }
                    } else {
                        qVar = (q) c10.e();
                    }
                    this.f56315f = new C0<>(qVar, getParentForChildren(), isClean());
                    this.f56314e = null;
                }
                return this.f56315f;
            }

            public final void f(C0654p c0654p) {
                q qVar;
                if (c0654p == C0654p.f56303f) {
                    return;
                }
                if ((c0654p.f56305a & 1) != 0) {
                    this.f56311b = c0654p.f56306b;
                    this.f56310a |= 1;
                    onChanged();
                }
                if (this.f56313d == null) {
                    if (!c0654p.f56307c.isEmpty()) {
                        if (this.f56312c.isEmpty()) {
                            this.f56312c = c0654p.f56307c;
                            this.f56310a &= -3;
                        } else {
                            if ((this.f56310a & 2) == 0) {
                                this.f56312c = new ArrayList(this.f56312c);
                                this.f56310a |= 2;
                            }
                            this.f56312c.addAll(c0654p.f56307c);
                        }
                        onChanged();
                    }
                } else if (!c0654p.f56307c.isEmpty()) {
                    if (this.f56313d.f56488b.isEmpty()) {
                        this.f56313d.f56487a = null;
                        this.f56313d = null;
                        this.f56312c = c0654p.f56307c;
                        this.f56310a &= -3;
                        this.f56313d = I.alwaysUseFieldBuilders ? c() : null;
                    } else {
                        this.f56313d.b(c0654p.f56307c);
                    }
                }
                if (c0654p.hasOptions()) {
                    q qVarA = c0654p.a();
                    C0<q, q.b, Object> c10 = this.f56315f;
                    if (c10 == null) {
                        int i10 = this.f56310a;
                        if ((i10 & 4) == 0 || (qVar = this.f56314e) == null || qVar == q.f56316f) {
                            this.f56314e = qVarA;
                        } else {
                            this.f56310a = i10 | 4;
                            onChanged();
                            ((q.b) e().d()).m(qVarA);
                        }
                    } else {
                        c10.g(qVarA);
                    }
                    this.f56310a |= 4;
                    onChanged();
                }
                onChanged();
            }

            public final void g(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    this.f56311b = abstractC4892i.m();
                                    this.f56310a |= 1;
                                } else if (iF == 18) {
                                    l lVar = (l) abstractC4892i.v(l.f56257k, c4919x);
                                    z0<l, l.b, Object> z0Var = this.f56313d;
                                    if (z0Var == null) {
                                        if ((this.f56310a & 2) == 0) {
                                            this.f56312c = new ArrayList(this.f56312c);
                                            this.f56310a |= 2;
                                        }
                                        this.f56312c.add(lVar);
                                    } else {
                                        z0Var.f(lVar);
                                    }
                                } else if (iF == 26) {
                                    abstractC4892i.w(e().d(), c4919x);
                                    this.f56310a |= 4;
                                } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return C0654p.f56303f;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55990u;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55991v;
                fVar.c(C0654p.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                q qVar;
                int i10 = 0;
                while (true) {
                    z0<l, l.b, Object> z0Var = this.f56313d;
                    if (i10 >= (z0Var == null ? this.f56312c.size() : z0Var.f56488b.size())) {
                        if ((this.f56310a & 4) == 0) {
                            return true;
                        }
                        C0<q, q.b, Object> c10 = this.f56315f;
                        if (c10 == null) {
                            qVar = this.f56314e;
                            if (qVar == null) {
                                qVar = q.f56316f;
                            }
                        } else {
                            qVar = (q) c10.e();
                        }
                        if (!qVar.isInitialized()) {
                            break;
                        }
                        return true;
                    }
                    z0<l, l.b, Object> z0Var2 = this.f56313d;
                    if (!(z0Var2 == null ? this.f56312c.get(i10) : (l) z0Var2.m(i10, false)).isInitialized()) {
                        break;
                    }
                    i10++;
                }
                return false;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                g(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return C0654p.f56303f;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                g(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                g(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                C0654p c0654pBuildPartial = buildPartial();
                if (c0654pBuildPartial.isInitialized()) {
                    return c0654pBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) c0654pBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                g(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof C0654p) {
                    f((C0654p) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof C0654p) {
                    f((C0654p) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        public C0654p() {
            this.f56306b = "";
            this.f56306b = "";
        }

        public final q a() {
            q qVar = this.f56308d;
            return qVar == null ? q.f56316f : qVar;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56303f) {
                return new b();
            }
            b bVar = new b();
            bVar.f(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof C0654p)) {
                    return super.equals(obj);
                }
                C0654p c0654p = (C0654p) obj;
                int i10 = this.f56305a;
                if (((i10 & 1) != 0) != ((c0654p.f56305a & 1) != 0) || (((i10 & 1) != 0 && !getName().equals(c0654p.getName())) || !this.f56307c.equals(c0654p.f56307c) || hasOptions() != c0654p.hasOptions() || ((hasOptions() && !a().equals(c0654p.a())) || !this.unknownFields.equals(c0654p.unknownFields)))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56303f;
        }

        public final String getName() {
            Serializable serializable = this.f56306b;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56306b = strB;
            }
            return strB;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<C0654p> getParserForType() {
            return f56304g;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.f56305a & 1) != 0 ? I.computeStringSize(1, this.f56306b) : 0;
            for (int i11 = 0; i11 < this.f56307c.size(); i11++) {
                iComputeStringSize += AbstractC4896k.o(2, this.f56307c.get(i11));
            }
            if ((this.f56305a & 2) != 0) {
                iComputeStringSize += AbstractC4896k.o(3, a());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        public final boolean hasOptions() {
            return (this.f56305a & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55990u.hashCode() + 779;
            if ((this.f56305a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (this.f56307c.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f56307c.hashCode();
            }
            if (hasOptions()) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + a().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55991v;
            fVar.c(C0654p.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56309e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56307c.size(); i10++) {
                if (!this.f56307c.get(i10).isInitialized()) {
                    this.f56309e = (byte) 0;
                    return false;
                }
            }
            if (!hasOptions() || a().isInitialized()) {
                this.f56309e = (byte) 1;
                return true;
            }
            this.f56309e = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56303f.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new C0654p();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.f56305a & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.f56306b);
            }
            for (int i10 = 0; i10 < this.f56307c.size(); i10++) {
                abstractC4896k.J(2, this.f56307c.get(i10));
            }
            if ((this.f56305a & 2) != 0) {
                abstractC4896k.J(3, a());
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56303f;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56303f.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56311b = "";
            bVar.f56312c = Collections.EMPTY_LIST;
            if (I.alwaysUseFieldBuilders) {
                bVar.c();
                bVar.e();
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends I.e<q> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final q f56316f = new q();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public static final a f56317g = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f56318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f56319c = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f56321e = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<s> f56320d = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$q$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<q> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = q.f56316f.toBuilder();
                try {
                    builder.n(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$q$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.d<q, b> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f56322b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f56323c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public List<s> f56324d = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public z0<s, s.b, Object> f56325e;

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: a */
            public final I.d addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ I.d mo26clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                q qVarBuildPartial = buildPartial();
                if (qVarBuildPartial.isInitialized()) {
                    return qVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) qVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: c */
            public final I.d clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return q.f56316f;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55959K;
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: h */
            public final I.d setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d
            /* JADX INFO: renamed from: i */
            public final I.d mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55960L;
                fVar.c(q.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<s, s.b, Object> z0Var = this.f56325e;
                    if (i10 >= (z0Var == null ? this.f56324d.size() : z0Var.f56488b.size())) {
                        return f();
                    }
                    z0<s, s.b, Object> z0Var2 = this.f56325e;
                    if (!(z0Var2 == null ? this.f56324d.get(i10) : (s) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public final q buildPartial() {
                q qVar = new q(this);
                int i10 = 0;
                qVar.f56319c = false;
                qVar.f56321e = (byte) -1;
                z0<s, s.b, Object> z0Var = this.f56325e;
                if (z0Var == null) {
                    if ((this.f56322b & 2) != 0) {
                        this.f56324d = Collections.unmodifiableList(this.f56324d);
                        this.f56322b &= -3;
                    }
                    qVar.f56320d = this.f56324d;
                } else {
                    qVar.f56320d = z0Var.g();
                }
                int i11 = this.f56322b;
                if (i11 != 0) {
                    if ((i11 & 1) != 0) {
                        qVar.f56319c = this.f56323c;
                        i10 = 1;
                    }
                    qVar.f56318b = i10 | qVar.f56318b;
                }
                onBuilt();
                return qVar;
            }

            public final void l() {
                super.mo26clear();
                this.f56322b = 0;
                this.f56323c = false;
                z0<s, s.b, Object> z0Var = this.f56325e;
                if (z0Var == null) {
                    this.f56324d = Collections.EMPTY_LIST;
                } else {
                    this.f56324d = null;
                    z0Var.h();
                }
                this.f56322b &= -3;
            }

            public final void m(q qVar) {
                if (qVar == q.f56316f) {
                    return;
                }
                if ((qVar.f56318b & 1) != 0) {
                    this.f56323c = qVar.f56319c;
                    this.f56322b |= 1;
                    onChanged();
                }
                if (this.f56325e == null) {
                    if (!qVar.f56320d.isEmpty()) {
                        if (this.f56324d.isEmpty()) {
                            this.f56324d = qVar.f56320d;
                            this.f56322b &= -3;
                        } else {
                            if ((this.f56322b & 2) == 0) {
                                this.f56324d = new ArrayList(this.f56324d);
                                this.f56322b |= 2;
                            }
                            this.f56324d.addAll(qVar.f56320d);
                        }
                        onChanged();
                    }
                } else if (!qVar.f56320d.isEmpty()) {
                    if (this.f56325e.f56488b.isEmpty()) {
                        z0<s, s.b, Object> z0Var = null;
                        this.f56325e.f56487a = null;
                        this.f56325e = null;
                        List<s> list = qVar.f56320d;
                        this.f56324d = list;
                        this.f56322b &= -3;
                        if (I.alwaysUseFieldBuilders) {
                            z0<s, s.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56325e = z0Var2;
                            this.f56324d = null;
                            z0Var = z0Var2;
                        }
                        this.f56325e = z0Var;
                    } else {
                        this.f56325e.b(qVar.f56320d);
                    }
                }
                g(qVar);
                onChanged();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            public final void n(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 264) {
                                    this.f56323c = abstractC4892i.l();
                                    this.f56322b |= 1;
                                } else if (iF == 7994) {
                                    s sVar = (s) abstractC4892i.v(s.l, c4919x);
                                    z0<s, s.b, Object> z0Var = this.f56325e;
                                    if (z0Var == null) {
                                        if ((this.f56322b & 2) == 0) {
                                            this.f56324d = new ArrayList(this.f56324d);
                                            this.f56322b |= 2;
                                        }
                                        this.f56324d.add(sVar);
                                    } else {
                                        z0Var.f(sVar);
                                    }
                                } else if (!parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return q.f56316f;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                q qVarBuildPartial = buildPartial();
                if (qVarBuildPartial.isInitialized()) {
                    return qVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) qVarBuildPartial);
            }

            @Override // com.google.protobuf.I.d, com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                l();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                n(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof q) {
                    m((q) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof q) {
                    m((q) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56316f) {
                return new b();
            }
            b bVar = new b();
            bVar.m(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof q)) {
                    return super.equals(obj);
                }
                q qVar = (q) obj;
                int i10 = this.f56318b;
                if (((i10 & 1) != 0) != ((qVar.f56318b & 1) != 0) || (((i10 & 1) != 0 && this.f56319c != qVar.f56319c) || !this.f56320d.equals(qVar.f56320d) || !this.unknownFields.equals(qVar.unknownFields) || !this.f55707a.g().equals(qVar.f55707a.g()))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56316f;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<q> getParserForType() {
            return f56317g;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f56318b & 1) != 0 ? AbstractC4896k.b(33) : 0;
            for (int i11 = 0; i11 < this.f56320d.size(); i11++) {
                iB += AbstractC4896k.o(999, this.f56320d.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + this.f55707a.k() + iB;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55959K.hashCode() + 779;
            if ((this.f56318b & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 33, 53) + K.b(this.f56319c);
            }
            if (this.f56320d.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 999, 53) + this.f56320d.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (AbstractC4876a.hashFields(iHashCode, this.f55707a.g()) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55960L;
            fVar.c(q.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.e, com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56321e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56320d.size(); i10++) {
                if (!this.f56320d.get(i10).isInitialized()) {
                    this.f56321e = (byte) 0;
                    return false;
                }
            }
            if (this.f55707a.m()) {
                this.f56321e = (byte) 1;
                return true;
            }
            this.f56321e = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56316f.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new q();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            Iterator<Map.Entry<T, Object>> itP = this.f55707a.p();
            Map.Entry entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            if ((this.f56318b & 1) != 0) {
                abstractC4896k.x(33, this.f56319c);
            }
            for (int i10 = 0; i10 < this.f56320d.size(); i10++) {
                abstractC4896k.J(999, this.f56320d.get(i10));
            }
            while (entry != null && ((C4908q.g) entry.getKey()).f56419b.f56119c < 536870912) {
                D.w((C4908q.g) entry.getKey(), entry.getValue(), abstractC4896k);
                entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56316f;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56316f.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56324d = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final r f56326c = new r();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public static final a f56327d = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte f56329b = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<c> f56328a = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: com.google.protobuf.p$r$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<r> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = r.f56326c.toBuilder();
                try {
                    builder.e(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$r$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56330a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public List<c> f56331b = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public z0<c, c.b, Object> f56332c;

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final r buildPartial() {
                r rVar = new r(this);
                rVar.f56329b = (byte) -1;
                z0<c, c.b, Object> z0Var = this.f56332c;
                if (z0Var == null) {
                    if ((this.f56330a & 1) != 0) {
                        this.f56331b = Collections.unmodifiableList(this.f56331b);
                        this.f56330a &= -2;
                    }
                    rVar.f56328a = this.f56331b;
                } else {
                    rVar.f56328a = z0Var.g();
                }
                onBuilt();
                return rVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56330a = 0;
                z0<c, c.b, Object> z0Var = this.f56332c;
                if (z0Var == null) {
                    this.f56331b = Collections.EMPTY_LIST;
                } else {
                    this.f56331b = null;
                    z0Var.h();
                }
                this.f56330a &= -2;
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                r rVarBuildPartial = buildPartial();
                if (rVarBuildPartial.isInitialized()) {
                    return rVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) rVarBuildPartial);
            }

            public final void c(r rVar) {
                if (rVar == r.f56326c) {
                    return;
                }
                if (this.f56332c == null) {
                    if (!rVar.f56328a.isEmpty()) {
                        if (this.f56331b.isEmpty()) {
                            this.f56331b = rVar.f56328a;
                            this.f56330a &= -2;
                        } else {
                            if ((this.f56330a & 1) == 0) {
                                this.f56331b = new ArrayList(this.f56331b);
                                this.f56330a |= 1;
                            }
                            this.f56331b.addAll(rVar.f56328a);
                        }
                        onChanged();
                    }
                } else if (!rVar.f56328a.isEmpty()) {
                    if (this.f56332c.f56488b.isEmpty()) {
                        z0<c, c.b, Object> z0Var = null;
                        this.f56332c.f56487a = null;
                        this.f56332c = null;
                        List<c> list = rVar.f56328a;
                        this.f56331b = list;
                        this.f56330a &= -2;
                        if (I.alwaysUseFieldBuilders) {
                            z0<c, c.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56332c = z0Var2;
                            this.f56331b = null;
                            z0Var = z0Var2;
                        }
                        this.f56332c = z0Var;
                    } else {
                        this.f56332c.b(rVar.f56328a);
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final void e(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    c cVar = (c) abstractC4892i.v(c.l, c4919x);
                                    z0<c, c.b, Object> z0Var = this.f56332c;
                                    if (z0Var == null) {
                                        if ((this.f56330a & 1) == 0) {
                                            this.f56331b = new ArrayList(this.f56331b);
                                            this.f56330a = 1 | this.f56330a;
                                        }
                                        this.f56331b.add(cVar);
                                    } else {
                                        z0Var.f(cVar);
                                    }
                                } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return r.f56326c;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55967S;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55968T;
                fVar.c(r.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                e(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return r.f56326c;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                e(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                e(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                r rVarBuildPartial = buildPartial();
                if (rVarBuildPartial.isInitialized()) {
                    return rVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) rVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                e(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof r) {
                    c((r) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof r) {
                    c((r) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$r$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends I implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public static final c f56333k = new c();

            @Deprecated
            public static final a l = new a();
            private static final long serialVersionUID = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56334a;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public volatile Serializable f56339f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public volatile Serializable f56340g;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f56336c = -1;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f56338e = -1;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public byte f56342j = -1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public K.g f56335b = I.emptyIntList();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public K.g f56337d = I.emptyIntList();

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public Q f56341h = P.f55801c;

            /* JADX INFO: renamed from: com.google.protobuf.p$r$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a extends AbstractC4880c<c> {
                @Override // com.google.protobuf.InterfaceC4912s0
                public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                    b builder = c.f56333k.toBuilder();
                    try {
                        builder.g(abstractC4892i, c4919x);
                        return builder.buildPartial();
                    } catch (K0 e10) {
                        L lA = e10.a();
                        lA.f55777a = builder.buildPartial();
                        throw lA;
                    } catch (L e11) {
                        e11.f55777a = builder.buildPartial();
                        throw e11;
                    } catch (IOException e12) {
                        L l = new L(e12);
                        l.f55777a = builder.buildPartial();
                        throw l;
                    }
                }
            }

            /* JADX INFO: renamed from: com.google.protobuf.p$r$c$b */
            /* JADX INFO: compiled from: MusicApp */
            public static final class b extends I.b<b> implements InterfaceC4895j0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f56343a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public K.g f56344b = I.emptyIntList();

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public K.g f56345c = I.emptyIntList();

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public Serializable f56346d = "";

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public Serializable f56347e = "";

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public Q f56348f = P.f55801c;

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final c buildPartial() {
                    c cVar = new c(this);
                    cVar.f56336c = -1;
                    cVar.f56338e = -1;
                    cVar.f56339f = "";
                    cVar.f56340g = "";
                    cVar.f56342j = (byte) -1;
                    int i10 = this.f56343a;
                    int i11 = 0;
                    if ((i10 & 1) != 0) {
                        ((AbstractC4882d) this.f56344b).f55848a = false;
                        this.f56343a = i10 & (-2);
                    }
                    cVar.f56335b = this.f56344b;
                    int i12 = this.f56343a;
                    if ((i12 & 2) != 0) {
                        ((AbstractC4882d) this.f56345c).f55848a = false;
                        this.f56343a = i12 & (-3);
                    }
                    cVar.f56337d = this.f56345c;
                    if ((this.f56343a & 16) != 0) {
                        this.f56348f = this.f56348f.o();
                        this.f56343a &= -17;
                    }
                    cVar.f56341h = this.f56348f;
                    int i13 = this.f56343a;
                    if (i13 != 0) {
                        if ((i13 & 4) != 0) {
                            cVar.f56339f = this.f56346d;
                            i11 = 1;
                        }
                        if ((i13 & 8) != 0) {
                            cVar.f56340g = this.f56347e;
                            i11 |= 2;
                        }
                        cVar.f56334a |= i11;
                    }
                    onBuilt();
                    return cVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                public final void b() {
                    super.mo27clear();
                    this.f56343a = 0;
                    this.f56344b = I.emptyIntList();
                    this.f56345c = I.emptyIntList();
                    this.f56346d = "";
                    this.f56347e = "";
                    this.f56348f = P.f55801c;
                    this.f56343a &= -17;
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0 build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
                }

                public final void c() {
                    if ((this.f56343a & 1) == 0) {
                        this.f56344b = I.mutableCopy(this.f56344b);
                        this.f56343a |= 1;
                    }
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b clearField(C4908q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4876a.AbstractC0645a mo29clone() {
                    return (b) super.mo29clone();
                }

                public final void e() {
                    if ((this.f56343a & 2) == 0) {
                        this.f56345c = I.mutableCopy(this.f56345c);
                        this.f56343a |= 2;
                    }
                }

                public final void f(c cVar) {
                    if (cVar == c.f56333k) {
                        return;
                    }
                    if (!cVar.f56335b.isEmpty()) {
                        if (this.f56344b.isEmpty()) {
                            this.f56344b = cVar.f56335b;
                            this.f56343a &= -2;
                        } else {
                            c();
                            this.f56344b.addAll(cVar.f56335b);
                        }
                        onChanged();
                    }
                    if (!cVar.f56337d.isEmpty()) {
                        if (this.f56345c.isEmpty()) {
                            this.f56345c = cVar.f56337d;
                            this.f56343a &= -3;
                        } else {
                            e();
                            this.f56345c.addAll(cVar.f56337d);
                        }
                        onChanged();
                    }
                    if ((cVar.f56334a & 1) != 0) {
                        this.f56346d = cVar.f56339f;
                        this.f56343a |= 4;
                        onChanged();
                    }
                    if (cVar.c()) {
                        this.f56347e = cVar.f56340g;
                        this.f56343a |= 8;
                        onChanged();
                    }
                    if (!cVar.f56341h.isEmpty()) {
                        if (this.f56348f.isEmpty()) {
                            this.f56348f = cVar.f56341h;
                            this.f56343a &= -17;
                        } else {
                            if ((this.f56343a & 16) == 0) {
                                this.f56348f = new P(this.f56348f);
                                this.f56343a |= 16;
                            }
                            this.f56348f.addAll(cVar.f56341h);
                        }
                        onChanged();
                    }
                    onChanged();
                }

                public final void g(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c4919x.getClass();
                    boolean z10 = false;
                    while (!z10) {
                        try {
                            try {
                                int iF = abstractC4892i.F();
                                if (iF != 0) {
                                    if (iF == 8) {
                                        int iT = abstractC4892i.t();
                                        c();
                                        ((J) this.f56344b).e(iT);
                                    } else if (iF == 10) {
                                        int iK = abstractC4892i.k(abstractC4892i.x());
                                        c();
                                        while (abstractC4892i.e() > 0) {
                                            ((J) this.f56344b).e(abstractC4892i.t());
                                        }
                                        abstractC4892i.j(iK);
                                    } else if (iF == 16) {
                                        int iT2 = abstractC4892i.t();
                                        e();
                                        ((J) this.f56345c).e(iT2);
                                    } else if (iF == 18) {
                                        int iK2 = abstractC4892i.k(abstractC4892i.x());
                                        e();
                                        while (abstractC4892i.e() > 0) {
                                            ((J) this.f56345c).e(abstractC4892i.t());
                                        }
                                        abstractC4892i.j(iK2);
                                    } else if (iF == 26) {
                                        this.f56346d = abstractC4892i.m();
                                        this.f56343a |= 4;
                                    } else if (iF == 34) {
                                        this.f56347e = abstractC4892i.m();
                                        this.f56343a |= 8;
                                    } else if (iF == 50) {
                                        AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                        if ((this.f56343a & 16) == 0) {
                                            this.f56348f = new P(this.f56348f);
                                            this.f56343a |= 16;
                                        }
                                        this.f56348f.G(c0647hM);
                                    } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                }
                                z10 = true;
                            } catch (L e10) {
                                throw e10.i();
                            }
                        } catch (Throwable th2) {
                            onChanged();
                            throw th2;
                        }
                    }
                    onChanged();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4883d0 getDefaultInstanceForType() {
                    return c.f56333k;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final C4908q.b getDescriptorForType() {
                    return C4906p.f55969U;
                }

                @Override // com.google.protobuf.I.b
                public final I.f internalGetFieldAccessorTable() {
                    I.f fVar = C4906p.f55970V;
                    fVar.c(c.class, b.class);
                    return fVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    g(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setField(C4908q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setUnknownFields(M0 m10) {
                    return (b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ I.b mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final I.b mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4878b.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4889g0 getDefaultInstanceForType() {
                    return c.f56333k;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    g(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final I.b mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                    return (b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final I.b mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    g(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4889g0 build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4883d0.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    g(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4889g0.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof c) {
                        f((c) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final Object mo29clone() throws CloneNotSupportedException {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof c) {
                        f((c) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }
            }

            public c() {
                this.f56339f = "";
                this.f56340g = "";
                this.f56339f = "";
                this.f56340g = "";
            }

            public final String a() {
                Serializable serializable = this.f56339f;
                if (serializable instanceof String) {
                    return (String) serializable;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.f56339f = strB;
                }
                return strB;
            }

            public final String b() {
                Serializable serializable = this.f56340g;
                if (serializable instanceof String) {
                    return (String) serializable;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.f56340g = strB;
                }
                return strB;
            }

            public final boolean c() {
                return (this.f56334a & 2) != 0;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final b toBuilder() {
                if (this == f56333k) {
                    return new b();
                }
                b bVar = new b();
                bVar.f(this);
                return bVar;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final boolean equals(Object obj) {
                if (obj != this) {
                    if (!(obj instanceof c)) {
                        return super.equals(obj);
                    }
                    c cVar = (c) obj;
                    if (this.f56335b.equals(cVar.f56335b) && this.f56337d.equals(cVar.f56337d)) {
                        int i10 = this.f56334a;
                        if (((i10 & 1) != 0) == ((cVar.f56334a & 1) != 0) && (((i10 & 1) == 0 || a().equals(cVar.a())) && c() == cVar.c() && ((!c() || b().equals(cVar.b())) && this.f56341h.equals(cVar.f56341h) && this.unknownFields.equals(cVar.unknownFields)))) {
                        }
                    }
                    return false;
                }
                return true;
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return f56333k;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
            public final InterfaceC4912s0<c> getParserForType() {
                return l;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final int getSerializedSize() {
                int i10 = this.memoizedSize;
                if (i10 != -1) {
                    return i10;
                }
                int iL = 0;
                for (int i11 = 0; i11 < this.f56335b.size(); i11++) {
                    iL += AbstractC4896k.l(((J) this.f56335b).g(i11));
                }
                int iL2 = this.f56335b.isEmpty() ? iL : AbstractC4896k.l(iL) + iL + 1;
                this.f56336c = iL;
                int iL3 = 0;
                for (int i12 = 0; i12 < this.f56337d.size(); i12++) {
                    iL3 += AbstractC4896k.l(((J) this.f56337d).g(i12));
                }
                int iComputeStringSize = iL2 + iL3;
                if (!this.f56337d.isEmpty()) {
                    iComputeStringSize = iComputeStringSize + 1 + AbstractC4896k.l(iL3);
                }
                this.f56338e = iL3;
                if ((this.f56334a & 1) != 0) {
                    iComputeStringSize += I.computeStringSize(3, this.f56339f);
                }
                if ((this.f56334a & 2) != 0) {
                    iComputeStringSize += I.computeStringSize(4, this.f56340g);
                }
                int iComputeStringSizeNoTag = 0;
                for (int i13 = 0; i13 < this.f56341h.size(); i13++) {
                    iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.f56341h.C(i13));
                }
                int serializedSize = this.unknownFields.getSerializedSize() + this.f56341h.size() + iComputeStringSize + iComputeStringSizeNoTag;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final M0 getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final int hashCode() {
                int i10 = this.memoizedHashCode;
                if (i10 != 0) {
                    return i10;
                }
                int iHashCode = C4906p.f55969U.hashCode() + 779;
                if (this.f56335b.size() > 0) {
                    iHashCode = H4.b.a(iHashCode, 37, 1, 53) + this.f56335b.hashCode();
                }
                if (this.f56337d.size() > 0) {
                    iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f56337d.hashCode();
                }
                if ((this.f56334a & 1) != 0) {
                    iHashCode = H4.b.a(iHashCode, 37, 3, 53) + a().hashCode();
                }
                if (c()) {
                    iHashCode = H4.b.a(iHashCode, 37, 4, 53) + b().hashCode();
                }
                if (this.f56341h.size() > 0) {
                    iHashCode = H4.b.a(iHashCode, 37, 6, 53) + this.f56341h.hashCode();
                }
                int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.I
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55970V;
                fVar.c(c.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                byte b10 = this.f56342j;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f56342j = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4883d0.a newBuilderForType() {
                return f56333k.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final Object newInstance(I.g gVar) {
                return new c();
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
                getSerializedSize();
                if (this.f56335b.size() > 0) {
                    abstractC4896k.S(10);
                    abstractC4896k.S(this.f56336c);
                }
                for (int i10 = 0; i10 < this.f56335b.size(); i10++) {
                    abstractC4896k.I(((J) this.f56335b).g(i10));
                }
                if (this.f56337d.size() > 0) {
                    abstractC4896k.S(18);
                    abstractC4896k.S(this.f56338e);
                }
                for (int i11 = 0; i11 < this.f56337d.size(); i11++) {
                    abstractC4896k.I(((J) this.f56337d).g(i11));
                }
                if ((this.f56334a & 1) != 0) {
                    I.writeString(abstractC4896k, 3, this.f56339f);
                }
                if ((this.f56334a & 2) != 0) {
                    I.writeString(abstractC4896k, 4, this.f56340g);
                }
                for (int i12 = 0; i12 < this.f56341h.size(); i12++) {
                    I.writeString(abstractC4896k, 6, this.f56341h.C(i12));
                }
                this.unknownFields.writeTo(abstractC4896k);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return f56333k;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4889g0.a newBuilderForType() {
                return f56333k.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
                b bVar = new b(cVar);
                bVar.f56344b = I.emptyIntList();
                bVar.f56345c = I.emptyIntList();
                bVar.f56346d = "";
                bVar.f56347e = "";
                bVar.f56348f = P.f55801c;
                return bVar;
            }
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56326c) {
                return new b();
            }
            b bVar = new b();
            bVar.c(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof r)) {
                return super.equals(obj);
            }
            r rVar = (r) obj;
            return this.f56328a.equals(rVar.f56328a) && this.unknownFields.equals(rVar.unknownFields);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56326c;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<r> getParserForType() {
            return f56327d;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iO = 0;
            for (int i11 = 0; i11 < this.f56328a.size(); i11++) {
                iO += AbstractC4896k.o(1, this.f56328a.get(i11));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iO;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55967S.hashCode() + 779;
            if (this.f56328a.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 1, 53) + this.f56328a.hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55968T;
            fVar.c(r.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56329b;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f56329b = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56326c.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new r();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            for (int i10 = 0; i10 < this.f56328a.size(); i10++) {
                abstractC4896k.J(1, this.f56328a.get(i10));
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56326c;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56326c.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56331b = Collections.EMPTY_LIST;
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends I implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final s f56349k = new s();

        @Deprecated
        public static final a l = new a();
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<c> f56351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Serializable f56352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f56353d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f56354e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f56355f = 0.0d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public AbstractC4890h f56356g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile Serializable f56357h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte f56358j;

        /* JADX INFO: renamed from: com.google.protobuf.p$s$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC4880c<s> {
            @Override // com.google.protobuf.InterfaceC4912s0
            public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                b builder = s.f56349k.toBuilder();
                try {
                    builder.e(abstractC4892i, c4919x);
                    return builder.buildPartial();
                } catch (K0 e10) {
                    L lA = e10.a();
                    lA.f55777a = builder.buildPartial();
                    throw lA;
                } catch (L e11) {
                    e11.f55777a = builder.buildPartial();
                    throw e11;
                } catch (IOException e12) {
                    L l = new L(e12);
                    l.f55777a = builder.buildPartial();
                    throw l;
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$s$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends I.b<b> implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56359a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public z0<c, c.b, Object> f56361c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public long f56363e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public long f56364f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public double f56365g;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public List<c> f56360b = Collections.EMPTY_LIST;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Serializable f56362d = "";

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public AbstractC4890h f56366h = AbstractC4890h.f55854b;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public Serializable f56367j = "";

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final s buildPartial() {
                s sVar = new s(this);
                sVar.f56352c = "";
                sVar.f56353d = 0L;
                sVar.f56354e = 0L;
                sVar.f56355f = 0.0d;
                sVar.f56356g = AbstractC4890h.f55854b;
                sVar.f56357h = "";
                sVar.f56358j = (byte) -1;
                z0<c, c.b, Object> z0Var = this.f56361c;
                int i10 = 1;
                if (z0Var == null) {
                    if ((this.f56359a & 1) != 0) {
                        this.f56360b = Collections.unmodifiableList(this.f56360b);
                        this.f56359a &= -2;
                    }
                    sVar.f56351b = this.f56360b;
                } else {
                    sVar.f56351b = z0Var.g();
                }
                int i11 = this.f56359a;
                if (i11 != 0) {
                    if ((i11 & 2) != 0) {
                        sVar.f56352c = this.f56362d;
                    } else {
                        i10 = 0;
                    }
                    if ((i11 & 4) != 0) {
                        sVar.f56353d = this.f56363e;
                        i10 |= 2;
                    }
                    if ((i11 & 8) != 0) {
                        sVar.f56354e = this.f56364f;
                        i10 |= 4;
                    }
                    if ((i11 & 16) != 0) {
                        sVar.f56355f = this.f56365g;
                        i10 |= 8;
                    }
                    if ((i11 & 32) != 0) {
                        sVar.f56356g = this.f56366h;
                        i10 |= 16;
                    }
                    if ((i11 & 64) != 0) {
                        sVar.f56357h = this.f56367j;
                        i10 |= 32;
                    }
                    sVar.f56350a |= i10;
                }
                onBuilt();
                return sVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            public final void b() {
                super.mo27clear();
                this.f56359a = 0;
                z0<c, c.b, Object> z0Var = this.f56361c;
                if (z0Var == null) {
                    this.f56360b = Collections.EMPTY_LIST;
                } else {
                    this.f56360b = null;
                    z0Var.h();
                }
                this.f56359a &= -2;
                this.f56362d = "";
                this.f56363e = 0L;
                this.f56364f = 0L;
                this.f56365g = 0.0d;
                this.f56366h = AbstractC4890h.f55854b;
                this.f56367j = "";
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0 build() {
                s sVarBuildPartial = buildPartial();
                if (sVarBuildPartial.isInitialized()) {
                    return sVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sVarBuildPartial);
            }

            public final void c(s sVar) {
                if (sVar == s.f56349k) {
                    return;
                }
                if (this.f56361c == null) {
                    if (!sVar.f56351b.isEmpty()) {
                        if (this.f56360b.isEmpty()) {
                            this.f56360b = sVar.f56351b;
                            this.f56359a &= -2;
                        } else {
                            if ((this.f56359a & 1) == 0) {
                                this.f56360b = new ArrayList(this.f56360b);
                                this.f56359a |= 1;
                            }
                            this.f56360b.addAll(sVar.f56351b);
                        }
                        onChanged();
                    }
                } else if (!sVar.f56351b.isEmpty()) {
                    if (this.f56361c.f56488b.isEmpty()) {
                        z0<c, c.b, Object> z0Var = null;
                        this.f56361c.f56487a = null;
                        this.f56361c = null;
                        List<c> list = sVar.f56351b;
                        this.f56360b = list;
                        this.f56359a &= -2;
                        if (I.alwaysUseFieldBuilders) {
                            z0<c, c.b, Object> z0Var2 = new z0<>(list, false, getParentForChildren(), isClean());
                            this.f56361c = z0Var2;
                            this.f56360b = null;
                            z0Var = z0Var2;
                        }
                        this.f56361c = z0Var;
                    } else {
                        this.f56361c.b(sVar.f56351b);
                    }
                }
                if ((sVar.f56350a & 1) != 0) {
                    this.f56362d = sVar.f56352c;
                    this.f56359a |= 2;
                    onChanged();
                }
                if (sVar.f()) {
                    this.f56363e = sVar.f56353d;
                    this.f56359a |= 4;
                    onChanged();
                }
                if (sVar.e()) {
                    this.f56364f = sVar.f56354e;
                    this.f56359a |= 8;
                    onChanged();
                }
                if (sVar.d()) {
                    this.f56365g = sVar.f56355f;
                    this.f56359a |= 16;
                    onChanged();
                }
                if (sVar.g()) {
                    AbstractC4890h abstractC4890h = sVar.f56356g;
                    abstractC4890h.getClass();
                    this.f56366h = abstractC4890h;
                    this.f56359a |= 32;
                    onChanged();
                }
                if (sVar.c()) {
                    this.f56367j = sVar.f56357h;
                    this.f56359a |= 64;
                    onChanged();
                }
                onChanged();
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4876a.AbstractC0645a mo29clone() {
                return (b) super.mo29clone();
            }

            public final void e(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            if (iF != 0) {
                                if (iF == 18) {
                                    c cVar = (c) abstractC4892i.v(c.f56369f, c4919x);
                                    z0<c, c.b, Object> z0Var = this.f56361c;
                                    if (z0Var == null) {
                                        if ((this.f56359a & 1) == 0) {
                                            this.f56360b = new ArrayList(this.f56360b);
                                            this.f56359a = 1 | this.f56359a;
                                        }
                                        this.f56360b.add(cVar);
                                    } else {
                                        z0Var.f(cVar);
                                    }
                                } else if (iF == 26) {
                                    this.f56362d = abstractC4892i.m();
                                    this.f56359a |= 2;
                                } else if (iF == 32) {
                                    this.f56363e = abstractC4892i.H();
                                    this.f56359a |= 4;
                                } else if (iF == 40) {
                                    this.f56364f = abstractC4892i.u();
                                    this.f56359a |= 8;
                                } else if (iF == 49) {
                                    this.f56365g = abstractC4892i.n();
                                    this.f56359a |= 16;
                                } else if (iF == 58) {
                                    this.f56366h = abstractC4892i.m();
                                    this.f56359a |= 32;
                                } else if (iF == 66) {
                                    this.f56367j = abstractC4892i.m();
                                    this.f56359a |= 64;
                                } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            }
                            z10 = true;
                        } catch (L e10) {
                            throw e10.i();
                        }
                    } catch (Throwable th2) {
                        onChanged();
                        throw th2;
                    }
                }
                onChanged();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return s.f56349k;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final C4908q.b getDescriptorForType() {
                return C4906p.f55963O;
            }

            @Override // com.google.protobuf.I.b
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55964P;
                fVar.c(s.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                int i10 = 0;
                while (true) {
                    z0<c, c.b, Object> z0Var = this.f56361c;
                    if (i10 >= (z0Var == null ? this.f56360b.size() : z0Var.f56488b.size())) {
                        return true;
                    }
                    z0<c, c.b, Object> z0Var2 = this.f56361c;
                    if (!(z0Var2 == null ? this.f56360b.get(i10) : (c) z0Var2.m(i10, false)).isInitialized()) {
                        return false;
                    }
                    i10++;
                }
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                e(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final I.b setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ I.b mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final I.b mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final AbstractC4878b.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return s.f56349k;
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                e(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final I.b mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                return (b) super.mo31setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                return (b) super.setUnknownFields(m10);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                return (b) super.mo28clearOneof(kVar);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final I.b mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                e(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                return (b) super.mo30mergeUnknownFields(m10);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4889g0 build() {
                s sVarBuildPartial = buildPartial();
                if (sVarBuildPartial.isInitialized()) {
                    return sVarBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sVarBuildPartial);
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                b();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4883d0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                e(abstractC4892i, c4919x);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final InterfaceC4889g0.a mo29clone() {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof s) {
                    c((s) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public final Object mo29clone() throws CloneNotSupportedException {
                return (b) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof s) {
                    c((s) interfaceC4883d0);
                    return this;
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$s$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends I implements InterfaceC4895j0 {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final c f56368e = new c();

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @Deprecated
            public static final a f56369f = new a();
            private static final long serialVersionUID = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56370a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public volatile Serializable f56371b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f56372c = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public byte f56373d = -1;

            /* JADX INFO: renamed from: com.google.protobuf.p$s$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a extends AbstractC4880c<c> {
                @Override // com.google.protobuf.InterfaceC4912s0
                public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                    b builder = c.f56368e.toBuilder();
                    try {
                        builder.e(abstractC4892i, c4919x);
                        return builder.buildPartial();
                    } catch (K0 e10) {
                        L lA = e10.a();
                        lA.f55777a = builder.buildPartial();
                        throw lA;
                    } catch (L e11) {
                        e11.f55777a = builder.buildPartial();
                        throw e11;
                    } catch (IOException e12) {
                        L l = new L(e12);
                        l.f55777a = builder.buildPartial();
                        throw l;
                    }
                }
            }

            /* JADX INFO: renamed from: com.google.protobuf.p$s$c$b */
            /* JADX INFO: compiled from: MusicApp */
            public static final class b extends I.b<b> implements InterfaceC4895j0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f56374a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public Serializable f56375b = "";

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public boolean f56376c;

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final c buildPartial() {
                    c cVar = new c(this);
                    cVar.f56371b = "";
                    int i10 = 0;
                    cVar.f56372c = false;
                    cVar.f56373d = (byte) -1;
                    int i11 = this.f56374a;
                    if (i11 != 0) {
                        if ((i11 & 1) != 0) {
                            cVar.f56371b = this.f56375b;
                            i10 = 1;
                        }
                        if ((i11 & 2) != 0) {
                            cVar.f56372c = this.f56376c;
                            i10 |= 2;
                        }
                        cVar.f56370a = i10 | cVar.f56370a;
                    }
                    onBuilt();
                    return cVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b addRepeatedField(C4908q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                public final void b() {
                    super.mo27clear();
                    this.f56374a = 0;
                    this.f56375b = "";
                    this.f56376c = false;
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0 build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
                }

                public final void c(c cVar) {
                    if (cVar == c.f56368e) {
                        return;
                    }
                    if (cVar.c()) {
                        this.f56375b = cVar.f56371b;
                        this.f56374a |= 1;
                        onChanged();
                    }
                    if (cVar.b()) {
                        this.f56376c = cVar.f56372c;
                        this.f56374a |= 2;
                        onChanged();
                    }
                    onChanged();
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b clearField(C4908q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4876a.AbstractC0645a mo29clone() {
                    return (b) super.mo29clone();
                }

                public final void e(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    c4919x.getClass();
                    boolean z10 = false;
                    while (!z10) {
                        try {
                            try {
                                int iF = abstractC4892i.F();
                                if (iF != 0) {
                                    if (iF == 10) {
                                        this.f56375b = abstractC4892i.m();
                                        this.f56374a |= 1;
                                    } else if (iF == 16) {
                                        this.f56376c = abstractC4892i.l();
                                        this.f56374a |= 2;
                                    } else if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                }
                                z10 = true;
                            } catch (L e10) {
                                throw e10.i();
                            }
                        } catch (Throwable th2) {
                            onChanged();
                            throw th2;
                        }
                    }
                    onChanged();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4883d0 getDefaultInstanceForType() {
                    return c.f56368e;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final C4908q.b getDescriptorForType() {
                    return C4906p.f55965Q;
                }

                @Override // com.google.protobuf.I.b
                public final I.f internalGetFieldAccessorTable() {
                    I.f fVar = C4906p.f55966R;
                    fVar.c(c.class, b.class);
                    return fVar;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final boolean isInitialized() {
                    int i10 = this.f56374a;
                    return ((i10 & 1) == 0 || (i10 & 2) == 0) ? false : true;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    e(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setField(C4908q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final I.b mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final I.b setUnknownFields(M0 m10) {
                    return (b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ I.b mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final I.b mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final AbstractC4878b.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
                public final InterfaceC4889g0 getDefaultInstanceForType() {
                    return c.f56368e;
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    e(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final I.b mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.I.b
                /* JADX INFO: renamed from: setRepeatedField */
                public final InterfaceC4883d0.a mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
                    return (b) super.mo31setRepeatedField(gVar, i10, obj);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
                    return (b) super.setUnknownFields(m10);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clearOneof */
                public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
                    return (b) super.mo28clearOneof(kVar);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final I.b mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    e(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
                    return (b) super.mo30mergeUnknownFields(m10);
                }

                @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4889g0 build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) cVarBuildPartial);
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
                /* JADX INFO: renamed from: clear */
                public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mo27clear() {
                    b();
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4883d0.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
                public final /* bridge */ /* synthetic */ InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                    e(abstractC4892i, c4919x);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final InterfaceC4889g0.a mo29clone() {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final AbstractC4876a.AbstractC0645a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof c) {
                        c((c) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }

                @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
                /* JADX INFO: renamed from: clone */
                public final Object mo29clone() throws CloneNotSupportedException {
                    return (b) super.mo29clone();
                }

                @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
                public final InterfaceC4883d0.a mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                    if (interfaceC4883d0 instanceof c) {
                        c((c) interfaceC4883d0);
                        return this;
                    }
                    super.mergeFrom(interfaceC4883d0);
                    return this;
                }
            }

            public c() {
                this.f56371b = "";
                this.f56371b = "";
            }

            public final String a() {
                Serializable serializable = this.f56371b;
                if (serializable instanceof String) {
                    return (String) serializable;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.f56371b = strB;
                }
                return strB;
            }

            public final boolean b() {
                return (this.f56370a & 2) != 0;
            }

            public final boolean c() {
                return (this.f56370a & 1) != 0;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final b toBuilder() {
                if (this == f56368e) {
                    return new b();
                }
                b bVar = new b();
                bVar.c(this);
                return bVar;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return super.equals(obj);
                }
                c cVar = (c) obj;
                if (c() != cVar.c()) {
                    return false;
                }
                if ((!c() || a().equals(cVar.a())) && b() == cVar.b()) {
                    return (!b() || this.f56372c == cVar.f56372c) && this.unknownFields.equals(cVar.unknownFields);
                }
                return false;
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4883d0 getDefaultInstanceForType() {
                return f56368e;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
            public final InterfaceC4912s0<c> getParserForType() {
                return f56369f;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final int getSerializedSize() {
                int i10 = this.memoizedSize;
                if (i10 != -1) {
                    return i10;
                }
                int iComputeStringSize = (this.f56370a & 1) != 0 ? I.computeStringSize(1, this.f56371b) : 0;
                if ((this.f56370a & 2) != 0) {
                    iComputeStringSize += AbstractC4896k.b(2);
                }
                int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final M0 getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractC4876a
            public final int hashCode() {
                int i10 = this.memoizedHashCode;
                if (i10 != 0) {
                    return i10;
                }
                int iHashCode = C4906p.f55965Q.hashCode() + 779;
                if (c()) {
                    iHashCode = H4.b.a(iHashCode, 37, 1, 53) + a().hashCode();
                }
                if (b()) {
                    iHashCode = H4.b.a(iHashCode, 37, 2, 53) + K.b(this.f56372c);
                }
                int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.I
            public final I.f internalGetFieldAccessorTable() {
                I.f fVar = C4906p.f55966R;
                fVar.c(c.class, b.class);
                return fVar;
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                byte b10 = this.f56373d;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if (!c()) {
                    this.f56373d = (byte) 0;
                    return false;
                }
                if (b()) {
                    this.f56373d = (byte) 1;
                    return true;
                }
                this.f56373d = (byte) 0;
                return false;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4883d0.a newBuilderForType() {
                return f56368e.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final Object newInstance(I.g gVar) {
                return new c();
            }

            @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
            public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
                if ((this.f56370a & 1) != 0) {
                    I.writeString(abstractC4896k, 1, this.f56371b);
                }
                if ((this.f56370a & 2) != 0) {
                    abstractC4896k.x(2, this.f56372c);
                }
                this.unknownFields.writeTo(abstractC4896k);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final InterfaceC4889g0 getDefaultInstanceForType() {
                return f56368e;
            }

            @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
            public final InterfaceC4889g0.a newBuilderForType() {
                return f56368e.toBuilder();
            }

            @Override // com.google.protobuf.I
            public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
                b bVar = new b(cVar);
                bVar.f56375b = "";
                return bVar;
            }
        }

        public s() {
            this.f56352c = "";
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            this.f56356g = c0647h;
            this.f56357h = "";
            this.f56358j = (byte) -1;
            this.f56351b = Collections.EMPTY_LIST;
            this.f56352c = "";
            this.f56356g = c0647h;
            this.f56357h = "";
        }

        public final String a() {
            Serializable serializable = this.f56357h;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56357h = strB;
            }
            return strB;
        }

        public final String b() {
            Serializable serializable = this.f56352c;
            if (serializable instanceof String) {
                return (String) serializable;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) serializable;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.f56352c = strB;
            }
            return strB;
        }

        public final boolean c() {
            return (this.f56350a & 32) != 0;
        }

        public final boolean d() {
            return (this.f56350a & 8) != 0;
        }

        public final boolean e() {
            return (this.f56350a & 4) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (!(obj instanceof s)) {
                    return super.equals(obj);
                }
                s sVar = (s) obj;
                if (this.f56351b.equals(sVar.f56351b)) {
                    int i10 = this.f56350a;
                    if (((i10 & 1) != 0) == ((sVar.f56350a & 1) != 0) && (((i10 & 1) == 0 || b().equals(sVar.b())) && f() == sVar.f() && ((!f() || this.f56353d == sVar.f56353d) && e() == sVar.e() && ((!e() || this.f56354e == sVar.f56354e) && d() == sVar.d() && ((!d() || Double.doubleToLongBits(this.f56355f) == Double.doubleToLongBits(sVar.f56355f)) && g() == sVar.g() && ((!g() || this.f56356g.equals(sVar.f56356g)) && c() == sVar.c() && ((!c() || a().equals(sVar.a())) && this.unknownFields.equals(sVar.unknownFields)))))))) {
                    }
                }
                return false;
            }
            return true;
        }

        public final boolean f() {
            return (this.f56350a & 2) != 0;
        }

        public final boolean g() {
            return (this.f56350a & 16) != 0;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return f56349k;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public final InterfaceC4912s0<s> getParserForType() {
            return l;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = 0;
            for (int i11 = 0; i11 < this.f56351b.size(); i11++) {
                iComputeStringSize += AbstractC4896k.o(2, this.f56351b.get(i11));
            }
            if ((this.f56350a & 1) != 0) {
                iComputeStringSize += I.computeStringSize(3, this.f56352c);
            }
            if ((this.f56350a & 2) != 0) {
                iComputeStringSize += AbstractC4896k.t(4, this.f56353d);
            }
            if ((this.f56350a & 4) != 0) {
                iComputeStringSize += AbstractC4896k.m(5, this.f56354e);
            }
            if ((this.f56350a & 8) != 0) {
                iComputeStringSize += AbstractC4896k.e(6);
            }
            if ((this.f56350a & 16) != 0) {
                iComputeStringSize += AbstractC4896k.c(7, this.f56356g);
            }
            if ((this.f56350a & 32) != 0) {
                iComputeStringSize += I.computeStringSize(8, this.f56357h);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final b toBuilder() {
            if (this == f56349k) {
                return new b();
            }
            b bVar = new b();
            bVar.c(this);
            return bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public final int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = C4906p.f55963O.hashCode() + 779;
            if (this.f56351b.size() > 0) {
                iHashCode = H4.b.a(iHashCode, 37, 2, 53) + this.f56351b.hashCode();
            }
            if ((this.f56350a & 1) != 0) {
                iHashCode = H4.b.a(iHashCode, 37, 3, 53) + b().hashCode();
            }
            if (f()) {
                iHashCode = H4.b.a(iHashCode, 37, 4, 53) + K.c(this.f56353d);
            }
            if (e()) {
                iHashCode = H4.b.a(iHashCode, 37, 5, 53) + K.c(this.f56354e);
            }
            if (d()) {
                iHashCode = H4.b.a(iHashCode, 37, 6, 53) + K.c(Double.doubleToLongBits(this.f56355f));
            }
            if (g()) {
                iHashCode = H4.b.a(iHashCode, 37, 7, 53) + this.f56356g.hashCode();
            }
            if (c()) {
                iHashCode = H4.b.a(iHashCode, 37, 8, 53) + a().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public final I.f internalGetFieldAccessorTable() {
            I.f fVar = C4906p.f55964P;
            fVar.c(s.class, b.class);
            return fVar;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.f56358j;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f56351b.size(); i10++) {
                if (!this.f56351b.get(i10).isInitialized()) {
                    this.f56358j = (byte) 0;
                    return false;
                }
            }
            this.f56358j = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4883d0.a newBuilderForType() {
            return f56349k.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final Object newInstance(I.g gVar) {
            return new s();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            for (int i10 = 0; i10 < this.f56351b.size(); i10++) {
                abstractC4896k.J(2, this.f56351b.get(i10));
            }
            if ((this.f56350a & 1) != 0) {
                I.writeString(abstractC4896k, 3, this.f56352c);
            }
            if ((this.f56350a & 2) != 0) {
                abstractC4896k.T(4, this.f56353d);
            }
            if ((this.f56350a & 4) != 0) {
                abstractC4896k.T(5, this.f56354e);
            }
            if ((this.f56350a & 8) != 0) {
                abstractC4896k.B(6, this.f56355f);
            }
            if ((this.f56350a & 16) != 0) {
                abstractC4896k.z(7, this.f56356g);
            }
            if ((this.f56350a & 32) != 0) {
                I.writeString(abstractC4896k, 8, this.f56357h);
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return f56349k;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return f56349k.toBuilder();
        }

        @Override // com.google.protobuf.I
        public final InterfaceC4883d0.a newBuilderForType(I.c cVar) {
            b bVar = new b(cVar);
            bVar.f56360b = Collections.EMPTY_LIST;
            bVar.f56362d = "";
            bVar.f56366h = AbstractC4890h.f55854b;
            bVar.f56367j = "";
            return bVar;
        }
    }

    static {
        C4908q.h hVarS = C4908q.h.s(new String[]{"\n google/protobuf/descriptor.proto\u0012\u000fgoogle.protobuf\"G\n\u0011FileDescriptorSet\u00122\n\u0004file\u0018\u0001 \u0003(\u000b2$.google.protobuf.FileDescriptorProto\"Û\u0003\n\u0013FileDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000f\n\u0007package\u0018\u0002 \u0001(\t\u0012\u0012\n\ndependency\u0018\u0003 \u0003(\t\u0012\u0019\n\u0011public_dependency\u0018\n \u0003(\u0005\u0012\u0017\n\u000fweak_dependency\u0018\u000b \u0003(\u0005\u00126\n\fmessage_type\u0018\u0004 \u0003(\u000b2 .google.protobuf.DescriptorProto\u00127\n\tenum_type\u0018\u0005 \u0003(\u000b2$.google.protobuf.EnumDescriptorProto\u00128\n\u0007service\u0018\u0006 \u0003(\u000b2'.google.protobuf.ServiceDescriptorProto\u00128\n\textension\u0018\u0007 \u0003(\u000b2%.google.protobuf.FieldDescriptorProto\u0012-\n\u0007options\u0018\b \u0001(\u000b2\u001c.google.protobuf.FileOptions\u00129\n\u0010source_code_info\u0018\t \u0001(\u000b2\u001f.google.protobuf.SourceCodeInfo\u0012\u000e\n\u0006syntax\u0018\f \u0001(\t\"©\u0005\n\u000fDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u00124\n\u0005field\u0018\u0002 \u0003(\u000b2%.google.protobuf.FieldDescriptorProto\u00128\n\textension\u0018\u0006 \u0003(\u000b2%.google.protobuf.FieldDescriptorProto\u00125\n\u000bnested_type\u0018\u0003 \u0003(\u000b2 .google.protobuf.DescriptorProto\u00127\n\tenum_type\u0018\u0004 \u0003(\u000b2$.google.protobuf.EnumDescriptorProto\u0012H\n\u000fextension_range\u0018\u0005 \u0003(\u000b2/.google.protobuf.DescriptorProto.ExtensionRange\u00129\n\noneof_decl\u0018\b \u0003(\u000b2%.google.protobuf.OneofDescriptorProto\u00120\n\u0007options\u0018\u0007 \u0001(\u000b2\u001f.google.protobuf.MessageOptions\u0012F\n\u000ereserved_range\u0018\t \u0003(\u000b2..google.protobuf.DescriptorProto.ReservedRange\u0012\u0015\n\rreserved_name\u0018\n \u0003(\t\u001ae\n\u000eExtensionRange\u0012\r\n\u0005start\u0018\u0001 \u0001(\u0005\u0012\u000b\n\u0003end\u0018\u0002 \u0001(\u0005\u00127\n\u0007options\u0018\u0003 \u0001(\u000b2&.google.protobuf.ExtensionRangeOptions\u001a+\n\rReservedRange\u0012\r\n\u0005start\u0018\u0001 \u0001(\u0005\u0012\u000b\n\u0003end\u0018\u0002 \u0001(\u0005\"g\n\u0015ExtensionRangeOptions\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"Õ\u0005\n\u0014FieldDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006number\u0018\u0003 \u0001(\u0005\u0012:\n\u0005label\u0018\u0004 \u0001(\u000e2+.google.protobuf.FieldDescriptorProto.Label\u00128\n\u0004type\u0018\u0005 \u0001(\u000e2*.google.protobuf.FieldDescriptorProto.Type\u0012\u0011\n\ttype_name\u0018\u0006 \u0001(\t\u0012\u0010\n\bextendee\u0018\u0002 \u0001(\t\u0012\u0015\n\rdefault_value\u0018\u0007 \u0001(\t\u0012\u0013\n\u000boneof_index\u0018\t \u0001(\u0005\u0012\u0011\n\tjson_name\u0018\n \u0001(\t\u0012.\n\u0007options\u0018\b \u0001(\u000b2\u001d.google.protobuf.FieldOptions\u0012\u0017\n\u000fproto3_optional\u0018\u0011 \u0001(\b\"¶\u0002\n\u0004Type\u0012\u000f\n\u000bTYPE_DOUBLE\u0010\u0001\u0012\u000e\n\nTYPE_FLOAT\u0010\u0002\u0012\u000e\n\nTYPE_INT64\u0010\u0003\u0012\u000f\n\u000bTYPE_UINT64\u0010\u0004\u0012\u000e\n\nTYPE_INT32\u0010\u0005\u0012\u0010\n\fTYPE_FIXED64\u0010\u0006\u0012\u0010\n\fTYPE_FIXED32\u0010\u0007\u0012\r\n\tTYPE_BOOL\u0010\b\u0012\u000f\n\u000bTYPE_STRING\u0010\t\u0012\u000e\n\nTYPE_GROUP\u0010\n\u0012\u0010\n\fTYPE_MESSAGE\u0010\u000b\u0012\u000e\n\nTYPE_BYTES\u0010\f\u0012\u000f\n\u000bTYPE_UINT32\u0010\r\u0012\r\n\tTYPE_ENUM\u0010\u000e\u0012\u0011\n\rTYPE_SFIXED32\u0010\u000f\u0012\u0011\n\rTYPE_SFIXED64\u0010\u0010\u0012\u000f\n\u000bTYPE_SINT32\u0010\u0011\u0012\u000f\n\u000bTYPE_SINT64\u0010\u0012\"C\n\u0005Label\u0012\u0012\n\u000eLABEL_OPTIONAL\u0010\u0001\u0012\u0012\n\u000eLABEL_REQUIRED\u0010\u0002\u0012\u0012\n\u000eLABEL_REPEATED\u0010\u0003\"T\n\u0014OneofDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012.\n\u0007options\u0018\u0002 \u0001(\u000b2\u001d.google.protobuf.OneofOptions\"¤\u0002\n\u0013EnumDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u00128\n\u0005value\u0018\u0002 \u0003(\u000b2).google.protobuf.EnumValueDescriptorProto\u0012-\n\u0007options\u0018\u0003 \u0001(\u000b2\u001c.google.protobuf.EnumOptions\u0012N\n\u000ereserved_range\u0018\u0004 \u0003(\u000b26.google.protobuf.EnumDescriptorProto.EnumReservedRange\u0012\u0015\n\rreserved_name\u0018\u0005 \u0003(\t\u001a/\n\u0011EnumReservedRange\u0012\r\n\u0005start\u0018\u0001 \u0001(\u0005\u0012\u000b\n\u0003end\u0018\u0002 \u0001(\u0005\"l\n\u0018EnumValueDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006number\u0018\u0002 \u0001(\u0005\u00122\n\u0007options\u0018\u0003 \u0001(\u000b2!.google.protobuf.EnumValueOptions\"\u0090\u0001\n\u0016ServiceDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u00126\n\u0006method\u0018\u0002 \u0003(\u000b2&.google.protobuf.MethodDescriptorProto\u00120\n\u0007options\u0018\u0003 \u0001(\u000b2\u001f.google.protobuf.ServiceOptions\"Á\u0001\n\u0015MethodDescriptorProto\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0012\n\ninput_type\u0018\u0002 \u0001(\t\u0012\u0013\n\u000boutput_type\u0018\u0003 \u0001(\t\u0012/\n\u0007options\u0018\u0004 \u0001(\u000b2\u001e.google.protobuf.MethodOptions\u0012\u001f\n\u0010client_streaming\u0018\u0005 \u0001(\b:\u0005false\u0012\u001f\n\u0010server_streaming\u0018\u0006 \u0001(\b:\u0005false\"¥\u0006\n\u000bFileOptions\u0012\u0014\n\fjava_package\u0018\u0001 \u0001(\t\u0012\u001c\n\u0014java_outer_classname\u0018\b \u0001(\t\u0012\"\n\u0013java_multiple_files\u0018\n \u0001(\b:\u0005false\u0012)\n\u001djava_generate_equals_and_hash\u0018\u0014 \u0001(\bB\u0002\u0018\u0001\u0012%\n\u0016java_string_check_utf8\u0018\u001b \u0001(\b:\u0005false\u0012F\n\foptimize_for\u0018\t \u0001(\u000e2).google.protobuf.FileOptions.OptimizeMode:\u0005SPEED\u0012\u0012\n\ngo_package\u0018\u000b \u0001(\t\u0012\"\n\u0013cc_generic_services\u0018\u0010 \u0001(\b:\u0005false\u0012$\n\u0015java_generic_services\u0018\u0011 \u0001(\b:\u0005false\u0012\"\n\u0013py_generic_services\u0018\u0012 \u0001(\b:\u0005false\u0012#\n\u0014php_generic_services\u0018* \u0001(\b:\u0005false\u0012\u0019\n\ndeprecated\u0018\u0017 \u0001(\b:\u0005false\u0012\u001e\n\u0010cc_enable_arenas\u0018\u001f \u0001(\b:\u0004true\u0012\u0019\n\u0011objc_class_prefix\u0018$ \u0001(\t\u0012\u0018\n\u0010csharp_namespace\u0018% \u0001(\t\u0012\u0014\n\fswift_prefix\u0018' \u0001(\t\u0012\u0018\n\u0010php_class_prefix\u0018( \u0001(\t\u0012\u0015\n\rphp_namespace\u0018) \u0001(\t\u0012\u001e\n\u0016php_metadata_namespace\u0018, \u0001(\t\u0012\u0014\n\fruby_package\u0018- \u0001(\t\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption\":\n\fOptimizeMode\u0012\t\n\u0005SPEED\u0010\u0001\u0012\r\n\tCODE_SIZE\u0010\u0002\u0012\u0010\n\fLITE_RUNTIME\u0010\u0003*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b&\u0010'\"\u0084\u0002\n\u000eMessageOptions\u0012&\n\u0017message_set_wire_format\u0018\u0001 \u0001(\b:\u0005false\u0012.\n\u001fno_standard_descriptor_accessor\u0018\u0002 \u0001(\b:\u0005false\u0012\u0019\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005false\u0012\u0011\n\tmap_entry\u0018\u0007 \u0001(\b\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\u0004\u0010\u0005J\u0004\b\u0005\u0010\u0006J\u0004\b\u0006\u0010\u0007J\u0004\b\b\u0010\tJ\u0004\b\t\u0010\n\"¾\u0003\n\fFieldOptions\u0012:\n\u0005ctype\u0018\u0001 \u0001(\u000e2#.google.protobuf.FieldOptions.CType:\u0006STRING\u0012\u000e\n\u0006packed\u0018\u0002 \u0001(\b\u0012?\n\u0006jstype\u0018\u0006 \u0001(\u000e2$.google.protobuf.FieldOptions.JSType:\tJS_NORMAL\u0012\u0013\n\u0004lazy\u0018\u0005 \u0001(\b:\u0005false\u0012\u001e\n\u000funverified_lazy\u0018\u000f \u0001(\b:\u0005false\u0012\u0019\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005false\u0012\u0013\n\u0004weak\u0018\n \u0001(\b:\u0005false\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption\"/\n\u0005CType\u0012\n\n\u0006STRING\u0010\u0000\u0012\b\n\u0004CORD\u0010\u0001\u0012\u0010\n\fSTRING_PIECE\u0010\u0002\"5\n\u0006JSType\u0012\r\n\tJS_NORMAL\u0010\u0000\u0012\r\n\tJS_STRING\u0010\u0001\u0012\r\n\tJS_NUMBER\u0010\u0002*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\u0004\u0010\u0005\"^\n\fOneofOptions\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"\u0093\u0001\n\u000bEnumOptions\u0012\u0013\n\u000ballow_alias\u0018\u0002 \u0001(\b\u0012\u0019\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005false\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\u0005\u0010\u0006\"}\n\u0010EnumValueOptions\u0012\u0019\n\ndeprecated\u0018\u0001 \u0001(\b:\u0005false\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"{\n\u000eServiceOptions\u0012\u0019\n\ndeprecated\u0018! \u0001(\b:\u0005false\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"\u00ad\u0002\n\rMethodOptions\u0012\u0019\n\ndeprecated\u0018! \u0001(\b:\u0005false\u0012_\n\u0011idempotency_level\u0018\" \u0001(\u000e2/.google.protobuf.MethodOptions.IdempotencyLevel:\u0013IDEMPOTENCY_UNKNOWN\u0012C\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOption\"P\n\u0010IdempotencyLevel\u0012\u0017\n\u0013IDEMPOTENCY_UNKNOWN\u0010\u0000\u0012\u0013\n\u000fNO_SIDE_EFFECTS\u0010\u0001\u0012\u000e\n\nIDEMPOTENT\u0010\u0002*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"\u009e\u0002\n\u0013UninterpretedOption\u0012;\n\u0004name\u0018\u0002 \u0003(\u000b2-.google.protobuf.UninterpretedOption.NamePart\u0012\u0018\n\u0010identifier_value\u0018\u0003 \u0001(\t\u0012\u001a\n\u0012positive_int_value\u0018\u0004 \u0001(\u0004\u0012\u001a\n\u0012negative_int_value\u0018\u0005 \u0001(\u0003\u0012\u0014\n\fdouble_value\u0018\u0006 \u0001(\u0001\u0012\u0014\n\fstring_value\u0018\u0007 \u0001(\f\u0012\u0017\n\u000faggregate_value\u0018\b \u0001(\t\u001a3\n\bNamePart\u0012\u0011\n\tname_part\u0018\u0001 \u0002(\t\u0012\u0014\n\fis_extension\u0018\u0002 \u0002(\b\"Õ\u0001\n\u000eSourceCodeInfo\u0012:\n\blocation\u0018\u0001 \u0003(\u000b2(.google.protobuf.SourceCodeInfo.Location\u001a\u0086\u0001\n\bLocation\u0012\u0010\n\u0004path\u0018\u0001 \u0003(\u0005B\u0002\u0010\u0001\u0012\u0010\n\u0004span\u0018\u0002 \u0003(\u0005B\u0002\u0010\u0001\u0012\u0018\n\u0010leading_comments\u0018\u0003 \u0001(\t\u0012\u0019\n\u0011trailing_comments\u0018\u0004 \u0001(\t\u0012!\n\u0019leading_detached_comments\u0018\u0006 \u0003(\t\"§\u0001\n\u0011GeneratedCodeInfo\u0012A\n\nannotation\u0018\u0001 \u0003(\u000b2-.google.protobuf.GeneratedCodeInfo.Annotation\u001aO\n\nAnnotation\u0012\u0010\n\u0004path\u0018\u0001 \u0003(\u0005B\u0002\u0010\u0001\u0012\u0013\n\u000bsource_file\u0018\u0002 \u0001(\t\u0012\r\n\u0005begin\u0018\u0003 \u0001(\u0005\u0012\u000b\n\u0003end\u0018\u0004 \u0001(\u0005B~\n\u0013com.google.protobufB\u0010DescriptorProtosH\u0001Z-google.golang.org/protobuf/types/descriptorpbø\u0001\u0001¢\u0002\u0003GPBª\u0002\u001aGoogle.Protobuf.Reflection"}, new C4908q.h[0]);
        C4908q.b bVar = hVarS.q().get(0);
        I.f.a[] aVarArr = new I.f.a[bVar.s().size()];
        I.f.c[] cVarArr = new I.f.c[bVar.u().size()];
        C4908q.b bVar2 = hVarS.q().get(1);
        f55971a = bVar2;
        f55972b = new I.f(bVar2, new String[]{"Name", "Package", "Dependency", "PublicDependency", "WeakDependency", "MessageType", "EnumType", "Service", "Extension", "Options", "SourceCodeInfo", "Syntax"});
        C4908q.b bVar3 = hVarS.q().get(2);
        f55973c = bVar3;
        f55974d = new I.f(bVar3, new String[]{"Name", "Field", "Extension", "NestedType", "EnumType", "ExtensionRange", "OneofDecl", "Options", "ReservedRange", "ReservedName"});
        C4908q.b bVar4 = bVar3.t().get(0);
        f55975e = bVar4;
        f55976f = new I.f(bVar4, new String[]{"Start", "End", "Options"});
        C4908q.b bVar5 = bVar3.t().get(1);
        f55977g = bVar5;
        f55978h = new I.f(bVar5, new String[]{"Start", "End"});
        C4908q.b bVar6 = hVarS.q().get(3);
        f55979i = bVar6;
        f55980j = new I.f(bVar6, new String[]{"UninterpretedOption"});
        C4908q.b bVar7 = hVarS.q().get(4);
        f55981k = bVar7;
        l = new I.f(bVar7, new String[]{"Name", "Number", "Label", "Type", "TypeName", "Extendee", "DefaultValue", "OneofIndex", "JsonName", "Options", "Proto3Optional"});
        C4908q.b bVar8 = hVarS.q().get(5);
        f55982m = bVar8;
        f55983n = new I.f(bVar8, new String[]{"Name", "Options"});
        C4908q.b bVar9 = hVarS.q().get(6);
        f55984o = bVar9;
        f55985p = new I.f(bVar9, new String[]{"Name", "Value", "Options", "ReservedRange", "ReservedName"});
        C4908q.b bVar10 = bVar9.t().get(0);
        f55986q = bVar10;
        f55987r = new I.f(bVar10, new String[]{"Start", "End"});
        C4908q.b bVar11 = hVarS.q().get(7);
        f55988s = bVar11;
        f55989t = new I.f(bVar11, new String[]{"Name", "Number", "Options"});
        C4908q.b bVar12 = hVarS.q().get(8);
        f55990u = bVar12;
        f55991v = new I.f(bVar12, new String[]{"Name", "Method", "Options"});
        C4908q.b bVar13 = hVarS.q().get(9);
        w = bVar13;
        f55992x = new I.f(bVar13, new String[]{"Name", "InputType", "OutputType", "Options", "ClientStreaming", "ServerStreaming"});
        C4908q.b bVar14 = hVarS.q().get(10);
        f55993y = bVar14;
        f55994z = new I.f(bVar14, new String[]{"JavaPackage", "JavaOuterClassname", "JavaMultipleFiles", "JavaGenerateEqualsAndHash", "JavaStringCheckUtf8", "OptimizeFor", "GoPackage", "CcGenericServices", "JavaGenericServices", "PyGenericServices", "PhpGenericServices", "Deprecated", "CcEnableArenas", "ObjcClassPrefix", "CsharpNamespace", "SwiftPrefix", "PhpClassPrefix", "PhpNamespace", "PhpMetadataNamespace", "RubyPackage", "UninterpretedOption"});
        C4908q.b bVar15 = hVarS.q().get(11);
        f55949A = bVar15;
        f55950B = new I.f(bVar15, new String[]{"MessageSetWireFormat", "NoStandardDescriptorAccessor", "Deprecated", "MapEntry", "UninterpretedOption"});
        C4908q.b bVar16 = hVarS.q().get(12);
        f55951C = bVar16;
        f55952D = new I.f(bVar16, new String[]{"Ctype", "Packed", "Jstype", "Lazy", "UnverifiedLazy", "Deprecated", "Weak", "UninterpretedOption"});
        C4908q.b bVar17 = hVarS.q().get(13);
        f55953E = bVar17;
        f55954F = new I.f(bVar17, new String[]{"UninterpretedOption"});
        C4908q.b bVar18 = hVarS.q().get(14);
        f55955G = bVar18;
        f55956H = new I.f(bVar18, new String[]{"AllowAlias", "Deprecated", "UninterpretedOption"});
        C4908q.b bVar19 = hVarS.q().get(15);
        f55957I = bVar19;
        f55958J = new I.f(bVar19, new String[]{"Deprecated", "UninterpretedOption"});
        C4908q.b bVar20 = hVarS.q().get(16);
        f55959K = bVar20;
        f55960L = new I.f(bVar20, new String[]{"Deprecated", "UninterpretedOption"});
        C4908q.b bVar21 = hVarS.q().get(17);
        f55961M = bVar21;
        f55962N = new I.f(bVar21, new String[]{"Deprecated", "IdempotencyLevel", "UninterpretedOption"});
        C4908q.b bVar22 = hVarS.q().get(18);
        f55963O = bVar22;
        f55964P = new I.f(bVar22, new String[]{"Name", "IdentifierValue", "PositiveIntValue", "NegativeIntValue", "DoubleValue", "StringValue", "AggregateValue"});
        C4908q.b bVar23 = bVar22.t().get(0);
        f55965Q = bVar23;
        f55966R = new I.f(bVar23, new String[]{"NamePart", "IsExtension"});
        C4908q.b bVar24 = hVarS.q().get(19);
        f55967S = bVar24;
        f55968T = new I.f(bVar24, new String[]{PlayerHttpDataSource.LOCATION_HEADER});
        C4908q.b bVar25 = bVar24.t().get(0);
        f55969U = bVar25;
        f55970V = new I.f(bVar25, new String[]{"Path", "Span", "LeadingComments", "TrailingComments", "LeadingDetachedComments"});
        C4908q.b bVar26 = hVarS.q().get(20);
        I.f.a[] aVarArr2 = new I.f.a[bVar26.s().size()];
        I.f.c[] cVarArr2 = new I.f.c[bVar26.u().size()];
        C4908q.b bVar27 = bVar26.t().get(0);
        I.f.a[] aVarArr3 = new I.f.a[bVar27.s().size()];
        I.f.c[] cVarArr3 = new I.f.c[bVar27.u().size()];
    }
}
