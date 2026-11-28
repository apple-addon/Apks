package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.mediaapi.models.MediaEntity;
import ek.d;
import gk.C5006d;
import gk.k;
import gk.l;
import gk.m;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.Metadata;
import p020ai.o;
import p044bk.i;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiSuggestedEntitiesResponseSerializer implements p044bk.c<MediaApiSuggestedEntitiesResponse> {
    public static final MediaApiSuggestedEntitiesResponseSerializer INSTANCE = new MediaApiSuggestedEntitiesResponseSerializer();
    private static final e descriptor = h.b("MediaApiSuggestedEntitiesResponse", new e[0]);

    private MediaApiSuggestedEntitiesResponseSerializer() {
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p044bk.b
    public MediaApiSuggestedEntitiesResponse deserialize(ek.c decoder) throws IllegalAccessException, NoSuchFieldException {
        l lVar;
        kotlin.jvm.internal.l.g(decoder, "decoder");
        MediaEntity[] mediaEntityArr = null;
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new i("This serializer can only be used with JSON");
        }
        l lVar2 = (l) m.k(kVar.A()).get("results");
        C5006d c5006dJ = (lVar2 == null || (lVar = (l) m.k(lVar2).get("suggested")) == null) ? null : m.j(lVar);
        MediaApiResponse mediaApiResponse = new MediaApiResponse();
        if (c5006dJ != null) {
            List<l> list = c5006dJ.f58903a;
            int size = list.size();
            MediaEntity[] mediaEntityArr2 = new MediaEntity[size];
            for (int i10 = 0; i10 < size; i10++) {
                mediaEntityArr2[i10] = kVar.g().a(MediaEntity.INSTANCE.serializer(), list.get(i10));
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

    @Override // p044bk.j
    public void serialize(d encoder, MediaApiSuggestedEntitiesResponse value) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        throw new o("Implementation not needed");
    }
}
