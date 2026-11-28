package p978yg;

import java.util.List;
import p003A3.C0051f;
import p138G8.C1592m;

/* JADX INFO: renamed from: yg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25412h extends AbstractC25403F.e {

    /* JADX INFO: renamed from: a */
    public final String f87383a;

    /* JADX INFO: renamed from: b */
    public final String f87384b;

    /* JADX INFO: renamed from: c */
    public final String f87385c;

    /* JADX INFO: renamed from: d */
    public final long f87386d;

    /* JADX INFO: renamed from: e */
    public final Long f87387e;

    /* JADX INFO: renamed from: f */
    public final boolean f87388f;

    /* JADX INFO: renamed from: g */
    public final AbstractC25403F.e.a f87389g;

    /* JADX INFO: renamed from: h */
    public final AbstractC25403F.e.f f87390h;

    /* JADX INFO: renamed from: i */
    public final AbstractC25403F.e.AbstractC26303e f87391i;

    /* JADX INFO: renamed from: j */
    public final AbstractC25403F.e.c f87392j;

    /* JADX INFO: renamed from: k */
    public final List<AbstractC25403F.e.d> f87393k;

    /* JADX INFO: renamed from: l */
    public final int f87394l;

    /* JADX INFO: renamed from: yg.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.b {

        /* JADX INFO: renamed from: a */
        public String f87395a;

        /* JADX INFO: renamed from: b */
        public String f87396b;

        /* JADX INFO: renamed from: c */
        public String f87397c;

        /* JADX INFO: renamed from: d */
        public long f87398d;

        /* JADX INFO: renamed from: e */
        public Long f87399e;

        /* JADX INFO: renamed from: f */
        public boolean f87400f;

        /* JADX INFO: renamed from: g */
        public AbstractC25403F.e.a f87401g;

        /* JADX INFO: renamed from: h */
        public AbstractC25403F.e.f f87402h;

        /* JADX INFO: renamed from: i */
        public AbstractC25403F.e.AbstractC26303e f87403i;

        /* JADX INFO: renamed from: j */
        public AbstractC25403F.e.c f87404j;

        /* JADX INFO: renamed from: k */
        public List<AbstractC25403F.e.d> f87405k;

        /* JADX INFO: renamed from: l */
        public int f87406l;

        /* JADX INFO: renamed from: m */
        public byte f87407m;

        /* JADX INFO: renamed from: a */
        public final C25412h m31561a() {
            String str;
            String str2;
            AbstractC25403F.e.a aVar;
            if (this.f87407m == 7 && (str = this.f87395a) != null && (str2 = this.f87396b) != null && (aVar = this.f87401g) != null) {
                return new C25412h(str, str2, this.f87397c, this.f87398d, this.f87399e, this.f87400f, aVar, this.f87402h, this.f87403i, this.f87404j, this.f87405k, this.f87406l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f87395a == null) {
                sb2.append(" generator");
            }
            if (this.f87396b == null) {
                sb2.append(" identifier");
            }
            if ((this.f87407m & 1) == 0) {
                sb2.append(" startedAt");
            }
            if ((this.f87407m & 2) == 0) {
                sb2.append(" crashed");
            }
            if (this.f87401g == null) {
                sb2.append(" app");
            }
            if ((this.f87407m & 4) == 0) {
                sb2.append(" generatorType");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25412h() {
        throw null;
    }

    public C25412h(String str, String str2, String str3, long j10, Long l, boolean z10, AbstractC25403F.e.a aVar, AbstractC25403F.e.f fVar, AbstractC25403F.e.AbstractC26303e abstractC26303e, AbstractC25403F.e.c cVar, List list, int i10) {
        this.f87383a = str;
        this.f87384b = str2;
        this.f87385c = str3;
        this.f87386d = j10;
        this.f87387e = l;
        this.f87388f = z10;
        this.f87389g = aVar;
        this.f87390h = fVar;
        this.f87391i = abstractC26303e;
        this.f87392j = cVar;
        this.f87393k = list;
        this.f87394l = i10;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: a */
    public final AbstractC25403F.e.a mo31469a() {
        return this.f87389g;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: b */
    public final String mo31470b() {
        return this.f87385c;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: c */
    public final AbstractC25403F.e.c mo31471c() {
        return this.f87392j;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: d */
    public final Long mo31472d() {
        return this.f87387e;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: e */
    public final List<AbstractC25403F.e.d> mo31473e() {
        return this.f87393k;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e)) {
            return false;
        }
        AbstractC25403F.e eVar = (AbstractC25403F.e) obj;
        if (!this.f87383a.equals(eVar.mo31474f()) || !this.f87384b.equals(eVar.mo31476h())) {
            return false;
        }
        String str = this.f87385c;
        if (str == null) {
            if (eVar.mo31470b() != null) {
                return false;
            }
        } else if (!str.equals(eVar.mo31470b())) {
            return false;
        }
        if (this.f87386d != eVar.mo31478j()) {
            return false;
        }
        Long l = this.f87387e;
        if (l == null) {
            if (eVar.mo31472d() != null) {
                return false;
            }
        } else if (!l.equals(eVar.mo31472d())) {
            return false;
        }
        if (this.f87388f != eVar.mo31480l() || !this.f87389g.equals(eVar.mo31469a())) {
            return false;
        }
        AbstractC25403F.e.f fVar = this.f87390h;
        if (fVar == null) {
            if (eVar.mo31479k() != null) {
                return false;
            }
        } else if (!fVar.equals(eVar.mo31479k())) {
            return false;
        }
        AbstractC25403F.e.AbstractC26303e abstractC26303e = this.f87391i;
        if (abstractC26303e == null) {
            if (eVar.mo31477i() != null) {
                return false;
            }
        } else if (!abstractC26303e.equals(eVar.mo31477i())) {
            return false;
        }
        AbstractC25403F.e.c cVar = this.f87392j;
        if (cVar == null) {
            if (eVar.mo31471c() != null) {
                return false;
            }
        } else if (!cVar.equals(eVar.mo31471c())) {
            return false;
        }
        List<AbstractC25403F.e.d> list = this.f87393k;
        if (list == null) {
            if (eVar.mo31473e() != null) {
                return false;
            }
        } else if (!list.equals(eVar.mo31473e())) {
            return false;
        }
        return this.f87394l == eVar.mo31475g();
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: f */
    public final String mo31474f() {
        return this.f87383a;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: g */
    public final int mo31475g() {
        return this.f87394l;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: h */
    public final String mo31476h() {
        return this.f87384b;
    }

    public final int hashCode() {
        int iHashCode = (((this.f87383a.hashCode() ^ 1000003) * 1000003) ^ this.f87384b.hashCode()) * 1000003;
        String str = this.f87385c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j10 = this.f87386d;
        int i10 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        Long l = this.f87387e;
        int iHashCode3 = (((((i10 ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f87388f ? 1231 : 1237)) * 1000003) ^ this.f87389g.hashCode()) * 1000003;
        AbstractC25403F.e.f fVar = this.f87390h;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        AbstractC25403F.e.AbstractC26303e abstractC26303e = this.f87391i;
        int iHashCode5 = (iHashCode4 ^ (abstractC26303e == null ? 0 : abstractC26303e.hashCode())) * 1000003;
        AbstractC25403F.e.c cVar = this.f87392j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<AbstractC25403F.e.d> list = this.f87393k;
        return this.f87394l ^ ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003);
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: i */
    public final AbstractC25403F.e.AbstractC26303e mo31477i() {
        return this.f87391i;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: j */
    public final long mo31478j() {
        return this.f87386d;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: k */
    public final AbstractC25403F.e.f mo31479k() {
        return this.f87390h;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: l */
    public final boolean mo31480l() {
        return this.f87388f;
    }

    @Override // p978yg.AbstractC25403F.e
    /* JADX INFO: renamed from: m */
    public final a mo31481m() {
        a aVar = new a();
        aVar.f87395a = this.f87383a;
        aVar.f87396b = this.f87384b;
        aVar.f87397c = this.f87385c;
        aVar.f87398d = this.f87386d;
        aVar.f87399e = this.f87387e;
        aVar.f87400f = this.f87388f;
        aVar.f87401g = this.f87389g;
        aVar.f87402h = this.f87390h;
        aVar.f87403i = this.f87391i;
        aVar.f87404j = this.f87392j;
        aVar.f87405k = this.f87393k;
        aVar.f87406l = this.f87394l;
        aVar.f87407m = (byte) 7;
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f87383a);
        sb2.append(", identifier=");
        sb2.append(this.f87384b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f87385c);
        sb2.append(", startedAt=");
        sb2.append(this.f87386d);
        sb2.append(", endedAt=");
        sb2.append(this.f87387e);
        sb2.append(", crashed=");
        sb2.append(this.f87388f);
        sb2.append(", app=");
        sb2.append(this.f87389g);
        sb2.append(", user=");
        sb2.append(this.f87390h);
        sb2.append(", os=");
        sb2.append(this.f87391i);
        sb2.append(", device=");
        sb2.append(this.f87392j);
        sb2.append(", events=");
        sb2.append(this.f87393k);
        sb2.append(", generatorType=");
        return C1592m.m2677b(this.f87394l, "}", sb2);
    }
}
