package com.apple.android.music.search2;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10604Y0;
import java.util.List;
import kotlin.jvm.internal.C19962D;

/* JADX INFO: renamed from: com.apple.android.music.search2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14767h implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f50466a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19962D f50467b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f50468c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f50469d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SearchLandingEpoxyController f50470e;

    public /* synthetic */ C14767h(List list, C19962D c19962d, int i10, int i11, SearchLandingEpoxyController searchLandingEpoxyController) {
        this.f50466a = list;
        this.f50467b = c19962d;
        this.f50468c = i10;
        this.f50469d = i11;
        this.f50470e = searchLandingEpoxyController;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        List list = this.f50466a;
        C19962D c19962d = this.f50467b;
        SearchLandingEpoxyController searchLandingEpoxyController = this.f50470e;
        SearchLandingEpoxyController.buildModels$lambda$14$lambda$13$lambda$12$lambda$9(list, c19962d, this.f50468c, this.f50469d, searchLandingEpoxyController, (C10604Y0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
