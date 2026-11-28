package va;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18551h;
import fk.C18566o0;
import fk.InterfaceC18513C;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: va.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10096h
public final class C23716c {
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a */
    public String f79342a;

    /* JADX INFO: renamed from: b */
    public Boolean f79343b;

    /* JADX INFO: renamed from: c */
    public Boolean f79344c;

    /* JADX INFO: renamed from: d */
    public String f79345d;

    /* JADX INFO: renamed from: va.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C23716c> {

        /* JADX INFO: renamed from: a */
        public static final a f79346a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f79346a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.replay.ReplayMetricsDataPayload", aVar, 4);
            c18540b0.m24721j("DSID", true);
            c18540b0.m24721j("isSubscribed", true);
            c18540b0.m24721j("isSignedIn", true);
            c18540b0.m24721j(CastRemoteClient.STOREFRONT_KEY, true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            C18566o0 c18566o0 = C18566o0.f59891a;
            InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(c18566o0);
            C18551h c18551h = C18551h.f59868a;
            return new InterfaceC10091c[]{interfaceC10091cM14870b, C10375a.m14870b(c18551h), C10375a.m14870b(c18551h), C10375a.m14870b(c18566o0)};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            boolean z10 = true;
            int i10 = 0;
            String str = null;
            Boolean bool = null;
            Boolean bool2 = null;
            String str2 = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str);
                    i10 |= 1;
                } else if (iMo24451v0 == 1) {
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18551h.f59868a, bool);
                    i10 |= 2;
                } else if (iMo24451v0 == 2) {
                    bool2 = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18551h.f59868a, bool2);
                    i10 |= 4;
                } else {
                    if (iMo24451v0 != 3) {
                        throw new C10099k(iMo24451v0);
                    }
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str2);
                    i10 |= 8;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            C23716c c23716c = new C23716c();
            if ((i10 & 1) == 0) {
                c23716c.f79342a = null;
            } else {
                c23716c.f79342a = str;
            }
            if ((i10 & 2) == 0) {
                c23716c.f79343b = null;
            } else {
                c23716c.f79343b = bool;
            }
            if ((i10 & 4) == 0) {
                c23716c.f79344c = null;
            } else {
                c23716c.f79344c = bool2;
            }
            if ((i10 & 8) == 0) {
                c23716c.f79345d = null;
                return c23716c;
            }
            c23716c.f79345d = str2;
            return c23716c;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C23716c value = (C23716c) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            b bVar = C23716c.Companion;
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f79342a != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18566o0.f59891a, value.f79342a);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f79343b != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18551h.f59868a, value.f79343b);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f79344c != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C18551h.f59868a, value.f79344c);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f79345d != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 3, C18566o0.f59891a, value.f79345d);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: va.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final InterfaceC10091c<C23716c> serializer() {
            return a.f79346a;
        }
    }
}
