package p139G9;

import ai.InterfaceC8527d;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p195J3.C2448C;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: G9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C1611f {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a */
    public final String f5192a;

    /* JADX INFO: renamed from: b */
    public final String f5193b;

    /* JADX INFO: renamed from: c */
    public final String f5194c;

    /* JADX INFO: renamed from: G9.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C1611f> {

        /* JADX INFO: renamed from: a */
        public static final a f5195a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f5195a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSafetyMessage", aVar, 3);
            c18540b0.m24721j(MimeTypes.BASE_TYPE_TEXT, true);
            c18540b0.m24721j(Constants.ScionAnalytics.PARAM_LABEL, true);
            c18540b0.m24721j("url", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            C18566o0 c18566o0 = C18566o0.f59891a;
            return new InterfaceC10091c[]{c18566o0, c18566o0, c18566o0};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            String strMo1931M = null;
            boolean z10 = true;
            int i10 = 0;
            String strMo1931M2 = null;
            String strMo1931M3 = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    strMo1931M = interfaceC18338aMo24117e.mo1931M(interfaceC18177e, 0);
                    i10 |= 1;
                } else if (iMo24451v0 == 1) {
                    strMo1931M2 = interfaceC18338aMo24117e.mo1931M(interfaceC18177e, 1);
                    i10 |= 2;
                } else {
                    if (iMo24451v0 != 2) {
                        throw new C10099k(iMo24451v0);
                    }
                    strMo1931M3 = interfaceC18338aMo24117e.mo1931M(interfaceC18177e, 2);
                    i10 |= 4;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            return new C1611f(strMo1931M, i10, strMo1931M2, strMo1931M3);
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C1611f value = (C1611f) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C1611f.Companion;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str = value.f5192a;
            if (zMo24452u0 || !C19981l.m26521c(str, "")) {
                interfaceC18339bMo24118e.mo3460w0(interfaceC18177e, 0, str);
            }
            boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str2 = value.f5193b;
            if (zMo24452u1 || !C19981l.m26521c(str2, "")) {
                interfaceC18339bMo24118e.mo3460w0(interfaceC18177e, 1, str2);
            }
            boolean zMo24452u2 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str3 = value.f5194c;
            if (zMo24452u2 || !C19981l.m26521c(str3, "")) {
                interfaceC18339bMo24118e.mo3460w0(interfaceC18177e, 2, str3);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: G9.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C1611f> serializer() {
            return a.f5195a;
        }
    }

    public /* synthetic */ C1611f(String str, int i10, String str2, String str3) {
        if ((i10 & 1) == 0) {
            this.f5192a = "";
        } else {
            this.f5192a = str;
        }
        if ((i10 & 2) == 0) {
            this.f5193b = "";
        } else {
            this.f5193b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f5194c = "";
        } else {
            this.f5194c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1611f)) {
            return false;
        }
        C1611f c1611f = (C1611f) obj;
        return C19981l.m26521c(this.f5192a, c1611f.f5192a) && C19981l.m26521c(this.f5193b, c1611f.f5193b) && C19981l.m26521c(this.f5194c, c1611f.f5194c);
    }

    public final int hashCode() {
        return this.f5194c.hashCode() + C2448C.m3853a(this.f5192a.hashCode() * 31, 31, this.f5193b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnthemSafetyMessage(text=");
        sb2.append(this.f5192a);
        sb2.append(", label=");
        sb2.append(this.f5193b);
        sb2.append(", url=");
        return C2446B.m3847a(sb2, this.f5194c, ")");
    }

    public C1611f() {
        this("", "", "");
    }

    public C1611f(String str, String str2, String str3) {
        this.f5192a = str;
        this.f5193b = str2;
        this.f5194c = str3;
    }
}
