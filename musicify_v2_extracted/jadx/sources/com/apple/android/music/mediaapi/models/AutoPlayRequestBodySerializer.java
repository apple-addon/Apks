package com.apple.android.music.mediaapi.models;

import E1.M;
import Gj.A;
import com.apple.android.music.mediaapi.models.internals.Meta;
import ek.d;
import fk.C4961d;
import gk.p;
import gk.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.o;
import p042bi.n;
import p044bk.c;
import p044bk.i;
import p088dk.a;
import p088dk.e;
import p088dk.f;
import p088dk.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoPlayRequestBodySerializer implements c<AutoPlayRequestBody> {
    public static final AutoPlayRequestBodySerializer INSTANCE = new AutoPlayRequestBodySerializer();
    private static final e descriptor;

    static {
        e[] eVarArr = new e[0];
        if (A.Q("AutoPlayRequestBody")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a aVar = new a("AutoPlayRequestBody");
        descriptor$lambda$0(aVar);
        descriptor = new f("AutoPlayRequestBody", j.a.f56976a, aVar.f56942c.size(), n.m0(eVarArr), aVar);
    }

    private AutoPlayRequestBodySerializer() {
    }

    private static final Unit descriptor$lambda$0(a buildClassSerialDescriptor) {
        l.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        c<gk.l> element = gk.l.Companion.serializer();
        l.g(element, "element");
        buildClassSerialDescriptor.a("data", new C4961d(element.getDescriptor()), false);
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$8$lambda$7(AutoPlayRequestBody autoPlayRequestBody, gk.e putJsonArray) {
        l.g(putJsonArray, "$this$putJsonArray");
        for (MediaEntity mediaEntity : autoPlayRequestBody.getData()) {
            z zVar = new z();
            serialize$lambda$8$lambda$7$lambda$6$lambda$5(mediaEntity, zVar);
            putJsonArray.a(zVar.a());
        }
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$8$lambda$7$lambda$6$lambda$5(MediaEntity mediaEntity, z addJsonObject) {
        MediaEntity container;
        l.g(addJsonObject, "$this$addJsonObject");
        String id2 = mediaEntity.getId();
        if (id2 == null) {
            id2 = "";
        }
        M.q(addJsonObject, "id", id2);
        String type = mediaEntity.getType();
        M.q(addJsonObject, "type", type != null ? type : "");
        Meta meta = mediaEntity.getMeta();
        if (meta != null && (container = meta.getContainer()) != null) {
            z zVar = new z();
            serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(container, zVar);
            addJsonObject.b(zVar.a(), "meta");
        }
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(MediaEntity mediaEntity, z putJsonObject) {
        l.g(putJsonObject, "$this$putJsonObject");
        z zVar = new z();
        serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(mediaEntity, zVar);
        putJsonObject.b(zVar.a(), "container");
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(MediaEntity mediaEntity, z putJsonObject) {
        l.g(putJsonObject, "$this$putJsonObject");
        String id2 = mediaEntity.getId();
        if (id2 == null) {
            id2 = "";
        }
        M.q(putJsonObject, "id", id2);
        String type = mediaEntity.getType();
        M.q(putJsonObject, "type", type != null ? type : "");
        return Unit.f62964a;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public AutoPlayRequestBody deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        throw new o("Not needed");
    }

    @Override // p044bk.j
    public void serialize(d encoder, AutoPlayRequestBody value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new i("This serializer can only be used with JSON");
        }
        z zVar = new z();
        gk.e eVar = new gk.e();
        serialize$lambda$8$lambda$7(value, eVar);
        zVar.b(eVar.b(), "data");
        pVar.E(zVar.a());
    }
}
