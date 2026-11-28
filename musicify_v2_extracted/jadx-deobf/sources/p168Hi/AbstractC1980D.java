package p168Hi;

import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p106Ei.AbstractC1160p;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p333Pi.C4672e;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23578g0;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;

/* JADX INFO: renamed from: Hi.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1980D extends AbstractC2028t implements InterfaceC1168v {

    /* JADX INFO: renamed from: H */
    public boolean f6389H;

    /* JADX INFO: renamed from: L */
    public boolean f6390L;

    /* JADX INFO: renamed from: M */
    public boolean f6391M;

    /* JADX INFO: renamed from: Q */
    public boolean f6392Q;

    /* JADX INFO: renamed from: T */
    public boolean f6393T;

    /* JADX INFO: renamed from: U */
    public boolean f6394U;

    /* JADX INFO: renamed from: V */
    public boolean f6395V;

    /* JADX INFO: renamed from: W */
    public boolean f6396W;

    /* JADX INFO: renamed from: X */
    public boolean f6397X;

    /* JADX INFO: renamed from: Y */
    public boolean f6398Y;

    /* JADX INFO: renamed from: Z */
    public boolean f6399Z;

    /* JADX INFO: renamed from: a0 */
    public Collection<? extends InterfaceC1168v> f6400a0;

    /* JADX INFO: renamed from: b0 */
    public volatile C1978B f6401b0;

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC1168v f6402c0;

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC1132b.a f6403d0;

    /* JADX INFO: renamed from: e */
    public List<InterfaceC1143g0> f6404e;

    /* JADX INFO: renamed from: e0 */
    public InterfaceC1168v f6405e0;

    /* JADX INFO: renamed from: f */
    public List<InterfaceC1157n0> f6406f;

    /* JADX INFO: renamed from: f0 */
    public Map<InterfaceC1130a.a<?>, Object> f6407f0;

    /* JADX INFO: renamed from: g */
    public AbstractC23607z f6408g;

    /* JADX INFO: renamed from: h */
    public List<InterfaceC1127X> f6409h;

    /* JADX INFO: renamed from: j */
    public C1998W f6410j;

    /* JADX INFO: renamed from: k */
    public InterfaceC1127X f6411k;

    /* JADX INFO: renamed from: l */
    public EnumC1106B f6412l;

    /* JADX INFO: renamed from: x */
    public AbstractC1164r f6413x;

    /* JADX INFO: renamed from: y */
    public boolean f6414y;

    /* JADX INFO: renamed from: Hi.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC1168v.a<InterfaceC1168v> {

        /* JADX INFO: renamed from: a */
        public AbstractC23578g0 f6415a;

        /* JADX INFO: renamed from: b */
        public InterfaceC1150k f6416b;

        /* JADX INFO: renamed from: c */
        public EnumC1106B f6417c;

        /* JADX INFO: renamed from: d */
        public AbstractC1164r f6418d;

        /* JADX INFO: renamed from: e */
        public InterfaceC1168v f6419e;

        /* JADX INFO: renamed from: f */
        public InterfaceC1132b.a f6420f;

        /* JADX INFO: renamed from: g */
        public List<InterfaceC1157n0> f6421g;

        /* JADX INFO: renamed from: h */
        public final List<InterfaceC1127X> f6422h;

        /* JADX INFO: renamed from: i */
        public C1998W f6423i;

        /* JADX INFO: renamed from: j */
        public InterfaceC1127X f6424j;

        /* JADX INFO: renamed from: k */
        public AbstractC23607z f6425k;

        /* JADX INFO: renamed from: l */
        public C18167f f6426l;

        /* JADX INFO: renamed from: m */
        public boolean f6427m;

        /* JADX INFO: renamed from: n */
        public boolean f6428n;

        /* JADX INFO: renamed from: o */
        public boolean f6429o;

        /* JADX INFO: renamed from: p */
        public boolean f6430p;

        /* JADX INFO: renamed from: q */
        public boolean f6431q;

        /* JADX INFO: renamed from: r */
        public C10085x f6432r;

        /* JADX INFO: renamed from: s */
        public InterfaceC1441g f6433s;

        /* JADX INFO: renamed from: t */
        public boolean f6434t;

        /* JADX INFO: renamed from: u */
        public final LinkedHashMap f6435u;

        /* JADX INFO: renamed from: v */
        public Boolean f6436v;

        /* JADX INFO: renamed from: w */
        public boolean f6437w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AbstractC1980D f6438x;

        public a(AbstractC1980D abstractC1980D, AbstractC23578g0 abstractC23578g0, InterfaceC1150k interfaceC1150k, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, InterfaceC1132b.a aVar, List list, List list2, C1998W c1998w, AbstractC23607z abstractC23607z) {
            if (abstractC23578g0 == null) {
                m3284s(0);
                throw null;
            }
            if (interfaceC1150k == null) {
                m3284s(1);
                throw null;
            }
            if (enumC1106B == null) {
                m3284s(2);
                throw null;
            }
            if (abstractC1164r == null) {
                m3284s(3);
                throw null;
            }
            if (aVar == null) {
                m3284s(4);
                throw null;
            }
            if (list == null) {
                m3284s(5);
                throw null;
            }
            if (list2 == null) {
                m3284s(6);
                throw null;
            }
            if (abstractC23607z == null) {
                m3284s(7);
                throw null;
            }
            this.f6438x = abstractC1980D;
            this.f6419e = null;
            this.f6424j = abstractC1980D.f6411k;
            this.f6427m = true;
            this.f6428n = false;
            this.f6429o = false;
            this.f6430p = false;
            this.f6431q = abstractC1980D.f6395V;
            this.f6432r = null;
            this.f6433s = null;
            this.f6434t = abstractC1980D.f6396W;
            this.f6435u = new LinkedHashMap();
            this.f6436v = null;
            this.f6437w = false;
            this.f6415a = abstractC23578g0;
            this.f6416b = interfaceC1150k;
            this.f6417c = enumC1106B;
            this.f6418d = abstractC1164r;
            this.f6420f = aVar;
            this.f6421g = list;
            this.f6422h = list2;
            this.f6423i = c1998w;
            this.f6425k = abstractC23607z;
            this.f6426l = null;
        }

        /* JADX INFO: renamed from: s */
        public static /* synthetic */ void m3284s(int i10) {
            String str;
            int i11;
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    i11 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i11 = 3;
                    break;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = "name";
                    break;
                case 19:
                case 21:
                    objArr[0] = InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS;
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i10) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i10) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i10) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC1168v.a mo1971a(List list) {
            this.f6421g = list;
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC1168v.a mo1972b() {
            this.f6434t = true;
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        public final InterfaceC1168v build() {
            return this.f6438x.mo1243O0(this);
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: c */
        public final InterfaceC1168v.a mo1973c() {
            this.f6427m = false;
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: d */
        public final InterfaceC1168v.a mo1974d() {
            this.f6432r = C10085x.f36819a;
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: e */
        public final InterfaceC1168v.a mo1975e(InterfaceC1441g interfaceC1441g) {
            if (interfaceC1441g != null) {
                this.f6433s = interfaceC1441g;
                return this;
            }
            m3284s(35);
            throw null;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: f */
        public final InterfaceC1168v.a mo1976f() {
            this.f6431q = true;
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: g */
        public final InterfaceC1168v.a mo1977g(InterfaceC1127X interfaceC1127X) {
            this.f6424j = interfaceC1127X;
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: h */
        public final InterfaceC1168v.a mo1978h(InterfaceC1132b.a aVar) {
            if (aVar != null) {
                this.f6420f = aVar;
                return this;
            }
            m3284s(14);
            throw null;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: i */
        public final InterfaceC1168v.a mo1979i(InterfaceC1136d interfaceC1136d) {
            this.f6419e = interfaceC1136d;
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: j */
        public final InterfaceC1168v.a mo1980j() {
            this.f6429o = true;
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: k */
        public final InterfaceC1168v.a mo1981k(InterfaceC1138e interfaceC1138e) {
            if (interfaceC1138e != null) {
                this.f6416b = interfaceC1138e;
                return this;
            }
            m3284s(8);
            throw null;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: l */
        public final InterfaceC1168v.a mo1982l() {
            this.f6435u.put(C4672e.f15686j0, Boolean.TRUE);
            return this;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: m */
        public final InterfaceC1168v.a mo1983m(AbstractC23578g0 abstractC23578g0) {
            if (abstractC23578g0 != null) {
                this.f6415a = abstractC23578g0;
                return this;
            }
            m3284s(37);
            throw null;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: n */
        public final InterfaceC1168v.a mo1984n(AbstractC23607z abstractC23607z) {
            if (abstractC23607z != null) {
                this.f6425k = abstractC23607z;
                return this;
            }
            m3284s(23);
            throw null;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: o */
        public final InterfaceC1168v.a mo1985o(C18167f c18167f) {
            if (c18167f != null) {
                this.f6426l = c18167f;
                return this;
            }
            m3284s(17);
            throw null;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: p */
        public final InterfaceC1168v.a mo1986p(AbstractC1164r abstractC1164r) {
            if (abstractC1164r != null) {
                this.f6418d = abstractC1164r;
                return this;
            }
            m3284s(12);
            throw null;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: q */
        public final InterfaceC1168v.a mo1987q(EnumC1106B enumC1106B) {
            if (enumC1106B != null) {
                this.f6417c = enumC1106B;
                return this;
            }
            m3284s(10);
            throw null;
        }

        @Override // p106Ei.InterfaceC1168v.a
        /* JADX INFO: renamed from: r */
        public final InterfaceC1168v.a mo1988r() {
            this.f6428n = true;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1980D(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        super(interfaceC1150k, interfaceC1441g, c18167f, interfaceC1133b0);
        if (interfaceC1150k == null) {
            m3274I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3274I0(1);
            throw null;
        }
        if (c18167f == null) {
            m3274I0(2);
            throw null;
        }
        if (aVar == null) {
            m3274I0(3);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3274I0(4);
            throw null;
        }
        this.f6413x = C1162q.f3468i;
        this.f6414y = false;
        this.f6389H = false;
        this.f6390L = false;
        this.f6391M = false;
        this.f6392Q = false;
        this.f6393T = false;
        this.f6394U = false;
        this.f6395V = false;
        this.f6396W = false;
        this.f6397X = false;
        this.f6398Y = true;
        this.f6399Z = false;
        this.f6400a0 = null;
        this.f6401b0 = null;
        this.f6405e0 = null;
        this.f6407f0 = null;
        this.f6402c0 = interfaceC1168v == null ? this : interfaceC1168v;
        this.f6403d0 = aVar;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3274I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i11 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: P0 */
    public static ArrayList m3275P0(InterfaceC1168v interfaceC1168v, List list, C23586k0 c23586k0, boolean z10, boolean z11, boolean[] zArr) {
        InterfaceC1150k aVar;
        if (list == null) {
            m3274I0(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) it.next();
            AbstractC23607z type = interfaceC1157n0.getType();
            EnumC23596p0 enumC23596p0 = EnumC23596p0.IN_VARIANCE;
            AbstractC23607z abstractC23607zM29941j = c23586k0.m29941j(type, enumC23596p0);
            AbstractC23607z abstractC23607zMo1907t0 = interfaceC1157n0.mo1907t0();
            AbstractC23607z abstractC23607zM29941j2 = abstractC23607zMo1907t0 == null ? null : c23586k0.m29941j(abstractC23607zMo1907t0, enumC23596p0);
            if (abstractC23607zM29941j == null) {
                return null;
            }
            if ((abstractC23607zM29941j != interfaceC1157n0.getType() || abstractC23607zMo1907t0 != abstractC23607zM29941j2) && zArr != null) {
                zArr[0] = true;
            }
            C1979C c1979c = interfaceC1157n0 instanceof C2011e0.a ? new C1979C((List) ((C2011e0.a) interfaceC1157n0).f6557x.getValue(), 0) : null;
            InterfaceC1157n0 interfaceC1157n1 = z10 ? null : interfaceC1157n0;
            int index = interfaceC1157n0.getIndex();
            InterfaceC1441g annotations = interfaceC1157n0.getAnnotations();
            C18167f name = interfaceC1157n0.getName();
            boolean zMo1908z0 = interfaceC1157n0.mo1908z0();
            boolean zMo1905p0 = interfaceC1157n0.mo1905p0();
            boolean zMo1904m0 = interfaceC1157n0.mo1904m0();
            InterfaceC1133b0 source = z11 ? interfaceC1157n0.mo1225h() : InterfaceC1133b0.f3439a;
            C19981l.m26525g(annotations, "annotations");
            C19981l.m26525g(name, "name");
            C19981l.m26525g(source, "source");
            if (c1979c == null) {
                aVar = new C2011e0(interfaceC1168v, interfaceC1157n1, index, annotations, name, abstractC23607zM29941j, zMo1908z0, zMo1905p0, zMo1904m0, abstractC23607zM29941j2, source);
            } else {
                aVar = new C2011e0.a(interfaceC1168v, interfaceC1157n1, index, annotations, name, abstractC23607zM29941j, zMo1908z0, zMo1905p0, zMo1904m0, abstractC23607zM29941j2, source, c1979c);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    @Override // p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: B0 */
    public final boolean mo1967B0() {
        return this.f6395V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: C0 */
    public void mo1859C0(Collection<? extends InterfaceC1132b> collection) {
        if (collection == 0) {
            m3274I0(17);
            throw null;
        }
        this.f6400a0 = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1168v) it.next()).mo1968E0()) {
                this.f6396W = true;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public boolean mo1241D() {
        return this.f6392Q;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return interfaceC1154m.mo1899k(this, d10);
    }

    @Override // p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: E0 */
    public final boolean mo1968E0() {
        return this.f6396W;
    }

    @Override // p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: F0 */
    public InterfaceC1168v.a<? extends InterfaceC1168v> mo1969F0() {
        return m3279R0(C23586k0.f78817b);
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: L */
    public final InterfaceC1127X mo1852L() {
        return this.f6411k;
    }

    @Override // p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1168v mo1860E(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, AbstractC1160p abstractC1160p, InterfaceC1132b.a aVar) {
        InterfaceC1168v interfaceC1168vBuild = mo1969F0().mo1981k(interfaceC1138e).mo1987q(enumC1106B).mo1986p(abstractC1160p).mo1978h(aVar).mo1973c().build();
        if (interfaceC1168vBuild != null) {
            return interfaceC1168vBuild;
        }
        m3274I0(26);
        throw null;
    }

    /* JADX INFO: renamed from: N0 */
    public abstract AbstractC1980D mo1242N0(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f);

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: O */
    public final InterfaceC1127X mo1853O() {
        return this.f6410j;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v21 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: boolean[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v45 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v46 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v52 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v52 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v53 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v53 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v16 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r0v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v21 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: boolean[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r1v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r1v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v45 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r1v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v46 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r1v52 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v52 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r1v53 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v53 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r3v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v16 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r4v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    /* JADX INFO: renamed from: O0 */
    public p168Hi.AbstractC1980D mo1243O0(p168Hi.AbstractC1980D.a r21) {
        /*
            Method dump skipped, instruction units count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p168Hi.AbstractC1980D.mo1243O0(Hi.D$a):Hi.D");
    }

    /* JADX INFO: renamed from: Q0 */
    public void mo3278Q0(C1998W c1998w, InterfaceC1127X interfaceC1127X, List list, List list2, List list3, AbstractC23607z abstractC23607z, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r) {
        if (list == null) {
            m3274I0(5);
            throw null;
        }
        if (list2 == null) {
            m3274I0(6);
            throw null;
        }
        if (list3 == null) {
            m3274I0(7);
            throw null;
        }
        if (abstractC1164r == null) {
            m3274I0(8);
            throw null;
        }
        this.f6404e = C10083v.m14426M0(list2);
        this.f6406f = C10083v.m14426M0(list3);
        this.f6408g = abstractC23607z;
        this.f6412l = enumC1106B;
        this.f6413x = abstractC1164r;
        this.f6410j = c1998w;
        this.f6411k = interfaceC1127X;
        this.f6409h = list;
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) list2.get(i10);
            if (interfaceC1143g0.getIndex() != i10) {
                throw new IllegalStateException(interfaceC1143g0 + " index is " + interfaceC1143g0.getIndex() + " but position is " + i10);
            }
        }
        for (int i11 = 0; i11 < list3.size(); i11++) {
            InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) list3.get(i11);
            if (interfaceC1157n0.getIndex() != i11) {
                throw new IllegalStateException(interfaceC1157n0 + "index is " + interfaceC1157n0.getIndex() + " but position is " + i11);
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final a m3279R0(C23586k0 c23586k0) {
        if (c23586k0 != null) {
            return new a(this, c23586k0.m29939g(), mo1223d(), mo1231p(), getVisibility(), getKind(), mo1855g(), mo1858w0(), this.f6410j, getReturnType());
        }
        m3274I0(24);
        throw null;
    }

    /* JADX INFO: renamed from: S0 */
    public final <V> void m3280S0(InterfaceC1130a.a<V> aVar, Object obj) {
        if (this.f6407f0 == null) {
            this.f6407f0 = new LinkedHashMap();
        }
        this.f6407f0.put(aVar, obj);
    }

    /* JADX INFO: renamed from: T0 */
    public void mo3281T0(boolean z10) {
        this.f6398Y = z10;
    }

    /* JADX INFO: renamed from: U0 */
    public void mo3282U0(boolean z10) {
        this.f6399Z = z10;
    }

    /* JADX INFO: renamed from: V0 */
    public final void m3283V0(AbstractC23547H abstractC23547H) {
        if (abstractC23547H != null) {
            this.f6408g = abstractC23547H;
        } else {
            m3274I0(11);
            throw null;
        }
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: X */
    public final boolean mo1220X() {
        return this.f6394U;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: e0 */
    public boolean mo1854e0() {
        return this.f6399Z;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC1157n0> mo1855g() {
        List<InterfaceC1157n0> list = this.f6406f;
        if (list != null) {
            return list;
        }
        m3274I0(19);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g0 */
    public <V> V mo1856g0(InterfaceC1130a.a<V> aVar) {
        Map<InterfaceC1130a.a<?>, Object> map = this.f6407f0;
        if (map == null) {
            return null;
        }
        return (V) map.get(aVar);
    }

    @Override // p106Ei.InterfaceC1132b
    public final InterfaceC1132b.a getKind() {
        InterfaceC1132b.a aVar = this.f6403d0;
        if (aVar != null) {
            return aVar;
        }
        m3274I0(21);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    public AbstractC23607z getReturnType() {
        return this.f6408g;
    }

    @Override // p106Ei.InterfaceC1130a
    public final List<InterfaceC1143g0> getTypeParameters() {
        List<InterfaceC1143g0> list = this.f6404e;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        AbstractC1164r abstractC1164r = this.f6413x;
        if (abstractC1164r != null) {
            return abstractC1164r;
        }
        m3274I0(16);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: h0 */
    public final boolean mo1226h0() {
        return this.f6393T;
    }

    public boolean isExternal() {
        return this.f6390L;
    }

    @Override // p106Ei.InterfaceC1168v
    public final boolean isInfix() {
        if (this.f6389H) {
            return true;
        }
        Iterator<? extends InterfaceC1132b> it = mo1846a().mo1857k().iterator();
        while (it.hasNext()) {
            if (((InterfaceC1168v) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f6391M;
    }

    @Override // p106Ei.InterfaceC1168v
    public final boolean isOperator() {
        if (this.f6414y) {
            return true;
        }
        Iterator<? extends InterfaceC1132b> it = mo1846a().mo1857k().iterator();
        while (it.hasNext()) {
            if (((InterfaceC1168v) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    @Override // p106Ei.InterfaceC1168v
    public boolean isSuspend() {
        return this.f6397X;
    }

    @Override // p106Ei.InterfaceC1132b, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    public Collection<? extends InterfaceC1168v> mo1857k() {
        C1978B c1978b = this.f6401b0;
        if (c1978b != null) {
            this.f6400a0 = c1978b.invoke();
            this.f6401b0 = null;
        }
        Collection<? extends InterfaceC1168v> collection = this.f6400a0;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        m3274I0(14);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        EnumC1106B enumC1106B = this.f6412l;
        if (enumC1106B != null) {
            return enumC1106B;
        }
        m3274I0(15);
        throw null;
    }

    @Override // p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: q0 */
    public final InterfaceC1168v mo1970q0() {
        return this.f6405e0;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: w0 */
    public final List<InterfaceC1127X> mo1858w0() {
        List<InterfaceC1127X> list = this.f6409h;
        if (list != null) {
            return list;
        }
        m3274I0(13);
        throw null;
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public InterfaceC1168v mo1847b(C23586k0 c23586k0) {
        if (c23586k0 == null) {
            m3274I0(22);
            throw null;
        }
        if (c23586k0.f78818a.mo25163e()) {
            return this;
        }
        a aVarM3279R0 = m3279R0(c23586k0);
        aVarM3279R0.f6419e = mo1846a();
        aVarM3279R0.f6429o = true;
        aVarM3279R0.f6437w = true;
        return aVarM3279R0.f6438x.mo1243O0(aVarM3279R0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [Ei.v] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public InterfaceC1168v mo1846a() {
        InterfaceC1168v interfaceC1168v = this.f6402c0;
        ?? Mo1846a = this;
        if (interfaceC1168v != this) {
            Mo1846a = interfaceC1168v.mo1846a();
        }
        if (Mo1846a != 0) {
            return Mo1846a;
        }
        m3274I0(20);
        throw null;
    }
}
