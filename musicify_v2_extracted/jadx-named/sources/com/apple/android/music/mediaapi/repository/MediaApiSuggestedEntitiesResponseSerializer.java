package com.apple.android.music.mediaapi.repository;

import ai.C8538o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18818m;
import p660gk.InterfaceC18816k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaApiSuggestedEntitiesResponseSerializer implements InterfaceC10091c<MediaApiSuggestedEntitiesResponse> {
    public static final MediaApiSuggestedEntitiesResponseSerializer INSTANCE = new MediaApiSuggestedEntitiesResponseSerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24205b("MediaApiSuggestedEntitiesResponse", new InterfaceC18177e[0]);

    private MediaApiSuggestedEntitiesResponseSerializer() {
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p569bk.InterfaceC10090b
    public MediaApiSuggestedEntitiesResponse deserialize(InterfaceC18340c decoder) throws IllegalAccessException, NoSuchFieldException {
        AbstractC18817l abstractC18817l;
        C19981l.m26525g(decoder, "decoder");
        MediaEntity[] mediaEntityArr = null;
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new C10097i("This serializer can only be used with JSON");
        }
        AbstractC18817l abstractC18817l2 = (AbstractC18817l) C18818m.m25069k(interfaceC18816k.mo25057A()).get("results");
        C18809d c18809dM25068j = (abstractC18817l2 == null || (abstractC18817l = (AbstractC18817l) C18818m.m25069k(abstractC18817l2).get("suggested")) == null) ? null : C18818m.m25068j(abstractC18817l);
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        if (c18809dM25068j != null) {
            List<AbstractC18817l> list = c18809dM25068j.f60463a;
            int size = list.size();
            MediaEntity[] mediaEntityArr2 = new MediaEntity[size];
            for (int i10 = 0; i10 < size; i10++) {
                mediaEntityArr2[i10] = interfaceC18816k.mo25058g().m25050a(MediaEntity.INSTANCE.serializer(), list.get(i10));
            }
            mediaEntityArr = mediaEntityArr2;
        }
        mediaApiResponse.setData(mediaEntityArr);
        MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse = new MediaApiSuggestedEntitiesResponse();
        Field declaredField = MediaApiSuggestedEntitiesResponse.class.getDeclaredField("suggestedEntities");
        declaredField.setAccessible(true);
        declaredField.set(mediaApiSuggestedEntitiesResponse, mediaApiResponse);
        return mediaApiSuggestedEntitiesResponse;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, MediaApiSuggestedEntitiesResponse value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        throw new C8538o("Implementation not needed");
    }
}
