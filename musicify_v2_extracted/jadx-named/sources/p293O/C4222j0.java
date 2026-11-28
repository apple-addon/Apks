package p293O;

import bi.C10083v;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p419U0.C6543c;
import p476Wi.C7508v;
import p630f1.C18355b;
import p630f1.C18356c;
import p679hi.InterfaceC18961a;
import p683i1.C19047I;
import p786o1.C21008k;

/* JADX INFO: renamed from: O.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4222j0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC4180T f14225a;

    /* JADX INFO: renamed from: b */
    public a.C25994a f14226b;

    /* JADX INFO: renamed from: c */
    public a.d f14227c;

    /* JADX INFO: renamed from: d */
    public a.c f14228d;

    /* JADX INFO: renamed from: e */
    public a.b f14229e;

    /* JADX INFO: renamed from: f */
    public a f14230f;

    /* JADX INFO: renamed from: g */
    public C7508v f14231g;

    /* JADX INFO: renamed from: h */
    public long f14232h = 9205357640488583168L;

    /* JADX INFO: renamed from: i */
    public C4265x1 f14233i;

    /* JADX INFO: renamed from: j */
    public final C4225k0 f14234j;

    /* JADX INFO: renamed from: k */
    public final C4148C0 f14235k;

    /* JADX INFO: renamed from: l */
    public long f14236l;

    /* JADX INFO: renamed from: O.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: O.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25994a extends a {

            /* JADX INFO: renamed from: a */
            public EnumC25995a f14237a;

            /* JADX INFO: renamed from: b */
            public boolean f14238b;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: renamed from: O.j0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class EnumC25995a {
                private static final /* synthetic */ InterfaceC18961a $ENTRIES;
                private static final /* synthetic */ EnumC25995a[] $VALUES;

                /* JADX INFO: renamed from: No */
                public static final EnumC25995a f14239No;
                public static final EnumC25995a NotInitialized;
                public static final EnumC25995a Yes;

                static {
                    EnumC25995a enumC25995a = new EnumC25995a("Yes", 0);
                    Yes = enumC25995a;
                    EnumC25995a enumC25995a2 = new EnumC25995a("No", 1);
                    f14239No = enumC25995a2;
                    EnumC25995a enumC25995a3 = new EnumC25995a("NotInitialized", 2);
                    NotInitialized = enumC25995a3;
                    EnumC25995a[] enumC25995aArr = {enumC25995a, enumC25995a2, enumC25995a3};
                    $VALUES = enumC25995aArr;
                    $ENTRIES = C17167h0.m21477e(enumC25995aArr);
                }

                public EnumC25995a() {
                    throw null;
                }

                public static EnumC25995a valueOf(String str) {
                    return (EnumC25995a) Enum.valueOf(EnumC25995a.class, str);
                }

                public static EnumC25995a[] values() {
                    return (EnumC25995a[]) $VALUES.clone();
                }
            }

            public C25994a() {
                this(0);
            }

            public C25994a(int i10) {
                this.f14237a = EnumC25995a.NotInitialized;
                this.f14238b = false;
            }
        }

        /* JADX INFO: renamed from: O.j0$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public C18356c f14240a;

            /* JADX INFO: renamed from: b */
            public long f14241b;
        }

        /* JADX INFO: renamed from: O.j0$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {

            /* JADX INFO: renamed from: a */
            public C18356c f14242a;

            /* JADX INFO: renamed from: b */
            public long f14243b;

            /* JADX INFO: renamed from: c */
            public boolean f14244c;
        }

        /* JADX INFO: renamed from: O.j0$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends a {

            /* JADX INFO: renamed from: a */
            public long f14245a;
        }
    }

    /* JADX INFO: renamed from: O.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14246a;

        static {
            int[] iArr = new int[a.C25994a.EnumC25995a.values().length];
            try {
                iArr[a.C25994a.EnumC25995a.NotInitialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14246a = iArr;
        }
    }

    public C4222j0(AbstractC4180T abstractC4180T) {
        this.f14225a = abstractC4180T;
        C4225k0 c4225k0 = new C4225k0();
        c4225k0.f14249b = new ArrayList();
        this.f14234j = c4225k0;
        C4148C0 c4148c0 = new C4148C0();
        c4148c0.f13889b = new ArrayList();
        this.f14235k = c4148c0;
        this.f14236l = 0L;
    }

    /* JADX INFO: renamed from: c */
    public static void m6374c(C4222j0 c4222j0, C18356c c18356c, long j10, long j11, int i10) {
        if ((i10 & 4) != 0) {
            j11 = 0;
        }
        a.c cVar = c4222j0.f14228d;
        if (cVar == null) {
            cVar = new a.c();
            cVar.f14242a = null;
            cVar.f14243b = Long.MAX_VALUE;
            cVar.f14244c = false;
            c4222j0.f14228d = cVar;
        }
        cVar.f14242a = c18356c;
        cVar.f14243b = j10;
        C4265x1 c4265x1 = c4222j0.f14233i;
        AbstractC4180T abstractC4180T = c4222j0.f14225a;
        if (c4265x1 == null) {
            c4222j0.f14233i = new C4265x1(abstractC4180T.f14031Q);
        } else {
            c4265x1.f14494a = abstractC4180T.f14031Q;
            c4265x1.f14495b = j11;
        }
        cVar.f14244c = false;
        c4222j0.f14230f = cVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m6375a() {
        a.C25994a c25994a = this.f14226b;
        if (c25994a == null) {
            c25994a = new a.C25994a(0);
            this.f14226b = c25994a;
        }
        c25994a.f14237a = a.C25994a.EnumC25995a.NotInitialized;
        c25994a.f14238b = false;
        this.f14230f = c25994a;
    }

    /* JADX INFO: renamed from: b */
    public final void m6376b(C18356c c18356c, long j10, C4265x1 c4265x1) {
        a.b bVar = this.f14229e;
        if (bVar == null) {
            bVar = new a.b();
            bVar.f14240a = null;
            bVar.f14241b = Long.MAX_VALUE;
            this.f14229e = bVar;
        }
        bVar.f14240a = c18356c;
        bVar.f14241b = j10;
        c4265x1.f14495b = 0L;
        this.f14230f = bVar;
    }

    /* JADX INFO: renamed from: d */
    public final C7508v m6377d() {
        C7508v c7508v = this.f14231g;
        if (c7508v != null) {
            return c7508v;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    /* JADX INFO: renamed from: e */
    public final void m6378e(C18356c c18356c, C18355b c18355b, long j10) {
        AbstractC4180T abstractC4180T = this.f14225a;
        long jMo27004y = C21008k.m27769f(abstractC4180T).mo27004y(0L);
        if (!C6543c.m8812b(this.f14232h, 9205357640488583168L) && !C6543c.m8812b(jMo27004y, this.f14232h)) {
            this.f14236l = C6543c.m8816f(this.f14236l, C6543c.m8815e(jMo27004y, this.f14232h));
        }
        this.f14232h = jMo27004y;
        EnumC4150D0 enumC4150D0 = abstractC4180T.f14031Q;
        C19981l.m26522d(enumC4150D0);
        C4195a0.a aVar = C4195a0.f14105a;
        if (Math.abs(Float.intBitsToFloat((int) (enumC4150D0 == EnumC4150D0.Vertical ? j10 & 4294967295L : j10 >> 32))) > 2.0f) {
            C0236h.m482c(m6377d(), c18356c, abstractC4180T.f14031Q, c18355b, this.f14234j, this.f14236l);
            C4148C0 c4148c0 = this.f14235k;
            ArrayList arrayList = c4148c0.f13889b;
            if (arrayList.size() == 3) {
                int i10 = c4148c0.f13888a;
                c4148c0.f13888a = i10 + 1;
                arrayList.set(i10, new C6543c(j10));
            } else {
                arrayList.add(new C6543c(j10));
            }
            if (c4148c0.f13888a == 3) {
                c4148c0.f13888a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((C6543c) arrayList.get(i11)).f22019a >> 32))));
            }
            float fM14432R = (float) C10083v.m14432R(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((C6543c) arrayList.get(i12)).f22019a & 4294967295L))));
            }
            abstractC4180T.m6343C2(new AbstractC4153F.b((((long) Float.floatToRawIntBits((float) C10083v.m14432R(arrayList3))) & 4294967295L) | (((long) Float.floatToRawIntBits(fM14432R)) << 32), true));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6379f(C18356c c18356c, C18356c c18356c2, C18355b c18355b, long j10) {
        if (this.f14231g == null) {
            this.f14231g = new C7508v(1);
        }
        this.f14236l = 0L;
        C7508v c7508vM6377d = m6377d();
        AbstractC4180T abstractC4180T = this.f14225a;
        C0236h.m482c(c7508vM6377d, c18356c, abstractC4180T.f14031Q, c18355b, this.f14234j, this.f14236l);
        long jM8815e = C6543c.m8815e(C0236h.m494o(c18356c2, abstractC4180T.f14031Q, c18355b), j10);
        if (abstractC4180T.f14032T.invoke(new C19047I(1)).booleanValue()) {
            this.f14232h = C21008k.m27769f(abstractC4180T).mo27004y(0L);
            abstractC4180T.m6343C2(new AbstractC4153F.c(jM8815e));
        }
        C4148C0 c4148c0 = this.f14235k;
        c4148c0.f13888a = 0;
        c4148c0.f13889b.clear();
    }
}
