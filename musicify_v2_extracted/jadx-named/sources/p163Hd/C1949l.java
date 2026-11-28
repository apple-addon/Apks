package p163Hd;

import java.util.Arrays;
import p101Ed.EnumC1063e;

/* JADX INFO: renamed from: Hd.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1949l extends AbstractC1958u {

    /* JADX INFO: renamed from: a */
    public final String f6327a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6328b;

    /* JADX INFO: renamed from: c */
    public final EnumC1063e f6329c;

    /* JADX INFO: renamed from: Hd.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC1958u.a {

        /* JADX INFO: renamed from: a */
        public String f6330a;

        /* JADX INFO: renamed from: b */
        public byte[] f6331b;

        /* JADX INFO: renamed from: c */
        public EnumC1063e f6332c;

        /* JADX INFO: renamed from: a */
        public final C1949l m3257a() {
            String strConcat = this.f6330a == null ? " backendName" : "";
            if (this.f6332c == null) {
                strConcat = strConcat.concat(" priority");
            }
            if (strConcat.isEmpty()) {
                return new C1949l(this.f6330a, this.f6331b, this.f6332c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        /* JADX INFO: renamed from: b */
        public final a m3258b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f6330a = str;
            return this;
        }
    }

    public C1949l(String str, byte[] bArr, EnumC1063e enumC1063e) {
        this.f6327a = str;
        this.f6328b = bArr;
        this.f6329c = enumC1063e;
    }

    @Override // p163Hd.AbstractC1958u
    /* JADX INFO: renamed from: b */
    public final String mo3254b() {
        return this.f6327a;
    }

    @Override // p163Hd.AbstractC1958u
    /* JADX INFO: renamed from: c */
    public final byte[] mo3255c() {
        return this.f6328b;
    }

    @Override // p163Hd.AbstractC1958u
    /* JADX INFO: renamed from: d */
    public final EnumC1063e mo3256d() {
        return this.f6329c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1958u)) {
            return false;
        }
        AbstractC1958u abstractC1958u = (AbstractC1958u) obj;
        if (this.f6327a.equals(abstractC1958u.mo3254b())) {
            return Arrays.equals(this.f6328b, abstractC1958u instanceof C1949l ? ((C1949l) abstractC1958u).f6328b : abstractC1958u.mo3255c()) && this.f6329c.equals(abstractC1958u.mo3256d());
        }
        return false;
    }

    public final int hashCode() {
        return this.f6329c.hashCode() ^ ((((this.f6327a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6328b)) * 1000003);
    }
}
