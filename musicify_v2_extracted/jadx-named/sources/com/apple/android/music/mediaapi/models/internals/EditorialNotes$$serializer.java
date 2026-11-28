package com.apple.android.music.mediaapi.models.internals;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.InterfaceC18827v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/internals/EditorialNotes.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class EditorialNotes$$serializer implements InterfaceC18513C<EditorialNotes> {
    public static final EditorialNotes$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        EditorialNotes$$serializer editorialNotes$$serializer = new EditorialNotes$$serializer();
        INSTANCE = editorialNotes$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.internals.EditorialNotes", editorialNotes$$serializer, 4);
        c18540b0.m24721j("name", true);
        c18540b0.m24721j("standard", true);
        final String[] strArr = {"long"};
        c18540b0.m24722k(new InterfaceC18827v(strArr) { // from class: com.apple.android.music.mediaapi.models.internals.EditorialNotes$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0
            private final /* synthetic */ String[] names;

            {
                C19981l.m26525g(strArr, "names");
                this.names = strArr;
            }

            @Override // java.lang.annotation.Annotation
            public final /* synthetic */ Class annotationType() {
                return InterfaceC18827v.class;
            }

            @Override // java.lang.annotation.Annotation
            public final boolean equals(Object obj) {
                return (obj instanceof InterfaceC18827v) && Arrays.equals(names(), ((InterfaceC18827v) obj).names());
            }

            @Override // java.lang.annotation.Annotation
            public final int hashCode() {
                return Arrays.hashCode(this.names) ^ 397397176;
            }

            @Override // p660gk.InterfaceC18827v
            public final /* synthetic */ String[] names() {
                return this.names;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                return C1364j.m2297c("@kotlinx.serialization.json.JsonNames(names=", Arrays.toString(this.names), ")");
            }
        });
        c18540b0.m24721j("short", true);
        c18540b0.m24721j("tagline", true);
        descriptor = c18540b0;
    }

    private EditorialNotes$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        C18566o0 c18566o0 = C18566o0.f59891a;
        return new InterfaceC10091c[]{C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
    }

    @Override // p569bk.InterfaceC10090b
    public final EditorialNotes deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        boolean z10 = true;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            if (iMo24451v0 == -1) {
                z10 = false;
            } else if (iMo24451v0 == 0) {
                str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str);
                i10 |= 1;
            } else if (iMo24451v0 == 1) {
                str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str2);
                i10 |= 2;
            } else if (iMo24451v0 == 2) {
                str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str3);
                i10 |= 4;
            } else {
                if (iMo24451v0 != 3) {
                    throw new C10099k(iMo24451v0);
                }
                str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str4);
                i10 |= 8;
            }
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new EditorialNotes(i10, str, str2, str3, str4, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, EditorialNotes value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        EditorialNotes.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
