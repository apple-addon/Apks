package com.apple.android.music.mediaapi.models.internals;

import F9.j;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.mediaapi.repository.MediaApiPage$$serializer;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.k0;
import fk.o0;
import gk.v;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Relationship.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class Relationship$$serializer implements C<Relationship> {
    public static final Relationship$$serializer INSTANCE;
    private static final e descriptor;

    static {
        Relationship$$serializer relationship$$serializer = new Relationship$$serializer();
        INSTANCE = relationship$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.internals.Relationship", relationship$$serializer, 10);
        c4958b0.j("href", true);
        c4958b0.j("next", true);
        c4958b0.j("title", true);
        c4958b0.j("shortTitle", true);
        c4958b0.j("subtitle", true);
        c4958b0.j("data", true);
        final String[] strArr = {"data", "entities"};
        c4958b0.k(new v(strArr) { // from class: com.apple.android.music.mediaapi.models.internals.Relationship$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0
            private final /* synthetic */ String[] names;

            {
                l.g(strArr, "names");
                this.names = strArr;
            }

            @Override // java.lang.annotation.Annotation
            public final /* synthetic */ Class annotationType() {
                return v.class;
            }

            @Override // java.lang.annotation.Annotation
            public final boolean equals(Object obj) {
                return (obj instanceof v) && Arrays.equals(names(), ((v) obj).names());
            }

            @Override // java.lang.annotation.Annotation
            public final int hashCode() {
                return Arrays.hashCode(this.names) ^ 397397176;
            }

            @Override // gk.v
            public final /* synthetic */ String[] names() {
                return this.names;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                return j.c("@kotlinx.serialization.json.JsonNames(names=", Arrays.toString(this.names), ")");
            }
        });
        c4958b0.j("idsToIndex", true);
        c4958b0.j(Event.PAGE, true);
        c4958b0.j("meta", true);
        c4958b0.j("attributes", true);
        descriptor = c4958b0;
    }

    private Relationship$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = Relationship.$childSerializers;
        o0 o0Var = o0.f58340a;
        return new c[]{a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(cVarArr[5]), a.b(cVarArr[6]), a.b(MediaApiPage$$serializer.INSTANCE), a.b(Meta$$serializer.INSTANCE), a.b(Attributes$$serializer.INSTANCE)};
    }

    @Override // p044bk.b
    public final Relationship deserialize(ek.c decoder) {
        c[] cVarArr;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr2 = Relationship.$childSerializers;
        Meta meta = null;
        Attributes attributes = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        MediaEntity[] mediaEntityArr = null;
        Map map = null;
        MediaApiPage mediaApiPage = null;
        int i10 = 0;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    continue;
                case 0:
                    cVarArr = cVarArr2;
                    str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                    i10 |= 1;
                    break;
                case 1:
                    cVarArr = cVarArr2;
                    str2 = (String) aVarE.z0(eVar, 1, o0.f58340a, str2);
                    i10 |= 2;
                    break;
                case 2:
                    cVarArr = cVarArr2;
                    str3 = (String) aVarE.z0(eVar, 2, o0.f58340a, str3);
                    i10 |= 4;
                    break;
                case 3:
                    cVarArr = cVarArr2;
                    str4 = (String) aVarE.z0(eVar, 3, o0.f58340a, str4);
                    i10 |= 8;
                    break;
                case 4:
                    cVarArr = cVarArr2;
                    str5 = (String) aVarE.z0(eVar, 4, o0.f58340a, str5);
                    i10 |= 16;
                    break;
                case 5:
                    cVarArr = cVarArr2;
                    mediaEntityArr = (MediaEntity[]) aVarE.z0(eVar, 5, cVarArr[5], mediaEntityArr);
                    i10 |= 32;
                    break;
                case 6:
                    cVarArr = cVarArr2;
                    map = (Map) aVarE.z0(eVar, 6, cVarArr[6], map);
                    i10 |= 64;
                    break;
                case 7:
                    cVarArr = cVarArr2;
                    mediaApiPage = (MediaApiPage) aVarE.z0(eVar, 7, MediaApiPage$$serializer.INSTANCE, mediaApiPage);
                    i10 |= 128;
                    break;
                case 8:
                    cVarArr = cVarArr2;
                    meta = (Meta) aVarE.z0(eVar, 8, Meta$$serializer.INSTANCE, meta);
                    i10 |= 256;
                    break;
                case 9:
                    cVarArr = cVarArr2;
                    attributes = (Attributes) aVarE.z0(eVar, 9, Attributes$$serializer.INSTANCE, attributes);
                    i10 |= 512;
                    break;
                default:
                    throw new k(iV0);
            }
            cVarArr2 = cVarArr;
        }
        aVarE.c(eVar);
        return new Relationship(i10, str, str2, str3, str4, str5, mediaEntityArr, map, mediaApiPage, meta, attributes, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, Relationship value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        Relationship.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
