package P0;

import F.C;
import J3.C1336f;
import T0.I;
import T0.InterfaceC2346n;
import T0.J;
import android.graphics.Rect;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import p291o1.C5571k;
import p291o1.E;
import p447w1.B;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.C6562q;
import p447w1.D;
import p447w1.K;
import p447w1.t;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends j implements t, InterfaceC2346n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f15249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f15250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f15251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p467x1.d f15252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f15254f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AutofillId f15255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C f15256h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15257j;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15258a;

        static {
            int[] iArr = new int[p487y1.a.values().length];
            try {
                iArr[p487y1.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p487y1.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15258a = iArr;
        }
    }

    public b(q qVar, B b10, androidx.compose.ui.platform.a aVar, p467x1.d dVar, String str) {
        this.f15249a = qVar;
        this.f15250b = b10;
        this.f15251c = aVar;
        this.f15252d = dVar;
        this.f15253e = str;
        aVar.setImportantForAutofill(1);
        AutofillId autofillId = aVar.getAutofillId();
        if (autofillId == null) {
            throw C1336f.a("Required value was null.");
        }
        this.f15255g = autofillId;
        this.f15256h = new C((Object) null);
    }

    @Override // T0.InterfaceC2346n
    public final void a(I i10, J j10) {
        E eG;
        C6562q c6562qU;
        E eG2;
        C6562q c6562qU2;
        if (i10 != null && (eG2 = C5571k.g(i10)) != null && (c6562qU2 = eG2.u()) != null) {
            K<C6546a<p308oi.l<C7015c, Boolean>>> k10 = C6561p.f80159g;
            F.K<K<?>, Object> k11 = c6562qU2.f80178a;
            if (k11.a(k10) || k11.a(C6561p.f80160h)) {
                this.f15249a.f15276a.notifyViewExited(this.f15251c, eG2.f66480b);
            }
        }
        if (j10 == null || (eG = C5571k.g(j10)) == null || (c6562qU = eG.u()) == null) {
            return;
        }
        K<C6546a<p308oi.l<C7015c, Boolean>>> k12 = C6561p.f80159g;
        F.K<K<?>, Object> k13 = c6562qU.f80178a;
        if (k13.a(k12) || k13.a(C6561p.f80160h)) {
            int i11 = eG.f66480b;
            this.f15252d.f82750a.e(i11, new c(this, i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    @Override // p447w1.t
    public final void b(E e10, C6562q c6562q) {
        boolean z10;
        Boolean bool;
        C7015c c7015c;
        C7015c c7015c2;
        C6562q c6562qU = e10.u();
        int i10 = e10.f66480b;
        String str = (c6562q == null || (c7015c2 = (C7015c) p447w1.r.a(c6562q, D.f80054E)) == null) ? null : c7015c2.f86347b;
        String str2 = (c6562qU == null || (c7015c = (C7015c) p447w1.r.a(c6562qU, D.f80054E)) == null) ? null : c7015c.f86347b;
        q qVar = this.f15249a;
        boolean z11 = false;
        androidx.compose.ui.platform.a aVar = this.f15251c;
        if (str != str2) {
            if (str == null) {
                qVar.b(aVar, i10, true);
            } else if (str2 == null) {
                qVar.b(aVar, i10, false);
            } else if (kotlin.jvm.internal.l.c((m) p447w1.r.a(c6562qU, D.f80082r), m.a.f15268a)) {
                qVar.a(aVar, i10, AutofillValue.forText(str2));
            }
        }
        p487y1.a aVar2 = c6562q != null ? (p487y1.a) p447w1.r.a(c6562q, D.f80059J) : null;
        p487y1.a aVar3 = c6562qU != null ? (p487y1.a) p447w1.r.a(c6562qU, D.f80059J) : null;
        if (aVar2 != aVar3) {
            if (aVar2 == null) {
                qVar.b(aVar, i10, true);
            } else if (aVar3 == null) {
                qVar.b(aVar, i10, false);
            } else if (kotlin.jvm.internal.l.c((m) p447w1.r.a(c6562qU, D.f80082r), m.a.f15269b)) {
                int i11 = a.f15258a[aVar3.ordinal()];
                if (i11 != 1) {
                    bool = i11 != 2 ? null : Boolean.FALSE;
                } else {
                    bool = Boolean.TRUE;
                }
                if (bool != null) {
                    qVar.a(aVar, i10, AutofillValue.forToggle(bool.booleanValue()));
                }
            }
        }
        p pVar = c6562q != null ? (p) p447w1.r.a(c6562q, D.f80083s) : null;
        p pVar2 = c6562qU != null ? (p) p447w1.r.a(c6562qU, D.f80083s) : null;
        if (!kotlin.jvm.internal.l.c(pVar, pVar2)) {
            if (pVar == null) {
                qVar.b(aVar, i10, true);
            } else if (pVar2 == null) {
                qVar.b(aVar, i10, false);
            } else {
                qVar.a(aVar, i10, ((g) pVar2).f15265a);
            }
        }
        if (c6562q == null) {
            z10 = false;
        } else if (c6562q.f80178a.a(D.f80081q)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6562qU != null) {
            if (c6562qU.f80178a.a(D.f80081q)) {
                z11 = true;
            }
        }
        if (z10 != z11) {
            C c10 = this.f15256h;
            if (z11) {
                c10.b(i10);
            } else {
                c10.e(i10);
            }
        }
    }
}
