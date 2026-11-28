package Hd;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ed.e f6275c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f6276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f6277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ed.e f6278c;

        public final l a() {
            String strConcat = this.f6276a == null ? " backendName" : "";
            if (this.f6278c == null) {
                strConcat = strConcat.concat(" priority");
            }
            if (strConcat.isEmpty()) {
                return new l(this.f6276a, this.f6277b, this.f6278c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        public final a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f6276a = str;
            return this;
        }
    }

    public l(String str, byte[] bArr, Ed.e eVar) {
        this.f6273a = str;
        this.f6274b = bArr;
        this.f6275c = eVar;
    }

    @Override // Hd.u
    public final String b() {
        return this.f6273a;
    }

    @Override // Hd.u
    public final byte[] c() {
        return this.f6274b;
    }

    @Override // Hd.u
    public final Ed.e d() {
        return this.f6275c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f6273a.equals(uVar.b())) {
            return Arrays.equals(this.f6274b, uVar instanceof l ? ((l) uVar).f6274b : uVar.c()) && this.f6275c.equals(uVar.d());
        }
        return false;
    }

    public final int hashCode() {
        return this.f6275c.hashCode() ^ ((((this.f6273a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6274b)) * 1000003);
    }
}
