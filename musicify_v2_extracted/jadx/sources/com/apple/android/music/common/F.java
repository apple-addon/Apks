package com.apple.android.music.common;

import android.util.Pair;
import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Title;
import java.io.Serializable;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F implements Dh.g, com.airbnb.epoxy.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Serializable f40438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f40440c;

    public /* synthetic */ F(Serializable serializable, Object obj, Serializable serializable2) {
        this.f40438a = serializable;
        this.f40439b = obj;
        this.f40440c = serializable2;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        Vector<p434v6.a.C0853a> vectorA = ((p434v6.a) obj).a((M6.d) this.f40438a);
        AtomicReference atomicReference = (AtomicReference) this.f40439b;
        if (vectorA != null) {
            int size = vectorA.size();
            String[] strArr = new String[size];
            for (int i10 = 0; i10 < size; i10++) {
                strArr[i10] = vectorA.get(i10).f77396b;
            }
            atomicReference.set(strArr);
        }
        return new Pair((String[]) atomicReference.get(), (String) this.f40440c);
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        Title titleWithoutName;
        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.shelf);
        Attributes attributes = ((MediaEntity) this.f40438a).getAttributes();
        view.setTag(R.id.metrics_location_heading, (attributes == null || (titleWithoutName = attributes.getTitleWithoutName()) == null) ? null : titleWithoutName.getStringForDisplay());
        view.setTag(R.id.metrics_location_description, null);
        ((S0) this.f40439b).j((MediaEntity) this.f40440c, view, i10, null);
    }
}
