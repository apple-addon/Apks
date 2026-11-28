package J7;

import J3.B;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import fk.C;
import fk.C4958b0;
import fk.J;
import fk.o0;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.h;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@h
public final class c {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f9289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9292e;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9293a;
        private static final e descriptor;

        static {
            a aVar = new a();
            f9293a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.commerce.network.CommerceError", aVar, 5);
            c4958b0.j("id", true);
            c4958b0.j(EmojiClass.COLUMN_EMOJI_STATUS, true);
            c4958b0.j("code", true);
            c4958b0.j("title", true);
            c4958b0.j("detail", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            o0 o0Var = o0.f58340a;
            return new p044bk.c[]{p066ck.a.b(o0Var), p066ck.a.b(J.f58272a), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var)};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            l.g(decoder, "decoder");
            e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            int i10 = 0;
            String str = null;
            Integer num = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            boolean z10 = true;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                    i10 |= 1;
                } else if (iV0 == 1) {
                    num = (Integer) aVarE.z0(eVar, 1, J.f58272a, num);
                    i10 |= 2;
                } else if (iV0 == 2) {
                    str2 = (String) aVarE.z0(eVar, 2, o0.f58340a, str2);
                    i10 |= 4;
                } else if (iV0 == 3) {
                    str3 = (String) aVarE.z0(eVar, 3, o0.f58340a, str3);
                    i10 |= 8;
                } else {
                    if (iV0 != 4) {
                        throw new k(iV0);
                    }
                    str4 = (String) aVarE.z0(eVar, 4, o0.f58340a, str4);
                    i10 |= 16;
                }
            }
            aVarE.c(eVar);
            return new c(i10, str, num, str2, str3, str4);
        }

        @Override // p044bk.j, p044bk.b
        public final e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            c value = (c) obj;
            l.g(encoder, "encoder");
            l.g(value, "value");
            e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            b bVar = c.Companion;
            boolean zU0 = bVarMo562e.u0(eVar);
            String str = value.f9288a;
            if (zU0 || str != null) {
                bVarMo562e.Z(eVar, 0, o0.f58340a, str);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            Integer num = value.f9289b;
            if (zU1 || num != null) {
                bVarMo562e.Z(eVar, 1, J.f58272a, num);
            }
            boolean zU2 = bVarMo562e.u0(eVar);
            String str2 = value.f9290c;
            if (zU2 || str2 != null) {
                bVarMo562e.Z(eVar, 2, o0.f58340a, str2);
            }
            boolean zU3 = bVarMo562e.u0(eVar);
            String str3 = value.f9291d;
            if (zU3 || str3 != null) {
                bVarMo562e.Z(eVar, 3, o0.f58340a, str3);
            }
            boolean zU4 = bVarMo562e.u0(eVar);
            String str4 = value.f9292e;
            if (zU4 || str4 != null) {
                bVarMo562e.Z(eVar, 4, o0.f58340a, str4);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final p044bk.c<c> serializer() {
            return a.f9293a;
        }
    }

    public c() {
        this(null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.c(this.f9288a, cVar.f9288a) && l.c(this.f9289b, cVar.f9289b) && l.c(this.f9290c, cVar.f9290c) && l.c(this.f9291d, cVar.f9291d) && l.c(this.f9292e, cVar.f9292e);
    }

    public final int hashCode() {
        String str = this.f9288a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f9289b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f9290c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9291d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9292e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CommerceError(id=");
        sb2.append(this.f9288a);
        sb2.append(", status=");
        sb2.append(this.f9289b);
        sb2.append(", code=");
        sb2.append(this.f9290c);
        sb2.append(", title=");
        sb2.append(this.f9291d);
        sb2.append(", detail=");
        return B.a(sb2, this.f9292e, ")");
    }

    public /* synthetic */ c(int i10, String str, Integer num, String str2, String str3, String str4) {
        if ((i10 & 1) == 0) {
            this.f9288a = null;
        } else {
            this.f9288a = str;
        }
        if ((i10 & 2) == 0) {
            this.f9289b = null;
        } else {
            this.f9289b = num;
        }
        if ((i10 & 4) == 0) {
            this.f9290c = null;
        } else {
            this.f9290c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f9291d = null;
        } else {
            this.f9291d = str3;
        }
        if ((i10 & 16) == 0) {
            this.f9292e = null;
        } else {
            this.f9292e = str4;
        }
    }

    public c(Integer num, String str, String str2, int i10) {
        num = (i10 & 2) != 0 ? null : num;
        str = (i10 & 8) != 0 ? null : str;
        str2 = (i10 & 16) != 0 ? null : str2;
        this.f9288a = null;
        this.f9289b = num;
        this.f9290c = null;
        this.f9291d = str;
        this.f9292e = str2;
    }
}
