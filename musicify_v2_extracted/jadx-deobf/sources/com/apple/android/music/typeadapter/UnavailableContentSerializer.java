package com.apple.android.music.typeadapter;

import bi.C10085x;
import bi.C10086y;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;", "Lbk/c;", "", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/List;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/List;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UnavailableContentSerializer implements InterfaceC10091c<List<? extends String>> {
    public static final UnavailableContentSerializer INSTANCE = new UnavailableContentSerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24205b("UnavailableContent", new InterfaceC18177e[0]);

    private UnavailableContentSerializer() {
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public List<String> deserialize(InterfaceC18340c decoder) {
        Integer numM25067i;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        boolean z10 = abstractC18817lMo25057A instanceof C18828w;
        C10085x c10085x = C10085x.f36819a;
        if (z10 || !(abstractC18817lMo25057A instanceof C18830y)) {
            return c10085x;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) abstractC18817lMo25057A).f60503a.entrySet()) {
            String key = entry.getKey();
            AbstractC18817l value = entry.getValue();
            if ((value instanceof AbstractC18803B) && (numM25067i = C18818m.m25067i((AbstractC18803B) value)) != null && numM25067i.intValue() == 1) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, List<String> value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        interfaceC18821p.mo25075E(new C18830y(C10086y.f36820a));
    }
}
