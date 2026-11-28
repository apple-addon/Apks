package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C14614s0;
import com.apple.android.music.C15342t0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Citation;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/internals/Citation;", "Lcom/apple/android/music/common/actionsheet/T$a;", "onItemClickListener", "<init>", "(Lcom/apple/android/music/common/actionsheet/T$a;)V", "citations", "", "buildModels", "([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V", "Lcom/apple/android/music/common/actionsheet/T$a;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CitationsEpoxyViewController extends TypedEpoxyController<Citation[]> {
    public static final int $stable = 8;
    private final C11648T.a onItemClickListener;

    public CitationsEpoxyViewController(C11648T.a aVar) {
        this.onItemClickListener = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2(final CitationsEpoxyViewController citationsEpoxyViewController, final Citation citation, C14614s0 c14614s0, AbstractC10432l.a aVar, int i10) {
        aVar.f38088a.f31017d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CitationsEpoxyViewController.buildModels$lambda$4$lambda$3$lambda$2$lambda$1(this.f41978a, citation, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(CitationsEpoxyViewController citationsEpoxyViewController, Citation citation, View view) {
        C11648T.a aVar = citationsEpoxyViewController.onItemClickListener;
        if (aVar != null) {
            aVar.mo15904a(citation);
        }
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(Citation[] citations) {
        C19981l.m26525g(citations, "citations");
        C15342t0 c15342t0 = new C15342t0();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String string = AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.query_context_citations_title);
        C19981l.m26524f(string, "getString(...)");
        c15342t0.m14991t();
        c15342t0.f51968k = string;
        c15342t0.m14988p("title");
        add(c15342t0);
        for (final Citation citation : citations) {
            C14614s0 c14614s0 = new C14614s0();
            String source = citation.getSource();
            c14614s0.m14991t();
            c14614s0.f50062l = source;
            c14614s0.m14988p(citation.getId());
            InterfaceC10411b0<C14614s0, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.common.actionsheet.G
                @Override // com.airbnb.epoxy.InterfaceC10411b0
                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                    CitationsEpoxyViewController.buildModels$lambda$4$lambda$3$lambda$2(this.f41980a, citation, (C14614s0) abstractC10469w, (AbstractC10432l.a) obj, i10);
                }
            };
            c14614s0.m14991t();
            c14614s0.f50061k = interfaceC10411b0;
            add(c14614s0);
        }
    }
}
