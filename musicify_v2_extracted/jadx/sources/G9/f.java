package G9;

import J3.B;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import fk.C;
import fk.C4958b0;
import fk.o0;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class f {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5156c;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5157a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f5157a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSafetyMessage", aVar, 3);
            c4958b0.j(MimeTypes.BASE_TYPE_TEXT, true);
            c4958b0.j(Constants.ScionAnalytics.PARAM_LABEL, true);
            c4958b0.j("url", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            o0 o0Var = o0.f58340a;
            return new p044bk.c[]{o0Var, o0Var, o0Var};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            String strM = null;
            boolean z10 = true;
            int i10 = 0;
            String strM2 = null;
            String strM3 = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    strM = aVarE.M(eVar, 0);
                    i10 |= 1;
                } else if (iV0 == 1) {
                    strM2 = aVarE.M(eVar, 1);
                    i10 |= 2;
                } else {
                    if (iV0 != 2) {
                        throw new p044bk.k(iV0);
                    }
                    strM3 = aVarE.M(eVar, 2);
                    i10 |= 4;
                }
            }
            aVarE.c(eVar);
            return new f(strM, i10, strM2, strM3);
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            f value = (f) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            b bVar = f.Companion;
            boolean zU0 = bVarMo562e.u0(eVar);
            String str = value.f5154a;
            if (zU0 || !kotlin.jvm.internal.l.c(str, "")) {
                bVarMo562e.w0(eVar, 0, str);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            String str2 = value.f5155b;
            if (zU1 || !kotlin.jvm.internal.l.c(str2, "")) {
                bVarMo562e.w0(eVar, 1, str2);
            }
            boolean zU2 = bVarMo562e.u0(eVar);
            String str3 = value.f5156c;
            if (zU2 || !kotlin.jvm.internal.l.c(str3, "")) {
                bVarMo562e.w0(eVar, 2, str3);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final p044bk.c<f> serializer() {
            return a.f5157a;
        }
    }

    public /* synthetic */ f(String str, int i10, String str2, String str3) {
        if ((i10 & 1) == 0) {
            this.f5154a = "";
        } else {
            this.f5154a = str;
        }
        if ((i10 & 2) == 0) {
            this.f5155b = "";
        } else {
            this.f5155b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f5156c = "";
        } else {
            this.f5156c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.l.c(this.f5154a, fVar.f5154a) && kotlin.jvm.internal.l.c(this.f5155b, fVar.f5155b) && kotlin.jvm.internal.l.c(this.f5156c, fVar.f5156c);
    }

    public final int hashCode() {
        return this.f5156c.hashCode() + J3.C.a(this.f5154a.hashCode() * 31, 31, this.f5155b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnthemSafetyMessage(text=");
        sb2.append(this.f5154a);
        sb2.append(", label=");
        sb2.append(this.f5155b);
        sb2.append(", url=");
        return B.a(sb2, this.f5156c, ")");
    }

    public f() {
        this("", "", "");
    }

    public f(String str, String str2, String str3) {
        this.f5154a = str;
        this.f5155b = str2;
        this.f5156c = str3;
    }
}
