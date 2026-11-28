package p978yg;

import java.util.List;
import p003A3.C0051f;

/* JADX INFO: renamed from: yg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25407c extends AbstractC25403F.a {

    /* JADX INFO: renamed from: a */
    public final int f87355a;

    /* JADX INFO: renamed from: b */
    public final String f87356b;

    /* JADX INFO: renamed from: c */
    public final int f87357c;

    /* JADX INFO: renamed from: d */
    public final int f87358d;

    /* JADX INFO: renamed from: e */
    public final long f87359e;

    /* JADX INFO: renamed from: f */
    public final long f87360f;

    /* JADX INFO: renamed from: g */
    public final long f87361g;

    /* JADX INFO: renamed from: h */
    public final String f87362h;

    /* JADX INFO: renamed from: i */
    public final List<AbstractC25403F.a.AbstractC26292a> f87363i;

    /* JADX INFO: renamed from: yg.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.a.b {

        /* JADX INFO: renamed from: a */
        public int f87364a;

        /* JADX INFO: renamed from: b */
        public String f87365b;

        /* JADX INFO: renamed from: c */
        public int f87366c;

        /* JADX INFO: renamed from: d */
        public int f87367d;

        /* JADX INFO: renamed from: e */
        public long f87368e;

        /* JADX INFO: renamed from: f */
        public long f87369f;

        /* JADX INFO: renamed from: g */
        public long f87370g;

        /* JADX INFO: renamed from: h */
        public String f87371h;

        /* JADX INFO: renamed from: i */
        public List<AbstractC25403F.a.AbstractC26292a> f87372i;

        /* JADX INFO: renamed from: j */
        public byte f87373j;

        /* JADX INFO: renamed from: a */
        public final C25407c m31560a() {
            String str;
            if (this.f87373j == 63 && (str = this.f87365b) != null) {
                return new C25407c(this.f87364a, str, this.f87366c, this.f87367d, this.f87368e, this.f87369f, this.f87370g, this.f87371h, this.f87372i);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f87373j & 1) == 0) {
                sb2.append(" pid");
            }
            if (this.f87365b == null) {
                sb2.append(" processName");
            }
            if ((this.f87373j & 2) == 0) {
                sb2.append(" reasonCode");
            }
            if ((this.f87373j & 4) == 0) {
                sb2.append(" importance");
            }
            if ((this.f87373j & 8) == 0) {
                sb2.append(" pss");
            }
            if ((this.f87373j & 16) == 0) {
                sb2.append(" rss");
            }
            if ((this.f87373j & 32) == 0) {
                sb2.append(" timestamp");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25407c() {
        throw null;
    }

    public C25407c(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2, List list) {
        this.f87355a = i10;
        this.f87356b = str;
        this.f87357c = i11;
        this.f87358d = i12;
        this.f87359e = j10;
        this.f87360f = j11;
        this.f87361g = j12;
        this.f87362h = str2;
        this.f87363i = list;
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.a.AbstractC26292a> mo31451a() {
        return this.f87363i;
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: b */
    public final int mo31452b() {
        return this.f87358d;
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: c */
    public final int mo31453c() {
        return this.f87355a;
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: d */
    public final String mo31454d() {
        return this.f87356b;
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: e */
    public final long mo31455e() {
        return this.f87359e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.a)) {
            return false;
        }
        AbstractC25403F.a aVar = (AbstractC25403F.a) obj;
        if (this.f87355a != aVar.mo31453c() || !this.f87356b.equals(aVar.mo31454d()) || this.f87357c != aVar.mo31456f() || this.f87358d != aVar.mo31452b() || this.f87359e != aVar.mo31455e() || this.f87360f != aVar.mo31457g() || this.f87361g != aVar.mo31458h()) {
            return false;
        }
        String str = this.f87362h;
        if (str == null) {
            if (aVar.mo31459i() != null) {
                return false;
            }
        } else if (!str.equals(aVar.mo31459i())) {
            return false;
        }
        List<AbstractC25403F.a.AbstractC26292a> list = this.f87363i;
        if (list == null) {
            return aVar.mo31451a() == null;
        }
        return list.equals(aVar.mo31451a());
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: f */
    public final int mo31456f() {
        return this.f87357c;
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: g */
    public final long mo31457g() {
        return this.f87360f;
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: h */
    public final long mo31458h() {
        return this.f87361g;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f87355a ^ 1000003) * 1000003) ^ this.f87356b.hashCode()) * 1000003) ^ this.f87357c) * 1000003) ^ this.f87358d) * 1000003;
        long j10 = this.f87359e;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f87360f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f87361g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.f87362h;
        int iHashCode2 = (i12 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<AbstractC25403F.a.AbstractC26292a> list = this.f87363i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // p978yg.AbstractC25403F.a
    /* JADX INFO: renamed from: i */
    public final String mo31459i() {
        return this.f87362h;
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f87355a + ", processName=" + this.f87356b + ", reasonCode=" + this.f87357c + ", importance=" + this.f87358d + ", pss=" + this.f87359e + ", rss=" + this.f87360f + ", timestamp=" + this.f87361g + ", traceFile=" + this.f87362h + ", buildIdMappingForArch=" + this.f87363i + "}";
    }
}
