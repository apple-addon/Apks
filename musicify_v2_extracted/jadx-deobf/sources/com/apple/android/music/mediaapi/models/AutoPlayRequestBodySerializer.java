package com.apple.android.music.mediaapi.models;

import ai.C8538o;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.internals.Meta;
import dk.AbstractC18182j;
import dk.C18173a;
import dk.C18178f;
import dk.InterfaceC18177e;
import fk.C18543d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1708A;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18817l;
import p660gk.C18810e;
import p660gk.C18831z;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBodySerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AutoPlayRequestBodySerializer implements InterfaceC10091c<AutoPlayRequestBody> {
    public static final AutoPlayRequestBodySerializer INSTANCE = new AutoPlayRequestBodySerializer();
    private static final InterfaceC18177e descriptor;

    static {
        InterfaceC18177e[] interfaceC18177eArr = new InterfaceC18177e[0];
        if (C1708A.m2860Q("AutoPlayRequestBody")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C18173a c18173a = new C18173a("AutoPlayRequestBody");
        descriptor$lambda$0(c18173a);
        descriptor = new C18178f("AutoPlayRequestBody", AbstractC18182j.a.f58488a, c18173a.f58453c.size(), C10075n.m14379m0(interfaceC18177eArr), c18173a);
    }

    private AutoPlayRequestBodySerializer() {
    }

    private static final Unit descriptor$lambda$0(C18173a buildClassSerialDescriptor) {
        C19981l.m26525g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        InterfaceC10091c<AbstractC18817l> element = AbstractC18817l.Companion.serializer();
        C19981l.m26525g(element, "element");
        buildClassSerialDescriptor.m24194a("data", new C18543d(element.getDescriptor()), false);
        return Unit.f64582a;
    }

    private static final Unit serialize$lambda$8$lambda$7(AutoPlayRequestBody autoPlayRequestBody, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        for (MediaEntity mediaEntity : autoPlayRequestBody.getData()) {
            C18831z c18831z = new C18831z();
            serialize$lambda$8$lambda$7$lambda$6$lambda$5(mediaEntity, c18831z);
            putJsonArray.m25055a(c18831z.m25079a());
        }
        return Unit.f64582a;
    }

    private static final Unit serialize$lambda$8$lambda$7$lambda$6$lambda$5(MediaEntity mediaEntity, C18831z addJsonObject) {
        MediaEntity container;
        C19981l.m26525g(addJsonObject, "$this$addJsonObject");
        String id2 = mediaEntity.getId();
        if (id2 == null) {
            id2 = "";
        }
        C0953M.m1676q(addJsonObject, "id", id2);
        String type = mediaEntity.getType();
        C0953M.m1676q(addJsonObject, "type", type != null ? type : "");
        Meta meta = mediaEntity.getMeta();
        if (meta != null && (container = meta.getContainer()) != null) {
            C18831z c18831z = new C18831z();
            m16864xa81ffbdc(container, c18831z);
            addJsonObject.m25080b(c18831z.m25079a(), "meta");
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2 */
    private static final Unit m16864xa81ffbdc(MediaEntity mediaEntity, C18831z putJsonObject) {
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        C18831z c18831z = new C18831z();
        m16865x7336ba5c(mediaEntity, c18831z);
        putJsonObject.m25080b(c18831z.m25079a(), "container");
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: serialize$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1 */
    private static final Unit m16865x7336ba5c(MediaEntity mediaEntity, C18831z putJsonObject) {
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        String id2 = mediaEntity.getId();
        if (id2 == null) {
            id2 = "";
        }
        C0953M.m1676q(putJsonObject, "id", id2);
        String type = mediaEntity.getType();
        C0953M.m1676q(putJsonObject, "type", type != null ? type : "");
        return Unit.f64582a;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public AutoPlayRequestBody deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        throw new C8538o("Not needed");
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, AutoPlayRequestBody value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new C10097i("This serializer can only be used with JSON");
        }
        C18831z c18831z = new C18831z();
        C18810e c18810e = new C18810e();
        serialize$lambda$8$lambda$7(value, c18810e);
        c18831z.m25080b(c18810e.m25056b(), "data");
        interfaceC18821p.mo25075E(c18831z.m25079a());
    }
}
