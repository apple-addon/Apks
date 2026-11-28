package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C4061s0;
import com.apple.android.music.C4083t0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Citation;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/internals/Citation;", "Lcom/apple/android/music/common/actionsheet/T$a;", "onItemClickListener", "<init>", "(Lcom/apple/android/music/common/actionsheet/T$a;)V", "citations", "", "buildModels", "([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V", "Lcom/apple/android/music/common/actionsheet/T$a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CitationsEpoxyViewController extends TypedEpoxyController<Citation[]> {
    public static final int $stable = 8;
    private final T.a onItemClickListener;

    public CitationsEpoxyViewController(T.a aVar) {
        this.onItemClickListener = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2(final CitationsEpoxyViewController citationsEpoxyViewController, final Citation citation, C4061s0 c4061s0, AbstractC3235l.a aVar, int i10) {
        aVar.f37500a.f30564d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CitationsEpoxyViewController.buildModels$lambda$4$lambda$3$lambda$2$lambda$1(this.f40788a, citation, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(CitationsEpoxyViewController citationsEpoxyViewController, Citation citation, View view) {
        T.a aVar = citationsEpoxyViewController.onItemClickListener;
        if (aVar != null) {
            aVar.a(citation);
        }
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(Citation[] citations) {
        kotlin.jvm.internal.l.g(citations, "citations");
        C4083t0 c4083t0 = new C4083t0();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String string = AppleMusicApplication.a.a().getResources().getString(R.string.query_context_citations_title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        c4083t0.t();
        c4083t0.f50597k = string;
        c4083t0.p("title");
        add(c4083t0);
        for (final Citation citation : citations) {
            C4061s0 c4061s0 = new C4061s0();
            String source = citation.getSource();
            c4061s0.t();
            c4061s0.l = source;
            c4061s0.p(citation.getId());
            com.airbnb.epoxy.b0<C4061s0, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: com.apple.android.music.common.actionsheet.G
                @Override // com.airbnb.epoxy.b0
                public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                    CitationsEpoxyViewController.buildModels$lambda$4$lambda$3$lambda$2(this.f40790a, citation, (C4061s0) abstractC3245w, (AbstractC3235l.a) obj, i10);
                }
            };
            c4061s0.t();
            c4061s0.f48700k = b0Var;
            add(c4061s0);
        }
    }
}
