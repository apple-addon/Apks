package com.apple.android.music.model;

import kotlin.Metadata;
import p660gk.AbstractC18808c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, m26487d2 = {"toJsonString", "", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "SV_DataModel_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtworkVariantsInfoKt {
    public static final String toJsonString(ArtworkVariantsInfo artworkVariantsInfo) {
        if (artworkVariantsInfo == null) {
            return null;
        }
        try {
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            return aVar.m25053d(ArtworkVariantsInfo.INSTANCE.serializer(), artworkVariantsInfo);
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }
}
