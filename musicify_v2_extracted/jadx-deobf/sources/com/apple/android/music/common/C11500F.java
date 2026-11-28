package com.apple.android.music.common;

import android.util.Pair;
import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Title;
import java.io.Serializable;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicReference;
import p083Dh.InterfaceC0875g;
import p259M6.C3651d;
import p911v6.C23670a;

/* JADX INFO: renamed from: com.apple.android.music.common.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11500F implements InterfaceC0875g, InterfaceC10419e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Serializable f41623a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41624b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f41625c;

    public /* synthetic */ C11500F(Serializable serializable, Object obj, Serializable serializable2) {
        this.f41623a = serializable;
        this.f41624b = obj;
        this.f41625c = serializable2;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        Vector<C23670a.a> vectorM30043a = ((C23670a) obj).m30043a((C3651d) this.f41623a);
        AtomicReference atomicReference = (AtomicReference) this.f41624b;
        if (vectorM30043a != null) {
            int size = vectorM30043a.size();
            String[] strArr = new String[size];
            for (int i10 = 0; i10 < size; i10++) {
                strArr[i10] = vectorM30043a.get(i10).f79153b;
            }
            atomicReference.set(strArr);
        }
        return new Pair((String[]) atomicReference.get(), (String) this.f41625c);
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        Title titleWithoutName;
        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.shelf);
        Attributes attributes = ((MediaEntity) this.f41623a).getAttributes();
        view.setTag(R.id.metrics_location_heading, (attributes == null || (titleWithoutName = attributes.getTitleWithoutName()) == null) ? null : titleWithoutName.getStringForDisplay());
        view.setTag(R.id.metrics_location_description, null);
        ((InterfaceC11585S0) this.f41624b).mo2719j((MediaEntity) this.f41625c, view, i10, null);
    }
}
