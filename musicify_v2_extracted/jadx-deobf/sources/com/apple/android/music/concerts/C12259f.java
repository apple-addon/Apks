package com.apple.android.music.concerts;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.GeoLocation;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.concerts.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12259f extends C19980k implements InterfaceC21233l<MediaEntity, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(MediaEntity mediaEntity) {
        MediaEntity p8 = mediaEntity;
        C19981l.m26525g(p8, "p0");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f43928g;
        concertDetailsFragment.getClass();
        Attributes attributes = p8.getAttributes();
        GeoLocation geoLocation = attributes != null ? attributes.getGeoLocation() : null;
        Attributes attributes2 = p8.getAttributes();
        String name = attributes2 != null ? attributes2.getName() : null;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("geo:" + (geoLocation != null ? geoLocation.getLatitude() : null) + "," + (geoLocation != null ? geoLocation.getLongitude() : null) + "?q=" + name));
        intent.setPackage("com.google.android.apps.maps");
        if (intent.resolveActivity(concertDetailsFragment.requireContext().getPackageManager()) != null) {
            concertDetailsFragment.startActivity(intent);
        } else {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            Context context = concertDetailsFragment.getContext();
            String string = context != null ? context.getString(R.string.apple_maps_place_url) : null;
            if (string != null) {
                Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                builderBuildUpon.appendQueryParameter("name", name);
                builderBuildUpon.appendQueryParameter("coordinate", (geoLocation != null ? geoLocation.getLatitude() : null) + "," + (geoLocation != null ? geoLocation.getLongitude() : null));
                intent2.setData(builderBuildUpon.build());
                concertDetailsFragment.startActivity(intent2);
            }
        }
        return Unit.f64582a;
    }
}
