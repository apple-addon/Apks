package com.apple.android.music.search2;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.Y0;
import java.util.List;
import kotlin.jvm.internal.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f49099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f49100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f49101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f49102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SearchLandingEpoxyController f49103e;

    public /* synthetic */ h(List list, D d10, int i10, int i11, SearchLandingEpoxyController searchLandingEpoxyController) {
        this.f49099a = list;
        this.f49100b = d10;
        this.f49101c = i10;
        this.f49102d = i11;
        this.f49103e = searchLandingEpoxyController;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        List list = this.f49099a;
        D d10 = this.f49100b;
        SearchLandingEpoxyController searchLandingEpoxyController = this.f49103e;
        SearchLandingEpoxyController.buildModels$lambda$14$lambda$13$lambda$12$lambda$9(list, d10, this.f49101c, this.f49102d, searchLandingEpoxyController, (Y0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
